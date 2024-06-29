<%@page import="com.liferay.portal.kernel.util.WebKeys"%>
<%@page import="java.util.List"%>
<%@page import="com.nho.search.web.util.SearchWebUtil"%>
<%@page import="com.nho.service.model.IntmMonthlyReport"%>
<%@page import="com.liferay.portal.kernel.theme.ThemeDisplay"%>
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
			<th><span class="inline-item">Year</span></th>
			<th><span class="inline-item">Document</span></th>
			<th><span class="inline-item">Tracing</span></th>
		</tr>
	</thead>
	<tbody>
	<%
    String pdfFileUrlForFileFirst="";
    String pdfFileUrlForFileSecond="";
    String year="";
    String edition="";
    String fileEntries="";
    String[] files=null;
	for (IntmMonthlyReport intmMonthlyReport:searchByYearResult) {
		year = intmMonthlyReport.getYear();
        edition = intmMonthlyReport.getEdition();
        fileEntries = intmMonthlyReport.getFileEntryId();
        files = fileEntries.replace("[", "").replace("]", "").replace("\"", "").split(",");
        if(files.length>1){
                String file1 = files[0].trim();
                String file2 = files[1].trim();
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