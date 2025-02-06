<%@page import="com.nho.service.model.IndiaWinsNavtexAdd"%>
<%@page import="com.nho.service.model.IndiaWinsNavtex"%>
<%@page import="com.liferay.portal.kernel.util.Validator"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="com.nho.service.service.OcChartLocalServiceUtil"%>
<%@page import="com.nho.service.model.OcChart"%>
<%@page import="java.util.List"%>
<%@ include file="/init.jsp" %>
<portlet:resourceURL var ="indiaWinsNavTexDataUrl" id="/india/wins/nav/tex/data"></portlet:resourceURL>
<portlet:resourceURL var ="addindiawinsNavtexDataUrl" id="/add/indiawins/navtex/data"></portlet:resourceURL>
<portlet:resourceURL var ="addNavtexDataCounterUrl" id="/add/navtex/data/counter"></portlet:resourceURL>

<%
IndiaWinsNavtex dataOfIndiawinsNavtex=null;
List<IndiaWinsNavtexAdd> dataOfIndiawinsNavtexAdd=null;
int navtexCounter=1;
String feature="";
if(Validator.isNotNull(request.getAttribute("dataOfIndiawinsNavtex"))){
	dataOfIndiawinsNavtex=(IndiaWinsNavtex)request.getAttribute("dataOfIndiawinsNavtex");
	feature =dataOfIndiawinsNavtex.getFeature();
	System.out.println("feature********"+feature);
}
if (Validator.isNotNull(request.getAttribute("dataOfIndiawinsNavtexAdd"))) {
	dataOfIndiawinsNavtexAdd  = (List<IndiaWinsNavtexAdd>) request.getAttribute("dataOfIndiawinsNavtexAdd");
	System.out.println("dataOfIndiawinsNavtexAdd is ------------------"+dataOfIndiawinsNavtexAdd);
}
if(Validator.isNotNull(request.getAttribute("indiawinsCounter"))){
	navtexCounter  =(int)request.getAttribute("indiawinsCounter");
}
%>
<style>
.radio-garoup-in{
align-items:center;
gap:10px;
}
.radio-garoup-in label{
margin-bottom:0;
}
    .nho-btn-group{
    gap:10px;        
    }
</style>
    <div class="INTM-Monthly-Data postbox indiaWinsNavTexDataUrl indiaWinsNavTexDataform">
    <input id="indiawinsNavtexCounter" type="hidden" name="indiawinsNavtexCounter" value="1">
    <input id="primaryKey" type="hidden" name="primaryKey" value="">
        <div id="hb_navarea_form_meta_box" class="postbox ">
            <div class="inside">
            <div id="navarea-from-table">
                <div class="row clearfix">
                    <div class="col-md-6">
                        <label for="feature">Feature</label>
                        <div class="form-group form-float d-flex radio-garoup-in">
                            <input value="misc" type="radio"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getFeature().equals("misc")?"checked":StringPool.BLANK%> id="misc" class="radio-field" name="feature">
                            <label for="misc">Misc</label>

                            <input  value="point" type="radio"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getFeature().equals("point")?"checked":StringPool.BLANK%> class="radio-field" id="Point" name="feature"/><label for="point">Point</label>

                            <input  value="circle" type="radio"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getFeature().equals("circle")? "checked":StringPool.BLANK%>  class="radio-field" id="circle" name="feature"/><label for="circle">Circle</label>

                            <input  value="polygon" type="radio"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getFeature().equals("polygon")? "checked":StringPool.BLANK%>  class="radio-field" id="polygon" name="feature"/><label for="polygon">Polygon</label>

                            <input value="arc" type="radio"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getFeature().equals("arc")? "checked":StringPool.BLANK%>  class="radio-field" id="arc" name="feature"/><label for="arc">ARC</label>

                        </div>
                    </div>
              <div class="col-md-6 hide radius">
				<div class="form-group">
					<p class="tab-form-main-heading">radius</p>
					<input type="text" class="form-control" id="radius" value="<%=Validator.isNotNull(dataOfIndiawinsNavtex)&&Validator.isNotNull(dataOfIndiawinsNavtex.getRadius())?dataOfIndiawinsNavtex.getRadius():""%>" placeholder=""/>	
				</div>
			 </div>
                    <div class="col-sm-6">
                        <label for="types">Type*</label>
                        <div class="form-group form-float">
                            <select name="types" style="width:100%;" fdprocessedid="tkoymn" id="navtex-type">
                                <option value="" hidden="">Select Type</option>
                                <option value="Survey Operation"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getTypeOfNavTex().equals("Survey Operation")?"selected":""%>>Survey Operation</option>
                                <option value="Firing"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getTypeOfNavTex().equals("Firing")?"selected":""%>>Firing</option>
                                <option value="Rocket Launch"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getTypeOfNavTex().equals("Rocket Launch")?"selected":""%>>Rocket Launch</option>
                                <option value="Piracy"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getTypeOfNavTex().equals("Piracy")?"selected":""%>>Piracy</option>
                                <option value="MISC"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getTypeOfNavTex().equals("MISC")?"selected":""%>>MISC</option>
                                <option value="Navaids"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getTypeOfNavTex().equals("Navaids")?"selected":""%>>Navaids</option>
                                <option value="Nav Danger"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getTypeOfNavTex().equals("Nav Danger")?"selected":""%>>Nav Danger</option>
                                <option value="Man Overboard"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getTypeOfNavTex().equals("Man Overboard")?"selected":""%>>Man Overboard</option>
                                <option value="Distress"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getTypeOfNavTex().equals("Distress")?"selected":""%>>Distress</option>
                                <option value="Rig"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getTypeOfNavTex().equals("Rig")?"selected":""%>>Rig</option>
                                <option value="Buoy"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getTypeOfNavTex().equals("Buoy")?"selected":""%>>Buoy</option>
                                <option value="Light"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getTypeOfNavTex().equals("Light")?"selected":""%>>Light</option>
                            </select>
                            <p class="tab-form-sub-heading fieldAlert hide" id="typeValidation" style="color: red;">Please Select Type</p>
                        </div>
                    </div>
                </div>
                <div class="row clearfix">
                    <div class="col-sm-6">
                        <label for="date">Date*</label>
                        <div class="form-group form-float">
                            <input id="datedatepicker" name="date" type="date" style="width: 100%" value="<%=dataOfIndiawinsNavtex!=null&&dataOfIndiawinsNavtex.getDateOfCreation()!=null?new SimpleDateFormat("yyyy-MM-dd").format(dataOfIndiawinsNavtex.getDateOfCreation()):StringPool.BLANK %>" class="code">
                       <p class="tab-form-sub-heading fieldAlert hide" id="dateValidation" style="color: red;">Please Enter Date</p>
                        </div>
                    </div>
                    <div class="col-sm-6">
                        <label for="dtg">B-Char</label>
                        <div class="form-group form-float">
                            <input id="b_char" name="b_char" type="text" style="width: 100%" value="<%=Validator.isNotNull(dataOfIndiawinsNavtex)&&Validator.isNotNull(dataOfIndiawinsNavtex.getBChar())?dataOfIndiawinsNavtex.getBChar():""%>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w">
                        </div>
                    </div>
                </div>
                <div class="row clearfix">
                    <div class="col-sm-6">
                        <label for="identifier">Identifier</label>
                        <div class="form-group form-float">
                        <input id="identifier" name="identifier" type="text" style="width: 100%" value="<%=Validator.isNotNull(dataOfIndiawinsNavtex)&&Validator.isNotNull(dataOfIndiawinsNavtex.getIdentifier())?dataOfIndiawinsNavtex.getIdentifier():""%>" size="50" class="code" fdprocessedid="ql58m">
                        </div>
                    </div>
                    <div class="col-sm-6">
                        <label for="general_area">Station*</label>
                        <div class="form-group form-float">
                            <select name="general_area" id="station" style="width: 100%; max-width: 100%" fdprocessedid="ghokoe">
                                <option value="" hidden="">Select Station</option>
                                <option value="Indian East Coast"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getStation().equals("Indian East Coast")?"selected":""%>>Indian East Coast</option>
                                <option value="Indian West Coast"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getStation().equals("Indian West Coast")?"selected":""%>>Indian West Coast</option>
                                <option value="Bay of Bengal"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getStation().equals("Bay of Bengal")?"selected":""%>>Bay of Bengal</option>
                                <option value="Andaman Sea"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getStation().equals("Andaman Sea")?"selected":""%>>Andaman Sea</option>
                                <option value="Arabian Sea"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getStation().equals("Arabian Sea")?"selected":""%>>Arabian Sea</option>
                                <option value="Indian Ocean"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getStation().equals("Indian Ocean")?"selected":""%>>Indian Ocean</option>
                                <option value="Lakshadweep Sea"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getStation().equals("Lakshadweep Sea")?"selected":""%>>Lakshadweep Sea</option>
                            </select>
                            <p class="tab-form-sub-heading fieldAlert hide" id="stationValidation" style="color: red;">Please Select Station</p>
                        </div>
                    </div>
                </div>
                <%if(Validator.isNotNull(dataOfIndiawinsNavtexAdd)){
                	 String navUpdateCount = "";
                     int maxCounter = 0; 
                for (IndiaWinsNavtexAdd navtexAdd : dataOfIndiawinsNavtexAdd) {
                	String counter = navtexAdd.getCounter();
                    try {
                        int currentCounter = Integer.parseInt(counter);
                        if (currentCounter > maxCounter) {
                            maxCounter = currentCounter; // Update maxCounter if current counter is greater
                        }
                    } catch (Exception e) {
                        e.printStackTrace(); // Handle parsing exception
                    }
                
                %>
                <div class="row clearfix" id="coordinates">
                    <div class="col-sm-5">
                        <div class="form-group form-float">
                            <label for="latitude" style="display: block;">Latitude</label>
                            <div class="input-group latlonginput">
                                <input name="lat_degree[]" type="number" id="latitute<%=navtexCounter%>" value="<%=Validator.isNotNull(navtexAdd)&&Validator.isNotNull(navtexAdd.getLatitude())?navtexAdd.getLatitude():""%>" required="" placeholder="Degree" fdprocessedid="1b0g1" required>
                                <input name="lat_minute[]" type="text" id="latitude-minute<%=navtexCounter%>" value="<%=Validator.isNotNull(navtexAdd)&&Validator.isNotNull(navtexAdd.getLatitudeMinute())?navtexAdd.getLatitudeMinute():""%>" required="" placeholder="Minute" fdprocessedid="kv5e1" required>
                                
                            </div>
                        </div>
                    </div>
                    <div class="col-sm-5">
                        <div class="form-group form-float longitudeTab">
                            <label for="longitude" style="display: block;">Longitude</label>
                            <div class="input-group latlonginput">
                                <input name="lng_degree[]" type="number" class="w-30" id="longitude<%=navtexCounter%>"  value="<%=Validator.isNotNull(navtexAdd)&&Validator.isNotNull(navtexAdd.getLongitude())?navtexAdd.getLongitude():""%>" required="" placeholder="Degree" fdprocessedid="1jsjpq" required>
                                <input name="lng_minute[]" type="text" class="w-30" id="longitude-minute<%=navtexCounter%>"  value="<%=Validator.isNotNull(navtexAdd)&&Validator.isNotNull(navtexAdd.getLongitudeMinute())?navtexAdd.getLongitudeMinute():""%>" required="" placeholder="Minute" fdprocessedid="zz791" required>
                                
                            </div>
                        </div>
                    </div>
                    <%
                    navtexCounter =navtexCounter+1;
                }
                %>
                <input id="indiawinsNavtexCounterInUpdate" type="hidden" name="indiawinsNavtexCounterInUpdate" value="<%=maxCounter%>">
                <div class="col-md-2">
                    <div class="d-flex justify-content-end align-items-center h-100 mt-">
                    <a class="btn btn-primary mb-3" onclick="addInputFields();addNavtexDataCounter();" id="addMoreButton">Add more
                    <span class="input-group-addon">
                                    <span class="add_content_file" ><i class="fas fa-plus"></i></span>
                                </span>
                            </a>
                    </div>
                </div>
                <div class="col-md-12 input_fields_wrap" id="inputrow">
                </div>
                </div>
                    <%
                }else{%>
                   <div class="row clearfix" id="coordinates">
                    <div class="col-sm-5">
                        <div class="form-group form-float">
                            <label for="latitude" style="display: block;">Latitude</label>
                            <div class="input-group latlonginput">
                                <input name="lat_degree[]" type="number" id="latitute<%=navtexCounter%>" required="" placeholder="Degree" fdprocessedid="1b0g1" required>
                                <input name="lat_minute[]" type="text" id="latitude-minute<%=navtexCounter%>" required="" placeholder="Minute" fdprocessedid="kv5e1" required>
                                
                            </div>
                        </div>
                    </div>
                    <div class="col-sm-5">
                        <div class="form-group form-float longitudeTab">
                            <label for="longitude" style="display: block;">Longitude</label>
                            <div class="input-group latlonginput">
                                <input name="lng_degree[]" type="number" class="w-30" id="longitude<%=navtexCounter%>" required="" placeholder="Degree" fdprocessedid="1jsjpq" required>
                                <input name="lng_minute[]" type="text" class="w-30" id="longitude-minute<%=navtexCounter%>" required="" placeholder="Minute" fdprocessedid="zz791" required>
                                
                            </div>
                        </div>
                    </div>
                    <div class="col-md-2">
                    <div class="d-flex justify-content-end align-items-center h-100 mt-">
                    <a class="btn btn-primary mb-3" onclick="addInputFields();addNavtexDataCounter();" id="addMoreButton">Add more
                    <span class="input-group-addon">
                                    <span class="add_content_file" ><i class="fas fa-plus"></i></span>
                                </span>
                            </a>
                    </div>
                    </div>
                    <div class="col-md-12 input_fields_wrap" id="inputrow">
                    </div>
                    <%
                    navtexCounter =navtexCounter+1;
                  }%>
                </div>
                    <div class="row clearfix">
                    <div class="col-sm-6">
                        <label for="place">Place*</label>
                        <div class="form-group form-float">
                        <input type="text" name="place" id="place" style="width: 100%" value="<%=Validator.isNotNull(dataOfIndiawinsNavtex)&&Validator.isNotNull(dataOfIndiawinsNavtex.getPlace())?dataOfIndiawinsNavtex.getPlace():""%>" size="50" class="code" fdprocessedid="cfs1nb">
                        <p class="tab-form-sub-heading fieldAlert hide" id="placeValidation" style="color: red;">Please Enter Place</p>
                        </div>
                    </div>
                     
						<div class="col-md-6">
							<div class="form-group">
								<p class="tab-form-main-heading">Charts*</p>
								<div class="select-wrapper position-relative">
								 <select id="charts-data-in-navtex" name="charts-data-in-navtex" class="form-control selectpicker" multiple>
								
								 
								<option value="">Please Select</option>
                                                       <%
                    List<OcChart> ocChartDatas =null;
                    try{
                    	ocChartDatas=OcChartLocalServiceUtil.getOcCharts(-1, -1);
                    	     for(OcChart data:ocChartDatas){%>
                                                        <option value="<%=data.getOcChartId()%>"><%=data.getOcChartId()%> -- <%=data.getName()%></option>
                                                        <% }
                    }catch(Exception e){
                    }%> 
                                </select>
                                <p class="tab-form-sub-heading fieldAlert hide" id="chartsValidation" style="color: red;">Please Select Charts</p>
								</div>
							</div>
						</div>
					
                </div>
                <div class="row clearfix">
                    <div class="col-md-12">
							<div class="form-group">
								<label for="message">Message</label>
								<div id="message"><%=Validator.isNotNull(dataOfIndiawinsNavtex)&&Validator.isNotNull(dataOfIndiawinsNavtex.getMessage())?dataOfIndiawinsNavtex.getMessage():"" %></div>
							</div>
					</div>
                    <div class="col-sm-12">
                        <label for="status">Status</label>
                        <div class="form-group form-float">
                            <select name="status" id="status" style="width:100%" fdprocessedid="u2nasv">
                                <option value="Active"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getStatusofNavtex().equals("Active")?"selected":""%>>Active</option>
                                <option value="Inactive"<%=dataOfIndiawinsNavtex!=null &&dataOfIndiawinsNavtex.getStatusofNavtex().equals("Inactive")?"selected":""%>>Inactive</option>
                            </select>
                        </div>
                    </div>
                     <input id=numberOfNavTexForAdd type="hidden" name="numberOfNavTexForAdd" value="">
            </div>
            </div>
        </div>
    </div>
    <%if(dataOfIndiawinsNavtex==null){%>
     <button type="submit" value="Save" id="submit" onclick="indiaWinsNavTexData('<%=Validator.isNotNull(dataOfIndiawinsNavtex)&&Validator.isNotNull(dataOfIndiawinsNavtex.getIndiaWinsNavtexId())?dataOfIndiawinsNavtex.getIndiaWinsNavtexId():"" %>','submit');" class="btn btn-primary" name="submit" fdprocessedid="9osca">Save</button>
     <%}if(dataOfIndiawinsNavtex!=null){%>
      <button type="submit" value="Save" id="submit" onclick="indiaWinsNavTexData('<%=Validator.isNotNull(dataOfIndiawinsNavtex)&&Validator.isNotNull(dataOfIndiawinsNavtex.getIndiaWinsNavtexId())?dataOfIndiawinsNavtex.getIndiaWinsNavtexId():"" %>','update');" class="btn btn-primary" name="submit" fdprocessedid="9osca">Update</button>
      <button type="button" class="btn btn-primary sub" id="navtexDataCancle">
							Cancel
	  </button>
	<%}%>
   </div>

     <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
     <script src="https://s.cdpn.io/55638/selectize.min.0.6.9.js"></script>
     <script src="https://cdn.ckeditor.com/ckeditor5/41.3.1/classic/ckeditor.js"></script>
    <script>
    $(function () {
        $("#charts-data-in-navtex").selectize();
    });
    
  $(document).ready(function () {
    	var selector = $('#charts-data-in-navtex');
		selector.selectize({
		  plugins: ['remove_button']
		});
  });
  
    /*for fetch the value from jQuery for backend code by ritika thapliyal*/
 async function indiaWinsNavTexData(indiaWinsNavtexId,applicationType) {
		counterInIndiaWinsNavTexForAdd=$("#numberOfNavTexForAdd").val();
    	coditionForLoop=counterInIndiaWinsNavTexForAdd*4;
		feature = $("input[name='feature']:checked").val();
		radius = $("#radius").val();
		navtexType = $("#navtex-type").val();
		dateOfCreation = $("#datedatepicker").val();
		bchar = $("#b_char").val();
		identifier = $("#identifier").val();
		station = $("#station").val();
		latitute = $("#latitute").val();
		latitudeMinute = $("#latitude-minute").val();
		longitude = $("#longitude").val();
		longitudeMinute = $("#longitude-minute").val();
		place = $("#place").val();
	    var chartsValues = [];
	    var selectedOptions = $("#charts-data-in-navtex").val();
	    if (selectedOptions) {
	        selectedOptions.forEach(function(value) {
	            chartsValues.push(value);
	        });
	    }
	    if (chartsValues.length === 0) {
	        console.log("No values selected");
	    } else {
	        console.log("Selected values:", chartsValues);
	        var charts = JSON.stringify(chartsValues);
	        console.log(charts);
	        
	    }
        var message = $(".ck-editor__main").text();
		status = $("#status").val();
		var addedFieldValues = []; // Initialize an empty array to store values
	 	addedFieldValues.push(latitute);
		addedFieldValues.push(latitudeMinute);
		addedFieldValues.push(longitude);
		addedFieldValues.push(longitudeMinute);
		for (var j = 1; j <=coditionForLoop; j++) {
		    var vaiuesOfAddedField=$("#inputField_"+j).val();
			addedFieldValues.push(vaiuesOfAddedField);
			console.log("addedFieldValues------"+addedFieldValues);
		  }
   	    var valueOfData=addedFieldValues.toString();
   		console.log("addedFieldValues------"+addedFieldValues);
   		/*apply validation in fields*/
 		submitForm= true;
 		if(!navtexType){
			$("#typeValidation").removeClass("hide");
			$("#navtex-type").focus();
			submitForm= false;
		}else{
			$("#typeValidation").addClass("hide");
		}
 		
 		if(!dateOfCreation){
			$("#dateValidation").removeClass("hide");
			$("#datedatepicker").focus();
			submitForm= false;
		}else{
			$("#dateValidation").addClass("hide");
		}
 		if(!station){
			$("#stationValidation").removeClass("hide");
			$("#station").focus();
			submitForm= false;
		}else{
			$("#stationValidation").addClass("hide");
		}
 		if(!place){
			$("#placeValidation").removeClass("hide");
			$("#place").focus();
			submitForm= false;
		}else{
			$("#placeValidation").addClass("hide");
		}
 		if(!charts){
			$("#chartsValidation").removeClass("hide");
			$("#charts-data-in-navtex").focus();
			submitForm= false;
		}else{
			$("#chartsValidation").addClass("hide");
		}
 		if(submitForm){
		$
				.ajax({
					type : "POST",
					url : "${indiaWinsNavTexDataUrl}",
					data : {
						"<portlet:namespace/>feature" : feature,
						"<portlet:namespace/>radius" : radius,
						"<portlet:namespace/>navtexType" : navtexType,
						"<portlet:namespace/>dateOfCreation" : dateOfCreation,
						"<portlet:namespace/>bchar" : bchar,
						"<portlet:namespace/>identifier" : identifier,
						"<portlet:namespace/>station" : station,
						"<portlet:namespace/>latitute" : latitute,
						"<portlet:namespace/>latitudeMinute" : latitudeMinute,
						"<portlet:namespace/>longitude" : longitude,
						"<portlet:namespace/>longitudeMinute" : longitudeMinute,
						"<portlet:namespace/>place" : place,
						"<portlet:namespace/>charts" : charts,
						"<portlet:namespace/>message" : message,
						"<portlet:namespace/>status" : status,
						"<portlet:namespace/>valueOfData": valueOfData,
						"<portlet:namespace/>indiaWinsNavtexId": indiaWinsNavtexId,
					},
					success : function(data) {
					var result = data.APP_DATA;
					$("#primaryKey").val(result["primaryKey"]);
					var primaryKey=$("#primaryKey").val();
				   $(".add-new-button").removeClass("hide");
				   $(".INTM-Monthly-Data").addClass("hide");
				   $(".table-nowrap").removeClass("hide");
				   addindiawinsNavtexData(primaryKey,applicationType);
				   window.location.reload();
					},
				});
	}}
    //editor
    ClassicEditor
    .create( document.querySelector( '#message' ) )
    .catch( error => {
        console.error( error );
    });
	
     /*for showing radius field in click of circle and arc by ritika thapliyal*/
	$("input[name='feature']").change(function() {
    var featureValue = $(this).val();
    
    // Handling .radius visibility
    if (featureValue == "circle" || featureValue == "arc") {
        $(".radius").removeClass("hide");
    } else {
        $(".radius").addClass("hide");
    }
    // Handling #addMoreButton visibility
    if (featureValue == "circle") {
        $("#addMoreButton").addClass("hide");
    } else {
        $("#addMoreButton").removeClass("hide");
    }

    // Handling #coordinates visibility
    if (featureValue == "misc") {
        $("#coordinates").addClass("hide");
    } else {
        $("#coordinates").removeClass("hide");
    }
});
             
 $("#navtexDataCancle").click(function () {
 	window.location.reload();
 });
 
 
function addNavtexDataCounter(){
	var indiawinsCounter = $("#indiawinsNavtexCounter").val();
	 $.ajax({
		    type: "POST",
		    url: "${addNavtexDataCounterUrl}",
		    data: {
					"<portlet:namespace/>indiawinsCounter": indiawinsCounter,
            },
		    success: function (data) {
		    	indiawinsCounter++;
		    	$("#indiawinsNavtexCounter").val(indiawinsCounter);
		    },
		    error: function (data) {},
		  });
}
 /*save data of multile add longitude and latitude  */
 function addindiawinsNavtexData(primaryKey,applicationType) {
	    var indiawinsCounter ="";
	    if(applicationType=='submit'){
	    	indiawinsCounter=$("#indiawinsNavtexCounter").val();
	    }else if(applicationType=='update'){
	    	indiawinsCounter=$("#indiawinsNavtexCounterInUpdate").val();
	    }
	    var indiawinsNavtexCounterInUpdate = $("#indiawinsNavtexCounterInUpdate").val();
	    for (var i = 1; i <=indiawinsCounter; i++) {
	        var latitute = $("#latitute"+i).val(); 
	        var latitudeMinute = $("#latitude-minute"+i).val(); 
	        var longitude = $("#longitude"+i).val(); 
	        var longitudeMinute = $("#longitude-minute"+i).val();
	    $.ajax({
	        type: "POST",
	        url: "${addindiawinsNavtexDataUrl}",  // Replace with actual URL
	        data: {
	            "<portlet:namespace/>latitute": latitute,
	            "<portlet:namespace/>latitudeMinute": latitudeMinute,
	            "<portlet:namespace/>longitude": longitude,
	            "<portlet:namespace/>longitudeMinute": longitudeMinute,
	            "<portlet:namespace/>indiawinsCounter": i,
	            "<portlet:namespace/>primaryKey": primaryKey,
	            "<portlet:namespace/>applicationType": applicationType,
	        },
	        async: false, 
	        success: function(response) {
	        },
	        error: function(error) {
	        }
	    });
	}}
 
 /*function to add multile rows in latitude and longitude   */
var counterForNavtex = "";
var applicationType = $("#applicationType").val();
if (applicationType == "update") {
    let indiawinsCounter = $("#indiawinsNavtexCounterInUpdate").val();
    counterForNavtex = parseInt(indiawinsCounter, 10) + 1;
} else {
    counterForNavtex = 2; 
}
$("#indiawinsNavtexCounterInUpdate").val(counterForNavtex);

// Function to add input fields dynamically
function addInputFields() {
    let iwCounter = counterForNavtex; // Use the main counter for the row ID
    counterForNavtex++;
    // Create new row
    const row = document.createElement("div");
    row.setAttribute("class", "input-row row mt-3");
    row.setAttribute("id", "latLonCordinates" + iwCounter); // Dynamically set the ID for the row

    // Create col-5 containers for the inputs
    const col1 = document.createElement("div");
    col1.setAttribute("class", "col-5");

    const col2 = document.createElement("div");
    col2.setAttribute("class", "col-5");

    const col3 = document.createElement("div");
    col3.setAttribute("class", "col-2");

    const placeholders = ["Degree", "Minute", "Degree", "Minute"];

    // Create four input fields with unique IDs based on the counter
    for (let i = 0; i < 4; i++) {
        let iwId = '';
        if (i == 0) {
            iwId = 'latitute';
        } else if (i == 1) {
            iwId = 'latitude-minute';
        } else if (i == 2) {
            iwId = 'longitude';
        } else if (i == 3) {
            iwId = 'longitude-minute';
        }

        const inputId = iwId + iwCounter; // Use the main counter for the input ID
        const input = document.createElement("input");

        input.setAttribute("type", "text");
        input.setAttribute("id", inputId);
        input.setAttribute("class", "input-field");
        input.setAttribute("placeholder", placeholders[i]);

        if (i < 2) {
            col1.appendChild(input);
        } else {
            col2.appendChild(input);
        }
    }

    // Create remove button
    const removeButton = document.createElement("button");
    removeButton.classList.add('btn', 'btn-primary', 'ml-3', 'removebtn');
    var removeIcon = document.createElement('i');
    removeIcon.classList.add('fas', 'fa-times');
    removeButton.appendChild(removeIcon);
    removeButton.onclick = function() {
        removeRow(row); // Remove the row when the remove button is clicked
    };
    col3.appendChild(removeButton);
    // Append columns to the row
    row.appendChild(col1);
    row.appendChild(col2);
    // Append the remove button to the row
    row.appendChild(col3);
    // Append the row to the container
    document.getElementById('inputrow').appendChild(row);
}
 function removeRow(row) {
	    // Find all input elements inside the row
	    const inputs = row.querySelectorAll('input');
	    // Clear the IDs of the input fields
	    inputs.forEach(input => {
	        input.removeAttribute('id'); // Remove the 'id' attribute
	    });
	    // Remove the row from the DOM
	    row.remove();
	    // After removal, update the IDs of all remaining rows
	    updateRowIds();
	}

 function updateRowIds() {
	 indiawinsNavtexCounter=$("#indiawinsNavtexCounter").val();
	 $("#indiawinsNavtexCounter").val(indiawinsNavtexCounter-1);
     const rows = document.querySelectorAll('.input-row');
     // Loop through each row and renumber the IDs to be sequential
     rows.forEach((row, index) => {
         const newRowId = "latLonCordinates" + (index + 2); // Start from 2 instead of 1
         row.setAttribute("id", newRowId);
         // Loop through the input fields in this row and update their IDs
         const inputs = row.querySelectorAll('input');
         inputs.forEach(input => {
             const currentId = input.getAttribute('id');
             const newId = currentId.replace(/\d+$/, (index + 2)); // Replace the last digit with the new index
             input.setAttribute('id', newId);
         });
     });
     const totalRows = rows.length;
     counterForNavtex = totalRows + 2; 
 }
</script>