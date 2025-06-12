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
/* Modern Form Styling */
.indiaWinsNotice {
    background: #fff;
    border-radius: 8px;
    box-shadow: 0 2px 10px rgba(0,0,0,0.08);
    padding: 25px;
    margin-bottom: 30px;
}

.indiaWinsNotice .form-group {
    margin-bottom: 1.5rem;
}

.indiaWinsNotice label {
    font-weight: 500;
    color: #495057;
    margin-bottom: 0.5rem;
    display: block;
    font-size: 14px;
}

.indiaWinsNotice input[type="text"],
.indiaWinsNotice input[type="number"],
.indiaWinsNotice input[type="date"],
.indiaWinsNotice select {
    width: 100%;
    padding: 8px 15px;
    border: 1px solid #e0e0e0;
    border-radius: 4px;
    font-size: 14px;
    transition: all 0.3s;
    background-color: #f8f9fa;
}

.indiaWinsNotice input[type="text"]:focus,
.indiaWinsNotice input[type="number"]:focus,
.indiaWinsNotice input[type="date"]:focus,
.indiaWinsNotice select:focus {
    border-color: #80bdff;
    outline: 0;
    box-shadow: 0 0 0 0.2rem rgba(0,123,255,.25);
    background-color: #fff;
}

/* Radio Button Styling */
.radioGroup {
    display: flex;
    flex-wrap: wrap;
    margin-top: 8px;
    justify-content: space-between;
}

.radioGroup label {
    display: flex;
    align-items: center;
    gap: 5px;
    cursor: pointer;
    font-weight: 400;
    margin-bottom: 0;
}

.radioGroup input[type="radio"] {
    -webkit-appearance: none;
    -moz-appearance: none;
    appearance: none;
    width: 18px;
    height: 18px;
    border: 2px solid #ced4da;
    border-radius: 50%;
    outline: none;
    cursor: pointer;
    position: relative;
    transition: all 0.2s;
}

.radioGroup input[type="radio"]:checked {
    border-color: #007bff;
}

.radioGroup input[type="radio"]:checked::before {
    content: '';
    position: absolute;
    top: 2px;
    left: 2px;
    width: 10px;
    height: 10px;
    border-radius: 50%;
    background: #007bff;
}

/* Coordinate Input Styling */
.latlonginput {
    display: flex;
    gap: 10px;
}

.latlonginput input {
    flex: 1;
    min-width: 0;
}

/* Add More Button Styling */
#addMoreButton {
    background: #002E72;
    color: #ffF;
    border: 1px solid #007bff;
    padding: 8px 15px;
    border-radius: 4px;
    display: flex;
    align-items: center;
    gap: 5px;
    font-size: 14px;
    transition: all 0.3s;
}

#addMoreButton:hover {
    background: #235399;
    color: #fff;
}

/* Remove Button Styling */
.removebtn {
    background-color: #fff;
    color: #dc3545;
    border: none;
    box-shadow: 0 2px 6px rgba(0, 0, 0, 0.1);
    width: 40px;
    height: 40px;
    border-radius: 50%;
    display: flex;
    align-items: center;
    justify-content: center;
    transition: all 0.25s ease-in-out;
    cursor: pointer;
}

.removebtn i {
    font-size: 16px;
}

.removebtn:hover {
    background-color: #dc3545;
    color: #fff;
    transform: scale(1.1);
    box-shadow: 0 4px 12px rgba(220, 53, 69, 0.3);
}

.modified-box{
    display: flex;
    gap: 8px;
    align-items: center;
}

/* Input Fields Wrapper */
.input_fields_wrap {
    margin-top: 15px;
}

.input-row {
    padding: 15px;
    border-radius: 4px;
    margin-bottom: 10px;
    position: relative;
}

/* Button Styling */
.btn-primary {
    background-color: #003366;
    border-color: #003366;
    color:fff;
    padding: 8px 20px;
    font-size: 14px;
    border-radius: 4px;
    transition: all 0.3s;
}

.btn-primary:hover {
    background-color: #0069d9;
    border-color: #0062cc;
}

.nho-btn-group {
    display: flex;
    gap: 10px;
    margin-top: 20px;
}

/* Validation Error Styling */
.fieldAlert {
    font-size: 12px;
    margin-top: 5px;
}

/* CKEditor Styling */
.ck.ck-editor {
    margin-top: 10px;
}

.ck.ck-editor__main>.ck-editor__editable {
    min-height: 150px;
    border: 1px solid #e0e0e0 !important;
}

/* Selectize Styling */
.selectize-control.multi .selectize-input {
    padding: 10px 15px;
    border: 1px solid #e0e0e0;
    border-radius: 4px;
    background: #f8f9fa;
    min-height: 44px;
}

.selectize-control.multi .selectize-input.has-items {
    padding: 7px 15px;
}

.selectize-control.multi .selectize-input > div {
    background: #007bff;
    color: white;
    border-radius: 3px;
    padding: 2px 6px;
    margin: 2px;
}

.selectize-dropdown {
    border: 1px solid #e0e0e0 !important;
    border-radius: 0 0 4px 4px !important;
    box-shadow: 0 2px 4px rgba(0,0,0,0.1) !important;
}

/* Hide powered by CKEditor */
.ck.ck-powered-by {
    display: none;
}

/* Responsive adjustments */
@media (max-width: 768px) {
    .radioGroup {
        flex-direction: column;
        gap: 8px;
    }
    
    .latlonginput {
        flex-direction: column;
        gap: 10px;
    }
    
    .nho-btn-group {
        flex-direction: column;
    }
    
    .btn-primary {
        width: 100%;
    }
}
</style>

<div class="INTM-Monthly-Data postbox indiaWinsNotice">
    <input id="indiawinsPAndTCounter" type="hidden" name="indiawinsPAndTCounter" value="1">
    <input id="primaryKey" type="hidden" name="primaryKey" value="">
    
    <div id="hb_navarea_form_meta_box" class="postbox">
        <div class="inside">
            <div id="navarea-from-table">
                <!-- Feature Section -->
                <div class="row">
                    <div class="col-md-12">
                        <div class="form-group">
                            <label for="feature">Feature</label>
                            <div class="radioGroup">
                                <div>
                                    <input value="misc" type="radio"<%=dataForEdit!=null &&dataForEdit.getFeature().equals("misc")?"checked":StringPool.BLANK%> id="misc" name="feature"/>
                                    <label for="misc">Misc</label>
                                </div>
                                <div>
                                    <input value="point" type="radio"<%=dataForEdit!=null &&dataForEdit.getFeature().equals("point")?"checked":StringPool.BLANK%> class="radio-field" id="point" name="feature"/>
                                    <label for="point">Point</label>
                                </div>
                                <div>
                                    <input value="circle" type="radio"<%=dataForEdit!=null &&dataForEdit.getFeature().equals("circle")?"checked":StringPool.BLANK%> class="radio-field" id="circle" name="feature"/>
                                    <label for="circle">Circle</label>
                                </div>
                                <div>
                                    <input value="polygon" type="radio"<%=dataForEdit!=null &&dataForEdit.getFeature().equals("polygon")?"checked":StringPool.BLANK%> class="radio-field" id="polygon" name="feature"/>
                                    <label for="polygon">Polygon</label>
                                </div>
                                <div>
                                    <input value="arc" type="radio"<%=dataForEdit!=null &&dataForEdit.getFeature().equals("arc")?"checked":StringPool.BLANK%> class="radio-field" id="arc" name="feature"/>
                                    <label for="arc">ARC</label>
                                </div>
                            </div>
                        </div>
                        
                        <div class="form-group radius hide">
                            <label for="radius">Radius (for circle/arc)</label>
                            <input type="text" class="form-control" id="radius" value="<%=Validator.isNotNull(dataForEdit)&&Validator.isNotNull(dataForEdit.getRadius())?dataForEdit.getRadius():"" %>" placeholder="Enter radius">
                        </div>
                    </div>
                </div>
                
                <!-- Date and Source Section -->
                <div class="row">
                    <div class="col-md-6">
                        <div class="form-group">
                            <label for="datedatepicker">Date*</label>
                            <input id="datedatepicker" name="date" type="date" class="form-control" value="<%=dataForEdit!=null&&dataForEdit.getDateOfCreation()!=null?new SimpleDateFormat("yyyy-MM-dd").format(dataForEdit.getDateOfCreation()):StringPool.BLANK %>">
                            <p class="tab-form-sub-heading fieldAlert hide" id="dateValidation" style="color: red;">Please enter a date</p>
                        </div>
                    </div>
                    <div class="col-md-6">
                        <div class="form-group">
                            <label for="source">Source*</label>
                            <input id="source" name="source" type="text" class="form-control" value="<%=Validator.isNotNull(dataForEdit)&&Validator.isNotNull(dataForEdit.getSource())?dataForEdit.getSource():"" %>" placeholder="Enter source">
                            <p class="tab-form-sub-heading fieldAlert hide" id="sourceValidation" style="color: red;">Please enter source</p>
                        </div>
                    </div>
                </div>
                
                <!-- Identifier Section -->
                <div class="row">
                    <div class="col-md-12">
                        <div class="form-group">
                            <label for="identifier">Identifier*</label>
                            <input id="identifier" name="identifier" type="text" class="form-control" value="<%=Validator.isNotNull(dataForEdit)&&Validator.isNotNull(dataForEdit.getIdentifier())?dataForEdit.getIdentifier():"" %>" placeholder="Enter identifier">
                            <p class="tab-form-sub-heading fieldAlert hide" id="identifierValidation" style="color: red;">Please enter identifier</p>
                        </div>
                    </div>
                </div>
                
                <!-- Coordinates Section -->
                <%if(Validator.isNotNull(dataOfNoticeAdd)){
                    String noticeUpdateCount = "";
                    int maxCounter = 0; 
                    for (IndiaWinsTAndPNoticeAdd noticeAdd : dataOfNoticeAdd) {
                        String counter = noticeAdd.getCounter();
                        try {
                            int currentCounter = Integer.parseInt(counter);
                            if (currentCounter > maxCounter) {
                                maxCounter = currentCounter;
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                %>
                <div class="row clearfix" id="coordinates">
                    <div class="col-md-5">
                        <div class="form-group">
                            <label for="latitude">Latitude</label>
                            <div class="latlonginput">
                                <input name="lat_degree[]" type="number" id="latitute<%=noticeCounter%>" value="<%=Validator.isNotNull(noticeAdd)&&Validator.isNotNull(noticeAdd.getLatitude())?noticeAdd.getLatitude():""%>" placeholder="Degree" required>
                                <input name="lat_minute[]" type="text" id="latitude-minute<%=noticeCounter%>" value="<%=Validator.isNotNull(noticeAdd)&&Validator.isNotNull(noticeAdd.getLatitudeMinute())?noticeAdd.getLatitudeMinute():""%>" placeholder="Minute" required>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-5">
                        <div class="form-group">
                            <label for="longitude">Longitude</label>
                            <div class="latlonginput">
                                <input name="lng_degree[]" type="number" id="longitude<%=noticeCounter%>" value="<%=Validator.isNotNull(noticeAdd)&&Validator.isNotNull(noticeAdd.getLongitude())?noticeAdd.getLongitude():""%>" placeholder="Degree" required>
                                <input name="lng_minute[]" type="text" id="longitude-minute<%=noticeCounter%>" value="<%=Validator.isNotNull(noticeAdd)&&Validator.isNotNull(noticeAdd.getLongitudeMinute())?noticeAdd.getLongitudeMinute():""%>" placeholder="Minute" required>
                            </div>
                        </div>
                    </div>
                    <%
                    noticeCounter =noticeCounter+1;
                    }
                    %>
                    <input id="indiawinsPAndTCounterInUpdate" type="hidden" name="indiawinsPAndTCounterInUpdate" value="<%=maxCounter%>">
                    <div class="col-md-2">
                        <div class="d-flex align-items-center h-100">
                            <a class="btn btn-outline-primary" onclick="addInputFields();addPAndTDataCounter();" id="addMoreButton">
                                <i class="fas fa-plus"></i> Add more
                            </a>
                        </div>
                    </div>
                    <div class="col-md-12 input_fields_wrap" id="inputrow"></div>
                </div>
                <%} else { %> 
                <div class="row clearfix" id="coordinates">
                    <div class="col-md-5">
                        <div class="form-group">
                            <label for="latitude">Latitude</label>
                            <div class="latlonginput">
                                <input name="lat_degree[]" type="number" id="latitute<%=noticeCounter%>" placeholder="Degree" required>
                                <input name="lat_minute[]" type="text" id="latitude-minute<%=noticeCounter%>" placeholder="Minute" required>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-5">
                        <div class="form-group">
                            <label for="longitude">Longitude</label>
                            <div class="latlonginput">
                                <input name="lng_degree[]" type="number" id="longitude<%=noticeCounter%>" placeholder="Degree" required>
                                <input name="lng_minute[]" type="text" id="longitude-minute<%=noticeCounter%>" placeholder="Minute" required>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-2">
                        <div class="d-flex align-items-center h-100">
                            <a class="btn btn-outline-primary" onclick="addInputFields();addPAndTDataCounter();" id="addMoreButton">
                                <i class="fas fa-plus"></i> Add more
                            </a>
                        </div>
                    </div>
                    <div class="col-md-12 input_fields_wrap" id="inputrow"></div>
                </div>
                <%
                noticeCounter =noticeCounter+1;
                }%>
                
                <!-- Place and Charts Section -->
                <div class="row">
                    <div class="col-md-6">
                        <div class="form-group">
                            <label for="place">Place*</label>
                            <input id="place" name="place" type="text" class="form-control" value="<%=Validator.isNotNull(dataForEdit)&&Validator.isNotNull(dataForEdit.getPlace())?dataForEdit.getPlace():"" %>" placeholder="Enter place">
                            <p class="tab-form-sub-heading fieldAlert hide" id="placeValidation" style="color: red;">Please enter place</p>
                        </div>
                    </div>
                    <div class="col-md-6">
                        <div class="form-group">
                            <label for="charts-data-in-np_notice">Charts*</label>
                            <select id="charts-data-in-np_notice" name="charts-data-in-np_notice" class="form-control" multiple>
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
                            <p class="tab-form-sub-heading fieldAlert hide" id="chartsValidation" style="color: red;">Please select charts</p>
                        </div>
                    </div>
                </div>
                
                <!-- Notice and Status Section -->
                <div class="row">
                    <div class="col-md-12">
                        <div class="form-group">
                            <label for="notice">Notice</label>
                            <input type="text" name="notice" id="notice" class="form-control" value="<%=Validator.isNotNull(dataForEdit)&&Validator.isNotNull(dataForEdit.getNotice())?dataForEdit.getNotice():"" %>" placeholder="Enter notice">
                        </div>
                    </div>
                    <div class="col-md-12">
                        <div class="form-group">
                            <label for="status">Status</label>
                            <select name="status" id="status" class="form-control">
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
                </div>
                
                <input id="numberOfPandTForAdd" type="hidden" name="numberOfPandTForAdd" value="">
            </div>
        </div>
    </div>
    
    <!-- Form Buttons -->
    <div class="nho-btn-group">
        <%if(dataForEdit==null){ %>
        <button type="submit" id="submit" onclick="indiaWinsTAndPNoticesData('<%=Validator.isNotNull(dataForEdit)&&Validator.isNotNull(dataForEdit.getIndiaWinsTAndPNoticesId())?dataForEdit.getIndiaWinsTAndPNoticesId():"" %>','submit');" class="btn btn-primary" name="submit">
            <i class="fas fa-save"></i> Save
        </button>
        <%} if(dataForEdit!=null){ %>
        <button type="submit" id="submit" onclick="indiaWinsTAndPNoticesData('<%=Validator.isNotNull(dataForEdit)&&Validator.isNotNull(dataForEdit.getIndiaWinsTAndPNoticesId())?dataForEdit.getIndiaWinsTAndPNoticesId():"" %>','update');" class="btn btn-primary" name="submit">
            <i class="fas fa-sync-alt"></i> Update
        </button>
        <button type="button" class="btn btn-outline-secondary" id="PandTNoticeDataCancle">
            <i class="fas fa-times"></i> Cancel
        </button>
        <%} %>
    </div>
</div>

<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<script src="https://s.cdpn.io/55638/selectize.min.0.6.9.js"></script>
<script src="https://cdn.ckeditor.com/ckeditor5/41.3.1/classic/ckeditor.js"></script>

<script>
$(function() {
    $("#charts-data-in-np_notice").selectize({
        plugins: ['remove_button'],
        create: false,
        sortField: 'text'
    });
});

$(document).ready(function() {
    // Feature change handler
    $("input[name='feature']").change(function() {
        var featureValue = $(this).val();
        
        // Radius field visibility
        if (featureValue == "circle" || featureValue == "arc") {
            $(".radius").removeClass("hide");
        } else {
            $(".radius").addClass("hide");
        }

        // Add more button visibility
        if (featureValue == "circle") {
            $("#addMoreButton").addClass("hide");
        } else {
            $("#addMoreButton").removeClass("hide");
        }

        // Coordinates visibility
        if (featureValue == "misc") {
            $("#coordinates").addClass("hide");
        } else {
            $("#coordinates").removeClass("hide");
        }
    });
    
    // Cancel button handler
    $("#PandTNoticeDataCancle").click(function() {
        window.location.reload();
    });
    
    // Initialize CKEditor
    ClassicEditor
        .create(document.querySelector('#message'), {
            toolbar: {
                items: [
                    'heading', '|',
                    'bold', 'italic', 'underline', 'strikethrough', '|',
                    'bulletedList', 'numberedList', '|',
                    'undo', 'redo'
                ]
            }
        })
        .catch(error => {
            console.error(error);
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
           removeButton.classList.add('removebtn');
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
                    const newId = currentId.replace(/\d+$/, (index + 2)); 
                    input.setAttribute('id', newId);
                });
            });
            const totalRows = rows.length;
            indiawinsPAndTCounter = totalRows + 2; 
        }

       /*for showing radius field in click of circle and arc by ritika thapliyal*/
   		$("input[name='feature']").change(function() {
    var featureValue = $(this).val();
    
  
    if (featureValue == "circle" || featureValue == "arc") {
        $(".radius").removeClass("hide");
    } else {
        $(".radius").addClass("hide");
    }

   
    if (featureValue == "circle") {
        $("#addMoreButton").addClass("hide");
    } else {
        $("#addMoreButton").removeClass("hide");
    }

    
    if (featureValue == "misc") {
        $("#coordinates").addClass("hide");
    } else {
        $("#coordinates").removeClass("hide");
    }
});
       

   	/* ClassicEditor
               .create( document.querySelector( '#message' ) )
               .catch( error => {
                   console.error( error );
               } ); */
	
 
   	$("#PandTNoticeDataCancle").click(function () {
   		window.location.reload();
   	});
</script>