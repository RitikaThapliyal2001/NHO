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
    .nho-btn-group{
    gap:10px;        
    }
</style>
<div class="oc-encs">
    <h2 class="oc-encs-top-heading py-3 heading-color">ENCs Data</h2>
        <div id="hb_enc_form_meta_box" class="postbox">
           <div class="inside">
           <div class="row">
	           <div class="col-6">
	             <label for="ENCNo">ENCNo*</label>
	             <input id="ENCNo" name="ENCNo" type="text"  value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getEncNum())?data.getEncNum():""%>" size="50" class="code" placeholder="ENC Number" fdprocessedid="0ty0dl">
	             <p class="tab-form-sub-heading fieldAlert hide" id="encNumValidation" style="color: red;">Please Enter ENCNo</p>
	           </div>
	           <div class="col-6">
	             	<label for="ChartNo">ChartNo*</label>
	             	<input id="ChartNo" name="ChartNo" type="number"  value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getChartNum())?data.getChartNum():""%>" size="50" class="code" placeholder="Chart Number" fdprocessedid="96txsj">
	             <p class="tab-form-sub-heading fieldAlert hide" id="chartNumValidation" style="color: red;">Please Enter ChartNo</p>
	           </div>
                <div class="col-6">
			        <label for="name">Name*</label>
			        <input id="name" name="name" type="text"  value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getName())?data.getName():""%>" size="50" class="code" placeholder="name" fdprocessedid="xd6hhw">
                <p class="tab-form-sub-heading fieldAlert hide" id="nameValidation" style="color: red;">Please Enter Name</p>
                </div>
                <div class="col-6">
	            	<label for="Scale">Scale*</label>
	            	<input id="Scale" name="Scale" type="number"  value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getScale())?data.getScale():""%>" size="50" class="code" placeholder="Scale" fdprocessedid="dq7jwn">
                    <p class="tab-form-sub-heading fieldAlert hide" id="scaleValidation" style="color: red;">Please Enter Scale</p>
                </div>
                <div class="col-6">
	            	 <label for="Dpub">Date of publication*</label>
	            	 <input id="Dpub" name="Dpub" type="date"  value="<%=data!=null&&data.getDpub()!=null?new SimpleDateFormat("yyyy-MM-dd").format(data.getDpub()):StringPool.BLANK %>" size="50" class="code" placeholder="Dpub">
                 <p class="tab-form-sub-heading fieldAlert hide" id="dateOfPublicationValidation" style="color: red;">Please Enter Date Of Publication</p>
                 </div>
                 <div class="col-6">
	            	 <label for="Cat">Category</label>
	            	 <input id="Cat" name="Cat" type="text"  value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getCategory())?data.getCategory():""%>" size="50" class="code" placeholder="Category" fdprocessedid="x6vc2">
                 </div>
                 <div class="col-6">
	           		 <label for="ENC">ENC</label>
	           		 <input id="ENC" name="ENC" type="number"  value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getEnc())?data.getEnc():""%>" size="50" class="code" placeholder="ENC" fdprocessedid="nexc4v">
                 </div>
                <div class="col-6">
            	     <label for="LatFrom">LatFrom*</label>
            	     <input id="LatFrom" name="LatFrom" type="number"  value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getLatFrom())?data.getLatFrom():""%>" size="50" class="code" placeholder="LatFrom" fdprocessedid="hwtdcf">
                <p class="tab-form-sub-heading fieldAlert hide" id="latFromValidation" style="color: red;">Please Enter Lat From</p>
                </div>
                <div class="col-6">
             	     <label for="LongFrom">LongFrom*</label>
             	     <input id="LongFrom" name="LongFrom" type="number"  value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getLongFrom())?data.getLongFrom():""%>" size="50" class="code" placeholder="LongFrom" fdprocessedid="cpxoyy">
                 <p class="tab-form-sub-heading fieldAlert hide" id="LongFromValidation" style="color: red;">Please Enter Long From</p>
                </div>
                <div class="col-6">
	                 <label for="LatTo">LatTo*</label>
	                 <input id="LatTo" name="LatTo" type="number"  value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getLatTo())?data.getLatTo():""%>" size="50" class="code" placeholder="LatTo" fdprocessedid="jt7omk">
                <p class="tab-form-sub-heading fieldAlert hide" id="latToPublicationValidation" style="color: red;">Please Enter Lat To</p>
                </div>
                <div class="col-6">
		             <label for="LongTo">LongTo*</label>
		             <input id="LongTo" name="LongTo" type="number"  value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getLongTo())?data.getLongTo():""%>" size="50" class="code" placeholder="LongTo" fdprocessedid="mg5cmr">
                <p class="tab-form-sub-heading fieldAlert hide" id="longToValidation" style="color: red;">Please Enter Long To</p>
                </div>
            <div class="col-6">
                <div class="d-flex align-items-center h-100 nho-btn-group">
                <%if(data==null){ %>
                <button type="submit" value="Save" id="submit" class="btn btn-primary mt-2" onClick='encData("<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getOcEncId())?data.getOcEncId():""%>");' name="submit" fdprocessedid="9osca">Save</button>
                <%}if(data!=null){ %>
            	<button type="submit"   value="Save" id="submit" class="btn btn-primary mt-2" onClick='encData("<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getOcEncId())?data.getOcEncId():""%>");' name="submit" fdprocessedid="9osca">Update</button>
                <button type="button" class="btn btn-primary sub" id="encDataCancle">
							Cancel
				</button>
				<%} %>
                 </div>
            </div>
         </div>
       </div>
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
		submitForm= true;
		if(!encNum){
			$("#encNumValidation").removeClass("hide");
			$("#ENCNo").focus();
			submitForm= false;
		}else{
			$("#encNumValidation").addClass("hide");
		}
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
		if(!scale){
			$("#scaleValidation").removeClass("hide");
			$("#Scale").focus();
			submitForm= false;
		}else{
			$("#scaleValidation").addClass("hide");
		}
		if(!dpub){
			$("#dateOfPublicationValidation").removeClass("hide");
			$("#Dpub").focus();
			submitForm= false;
		}else{
			$("#dateOfPublicationValidation").addClass("hide");
		}
		if(!latFrom){
			$("#latFromValidation").removeClass("hide");
			$("#LatFrom").focus();
			submitForm= false;
		}else{
			$("#latFromValidation").addClass("hide");
		}
		if(!longFrom){
			$("#LongFromValidation").removeClass("hide");
			$("#LongFrom").focus();
			submitForm= false;
		}else{
			$("#LongFromValidation").addClass("hide");
		}
		if(!latTo){
			$("#latToPublicationValidation").removeClass("hide");
			$("#LatTo").focus();
			submitForm= false;
		}else{
			$("#latToPublicationValidation").addClass("hide");
		}
		if(!longTo){
			$("#longToValidation").removeClass("hide");
			$("#LongTo").focus();
			submitForm= false;
		}else{
			$("#longToValidation").addClass("hide");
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
	}}
	
	$("#encDataCancle").click(function () {
		window.location.reload();
	});
</script>