package com.nho.intm.sigle.notices.upload.document.command;

import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.document.library.kernel.model.DLFolder;
import com.liferay.document.library.kernel.model.DLFolderConstants;
import com.liferay.document.library.kernel.service.DLFolderLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.Validator;

public class IntmSingleNoticeApplicationUtil {
	private static Log _log = LogFactoryUtil.getLog(IntmSingleNoticeApplicationUtil.class);
	private static long PARENT_FOLDER_ID = DLFolderConstants.DEFAULT_PARENT_FOLDER_ID;
	private static String ROOT_FOLDER_NAME = "Intm Sigle Notice Supported Documents";
	private static String ROOT_FOLDER_DESCRIPTION = "Intm Sigle Notice Supported Documents";

	public synchronized static DLFolder createSubFolder(long userId, long groupId, String folderName,
			String folderDesc,long primaryKey) {
		DLFolder dlFolder = null;
		long repositoryId = groupId;
		try {
			ServiceContext serviceContext = new ServiceContext();
			DLFolder rootFolder = createFolder(userId, groupId, primaryKey);
			try {
				dlFolder = DLFolderLocalServiceUtil.getFolder(repositoryId, rootFolder.getFolderId(), String.valueOf(primaryKey));
			} catch (Exception e) {
				_log.error("No folder exist with name " + userId);
			}
			if (Validator.isNull(dlFolder)) {
				dlFolder = DLFolderLocalServiceUtil.addFolder(folderDesc+CounterLocalServiceUtil.increment(), userId, groupId, repositoryId, false,
						rootFolder.getFolderId(), String.valueOf(primaryKey), ROOT_FOLDER_DESCRIPTION, false,
						serviceContext);
			}
		} catch (PortalException e1) {
			e1.printStackTrace();
		} catch (SystemException e1) {
			e1.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return dlFolder;
	}

	private static DLFolder createFolder(long userId, long groupId,long primaryKey) {
		DLFolder dlFolder = null;
		long repositoryId = groupId;

		try {
			ServiceContext serviceContext = new ServiceContext();
			DLFolder rootFolder = DLFolderLocalServiceUtil.getFolder(repositoryId, PARENT_FOLDER_ID, ROOT_FOLDER_NAME);
			try {
				dlFolder = DLFolderLocalServiceUtil.getFolder(repositoryId, rootFolder.getFolderId(),
						String.valueOf(primaryKey));
			} catch (Exception e) {
				_log.error("No folder exist with name " + userId);
			}
			if (Validator.isNull(dlFolder)) {
				dlFolder = DLFolderLocalServiceUtil.addFolder(ROOT_FOLDER_DESCRIPTION+CounterLocalServiceUtil.increment(), userId, groupId, repositoryId,
						false, rootFolder.getFolderId(), String.valueOf(primaryKey), ROOT_FOLDER_DESCRIPTION, false,
						serviceContext);
			}
		} catch (PortalException e1) {
			e1.printStackTrace();
		} catch (SystemException e1) {
			e1.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return dlFolder;
	}
}