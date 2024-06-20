<%@page import="com.liferay.document.library.kernel.service.DLFileEntryLocalServiceUtil"%>
<%@page import="com.liferay.document.library.kernel.model.DLFileEntryTable"%>
<%@page import="com.liferay.petra.sql.dsl.DSLQueryFactoryUtil"%>
<%@page import="com.liferay.petra.sql.dsl.query.DSLQuery"%>
<%@page import="com.liferay.document.library.kernel.model.DLFolder"%>
<%@page import="com.liferay.document.library.kernel.service.DLFolderLocalServiceUtil"%>
<%@page import="java.util.List"%>
<%@page import="com.liferay.portal.kernel.theme.ThemeDisplay"%>
<%@page import="com.liferay.portal.kernel.util.WebKeys"%>
<%@page import="com.liferay.document.library.util.DLURLHelperUtil"%>
<%@page import="com.liferay.document.library.kernel.service.DLAppLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.repository.model.FileEntry"%>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="com.liferay.portal.kernel.util.Validator"%>
<%
ThemeDisplay themeDisplay = (ThemeDisplay) request.getAttribute(WebKeys.THEME_DISPLAY);
List<String> gettingValues = (List<String>) request.getAttribute("gettingValues");
%>
<table id="search-By-Year"
	class="show-quick-actions-on-hover table table-autofit table-list table-nowrap">
	<thead>
		<tr>
			<th><span class="inline-item"></span></th>
			<th><span class="inline-item"></span></th>
			<th><span class="inline-item"></span></th>
		</tr>
	</thead>
	<tbody>
	<%for (int i = 0; i < gettingValues.size(); i += 3) {
		String year = gettingValues.get(i);
        String edition = gettingValues.get(i + 1);
        String fileEntry = gettingValues.get(i + 2);
        System.out.println("year******"+year);
        System.out.println("edition******"+edition);
        String cleanString = fileEntry.replace("[", "").replace("]", "");
        System.out.println("cleanString******"+cleanString);String inputString = "\"08 of 2023.pdf\",\"Tracings 08 of 2023.pdf\"";
        // Remove surrounding quotes and split by comma
        String[] files = cleanString.split(",");
        // Trim leading and trailing whitespace and quotes from each file name
        String file1 = files[0].trim().replaceAll("^\"|\"$", "");
        String file2 = files[1].trim().replaceAll("^\"|\"$", "");
        // Output the results
        System.out.println("File 1: " + file1);
        System.out.println("File 2: " + file2);
		%>
		<tr>
			<td><%=Validator.isNotNull(year) ? year+"/"+edition : ""%></td>
			<% 
			String pdfFileUrlForFileFirst="";
			String pdfFileUrlForFileSecond="";
			DLFolder dlFolder =null;
			try{
			dlFolder = DLFolderLocalServiceUtil.getFolder(themeDisplay.getScopeGroupId(), 87551,year);
			}catch(Exception e){
			}
		 	try{
			DSLQuery dslQuery = DSLQueryFactoryUtil.select(DLFileEntryTable.INSTANCE.fileEntryId).from(DLFileEntryTable.INSTANCE).where(DLFileEntryTable.INSTANCE.title.eq(file1).and(DLFileEntryTable.INSTANCE.folderId.eq(dlFolder.getFolderId())));
			List<Long> dlFileEntryIds  = DLFileEntryLocalServiceUtil.dslQuery(dslQuery);
				FileEntry pdffileEntry = DLAppLocalServiceUtil.getFileEntry(dlFileEntryIds.size()>0?dlFileEntryIds.get(0):0);
				pdfFileUrlForFileFirst = DLURLHelperUtil.getPreviewURL(pdffileEntry, pdffileEntry.getFileVersion(), themeDisplay,
						StringPool.BLANK, false, true);
			}catch(Exception e){
				e.printStackTrace();
			}
			%>
			<td><a target="_blank" href="<%=Validator.isNotNull(pdfFileUrlForFileFirst)?pdfFileUrlForFileFirst:"javascript:void(0)" %>">
			<img width="30" src="https://hydrobharat.gov.in/wp-content/themes/nho/images/search-by-year1.png"></a></td>
			<%
			 try{
			DSLQuery dslQueryForSecond = DSLQueryFactoryUtil.select(DLFileEntryTable.INSTANCE.fileEntryId).from(DLFileEntryTable.INSTANCE).where(DLFileEntryTable.INSTANCE.title.eq(file2).and(DLFileEntryTable.INSTANCE.folderId.eq(dlFolder.getFolderId())));
			List<Long> dlFileEntryIdsForSecond  = DLFileEntryLocalServiceUtil.dslQuery(dslQueryForSecond);
			FileEntry pdffileEntry = DLAppLocalServiceUtil.getFileEntry(dlFileEntryIdsForSecond.size()>0?dlFileEntryIdsForSecond.get(0):0);
			pdfFileUrlForFileSecond = DLURLHelperUtil.getPreviewURL(pdffileEntry, pdffileEntry.getFileVersion(), themeDisplay,
						StringPool.BLANK, false, true); 
			}catch(Exception e){
			e.printStackTrace();
			} 
			%>
			<td><a target="_blank" href="<%=Validator.isNotNull(pdfFileUrlForFileSecond)?pdfFileUrlForFileSecond:"javascript:void(0)" %>">
			<img width="30" src="https://hydrobharat.gov.in/wp-content/themes/nho/images/search-by-year2.png"></a></td>
		</tr>
		<%} %>
	</tbody>
</table>
<script type="text/javascript">
	$(document).ready(function() {
		$('#search-By-Year').DataTable();
	});