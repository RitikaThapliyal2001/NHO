<%@page import="com.google.gson.Gson"%>
<%@page import="java.util.Arrays"%>
<%@page import="com.liferay.portal.kernel.json.JSONObject"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.HashMap"%>
<%@page import="java.util.Map"%>
<%@page import="com.liferay.portal.kernel.json.JSONFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.util.WebKeys"%>
<%@page import="com.liferay.portal.kernel.theme.ThemeDisplay"%>
<%@page import="com.liferay.document.library.util.DLURLHelperUtil"%>
<%@page
	import="com.liferay.document.library.kernel.service.DLAppLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.repository.model.FileEntry"%>
<%@page import="java.util.List"%>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="com.liferay.portal.kernel.json.JSONArray"%>
<%@page import="com.liferay.portal.kernel.util.Validator"%>

<%
	ThemeDisplay themeDisplay = (ThemeDisplay) request.getAttribute(WebKeys.THEME_DISPLAY);
	String gettingValueInFormOfJson = StringPool.BLANK;
	String chartNumber = StringPool.BLANK;
	if (Validator.isNotNull(request.getAttribute("chartNumber"))) {
		chartNumber = (String) request.getAttribute("chartNumber");
	}
%>
<table id="search-By_charts"
	class="show-quick-actions-on-hover table table-autofit table-list table-nowrap">
	<thead>
		<tr>
			<th><span class="inline-item">Chart No.</span></th>
			<th><span class="inline-item">Year</span></th>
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
						System.out.println(concatenatedString);
						System.out.println("notices**" + notices);
			%>
			<td><%=Validator.isNotNull(chartNumber) ? chartNumber : ""%></td>
			<td><%=Validator.isNotNull(year)?year:""%></td>
			<td><%=Validator.isNotNull(concatenatedString)?concatenatedString:""%></td>
		</tr>
		<%
			}
			}
		%>
	</tbody>
</table>
<script type="text/javascript">
	$(document).ready(function() {
		$('#search-By_charts').DataTable();
	});
</script>
