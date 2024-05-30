<%@page import="com.nho.service.service.OcChartLocalServiceUtil"%>
<%@page import="com.nho.service.model.OcChart"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="com.liferay.portal.kernel.util.Validator"%>
<%@page import="java.util.List"%>
<%
OcChart data=null;
data=OcChartLocalServiceUtil.getOcChart(primaryKey);
System.out.println("data*******"+data);
 %>
<style>
label {
    display: block;
    margin-bottom: 8px;
    font-weight: bold;
}
</style>
<h2 class="heading-color">CHART DETAILS</h2>
    <div class="chart detail">
        <div id="chart_detail_box" class="postbox ">
            <div class="inside">
            <div id="chart_detail-table">
                <div class="row clearfix">
                </div>
                <div class="row clearfix">
                    <div class="col-sm-3">
                        <label for="date">Chart Name</label>
                        <div class="form-group form-float">
                            <input id="chartName" name="chartName" type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getName())?data.getName():"" %>" class="code">
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Chart Scale</label>
                        <div class="form-group form-float">
                            <input id="chartScale" name="chartScale" type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getScale())?data.getScale():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w">
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">INT No</label>
                        <div class="form-group form-float">
                            <input id="itnNum" name="itnNum" type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getIntValue())?data.getIntValue():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w">
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">General Area</label>
                        <div class="form-group form-float">
                            <input id="generalArea" name="generalArea" type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getGeneralArea())?data.getGeneralArea():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w">
                        </div>
                    </div>
                </div>
                 <div class="row clearfix">
                    <div class="col-sm-3">
                        <label for="date">Year of Publication</label>
                        <div class="form-group form-float">
                            <input id="yearOfPub" name="yearOfPub" type="text" style="width: 100%" value="" class="code">
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Reprint</label>
                        <div class="form-group form-float">
                            <input id="reprint" name="reprint" type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getReprint())?data.getReprint():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w">
                        </div>
                        
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Chart Coordinates</label>
                        <div class="form-group form-float">
                            <input id="chart_Coordinates" name="chart_Coordinates" type="text" style="width: 100%" value="" size="50" class="code" placeholder="" fdprocessedid="ch9x5w">
                        </div>
                    </div>
                </div>
            </div>
            </div>
        </div>
    </div>