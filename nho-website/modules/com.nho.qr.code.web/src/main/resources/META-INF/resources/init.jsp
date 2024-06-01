<%@page import="java.util.Arrays"%>
<%@page import="java.util.List"%>
<%@page import="com.nho.service.service.IndiaWinsTAndPNoticesLocalServiceUtil"%>
<%@page import="com.nho.service.model.IndiaWinsTAndPNotices"%>
<%@page import="com.nho.service.service.OcEncLocalServiceUtil"%>
<%@page import="com.nho.service.model.OcEnc"%>
<%@page import="com.nho.service.service.OcChartLocalServiceUtil"%>
<%@page import="com.nho.service.model.OcChart"%>
<%@page import="com.liferay.portal.kernel.util.PortalUtil"%>
<%@page import="com.liferay.portal.kernel.util.ParamUtil"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%@ taglib uri="http://java.sun.com/portlet_2_0" prefix="portlet" %>

<%@ taglib uri="http://liferay.com/tld/aui" prefix="aui" %><%@
taglib uri="http://liferay.com/tld/portlet" prefix="liferay-portlet" %><%@
taglib uri="http://liferay.com/tld/theme" prefix="liferay-theme" %><%@
taglib uri="http://liferay.com/tld/ui" prefix="liferay-ui" %>

<liferay-theme:defineObjects />

<portlet:defineObjects />

<%
long primaryKey = 0;
HttpServletRequest httpServletRequest = PortalUtil.getOriginalServletRequest(request);
primaryKey = Long.valueOf(httpServletRequest.getParameter("chartId"));
System.out.println("chartId*************"+primaryKey);

OcChart data=null;
try{
data=OcChartLocalServiceUtil.getOcChart(primaryKey);
}catch(Exception e){
	e.printStackTrace();
}
String chartnum= data.getChartNo();

OcEnc dataOfOcEnc=null;
try{
dataOfOcEnc=OcEncLocalServiceUtil.getOcEncData_byChartNum(chartnum);
}catch(Exception e){
	e.printStackTrace();
}

List<IndiaWinsTAndPNotices> dataOfPandTnotices=null;
List<IndiaWinsTAndPNotices> dataForFetchValues=null;
try{
	dataOfPandTnotices=IndiaWinsTAndPNoticesLocalServiceUtil.getIndiaWinsTAndPNoticeses(-1, -1);
	System.out.println("dataOfPandTnotices********"+dataOfPandTnotices);
}catch(Exception e){
}
	for(IndiaWinsTAndPNotices PandT:dataOfPandTnotices ){
		String arrayList=PandT.getCharts();
		String cleanString = arrayList.replace("[", "").replace("]", "");
		System.out.println(cleanString);
		String[] values = cleanString.split("\",\"");
		 for (String value : values) {
			 System.out.println("value****"+value);
	         if(value.equals(primaryKey)){
	  dataForFetchValues=IndiaWinsTAndPNoticesLocalServiceUtil.getTandPNoticeData_byChartNum(String.valueOf(primaryKey));
	  System.out.println("dataForFetchValues***********"+dataForFetchValues);
	         }
	      }
	}
%>
