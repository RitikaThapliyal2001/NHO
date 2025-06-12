<%@page import="com.nho.service.service.OcChartLocalServiceUtil"%>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.nho.service.model.OcChart"%>
<%@ include file="/init.jsp" %>
<%@page import="com.liferay.portal.kernel.util.Validator"%>
<portlet:resourceURL var ="chartDataUrl" id="/chart/data"></portlet:resourceURL>

<%
OcChart ocChart=null;
if(Validator.isNotNull(request.getAttribute("data"))){
    ocChart=(OcChart)request.getAttribute("data");
} %>

<style>
    .chart-form-container {
        padding: 2rem;
        margin-bottom: 2rem;
    }
    
    .chart-form-header {
        color: #2c3e50;
        font-weight: 600;
        margin-bottom: 1.5rem;
        padding-bottom: 0.75rem;

    }
    
    .form-group {
        margin-bottom: 1.25rem;
    }
    
    .form-label {
        display: block;
        margin-bottom: 0.5rem;
        font-weight: 500;
        color: #4a5568;
    }
    
    .form-control {
        width: 100%;
        padding: 0.625rem 0.75rem;
        font-size: 0.875rem;
        line-height: 1.5;
        color: #4a5568;
        background-color: #fff;
        background-clip: padding-box;
        border: 1px solid #e2e8f0;
        border-radius: 0.375rem;
        transition: border-color 0.15s ease-in-out, box-shadow 0.15s ease-in-out;
    }
    
    .form-control:focus {
        color: #4a5568;
        background-color: #fff;
        border-color: #4299e1;
        outline: 0;
        box-shadow: 0 0 0 3px rgba(66, 153, 225, 0.2);
    }
    
    .btn {
        display: inline-flex;
        align-items: center;
        justify-content: center;
        padding: 0.625rem 1.25rem;
        border-radius: 0.375rem;
        font-weight: 500;
        font-size: 0.875rem;
        line-height: 1.5;
        cursor: pointer;
        transition: all 0.15s ease-in-out;
    }
    
    .btn-primary {
        color: #fff;
        background-color: #002E72;
        border: 1px solid #002E72;
    }
    
    .btn-primary:hover {
        background-color: #00235d;
        border-color: #001a47;
    }
    
    .btn-secondary {
        color: #2d3748;
        background-color: #edf2f7;
        border: 1px solid #e2e8f0;
    }
    
    .btn-secondary:hover {
        background-color: #e2e8f0;
    }
    
    .btn-group {
        display: flex;
        gap: 0.75rem;
        margin-top: 1.5rem;
    }
    
    .validation-error {
        margin-top: 0.25rem;
        font-size: 0.75rem;
        color: #e53e3e;
        display: none;
    }
    
    .is-invalid {
        border-color: #e53e3e;
    }
    
    .is-invalid:focus {
        border-color: #e53e3e;
        box-shadow: 0 0 0 3px rgba(229, 62, 62, 0.2);
    }
    
    @media (min-width: 768px) {
        .form-row {
            display: flex;
            flex-wrap: wrap;
            margin-right: -0.75rem;
            margin-left: -0.75rem;
        }
        
        .form-col {
            flex: 0 0 50%;
            max-width: 50%;
            padding-right: 0.75rem;
            padding-left: 0.75rem;
        }
    }
</style>

<div class="chart-form-container">
    <h2 class="chart-form-header">Chart Data</h2>
    
    <div class="form-row">
        <!-- Chart Number -->
        <div class="form-group form-col">
            <label for="ChartNo" class="form-label">Chart Number*</label>
            <input type="number" class="form-control" id="ChartNo" name="ChartNo" 
                   value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getChartNo())?ocChart.getChartNo():""%>" 
                   placeholder="Enter Chart Number">
            <div class="validation-error" id="chartNumValidation">Please enter Chart Number</div>
        </div>
        
        <!-- INT -->
        <div class="form-group form-col">
            <label for="INT" class="form-label">INT</label>
            <input type="number" class="form-control" id="INT" name="INT" 
                   value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getIntValue())?ocChart.getIntValue():""%>" 
                   placeholder="Enter INT">
        </div>
        
        <!-- Folio -->
        <div class="form-group form-col">
            <label for="Folio" class="form-label">Folio</label>
            <input type="number" class="form-control" id="Folio" name="Folio" 
                   value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getFolio())?ocChart.getFolio():""%>" 
                   placeholder="Enter Folio">
        </div>
        
        <!-- Name -->
        <div class="form-group form-col">
            <label for="name" class="form-label">Name*</label>
            <input type="text" class="form-control" id="name" name="name" 
                   value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getName())?ocChart.getName():""%>" 
                   placeholder="Enter Name">
            <div class="validation-error" id="nameValidation">Please enter Name</div>
        </div>
        
        <!-- Category -->
        <div class="form-group form-col">
            <label for="Cat" class="form-label">Category</label>
            <input type="text" class="form-control" id="Cat" name="Cat" 
                   value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getCategory())?ocChart.getCategory():""%>" 
                   placeholder="Enter Category">
        </div>
        
        <!-- General Area -->
        <div class="form-group form-col">
            <label for="general" class="form-label">General Area*</label>
            <input type="text" class="form-control" id="general" name="general" 
                   value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getGeneralArea())?ocChart.getGeneralArea():""%>" 
                   placeholder="Enter General Area">
            <div class="validation-error" id="generalAreaValidation">Please enter General Area</div>
        </div>
        
        <!-- Date of Publication -->
        <div class="form-group form-col">
            <label for="Dpub" class="form-label">Date of Publication*</label>
            <input type="date" class="form-control" id="Dpub" name="Dpub" 
                   value="<%=ocChart!=null&&ocChart.getDpub()!=null?new SimpleDateFormat("yyyy-MM-dd").format(ocChart.getDpub()):StringPool.BLANK %>">
            <div class="validation-error" id="dateOfPubValidation">Please enter Date of Publication</div>
        </div>
        
        <!-- Reprint -->
        <div class="form-group form-col">
            <label for="Reprint" class="form-label">Reprint</label>
            <input type="text" class="form-control" id="Reprint" name="Reprint" 
                   value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getReprint())?ocChart.getReprint():""%>" 
                   placeholder="Enter Reprint">
        </div>
        
        <!-- Edition -->
        <div class="form-group form-col">
            <label for="Edition" class="form-label">Edition</label>
            <input type="text" class="form-control" id="Edition" name="Edition" 
                   value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getEdition())?ocChart.getEdition():""%>" 
                   placeholder="Enter Edition">
        </div>
        
        <!-- Scale -->
        <div class="form-group form-col">
            <label for="Scale" class="form-label">Scale</label>
            <input type="number" class="form-control" id="Scale" name="Scale" 
                   value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getScale())?ocChart.getScale():""%>" 
                   placeholder="Enter Scale">
            <div class="validation-error" id="scaleValidation">Please enter Scale</div>
        </div>
        
        <!-- ENC -->
        <div class="form-group form-col">
            <label for="ENC" class="form-label">ENC</label>
            <input type="number" class="form-control" id="ENC" name="ENC" 
                   value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getEnc())?ocChart.getEnc():""%>" 
                   placeholder="Enter ENC">
        </div>
        
        <!-- Lat From -->
        <div class="form-group form-col">
            <label for="LatFrom" class="form-label">Lat From*</label>
            <input type="number" class="form-control" id="LatFrom" name="LatFrom" 
                   value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getLatFrom())?ocChart.getLatFrom():""%>" 
                   placeholder="Enter Lat From">
            <div class="validation-error" id="latFromValidation">Please enter Lat From</div>
        </div>
        
        <!-- Long From -->
        <div class="form-group form-col">
            <label for="LongFrom" class="form-label">Long From*</label>
            <input type="number" class="form-control" id="LongFrom" name="LongFrom" 
                   value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getLongFrom())?ocChart.getLongFrom():""%>" 
                   placeholder="Enter Long From">
            <div class="validation-error" id="longFromValidation">Please enter Long From</div>
        </div>
        
        <!-- Lat To -->
        <div class="form-group form-col">
            <label for="lat_to" class="form-label">Lat To*</label>
            <input type="number" class="form-control" id="lat_to" name="LatTo" 
                   value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getLatTo())?ocChart.getLatTo():""%>" 
                   placeholder="Enter Lat To">
            <div class="validation-error" id="latToValidation">Please enter Lat To</div>
        </div>
        
        <!-- Long To -->
        <div class="form-group form-col">
            <label for="long_to" class="form-label">Long To*</label>
            <input type="number" class="form-control" id="long_to" name="LongTo" 
                   value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getLongTo())?ocChart.getLongTo():""%>" 
                   placeholder="Enter Long To">
            <div class="validation-error" id="longToValidation">Please enter Long To</div>
        </div>
    </div>
    
    <!-- Form Actions -->
    <div class="btn-group">
        <% if(ocChart == null) { %>
            <button type="button" class="btn btn-primary" onclick="chartData('');">Save</button>
        <% } else { %>
            <button type="button" class="btn btn-primary" onclick="chartData('<%=Validator.isNotNull(ocChart) && Validator.isNotNull(ocChart.getOcChartId()) ? ocChart.getOcChartId() : ""%>');">
                Update
            </button>
            <button type="button" class="btn btn-secondary" id="chartDataCancle">Cancel</button>
        <% } %>
    </div>
</div>

<script>
function chartData(ocChartId){
    chartNum = $("#ChartNo").val();
    INT = $("#INT").val();
    folio = $("#Folio").val();
    name = $("#name").val();
    category = $("#Cat").val();
    generalArea = $("#general").val();
    Dpub = $("#Dpub").val();
    reprint = $("#Reprint").val();
    edition = $("#Edition").val();
    scale = $("#Scale").val();
    enc = $("#ENC").val();
    latFrom = $("#LatFrom").val();
    longFrom = $("#LongFrom").val();
    latTo = $("#lat_to").val();
    longTo = $("#long_to").val();
    submitForm = true;
    
    // Reset validation
    $(".form-control").removeClass("is-invalid");
    $(".validation-error").hide();
    
    if(!chartNum){
        $("#ChartNo").addClass("is-invalid");
        $("#chartNumValidation").show();
        $("#ChartNo").focus();
        submitForm = false;
    }
    if(!name){
        $("#name").addClass("is-invalid");
        $("#nameValidation").show();
        if(submitForm) $("#name").focus();
        submitForm = false;
    }
    if(!generalArea){
        $("#general").addClass("is-invalid");
        $("#generalAreaValidation").show();
        if(submitForm) $("#general").focus();
        submitForm = false;
    }
    if(!Dpub){
        $("#Dpub").addClass("is-invalid");
        $("#dateOfPubValidation").show();
        if(submitForm) $("#Dpub").focus();
        submitForm = false;
    }
    if(!scale){
        $("#Scale").addClass("is-invalid");
        $("#scaleValidation").show();
        if(submitForm) $("#Scale").focus();
        submitForm = false;
    }
    if(!latFrom){
        $("#LatFrom").addClass("is-invalid");
        $("#latFromValidation").show();
        if(submitForm) $("#LatFrom").focus();
        submitForm = false;
    }
    if(!longFrom){
        $("#LongFrom").addClass("is-invalid");
        $("#longFromValidation").show();
        if(submitForm) $("#LongFrom").focus();
        submitForm = false;
    }
    if(!latTo){
        $("#lat_to").addClass("is-invalid");
        $("#latToValidation").show();
        if(submitForm) $("#lat_to").focus();
        submitForm = false;
    }
    if(!longTo){
        $("#long_to").addClass("is-invalid");
        $("#longToValidation").show();
        if(submitForm) $("#long_to").focus();
        submitForm = false;
    }
    
    if(submitForm){
        $.ajax({
            type: "POST",
            url: "${chartDataUrl}",
            data: {
                "<portlet:namespace/>chartNum": chartNum,
                "<portlet:namespace/>INT": INT,
                "<portlet:namespace/>folio": folio,
                "<portlet:namespace/>name": name,
                "<portlet:namespace/>category": category,
                "<portlet:namespace/>generalArea": generalArea,
                "<portlet:namespace/>Dpub": Dpub,
                "<portlet:namespace/>reprint": reprint,
                "<portlet:namespace/>edition": edition,
                "<portlet:namespace/>scale": scale,
                "<portlet:namespace/>enc": enc,
                "<portlet:namespace/>latFrom": latFrom,
                "<portlet:namespace/>longFrom": longFrom,
                "<portlet:namespace/>latTo": latTo,
                "<portlet:namespace/>longTo": longTo,
                "<portlet:namespace/>ocChartId": ocChartId,
            },
            success: function(data) {
                $(".add-new-button").removeClass("hide");
                $(".chart-data").addClass("hide");
                $(".table-nowrap").removeClass("hide");
                window.location.reload();
            },
        });
    }
}

$("#chartDataCancle").click(function () {
    window.location.reload();
});
</script>