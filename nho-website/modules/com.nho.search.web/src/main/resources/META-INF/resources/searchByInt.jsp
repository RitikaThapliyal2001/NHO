<%@page import="java.util.Map"%>
<%@page import="java.util.List"%>
<%@page import="java.util.HashMap"%>
<%@page import="com.liferay.portal.kernel.theme.ThemeDisplay"%>
<%@page import="com.liferay.portal.kernel.util.WebKeys"%>
<%@page import="com.liferay.document.library.util.DLURLHelperUtil"%>
<%@page
	import="com.liferay.document.library.kernel.service.DLAppLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.repository.model.FileEntry"%>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="com.liferay.portal.kernel.util.Validator"%>

<%
	ThemeDisplay themeDisplay = (ThemeDisplay) request.getAttribute(WebKeys.THEME_DISPLAY);
	String IntNumber = StringPool.BLANK;
	if (Validator.isNotNull(request.getAttribute("intNumber"))) {
		IntNumber = (String) request.getAttribute("intNumber");
	}
%>
<table id="search-By_int"
	class="show-quick-actions-on-hover table table-autofit table-list table-nowrap">
	<thead>
		<tr>
			 <th><span class="inline-item">Chart No.</span></th>
			 <th><span class="inline-item">year</span></th>
			 <th><span class="inline-item">Notices</span></th>
		</tr>
	</thead>
	<tbody>
	<%
			HashMap<String, List<String>> searchResultsMap = (HashMap<String, List<String>>) request
					.getAttribute("searchResults");
		%>
		<tr>
		<%
				if (searchResultsMap != null) {
					for (Map.Entry<String, List<String>> entry : searchResultsMap.entrySet()) {
						String year = entry.getKey();
						List<String> notices = entry.getValue();
						String concatenatedString = String.join(", ", notices);
						System.out.println("concatenatedString********"+concatenatedString);
			%>
			<td><%=Validator.isNotNull(IntNumber) ? "INT"+"("+IntNumber+")" : ""%></td>
			<td><%=Validator.isNotNull(year) ? year : ""%></td>
			<td><%=Validator.isNotNull(concatenatedString) ? concatenatedString : ""%></td>
		</tr>
		<%
		}}
		%>
	</tbody>
</table>
<script type="text/javascript">
	$(document).ready(function() {
		$('#search-By_int').DataTable();
	});
</script>