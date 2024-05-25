<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.nho.service.model.OcChart"%>
<%@page import="com.liferay.portal.kernel.util.Validator"%>
<%@ include file="/init.jsp" %>
<portlet:resourceURL var ="chartDataUrl" id="/chart/data"></portlet:resourceURL>
<%
OcChart ocChart=null;
if(Validator.isNotNull(request.getAttribute("ocChart"))){
	ocChart=(OcChart)request.getAttribute("ocChart");
} %>
<div class="chart-data">
    <h2 class="chart-data-top-heading">Chart Data</h2>
        <div id="hb_enc_form_meta_box" class="postbox">
            <div class="inside">
            	<div class="row">
            	<div class="col-md-6">
            	<label for="ChartNo">ChartNo</label>
            	<input id="ChartNo" name="ChartNo" type="number"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getChartNo())?ocChart.getChartNo():""%>" size="50" class="code" placeholder="Chart Number" fdprocessedid="96txsj">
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
            	<label for="name">name</label>
            	 <input id="name" name="name" type="text"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getName())?ocChart.getName():""%>" size="50" class="code" placeholder="name" fdprocessedid="xd6hhw">
            	</div>
            	<div class="col-md-6">
            	<label for="Cat">Category</label>
            	<input id="Cat" name="Cat" type="text"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getCategory())?ocChart.getCategory():""%>" size="50" class="code" placeholder="Category" fdprocessedid="x6vc2">
            	</div>
            	<div class="col-md-6">
            	<label for="Cat">General Area</label>
            	<input id="general" name="general" type="text"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getGeneralArea())?ocChart.getGeneralArea():""%>" size="50" class="code" placeholder="General Area" fdprocessedid="x6vc2">
            	</div>
            	<div class="col-md-6">
            	 <label for="Dpub">date of publication</label>
            	  <input id="Dpub" name="Dpub" type="date"  value="<%=ocChart!=null&&ocChart.getDpub()!=null?new SimpleDateFormat("yyyy-MM-dd").format(ocChart.getDpub()):StringPool.BLANK %>" size="50" class="code" placeholder="Dpub">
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
            	</div>
            	<div class="col-md-6">
            	 <label for="ENC">ENC</label>
            	  <input id="ENC" name="ENC" type="number"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getEnc())?ocChart.getEnc():""%>" size="50" class="code" placeholder="ENC" fdprocessedid="nexc4v">
            	</div>
            	<div class="col-md-6">
            	<label for="LatFrom">LatFrom</label>
            	 <input id="LatFrom" name="LatFrom" type="number"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getLatTo())?ocChart.getLatTo():""%>" size="50" class="code" placeholder="LatFrom" fdprocessedid="hwtdcf">
            	</div>
            	<div class="col-md-6">
            	 <label for="LongFrom">LongFrom</label>
            	 <input id="LongFrom" name="LongFrom" type="number"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getLongFrom())?ocChart.getLongFrom():""%>" size="50" class="code" placeholder="LongFrom" fdprocessedid="cpxoyy">
            	</div>
            	<div class="col-md-6">
            	<label for="LatTo">LatTo</label>
            	<input id="lat_to" name="LatTo" type="number"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getLatTo())?ocChart.getLatTo():""%>" size="50" class="code" placeholder="LatTo" fdprocessedid="jt7omk">
            	</div>
            	<div class="col-md-6">
            	 <label for="LongTo">LongTo</label>
            	 <input id="long_to" name="LongTo" type="number"  value="<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getLongTo())?ocChart.getLongTo():""%>" size="50" class="code" placeholder="LongTo" fdprocessedid="mg5cmr">
            	</div>
				<div class="col-md-6">
					<div class="d-flex align-items-center h-100">
					<button type="button" class="btn btn-primary sub" onclick="chartData('<%=Validator.isNotNull(ocChart)&&Validator.isNotNull(ocChart.getOcChartId())?ocChart.getOcChartId():""%>');">
						save
					</button>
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
}
</script>