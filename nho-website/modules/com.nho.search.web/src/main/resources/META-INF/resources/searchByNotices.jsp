<%@page import="com.liferay.portal.kernel.theme.ThemeDisplay"%>
<%@page import="com.liferay.portal.kernel.util.WebKeys"%>
<%@page import="com.liferay.document.library.util.DLURLHelperUtil"%>
<%@page import="com.liferay.document.library.kernel.service.DLAppLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.repository.model.FileEntry"%>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="com.liferay.portal.kernel.util.Validator"%>

<%
ThemeDisplay themeDisplay = (ThemeDisplay) request.getAttribute(WebKeys.THEME_DISPLAY);
String noticeNumber = StringPool.BLANK;
String charts = StringPool.BLANK;
String edition = StringPool.BLANK;
String fileEntryId =StringPool.BLANK;
if (Validator.isNotNull(request.getAttribute("noticeNum"))) {
    noticeNumber = (String) request.getAttribute("noticeNum");
}
if (Validator.isNotNull(request.getAttribute("charts"))) {
    charts = (String) request.getAttribute("charts");
}
if (Validator.isNotNull(request.getAttribute("edition"))) {
    edition = (String) request.getAttribute("edition");
}
if (Validator.isNotNull(request.getAttribute("fileEntryId"))) {
    fileEntryId = (String) request.getAttribute("fileEntryId");
}
%>
<%
String cleanStringForChart = charts.replace("[", "").replace("]", "");
String pdfFileUrl ="";
FileEntry pdffileEntry = null;
try{
	  pdffileEntry = DLAppLocalServiceUtil.getFileEntry(Long.valueOf(fileEntryId));
	  pdfFileUrl = DLURLHelperUtil.getPreviewURL(pdffileEntry, pdffileEntry.getFileVersion(), themeDisplay,
				StringPool.BLANK, false, true);
	  }catch(Exception e){
	   System.out.println("FileEntry-----------ERROR---------"+e.getMessage());
	  }
%>
<table id="search-By_notice"
	class="show-quick-actions-on-hover table table-autofit table-list table-nowrap">
	<thead>
		<tr>
			<th><span class="inline-item">Notice No.</span></th>
			<th><span class="inline-item">Edition</span></th>
			<th><span class="inline-item">Charts</span></th>
			<th><span class="inline-item">PDf</span></th>
		</tr>
	</thead>
	<tbody>
		<tr>
			<td><%=Validator.isNotNull(noticeNumber) ? noticeNumber : ""%></td>
			<td><%=Validator.isNotNull(edition)?edition:""%></td>
			<td><%=Validator.isNotNull(cleanStringForChart)?cleanStringForChart:""%></td>
			<td><a target="_blank" href="<%=Validator.isNotNull(pdfFileUrl)?pdfFileUrl:"javascript:void(0)" %>">
			<img width="30" src="https://hydrobharat.gov.in/wp-content/themes/nho/images/file.png"></a></td>
		</tr>
	</tbody>
</table>
<script type="text/javascript">
	$(document).ready(function() {
		$('#search-By_notice').DataTable();
	});
</script>