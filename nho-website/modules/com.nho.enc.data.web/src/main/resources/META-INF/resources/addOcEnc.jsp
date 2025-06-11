<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.liferay.portal.kernel.util.Validator"%>
<%@page import="com.nho.service.model.OcEnc"%>
<%@ include file="/init.jsp" %>
<portlet:resourceURL var ="encDataUrl" id="/enc/data/url"></portlet:resourceURL>
<%
OcEnc data=null;
if(Validator.isNotNull(request.getAttribute("data"))){
    data=(OcEnc)request.getAttribute("data");
} %>

<style>
    .enc-form-container {
        padding: 2rem;
        margin-bottom: 2rem;
    }
    
    .enc-form-header {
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
    
</style>

<div class="enc-form-container">
    <h2 class="enc-form-header">ENCs Data</h2>
    
    <div class="form-row">
        <!-- ENC Number -->
        <div class="form-group form-col">
            <label for="ENCNo" class="form-label">ENC Number*</label>
            <input type="text" class="form-control" id="ENCNo" name="ENCNo" 
                   value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getEncNum())?data.getEncNum():""%>" 
                   placeholder="Enter ENC Number">
            <div class="validation-error" id="encNumValidation">Please enter ENC Number</div>
        </div>
        
        <!-- Chart Number -->
        <div class="form-group form-col">
            <label for="ChartNo" class="form-label">Chart Number*</label>
            <input type="number" class="form-control" id="ChartNo" name="ChartNo" 
                   value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getChartNum())?data.getChartNum():""%>" 
                   placeholder="Enter Chart Number">
            <div class="validation-error" id="chartNumValidation">Please enter Chart Number</div>
        </div>
        
        <!-- Name -->
        <div class="form-group form-col">
            <label for="name" class="form-label">Name*</label>
            <input type="text" class="form-control" id="name" name="name" 
                   value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getName())?data.getName():""%>" 
                   placeholder="Enter Name">
            <div class="validation-error" id="nameValidation">Please enter Name</div>
        </div>
        
        <!-- Scale -->
        <div class="form-group form-col">
            <label for="Scale" class="form-label">Scale*</label>
            <input type="number" class="form-control" id="Scale" name="Scale" 
                   value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getScale())?data.getScale():""%>" 
                   placeholder="Enter Scale">
            <div class="validation-error" id="scaleValidation">Please enter Scale</div>
        </div>
        
        <!-- Date of Publication -->
        <div class="form-group form-col">
            <label for="Dpub" class="form-label">Date of Publication*</label>
            <input type="date" class="form-control" id="Dpub" name="Dpub" 
                   value="<%=data!=null&&data.getDpub()!=null?new SimpleDateFormat("yyyy-MM-dd").format(data.getDpub()):StringPool.BLANK %>">
            <div class="validation-error" id="dateOfPublicationValidation">Please enter Date of Publication</div>
        </div>
        
        <!-- Category -->
        <div class="form-group form-col">
            <label for="Cat" class="form-label">Category</label>
            <input type="text" class="form-control" id="Cat" name="Cat" 
                   value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getCategory())?data.getCategory():""%>" 
                   placeholder="Enter Category">
        </div>
        
        <!-- ENC -->
        <div class="form-group form-col">
            <label for="ENC" class="form-label">ENC</label>
            <input type="number" class="form-control" id="ENC" name="ENC" 
                   value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getEnc())?data.getEnc():""%>" 
                   placeholder="Enter ENC">
        </div>
        
        <!-- Lat From -->
        <div class="form-group form-col">
            <label for="LatFrom" class="form-label">Lat From*</label>
            <input type="number" class="form-control" id="LatFrom" name="LatFrom" 
                   value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getLatFrom())?data.getLatFrom():""%>" 
                   placeholder="Enter Lat From">
            <div class="validation-error" id="latFromValidation">Please enter Lat From</div>
        </div>
        
        <!-- Long From -->
        <div class="form-group form-col">
            <label for="LongFrom" class="form-label">Long From*</label>
            <input type="number" class="form-control" id="LongFrom" name="LongFrom" 
                   value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getLongFrom())?data.getLongFrom():""%>" 
                   placeholder="Enter Long From">
            <div class="validation-error" id="LongFromValidation">Please enter Long From</div>
        </div>
        
        <!-- Lat To -->
        <div class="form-group form-col">
            <label for="LatTo" class="form-label">Lat To*</label>
            <input type="number" class="form-control" id="LatTo" name="LatTo" 
                   value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getLatTo())?data.getLatTo():""%>" 
                   placeholder="Enter Lat To">
            <div class="validation-error" id="latToPublicationValidation">Please enter Lat To</div>
        </div>
        
        <!-- Long To -->
        <div class="form-group form-col">
            <label for="LongTo" class="form-label">Long To*</label>
            <input type="number" class="form-control" id="LongTo" name="LongTo" 
                   value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getLongTo())?data.getLongTo():""%>" 
                   placeholder="Enter Long To">
            <div class="validation-error" id="longToValidation">Please enter Long To</div>
        </div>
    </div>
    
    <!-- Form Actions -->
    <div class="btn-group">
        <% if(data == null) { %>
            <button type="button" class="btn btn-primary" onClick='encData("");'>Save</button>
        <% } else { %>
            <button type="button" class="btn btn-primary" onClick='encData("<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getOcEncId())?data.getOcEncId():""%>");'>Update</button>
            <button type="button" class="btn btn-secondary" id="encDataCancle">Cancel</button>
        <% } %>
    </div>
</div>

<script>
    /*for fetch the value from jQuery for backend ritika thapliyal*/
    function encData(ocEncId) {
        encNum = $("#ENCNo").val();
        chartNum = $("#ChartNo").val();
        name = $("#name").val();
        scale = $("#Scale").val();
        dpub = $("#Dpub").val();
        category = $("#Cat").val();
        enc = $("#ENC").val();
        latFrom = $("#LatFrom").val();
        longFrom = $("#LongFrom").val();
        latTo = $("#LatTo").val();
        longTo = $("#LongTo").val();
        submitForm = true;
        
        // Reset validation
        $(".form-control").removeClass("is-invalid");
        $(".validation-error").hide();
        
        if(!encNum){
            $("#ENCNo").addClass("is-invalid");
            $("#encNumValidation").show();
            $("#ENCNo").focus();
            submitForm = false;
        }
        if(!chartNum){
            $("#ChartNo").addClass("is-invalid");
            $("#chartNumValidation").show();
            if(submitForm) $("#ChartNo").focus();
            submitForm = false;
        }
        if(!name){
            $("#name").addClass("is-invalid");
            $("#nameValidation").show();
            if(submitForm) $("#name").focus();
            submitForm = false;
        }
        if(!scale){
            $("#Scale").addClass("is-invalid");
            $("#scaleValidation").show();
            if(submitForm) $("#Scale").focus();
            submitForm = false;
        }
        if(!dpub){
            $("#Dpub").addClass("is-invalid");
            $("#dateOfPublicationValidation").show();
            if(submitForm) $("#Dpub").focus();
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
            $("#LongFromValidation").show();
            if(submitForm) $("#LongFrom").focus();
            submitForm = false;
        }
        if(!latTo){
            $("#LatTo").addClass("is-invalid");
            $("#latToPublicationValidation").show();
            if(submitForm) $("#LatTo").focus();
            submitForm = false;
        }
        if(!longTo){
            $("#LongTo").addClass("is-invalid");
            $("#longToValidation").show();
            if(submitForm) $("#LongTo").focus();
            submitForm = false;
        }
        
        if(submitForm){
            $.ajax({
                type : "POST",
                url : "${encDataUrl}",
                data : {
                    "<portlet:namespace/>encNum" : encNum,
                    "<portlet:namespace/>chartNum" : chartNum,
                    "<portlet:namespace/>name" : name,
                    "<portlet:namespace/>scale" : scale,
                    "<portlet:namespace/>dpub" : dpub,
                    "<portlet:namespace/>category" : category,
                    "<portlet:namespace/>enc" : enc,
                    "<portlet:namespace/>latFrom" : latFrom,
                    "<portlet:namespace/>longFrom" : longFrom,
                    "<portlet:namespace/>latTo" : latTo,
                    "<portlet:namespace/>longTo" : longTo,
                    "<portlet:namespace/>ocEncId" : ocEncId,
                },
                success : function(data) {
                    $(".oc-encs").addClass("hide");
                    $(".table-nowrap").removeClass("hide");
                    $(".add-new-button").removeClass("hide");
                    window.location.reload();
                },
            });
        }
    }
    
    $("#encDataCancle").click(function () {
        window.location.reload();
    });
</script>