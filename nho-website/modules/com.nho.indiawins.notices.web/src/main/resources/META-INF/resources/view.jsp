<%@page import="com.nho.service.service.OcChartLocalServiceUtil"%>
<%@page import="com.nho.service.model.OcChart"%>
<%@page import="java.util.List"%>
<script src="https://cdn.ckeditor.com/ckeditor5/41.3.1/classic/ckeditor.js"></script>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css" integrity="sha512-SnH5WK+bZxgPHs44uWIX+LLJAJ9/2PkPKZ5QiAj6Ta86w+fsb2TkcmfRyVX3pBnMFcV7oQPJkl9QevSCWr3W6A==" crossorigin="anonymous" referrerpolicy="no-referrer" />
<%@ include file="/init.jsp" %>
<portlet:resourceURL var ="indiaWinsTAndPNoticesDataUrl" id="/india/wins/t/and/p/notices/data"></portlet:resourceURL>
<div class="add-new-button">
<h2>India Wins T&P Notices<button type="button" id="add-new">Add new</button></h2>
</div>
<%@ include file="/table.jsp" %>
<style>
.indiaWinsNotice .form-group .input-group.latlonginput input{
 width:50%;
}
.indiaWinsNotice .input_fields_wrap input{
width:22% ;
}
.indiaWinsNotice .input_fields_wrap .input-group{
gap:15px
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

</style>
<form>
    <div class="INTM-Monthly-Data postbox indiaWinsNotice hide">
        <div id="hb_navarea_form_meta_box" class="postbox ">
            <div class="inside">
            <div id="navarea-from-table">
                <div class="row clearfix">
                    <div class="col-sm-6">
                        <label for="feature">Feature</label>
                        <div class="form-group form-float radioGroup">
                            <input type="radio" id="misc" name="feature" value="misc">
                            <label for="misc">Misc</label>

                            <input type="radio" class="radio-field" id="point" name="feature" value="point"><label for="point">Point</label>

                            <input type="radio" class="radio-field" id="circle" name="feature" value="circle"><label for="circle">Circle</label>
 
                            <input type="radio" class="radio-field" id="polygon" name="feature" value="polygon" checked=""><label for="polygon">Polygon</label>

                            <input type="radio" class="radio-field" id="arc" name="feature" value="arc"><label for="arc">ARC</label>

                        </div>
                    </div>
					<div class="col-md-6 hide radius">
						<div class="form-group">
							<p class="tab-form-main-heading">radius</p>
							<input type="text" class="form-control" id="radius" value=""
								placeholder="" />
						</div>
					</div>
					<div class="col-sm-6">
                        <label for="types">Type</label>
                        <div class="form-group form-float">
                            <select name="types" style="width:100%;" fdprocessedid="tkoymn" id="notice-type">
                                <option value="" hidden="">Select Type</option>
                                <option value="Survey Operation">Survey Operation</option>
                                <option value="Firing">Firing</option>
                                <option value="Rocket Launch">Rocket Launch</option>
                                <option value="Piracy">Piracy</option>
                                <option value="MISC">MISC</option>
                                <option value="Navaids">Navaids</option>
                                <option value="Nav Danger">Nav Danger</option>
                                <option value="Man Overboard">Man Overboard</option>
                                <option value="Distress">Distress</option>
                                <option value="Rig">Rig</option>
                                <option value="Buoy">Buoy</option>
                                <option value="Light">Light</option>
                            </select>
                        </div>
                    </div>
                </div>
                <div class="row clearfix">
                    <div class="col-sm-6">
                        <label for="date">Date</label>
                        <div class="form-group form-float">
                            <input id="datedatepicker" name="date" type="date" style="width: 100%" value="" class="code">
                        </div>
                    </div>
                    <div class="col-sm-6">
                        <label for="dtg">DTG</label>
                        <div class="form-group form-float">
                            <input id="dtg" name="dtg" type="text" style="width: 100%" value="" size="50" class="code" placeholder="" fdprocessedid="ch9x5w">
                        </div>
                    </div>
                </div>
                <div class="row clearfix">
                    <div class="col-sm-6">
                        <label for="identifier">Identifier</label>
                        <div class="form-group form-float">
                        <input id="identifier" name="identifier" type="text" style="width: 100%" value="" size="50" class="code" fdprocessedid="ql58m">
                        </div>
                    </div>
                    <div class="col-sm-6">
                        <label for="general_area">General Area</label>
                        <div class="form-group form-float">
                            <select name="general_area" id="general_area" style="width: 100%; max-width: 100%" fdprocessedid="ghokoe">
                                <option value="" hidden="">Select general area</option>
                                <option value="Indian East Coast">Indian East Coast</option>
                                <option value="Indian West Coast">Indian West Coast</option>
                                <option value="Bay of Bengal">Bay of Bengal</option>
                                <option value="Andaman Sea">Andaman Sea</option>
                                <option value="Arabian Sea">Arabian Sea</option>
                                <option value="Indian Ocean">Indian Ocean</option>
                                <option value="Lakshadweep Sea">Lakshadweep Sea</option>
                            </select>
                        </div>
                    </div>
                </div>
                <div class="row clearfix" id="coordinates">
                    <div class="col-sm-6">
                        <div class="form-group form-float">
                            <label for="latitude" style="display: block;">Latitude</label>
                            <div class="input-group latlonginput">
                                <input name="lat_degree[]" type="number" id="latitute" required="" placeholder="Degree" fdprocessedid="1b0g1" required>
                                <input name="lat_minute[]" type="text" id="latitude-minute" required="" placeholder="Minute" fdprocessedid="kv5e1" required>
                                
                            </div>
                        </div>
                    </div>
                    <div class="col-sm-6">
                        <div class="form-group form-float longitudeTab">
                            <label for="longitude" style="display: block;">Longitude</label>
                            <div class="input-group latlonginput">
                                <input name="lng_degree[]" type="number" id="longitude" required="" placeholder="Degree" fdprocessedid="1jsjpq" required>
                                <input name="lng_minute[]" type="text" id="longitude-minute" required="" placeholder="Minute" fdprocessedid="zz791" required>
                                
                            </div>
                        </div>
                    </div>
                    <div class="col-md-12">
                    <div class="d-flex justify-content-end align-items-center">
                    <button class="btn btn-primary mb-3" onclick="addInputFields()" id="addMoreButton">Add more
                    <span class="input-group-addon">
                                    <span class="add_content_file" ><i class="fas fa-plus"></i></span>
                                </span>
                                </button>
                    </div>
                    </div>
                    <div class="col-md-12 input_fields_wrap" id="inputrow">
                    
                    </div>
                </div>

                    <div class="row clearfix">
                    <div class="col-sm-6">
                        <label for="place">Place</label>
                        <div class="form-group form-float">
                        <input type="text" name="place" id="place" style="width: 100%" value="" size="50" class="code" fdprocessedid="cfs1nb">
                        </div>
                    </div>
                     <div class="row">
						<div class="col-md-12">
							<div class="form-group">
								<p class="tab-form-main-heading">Charts</p>
								<div class="select-wrapper position-relative">
								 <select id="charts-data-in-np_notice" name="charts-data-in-np_notice" class="form-control selectpicker">
								<option value="please selecy">Please Select</option>
                       <%
                    List<OcChart> ocChartDatas =null;
                    try{
                    	ocChartDatas=OcChartLocalServiceUtil.getOcCharts(-1, -1);
                    }catch(Exception e){
                    }
                    int counterforPAndTNotice =1;
                    for(OcChart data:ocChartDatas){%>
                                <option value="" hidden="">Select Charts</option>
                                <option value="<%=data.getName()%>"><%=data.getName() %></option>
                                <% counterforPAndTNotice++;}%>
                                </select>
								</div>
							</div>
						</div>
					</div>
                </div>
                <div class="row clearfix">
                        <div class="col-sm-12">
                        <div class="form-group form-float">
                            <input type="checkbox" id="navarea_as_navtex" name="navarea_as_navtex">
                            <label for="navarea_as_navtex">Save as navtex</label>
                        </div>
                    <div class="col-md-12">
							<div class="form-group">
								<label for="message">Message</label>
								<div id="message"> </div>
							</div>
					</div>
                    <div class="col-sm-12">
                        <label for="status">Status</label>
                        <div class="form-group form-float">
                            <select name="status" id="status" style="width:100%" fdprocessedid="u2nasv">
                                <option value="Active">Active</option>
                                <option value="Inactive">Inactive</option>
                            </select>
                        </div>
                    </div>
                    <input id="numberOfPandTForAdd" type="hidden" name="numberOfPandTForAdd" value="">
                <button class="btn btn-primary" type="submit" value="Save" id="submit" onclick="indiaWinsTAndPNoticesData();" class="button-primary" name="submit" fdprocessedid="9osca">Save</button>
            </div>
            </div>
        </div>
    </div>
    </form>
    <script src="https://cdn.tiny.cloud/1/API-KEY/tinymce/5/tinymce.min.js" referrerpolicy="origin"></script>
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <script src="https://s.cdpn.io/55638/selectize.min.0.6.9.js"></script>
    <script>
        tinymce.init({
            selector: '#myTextarea',
            branding: false
        });
        $(document).ready(function () {
        // Add new latitude field when plus icon is clicked
        $('.form-float').on('click', '.add_content_file', function () {
            var newInputGroup = $('<div class="input-group">' +
                '<input name="lat_degree[]" type="number" required="" placeholder="Degree" fdprocessedid="1b0g1">' +
                '<input name="lat_minute[]" type="text" required="" placeholder="Minute" fdprocessedid="kv5e1">' +
                '<span class="remove-field"><i class="fas fa-times"></i></span>' +
                '</div>');
            $(this).closest('.form-group').append(newInputGroup);
        });

        
        //multiselect
			var selector = $('#charts');
			selector.selectize({
			  plugins: ['remove_button']
			});

        //end muiltiselect
        
        // Remove latitude field when cross icon is clicked
        $('.form-float').on('click', '.remove-field', function () {
            $(this).parent('.input-group').remove();
        });
    });
        
        /*for fetch the value from jQuery for backend ritika thapliyal*/
       function indiaWinsTAndPNoticesData() {
    	counterInPandTForAdd=$("#numberOfPandTForAdd").val();
       	coditionForLoop=counterInPandTForAdd*4;
   		feature = $("input[name='feature']:checked").val();
   		noticeType = $("#notice-type").val();
   		dateOfCreation = $("#datedatepicker").val();
   		dtg = $("#dtg").val();
   		identifier = $("#identifier").val();
   		generalArea = $("#general_area").val();
   		latitute = $("#latitute").val();
   		latitudeMinute = $("#latitude-minute").val();
   		longitude = $("#longitude").val();
   		longitudeMinute = $("#longitude-minute").val();
   		place = $("#place").val();
   		chartsValue = $("#charts-data-in-np_notice").val();
   		var charts=chartsValue.toString();
   		saveAsNavtex = $("#navarea_as_navtex").val();
   		message = $("#message").val();
   		status = $("#status").val();
   		radius = $("#radius").val();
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
   		$
   				.ajax({
   					type : "POST",
   					url : "${indiaWinsTAndPNoticesDataUrl}",
   					data : {
   						"<portlet:namespace/>feature" : feature,
   						"<portlet:namespace/>navtexType" : noticeType,
   						"<portlet:namespace/>dateOfCreation" : dateOfCreation,
   						"<portlet:namespace/>dtg" : dtg,
   						"<portlet:namespace/>identifier" : identifier,
   						"<portlet:namespace/>generalArea" : generalArea,
   						"<portlet:namespace/>latitute" : latitute,
   						"<portlet:namespace/>latitudeMinute" : latitudeMinute,
   						"<portlet:namespace/>longitude" : longitude,
   						"<portlet:namespace/>longitudeMinute" : longitudeMinute,
   						"<portlet:namespace/>place" : place,
   						"<portlet:namespace/>charts" : charts,
   						"<portlet:namespace/>saveAsNavtex" : saveAsNavtex,
   						"<portlet:namespace/>message" : message,
   						"<portlet:namespace/>status" : status,
						"<portlet:namespace/>radius" : radius,
						"<portlet:namespace/>valueOfData": valueOfData,
   					},
   					success : function(data) {
   					   $(".add-new-button").removeClass("hide");
   					   $(".INTM-Monthly-Data").addClass("hide");
   					   $(".table-nowrap").removeClass("hide");
   					},
   				});
   	}
       
       let counterInNavtex = 1; // To keep track of the number of added input fields
       function addInputFields() {
    	  counterInPandTForAdd++;
          $("#numberOfPandTForAdd").val(counterInPandTForAdd);
           const row = document.createElement("div");
           row.setAttribute("class", "input-row");

           // Create four input fields with unique IDs
           for (let i = 0; i < 4; i++) {
               const input = document.createElement("input");
               const inputId = "inputField_" + (counterInNavtex + i);
               input.setAttribute("type", "text");
               input.setAttribute("id", inputId);
               input.setAttribute("class", "input-field");
               input.setAttribute("placeholder", "Input " + (i + 1));
               row.appendChild(input);
           }
           const removeButton = document.createElement("button");
           removeButton.classList.add('btn','btn-primary','ml-3', 'removebtn');
    	    var removeIcon =document.createElement('i');
    	    removeIcon.classList.add('fas','fa-times');
           removeButton.appendChild(removeIcon);
           removeButton.onclick = function() {
           inputrow.removeChild(row); // Remove the row when the remove button is clicked
           };
           row.appendChild(removeButton);
           document.getElementById('inputrow').appendChild(row);
           counterInNavtex = counterInNavtex + 4; // Increment the counter for next set of input fields
       }

       ClassicEditor
       .create( document.querySelector( '#message' ) )
       .catch( error => {
           console.error( error );
       } );
       
       /*for showing radius field in click of circle and arc by ritika thapliyal*/
   	$("input[name='feature']").change(function() {
   		   if($(this).val() == "circle" || $(this).val() == "arc" ){
   		      $(".radius").removeClass("hide");
   		   }else{
   			   $(".radius").addClass("hide");
   		   }
   		});
       
   	document.addEventListener("DOMContentLoaded", function() {
   	    // Get all radio buttons with class radio-field
   	    var radioButtons = document.querySelectorAll('.radio-field');
   	    // Get the button to hide/show
   	    var addMoreButton = document.getElementById('addMoreButton');

   	    // Add change event listener to each radio button
   	    radioButtons.forEach(function(radioButton) {
   	        radioButton.addEventListener('change', function() {
   	            // If the second radio button is checked
   	            if (document.getElementById('circle').checked) {
   	                // Hide the button
   	                addMoreButton.style.display = 'none';
   	            } else {
   	                // Otherwise, show the button
   	                addMoreButton.style.display = 'block';
   	            }
   	        });
   	    });
   	});
   	
   	/*for show form in the click of add button and code by ritika thapliyal*/
   	$("#add-new").click(function () {
   		$(".table-nowrap").addClass("hide");
   		$(".INTM-Monthly-Data").removeClass("hide");
   		$(".add-new-button").addClass("hide");
   	});
        </script>
