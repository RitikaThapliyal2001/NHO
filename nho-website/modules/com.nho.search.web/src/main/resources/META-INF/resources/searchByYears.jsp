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
List<IntmMonthlyReport> searchByYearResult = (List<IntmMonthlyReport>) request.getAttribute("searchByYearResult");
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
	<%
    String pdfFileUrlForFileFirst="";
    String pdfFileUrlForFileSecond="";
	for (IntmMonthlyReport intmMonthlyReport:searchByYearResult) {
		String year = intmMonthlyReport.getYear();
        String edition = intmMonthlyReport.getEdition();
        String fileEntries = intmMonthlyReport.getFileEntryId();
        String[] files = fileEntries.split(",");
        if(files.length()>2){
                String file1 = files[0].trim().replaceAll("^\"|\"$", "");
                String file2 = files[1].trim().replaceAll("^\"|\"$", "");
                pdfFileUrlForFileFirst =  SearchWebUtil.getSearchByYearFilePreviewURL(themeDisplay,year,file1);
                pdfFileUrlForFileSecond = SearchWebUtil.getSearchByYearFilePreviewURL(themeDisplay,year,file2);
        }
		%>
		<tr>
			<td><%=Validator.isNotNull(year) ? year+"/"+edition : ""%></td>
			<td><a target="_blank" href="<%=Validator.isNotNull(pdfFileUrlForFileFirst)?pdfFileUrlForFileFirst:"javascript:void(0)" %>">
			<img width="30" src="https://hydrobharat.gov.in/wp-content/themes/nho/images/search-by-year1.png"></a></td>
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