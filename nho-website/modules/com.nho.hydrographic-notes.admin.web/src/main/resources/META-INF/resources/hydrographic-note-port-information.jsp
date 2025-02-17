<%@page import="com.nho.service.service.HydrographicNoteForPortLocalServiceUtil"%>
<%@page import="com.nho.service.model.HydrographicNoteForPort"%>
<%@page import="com.liferay.portal.kernel.util.Validator"%>
<%@page import="com.nho.service.service.AbridgedHydrographicNoteLocalServiceUtil"%>
<%@page import="com.nho.service.model.AbridgedHydrographicNote"%>
<%@page import="java.util.List"%>
<%@page import="com.liferay.portal.kernel.model.Layout"%>
<%@page import="com.liferay.portal.kernel.util.WebKeys"%>
<%@page import="com.liferay.portal.kernel.theme.ThemeDisplay"%>
<%@ page import="com.liferay.portal.kernel.util.PortalUtil" %>
<link rel="stylesheet" type="text/css" href="https://cdn.datatables.net/2.0.7/css/dataTables.dataTables.css">
        <script type="text/javascript" src="https://cdn.datatables.net/2.0.7/js/dataTables.js"></script>
<%
    ThemeDisplay themeDisplayInNotePort = (ThemeDisplay) request.getAttribute(WebKeys.THEME_DISPLAY);
    Layout layoutInNotePortForm = themeDisplayInNotePort.getLayout(); 
    String friendlyURLInNotePort = layoutInNotePortForm.getFriendlyURL();
    System.out.println("Friendly URL: " + friendlyURLInNotePort);
        if ("/hydrographic-note-port-information".equals(friendlyURLInNotePort)) {
    	System.out.print("inside note port note form");
%>
<div id="content-box" class="container py-4">
<div id="note-port-content-box"></div>
        

        <div class="row mb-4">
            <h2 class="col-auto heading-color">Hydrographic Note for Port Information</h2>
        </div>
        <portlet:resourceURL var="showDataOfNotePortInClickOfViewButtonUrl" id="/show/data/of/note/port/in/click/of/view/button"></portlet:resourceURL>
        <%
            List<HydrographicNoteForPort> hydroNoteForPortDatas = null;
            try {
            	hydroNoteForPortDatas = HydrographicNoteForPortLocalServiceUtil.getHydrographicNoteForPorts(-1, -1);
            } catch (Exception e) {
            }
        %>
        <!-- Table displaying registration form data -->
        <table id="note_port_form" class="table table-bordered table-striped table-hover">
            <thead>
                <tr>
                    <th>Date</th>
                    <th>Reference Number</th>
                    <th>Name of the Ship or Sender</th>
                    <th>Address</th>
                    <th>View</th>
                </tr>
            </thead>
            <tbody>
                <%
                    try {
                        for (HydrographicNoteForPort data : hydroNoteForPortDatas) {
                            if (Validator.isNotNull(data)) {
                %>
                <tr>
                    <td><%=Validator.isNotNull(data)&&Validator.isNotNull(data.getDate())?data.getDate() : "Not Available" %></td>
                    <td><%= Validator.isNotNull(data)&&Validator.isNotNull(data.getReferenceNumber())?data.getReferenceNumber() : "Not Available" %></td>
                    <td><%= Validator.isNotNull(data)&&Validator.isNotNull(data.getNameOfShip())?data.getNameOfShip() : "Not Available" %></td>
                    <td><%= Validator.isNotNull(data)&&Validator.isNotNull(data.getAddress())?data.getAddress(): "Not Available" %></td>
                    <td>
                    <div class="d-flex">
                        <span>
                             <div id="view-btn" class="action-btn" onClick="showDataOfNotePortInClickOfViewButton('<%=data.getHydrographicNoteForPortId()%>')" style="color: white;">
                                 View
                             </div>
                        </span>
                    </div>
                    </td>
                </tr>
                <% }
                      }
                    } catch (Exception e) {
                    }
                %>
            </tbody>
        </table>
       <%--  <%@ include file="/preview/hydrographic-note-port-information-preview.jsp" %> --%>
        <!-- Initialize DataTable -->
        <script type="text/javascript">
            $(document).ready(function() {
                $('#note_port_form').DataTable({
                    responsive: true,
                    paging: true,
                    searching: true,
                    ordering: true
                });
            });
    /* For delete row on reject button click */
       function showDataOfNotePortInClickOfViewButton(hydrographicNoteForPortId){
           $.ajax({
               type : "POST",
               url : "${showDataOfNotePortInClickOfViewButtonUrl}",
               data : {
                   "<portlet:namespace/>hydrographicNoteForPortId" : hydrographicNoteForPortId,
               },
               success : function(data) {
              	 if ($('#note-port-content-box').length) {
                     $('#content-box').empty();
                     $('#note-port-content-box').html(data);
                     $('#hydrographic-note-port').removeClass("hide");
                     console.log('Content successfully updated.');
                 }else {
                     console.log('Element #note-port-content-box not found');
                 }
              	var dataOfNotePort =data.APP_DATA;
              	 console.log("dataOfNotePort is-----"+dataOfNotePort);
              	 var parsedData = typeof dataOfNotePort.hydrographicNoteForPortData === "string"
                     ? JSON.parse(dataOfNotePort.hydrographicNoteForPortData)
                     : dataOfNotePort.hydrographicNoteForPortData;
                     console.log("parsedData is-------", parsedData);
	                $("#date").val(parsedData.date);
	                $("#ref-no").val(parsedData.referenceNumber);
	                $("#ship-name").val(parsedData.nameOfShip);
	                $("#address").val(parsedData.address);
	                $("#tel-fax-email").val(parsedData.telFaxEmail);
	                $("#port-name").val(parsedData.nameOfPort);
	                $("#location-name-of-port").val(parsedData.location);
	                $("#latitude").val(parsedData.latitude);
	                $("#longitude").val(parsedData.longitude);
	                $("#principal-activities").val(parsedData.principalActivitiesAndTrade);
	                $("#copyOfport").val(parsedData.copyOfPort);
	                $("#ships-tonnage").val(parsedData.numberOfship);
	                $("#max-draught").val(parsedData.maxSizeOfDraught);
	                $("#type-purpose").val(parsedData.typePurpose);
	                $("#min-depth").val(parsedData.minimumDepthAtAnchorage);
	                $("#shelter-afforded").val(parsedData.shelterAfforded);
	                $("#holding-ground").val(parsedData.holdingGround);
	                $("#recommendedPilotage").val(parsedData.recommendedPilotage);
	                $("#authority-request").val(parsedData.authorityForRequest);
	                $("#embarkation-position").val(parsedData.embarkationPosition);
	                $("#regulations").val(parsedData.regulations);
	                $("#do-position").val(parsedData.documentToBeProvided);
	                $("#rrg").val(parsedData.recommendedPilotagApproache);
	                $("#information-on-vtms").val(parsedData.informationOnVtms);
	                $("#entry-berthing-info").val(parsedData.entryAndBerthing);
	                $("#tides-height").val(parsedData.tides);
	                $("#tidal-stream-info").val(parsedData.tidalStream);
	                $("#wind-speed-direction").val(parsedData.windSpeed);
	                $("#navigational-aids").val(parsedData.navigationalAids);
	                $("#local-regulation").val(parsedData.localRegulation);
	                $("#number-tugs-type").val(parsedData.numberAvailable);
	                $("#max-hp-bollard").val(parsedData.maximumHp);
	                $("#requesting-authority").val(parsedData.requestingAuthority);
	                $("#availability-communication").val(parsedData.availabilityTiming);
	                $("#hiring-charges-tugs").val(parsedData.hiringCharges);
	                $("#type-number-berths").val(parsedData.typeAndNumberOfBerths);
	                $("#length-berths").val(parsedData.length);
	                $("#depth-alongside").val(parsedData.depthAlongside);
	                $("#facilities-available").val(parsedData.facilitiesAvailable);
	                $("#berth-request-procedure").val(parsedData.procedureForRequesting);
	                $("#containers").val(parsedData.containers);
	                $("#lighters-ro-ro").val(parsedData.lightersAndRoRo);
	                $("#cranes-lifting-capacity").val(parsedData.briefDetailsOfMax);
	                $("#container-handling-facilities").val(parsedData.containerHandling);
	                $("#vertical-clearance").val(parsedData.verticalClearance);
	                $("#hull-machinery-underwater").val(parsedData.hullMachinery);
	                $("#ship-boat-yards").val(parsedData.shipAndBoat);
	                $("#docking-slipway-facilities").val(parsedData.dockingOrSlipway);
	                $("#hards-ramps").val(parsedData.hardsAndRamps);
	                $("#divers-diving-assistance").val(parsedData.diversDivingAssistance);
	                $("#radio-fax-phone-internet").val(parsedData.radioFaxTelephone);
	                $("#medical").val(parsedData.medical);
	                $("#quarantine").val(parsedData.quarantine);
	                $("#consul").val(parsedData.consul);
	                $("#ship-chandlery-stevedores").val(parsedData.shipChandlery);
	                $("#compass-adjustment").val(parsedData.compassAdjustment);
	                $("#tank-cleaning").val(parsedData.tankCleaning);
	                $("#hull-painting").val(parsedData.hullPainting);
	                $("#police-ambulance-firefighting").val(parsedData.policeAmbulance);
	                $("#nav-warning-weather").val(parsedData.navWarning);
	                $("#garbage-disposal").val(parsedData.garbageDisposal);
	                $("#helicopter-landing").val(parsedData.helicopterLanding);
	                $("#salvage-lifeboat").val(parsedData.salvageLifeboat);
	                $("#fuel-type-quantities").val(parsedData.fuel);
	                $("#fresh-water-delivery").val(parsedData.freshWater);
	                $("#provisions").val(parsedData.provisions);
	                $("#chart-agents").val(parsedData.chartAgents);
	                $("#road-rail-air-services").val(parsedData.roadRailAndAirServices);
	                $("#nearest-airport").val(parsedData.nearestAirport);
	                $("#port-radio-info-service").val(parsedData.portRadioAndInformation);
	                $("#port-authority-details").val(parsedData.designationAddress);
	                $("#port-security-isps").val(parsedData.securityOfPorts);
	                $("#custom-immigration-regulations").val(parsedData.customAndImmigration);
	                $("#small-craft-yachts").val(parsedData.informationAndFacilities);
	                $("#yacht-clubs-berths").val(parsedData.yachtClubs);
	                $("#short-leave").val(parsedData.shortLeaveDetails);
	                $("#information-kiosk").val(parsedData.informationKiosk);
	                $("#foreign-exchange-banks").val(parsedData.foreignExchangeFirms);
	                $("#places-of-interest").val(parsedData.placesOfInterest);
	                /*document it is */
	                $("#photographs-duly-annotated-link")
	                .attr("href", dataOfNotePort.documentURL1) 
	                .text("Download Signature")
	                .show();
	                $("#additional-details-link").val(parsedData.anyOtherInformation);
	                /*document it is   */
	                  $("#signature-link")
	                .attr("href", dataOfNotePort.documentURL2) 
	                .text("Download Signature")
	                .show();
	                  $("#hydrographicModal").removeClass('hide');
	                  $("#hydrographicModal").modal('show');
              },
               error : function(data) {
               },
           });
       } 
       </script>
    </div>
<%
    }
%>