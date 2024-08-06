<%@page import="com.nho.service.service.IndiaWinsNavareaLocalServiceUtil"%>
<%@page import="com.nho.service.model.IndiaWinsNavarea"%>
<%@page import="com.nho.service.service.IndiaWinsNavtexLocalServiceUtil"%>
<%@page import="com.nho.service.model.IndiaWinsNavtex"%>
<%@page import="java.util.ArrayList"%>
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
String chartNum= data.getChartNo();
System.out.println("chartNum*****"+chartNum);

List<OcEnc> dataOfOcEnc=null;
OcEnc dataForFetchValueInOcEnc=null;
ArrayList<OcEnc> dataOfArayListInOcEnc =new ArrayList<OcEnc>();
try{
	dataOfOcEnc=OcEncLocalServiceUtil.getOcEnc_byChartNum(chartNum);
	System.out.println("dataOfOcEnc****"+dataOfOcEnc);
	}catch(Exception e){
	e.printStackTrace();
}
System.out.println("dataForFetchValueInOcEnc****"+dataForFetchValueInOcEnc);
dataOfArayListInOcEnc.add(dataForFetchValueInOcEnc);

List<IndiaWinsTAndPNotices> dataOfPandTnotices=null;
IndiaWinsTAndPNotices dataForFetchValues=null;
ArrayList<IndiaWinsTAndPNotices> dataOfArayList =new ArrayList<IndiaWinsTAndPNotices>();
try{
	dataOfPandTnotices=IndiaWinsTAndPNoticesLocalServiceUtil.getIndiaWinsTAndPNoticeses(-1, -1);
}catch(Exception e){
}
for(IndiaWinsTAndPNotices PandT:dataOfPandTnotices ){
	String arrayList=PandT.getCharts();
	String cleanString = arrayList.replace("[", "").replace("]", "");
	System.out.println(cleanString);
	String[] values=cleanString.split(",");
     for(String value:values){
    	 String numberWithoutQuotes = value.replace("\"", "");
    	 if(numberWithoutQuotes.contains(String.valueOf(primaryKey))){
    		 try{
    		 dataForFetchValues=IndiaWinsTAndPNoticesLocalServiceUtil.getTandPData_byChartNumAndId(arrayList,PandT.getIndiaWinsTAndPNoticesId());
    		 dataOfArayList.add(dataForFetchValues);
    		 }catch(Exception e){
    		 }
    	 }
     }
}
List<IndiaWinsNavtex> dataOfNavtexs=null;
IndiaWinsNavtex fetchValuesOfNavtex=null;
ArrayList<IndiaWinsNavtex> convertIntoArrayListOfNavtex =new ArrayList<IndiaWinsNavtex>();
try{
	dataOfNavtexs=IndiaWinsNavtexLocalServiceUtil.getIndiaWinsNavtexes(-1, -1);
}catch(Exception e){
}
for(IndiaWinsNavtex navtexData:dataOfNavtexs ){
	String arrayListInNavtex=navtexData.getCharts();
	String cleanStringInNavtex = arrayListInNavtex.replace("[", "").replace("]", "");
	String[] valuesOfNavtex=cleanStringInNavtex.split(",");
     for(String valueOfNavtex:valuesOfNavtex){
    	 String numberWithoutQuotesInNavtex = valueOfNavtex.replace("\"", "");
    	 if(numberWithoutQuotesInNavtex.contains(String.valueOf(primaryKey))){
    		 try{
    			fetchValuesOfNavtex=IndiaWinsNavtexLocalServiceUtil.getNavtexData_byChartNumAndId(arrayListInNavtex, navtexData.getIndiaWinsNavtexId());
    			convertIntoArrayListOfNavtex.add(fetchValuesOfNavtex);
    		 }catch(Exception e){
    		 }
    	 }
     }
}

List<IndiaWinsNavarea> dataOfNavarea=null;
IndiaWinsNavarea fetchValuesOfNavarea=null;
ArrayList<IndiaWinsNavarea> convertIntoArrayListOfNavarea =new ArrayList<IndiaWinsNavarea>();
try{
	dataOfNavarea=IndiaWinsNavareaLocalServiceUtil.getIndiaWinsNavareas(-1, -1);
}catch(Exception e){
}
for(IndiaWinsNavarea navareaData:dataOfNavarea ){
	String arrayListInNavarea=navareaData.getCharts();
	String cleanStringInNavarea = arrayListInNavarea.replace("[", "").replace("]", "");
	String[] valuesOfNavarea=cleanStringInNavarea.split(",");
     for(String valueOfNavarea:valuesOfNavarea){
    	 String numberWithoutQuotesInNavarea = valueOfNavarea.replace("\"", "");
    	 if(numberWithoutQuotesInNavarea.contains(String.valueOf(primaryKey))){
    		 try{
    			 fetchValuesOfNavarea=IndiaWinsNavareaLocalServiceUtil.getNavareaData_byChartNumAndId(arrayListInNavarea, navareaData.getIndiaWinsNavareaId());
    			 convertIntoArrayListOfNavarea.add(fetchValuesOfNavarea);
    		 }catch(Exception e){
    			 e.printStackTrace();
    		 }
    	 }
     }
}
%>