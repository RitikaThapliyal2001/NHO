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
                        <label for="date">Chart Number</label>
                        <div class="form-group form-float">
                            <input type="text" style="width: 100%" value="<%=Validator.isNotNull(data.getChartNo())&&Validator.isNotNull(data.getChartNo())?data.getChartNo():"" %>" class="code" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="date">INT</label>
                        <div class="form-group form-float">
                            <input id="chartName" name="chartName" type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getIntValue())?data.getIntValue():"" %>" class="code" readonly>
                        </div>
                    </div>
                     <div class="col-sm-3">
                        <label for="date">Folio</label>
                        <div class="form-group form-float">
                            <input type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getFolio())?data.getFolio():"" %>" class="code" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="date">Chart Name</label>
                        <div class="form-group form-float">
                            <input id="chartName" name="chartName" type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getName())?data.getName():"" %>" class="code" readonly>
                        </div>
                    </div>
                      <div class="col-sm-3">
                        <label for="date">Category</label>
                        <div class="form-group form-float">
                            <input type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getCategory())?data.getCategory():"" %>" class="code" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">General Area</label>
                        <div class="form-group form-float">
                            <input id="generalArea" name="generalArea" type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getGeneralArea())?data.getGeneralArea():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Date of publication</label>
                        <div class="form-group form-float">
                            <input id="generalArea" name="generalArea" type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getDpub())?new SimpleDateFormat("yyyy-MM-dd").format(data.getDpub()):"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Reprint</label>
                        <div class="form-group form-float">
                            <input type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getReprint())?data.getReprint():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                     <div class="col-sm-3">
                        <label for="dtg">Edition</label>
                        <div class="form-group form-float">
                            <input type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getEdition())?data.getEdition():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                     <div class="col-sm-3">
                        <label for="dtg">Scale</label>
                        <div class="form-group form-float">
                            <input type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getScale())?data.getScale():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">ENC</label>
                        <div class="form-group form-float">
                            <input type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getEnc())?data.getEnc():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Lat From</label>
                        <div class="form-group form-float">
                            <input type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getLatFrom())?data.getLatFrom():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Long From</label>
                        <div class="form-group form-float">
                            <input type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getLongFrom())?data.getLongFrom():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Lat To</label>
                        <div class="form-group form-float">
                            <input type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getLatTo())?data.getLatTo():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                      <div class="col-sm-3">
                        <label for="dtg">Long To</label>
                        <div class="form-group form-float">
                            <input type="text" style="width: 100%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getLongTo())?data.getLongTo():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                </div>
            </div>
            </div>
        </div>
    </div>