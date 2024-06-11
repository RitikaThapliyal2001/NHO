package com.nho.intm.monthly.data.upload.document.commands;

import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.document.library.kernel.model.DLFileEntry;
import com.liferay.document.library.kernel.model.DLFolder;
import com.liferay.document.library.kernel.service.DLAppLocalService;
import com.liferay.document.library.kernel.service.DLFileEntryLocalService;
import com.liferay.document.library.kernel.service.DLFileVersionLocalService;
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
		String fileId = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "fileID"));
		ThemeDisplay themeDisplay = (ThemeDisplay) resourceRequest.getAttribute(WebKeys.THEME_DISPLAY);
		String fileID = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "fileID"));
		String folderName = ParamUtil.getString(resourceRequest, "folderName");
//		mime type define type of media
		String mimeType = StringPool.BLANK;
		String title = StringPool.BLANK;
//		service context file ka size ,file ke bare mai location ,aur ye media type bhi lata hai
		ServiceContext serviceContext = new ServiceContext();
//		file ko upload karwata hai ye 
		UploadPortletRequest uploadPortletRequest = PortalUtil.getUploadPortletRequest(resourceRequest);
		String[] fileNames = uploadPortletRequest.getFileNames(fileID);
		String fileName = StringPool.BLANK;
		File[] fileList = uploadPortletRequest.getFiles(fileID);
		DLFolder dlFolder = null;
		int counter = 0;
		if (Validator.isNotNull(fileList) && fileList.length > 0) {
			dlFolder = IntmMonthlyApplicationUtil.createSubFolder(themeDisplay.getUserId(),
					themeDisplay.getScopeGroupId(), folderName, "Intm Monthly Supported Documents",
					intmMonthlyReportId);
			
			  try { _commonUtil.updateFolderPermissionGuest(dlFolder);
			  _log.info("update View as guest permission"); } catch (Exception e1) {
			  e1.printStackTrace(); }
			 
			List<Long> fileEntryList = new ArrayList<Long>();
			for (File fileItem : fileList) {
				try {
					fileName = fileNames[counter];
					if (Validator.isNotNull(fileItem) && Validator.isNotNull(fileName)) {
						mimeType = MimeTypesUtil.getContentType(fileNames[counter]);
						title = fileNames[counter];
						serviceContext = ServiceContextFactory.getInstance(DLFileEntry.class.getName(),
								resourceRequest);
						FileEntry addFileEntry = _dlAppLocalService.addFileEntry(
								fileName + dlFolder.getFolderId() + CounterLocalServiceUtil.increment(),
								themeDisplay.getUserId(), themeDisplay.getScopeGroupId(), dlFolder.getFolderId(),
								fileName, mimeType, title, StringPool.BLANK, StringPool.BLANK, fileName, fileItem, null,
								null, serviceContext);
						long fileEntryId = addFileEntry.getFileEntryId();
						fileEntryList.add(fileEntryId);
					}
				} catch (Exception e) {
				}
				counter = counter + 1;
			}
			System.out.println(fileEntryList);
			try {
				intmMonthlyReportData = IntmMonthlyReportLocalServiceUtil.getIntmMonthlyReport(intmMonthlyReportId);
				intmMonthlyReportData.setFileEntryId(String.valueOf(fileEntryList));
			} catch (Exception e) {
			}
			if (intmMonthlyReportData == null) {
				intmMonthlyReportData = IntmMonthlyReportLocalServiceUtil
						.createIntmMonthlyReport(CounterLocalServiceUtil.increment());
				intmMonthlyReportData.setFileEntryId(String.valueOf(fileEntryList));
			}
			IntmMonthlyReportLocalServiceUtil.updateIntmMonthlyReport(intmMonthlyReportData);
		}

		_log.info("File upload end-----------------------");
		// TODO Auto-generated method stub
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
