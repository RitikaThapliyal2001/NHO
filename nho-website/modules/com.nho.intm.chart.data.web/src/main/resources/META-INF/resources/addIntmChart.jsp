<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.liferay.portal.kernel.util.Validator"%>
<%@page import="com.nho.service.model.IntmChartInt"%>
<%@ include file="/init.jsp" %>
<portlet:resourceURL var="chartIntDataUrl" id="/chart/int/data"></portlet:resourceURL>
<%
IntmChartInt data=null;
if(Validator.isNotNull(request.getAttribute("data"))){
    data=(IntmChartInt)request.getAttribute("data");
} %>

<style>
    .chart-int-form-container {
        padding: 2rem;
        margin-bottom: 2rem;
    }
    
    .chart-int-form-header {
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
    
    select.form-control {
        height: calc(2.25rem + 2px);
    }
    
    @media (max-width: 767px) {
        .form-col {
            flex: 0 0 100%;
            max-width: 100%;
        }
    }
</style>

<div class="chart-int-form-container">
    <h2 class="chart-int-form-header">CHART INT Data</h2>
    
    <div class="form-row">
        <!-- Chart No -->
        <div class="form-group form-col">
            <label for="chart_no" class="form-label">Chart No*</label>
            <input type="text" class="form-control" id="chart_no" name="chart_no" 
                   value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getChartNum())?data.getChartNum():""%>"
                   placeholder="Chart No">
            <div class="validation-error" id="chartNoValidation">Please Enter Chart No</div>
        </div>
        
        <!-- INT No -->
        <div class="form-group form-col">
            <label for="int_no" class="form-label">INT No*</label>
            <input type="text" class="form-control" id="int_no" name="int_no" 
                   value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getIntNum())?data.getIntNum():""%>"
                   placeholder="INT No">
            <div class="validation-error" id="intNumValidation">Please Enter INT No</div>
        </div>
        
        <!-- Edition Title -->
        <div class="form-group form-col">
            <label for="edition" class="form-label">Edition Title*</label>
            <input type="text" class="form-control" id="edition" name="edition" 
                   value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getEditionTitle())?data.getEditionTitle():""%>"
                   placeholder="Edition Title">
            <div class="validation-error" id="editionTitleValidation">Please Enter Edition Title</div>
        </div>
        
        <!-- Published On -->
        <div class="form-group form-col">
            <label for="edate" class="form-label">Published On*</label>
            <input type="date" class="form-control" id="edate" name="edate" 
                   value="<%=data!=null&&data.getPublishedOn()!=null?new SimpleDateFormat("yyyy-MM-dd").format(data.getPublishedOn()):StringPool.BLANK %>"
                   placeholder="Published On">
            <div class="validation-error" id="publishedOnValidation">Please Enter Published On Date</div>
        </div>
        
        <!-- Status -->
        <div class="form-group form-col">
            <label for="status" class="form-label">Status</label>
            <select class="form-control" id="status" name="status">
                <option value="1"<%=data!=null &&data.getStatusInChartInt().equals("1")?"selected":""%>>Activate</option>
                <option value="0"<%=data!=null &&data.getStatusInChartInt().equals("0")?"selected":""%>>Deactivate</option>
            </select>
        </div>
        
        <!-- Buttons -->
        <div class="form-group form-col">
            <div class="btn-group">
                <% if (data == null) { %>
                    <button type="button" class="btn btn-primary" 
                            onclick="chartIntData('<%=Validator.isNotNull(data) && Validator.isNotNull(data.getIntmChartIntId())
                            ? data.getIntmChartIntId()
                            : ""%>');">
                        Save
                    </button>
                <% } else { %>
                    <button type="button" class="btn btn-primary" 
                            onclick="chartIntData('<%=Validator.isNotNull(data) && Validator.isNotNull(data.getIntmChartIntId())
                            ? data.getIntmChartIntId()
                            : ""%>');">
                        Update
                    </button>
                    <button type="button" class="btn btn-secondary" id="intmChartDataCancle">Cancel</button>
                <% } %>
            </div>
        </div>
    </div>
</div>

<script>
/*for fetch the value from jQuery for backend ritika thapliyal*/
function chartIntData(intmChartIntId){
    chartNum= $("#chart_no").val();
    intNum= $("#int_no").val();
    editionTitle= $("#edition").val();
    publishedOn= $("#edate").val();
    status=$("#status").val();
    submitForm= true;
    
    // Reset validation
    $(".form-control").removeClass("is-invalid");
    $(".validation-error").hide();
    
    if(!chartNum){
        $("#chart_no").addClass("is-invalid");
        $("#chartNoValidation").show();
        $("#chart_no").focus();
        submitForm= false;
    }
    if(!intNum){
        $("#int_no").addClass("is-invalid");
        $("#intNumValidation").show();
        if(submitForm) $("#int_no").focus();
        submitForm= false;
    }
    if(!editionTitle){
        $("#edition").addClass("is-invalid");
        $("#editionTitleValidation").show();
        if(submitForm) $("#edition").focus();
        submitForm= false;
    }
    if(!publishedOn){
        $("#edate").addClass("is-invalid");
        $("#publishedOnValidation").show();
        if(submitForm) $("#edate").focus();
        submitForm= false;
    }
    
    if(submitForm){
        $.ajax({
            type: "POST",
            url: "${chartIntDataUrl}",
            data: {
                "<portlet:namespace/>chartNum": chartNum,
                "<portlet:namespace/>intNum": intNum,
                "<portlet:namespace/>editionTitle": editionTitle,
                "<portlet:namespace/>publishedOn": publishedOn,
                "<portlet:namespace/>status": status,
                "<portlet:namespace/>intmChartIntId": intmChartIntId,
            },
            success: function (data) {
                $(".add-new-button").removeClass("hide");
                $(".chart-int-form-container").addClass("hide");
                $(".table-nowrap").removeClass("hide");
                window.location.reload();
            },
        });
    }
}

$("#intmChartDataCancle").click(function () {
    window.location.reload();
});
</script>