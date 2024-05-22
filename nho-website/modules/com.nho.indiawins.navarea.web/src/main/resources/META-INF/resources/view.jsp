<%@page import="com.nho.service.service.OcChartLocalServiceUtil"%>
<%@page import="com.nho.service.model.OcChart"%>
<%@page import="java.util.List"%>
<script src="https://cdn.ckeditor.com/ckeditor5/41.3.1/classic/ckeditor.js"></script>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css" integrity="sha512-SnH5WK+bZxgPHs44uWIX+LLJAJ9/2PkPKZ5QiAj6Ta86w+fsb2TkcmfRyVX3pBnMFcV7oQPJkl9QevSCWr3W6A==" crossorigin="anonymous" referrerpolicy="no-referrer" />
<%@ include file="/init.jsp" %>
<portlet:resourceURL var ="indiaWinsNavAreaDataUrl" id="/india/wins/nav/area/data"></portlet:resourceURL>
<div class="add-new-button d-flex justify-content-between mb-2">
<h2 class="heading-color">India Wins Navarea</h2>
<button class="btn btn-primary" type="button" id="add-new">Add new</button>
</div>
<%@ include file="/table.jsp" %>
<style>
.indiaWinsNavareaDataform .form-group .input-group.latlonginput input{
 width:100%;
}
.indiaWinsNavareaDataform .input_fields_wrap input{
width:100% ;
font-weight: 300;
    font-size: 14px;
}
.indiaWinsNavareaDataform .input_fields_wrap .input-group{
gap:15px
}
.form-group {
    margin-bottom: 0rem;
}
.indiaWinsNavareaDataform .radioGroup{
    display: flex;
    align-items: center;
    justify-content: center;
    gap: 10px;

}
.indiaWinsNavareaDataform .radioGroup label{
    margin-bottom: 0;
    padding-bottom: 0;
}

.ck.ck-powered-by{
display:none;
}
.indiaWinsNavareaDataform .charts-list input{
width:100% !important;
}
#inputrow .col-2{
align-items: center;
    justify-content: end;
    display: flex;
}

</style>
    <div class="INTM-Monthly-Data postbox indiaWinsNavareaDataform hide">
        <div id="hb_navarea_form_meta_box" class="postbox ">
            <div class="inside">
            <div id="navarea-from-table">
                <div class="row clearfix">
                    <div class="col-sm-6">
                        <label for="feature">Feature</label>
                        <div class="form-group form-float radioGroup">
                            <input type="radio" class="radio-field" id="misc" name="feature" value="misc">
                            <label for="misc">Misc</label>

                            <input type="radio" class="radio-field" id="point" name="feature" value="point"><label for="point">Point</label>

                            <input type="radio" class="radio-field" id="circle" name="feature" value="circle"><label for="circle">Circle</label>

                            <input type="radio"class="radio-field" id="polygon" name="feature" value="polygon" checked=""><label for="polygon">Polygon</label>

                            <input type="radio"class="radio-field" id="arc" name="feature" value="arc"><label for="arc">ARC</label>

                        </div>
	               <div class="col-md-6 hide radius">
					<div class="form-group">
						<p class="tab-form-main-heading">radius</p>
						<input type="text" class="form-control" id="radius" value="" placeholder=""/>	
					</div>
				 </div>
                    </div>
                    <div class="col-sm-6">
                        <label for="types">Type</label>
                        <div class="form-group form-float">
                            <select name="types" style="width:100%;" fdprocessedid="tkoymn" id="type-of-nav-area"> 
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
                            <select name="general_area" id="general_area" style="width: 100%; max-width: 100%" fdprocessedid="ghokoe" >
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
                    <div class="col-sm-5">
                        <div class="form-group form-float">
                            <label for="latitude" style="display: block;">Latitude</label>
                            <div class="input-group latlonginput">
                                <input name="lat_degree[]" type="number" id="latitude-num" required="" placeholder="Degree" fdprocessedid="1b0g1" required>
                                <input name="lat_minute[]" type="text" id="latitude-minute" required="" placeholder="Minute" fdprocessedid="kv5e1" required>
                            </div>
                        </div>
                    </div>
                    <div class="col-sm-5">
                        <div class="form-group form-float longitudeTab">
                            <label for="longitude" style="display: block;">Longitude</label>
                            <div class="input-group latlonginput">
                                <input name="lng_degree[]" id="longitude-num" type="number" required="" placeholder="Degree" fdprocessedid="1jsjpq" required>
                                <input name="lng_minute[]" id="longitude-minute" type="text" required="" placeholder="Minute" fdprocessedid="zz791" required>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-2">
                    <div class="d-flex justify-content-end align-items-center h-100">
                    <a class="btn btn-primary mt-2" onclick="addInputFields()" id="addMoreButton">Add more
                    <span class="input-group-addon">
                                    <span class="add_content_file" ><i class="fas fa-plus"></i></span>
                                </span>
                                </a>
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

						<div class="col-sm-6">
							<div class="form-group">
								<p class="tab-form-main-heading">Charts</p>
								<div class="select-wrapper position-relative">
								 <select id="charts-data-in-navarea" name="charts-data-in-navarea" class="form-control selectpicker" multiple>
								<option value="">Please Select</option>
                     <%
                    List<OcChart> ocChartDatas =null;
                    try{
                    	ocChartDatas=OcChartLocalServiceUtil.getOcCharts(-1, -1);
                        for(OcChart data:ocChartDatas){%>
                                <option value="<%=data.getOcChartId()%>"><%=data.getOcChartId()%> -- <%=data.getName() %></option>
                     <%
                     }
                    }catch(Exception e){
                    }%>
                                </select>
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
                    <input id="numberOfNavAreaForAdd" type="hidden" name="numberOfNavAreaForAdd" value="">
            </div>
            </div>
        </div>
        <button class="btn btn-primary" type="submit" value="Save" id="submit" onclick="indiaWinsNavAreaData();" class="button-primary" name="submit" fdprocessedid="9osca">Save</button>
    </div>
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
     <script src="https://s.cdpn.io/55638/selectize.min.0.6.9.js"></script>
    <script>
    
    $(document).ready(function () {
    	var selector = $('#charts');
		selector.selectize({
		  plugins: ['remove_button']
		});

    });
        
        /*for fetch the value from jQuery for backend code by ritika thapliyal*/
        function indiaWinsNavAreaData(){
     	   counterInIndiaWinsNavAreaForAdd=$("#numberOfNavAreaForAdd").val();
     	   coditionForLoop=counterInIndiaWinsNavAreaForAdd*4;
     	   feature=$("input[name='feature']:checked").val();
     	   typeOfNavArea=$("#type-of-nav-area").val();
     	   dateOfCreation=$("#datedatepicker").val();
     	   dtg=$("#dtg").val();
     	   identifier=$("#identifier").val();
     	   generalArea=$("#general_area").val();
     	   latitude=$("#latitude-num").val();
     	   latitudeMinute=$("#latitude-minute").val();
     	   longitude=$("#longitude-num").val();
     	   longitudeMinute=$("#longitude-minute").val();
     	   place=$("#place").val();
     	   var chartsValues = [];
  	       var selectedOptions = $("#charts-data-in-navarea").val();
  	       if (selectedOptions) {
  	        selectedOptions.forEach(function(value) {
  	            chartsValues.push(value);
  	        });
  	       }
  	       if (chartsValues.length === 0) {
  	        console.log("No values selected");
  	       }else {
  	        console.log("Selected values:", chartsValues);
  	        var charts = JSON.stringify(chartsValues);
  	        console.log(charts);
  	       }
     	   saveAsNavtex=$("#navarea_as_navtex").val();
     	   var message = $(".ck-editor__main").text();
     	   status=$("#status").val();
     	   radius = $("#radius").val();
     	   var addedFieldValues = []; // Initialize an empty array to store values
     	    addedFieldValues.push(latitude);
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
        	   $.ajax({
        	   type: "POST",
        	   url: "${indiaWinsNavAreaDataUrl}",
        	   data: {
        		   "<portlet:namespace/>feature": feature,
        		   "<portlet:namespace/>typeOfNavArea": typeOfNavArea,
        		   "<portlet:namespace/>dateOfCreation": dateOfCreation,
        		   "<portlet:namespace/>dtg": dtg,
        		   "<portlet:namespace/>identifier": identifier,
        		   "<portlet:namespace/>generalArea": generalArea,
        		   "<portlet:namespace/>latitude": latitude,
        		   "<portlet:namespace/>latitudeMinute": latitudeMinute,
        		   "<portlet:namespace/>longitude": longitude,
        		   "<portlet:namespace/>longitudeMinute": longitudeMinute,
        		   "<portlet:namespace/>place": place,
     	   	       "<portlet:namespace/>charts": charts,
	     	   	   "<portlet:namespace/>saveAsNavtex": saveAsNavtex,
	     	   	   "<portlet:namespace/>message": message,
	     	   	   "<portlet:namespace/>status": status,
	     	       "<portlet:namespace/>radius" : radius,
	     	   	   "<portlet:namespace/>valueOfData": valueOfData,
     	   		
        	   },
     	   success: function (data) {
	     	   $(".add-new-button").removeClass("hide");
	   		   $(".INTM-Monthly-Data").addClass("hide");
	   		   $(".table-nowrap").removeClass("hide");
	   		   window.location.reload()
     	    },});
     }
        
        let counterInNavArea = 1; 
        function addInputFields() {
            // Update the counterInIndiaWinsNavAreaForAdd
            let counterInIndiaWinsNavAreaForAdd = $("#numberOfNavAreaForAdd").val();
            counterInIndiaWinsNavAreaForAdd++;
            $("#numberOfNavAreaForAdd").val(counterInIndiaWinsNavAreaForAdd);

            const row = document.createElement("div");
            row.setAttribute("class", "input-row row mt-3"); // Ensure the row uses Bootstrap's row class and adds some margin-top

            // Create two col-6 containers
            const col1 = document.createElement("div");
            col1.setAttribute("class", "col-5");

            const col2 = document.createElement("div");
            col2.setAttribute("class", "col-5");
            
            const col3 = document.createElement("div");
            col3.setAttribute("class", "col-2");
            const placeholders = ["Degree", "Minute", "Degree", "Minute"];
            // Create four input fields and distribute them into the two columns
            for (let i = 0; i < 4; i++) {
                const input = document.createElement("input");
                const inputId = "inputField_" + (counterInNavArea + i);
                input.setAttribute("type", "text");
                input.setAttribute("id", inputId);
                input.setAttribute("class", "form-control mb-2"); // Add Bootstrap form-control class and some margin-bottom
                input.setAttribute("placeholder", placeholders[i]);
                if (i < 2) {
                    col1.appendChild(input);
                } else {
                    col2.appendChild(input);
                }
            }

            // Create the remove button
            const removeButton = document.createElement("button");
            removeButton.classList.add('btn', 'btn-primary', 'ml-3', 'removebtn');
            const removeIcon = document.createElement('i');
            removeIcon.classList.add('fas', 'fa-times');
            removeButton.appendChild(removeIcon);

            removeButton.onclick = function() {
                document.getElementById('inputrow').removeChild(row); // Remove the row when the remove button is clicked
                counterInIndiaWinsNavAreaForAdd--;
                $("#numberOfNavAreaForAdd").val(counterInIndiaWinsNavAreaForAdd); // Update the counter when a row is removed
            };

            col3.appendChild(removeButton);
            // Append columns to the row
            row.appendChild(col1);
            row.appendChild(col2);

            // Append the remove button to the row
            row.appendChild(col3);

            // Append the row to the container
            document.getElementById('inputrow').appendChild(row);

            // Increment the counter for the next set of input fields
            counterInNavArea = counterInNavArea + 4;
        }
   
   //editor
   ClassicEditor
   .create( document.querySelector( '#message' ) )
   .catch( error => {
       console.error( error );
   });
   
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