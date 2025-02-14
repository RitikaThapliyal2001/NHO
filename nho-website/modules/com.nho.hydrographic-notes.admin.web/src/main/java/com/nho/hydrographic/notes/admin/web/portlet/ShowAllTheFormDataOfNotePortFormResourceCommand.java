package com.nho.hydrographic.notes.admin.web.portlet;

import com.liferay.document.library.kernel.model.DLFileEntry;
import com.liferay.document.library.kernel.model.DLFolder;
import com.liferay.document.library.kernel.model.DLFolderConstants;
import com.liferay.document.library.kernel.service.DLAppLocalServiceUtil;
import com.liferay.document.library.kernel.service.DLFileEntryLocalServiceUtil;
import com.liferay.document.library.kernel.service.DLFolderLocalServiceUtil;
import com.liferay.document.library.util.DLURLHelperUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.WebKeys;
import com.nho.hydrographic.notes.admin.web.constants.ComNhoHydrographicNotesAdminWebPortletKeys;
import com.nho.service.model.HydrographicNoteForPort;
import com.nho.service.service.HydrographicNoteForPortLocalServiceUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = {
		"javax.portlet.name=" + ComNhoHydrographicNotesAdminWebPortletKeys.COMNHOHYDROGRAPHICNOTESADMINWEB,

		"mvc.command.name=/show/data/of/note/port/in/click/of/view/button" }, service = MVCResourceCommand.class)
public class ShowAllTheFormDataOfNotePortFormResourceCommand implements MVCResourceCommand {

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		ThemeDisplay themeDisplay = (ThemeDisplay) resourceRequest.getAttribute(WebKeys.THEME_DISPLAY);
		JSONObject jsonFeed = JSONFactoryUtil.createJSONObject();
		JSONObject jsonOBJ = JSONFactoryUtil.createJSONObject(); // Object to hold both data
		long hydrographicNoteForPortId = ParamUtil.getLong(resourceRequest, "hydrographicNoteForPortId");
		DLFolder supportingDocumentsParentFolder = null;
		DLFolder supportingDocumentsUniqueKeyFolder = null;
		DLFolder supportingDocumentsSubFolder1 = null;
		DLFolder supportingDocumentsSubFolder2 = null;
		List<DLFileEntry> fileEntry1 = new ArrayList<DLFileEntry>();
		List<DLFileEntry> fileEntry2 = new ArrayList<DLFileEntry>(); // List for the second folder
		String documentURL1 = null;
		String documentURL2 = null;
		try {
			supportingDocumentsParentFolder = DLFolderLocalServiceUtil.getFolder(themeDisplay.getScopeGroupId(),
					DLFolderConstants.DEFAULT_PARENT_FOLDER_ID, "Hydrographic Notes Supported Documents");
			supportingDocumentsUniqueKeyFolder = DLFolderLocalServiceUtil.getFolder(themeDisplay.getScopeGroupId(),
					supportingDocumentsParentFolder.getFolderId(), String.valueOf(hydrographicNoteForPortId));
		} catch (Exception e) {
		}
		try {
			supportingDocumentsSubFolder1 = DLFolderLocalServiceUtil.getFolder(themeDisplay.getScopeGroupId(),
					supportingDocumentsUniqueKeyFolder.getFolderId(), "Hydrographic Notes Photographs Duly");
			fileEntry1 = DLFileEntryLocalServiceUtil.getFileEntries(themeDisplay.getScopeGroupId(),
					supportingDocumentsSubFolder1.getFolderId());
			for (DLFileEntry dlFileEntry : fileEntry1) {
				FileEntry fileEntry3 = DLAppLocalServiceUtil.getFileEntry(dlFileEntry.getFileEntryId());
				documentURL1 = DLURLHelperUtil.getDownloadURL(fileEntry3, fileEntry3.getFileVersion(), themeDisplay,
						StringPool.BLANK, false, true);
			}
		} catch (Exception e) {
		}
		try {
			supportingDocumentsSubFolder2 = DLFolderLocalServiceUtil.getFolder(themeDisplay.getScopeGroupId(),
					supportingDocumentsUniqueKeyFolder.getFolderId(), "Hydrographic Notes Signature");
			fileEntry1 = DLFileEntryLocalServiceUtil.getFileEntries(themeDisplay.getScopeGroupId(),
					supportingDocumentsSubFolder2.getFolderId());
			for (DLFileEntry dlFileEntry : fileEntry2) {
				FileEntry fileEntry4 = DLAppLocalServiceUtil.getFileEntry(dlFileEntry.getFileEntryId());
				documentURL2 = DLURLHelperUtil.getDownloadURL(fileEntry4, fileEntry4.getFileVersion(), themeDisplay,
						StringPool.BLANK, false, true);
			}
		} catch (Exception e) {
		}
		HydrographicNoteForPort hydrographicNoteForPortData = null;
		try {
			hydrographicNoteForPortData = HydrographicNoteForPortLocalServiceUtil
					.getHydrographicNoteForPort(hydrographicNoteForPortId);
		} catch (Exception e) {
		}
		if (hydrographicNoteForPortData != null) {
			jsonOBJ.put("hydrographicNoteForPortData", hydrographicNoteForPortData);
		}
		if (documentURL1 != null) {
			jsonOBJ.put("documentURL1", documentURL1);
		}
		if (documentURL2 != null) {
			jsonOBJ.put("documentURL2", documentURL2);
		}
		jsonFeed.put("APP_DATA", jsonOBJ);
		resourceResponse.setContentType("application/json");
		try {
			resourceResponse.getWriter().write(jsonFeed.toString());
		} catch (IOException e) {
		}
		return false;
	}
}