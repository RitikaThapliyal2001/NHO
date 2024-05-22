<%@ include file="/init.jsp" %>
<portlet:resourceURL var ="encDataUrl" id="/enc/data/url"></portlet:resourceURL>
<div class="add-new-button d-flex justify-content-between mb-2 ">
<h2 class="heading-color">OC ENCs</h2> 
<button class="btn btn-primary" type="button" id="add-new">Add new</button>
</div>
<%@ include file="/table.jsp" %>

<div class="oc-encs hide">
    <h2 class="oc-encs-top-heading">ENCs Data</h2>
    <form id="encForm">
        <div id="hb_enc_form_meta_box" class="postbox">
            <div class="inside">
           <div class="row">
            <div class="col-6">
              <label for="ENCNo">ENCNo</label>
              <input id="ENCNo" name="ENCNo" type="text"  value="" size="50" class="code" placeholder="ENC Number" fdprocessedid="0ty0dl">
            </div>
            <div class="col-6">
             	<label for="ChartNo">ChartNo</label>
             	<input id="ChartNo" name="ChartNo" type="number"  value="" size="50" class="code" placeholder="Chart Number" fdprocessedid="96txsj">
            </div>
            <div class="col-6">
            <label for="name">name</label>
            <input id="name" name="name" type="text"  value="" size="50" class="code" placeholder="name" fdprocessedid="xd6hhw">
            </div>
            <div class="col-6">
            	<label for="Scale">Scale</label>
            	<input id="Scale" name="Scale" type="number"  value="" size="50" class="code" placeholder="Scale" fdprocessedid="dq7jwn">
            </div>
            <div class="col-6">
            	 <label for="Dpub">Date of publication</label>
            	 <input id="Dpub" name="Dpub" type="date"  value="" size="50" class="code" placeholder="Dpub">
            </div>
            <div class="col-6">
            	<label for="Cat">Category</label>
            	<input id="Cat" name="Cat" type="text"  value="" size="50" class="code" placeholder="Category" fdprocessedid="x6vc2">
            </div>
            <div class="col-6">
           		 <label for="ENC">ENC</label>
           		  <input id="ENC" name="ENC" type="number"  value="" size="50" class="code" placeholder="ENC" fdprocessedid="nexc4v">
            </div>
            <div class="col-6">
            	<label for="LatFrom">LatFrom</label>
            	<input id="LatFrom" name="LatFrom" type="number"  value="" size="50" class="code" placeholder="LatFrom" fdprocessedid="hwtdcf">
            </div>
            <div class="col-6">
             	<label for="LongFrom">LongFrom</label>
             	<input id="LongFrom" name="LongFrom" type="number"  value="" size="50" class="code" placeholder="LongFrom" fdprocessedid="cpxoyy">
            </div>
            <div class="col-6">
	            <label for="LatTo">LatTo</label>
	            <input id="LatTo" name="LatTo" type="number"  value="" size="50" class="code" placeholder="LatTo" fdprocessedid="jt7omk">
            </div>
             <div class="col-6">
	             <label for="LongTo">LongTo</label>
	             <input id="LongTo" name="LongTo" type="number"  value="" size="50" class="code" placeholder="LongTo" fdprocessedid="mg5cmr">
            </div>
            <div class="col-6">
            <div class="d-flex align-items-center h-100">
            	<button type="submit"   value="Save" id="submit" class="btn btn-primary mt-2" onClick='encData();' name="submit" fdprocessedid="9osca">Save</button>
            </div>
            </div>
           </div>
            </div>
        </div>
       
    </form>
</div>

</body>
</html>
<script>
/*for fetch the value from jQuery for backend ritika thapliyal*/
function encData(){
	debugger;
	encNum= $("#ENCNo").val();
	chartNum= $("#ChartNo").val();
	name= $("#name").val();
	scale= $("#Scale").val();
	dpub= $("#Dpub").val();
	category= $("#Cat").val();
	enc= $("#ENC").val();
	latFrom= $("#LatFrom").val();
	longFrom= $("#LongFrom").val();
	latTo= $("#LatTo").val();
	longTo= $("#LongTo").val();
	 $.ajax({
	   type: "POST",
	   url: "${encDataUrl}",
	   data: {
		   "<portlet:namespace/>encNum": encNum,
		   "<portlet:namespace/>chartNum": chartNum,
		   "<portlet:namespace/>name": name,
		   "<portlet:namespace/>scale": scale,
		   "<portlet:namespace/>dpub": dpub,
		   "<portlet:namespace/>category": category,
		   "<portlet:namespace/>enc": enc,
		   "<portlet:namespace/>latFrom": latFrom,
		   "<portlet:namespace/>longFrom": longFrom,
		   "<portlet:namespace/>latTo": latTo,
		   "<portlet:namespace/>longTo": longTo,
	   },
	   success: function (data) {
		   $(".oc-encs").addClass("hide");
		   $(".table-nowrap").removeClass("hide");
		   $(".add-new-button").removeClass("hide");
		   window.location.reload();
	    },});
}

/*for show form in the click of add button and code by ritika thapliyal*/
$("#add-new").click(function () {
	$(".oc-encs").removeClass("hide");
	$(".table-nowrap").addClass("hide");
	$(".add-new-button").addClass("hide");
});
</script>