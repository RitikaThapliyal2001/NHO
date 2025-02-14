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
import com.nho.service.model.AbridgedHydrographicNote;
import com.nho.service.service.AbridgedHydrographicNoteLocalServiceUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;
@Component(immediate = true, property = { "javax.portlet.name=" + ComNhoHydrographicNotesAdminWebPortletKeys.COMNHOHYDROGRAPHICNOTESADMINWEB,

"mvc.command.name=/show/data/of/abridged/in/click/of/view/button" }, service = MVCResourceCommand.class)
public class ShowAllTheFormDataOfAbridgedFormResourceCommand implements MVCResourceCommand{
	
	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		ThemeDisplay themeDisplay = (ThemeDisplay) resourceRequest.getAttribute(WebKeys.THEME_DISPLAY);
		 JSONObject jsonFeed = JSONFactoryUtil.createJSONObject();
		 JSONObject jsonOBJ = JSONFactoryUtil.createJSONObject(); // Object to hold both data
		long abridgedHydrographicNoteId = ParamUtil.getLong(resourceRequest, "abridgedHydrographicNoteId");
		DLFolder supportingDocumentsParentFolder = null;
	    DLFolder supportingDocumentsUniqueKeyFolder = null;
	    DLFolder supportingDocumentsSubFolder = null;
	    List<DLFileEntry> fileEntry = new ArrayList<DLFileEntry>();
	    String documentURL = null;
	    try {
	        supportingDocumentsParentFolder = DLFolderLocalServiceUtil.getFolder(themeDisplay.getScopeGroupId(),
	                DLFolderConstants.DEFAULT_PARENT_FOLDER_ID, "Hydrographic Notes Supported Documents");
	        supportingDocumentsUniqueKeyFolder = DLFolderLocalServiceUtil.getFolder(themeDisplay.getScopeGroupId(),
	                supportingDocumentsParentFolder.getFolderId(), String.valueOf(abridgedHydrographicNoteId));
	        supportingDocumentsSubFolder = DLFolderLocalServiceUtil.getFolder(themeDisplay.getScopeGroupId(),
	                supportingDocumentsUniqueKeyFolder.getFolderId(), "Accompanying plots");
	        fileEntry = DLFileEntryLocalServiceUtil.getFileEntries(themeDisplay.getScopeGroupId(), supportingDocumentsSubFolder.getFolderId());
	        for (DLFileEntry dlFileEntry : fileEntry) {
	            FileEntry fileEntry1 = DLAppLocalServiceUtil.getFileEntry(dlFileEntry.getFileEntryId());
	            documentURL = DLURLHelperUtil.getDownloadURL(fileEntry1, fileEntry1.getFileVersion(), themeDisplay,
	                    StringPool.BLANK, false, true);
	        }
	    } catch (Exception e) {
	        e.printStackTrace(); // Optional: log the error for better debugging
	    }
		AbridgedHydrographicNote abridgedHydrographicNoteData = null;
		try {
			abridgedHydrographicNoteData = AbridgedHydrographicNoteLocalServiceUtil.getAbridgedHydrographicNote(abridgedHydrographicNoteId);
		}catch (Exception e) {
		}
		if (abridgedHydrographicNoteData != null) {
	        jsonOBJ.put("abridgedHydrographicNoteData", abridgedHydrographicNoteData);
	    }
	    if (documentURL != null) {
	        jsonOBJ.put("documentURL", documentURL);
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