<%@page import="com.nho.service.service.OcChartLocalServiceUtil"%>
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
<h2 class="heading-color py-3">ENC Details</h2>
<% 
try{
for(OcEnc ocEncDatas :dataOfOcEnc){
	System.out.println("Oc Enc Details In QR module************"+ocEncDatas);
%>
    <div class="chart detail">
        <div id="chart_detail_box" class="postbox ">
            <div class="inside">
            <div id="chart_detail-table">
                <div class="row clearfix">
                </div>
                <div class="row clearfix">
                    <div class="col-sm-3">
                        <label for="date">ENC No</label>
                        <div class="form-group form-float">
                            <input id="" name="" style="width: 100%" value="<%=Validator.isNotNull(ocEncDatas)&&Validator.isNotNull(ocEncDatas.getEncNum())?ocEncDatas.getEncNum():"" %>" class="code" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Chart No</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=Validator.isNotNull(ocEncDatas)&&Validator.isNotNull(ocEncDatas.getChartNum())?ocEncDatas.getChartNum():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Name</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=Validator.isNotNull(ocEncDatas)&&Validator.isNotNull(ocEncDatas.getName())?ocEncDatas.getName():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Scale</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=Validator.isNotNull(ocEncDatas)&&Validator.isNotNull(ocEncDatas.getScale())?ocEncDatas.getScale():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                </div>
                 <div class="row clearfix">
                    <div class="col-sm-3">
                        <label for="date">Year of Publication</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=ocEncDatas!=null&&ocEncDatas.getDpub()!=null?new SimpleDateFormat("yyyy-MM-dd").format(ocEncDatas.getDpub()):StringPool.BLANK %>" class="code" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Category</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=Validator.isNotNull(ocEncDatas)&&Validator.isNotNull(ocEncDatas.getCategory())?ocEncDatas.getCategory():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                        
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Coordinates</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                </div>
            </div>
            </div>
        </div>
    </div>
    <%}}catch(Exception e){
 }%>