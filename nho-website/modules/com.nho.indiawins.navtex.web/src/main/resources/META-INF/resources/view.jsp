 <script src="https://cdn.ckeditor.com/ckeditor5/41.3.1/classic/ckeditor.js"></script>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css" integrity="sha512-SnH5WK+bZxgPHs44uWIX+LLJAJ9/2PkPKZ5QiAj6Ta86w+fsb2TkcmfRyVX3pBnMFcV7oQPJkl9QevSCWr3W6A==" crossorigin="anonymous" referrerpolicy="no-referrer" />
<%@ include file="/init.jsp" %>


<style>
.indiaWinsNavTexDataform .form-group .input-group.latlonginput input{
 width:50%;
}
.indiaWinsNavTexDataform .input_fields_wrap input{
width:22% ;
}
.indiaWinsNavTexDataform .input_fields_wrap .input-group{
gap:15px
}

.ck.ck-powered-by{
display:none;
}

</style>
<portlet:resourceURL var ="indiaWinsNavTexDataUrl" id="/india/wins/nav/tex/data"></portlet:resourceURL>
<portlet:resourceURL var ="indiaWinsNavTexDataofMultipleFieldUrl" id="/india/wins/nav/tex/data/of/mul/field"></portlet:resourceURL>

    <div class="INTM-Monthly-Data postbox indiaWinsNavTexDataUrl indiaWinsNavTexDataform">
        <div id="hb_navarea_form_meta_box" class="postbox ">
            <div class="inside">
            <div id="navarea-from-table">
                <div class="row clearfix">
                    <div class="col-md-6">
                        <label for="feature">Feature</label>
                        <div class="form-group form-float d-flex">
                            <input type="radio" id="misc" name="feature" value="misc">
                            <label for="misc">Misc</label>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;

                            <input type="radio" id="point" name="feature" value="point"><label for="point">Point</label>&nbsp;&nbsp;&nbsp;

                            <input type="radio" id="circle" name="feature" value="circle"><label for="circle">Circle</label>&nbsp;&nbsp;&nbsp;

                            <input type="radio" id="polygon" name="feature" value="polygon" checked=""><label for="polygon">Polygon</label>&nbsp;&nbsp;&nbsp;

                            <input type="radio" id="arc" name="feature" value="arc"><label for="arc">ARC</label>

                        </div>
                    </div>
              <div class="col-md-6 hide radius">
				<div class="form-group">
					<p class="tab-form-main-heading">radius</p>
					<input type="text" class="form-control" id="radius" value="" placeholder=""/>	
				</div>
			 </div>
                    <div class="col-sm-6">
                        <label for="types">Type</label>
                        <div class="form-group form-float">
                            <select name="types" style="width:100%;" fdprocessedid="tkoymn" id="navtex-type">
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
                            <input id="date datepicker" name="date" type="date" style="width: 100%" value="" class="code">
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
                                <input name="lat_degree[]" type="number" id="latitute" required="" placeholder="Degree" fdprocessedid="1b0g1">
                                <input name="lat_minute[]" type="text" id="latitude-minute" required="" placeholder="Minute" fdprocessedid="kv5e1">
                                
                            </div>
                        </div>
                    </div>
                    <div class="col-sm-6">
                        <div class="form-group form-float longitudeTab">
                            <label for="longitude" style="display: block;">Longitude</label>
                            <div class="input-group latlonginput">
                                <input name="lng_degree[]" type="number" class="w-30" id="longitude" required="" placeholder="Degree" fdprocessedid="1jsjpq">
                                <input name="lng_minute[]" type="text" class="w-30" id="longitude-minute" required="" placeholder="Minute" fdprocessedid="zz791">
                                
                            </div>
                        </div>
                    </div>
                    <div class="col-md-12">
                    <div class="d-flex justify-content-end align-items-center">
                    <button class="btn btn-primary mb-3" onclick="addInputFields()">Add more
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
                    <div class="col-sm-6">
                        <label for="general_area">Charts</label>
                        <div class="form-group form-float">
                            <select name="charts" id="charts" style="width: 100%; max-width: 100%" fdprocessedid="ghokoe">
                                <option value="" hidden="">Select Charts</option>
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
								<div id="message"></div>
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
                     <input id="navTexFormCounter" type="hidden" name="navTexFormCounter" value="1">
            </div>
            </div>
        </div>
    </div>
      <button type="submit" value="Save" id="submit" onclick="indiaWinsNavTexData();indiaWinsNavTexDataofMultipleField();" class="btn btn-primary" name="submit" fdprocessedid="9osca">Save</button>
   
   
   <%@ include file="/table.jsp" %>
    <script src="https://cdn.tiny.cloud/1/API-KEY/tinymce/5/tinymce.min.js" referrerpolicy="origin"></script>
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <script>
        tinymce.init({
            selector: '#myTextarea',
            branding: false
        });
        
	function indiaWinsNavTexData() {
		feature = $("input[name='feature']:checked").val();
		navtexType = $("#navtex-type").val();
		dateOfCreation = $("#date datepicker").val();
		dtg = $("#dtg").val();
		identifier = $("#identifier").val();
		generalArea = $("#general_area").val();
		latitute = $("#latitute").val();
		latitudeMinute = $("#latitude-minute").val();
		longitude = $("#longitude").val();
		longitudeMinute = $("#longitude-minute").val();
		place = $("#place").val();
		charts = $("#charts").val();
		saveAsNavtex = $("#navarea_as_navtex").val();
		message = $("#message").val();
		status = $("#status").val();
		radius = $("#radius").val();
		$
				.ajax({
					type : "POST",
					url : "${indiaWinsNavTexDataUrl}",
					data : {
						"<portlet:namespace/>feature" : feature,
						"<portlet:namespace/>navtexType" : navtexType,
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

					},
					success : function(data) {
					},
				});
	}
	
	function indiaWinsNavTexDataofMultipleField() {
		var addedFieldValues = [];
		  counterForLatitide=1;
		  if(navTexFormCounter==2){
			  counterForLatitide=counterForLatitide+4;
		  }else  if(navTexFormCounter==3){
			  counterForLatitide=counterForLatitide+8;
		  }else  if(navTexFormCounter==4){
			  counterForLatitide=counterForLatitide+12;
		  }else  if(navTexFormCounter==5){
			  counterForLatitide=counterForLatitide+16;
		  }else  if(navTexFormCounter==6){
			  counterForLatitide=counterForLatitide+20;
		  }
		navTexFormCounter = $("#navTexFormCounter").val();
		console.log(navTexFormCounter);
		latitute = $("#latitute").val();
		console.log(latitute);
		latitudeMinute = $("#latitude-minute").val();
		longitude = $("#longitude").val();
		longitudeMinute = $("#longitude-minute").val();
		var data = []; // Initialize an empty array to store latitude and longitude data
		for ( var i = 1; i <=counterForLatitide; i++) {
			var vaiuesOfAddedField=$("#addFormField"+i).val();
			addedFieldValues.push(vaiuesOfAddedField);
			console.log("addedFieldValues------"+addedFieldValues);
		}		
		var valueOfData=addedFieldValues.toString();
		console.log("addedFieldValues------"+addedFieldValues);
			$.ajax({
						type : "POST",
						url : "${indiaWinsNavTexDataofMultipleFieldUrl}",
						data : {
							"<portlet:namespace/>latitute" : latitute,
							"<portlet:namespace/>latitudeMinute" : latitudeMinute,
							"<portlet:namespace/>longitude" : longitude,
							"<portlet:namespace/>longitudeMinute" : longitudeMinute,
							"<portlet:namespace/>valueOfData" : valueOfData,
							"<portlet:namespace/>counter": navTexFormCounter,
						},
						success : function(data) {
						},
					});
		
	}
	
	function addInputFields() {
     	  /*counter value for save*/
		  navTexFormCounter=$("#navTexFormCounter").val();
     	  counterForLatitide=1;
		  if(navTexFormCounter==2){
			  counterForLatitide=counterForLatitide+4;
		  }else  if(navTexFormCounter==3){
			  counterForLatitide=counterForLatitide+8;
		  }else  if(navTexFormCounter==4){
			  counterForLatitide=counterForLatitide+12;
		  }else  if(navTexFormCounter==5){
			  counterForLatitide=counterForLatitide+16;
		  }else  if(navTexFormCounter==6){
			  counterForLatitide=counterForLatitide+20;
		  }
		// Create a new row
		  var newRow = document.createElement('div');
		  newRow.classList.add('input-group', 'mb-3');
		  // Create four input fields
		  for (var i = 1; i <= 4; i++) {
		    var input = document.createElement('input');
		    input.type = 'text';
		    input.id = 'addFormField'+counterForLatitide;
		    newRow.appendChild(input);
		    counterForLatitide++;
		  }
		  // Create a remove button
		  var removeButton = document.createElement('button');
		  removeButton.classList.add('btn','btn-primary','ml-3', 'removebtn');
		  var removeIcon =document.createElement('i');
		  removeIcon.classList.add('fas','fa-times');
		  removeButton.appendChild(removeIcon);
		  removeButton.onclick = function() {
		    newRow.remove(); // Remove the entire row when the remove button is clicked
		  };
		  //increaing value of counter	
		  navTexFormCounter++;
		  $("#navTexFormCounter").val(navTexFormCounter); 

		  // Append the remove button to the row
		  newRow.appendChild(removeButton);

		  // Append the row to the container
		  document.getElementById('inputrow').appendChild(newRow);
		}
	
     /*for showing radius field in click of circle and arc*/
	$("input[name='feature']").change(function() {
		   if($(this).val() == "circle" || $(this).val() == "arc" ){
		      $(".radius").removeClass("hide");
		   }else{
			   $(".radius").addClass("hide");
		   }
		});
	
	
	
	
	
	
	//editor script
	
	ClassicEditor
            .create( document.querySelector( '#message' ) )
            .catch( error => {
                console.error( error );
            } );
</script>