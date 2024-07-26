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
<h2 class="heading-color py-3">Indiawins Navarea Details</h2>
<% 
try{
for(IndiaWinsNavarea navareaData :convertIntoArrayListOfNavarea){
	System.out.println("charts Details in Navarea Details************"+navareaData.getCharts());
%>
<div class="chart detail">
	<div id="chart_detail_box" class="postbox ">
		<div class="inside">
			<div id="chart_detail-table">
				<div class="row clearfix"></div>
				<div class="row clearfix">
				    <div class="col-sm-3">
				 		<label for="dtg">Feature</label>
						<div class="form-group form-float">
							<input id="" name="" type="text" style="width: 100%"
								value="<%=Validator.isNotNull(navareaData)&&Validator.isNotNull(navareaData.getFeature())?navareaData.getFeature():""%>"
								size="50" class="code" placeholder="" fdprocessedid="ch9x5w"
								readonly>
						</div>
					</div>
					<div class="col-sm-3">
				 		<label for="dtg">Type</label>
						<div class="form-group form-float">
							<input id="" name="" type="text" style="width: 100%"
								value="<%=Validator.isNotNull(navareaData)&&Validator.isNotNull(navareaData.getNavAreaType())?navareaData.getNavAreaType():""%>"
								size="50" class="code" placeholder="" fdprocessedid="ch9x5w"
								readonly>
						</div>
					</div>
					<div class="col-sm-3">
						<label for="date">Date</label>
						<div class="form-group form-float">
							<input id="" name="" type="text" style="width: 100%"
								value="<%=navareaData!=null&&navareaData.getDateOfCreation()!=null?new SimpleDateFormat("yyyy-MM-dd").format(navareaData.getDateOfCreation()):StringPool.BLANK %>"
								class="code" readonly>
						</div>
					</div>
					<div class="col-sm-3">
						<label for="dtg">DTG</label>
						<div class="form-group form-float">
							<input id="" name="" type="text" style="width: 100%"
								value="<%=Validator.isNotNull(navareaData)&&Validator.isNotNull(navareaData.getDtg())?navareaData.getDtg():"" %>"
								size="50" class="code" placeholder="" fdprocessedid="ch9x5w"
								readonly>
						</div>
					</div>
					<div class="col-sm-3">
						<label for="dtg">Identifier</label>
						<div class="form-group form-float">
							<input id="itnNum" name="itnNum" type="text" style="width: 100%"
								value="<%=Validator.isNotNull(navareaData)&&Validator.isNotNull(navareaData.getIdentifier())?navareaData.getIdentifier():"" %>"
								size="50" class="code" placeholder="" fdprocessedid="ch9x5w"
								readonly>
						</div>
					</div>
					<div class="col-sm-3">
						<label for="dtg">General Area</label>
						<div class="form-group form-float">
							<input id="" name="" type="text" style="width: 100%"
								value="<%=Validator.isNotNull(navareaData)&&Validator.isNotNull(navareaData.getGeneralArea())?navareaData.getGeneralArea():""%>"
								size="50" class="code" placeholder="" fdprocessedid="ch9x5w"
								readonly>
						</div>
					</div>
				</div>
				<div class="row clearfix">
					<div class="col-sm-3">
						<label for="date">Place</label>
						<div class="form-group form-float">
							<input id="" name="" type="text" style="width: 100%"
								value="<%=Validator.isNotNull(navareaData)&&Validator.isNotNull(navareaData.getPlace())?navareaData.getPlace():""%>"
								class="code" readonly>
						</div>
					</div>
					<div class="col-sm-3">
						<label for="date">Charts</label>
						<div class="form-group form-float">
							<input id="" name="" type="text" style="width: 100%"
								value="<%=Validator.isNotNull(navareaData)&&Validator.isNotNull(navareaData.getCharts())?navareaData.getCharts():""%>"
								class="code" readonly>
						</div>
					</div>
					<div class="col-md-12">
						<div class="form-group">
							<label for="message">Message</label>
							 <div id="message"><%=Validator.isNotNull(navareaData)&&Validator.isNotNull(navareaData.getMessage())?navareaData.getMessage():""%> </div>
							
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
</div>
<%}}catch(Exception e){
 }%>