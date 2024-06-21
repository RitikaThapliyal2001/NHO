package com.nho.search.web.util;

import com.liferay.document.library.kernel.model.DLFileEntryTable;
import com.liferay.document.library.kernel.model.DLFolder;
import com.liferay.document.library.kernel.service.DLAppLocalServiceUtil;
import com.liferay.document.library.kernel.service.DLFileEntryLocalServiceUtil;
import com.liferay.document.library.kernel.service.DLFolderLocalServiceUtil;
import com.liferay.document.library.util.DLURLHelperUtil;
import com.liferay.petra.sql.dsl.DSLQueryFactoryUtil;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.nho.search.web.commands.YearSearchResourceCommand;

import java.util.List;

public class SearchWebUtil {
    Log _logger = LogFactoryUtil.getLog(SearchWebUtil.class);
    public  static String getSearchByYearFilePreviewURL(ThemeDisplay themeDisplay,String year, String fileName){
        DLFolder dlFolder =null;
        String previewURL ="";
        try{
            dlFolder = DLFolderLocalServiceUtil.getFolder(themeDisplay.getScopeGroupId(), 87551,year);
            DSLQuery dslQuery = DSLQueryFactoryUtil.select(DLFileEntryTable.INSTANCE.fileEntryId).from(DLFileEntryTable.INSTANCE).where(DLFileEntryTable.INSTANCE.fileName.eq(fileName).and(DLFileEntryTable.INSTANCE.folderId.eq(dlFolder.getFolderId())));
            List<Long> dlFileEntryIds  = DLFileEntryLocalServiceUtil.dslQuery(dslQuery);
            FileEntry pdffileEntry = DLAppLocalServiceUtil.getFileEntry(dlFileEntryIds.size()>0?dlFileEntryIds.get(0):0);
            previewURL = DLURLHelperUtil.getPreviewURL(pdffileEntry, pdffileEntry.getFileVersion(), themeDisplay,
                    StringPool.BLANK, false, true);
        }catch(Exception e){
            e.getMessage();
        }
        return previewURL;
    }
}
