<%@page import="com.nho.service.model.IndiawinsNavareaAdd"%>
<%@page import="java.util.HashMap"%>
<%@page import="java.util.Map"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="com.liferay.portal.kernel.util.Validator"%>
<%@page import="com.nho.service.model.IndiaWinsNavarea"%>
<%@page import="com.nho.service.service.OcChartLocalServiceUtil"%>
<%@page import="com.nho.service.model.OcChart"%>
<%@page import="java.util.List"%>
<%@ include file="/init.jsp" %>
<portlet:resourceURL var ="indiaWinsNavAreaDataUrl" id="/india/wins/nav/area/data"></portlet:resourceURL>
<portlet:resourceURL var ="addNavareaDataCounterUrl" id="/add/navarea/data/counter"></portlet:resourceURL>
<portlet:resourceURL var ="addIndiawinsNavaraeaDataUrl" id="/add/indiawins/navarea/data"></portlet:resourceURL>
<%
//Assuming necessary imports and class declarations are already in place
IndiaWinsNavarea data = null;
List<IndiawinsNavareaAdd> dataOfNavareaAdd=null;
int navareaCounter=1;
String cleanStringInNavtex = "";
List<OcChart> occharts =null;
Map<Long, String> ocChartMap = new HashMap<>();

if (Validator.isNotNull(request.getAttribute("data"))) {
 data = (IndiaWinsNavarea) request.getAttribute("data");
 System.out.println("Charts data******" + data.getCharts());
 
 String chartsDataInNavtex = data.getCharts();
 cleanStringInNavtex = chartsDataInNavtex.replace("[", "").replace("]", "");
 System.out.println("cleanStringInNavtex******" + cleanStringInNavtex);
 
 String numberWithoutQuotesInNavarea = cleanStringInNavtex.replace("\"", "");
 System.out.println("numberWithoutQuotesInNavarea******" + numberWithoutQuotesInNavarea);
 
 try {
     occharts = OcChartLocalServiceUtil.getOcCharts(-1, -1);
     
     for (OcChart occhart : occharts) {
         long ocChartId = occhart.getOcChartId();
         System.out.println("occhart***" + occhart.getOcChartId());
         
         if (numberWithoutQuotesInNavarea.contains(String.valueOf(ocChartId))) {
             System.out.println("*******inside if ******");
             ocChartMap.put(ocChartId, occhart.getName());
             System.out.println("occhart.getName() " + occhart.getName());
         }
     }
 } catch (Exception e) {
     e.printStackTrace();
 }
}
if(Validator.isNotNull(request.getAttribute("indiawinsCounter"))){
	navareaCounter=(int)request.getAttribute("indiawinsCounter");
}
if (Validator.isNotNull(request.getAttribute("indiawinsNavareaAdd"))) {
	dataOfNavareaAdd  = (List<IndiawinsNavareaAdd>) request.getAttribute("indiawinsNavareaAdd");
	System.out.println("dataOfNavareaAdd is ------------------"+dataOfNavareaAdd);
}
%>
<style>
/* Modern Form Styling */
.indiaWinsNavareaDataform {
    background: #fff;
    border-radius: 8px;
    box-shadow: 0 2px 10px rgba(0,0,0,0.08);
    padding: 25px;
    margin-bottom: 30px;
}

.indiaWinsNavareaDataform .form-group {
    margin-bottom: 1.5rem;
}

.indiaWinsNavareaDataform label {
    font-weight: 500;
    color: #495057;
    margin-bottom: 0.5rem;
    display: block;
    font-size: 14px;
}

.indiaWinsNavareaDataform input[type="text"],
.indiaWinsNavareaDataform input[type="number"],
.indiaWinsNavareaDataform input[type="date"],
.indiaWinsNavareaDataform select {
    width: 100%;
    padding: 8px 15px;
    border: 1px solid #e0e0e0;
    border-radius: 4px;
    font-size: 14px;
    transition: all 0.3s;
    background-color: #f8f9fa;
}

.indiaWinsNavareaDataform input[type="text"]:focus,
.indiaWinsNavareaDataform input[type="number"]:focus,
.indiaWinsNavareaDataform input[type="date"]:focus,
.indiaWinsNavareaDataform select:focus {
    border-color: #80bdff;
    outline: 0;
    box-shadow: 0 0 0 0.2rem rgba(0,123,255,.25);
    background-color: #fff;
}
.form-control:not([type=range]){
    appearance: none !important;
}

/* Radio Button Styling */
.radioGroup {
    display: flex;
    flex-wrap: wrap;
    margin-top: 8px;
    justify-content:space-between;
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
 display:flex;
 gap:8px;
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
    color:#fff;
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

<div class="INTM-Monthly-Data postbox indiaWinsNavareaDataform">
    <input id="indiawinsNavareaCounter" type="hidden" name="indiawinsNavareaCounter" value="1">
    <input id="primaryKey" type="hidden" name="primaryKey" value="">
    
    <div id="hb_navarea_form_meta_box" class="postbox">
        <div class="inside">
            <div id="navarea-from-table">
                <!-- Feature and Type Section -->
                <div class="row">
                    <div class="col-md-6">
                        <div class="form-group">
                            <label for="feature">Feature*</label>
                            <div class="radioGroup">
                                <div>
                                    <input value="misc" type="radio"<%=data!=null &&data.getFeature().equals("misc")? "checked":StringPool.BLANK%> class="radio-field" id="misc" name="feature"/>
                                    <label for="misc">Misc</label>
                                </div>
                                <div>
                                    <input value="point" type="radio"<%=data!=null &&data.getFeature().equals("point")? "checked":StringPool.BLANK%> class="radio-field" id="point" name="feature"/>
                                    <label for="point">Point</label>
                                </div>
                                <div>
                                    <input value="circle" type="radio"<%=data!=null &&data.getFeature().equals("circle")? "checked":StringPool.BLANK%> class="radio-field" id="circle" name="feature"/>
                                    <label for="circle">Circle</label>
                                </div>
                                <div>
                                    <input value="polygon" type="radio"<%=data!=null &&data.getFeature().equals("polygon")? "checked":StringPool.BLANK%> class="radio-field" id="polygon" name="feature"/>
                                    <label for="polygon">Polygon</label>
                                </div>
                                <div>
                                    <input value="arc" type="radio"<%=data!=null &&data.getFeature().equals("arc")? "checked":StringPool.BLANK%> class="radio-field" id="arc" name="feature"/>
                                    <label for="arc">ARC</label>
                                </div>
                            </div>
                            <p class="tab-form-sub-heading fieldAlert hide" id="featureValidation" style="color: red;">Please select a feature</p>
                        </div>
                        
                        <div class="form-group radius hide">
                            <label for="radius">Radius (for circle/arc)</label>
                            <input type="text" class="form-control" id="radius" value="<%=data!=null?data.getRadius():""%>" placeholder="Enter radius"/>
                        </div>
                    </div>
                    
                    <div class="col-md-6">
                        <div class="form-group">
                            <label for="types">Type*</label>
                            <select name="types" class="form-control" id="type-of-nav-area"> 
                                <option value="" hidden="">Select Type</option>
                                <option value="Survey Operation"<%=data!=null &&data.getNavAreaType().equals("Survey Operation")?"selected":""%>>Survey Operation</option>
                                <option value="Firing"<%=data!=null &&data.getNavAreaType().equals("Firing")?"selected":""%>>Firing</option>
                                <option value="Rocket Launch"<%=data!=null &&data.getNavAreaType().equals("Rocket Launch")?"selected":""%>>Rocket Launch</option>
                                <option value="Piracy"<%=data!=null &&data.getNavAreaType().equals("Piracy")?"selected":""%>>Piracy</option>
                                <option value="MISC"<%=data!=null &&data.getNavAreaType().equals("MISC")?"selected":""%>>MISC</option>
                                <option value="Navaids"<%=data!=null &&data.getNavAreaType().equals("Navaids")?"selected":""%>>Navaids</option>
                                <option value="Nav Danger"<%=data!=null &&data.getNavAreaType().equals("Nav Danger")?"selected":""%>>Nav Danger</option>
                                <option value="Man Overboard"<%=data!=null &&data.getNavAreaType().equals("Man Overboard")?"selected":""%>>Man Overboard</option>
                                <option value="Distress"<%=data!=null &&data.getNavAreaType().equals("Distress")?"selected":""%>>Distress</option>
                                <option value="Rig"<%=data!=null &&data.getNavAreaType().equals("Rig")?"selected":""%>>Rig</option>
                                <option value="Buoy"<%=data!=null &&data.getNavAreaType().equals("Buoy")?"selected":""%>>Buoy</option>
                                <option value="Light"<%=data!=null &&data.getNavAreaType().equals("Light")?"selected":""%>>Light</option>
                            </select>
                            <p class="tab-form-sub-heading fieldAlert hide" id="typeValidation" style="color: red;">Please select a type</p>
                        </div>
                    </div>
                </div>
                
                <!-- Date and DTG Section -->
                <div class="row">
                    <div class="col-md-6">
                        <div class="form-group">
                            <label for="datedatepicker">Date*</label>
                            <input id="datedatepicker" name="date" type="date" class="form-control" value="<%=data!=null&&data.getDateOfCreation()!=null?new SimpleDateFormat("yyyy-MM-dd").format(data.getDateOfCreation()):StringPool.BLANK %>">
                            <p class="tab-form-sub-heading fieldAlert hide" id="dateValidation" style="color: red;">Please enter a date</p>
                        </div>
                    </div>
                    <div class="col-md-6">
                        <div class="form-group">
                            <label for="dtg">DTG*</label>
                            <input id="dtg" name="dtg" type="text" class="form-control" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getDtg())?data.getDtg():""%>" placeholder="Enter DTG">
                            <p class="tab-form-sub-heading fieldAlert hide" id="dtgValidation" style="color: red;">Please enter DTG</p>
                        </div>
                    </div>
                </div>
                
                <!-- Identifier and General Area Section -->
                <div class="row">
                    <div class="col-md-6">
                        <div class="form-group">
                            <label for="identifier">Identifier*</label>
                            <input id="identifier" name="identifier" type="text" class="form-control" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getIdentifier())?data.getIdentifier():""%>" placeholder="Enter identifier">
                            <p class="tab-form-sub-heading fieldAlert hide" id="identifierValidation" style="color: red;">Please enter an identifier</p>
                        </div>
                    </div>
                    <div class="col-md-6">
                        <div class="form-group">
                            <label for="general_area">General Area*</label>
                            <select name="general_area" id="general_area" class="form-control">
                                <option value="" hidden="">Select general area</option>
                                <option value="Indian East Coast"<%=data!=null &&data.getGeneralArea().equals("Indian East Coast")?"selected":""%>>Indian East Coast</option>
                                <option value="Indian West Coast"<%=data!=null &&data.getGeneralArea().equals("Indian West Coast")?"selected":""%>>Indian West Coast</option>
                                <option value="Bay of Bengal"<%=data!=null &&data.getGeneralArea().equals("Bay of Bengal")?"selected":""%>>Bay of Bengal</option>
                                <option value="Andaman Sea"<%=data!=null &&data.getGeneralArea().equals("Andaman Sea")?"selected":""%>>Andaman Sea</option>
                                <option value="Arabian Sea"<%=data!=null &&data.getGeneralArea().equals("Arabian Sea")?"selected":""%>>Arabian Sea</option>
                                <option value="Indian Ocean"<%=data!=null &&data.getGeneralArea().equals("Indian Ocean")?"selected":""%>>Indian Ocean</option>
                                <option value="Lakshadweep Sea"<%=data!=null &&data.getGeneralArea().equals("Lakshadweep Sea")?"selected":""%>>Lakshadweep Sea</option>
                            </select>
                            <p class="tab-form-sub-heading fieldAlert hide" id="generalAreaValidation" style="color: red;">Please select a general area</p>
                        </div>
                    </div>
                </div>
                
                <!-- Coordinates Section -->
                <%if(Validator.isNotNull(dataOfNavareaAdd)){
                    String navUpdateCount = "";
                    int maxCounter = 0; 
                    for (IndiawinsNavareaAdd navareaAdd : dataOfNavareaAdd) {
                        String counter = navareaAdd.getCounter();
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
                                <input name="lat_degree[]" type="number" id="latitude-num<%=navareaCounter%>" value="<%=Validator.isNotNull(navareaAdd)&&Validator.isNotNull(navareaAdd.getLatitude())?navareaAdd.getLatitude():""%>" placeholder="Degree" required>
                                <input name="lat_minute[]" type="text" id="latitude-minute<%=navareaCounter%>" value="<%=Validator.isNotNull(navareaAdd)&&Validator.isNotNull(navareaAdd.getLatitudeMinute())?navareaAdd.getLatitudeMinute():""%>" placeholder="Minute" required>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-5">
                        <div class="form-group">
                            <label for="longitude">Longitude</label>
                            <div class="latlonginput">
                                <input name="lng_degree[]" id="longitude-num<%=navareaCounter%>" value="<%=Validator.isNotNull(navareaAdd)&&Validator.isNotNull(navareaAdd.getLongitude())?navareaAdd.getLongitude():""%>" type="number" placeholder="Degree" required>
                                <input name="lng_minute[]" id="longitude-minute<%=navareaCounter%>" value="<%=Validator.isNotNull(navareaAdd)&&Validator.isNotNull(navareaAdd.getLongitudeMinute())?navareaAdd.getLongitudeMinute():""%>" type="text" placeholder="Minute" required>
                            </div>
                        </div>
                    </div>
                    <%
                    navareaCounter =navareaCounter+1;
                    }
                    %>
                    <input id="indiawinsNavareaCounterInUpdate" type="hidden" name="indiawinsNavareaCounterInUpdate" value="<%=maxCounter%>">
                    <div class="col-md-2">
                        <div class="d-flex justify-content-end align-items-center h-100">
                            <a class="btn btn-outline-primary" onclick="addInputFields();addNavareaDataCounter();" id="addMoreButton">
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
                                <input name="lat_degree[]" type="number" id="latitude-num<%=navareaCounter%>" placeholder="Degree" required>
                                <input name="lat_minute[]" type="text" id="latitude-minute<%=navareaCounter%>" placeholder="Minute" required>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-5">
                        <div class="form-group">
                            <label for="longitude">Longitude</label>
                            <div class="latlonginput">
                                <input name="lng_degree[]" id="longitude-num<%=navareaCounter%>" type="number" placeholder="Degree" required>
                                <input name="lng_minute[]" id="longitude-minute<%=navareaCounter%>" type="text" placeholder="Minute" required>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-2">
                        <div class="d-flex justify-content-end align-items-center h-100">
                            <a class="btn btn-outline-primary" onclick="addInputFields();addNavareaDataCounter();" id="addMoreButton">
                                <i class="fas fa-plus"></i> Add more
                            </a>
                        </div>
                    </div>
                    <div class="col-md-12 input_fields_wrap" id="inputrow"></div>
                </div>
                <%
                navareaCounter =navareaCounter+1;
                }%>
                
                <!-- Place and Charts Section -->
                <div class="row">
                    <div class="col-md-6">
                        <div class="form-group">
                            <label for="place">Place*</label>
                            <input type="text" name="place" id="place" class="form-control" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getPlace())?data.getPlace():""%>" placeholder="Enter place">
                            <p class="tab-form-sub-heading fieldAlert hide" id="placeValidation" style="color: red;">Please enter a place</p>
                        </div>
                    </div>
                    <div class="col-md-6">
                        <div class="form-group">
                            <label for="charts-data-in-navarea">Charts*</label>
                            <select id="charts-data-in-navarea" name="charts-data-in-navarea" class="form-control" multiple>
                                <%
                                    for (Map.Entry<Long, String> entry : ocChartMap.entrySet()) {
                                        if(entry!=null){
                                        System.out.println(entry.getKey() + " -- " + entry.getValue());
                                %>
                                <option value="<%=entry.getKey() + " -- " + entry.getValue()%>" selected><%=entry.getKey() + " -- " + entry.getValue()%></option>
                                <%
                                    }}
                                %>
                                <%
                                    List<OcChart> ocChartDatas = null;
                                    try {
                                        ocChartDatas = OcChartLocalServiceUtil.getOcCharts(-1, -1);
                                        for (OcChart dataOfChart : ocChartDatas) {
                                %>
                                <option value="<%=dataOfChart.getOcChartId()%>"><%=dataOfChart.getOcChartId()%> -- <%=dataOfChart.getName()%></option>
                                <%
                                        }
                                    } catch (Exception e) {
                                    }
                                %>
                            </select>
                            <p class="tab-form-sub-heading fieldAlert hide" id="chartsValidation" style="color: red;">Please select charts</p>
                        </div>
                    </div>
                </div>
                
                <!-- Navtex and Message Section -->
                <div class="row">
                    <div class="col-md-12">
                        <div class="form-group form-check modified-box">
                            <input type="checkbox" class="form-check-input" id="navarea_as_navtex" name="navarea_as_navtex">
                            <label class="form-check-label mb-0" for="navarea_as_navtex">Save as NAVTEX</label>
                        </div>
                    </div>
                    <div class="col-md-12">
                        <div class="form-group">
                            <label for="message">Message</label>
                            <div id="message"><%=Validator.isNotNull(data)&&Validator.isNotNull(data.getMessage())?data.getMessage():"" %></div>
                        </div>
                    </div>
                    <div class="col-md-12">
                        <div class="form-group">
                            <label for="status">Status</label>
                            <select name="status" id="status" class="form-control">
                                <option value="Active"<%=data!=null &&data.getStatusOfNavarea().equals("Active")?"selected":""%>>Active</option>
                                <option value="Inactive"<%=data!=null &&data.getStatusOfNavarea().equals("Inactive")?"selected":""%>>Inactive</option>
                            </select>
                        </div>
                    </div>
                </div>
                
                <input id="numberOfNavAreaForAdd" type="hidden" name="numberOfNavAreaForAdd" value="">
            </div>
        </div>
    </div>
    
    <!-- Form Buttons -->
    <div class="nho-btn-group">
        <%if(data==null){ %>
        <button class="btn btn-primary" type="submit" id="submit" onclick="indiaWinsNavAreaData('<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getIndiaWinsNavareaId())?data.getIndiaWinsNavareaId():"" %>','submit');" name="submit">
            <i class="fas fa-save"></i> Save
        </button>
        <%} if(data!=null){ %>
        <button class="btn btn-primary" type="submit" id="submit" onclick="indiaWinsNavAreaData('<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getIndiaWinsNavareaId())?data.getIndiaWinsNavareaId():"" %>','update');" name="submit">
            <i class="fas fa-sync-alt"></i> Update
        </button>
        <button type="button" class="btn btn-outline-secondary" id="indiawinsNavareaDataCancle">
            <i class="fas fa-times"></i> Cancel
        </button>
        <%} %>
    </div>
</div>

<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/selectize.js/0.15.2/css/selectize.default.min.css" integrity="sha512-pTaEn+6gF1IeWv3W1+7X7eM60TFu/agjgoHmYhAfLEU8Phuf6JKiiE8YmsNC0aCgQv4192s4Vai8YZ6VNM6vyQ==" crossorigin="anonymous" referrerpolicy="no-referrer"/>
<script src="https://cdnjs.cloudflare.com/ajax/libs/selectize.js/0.15.2/js/selectize.min.js" integrity="sha512-IOebNkvA/HZjMM7MxL0NYeLYEalloZ8ckak+NDtOViP7oiYzG5vn6WVXyrJDiJPhl4yRdmNAG49iuLmhkUdVsQ==" crossorigin="anonymous" referrerpolicy="no-referrer"></script>

<script>
$(function() {
    $("#charts-data-in-navarea").selectize({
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
    $("#indiawinsNavareaDataCancle").click(function() {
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

/*for fetch the value from jQuery for backend code by ritika thapliyal*/
function indiaWinsNavAreaData(indiaWinsNavareaId,applicationType){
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
    if($('#navarea_as_navtex').is(':checked')){
        var saveAsNavtex = 'checked';
    }else{
        var saveAsNavtex = 'unChecked';
    }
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
    
    /*apply validation in fields*/
    submitForm= true;
    if(!feature){
        $("#featureValidation").removeClass("hide");
        $("#misc").focus();
        submitForm= false;
    }else{
        $("#featureValidation").addClass("hide");
    }
    
    if(!typeOfNavArea){
        $("#typeValidation").removeClass("hide");
        $("#type-of-nav-area").focus();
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
    
    if(!dtg){
        $("#dtgValidation").removeClass("hide");
        $("#dtg").focus();
        submitForm= false;
    }else{
        $("#dtgValidation").addClass("hide");
    }
    
    if(!identifier){
        $("#identifierValidation").removeClass("hide");
        $("#identifier").focus();
        submitForm= false;
    }else{
        $("#identifierValidation").addClass("hide");
    }
    
    if(!generalArea){
        $("#generalAreaValidation").removeClass("hide");
        $("#general_area").focus();
        submitForm= false;
    }else{
        $("#generalAreaValidation").addClass("hide");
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
        $("#charts-data-in-navarea").focus();
        submitForm= false;
    }else{
        $("#chartsValidation").addClass("hide");
    }
    
    if(submitForm){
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
            "<portlet:namespace/>indiaWinsNavareaId": indiaWinsNavareaId,
        },
        success: function (data) {
            var result = data.APP_DATA;
            $("#primaryKey").val(result["primaryKey"]);
            var primaryKey=$("#primaryKey").val();
            $(".add-new-button").removeClass("hide");
            $(".INTM-Monthly-Data").addClass("hide");
            $(".table-nowrap").removeClass("hide");
            addIndiawinsNavareaData(primaryKey,applicationType);
            window.location.reload()
        },
    });
}}
        
      function addNavareaDataCounter(){
      	var indiawinsCounter = $("#indiawinsNavareaCounter").val();
      	 $.ajax({
      		    type: "POST",
      		    url: "${addNavareaDataCounterUrl}",
      		    data: {
      					"<portlet:namespace/>indiawinsCounter": indiawinsCounter,
                  },
      		    success: function (data) {
      		    	indiawinsCounter++;
      		    	$("#indiawinsNavareaCounter").val(indiawinsCounter);
      		    },
      		    error: function (data) {},
      		  });
      }    
        /*save data of multile add longitude and latitude  */
      function addIndiawinsNavareaData(primaryKey,applicationType) {
    	    var indiawinsCounter ="";
    	    if(applicationType=='submit'){
    	    	indiawinsCounter=$("#indiawinsNavareaCounter").val();
    	    }else if(applicationType=='update'){
    	    	indiawinsCounter=$("#indiawinsNavareaCounterInUpdate").val();
    	    }
      	    var indiawinsNavareaCounterInUpdate = $("#indiawinsNavareaCounterInUpdate").val();
      	    for (var i = 1; i <=indiawinsCounter; i++) {
      	        var latitute = $("#latitude-num"+i).val(); 
      	        var latitudeMinute = $("#latitude-minute"+i).val(); 
      	        var longitude = $("#longitude-num"+i).val(); 
      	        var longitudeMinute = $("#longitude-minute"+i).val();
      	    $.ajax({
      	        type: "POST",
      	        url: "${addIndiawinsNavaraeaDataUrl}",  // Replace with actual URL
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
        
      var counterForNavarea = "";
      var applicationType = $("#applicationType").val();
      if (applicationType == "update") {
          let indiawinsCounter = $("#indiawinsNavareaCounterInUpdate").val();
          counterForNavarea = parseInt(indiawinsCounter, 10) + 1;
      } else {
    	  counterForNavarea = 2; 
      }
      $("#indiawinsNavareaCounterInUpdate").val(counterForNavarea);

      // Function to add input fields dynamically
      function addInputFields() {
          let iwCounter = counterForNavarea; // Use the main counter for the row ID
          counterForNavarea++;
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
                  iwId = 'latitude-num';
              } else if (i == 1) {
                  iwId = 'latitude-minute';
              } else if (i == 2) {
                  iwId = 'longitude-num';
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
      	 indiawinsNavareaCounter=$("#indiawinsNavareaCounter").val();
      	 $("#indiawinsNavareaCounter").val(indiawinsNavareaCounter-1);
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
           counterForNavarea = totalRows + 2; 
       }
   //editor
/*    ClassicEditor
   .create( document.querySelector( '#message' ) )
   .catch( error => {
       console.error( error );
   });
    */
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
   
	$("#indiawinsNavareaDataCancle").click(function () {
		window.location.reload();
	});
</script>