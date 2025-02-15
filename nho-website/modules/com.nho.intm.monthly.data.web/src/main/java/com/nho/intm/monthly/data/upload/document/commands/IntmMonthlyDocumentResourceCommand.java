package com.nho.intm.monthly.data.upload.document.commands;

import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.document.library.kernel.model.DLFileEntry;
import com.liferay.document.library.kernel.model.DLFolder;
import com.liferay.document.library.kernel.model.DLFolderConstants;
import com.liferay.document.library.kernel.service.DLAppLocalService;
import com.liferay.document.library.kernel.service.DLAppLocalServiceUtil;
import com.liferay.document.library.kernel.service.DLFileEntryLocalService;
import com.liferay.document.library.kernel.service.DLFileEntryLocalServiceUtil;
import com.liferay.document.library.kernel.service.DLFileVersionLocalService;
import com.liferay.document.library.kernel.service.DLFolderLocalServiceUtil;
import com.liferay.document.library.util.DLURLHelperUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextFactory;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.upload.UploadPortletRequest;
import com.liferay.portal.kernel.util.HtmlUtil;
import com.liferay.portal.kernel.util.MimeTypesUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.util.WebKeys;
import com.nho.commons.util.api.ComNhoCommonsUtil;
import com.nho.intm.monthly.data.web.constants.IntmMontlyDataPortletKeys;
import com.nho.service.model.IntmMonthlyReport;
import com.nho.service.service.IntmMonthlyReportLocalServiceUtil;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

@Component(immediate = true, property = { "javax.portlet.name=" + IntmMontlyDataPortletKeys.INTMMONTLYDATA,
		"mvc.command.name=/upload/document/in/intm/month" }, service = MVCResourceCommand.class)
public class IntmMonthlyDocumentResourceCommand implements MVCResourceCommand {
	private static Log _log = LogFactoryUtil.getLog(IntmMonthlyDocumentResourceCommand.class);

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		_log.info("File upload started-----------------------");
		long intmMonthlyReportId = ParamUtil.getLong(resourceRequest, "intmMonthlyReportId");
		IntmMonthlyReport intmMonthlyReportData = null;
		ThemeDisplay themeDisplay = (ThemeDisplay) resourceRequest.getAttribute(WebKeys.THEME_DISPLAY);
		String fileID = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "fileID"));
		String folderName = ParamUtil.getString(resourceRequest, "folderName");
		String mimeType = StringPool.BLANK;
		String title = StringPool.BLANK;
		ServiceContext serviceContext = new ServiceContext();
		UploadPortletRequest uploadPortletRequest = PortalUtil.getUploadPortletRequest(resourceRequest);
		String[] fileNames = uploadPortletRequest.getFileNames(fileID);
		String fileName = StringPool.BLANK;
		File[] fileList = uploadPortletRequest.getFiles(fileID);
		DLFolder dlFolder = null;
		int counter = 0;

//		get file which is uploaded 
		DLFolder supportingDocumentsParentFolder = null;
		DLFolder supportingDocumentsUniqueKeyFolder = null;
		List<DLFileEntry> fileEntry = new ArrayList<DLFileEntry>();
		String documentURL = null;
		try {
			supportingDocumentsParentFolder = DLFolderLocalServiceUtil.getFolder(themeDisplay.getScopeGroupId(),
					DLFolderConstants.DEFAULT_PARENT_FOLDER_ID, "Intm Monthly Supported Documents");
			supportingDocumentsUniqueKeyFolder = DLFolderLocalServiceUtil.getFolder(themeDisplay.getScopeGroupId(),
					supportingDocumentsParentFolder.getFolderId(), String.valueOf(intmMonthlyReportId));
			fileEntry = DLFileEntryLocalServiceUtil.getFileEntries(themeDisplay.getScopeGroupId(),
					supportingDocumentsUniqueKeyFolder.getFolderId());
			for (DLFileEntry dlFileEntry : fileEntry) {
				FileEntry fileEntry1 = DLAppLocalServiceUtil.getFileEntry(dlFileEntry.getFileEntryId());
				documentURL = DLURLHelperUtil.getDownloadURL(fileEntry1, fileEntry1.getFileVersion(), themeDisplay,
						StringPool.BLANK, false, true);
				System.out.println("documentURL of intm monthly document resource command is ----------" + documentURL);
			}
		} catch (Exception e) {
		}

		if (Validator.isNotNull(fileList) && fileList.length > 0) {
			dlFolder = IntmMonthlyApplicationUtil.createSubFolder(themeDisplay.getUserId(),
					themeDisplay.getScopeGroupId(), folderName, "Intm Monthly Supported Documents",
					intmMonthlyReportId);
			try {
				_commonUtil.updateFolderPermissionGuest(dlFolder);
				_log.info("update View as guest permission");
			} catch (Exception e1) {
			}

			List<Long> fileEntryList = new ArrayList<Long>();
			for (File fileItem : fileList) {
				try {
					fileName = fileNames[counter];
					if (Validator.isNotNull(fileItem) && Validator.isNotNull(fileName)) {
						mimeType = MimeTypesUtil.getContentType(fileNames[counter]);
						title = fileNames[counter];
						serviceContext = ServiceContextFactory.getInstance(DLFileEntry.class.getName(), resourceRequest);

						// Check if file already exists
						if (documentURL != null && !documentURL.equals("null")) {
						    for (DLFileEntry dlFileEntry : fileEntry) {
						        FileEntry fileEntry1 = DLAppLocalServiceUtil.getFileEntry(dlFileEntry.getFileEntryId());
						            _dlAppLocalService.deleteFileEntry(fileEntry1.getFileEntryId());
						            _log.info("Deleted existing file: " + fileEntry1.getFileName());
						    }
						    System.out.println("If download URL already exists, deleting the existing file entry.");
						}
//						file upload code 
						FileEntry addFileEntry = _dlAppLocalService.addFileEntry(
									fileName + dlFolder.getFolderId() + CounterLocalServiceUtil.increment(),
									themeDisplay.getUserId(), themeDisplay.getScopeGroupId(), dlFolder.getFolderId(),
									fileName, mimeType, title, StringPool.BLANK, StringPool.BLANK, fileName, fileItem, null,
									null, serviceContext);
							long fileEntryId = addFileEntry.getFileEntryId();
							fileEntryList.add(fileEntryId);
							_log.info("File uploaded successfully: " + fileName);
						}
				} catch (Exception e) {
					e.printStackTrace();
				}
				counter = counter + 1;
			}
			try {
				intmMonthlyReportData = IntmMonthlyReportLocalServiceUtil.getIntmMonthlyReport(intmMonthlyReportId);
				intmMonthlyReportData.setFileEntryId(String.valueOf(fileEntryList));
			} catch (Exception e) {
				e.printStackTrace();
			}
			if (intmMonthlyReportData == null) {
				intmMonthlyReportData = IntmMonthlyReportLocalServiceUtil.createIntmMonthlyReport(CounterLocalServiceUtil.increment());
				intmMonthlyReportData.setFileEntryId(String.valueOf(fileEntryList));
			}

			IntmMonthlyReportLocalServiceUtil.updateIntmMonthlyReport(intmMonthlyReportData);
		}

		_log.info("File upload end-----------------------");
		return false;
	}

	@Reference
	DLFileEntryLocalService _dlFileEntryLocalService;

	@Reference
	DLFileVersionLocalService _dlFileVersionLocalService;

	@Reference
	DLAppLocalService _dlAppLocalService;

	@Reference
	private ComNhoCommonsUtil _commonUtil;

}
