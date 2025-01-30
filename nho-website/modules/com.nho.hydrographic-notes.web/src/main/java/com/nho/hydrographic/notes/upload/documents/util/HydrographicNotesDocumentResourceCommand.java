package com.nho.hydrographic.notes.upload.documents.util;

import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.document.library.kernel.model.DLFileEntry;
import com.liferay.document.library.kernel.model.DLFolder;
import com.liferay.document.library.kernel.service.DLAppLocalService;
import com.liferay.document.library.kernel.service.DLFileEntryLocalService;
import com.liferay.document.library.kernel.service.DLFileVersionLocalService;
import com.liferay.document.library.kernel.service.DLFolderLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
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
import com.nho.hydrographic.notes.web.constants.ComNhoHydrographicNotesWebPortletKeys;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

@Component(immediate = true, property = { "javax.portlet.name=" + ComNhoHydrographicNotesWebPortletKeys.COMNHOHYDROGRAPHICNOTESWEB,

"mvc.command.name=/uplaod/document/in/hydrographic/notes" }, service = MVCResourceCommand.class)
public class HydrographicNotesDocumentResourceCommand implements MVCResourceCommand {
	private static Log _log = LogFactoryUtil.getLog(HydrographicNotesDocumentResourceCommand.class);

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		_log.info("File upload started-----------------------");
		long primaryKey = ParamUtil.getLong(resourceRequest, "primaryKey");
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
		DLFolder dlFolderAfterPrimaryKey = null;
		int counter = 0;
		if (Validator.isNotNull(fileList) && fileList.length > 0) {
			dlFolder = HydrographicNotesUtil.createSubFolder(themeDisplay.getUserId(),
					themeDisplay.getScopeGroupId(), folderName, "Hydrographic Notes Supported Documents",
					primaryKey);
			try {
				dlFolderAfterPrimaryKey = DLFolderLocalServiceUtil.addFolder(folderName+CounterLocalServiceUtil.increment(), themeDisplay.getUserId(), themeDisplay.getScopeGroupId(), themeDisplay.getScopeGroupId(),
						false, dlFolder.getFolderId(),folderName, folderName, false,
						serviceContext);
			} catch (PortalException e2) {
				// TODO Auto-generated catch block
				e2.printStackTrace();
			}
			try {
				_commonUtil.updateFolderPermissionGuest(dlFolder);
				_log.info("update View as guest permission");
			} catch (Exception e1) {
				e1.printStackTrace();
			}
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
								fileName + dlFolderAfterPrimaryKey.getFolderId() + CounterLocalServiceUtil.increment(),
								themeDisplay.getUserId(), themeDisplay.getScopeGroupId(), dlFolderAfterPrimaryKey.getFolderId(),
								fileName, mimeType, title, StringPool.BLANK, StringPool.BLANK, fileName, fileItem, null,
								null, serviceContext);
						long fileEntryId = addFileEntry.getFileEntryId();

						fileEntryList.add(fileEntryId);
					}
				} catch (Exception e) {
				}
				counter = counter + 1;
			}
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
	ComNhoCommonsUtil _commonUtil;
}
