<%@page import="com.nho.service.model.OcChart"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="com.liferay.portal.kernel.util.Validator"%>
<%@page import="java.util.List"%>
<style>
label {
    display: block;
    margin-bottom: 8px;
    font-weight: bold;
}
</style>
<h2 class="heading-color py-3">Indiawins Navtex Details</h2>
<% 
try{
for(IndiaWinsNavtex navtexData :convertIntoArrayListOfNavtex){
	
	System.out.println("navtexData in Qr module****"+navtexData.getBChar());
%>
    <div class="chart detail">
        <div id="chart_detail_box" class="postbox ">
            <div class="inside">
            <div id="chart_detail-table">
                <div class="row clearfix">
                </div>
                <div class="row clearfix">
                    <div class="col-sm-3">
                         <label for="dtg">Feature</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=Validator.isNotNull(navtexData)&&Validator.isNotNull(navtexData.getFeature())?navtexData.getFeature():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                         <label for="dtg">Type</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=Validator.isNotNull(navtexData)&&Validator.isNotNull(navtexData.getTypeOfNavTex())?navtexData.getTypeOfNavTex():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                    
                    <div class="col-sm-3">
                        <label for="date">Date</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=navtexData!=null&&navtexData.getDateOfCreation()!=null?new SimpleDateFormat("yyyy-MM-dd").format(navtexData.getDateOfCreation()):StringPool.BLANK %>" class="code" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">B-char</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=Validator.isNotNull(navtexData)&&Validator.isNotNull(navtexData.getBChar())?navtexData.getBChar():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Identifier</label>
                        <div class="form-group form-float">
                            <input id="itnNum" name="itnNum" type="text" style="width: 100%" value="<%=Validator.isNotNull(navtexData)&&Validator.isNotNull(navtexData.getIdentifier())?navtexData.getIdentifier():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Station</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=Validator.isNotNull(navtexData)&&Validator.isNotNull(navtexData.getStation())?navtexData.getStation():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                </div>
                 <div class="row clearfix">
                    <div class="col-sm-3">
                        <label for="date">Place</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=Validator.isNotNull(navtexData)&&Validator.isNotNull(navtexData.getPlace())?navtexData.getPlace():"" %>" class="code" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Message</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=Validator.isNotNull(navtexData)&&Validator.isNotNull(navtexData.getMessage())?navtexData.getMessage():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                     <div class="col-sm-3">
                        <label for="date">status</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=Validator.isNotNull(navtexData)&&Validator.isNotNull(navtexData.getStatusofNavtex())?navtexData.getStatusofNavtex():"" %>" class="code" readonly>
                        </div>
                    </div>
                </div>
            </div>
            </div>
        </div>
    </div>
    <%}}catch(Exception e){
    	}%>
    