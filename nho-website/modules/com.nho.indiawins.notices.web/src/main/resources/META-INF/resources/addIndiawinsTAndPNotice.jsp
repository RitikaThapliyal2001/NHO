<%@page import="com.nho.service.model.IndiaWinsTAndPNoticeAdd"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="com.liferay.portal.kernel.util.Validator"%>
<%@page import="com.nho.service.model.IndiaWinsTAndPNotices"%>
<%@page import="com.nho.service.service.OcChartLocalServiceUtil"%>
<%@page import="com.nho.service.model.OcChart"%>
<%@page import="java.util.List"%>
<%@ include file="/init.jsp" %>
<portlet:resourceURL var ="indiaWinsTAndPNoticesDataUrl" id="/india/wins/t/and/p/notices/data"></portlet:resourceURL>
<portlet:resourceURL var ="addPAndTDataCounterUrl" id="/add/p/and/t/data/counter"></portlet:resourceURL>
<portlet:resourceURL var ="addIndiawinsPAndTDataUrl" id="/add/p/and/t/data"></portlet:resourceURL>
<%
IndiaWinsTAndPNotices dataForEdit=null;
List<IndiaWinsTAndPNoticeAdd> dataOfNoticeAdd=null;
int noticeCounter=1;

if(Validator.isNotNull(request.getAttribute("dataForEdit"))){
	dataForEdit=(IndiaWinsTAndPNotices)request.getAttribute("dataForEdit");
} 
if(Validator.isNotNull(request.getAttribute("indiawinsCounter"))){
	noticeCounter=(int)request.getAttribute("indiawinsCounter");
}
if (Validator.isNotNull(request.getAttribute("dataOfTAndPNoticeAdd"))) {
	dataOfNoticeAdd  = (List<IndiaWinsTAndPNoticeAdd>) request.getAttribute("dataOfTAndPNoticeAdd");
	System.out.println("dataOfNoticeAdd is ------------------"+dataOfNoticeAdd);
}
%>
<style>
.indiaWinsNotice .form-group .input-group.latlonginput input{
    width:100%;
}
.indiaWinsNotice .input_fields_wrap input{
    width:100% ;
font-weight: 300;
    font-size: 14px;
}
.indiaWinsNotice .input_fields_wrap .input-group{
gap:15px
}
.form-group {
    margin-bottom: 0rem;
}
.indiaWinsNotice .radioGroup{
    display: flex;
    align-items: center;
    justify-content: center;
    gap: 10px;

}
.indiaWinsNotice .radioGroup label{
    margin-bottom: 0;
    padding-bottom: 0;
}

.ck.ck-powered-by{
display:none;
}
.indiaWinsNotice .charts-list input{
width:100% !important;
}
 .nho-btn-group{
    gap:10px;        
  }

</style>
    <div class="INTM-Monthly-Data postbox indiaWinsNotice">
    <input id="indiawinsPAndTCounter" type="hidden" name="indiawinsPAndTCounter" value="1">
    <input id="primaryKey" type="hidden" name="primaryKey" value="">
        <div id="hb_navarea_form_meta_box" class="postbox ">
            <div class="inside">
            <div id="navarea-from-table">
                <div class="row clearfix">
                    <div class="col-sm-6">
                        <label for="feature">Feature</label>
                        <div class="form-group form-float radioGroup">
                            <input value="misc" type="radio"<%=dataForEdit!=null &&dataForEdit.getFeature().equals("misc")?"checked":StringPool.BLANK%> id="misc" name="feature"/>
                            <label for="misc">Misc</label>

                            <input value="point" type="radio"<%=dataForEdit!=null &&dataForEdit.getFeature().equals("point")?"checked":StringPool.BLANK%> class="radio-field" id="point" name="feature"/><label for="point">Point</label>

                            <input value="circle"  type="radio"<%=dataForEdit!=null &&dataForEdit.getFeature().equals("circle")?"checked":StringPool.BLANK%> class="radio-field" id="circle" name="feature"/><label for="circle">Circle</label>
 
                            <input value="polygon" type="radio"<%=dataForEdit!=null &&dataForEdit.getFeature().equals("polygon")?"checked":StringPool.BLANK%> class="radio-field" id="circle" name="feature"/><label for="polygon">Polygon</label>

                            <input value="arc" type="radio"<%=dataForEdit!=null &&dataForEdit.getFeature().equals("arc")?"checked":StringPool.BLANK%> class="radio-field" id="arc" name="feature"/><label for="arc">ARC</label>
                        </div>
                    </div>
					<div class="col-md-6 hide radius">
						<div class="form-group">
							<p class="tab-form-main-heading">Radius</p>
							<input type="text" class="form-control" id="radius" value="<%=Validator.isNotNull(dataForEdit)&&Validator.isNotNull(dataForEdit.getRadius())?dataForEdit.getRadius():"" %>"
								placeholder="" />
						</div>
					</div>
                </div>
                <div class="row clearfix">
                    <div class="col-sm-6">
                        <label for="date">Date*</label>
                        <div class="form-group form-float">
                            <input id="datedatepicker" name="date" type="date" style="width: 100%" value="<%=dataForEdit!=null&&dataForEdit.getDateOfCreation()!=null?new SimpleDateFormat("yyyy-MM-dd").format(dataForEdit.getDateOfCreation()):StringPool.BLANK %>" class="code">
                        <p class="tab-form-sub-heading fieldAlert hide" id="dateValidation" style="color: red;">Please Enter Date</p>
                        </div>
                    </div>
                    <div class="col-sm-6">
                        <label for="dtg">Source*</label>
                        <div class="form-group form-float">
                            <input id="source" name="source" type="text" style="width: 100%" value="<%=Validator.isNotNull(dataForEdit)&&Validator.isNotNull(dataForEdit.getSource())?dataForEdit.getSource():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w">
                        </div>
                    <p class="tab-form-sub-heading fieldAlert hide" id="sourceValidation" style="color: red;">Please Enter Source</p>
                    </div>
                </div>
                <div class="row clearfix">
                    <div class="col-sm-12">
                        <label for="identifier">Identifier*</label>
                        <div class="form-group form-float">
                        <input id="identifier" name="identifier" type="text" style="width: 100%" value="<%=Validator.isNotNull(dataForEdit)&&Validator.isNotNull(dataForEdit.getIdentifier())?dataForEdit.getIdentifier():"" %>" size="50" class="code" fdprocessedid="ql58m">
                        </div>
                    <p class="tab-form-sub-heading fieldAlert hide" id="identifierValidation" style="color: red;">Please Enter Identifier</p>
                    </div>
                </div>
              <%if(Validator.isNotNull(dataOfNoticeAdd)){
                	 String noticeUpdateCount = "";
                     int maxCounter = 0; 
                for (IndiaWinsTAndPNoticeAdd noticeAdd : dataOfNoticeAdd) {
                	String counter = noticeAdd.getCounter();
                    try {
                        int currentCounter = Integer.parseInt(counter);
                        if (currentCounter > maxCounter) {
                            maxCounter = currentCounter; // Update maxCounter if current counter is greater
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                
                %>
                <div class="row clearfix" id="coordinates">
                    <div class="col-sm-5">
                        <div class="form-group form-float">
                            <label for="latitude" style="display: block;">Latitude</label>
                            <div class="input-group latlonginput">
                                <input name="lat_degree[]" type="number" id="latitute<%=noticeCounter%>" value="<%=Validator.isNotNull(noticeAdd)&&Validator.isNotNull(noticeAdd.getLatitude())?noticeAdd.getLatitude():""%>" required="" placeholder="Degree" fdprocessedid="1b0g1" required>
                                <input name="lat_minute[]" type="text" id="latitude-minute<%=noticeCounter%>" value="<%=Validator.isNotNull(noticeAdd)&&Validator.isNotNull(noticeAdd.getLatitudeMinute())?noticeAdd.getLatitudeMinute():""%>" required="" placeholder="Minute" fdprocessedid="kv5e1" required>
                                
                            </div>
                        </div>
                    </div>
                    <div class="col-sm-5">
                        <div class="form-group form-float longitudeTab">
                            <label for="longitude" style="display: block;">Longitude</label>
                            <div class="input-group latlonginput">
                                <input name="lng_degree[]" type="number" id="longitude<%=noticeCounter%>" value="<%=Validator.isNotNull(noticeAdd)&&Validator.isNotNull(noticeAdd.getLongitude())?noticeAdd.getLongitude():""%>" required="" placeholder="Degree" fdprocessedid="1jsjpq" required>
                                <input name="lng_minute[]" type="text" id="longitude-minute<%=noticeCounter%>"  value="<%=Validator.isNotNull(noticeAdd)&&Validator.isNotNull(noticeAdd.getLongitudeMinute())?noticeAdd.getLongitudeMinute():""%>" required="" placeholder="Minute" fdprocessedid="zz791" required>
                                
                            </div>
                        </div>
                    </div>
                     <%
                     noticeCounter =noticeCounter+1;
                }
                %>
                  <input id="indiawinsPAndTCounterInUpdate" type="hidden" name="indiawinsPAndTCounterInUpdate" value="<%=maxCounter%>">
                    <div class="col-md-2">
                    <div class="d-flex  align-items-center h-100">
                    <a class="btn btn-primary mb-3 mt-5" onclick="addInputFields();addPAndTDataCounter();" id="addMoreButton">Add more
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
                                <input name="lat_degree[]" type="number" id="latitute<%=noticeCounter%>" required="" placeholder="Degree" fdprocessedid="1b0g1" required>
                                <input name="lat_minute[]" type="text" id="latitude-minute<%=noticeCounter%>" required="" placeholder="Minute" fdprocessedid="kv5e1" required>
                                
                            </div>
                        </div>
                    </div>
                    <div class="col-sm-5">
                        <div class="form-group form-float longitudeTab">
                            <label for="longitude" style="display: block;">Longitude</label>
                            <div class="input-group latlonginput">
                                <input name="lng_degree[]" type="number" id="longitude<%=noticeCounter%>" required="" placeholder="Degree" fdprocessedid="1jsjpq" required>
                                <input name="lng_minute[]" type="text" id="longitude-minute<%=noticeCounter%>" required="" placeholder="Minute" fdprocessedid="zz791" required>
                                
                            </div>
                        </div>
                    </div>
                    <div class="col-md-2">
                    <div class="d-flex  align-items-center h-100">
                    <a class="btn btn-primary mb-3 mt-5" onclick="addInputFields();addPAndTDataCounter();" id="addMoreButton">Add more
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
        noticeCounter =noticeCounter+1;
                  }%>
                    <div class="row clearfix">
                     <div class="col-sm-6">
                        <label for="dtg">Place*</label>
                        <div class="form-group form-float">
                            <input id="place" name="place" type="text" style="width: 100%" value="<%=Validator.isNotNull(dataForEdit)&&Validator.isNotNull(dataForEdit.getPlace())?dataForEdit.getPlace():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w">
                       <p class="tab-form-sub-heading fieldAlert hide" id="placeValidation" style="color: red;">Please Enter Place</p>
                        </div>
                    </div>
                    
						<div class="col-md-6">
							<div class="form-group">
								<p class="tab-form-main-heading">Charts*</p>
								<div class="select-wrapper position-relative">
								 <select id="charts-data-in-np_notice" name="charts-data-in-np_notice" class="form-control selectpicker" multiple>
								<option value="">Please Select</option>
                       <%
                    List<OcChart> ocChartDatas =null;
                    try{
                    	ocChartDatas=OcChartLocalServiceUtil.getOcCharts(-1, -1);
                    	for(OcChart data:ocChartDatas){%>
                           <option value="<%=data.getOcChartId()%>"><%=data.getOcChartId()%> -- <%=data.getName()%></option>
                      <%  }
                    }catch(Exception e){
                    }%>

                                </select>
                        <p class="tab-form-sub-heading fieldAlert hide" id="chartsValidation" style="color: red;">Please Select Charts</p>
								</div>
							</div>
					</div>
                </div>
                <div class="row clearfix">
                        <div class="col-sm-12">
                 <div class="col-sm-12">
                        <label for="place">Notice</label>
                        <div class="form-group form-float">
                        <input type="text" name="notice" id="notice" style="width: 100%" value="<%=Validator.isNotNull(dataForEdit)&&Validator.isNotNull(dataForEdit.getNotice())?dataForEdit.getNotice():"" %>" size="50" class="code" fdprocessedid="cfs1nb">
                        </div>
                 </div>
                   <div class="col-sm-12">
                        <label for="status">Status</label>
                        <div class="form-group form-float">
                            <select name="status" id="status" style="width:100%" fdprocessedid="u2nasv">
                                <option value="Active"<%=dataForEdit!=null &&dataForEdit.getStatusOfTAndPNotice().equals("Active")?"selected":""%>>Active</option>
                                <option value="Inactive"<%=dataForEdit!=null &&dataForEdit.getStatusOfTAndPNotice().equals("Inactive")?"selected":""%>>Inactive</option>
                            </select>
                    </div>
                    </div> 
                    <div class="col-md-12">
							<div class="form-group">
								<label for="message">Message</label>
								<div id="message"><%=Validator.isNotNull(dataForEdit)&&Validator.isNotNull(dataForEdit.getMessage())?dataForEdit.getMessage():"" %></div>
							</div>
					</div>
                    <input id="numberOfPandTForAdd" type="hidden" name="numberOfPandTForAdd" value="">
                  <%if(dataForEdit==null){ %>
                <button class="btn btn-primary" type="submit" value="Save" id="submit" onclick="indiaWinsTAndPNoticesData('<%=Validator.isNotNull(dataForEdit)&&Validator.isNotNull(dataForEdit.getIndiaWinsTAndPNoticesId())?dataForEdit.getIndiaWinsTAndPNoticesId():"" %>','submit');" class="button-primary" name="submit" fdprocessedid="9osca">Save</button>
                  <%}if(dataForEdit!=null){ %>
                <button class="btn btn-primary" type="submit" value="Save" id="submit" onclick="indiaWinsTAndPNoticesData('<%=Validator.isNotNull(dataForEdit)&&Validator.isNotNull(dataForEdit.getIndiaWinsTAndPNoticesId())?dataForEdit.getIndiaWinsTAndPNoticesId():"" %>','update');" class="button-primary" name="submit" fdprocessedid="9osca">Update</button>
                <button type="button" class="btn btn-primary sub" id="PandTNoticeDataCancle">
							Cancel
				</button>
				<%} %>
            </div>
            </div>
        </div>
    </div>
    </div>
    </div>
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <script src="https://s.cdpn.io/55638/selectize.min.0.6.9.js"></script>
    <script>
	        $(document).ready(function () {
	        //multiselect
				var selector = $('#charts-data-in-np_notice');
				selector.selectize({
				  plugins: ['remove_button']
				});
	
	        // Remove latitude field when cross icon is clicked
	        $('.form-float').on('click', '.remove-field', function () {
	            $(this).parent('.input-group').remove();
	        });
	    });
        /*for fetch the value from jQuery for backend ritika thapliyal*/
       function indiaWinsTAndPNoticesData(indiaWinsTAndPNoticesId,applicationType) {
      	counterInPandTForAdd=$("#numberOfPandTForAdd").val();
      	coditionForLoop=counterInPandTForAdd*4;
   		feature = $("input[name='feature']:checked").val();
   		radius = $("#radius").val();
   		dateOfCreation = $("#datedatepicker").val();
   		source = $("#source").val();
   		identifier = $("#identifier").val();
   		latitute = $("#latitute").val();
   		latitudeMinute = $("#latitude-minute").val();
   		longitude = $("#longitude").val();
   		longitudeMinute = $("#longitude-minute").val();
   		place = $("#place").val();
        var chartsValues = [];
	    var selectedOptions = $("#charts-data-in-np_notice").val();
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
   		notice = $("#notice").val();
   		status = $("#status").val();
   		var message = $(".ck-editor__main").text();
		var addedFieldValues = []; // Initialize an empty array to store values
	 	addedFieldValues.push(latitute);
		addedFieldValues.push(latitudeMinute);
		addedFieldValues.push(longitude);
		addedFieldValues.push(longitudeMinute);
		for (var j = 1; j <=coditionForLoop; j++) {
		    var vaiuesOfAddedField=$("#inputField_"+j).val();
			addedFieldValues.push(vaiuesOfAddedField);
		  }
   	    var valueOfData=addedFieldValues.toString();
   	    
   	 /*apply validation in fields*/
 		submitForm= true;
 		if(!dateOfCreation){
			$("#dateValidation").removeClass("hide");
			$("#datedatepicker").focus();
			submitForm= false;
		}else{
			$("#dateValidation").addClass("hide");
		}
 		if(!source){
			$("#sourceValidation").removeClass("hide");
			$("#source").focus();
			submitForm= false;
		}else{
			$("#sourceValidation").addClass("hide");
		}
 		if(!identifier){
			$("#identifierValidation").removeClass("hide");
			$("#identifier").focus();
			submitForm= false;
		}else{
			$("#identifierValidation").addClass("hide");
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
			$("#charts-data-in-np_notices").focus();
			submitForm= false;
		}else{
			$("#chartsValidation").addClass("hide");
		}
 		if(!charts){
			$("#chartsValidation").removeClass("hide");
			$("#charts-data-in-np_notices").focus();
			submitForm= false;
		}else{
			$("#chartsValidation").addClass("hide");
		}
   	    if(submitForm){
   		$
   				.ajax({
   					type : "POST",
   					url : "${indiaWinsTAndPNoticesDataUrl}",
   					data : {
   						"<portlet:namespace/>feature" : feature,
   						"<portlet:namespace/>radius" : radius,
   						"<portlet:namespace/>dateOfCreation" : dateOfCreation,
   						"<portlet:namespace/>source" : source,
   						"<portlet:namespace/>identifier" : identifier,
   						"<portlet:namespace/>latitute" : latitute,
   						"<portlet:namespace/>latitudeMinute" : latitudeMinute,
   						"<portlet:namespace/>longitude" : longitude,
   						"<portlet:namespace/>longitudeMinute" : longitudeMinute,
   						"<portlet:namespace/>place" : place,
   						"<portlet:namespace/>charts" : charts,
   						"<portlet:namespace/>notice" : notice,
   						"<portlet:namespace/>status" : status,
   						"<portlet:namespace/>message" : message,
						"<portlet:namespace/>valueOfData": valueOfData,
						"<portlet:namespace/>indiaWinsTAndPNoticesId": indiaWinsTAndPNoticesId,
   					},
   					success : function(data) {
   					 var result = data.APP_DATA;
   					 $("#primaryKey").val(result["primaryKey"]);
   				     var primaryKey=$("#primaryKey").val();
  					 $(".add-new-button").removeClass("hide");
  					 $(".INTM-Monthly-Data").addClass("hide");
  					 $(".table-nowrap").removeClass("hide");
  					 addIndiawinsPAndTData(primaryKey,applicationType);
   					 window.location.reload();
   					},
   				});
   	}}
      function addPAndTDataCounter(){
         	var indiawinsCounter = $("#indiawinsPAndTCounter").val();
         	 $.ajax({
         		    type: "POST",
         		    url: "${addPAndTDataCounterUrl}",
         		    data: {
         					"<portlet:namespace/>indiawinsCounter": indiawinsCounter,
                     },
         		    success: function (data) {
         		    	indiawinsCounter++;
         		    	$("#indiawinsPAndTCounter").val(indiawinsCounter);
         		    },
         		    error: function (data) {},
         		  });
        }
      
       /*save data of multile add longitude and latitude  */
       function addIndiawinsPAndTData(primaryKey,applicationType) {
    	   debugger;
     	    var indiawinsCounter ="";
     	    if(applicationType=='submit'){
     	    	indiawinsCounter=$("#indiawinsPAndTCounter").val();
     	    }else if(applicationType=='update'){
     	    	indiawinsCounter=$("#indiawinsPAndTCounterInUpdate").val();
     	    }
       	    var indiawinsPAndTCounterInUpdate = $("#indiawinsPAndTCounterInUpdate").val();
       	    for (var i = 1; i <=indiawinsCounter; i++) {
       	        var latitute = $("#latitude"+i).val(); 
       	        var latitudeMinute = $("#latitude-minute"+i).val(); 
       	        var longitude = $("#longitude"+i).val(); 
       	        var longitudeMinute = $("#longitude-minute"+i).val();
       	    $.ajax({
       	        type: "POST",
       	        url: "${addIndiawinsPAndTDataUrl}",  // Replace with actual URL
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
       
       var counterInPandTNotice = "";
       var applicationType = $("#applicationType").val();
       if (applicationType == "update") {
           let indiawinsCounter = $("#indiawinsPAndTCounterInUpdate").val();
           counterInPandTNotice = parseInt(indiawinsCounter, 10) + 1;
       } else {
    	   counterInPandTNotice = 2; 
       }
       $("#indiawinsPAndTCounterInUpdate").val(counterInPandTNotice);

       // Function to add input fields dynamically
       function addInputFields() {
           let iwCounter = counterInPandTNotice; // Use the main counter for the row ID
           counterInPandTNotice++;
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
                   iwId = 'latitude';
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
        	indiawinsPAndTCounter=$("#indiawinsPAndTCounter").val();
       	 $("#indiawinsPAndTCounter").val(indiawinsPAndTCounter-1);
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
            indiawinsPAndTCounter = totalRows + 2; 
        }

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
       
       
	//editor script
   	ClassicEditor
               .create( document.querySelector( '#message' ) )
               .catch( error => {
                   console.error( error );
               } );
	
 
   	$("#PandTNoticeDataCancle").click(function () {
   		window.location.reload();
   	});
</script>