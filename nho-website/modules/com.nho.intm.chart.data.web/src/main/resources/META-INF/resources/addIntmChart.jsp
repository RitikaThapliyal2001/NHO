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
.chart-int-top-heading {
	position: relative;
	min-width: 255px;
	box-shadow: 0 1px 1px rgba(0, 0, 0, .04);
	background: #fff;
	text-align: left;
}

.chart-int {
	margin: 0 auto;
	padding: 20px;
	border: 1px solid #ccc;
	border-radius: 5px;
}

  .nho-btn-group{
    gap:10px;        
    }

</style>

<div class="chart-int">
	<h2 class="chart-int-top-heading">CHART INT Data</h2>
		<div id="hb_enc_form_meta_box" class="postbox">
			<div class="inside">

				<div class="row">
					<div class="col-6">

						<label for="chartr_no">Chart No*</label> <input id="chart_no"
							name="chart_no" type="text" style="width: 95%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getChartNum())?data.getChartNum():""%>" size="50"
							class="code" placeholder="Chart No" fdprocessedid="4neohg"><input
							name="act" id="act" type="hidden">
							 <p class="tab-form-sub-heading fieldAlert hide" id="chartNoValidation" style="color: red;">Please Enter ChartNo</p>

					</div>
					<div class="col-6">


						<label for="int_no">INT No*</label> <input id="int_no"
							name="int_no" type="text" style="width: 95%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getIntNum())?data.getIntNum():""%>" size="50"
							class="code" placeholder="INT No" fdprocessedid="e0eqxi">
							<p class="tab-form-sub-heading fieldAlert hide" id="intNumValidation" style="color: red;">Please Enter ChartNo</p>

					</div>
					<div class="col-6">

						<label for="edition">Edition Title*</label> <input id="edition"
							name="edition" type="text" style="width: 95%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getEditionTitle())?data.getEditionTitle():""%>" size="50"
							class="code" placeholder="Edition Title" fdprocessedid="u64nyo">
							<p class="tab-form-sub-heading fieldAlert hide" id="editionTitleValidation" style="color: red;">Please Enter Edition Title</p>

					</div>
					<div class="col-6">


						<label for="edate">Published On*</label> <input id="edate"
							name="edate" type="date" style="width: 95%" value="<%=data!=null&&data.getPublishedOn()!=null?new SimpleDateFormat("yyyy-MM-dd").format(data.getPublishedOn()):StringPool.BLANK %>"
							size="50" class="code" placeholder="Published On"
							fdprocessedid="ult11">
							<p class="tab-form-sub-heading fieldAlert hide" id="publishedOnValidation" style="color: red;">Please Enter Published On Date</p>

					</div>
					<div class="col-6">

						<label for="status">Status</label> <select id="status"
							name="status" style="width: 95%" fdprocessedid="sedw2e">
							<option value="1"<%=data!=null &&data.getStatusInChartInt().equals("1")?"selected":""%>>Activate</option>
							<option value="0"<%=data!=null &&data.getStatusInChartInt().equals("0")?"selected":""%>>Deactivate</option>
						</select>

					</div>
				<div class="col-6">
					<%
						if (data == null) {
					%>
					<button type="submit" value="Save" id="submit"
						onClick="chartIntData('<%=Validator.isNotNull(data) && Validator.isNotNull(data.getIntmChartIntId())
						? data.getIntmChartIntId()
						: ""%>');"
						class="btn btn-primary" name="submit" fdprocessedid="9osca">Save</button>
					<%}if (data != null) {
					%>
					<button type="submit" value="Save" id="submit"
						onClick="chartIntData('<%=Validator.isNotNull(data) && Validator.isNotNull(data.getIntmChartIntId())
						? data.getIntmChartIntId()
						: ""%>');"
						class="btn btn-primary" name="submit" fdprocessedid="9osca">Update</button>
					<button type="button" class="btn btn-primary sub"
						id="intmChartDataCancle">Cancel</button>
					<%
						}
					%>
				</div>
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
	if(!chartNum){
		$("#chartNoValidation").removeClass("hide");
		$("#chart_no").focus();
		submitForm= false;
	}else{
		$("#chartNoValidation").addClass("hide");
	}
	if(!intNum){
		$("#intNumValidation").removeClass("hide");
		$("#intNum").focus();
		submitForm= false;
	}else{
		$("#intNumValidation").addClass("hide");
	}
	if(!editionTitle){
		$("#editionTitleValidation").removeClass("hide");
		$("#edition").focus();
		submitForm= false;
	}else{
		$("#editionTitleValidation").addClass("hide");
	}
	if(!publishedOn){
		$("#publishedOnValidation").removeClass("hide");
		$("#edate").focus();
		submitForm= false;
	}else{
		$("#publishedOnValidation").addClass("hide");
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
	   $(".chart-int").addClass("hide");
	   $(".table-nowrap").removeClass("hide");
	   window.location.reload();
	    },});
}}

$("#intmChartDataCancle").click(function () {
	window.location.reload();
});
</script>