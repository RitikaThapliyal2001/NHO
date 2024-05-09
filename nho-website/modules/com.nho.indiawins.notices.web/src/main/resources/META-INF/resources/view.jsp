<%@ include file="/init.jsp" %>
<portlet:resourceURL var ="indiaWinsTAndPNoticesDataUrl" id="/india/wins/t/and/p/notices/data"></portlet:resourceURL>
<title>INTM Monthly Data Form</title>
<style>
    /* Form rows */
.row {
    margin-bottom: 20px;
    display: flex;
    justify-content: space-between;
}

.col-sm-6 {
    width: calc(50% - 10px);
}

#coordinates .form-group{
    display: flex;
    flex-wrap: wrap;
    justify-content: space-between;
}

/* Form inputs */
input[type="text"],
input[type="number"],
select {
    width: 100%;
    padding: 10px;
    border: 1px solid #ccc;
    border-radius: 5px;
    box-sizing: border-box;
    margin-top: 5px;
}

input[type="radio"],
input[type="checkbox"] {
    margin-right: 5px;
    border: 1px solid #7e8993;
    border-radius: 4px;
    background: #fff;
    color: #555;
    clear: none;
    cursor: pointer;
    display: inline-block;
    line-height: 0;
    height: 1rem;
    margin: -.25rem .25rem 0 0;
    outline: 0;
    padding: 0!important;
    text-align: center;
    vertical-align: middle;
    width: 1rem;
    min-width: 1rem;
}

/* Submit button */
input[type="submit"] {
    background-color: #4CAF50;
    color: white;
    padding: 12px 20px;
    border: none;
    border-radius: 4px;
    cursor: pointer;
}

input[type="submit"]:hover {
    background-color: #45a049;
}
.postbox {
    position: relative;
    min-width: 255px;
    border: 1px solid #ccd0d4;
    box-shadow: 0 1px 1px rgba(0,0,0,.04);
    background: #fff
}

#trackback_url {
    width: 99%
}

#normal-sortables .postbox .submit {
    background: transparent none;
    border: 0 none;
    float: right;
    padding: 0 12px;
    margin: 0
}

.category-add input[type=text],.category-add select {
    width: 100%;
    max-width: 260px;
    vertical-align: baseline
}
.wpbody-content{
    padding-bottom: 65px;
    float: left;
    width: 100%;
    overflow: visible !important;
}
.postbox .inside {
    padding: 0 12px 12px;
    line-height: 1.4;
    font-size: 13px
}

.stuffbox .inside {
    padding: 0;
    line-height: 1.4;
    font-size: 13px;
    margin-top: 0
}

.postbox .inside {
    margin: 11px 0;
    position: relative;
}
input[type="date"] {
    width: 100%;
    padding: 10px;
    border: 1px solid #ccc;
    border-radius: 5px;
    box-sizing: border-box;
    margin-top: 5px;
    background-repeat: no-repeat;
    appearance: none;
}
.input-group-addon {
    display: flex;
    align-items: center;
}

.add_content_file {
    cursor: pointer;
}
.INTM-Monthly-Data{
    margin: 0 auto;
    padding: 20px;
    border: 1px solid #ccc;
    border-radius: 5px;
}

</style>
    <div class="INTM-Monthly-Data postbox">
        <div id="hb_navarea_form_meta_box" class="postbox ">
            <div class="inside">
            <div id="navarea-from-table">
                <div class="row clearfix">
                    <div class="col-sm-6">
                        <label for="feature">Feature</label>
                        <div class="form-group form-float">
                            <input type="radio" id="misc" name="feature" value="misc">
                            <label for="misc">Misc</label>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;

                            <input type="radio" id="point" name="feature" value="point"><label for="point">Point</label>&nbsp;&nbsp;&nbsp;

                            <input type="radio" id="circle" name="feature" value="circle"><label for="circle">Circle</label>&nbsp;&nbsp;&nbsp;

                            <input type="radio" id="polygon" name="feature" value="polygon" checked=""><label for="polygon">Polygon</label>&nbsp;&nbsp;&nbsp;

                            <input type="radio" id="arc" name="feature" value="arc"><label for="arc">ARC</label>

                            <input id="radius" name="radius" type="text" style="width:40%;float:right;display:none;" value="" class="code" placeholder="Radius">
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
                            <div class="input-group">
                                <input name="lat_degree[]" type="number" id="latitute" required="" placeholder="Degree" fdprocessedid="1b0g1">
                                <input name="lat_minute[]" type="text" id="latitude-minute" required="" placeholder="Minute" fdprocessedid="kv5e1">
                                <span class="input-group-addon">
                                    <span class="add_content_file"><i class="fas fa-plus"></i></span>
                                </span>
                            </div>
                        </div>
                    </div>
                    <div class="col-sm-6">
                        <div class="form-group form-float longitudeTab">
                            <label for="longitude" style="display: block;">Longitude</label>
                            <div class="input-group">
                                <input name="lng_degree[]" type="number" id="longitude" required="" placeholder="Degree" fdprocessedid="1jsjpq">
                                <input name="lng_minute[]" type="text" id="longitude-minute" required="" placeholder="Minute" fdprocessedid="zz791">
                                <span class="input-group-addon">
                                    <span class="add_content_file"><i class="fas fa-plus"></i></span>
                                </span>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-12 input_fields_wrap"></div>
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
                    <div class="col-md-12">
							<div class="form-group">
								<p class="tab-form-main-heading">Message</p>
								<textarea rows="3" class="form-control" id="message" maxlength="255"  placeholder="" style="border-radius: 5px; width: 100%"></textarea>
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
                <input type="submit" value="Save" id="submit" onclick="indiaWinsTAndPNoticesData();" class="button-primary" name="submit" fdprocessedid="9osca">
            </div>
            </div>
        </div>
    </div>
    <script src="https://cdn.tiny.cloud/1/API-KEY/tinymce/5/tinymce.min.js" referrerpolicy="origin"></script>
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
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

        // Remove latitude field when cross icon is clicked
        $('.form-float').on('click', '.remove-field', function () {
            $(this).parent('.input-group').remove();
        });
    });
        
       function indiaWinsTAndPNoticesData() {
   		feature = $("input[name='feature']:checked").val();
   		noticeType = $("#notice-type").val();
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
   					},
   					success : function(data) {
   					},
   				});
   	}
        </script>
