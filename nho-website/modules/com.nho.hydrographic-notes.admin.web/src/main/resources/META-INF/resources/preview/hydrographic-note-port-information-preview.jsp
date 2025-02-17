 
  <!-- Bootstrap CSS -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
  <!-- Custom CSS -->
    <style>
/* Modal Header */
.modal-header-custom {
    background-color: #002E72;
    color: white;
    border-bottom: none;
    padding: 1rem;
}

.modal-title-custom {
    font-size: 1.5rem;
    font-weight: bold;
}

/* Form Container */
.modal-form-container {
    max-width: 100%;
    margin: 0;
    padding: 1rem;
    background-color: #f8f9fa;
    border-radius: 8px;
    box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

.modal-form-container h1 {
    font-size: 1.8rem;
    color: #002E72;
    text-align: center;
    margin-bottom: 1rem;
}

.modal-form-container p {
    font-size: 15px;
    font-weight: 500;
    color: #002E72;
    text-align: center;
    margin-bottom: 2rem;
}

.modal-form-container .btn-custom {
    background-color: #002E72;
    color: #fff;
    border: none;
    padding: 10px 25px;
    font-size: 15px;
    border-radius: 10px;
    cursor: pointer;
    transition: background-color 0.3s ease;
}

.modal-form-container .btn-custom:hover {
    background-color: #004099;
}

.modal-form-container .form-control-custom::placeholder {
    color: #6c757d;
}

.modal-form-container .form-label-custom {
    font-weight: 500;
}

/* Modal Footer */
.modal-footer-custom {
    border-top: none;
    background-color: #f8f9fa;
    padding: 1rem;
}

/* Customizing scrollbar only inside the modal */
.modal-body-custom::-webkit-scrollbar {
    width: 6px; /* Thin scrollbar */
}

.modal-body-custom::-webkit-scrollbar-track {
    background: #f1f1f1; /* Light gray background */
    border-radius: 6px;
}

.modal-body-custom::-webkit-scrollbar-thumb {
    background: #888; /* Darker gray for scrollbar handle */
    border-radius: 6px;
}

.modal-body-custom::-webkit-scrollbar-thumb:hover {
    background: #555; /* Slightly darker on hover */
}

/* Targeting specific modal IDs */
#hydrographic-date,
#hydrographic-ref-no,
#hydrographic-ship-name,
#hydrographic-address,
#hydrographic-tel-fax-email,
#hydrographic-port-name {
    background-color: #fff;
    border: 1px solid #ddd;
    padding: 8px;
    border-radius: 4px;
    width: 100%;
}

#hydrographic-date:disabled,
#hydrographic-ref-no:disabled,
#hydrographic-ship-name:disabled,
#hydrographic-address:disabled,
#hydrographic-tel-fax-email:disabled,
#hydrographic-port-name:disabled {
    background-color: #f8f9fa;
    cursor: not-allowed;
}
    </style>
   <div class="modal fade hide" id="hydrographicModal" tabindex="-1" aria-labelledby="hydrographicModalLabel" aria-hidden="true">
        <div class="modal-dialog modal-lg">
            <div class="modal-content">
                <!-- Modal Header -->
                <div class="modal-header modal-header-custom">
                    <h5 class="modal-title modal-title-custom" id="hydrographicModalLabel">Hydrographic Note for Port Information</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>

            <!-- Modal Body -->
            <div class="modal-body modal-body-custom">
                <div class="modal-form-container">
                    <h1>Hydrographic Note for Port Information</h1>

                    <!-- Section: General Information -->
                    <div class="section-title-custom">General Information</div>
            <div class="row mb-3">
                  <div class="col-md-6">
                    <label for="date" class="form-label">Date</label>
                    <input type="date" id="date" class="form-control" placeholder="Select date" disabled>
                </div>
                <div class="col-md-6">
                    <label for="ref-no" class="form-label">Reference Number</label>
                    <input type="text" id="ref-no" name="ref-no" class="form-control" placeholder="Enter reference number" disabled>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="ship-name" class="form-label">Name of the Ship or Sender</label>
                    <input type="text" id="ship-name" name="ship-name" class="form-control" placeholder="Enter name" disabled>
                </div>
                <div class="col-md-6">
                    <label for="address" class="form-label">Address</label>
                    <input type="text" id="address" name="address" class="form-control" placeholder="Enter address" disabled>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="tel-fax-email" class="form-label">Tel/Fax/E-mail</label>
                    <input type="text" id="tel-fax-email" name="tel-fax-email" class="form-control" placeholder="Enter contact details" disabled>
                </div>
                <div class="col-md-6">
                    <label for="port-name" class="form-label">Name of Port</label>
                    <input type="text" id="port-name" name="port-name" class="form-control" placeholder="Enter port name" disabled>
                </div>
            </div>

             <!-- Section: Name of Port -->
             <div class="section-title">NAME OF PORT</div>
             <div class="row mb-3">
                <div class="col-md-4">
                    <label for="ref-no" class="form-label">Location</label>
                    <input type="text" id="location-name-of-port" name="location" class="form-control" placeholder="Enter reference number" disabled>
                </div>
                 <div class="col-md-4">
                     <label for="ref-no" class="form-label">Latitude</label>
                     <input type="text" id="latitude" name="latitude" class="form-control" placeholder="Enter reference number" disabled>
                 </div>
                 <div class="col-md-4">
                    <label for="ref-no" class="form-label">Longitude</label>
                    <input type="text" id="longitude" name="longitude" class="form-control" placeholder="Enter reference number" disabled>
                </div>
             </div>

            <!-- Section: General Remarks -->
            <div class="section-title">General Remarks</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="principal-activities" class="form-label">Principal Activities and Trade</label>
                    <textarea id="principal-activities" name="principal-activities" class="form-control" rows="3" placeholder="Enter details" disabled></textarea>
                </div>
                <div class="col-md-6">
                    <label for="max-draught" class="form-label">Copy of Port handbook (if available) </label>
                    <input type="text" id="copyOfport" class="form-control" placeholder="Enter details" disabled>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="ships-tonnage" class="form-label">Number of Ships and Tonnage Handled Per Year</label>
                    <input type="text" id="ships-tonnage" name="ships-tonnage" class="form-control" placeholder="Enter details" disabled>
                </div>
                <div class="col-md-6">
                    <label for="max-draught" class="form-label">Maximum Size of Draught of Vessel Handled</label>
                    <input type="text" id="max-draught" name="max-draught" class="form-control" placeholder="Enter details" disabled>
                </div>
            </div>

            <!-- Section: Anchorages -->
            <div class="section-title">Anchorages</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="type-purpose" class="form-label">Type / Purpose</label>
                    <input type="text" id="type-purpose" name="type-purpose" class="form-control" placeholder="Enter type or purpose" disabled>
                </div>
                <div class="col-md-6">
                    <label for="min-depth" class="form-label">Minimum Depth at Anchorage</label>
                    <input type="text" id="min-depth" name="min-depth" class="form-control" placeholder="Enter depth" disabled>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="shelter-afforded" class="form-label">Shelter Afforded</label>
                    <input type="text" id="shelter-afforded" name="shelter-afforded" class="form-control" placeholder="Enter details" disabled>
                </div>
                <div class="col-md-6">
                    <label for="holding-ground" class="form-label">Holding Ground</label>
                    <input type="text" id="holding-ground" name="holding-ground" class="form-control" placeholder="Enter details" disabled>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="recomm-afforded" class="form-label">Recommended pilotage to the anchorage</label>
                    <input type="text" id="recommendedPilotage" name="shelter-afforded" class="form-control" placeholder="Enter details" disabled>
                </div>
            </div>

            <!-- Section: Pilotage -->
            <div class="section-title">Pilotage</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="authority-request" class="form-label">Authority for Request</label>
                    <input type="text" id="authority-request" name="authority-request" class="form-control" placeholder="Enter authority" disabled>
                </div>
                <div class="col-md-6">
                    <label for="embarkation-position" class="form-label">Embarkation Position</label>
                    <input type="text" id="embarkation-position" name="embarkation-position" class="form-control" placeholder="Enter position" disabled>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="regulations" class="form-label">Regulations</label>
                    <input type="text" id="regulations" name="regulations" class="form-control" rows="3" placeholder="Enter regulations" disabled></textarea>
                </div>
                <div class="col-md-6">
                    <label for="do-position" class="form-label">Documents to be provided </label>
                    <input type="text" id="do-position" name="embarkation-position" class="form-control" placeholder="Enter Details" disabled>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="rrg" class="form-label">Recommended pilotage to approach of Harbour and Berths</label>
                    <input type="text" id="rrg" name="regulations" class="form-control" rows="3" placeholder="Enter regulations" disabled></textarea>
                </div>
                <div class="col-md-6">
                    <label for="information-on-vtms" class="form-label">Information on VTMS</label>
                    <input type="text" id="information-on-vtms" name="information-on-vtms" class="form-control" placeholder="Enter position" disabled>
                </div>
            </div>

            <!-- Section: Directions -->
            <div class="section-title">Directions</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="entry-berthing-info" class="form-label">Entry and Berthing Information</label>
                    <input type="text" id="entry-berthing-info" name="entry-berthing-info" class="form-control" placeholder="Enter entry and berthing info" disabled>
                </div>
                <div class="col-md-6">
                    <label for="tides-height" class="form-label">Tides (Height)</label>
                    <input type="text" id="tides-height" name="tides-height" class="form-control" placeholder="Enter tide height" disabled>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="tidal-stream-info" class="form-label">Tidal Stream Information</label>
                    <input type="text" id="tidal-stream-info" name="tidal-stream-info" class="form-control" placeholder="Enter tidal stream info" disabled>
                </div>
                <div class="col-md-6">
                    <label for="wind-speed-direction" class="form-label">Wind Speed and Direction</label>
                    <input type="text" id="wind-speed-direction" name="wind-speed-direction" class="form-control" placeholder="Enter wind speed and direction" disabled>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="navigational-aids" class="form-label">Navigational Aids (Beacons / Buoys / Lights / Etc.)</label>
                    <input type="text" id="navigational-aids" name="navigational-aids" class="form-control" placeholder="Enter navigational aids" disabled>
                </div>
            </div>


                        <!-- Section: 6. POLLUTION CONTROL -->
            <div class="section-title">POLLUTION CONTROL</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="local-regulation" class="form-label">Local regulation in force (If Any)</label>
                    <input type="text" id="local-regulation" name="local-regulation" class="form-control" placeholder="Enter local regulation" disabled>
                </div>
            </div>

            <!-- Section: 7. TUGS -->
            <div class="section-title">TUGS</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="number-tugs-type" class="form-label">Number available / Tug type</label>
                    <input type="text" id="number-tugs-type" name="number-tugs-type" class="form-control" placeholder="Enter number available and tug type" disabled>
                </div>
                <div class="col-md-6">
                    <label for="max-hp-bollard" class="form-label">Maximum HP / Bollard pull</label>
                    <input type="text" id="max-hp-bollard" name="max-hp-bollard" class="form-control" placeholder="Enter maximum HP and bollard pull" disabled>
                </div>
            </div>

            <!-- Section: 7. TUGS (Continued) -->
            <div class="section-title"> TUGS (Continued)</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="requesting-authority" class="form-label">Requesting authority</label>
                    <input type="text" id="requesting-authority" name="requesting-authority" class="form-control" placeholder="Enter requesting authority" disabled>
                </div>
                <div class="col-md-6">
                    <label for="availability-communication" class="form-label">Availability timing / Communication</label>
                    <input type="text" id="availability-communication" name="availability-communication" class="form-control" placeholder="Enter availability timing and communication" disabled>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="hiring-charges-tugs" class="form-label">Hiring charges</label>
                    <input type="text" id="hiring-charges-tugs" name="hiring-charges-tugs" class="form-control" placeholder="Enter hiring charges" disabled>
                </div>
            </div>

            <!-- Section: 8. BERTHING AND WHARVES -->
            <div class="section-title">BERTHING AND WHARVES</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="type-number-berths" class="form-label">Type & Number of berths available</label>
                    <input type="text" id="type-number-berths" name="type-number-berths" class="form-control" placeholder="Enter type and number of berths" disabled>
                </div>
                <div class="col-md-6">
                    <label for="length-berths" class="form-label">Length</label>
                    <input type="text" id="length-berths" name="length-berths" class="form-control" placeholder="Enter length" disabled>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="depth-alongside" class="form-label">Depth alongside</label>
                    <input type="text" id="depth-alongside" name="depth-alongside" class="form-control" placeholder="Enter depth alongside" disabled>
                </div>
                <div class="col-md-6">
                    <label for="facilities-available" class="form-label">Facilities available</label>
                    <input type="text" id="facilities-available" name="facilities-available" class="form-control" placeholder="Enter facilities available" disabled>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="berth-request-procedure" class="form-label">Procedure for requesting berth & hiring charges</label>
                    <input type="text" id="berth-request-procedure" name="berth-request-procedure" class="form-control" placeholder="Enter procedure and hiring charges" disabled>
                </div>
            </div>

                        <!-- Section: 9. CARGO HANDLING -->
            <div class="section-title"> CARGO HANDLING</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="containers" class="form-label">Containers</label>
                    <input type="text" id="containers" name="containers" class="form-control" placeholder="Enter containers information" disabled>
                </div>
                <div class="col-md-6">
                    <label for="lighters-ro-ro" class="form-label">Lighters & Ro-Ro etc.</label>
                    <input type="text" id="lighters-ro-ro" name="lighters-ro-ro" class="form-control" placeholder="Enter lighters & Ro-Ro info" disabled>
                </div>
            </div>

            <!-- Section: 10. CRANES -->
            <div class="section-title">CRANES</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="cranes-lifting-capacity" class="form-label">Brief details of Max. lifting capacity, Height of boom at wharf level and Outreach</label>
                    <input type="text" id="cranes-lifting-capacity" name="cranes-lifting-capacity" class="form-control" placeholder="Enter lifting capacity and boom details" disabled>
                </div>
                <div class="col-md-6">
                    <label for="container-handling-facilities" class="form-label">Container handling facilities</label>
                    <input type="text" id="container-handling-facilities" name="container-handling-facilities" class="form-control" placeholder="Enter container handling facilities" disabled>
                </div>
            </div>

            <!-- Section: 11. BRIDGES -->
            <div class="section-title">BRIDGES</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="vertical-clearance" class="form-label">Vertical clearance</label>
                    <input type="text" id="vertical-clearance" name="vertical-clearance" class="form-control" placeholder="Enter vertical clearance" disabled>
                </div>
            </div>

            <!-- Section: 12. REPAIRS -->
            <div class="section-title">REPAIRS</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="hull-machinery-underwater" class="form-label">Hull machinery and underwater</label>
                    <input type="text" id="hull-machinery-underwater" name="hull-machinery-underwater" class="form-control" placeholder="Enter hull machinery and underwater details" disabled>
                </div>
                <div class="col-md-6">
                    <label for="ship-boat-yards" class="form-label">Ship and Boat yards</label>
                    <input type="text" id="ship-boat-yards" name="ship-boat-yards" class="form-control" placeholder="Enter ship and boat yards info" disabled>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="docking-slipway-facilities" class="form-label">Docking or Slipway facilities (Size/Dimensions of vessels handled)</label>
                    <input type="text" id="docking-slipway-facilities" name="docking-slipway-facilities" class="form-control" placeholder="Enter docking or slipway details" disabled>
                </div>
                <div class="col-md-6">
                    <label for="hards-ramps" class="form-label">Hards and Ramps</label>
                    <input type="text" id="hards-ramps" name="hards-ramps" class="form-control" placeholder="Enter hards and ramps details" disabled>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="divers-diving-assistance" class="form-label">Divers / Diving assistance</label>
                    <input type="text" id="divers-diving-assistance" name="divers-diving-assistance" class="form-control" placeholder="Enter divers / diving assistance details" disabled>
                </div>
            </div>

            <!-- Section: 13. SERVICES -->
            <div class="section-title"> SERVICES</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="radio-fax-phone-internet" class="form-label">Radio / FAX / Telephone / Internet etc.</label>
                    <input type="text" id="radio-fax-phone-internet" name="radio-fax-phone-internet" class="form-control" placeholder="Enter radio/fax/phone/internet details" disabled>
                </div>
                <div class="col-md-6">
                    <label for="medical" class="form-label">Medical</label>
                    <input type="text" id="medical" name="medical" class="form-control" placeholder="Enter medical service details" disabled>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="quarantine" class="form-label">Quarantine</label>
                    <input type="text" id="quarantine" name="quarantine" class="form-control" placeholder="Enter quarantine details" disabled>
                </div>
                <div class="col-md-6">
                    <label for="consul" class="form-label">Consul</label>
                    <input type="text" id="consul" name="consul" class="form-control" placeholder="Enter consul details" disabled>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="ship-chandlery-stevedores" class="form-label">Ship chandlery and Stevedores</label>
                    <input type="text" id="ship-chandlery-stevedores" name="ship-chandlery-stevedores" class="form-control" placeholder="Enter ship chandlery and stevedores details" disabled>
                </div>
                <div class="col-md-6">
                    <label for="compass-adjustment" class="form-label">Compass adjustment</label>
                    <textarea id="compass-adjustment" name="compass-adjustment" class="form-control" placeholder="Enter compass adjustment details" disabled></textarea>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="tank-cleaning" class="form-label">Tank cleaning</label>
                    <input type="text" id="tank-cleaning" name="tank-cleaning" class="form-control" placeholder="Enter tank cleaning details" disabled>
                </div>
                <div class="col-md-6">
                    <label for="hull-painting" class="form-label">Hull painting</label>
                    <input type="text" id="hull-painting" name="hull-painting" class="form-control" placeholder="Enter hull painting details" disabled>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="police-ambulance-firefighting" class="form-label">Police / Ambulance / Firefighting (Fixed and Mobile facilities)</label>
                    <input type="text" id="police-ambulance-firefighting" name="police-ambulance-firefighting" class="form-control" placeholder="Enter police, ambulance, and firefighting details" disabled>
                </div>
                <div class="col-md-6">
                    <label for="nav-warning-weather" class="form-label">Nav. Warning and Weather bulletin</label>
                    <input type="text" id="nav-warning-weather" name="nav-warning-weather" class="form-control" placeholder="Enter navigation warning and weather bulletin details" disabled>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="garbage-disposal" class="form-label">Garbage disposal / Waste oil disposal</label>
                    <input type="text" id="garbage-disposal" name="garbage-disposal" class="form-control" placeholder="Enter garbage/waste oil disposal details" disabled>
                </div>
                <div class="col-md-6">
                    <label for="helicopter-landing" class="form-label">Helicopter landing facilities</label>
                    <textarea id="helicopter-landing" name="helicopter-landing" class="form-control" placeholder="Enter helicopter landing facilities details" disabled></textarea>
                </div>
            </div>
            <!-- Section: 14. RESCUE & DISTRESS -->
            <div class="section-title">RESCUE & DISTRESS</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="salvage-lifeboat" class="form-label">Salvage, Lifeboat, Life guards, etc</label>
                    <input type="text" id="salvage-lifeboat" name="salvage-lifeboat" class="form-control" placeholder="Enter salvage, lifeboat, life guards details" disabled>
                </div>
            </div>

            <!-- Section: 15. SUPPLIES -->
            <div class="section-title">SUPPLIES</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="fuel-type-quantities" class="form-label">Fuel (Type, Quantities & Method of delivery)</label>
                    <input type="text" id="fuel-type-quantities" name="fuel-type-quantities" class="form-control" placeholder="Enter fuel type, quantities and delivery method" disabled>
                </div>
                <div class="col-md-6">
                    <label for="fresh-water-delivery" class="form-label">Fresh water (Method of delivery and Rate of supply)</label>
                    <input type="text" id="fresh-water-delivery" name="fresh-water-delivery" class="form-control" placeholder="Enter fresh water delivery method and rate" disabled>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="provisions" class="form-label">Provisions</label>
                    <input type="text" id="provisions" name="provisions" class="form-control" placeholder="Enter provisions details" disabled>
                </div>
                <div class="col-md-6">
                    <label for="chart-agents" class="form-label">Chart agents</label>
                    <input type="text" id="chart-agents" name="chart-agents" class="form-control" placeholder="Enter chart agents details" disabled>
                </div>
            </div>

            <!-- Section: 16. COMMUNICATIONS -->
            <div class="section-title">COMMUNICATIONS</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="road-rail-air-services" class="form-label">Road, Rail and Air services available</label>
                    <input type="text" id="road-rail-air-services" name="road-rail-air-services" class="form-control" placeholder="Enter available road, rail, and air services" disabled>
                </div>
                <div class="col-md-6">
                    <label for="nearest-airport" class="form-label">Nearest airport or airfield</label>
                    <input type="text" id="nearest-airport" name="nearest-airport" class="form-control" placeholder="Enter nearest airport or airfield" disabled>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="port-radio-info-service" class="form-label">Port Radio and Information Service (Frequencies and Operating Hours)</label>
                    <input type="text" id="port-radio-info-service" name="port-radio-info-service" class="form-control" placeholder="Enter frequencies and operating hours" disabled>
                </div>
            </div>

            <!-- Section: 17. PORT AUTHORITY -->
            <div class="section-title"> PORT AUTHORITY</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="port-authority-details" class="form-label">Designation, Address, Telephone, E-mail Address and Website</label>
                    <input type="text" id="port-authority-details" name="port-authority-details" class="form-control" placeholder="Enter port authority details" disabled>
                </div>
            </div>

            <!-- Section: 18. SECURITY -->
            <div class="section-title">SECURITY</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="port-security-isps" class="form-label">Security of ports / International Ship and Port Facility Security (ISPS) compliance</label>
                    <input type="text" id="port-security-isps" name="port-security-isps" class="form-control" placeholder="Enter port security and ISPS compliance details" disabled>
                </div>
                <div class="col-md-6">
                    <label for="custom-immigration-regulations" class="form-label">Custom and Immigration Regulations in force</label>
                    <input type="text" id="custom-immigration-regulations" name="custom-immigration-regulations" class="form-control" placeholder="Enter customs and immigration regulations" disabled>
                </div>
            </div>

            <!-- Section: 19. SMALL CRAFT FACILITIES -->
            <div class="section-title">SMALL CRAFT FACILITIES</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="small-craft-yachts" class="form-label">Information and facilities for small craft, yachts visiting the port</label>
                    <input type="text" id="small-craft-yachts" name="small-craft-yachts" class="form-control" placeholder="Enter information and facilities for small craft/yachts" disabled>
                </div>
                <div class="col-md-6">
                    <label for="yacht-clubs-berths" class="form-label">Yacht clubs, berths etc</label>
                    <input type="text" id="yacht-clubs-berths" name="yacht-clubs-berths" class="form-control" placeholder="Enter yacht clubs and berths details" disabled>
                </div>
            </div>

            <!-- Section: 20. SHORT LEAVE -->
            <div class="section-title">SHORT LEAVE</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="short-leave" class="form-label">Short leave details</label>
                    <input type="text" id="short-leave" name="short-leave" class="form-control" placeholder="Enter short leave details" disabled>
                </div>
            </div>

            <!-- Section: 21. CLUBS RECREATION -->
            <div class="section-title">CLUBS RECREATION</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="information-kiosk" class="form-label">Information Kiosk (Location)</label>
                    <input type="text" id="information-kiosk" name="information-kiosk" class="form-control" placeholder="Enter information kiosk location" disabled>
                </div>
                <div class="col-md-6">
                    <label for="foreign-exchange-banks" class="form-label">Foreign Exchange firms / Banks (Within / Near Port Area)</label>
                    <input type="text" id="foreign-exchange-banks" name="foreign-exchange-banks" class="form-control" placeholder="Enter foreign exchange firms/banks details" disabled>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="places-of-interest" class="form-label">Places of interest near port</label>
                    <input type="text" id="places-of-interest" name="places-of-interest" class="form-control" placeholder="Enter places of interest near port" disabled>
                </div>
            </div>

            <!-- Section: 22. VIEWS -->
            <div class="section-title"> VIEWS</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="photographs-duly-annotated" class="form-label">Photographs (Duly annotated) of the approaches, leading marks, the entrance to the harbour etc.</label>
                    <input type="file" id="photographs-duly-annotated" name="<portlet:namespace/>photographs-duly-annotated" class="form-control" accept=".pdf,.doc,.docx,.xls,.xlsx,.jpg,.jpeg,.png,.gif" disabled>
               <a id="photographs-duly-annotated-link" href="#" target="_blank" style="display:none;">Download Signature</a>
                </div>
            </div>

            <!-- Section: 23. ADDITIONAL DETAILS -->
            <div class="section-title">ADDITIONAL DETAILS</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="additional-details" class="form-label">Any other information considered to be useful for the mariners</label>
                    <textarea id="additional-details" name="additional-details" class="form-control" placeholder="Enter additional details" disabled></textarea>
                </div>
            </div>
            <div class="section-title">SIGNATURE OF THE OBSERVER / REPORTER / MASTER</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="signature" class="form-label">Signature</label>
                    <input type="file" id="signature" name="<portlet:namespace/>signature" class="form-control" accept=".pdf,.doc,.docx,.xls,.xlsx,.jpg,.jpeg,.png,.gif" disabled>
               <a id="signature-link" href="#" target="_blank" style="display:none;">Download Signature</a>
                </div>
            </div>
    </div>
    </div>
    <div class="modal-footer">
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Close</button>
        </div>
    </div>
</div>
</div>
  <!-- Bootstrap JS and dependencies -->
    <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.11.6/dist/umd/popper.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.min.js"></script>

    