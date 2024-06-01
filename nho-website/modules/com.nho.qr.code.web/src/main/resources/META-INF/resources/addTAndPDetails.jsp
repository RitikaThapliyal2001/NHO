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
<h2 class="heading-color py-3">Chart Details</h2>
    <div class="chart detail">
        <div id="chart_detail_box" class="postbox ">
            <div class="inside">
            <div id="chart_detail-table">
                <div class="row clearfix">
                </div>
                <div class="row clearfix">
                    <div class="col-sm-3">
                        <label for="date">Date</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getName())?data.getName():"" %>" class="code" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Identifier</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getScale())?data.getScale():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Source</label>
                        <div class="form-group form-float">
                            <input id="itnNum" name="itnNum" type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getIntValue())?data.getIntValue():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Place</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getGeneralArea())?data.getGeneralArea():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                </div>
                 <div class="row clearfix">
                    <div class="col-sm-3">
                        <label for="date">Other Charts</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="" class="code" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Notice</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getReprint())?data.getReprint():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                        
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Message</label>
                        <div class="form-group form-float">
                            <input id="chart_Coordinates" name="chart_Coordinates" type="text" style="width: 100%" value="" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                </div>
            </div>
            </div>
        </div>
    </div>