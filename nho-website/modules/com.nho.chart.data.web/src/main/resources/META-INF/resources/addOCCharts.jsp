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
    .nho-btn-group{
    gap:10px;        
    }
</style>

<div class="chart-data">
    <h2 class="chart-data-top-heading py-3 heading-color">Chart Data</h2>
        <div id="hb_enc_form_meta_box" class="postbox">
            <div class="inside">
            	<div class="row">
            	<div class="col-md-6">
            	<label for="ChartNo">ChartNo*</label>
            	<input id="ChartNo" name="ChartNo" type="number"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getChartNo())?ocChart.getChartNo():""%>" size="50" class="code" placeholder="Chart Number" fdprocessedid="96txsj">
            	<p class="tab-form-sub-heading fieldAlert hide" id="chartNumValidation" style="color: red;">Please Enter ChartNum</p>
            	</div>
            	<div class="col-md-6">
            	<label for="ChartNo">INT</label>
            	<input id="INT" name="INT" type="number"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getIntValue())?ocChart.getIntValue():""%>" size="50" class="code" placeholder="INT" value="0" fdprocessedid="96txsj">
            	</div>
            	<div class="col-md-6">
            	<label for="ChartNo">Folio</label>
            	<input id="Folio" name="Folio" type="number"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getFolio())?ocChart.getFolio():""%>" size="50" class="code" placeholder="Folio" fdprocessedid="96txsj">
            	</div>
            	<div class="col-md-6">
            	<label for="name">Name*</label>
            	 <input id="name" name="name" type="text"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getName())?ocChart.getName():""%>" size="50" class="code" placeholder="name" fdprocessedid="xd6hhw">
            	<p class="tab-form-sub-heading fieldAlert hide" id="nameValidation" style="color: red;">Please Enter Name</p>
            	</div>
            	<div class="col-md-6">
            	<label for="Cat">Category</label>
            	<input id="Cat" name="Cat" type="text"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getCategory())?ocChart.getCategory():""%>" size="50" class="code" placeholder="Category" fdprocessedid="x6vc2">
            	</div>
            	<div class="col-md-6">
            	<label for="Cat">General Area*</label>
            	<input id="general" name="general" type="text"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getGeneralArea())?ocChart.getGeneralArea():""%>" size="50" class="code" placeholder="General Area" fdprocessedid="x6vc2">
            	<p class="tab-form-sub-heading fieldAlert hide" id="generalAreaValidation" style="color: red;">Please Enter General area</p>
            	</div>
            	<div class="col-md-6">
            	 <label for="Dpub">Date of publication*</label>
            	  <input id="Dpub" name="Dpub" type="date"  value="<%=ocChart!=null&&ocChart.getDpub()!=null?new SimpleDateFormat("yyyy-MM-dd").format(ocChart.getDpub()):StringPool.BLANK %>" size="50" class="code" placeholder="Dpub">
            	  <p class="tab-form-sub-heading fieldAlert hide" id="dateOfPubValidation" style="color: red;">Please Enter Date Of Publication</p>
            	</div>
            	<div class="col-md-6">
            	<label for="Scale">Reprint</label>
            	<input id="Reprint" name="Reprint" type="text"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getReprint())?ocChart.getReprint():""%>" size="50" class="code" placeholder="Reprint" fdprocessedid="dq7jwn">
            	</div>
            	<div class="col-md-6">
            	<label for="Scale">Edition</label>
            	 <input id="Edition" name="Edition" type="text"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getEdition())?ocChart.getEdition():""%>" size="50" class="code" placeholder="Edition" fdprocessedid="dq7jwn">
            	</div>
            	<div class="col-md-6">
            	<label for="Scale">Scale</label>
            	<input id="Scale" name="Scale" type="number"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getChartNo())?ocChart.getChartNo():""%>" size="50" class="code" placeholder="Scale" fdprocessedid="dq7jwn">
            	<p class="tab-form-sub-heading fieldAlert hide" id="scaleValidation" style="color: red;">Please Enter Scale</p>
            	</div>
            	<div class="col-md-6">
            	 <label for="ENC">ENC</label>
            	  <input id="ENC" name="ENC" type="number"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getEnc())?ocChart.getEnc():""%>" size="50" class="code" placeholder="ENC" fdprocessedid="nexc4v">
            	</div>
            	<div class="col-md-6">
            	<label for="LatFrom">LatFrom*</label>
            	 <input id="LatFrom" name="LatFrom" type="number"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getLatTo())?ocChart.getLatTo():""%>" size="50" class="code" placeholder="LatFrom" fdprocessedid="hwtdcf">
            	<p class="tab-form-sub-heading fieldAlert hide" id="latFromValidation" style="color: red;">Please Enter Lat From</p>
            	</div>
            	<div class="col-md-6">
            	 <label for="LongFrom">LongFrom*</label>
            	 <input id="LongFrom" name="LongFrom" type="number"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getLongFrom())?ocChart.getLongFrom():""%>" size="50" class="code" placeholder="LongFrom" fdprocessedid="cpxoyy">
            	<p class="tab-form-sub-heading fieldAlert hide" id="longFromValidation" style="color: red;">Please Enter Long From</p>
            	</div>
            	<div class="col-md-6">
            	<label for="LatTo">LatTo*</label>
            	<input id="lat_to" name="LatTo" type="number"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getLatTo())?ocChart.getLatTo():""%>" size="50" class="code" placeholder="LatTo" fdprocessedid="jt7omk">
            	<p class="tab-form-sub-heading fieldAlert hide" id="latToValidation" style="color: red;">Please Enter Lat To</p>
            	</div>
            	<div class="col-md-6">
            	 <label for="LongTo">LongTo*</label>
            	 <input id="long_to" name="LongTo" type="number"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getLongTo())?ocChart.getLongTo():""%>" size="50" class="code" placeholder="LongTo" fdprocessedid="mg5cmr">
            	 <p class="tab-form-sub-heading fieldAlert hide" id="longToValidation" style="color: red;">Please Enter Long To</p>
            	</div>
				<div class="col-md-3">
					<div class="d-flex align-items-center h-100 nho-btn-group">
						<%
							if (ocChart == null) {
						%>
						<button type="button" class="btn btn-primary sub" onclick="chartData('<%=Validator.isNotNull(ocChart) && Validator.isNotNull(ocChart.getOcChartId())
						? ocChart.getOcChartId()
						: ""%>');">
							Save</button>
						<%
							}
							if (ocChart != null) {
						%>
						<button type="button" class="btn btn-primary sub"
							onclick="chartData('<%=Validator.isNotNull(ocChart) && Validator.isNotNull(ocChart.getOcChartId())
						? ocChart.getOcChartId()
						: ""%>');">
							Update</button>
						<button type="button" class="btn btn-primary sub"
							id="chartDataCancle">Cancel</button>
						<%
							}
						%>
					</div>
				</div>
			</div>

            </div>
        </div>
</div>

<script>
function chartData(ocChartId){
	chartNum= $("#ChartNo").val();
	INT= $("#INT").val();
	folio= $("#Folio").val();
	name= $("#name").val();
	category= $("#Cat").val();
	generalArea= $("#general").val();
	Dpub= $("#Dpub").val();
	reprint= $("#Reprint").val();
	edition= $("#Edition").val();
	scale= $("#Scale").val();
	enc= $("#ENC").val();
	latFrom= $("#LatFrom").val();
	longFrom= $("#LongFrom").val();
	latTo= $("#lat_to").val();
	longTo= $("#long_to").val();
	submitForm= true;
	if(!chartNum){
		$("#chartNumValidation").removeClass("hide");
		$("#ChartNo").focus();
		submitForm= false;
	}else{
		$("#chartNumValidation").addClass("hide");
	}
	if(!name){
		$("#nameValidation").removeClass("hide");
		$("#name").focus();
		submitForm= false;
	}else{
		$("#nameValidation").addClass("hide");
	}
	if(!generalArea){
		$("#generalAreaValidation").removeClass("hide");
		$("#general").focus();
		submitForm= false;
	}else{
		$("#generalAreaValidation").addClass("hide");
	}
	 if(!Dpub){
		$("#dateOfPubValidation").removeClass("hide");
		$("#Dpub").focus();
		submitForm= false;
	}else{
		$("#dateOfPubValidation").addClass("hide");
	} 
	if(!scale){
		$("#scaleValidation").removeClass("hide");
		$("#Scale").focus();
		submitForm= false;
	}else{
		$("#scaleValidation").addClass("hide");
	}
	if(!latFrom){
		$("#latFromValidation").removeClass("hide");
		$("#LatFrom").focus();
		submitForm= false;
	}else{
		$("#latFromValidation").addClass("hide");
	}
	if(!longFrom){
		$("#longFromValidation").removeClass("hide");
		$("#LongFrom").focus();
		submitForm= false;
	}else{
		$("#longFromValidation").addClass("hide");
	}
	if(!latTo){
		$("#latToValidation").removeClass("hide");
		$("#lat_to").focus();
		submitForm= false;
	}else{
		$("#latToValidation").addClass("hide");
	}
	if(!longTo){
		$("#longToValidation").removeClass("hide");
		$("#long_to").focus();
		submitForm= false;
	}else{
		$("#longToValidation").addClass("hide");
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
	   success: function (data) {
		   
		   $(".add-new-button").removeClass("hide");
		   $(".chart-data").addClass("hide");
		   $(".table-nowrap").removeClass("hide");
		   window.location.reload();
	    },});
}}


$("#chartDataCancle").click(function () {
	window.location.reload();
});
</script>