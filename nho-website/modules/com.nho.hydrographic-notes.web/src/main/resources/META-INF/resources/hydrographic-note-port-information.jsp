<portlet:resourceURL var ="hydrographicNoteforPortDataUrl" id="/hydrographic/Note/for/port"></portlet:resourceURL>
    <style>
        .port-info-form-container {
            max-width: 1366px;
            margin: 2rem auto;
            padding: 2rem;
            background-color: #f8f9fa;
            border: 1px solid #ddd;
            border-radius: 8px;
            box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
        }

        .port-info-form h1 {
            font-size: 1.8rem;
            color: #002E72;
            text-align: center;
        }

        .port-info-form .section-title {
            font-size: 1.2rem;
            color: #002E72;
            margin-top: 1.5rem;
            margin-bottom: 1rem;
        }

        .port-info-form .form-label {
            font-weight: 500;
        }

        .port-info-form .btn {
            background-color: #002E72;
            color: #fff;
            border: none;
            padding: 10px 25px;
            font-size: 15px;
            border-radius: 10px;
            cursor: pointer;
        }
        .port-info-form .btn-outer-side{
            display: flex;
            justify-content: center;
            align-items: center;
            padding-top: 25px;
        }

        .port-info-form .btn:hover {
            background-color: #0045a4;
        }
        .port-info-form p{
         font-size: 15px;
         font-weight: 500;
         color: #002E72;
         text-align: center;
         margin-bottom: 20px;
        }
    </style>
    <div class="container port-info-form-container hide">
        <form class="port-info-form" method="post">
            <h1>Hydrographic Note for Port Information</h1>
            <p>(To accompany Form IH.102)</p>

            <!-- Section: General Information -->
            <div class="section-title">General Information</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="date" class="form-label">Date</label>
                    <input type="date" id="date" name="date" class="form-control" required>
                </div>
                <div class="col-md-6">
                    <label for="ref-no" class="form-label">Reference Number</label>
                    <input type="text" id="ref-no" name="ref-no" class="form-control" placeholder="Enter reference number" required>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="ship-name" class="form-label">Name of the Ship or Sender</label>
                    <input type="text" id="ship-name" name="ship-name" class="form-control" placeholder="Enter name" required>
                </div>
                <div class="col-md-6">
                    <label for="address" class="form-label">Address</label>
                    <input type="text" id="address" name="address" class="form-control" placeholder="Enter address" required>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="tel-fax-email" class="form-label">Tel/Fax/E-mail</label>
                    <input type="text" id="tel-fax-email" name="tel-fax-email" class="form-control" placeholder="Enter contact details" required>
                </div>
                <div class="col-md-6">
                    <label for="port-name" class="form-label">Name of Port</label>
                    <input type="text" id="port-name" name="port-name" class="form-control" placeholder="Enter port name" required>
                </div>
            </div>

             <!-- Section: Name of Port -->
             <div class="section-title">NAME OF PORT</div>
             <div class="row mb-3">
                <div class="col-md-4">
                    <label for="ref-no" class="form-label">Location</label>
                    <input type="text" id="location-name-of-port" name="location" class="form-control" placeholder="Enter reference number" required>
                </div>
                 <div class="col-md-4">
                     <label for="ref-no" class="form-label">Latitude</label>
                     <input type="text" id="latitude" name="latitude" class="form-control" placeholder="Enter reference number" required>
                 </div>
                 <div class="col-md-4">
                    <label for="ref-no" class="form-label">Longitude</label>
                    <input type="text" id="longitude" name="longitude" class="form-control" placeholder="Enter reference number" required>
                </div>
             </div>

            <!-- Section: General Remarks -->
            <div class="section-title">General Remarks</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="principal-activities" class="form-label">Principal Activities and Trade</label>
                    <textarea id="principal-activities" name="principal-activities" class="form-control" rows="3" placeholder="Enter details" required></textarea>
                </div>
                <div class="col-md-6">
                    <label for="max-draught" class="form-label">Copy of Port handbook (if available) </label>
                    <input type="text" id="copyOfport" class="form-control" placeholder="Enter details" required>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="ships-tonnage" class="form-label">Number of Ships and Tonnage Handled Per Year</label>
                    <input type="text" id="ships-tonnage" name="ships-tonnage" class="form-control" placeholder="Enter details" required>
                </div>
                <div class="col-md-6">
                    <label for="max-draught" class="form-label">Maximum Size of Draught of Vessel Handled</label>
                    <input type="text" id="max-draught" name="max-draught" class="form-control" placeholder="Enter details" required>
                </div>
            </div>

            <!-- Section: Anchorages -->
            <div class="section-title">Anchorages</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="type-purpose" class="form-label">Type / Purpose</label>
                    <input type="text" id="type-purpose" name="type-purpose" class="form-control" placeholder="Enter type or purpose" required>
                </div>
                <div class="col-md-6">
                    <label for="min-depth" class="form-label">Minimum Depth at Anchorage</label>
                    <input type="text" id="min-depth" name="min-depth" class="form-control" placeholder="Enter depth" required>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="shelter-afforded" class="form-label">Shelter Afforded</label>
                    <input type="text" id="shelter-afforded" name="shelter-afforded" class="form-control" placeholder="Enter details" required>
                </div>
                <div class="col-md-6">
                    <label for="holding-ground" class="form-label">Holding Ground</label>
                    <input type="text" id="holding-ground" name="holding-ground" class="form-control" placeholder="Enter details" required>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="recomm-afforded" class="form-label">Recommended pilotage to the anchorage</label>
                    <input type="text" id="recommendedPilotage" name="shelter-afforded" class="form-control" placeholder="Enter details" required>
                </div>
            </div>

            <!-- Section: Pilotage -->
            <div class="section-title">Pilotage</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="authority-request" class="form-label">Authority for Request</label>
                    <input type="text" id="authority-request" name="authority-request" class="form-control" placeholder="Enter authority" required>
                </div>
                <div class="col-md-6">
                    <label for="embarkation-position" class="form-label">Embarkation Position</label>
                    <input type="text" id="embarkation-position" name="embarkation-position" class="form-control" placeholder="Enter position" required>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="regulations" class="form-label">Regulations</label>
                    <input type="text" id="regulations" name="regulations" class="form-control" rows="3" placeholder="Enter regulations" required></textarea>
                </div>
                <div class="col-md-6">
                    <label for="do-position" class="form-label">Documents to be provided </label>
                    <input type="text" id="do-position" name="embarkation-position" class="form-control" placeholder="Enter Details" required>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="rrg" class="form-label">Recommended pilotage to approach of Harbour and Berths</label>
                    <input type="text" id="rrg" name="regulations" class="form-control" rows="3" placeholder="Enter regulations" required></textarea>
                </div>
                <div class="col-md-6">
                    <label for="information-on-vtms" class="form-label">Information on VTMS</label>
                    <input type="text" id="information-on-vtms" name="information-on-vtms" class="form-control" placeholder="Enter position" required>
                </div>
            </div>

            <!-- Section: Directions -->
            <div class="section-title">Directions</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="entry-berthing-info" class="form-label">Entry and Berthing Information</label>
                    <input type="text" id="entry-berthing-info" name="entry-berthing-info" class="form-control" placeholder="Enter entry and berthing info" required>
                </div>
                <div class="col-md-6">
                    <label for="tides-height" class="form-label">Tides (Height)</label>
                    <input type="text" id="tides-height" name="tides-height" class="form-control" placeholder="Enter tide height" required>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="tidal-stream-info" class="form-label">Tidal Stream Information</label>
                    <input type="text" id="tidal-stream-info" name="tidal-stream-info" class="form-control" placeholder="Enter tidal stream info" required>
                </div>
                <div class="col-md-6">
                    <label for="wind-speed-direction" class="form-label">Wind Speed and Direction</label>
                    <input type="text" id="wind-speed-direction" name="wind-speed-direction" class="form-control" placeholder="Enter wind speed and direction" required>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="navigational-aids" class="form-label">Navigational Aids (Beacons / Buoys / Lights / Etc.)</label>
                    <input type="text" id="navigational-aids" name="navigational-aids" class="form-control" placeholder="Enter navigational aids" required>
                </div>
            </div>


                        <!-- Section: 6. POLLUTION CONTROL -->
            <div class="section-title">POLLUTION CONTROL</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="local-regulation" class="form-label">Local regulation in force (If Any)</label>
                    <input type="text" id="local-regulation" name="local-regulation" class="form-control" placeholder="Enter local regulation" required>
                </div>
            </div>

            <!-- Section: 7. TUGS -->
            <div class="section-title">TUGS</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="number-tugs-type" class="form-label">Number available / Tug type</label>
                    <input type="text" id="number-tugs-type" name="number-tugs-type" class="form-control" placeholder="Enter number available and tug type" required>
                </div>
                <div class="col-md-6">
                    <label for="max-hp-bollard" class="form-label">Maximum HP / Bollard pull</label>
                    <input type="text" id="max-hp-bollard" name="max-hp-bollard" class="form-control" placeholder="Enter maximum HP and bollard pull" required>
                </div>
            </div>

            <!-- Section: 7. TUGS (Continued) -->
            <div class="section-title"> TUGS (Continued)</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="requesting-authority" class="form-label">Requesting authority</label>
                    <input type="text" id="requesting-authority" name="requesting-authority" class="form-control" placeholder="Enter requesting authority" required>
                </div>
                <div class="col-md-6">
                    <label for="availability-communication" class="form-label">Availability timing / Communication</label>
                    <input type="text" id="availability-communication" name="availability-communication" class="form-control" placeholder="Enter availability timing and communication" required>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="hiring-charges-tugs" class="form-label">Hiring charges</label>
                    <input type="text" id="hiring-charges-tugs" name="hiring-charges-tugs" class="form-control" placeholder="Enter hiring charges" required>
                </div>
            </div>

            <!-- Section: 8. BERTHING AND WHARVES -->
            <div class="section-title">BERTHING AND WHARVES</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="type-number-berths" class="form-label">Type & Number of berths available</label>
                    <input type="text" id="type-number-berths" name="type-number-berths" class="form-control" placeholder="Enter type and number of berths" required>
                </div>
                <div class="col-md-6">
                    <label for="length-berths" class="form-label">Length</label>
                    <input type="text" id="length-berths" name="length-berths" class="form-control" placeholder="Enter length" required>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="depth-alongside" class="form-label">Depth alongside</label>
                    <input type="text" id="depth-alongside" name="depth-alongside" class="form-control" placeholder="Enter depth alongside" required>
                </div>
                <div class="col-md-6">
                    <label for="facilities-available" class="form-label">Facilities available</label>
                    <input type="text" id="facilities-available" name="facilities-available" class="form-control" placeholder="Enter facilities available" required>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="berth-request-procedure" class="form-label">Procedure for requesting berth & hiring charges</label>
                    <input type="text" id="berth-request-procedure" name="berth-request-procedure" class="form-control" placeholder="Enter procedure and hiring charges" required>
                </div>
            </div>

                        <!-- Section: 9. CARGO HANDLING -->
            <div class="section-title"> CARGO HANDLING</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="containers" class="form-label">Containers</label>
                    <input type="text" id="containers" name="containers" class="form-control" placeholder="Enter containers information" required>
                </div>
                <div class="col-md-6">
                    <label for="lighters-ro-ro" class="form-label">Lighters & Ro-Ro etc.</label>
                    <input type="text" id="lighters-ro-ro" name="lighters-ro-ro" class="form-control" placeholder="Enter lighters & Ro-Ro info" required>
                </div>
            </div>

            <!-- Section: 10. CRANES -->
            <div class="section-title">CRANES</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="cranes-lifting-capacity" class="form-label">Brief details of Max. lifting capacity, Height of boom at wharf level and Outreach</label>
                    <input type="text" id="cranes-lifting-capacity" name="cranes-lifting-capacity" class="form-control" placeholder="Enter lifting capacity and boom details" required>
                </div>
                <div class="col-md-6">
                    <label for="container-handling-facilities" class="form-label">Container handling facilities</label>
                    <input type="text" id="container-handling-facilities" name="container-handling-facilities" class="form-control" placeholder="Enter container handling facilities" required>
                </div>
            </div>

            <!-- Section: 11. BRIDGES -->
            <div class="section-title">BRIDGES</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="vertical-clearance" class="form-label">Vertical clearance</label>
                    <input type="text" id="vertical-clearance" name="vertical-clearance" class="form-control" placeholder="Enter vertical clearance" required>
                </div>
            </div>

            <!-- Section: 12. REPAIRS -->
            <div class="section-title">REPAIRS</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="hull-machinery-underwater" class="form-label">Hull machinery and underwater</label>
                    <input type="text" id="hull-machinery-underwater" name="hull-machinery-underwater" class="form-control" placeholder="Enter hull machinery and underwater details" required>
                </div>
                <div class="col-md-6">
                    <label for="ship-boat-yards" class="form-label">Ship and Boat yards</label>
                    <input type="text" id="ship-boat-yards" name="ship-boat-yards" class="form-control" placeholder="Enter ship and boat yards info" required>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="docking-slipway-facilities" class="form-label">Docking or Slipway facilities (Size/Dimensions of vessels handled)</label>
                    <input type="text" id="docking-slipway-facilities" name="docking-slipway-facilities" class="form-control" placeholder="Enter docking or slipway details" required>
                </div>
                <div class="col-md-6">
                    <label for="hards-ramps" class="form-label">Hards and Ramps</label>
                    <input type="text" id="hards-ramps" name="hards-ramps" class="form-control" placeholder="Enter hards and ramps details" required>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="divers-diving-assistance" class="form-label">Divers / Diving assistance</label>
                    <input type="text" id="divers-diving-assistance" name="divers-diving-assistance" class="form-control" placeholder="Enter divers / diving assistance details" required>
                </div>
            </div>

            <!-- Section: 13. SERVICES -->
            <div class="section-title"> SERVICES</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="radio-fax-phone-internet" class="form-label">Radio / FAX / Telephone / Internet etc.</label>
                    <input type="text" id="radio-fax-phone-internet" name="radio-fax-phone-internet" class="form-control" placeholder="Enter radio/fax/phone/internet details" required>
                </div>
                <div class="col-md-6">
                    <label for="medical" class="form-label">Medical</label>
                    <input type="text" id="medical" name="medical" class="form-control" placeholder="Enter medical service details" required>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="quarantine" class="form-label">Quarantine</label>
                    <input type="text" id="quarantine" name="quarantine" class="form-control" placeholder="Enter quarantine details" required>
                </div>
                <div class="col-md-6">
                    <label for="consul" class="form-label">Consul</label>
                    <input type="text" id="consul" name="consul" class="form-control" placeholder="Enter consul details" required>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="ship-chandlery-stevedores" class="form-label">Ship chandlery and Stevedores</label>
                    <input type="text" id="ship-chandlery-stevedores" name="ship-chandlery-stevedores" class="form-control" placeholder="Enter ship chandlery and stevedores details" required>
                </div>
                <div class="col-md-6">
                    <label for="compass-adjustment" class="form-label">Compass adjustment</label>
                    <textarea id="compass-adjustment" name="compass-adjustment" class="form-control" placeholder="Enter compass adjustment details" required></textarea>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="tank-cleaning" class="form-label">Tank cleaning</label>
                    <input type="text" id="tank-cleaning" name="tank-cleaning" class="form-control" placeholder="Enter tank cleaning details" required>
                </div>
                <div class="col-md-6">
                    <label for="hull-painting" class="form-label">Hull painting</label>
                    <input type="text" id="hull-painting" name="hull-painting" class="form-control" placeholder="Enter hull painting details" required>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="police-ambulance-firefighting" class="form-label">Police / Ambulance / Firefighting (Fixed and Mobile facilities)</label>
                    <input type="text" id="police-ambulance-firefighting" name="police-ambulance-firefighting" class="form-control" placeholder="Enter police, ambulance, and firefighting details" required>
                </div>
                <div class="col-md-6">
                    <label for="nav-warning-weather" class="form-label">Nav. Warning and Weather bulletin</label>
                    <input type="text" id="nav-warning-weather" name="nav-warning-weather" class="form-control" placeholder="Enter navigation warning and weather bulletin details" required>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="garbage-disposal" class="form-label">Garbage disposal / Waste oil disposal</label>
                    <input type="text" id="garbage-disposal" name="garbage-disposal" class="form-control" placeholder="Enter garbage/waste oil disposal details" required>
                </div>
                <div class="col-md-6">
                    <label for="helicopter-landing" class="form-label">Helicopter landing facilities</label>
                    <textarea id="helicopter-landing" name="helicopter-landing" class="form-control" placeholder="Enter helicopter landing facilities details" required></textarea>
                </div>
            </div>
            <!-- Section: 14. RESCUE & DISTRESS -->
            <div class="section-title">RESCUE & DISTRESS</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="salvage-lifeboat" class="form-label">Salvage, Lifeboat, Life guards, etc</label>
                    <input type="text" id="salvage-lifeboat" name="salvage-lifeboat" class="form-control" placeholder="Enter salvage, lifeboat, life guards details" required>
                </div>
            </div>

            <!-- Section: 15. SUPPLIES -->
            <div class="section-title">SUPPLIES</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="fuel-type-quantities" class="form-label">Fuel (Type, Quantities & Method of delivery)</label>
                    <input type="text" id="fuel-type-quantities" name="fuel-type-quantities" class="form-control" placeholder="Enter fuel type, quantities and delivery method" required>
                </div>
                <div class="col-md-6">
                    <label for="fresh-water-delivery" class="form-label">Fresh water (Method of delivery and Rate of supply)</label>
                    <input type="text" id="fresh-water-delivery" name="fresh-water-delivery" class="form-control" placeholder="Enter fresh water delivery method and rate" required>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="provisions" class="form-label">Provisions</label>
                    <input type="text" id="provisions" name="provisions" class="form-control" placeholder="Enter provisions details" required>
                </div>
                <div class="col-md-6">
                    <label for="chart-agents" class="form-label">Chart agents</label>
                    <input type="text" id="chart-agents" name="chart-agents" class="form-control" placeholder="Enter chart agents details" required>
                </div>
            </div>

            <!-- Section: 16. COMMUNICATIONS -->
            <div class="section-title">COMMUNICATIONS</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="road-rail-air-services" class="form-label">Road, Rail and Air services available</label>
                    <input type="text" id="road-rail-air-services" name="road-rail-air-services" class="form-control" placeholder="Enter available road, rail, and air services" required>
                </div>
                <div class="col-md-6">
                    <label for="nearest-airport" class="form-label">Nearest airport or airfield</label>
                    <input type="text" id="nearest-airport" name="nearest-airport" class="form-control" placeholder="Enter nearest airport or airfield" required>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="port-radio-info-service" class="form-label">Port Radio and Information Service (Frequencies and Operating Hours)</label>
                    <input type="text" id="port-radio-info-service" name="port-radio-info-service" class="form-control" placeholder="Enter frequencies and operating hours" required>
                </div>
            </div>

            <!-- Section: 17. PORT AUTHORITY -->
            <div class="section-title"> PORT AUTHORITY</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="port-authority-details" class="form-label">Designation, Address, Telephone, E-mail Address and Website</label>
                    <input type="text" id="port-authority-details" name="port-authority-details" class="form-control" placeholder="Enter port authority details" required>
                </div>
            </div>

            <!-- Section: 18. SECURITY -->
            <div class="section-title">SECURITY</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="port-security-isps" class="form-label">Security of ports / International Ship and Port Facility Security (ISPS) compliance</label>
                    <input type="text" id="port-security-isps" name="port-security-isps" class="form-control" placeholder="Enter port security and ISPS compliance details" required>
                </div>
                <div class="col-md-6">
                    <label for="custom-immigration-regulations" class="form-label">Custom and Immigration Regulations in force</label>
                    <input type="text" id="custom-immigration-regulations" name="custom-immigration-regulations" class="form-control" placeholder="Enter customs and immigration regulations" required>
                </div>
            </div>

            <!-- Section: 19. SMALL CRAFT FACILITIES -->
            <div class="section-title">SMALL CRAFT FACILITIES</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="small-craft-yachts" class="form-label">Information and facilities for small craft, yachts visiting the port</label>
                    <input type="text" id="small-craft-yachts" name="small-craft-yachts" class="form-control" placeholder="Enter information and facilities for small craft/yachts" required>
                </div>
                <div class="col-md-6">
                    <label for="yacht-clubs-berths" class="form-label">Yacht clubs, berths etc</label>
                    <input type="text" id="yacht-clubs-berths" name="yacht-clubs-berths" class="form-control" placeholder="Enter yacht clubs and berths details" required>
                </div>
            </div>

            <!-- Section: 20. SHORT LEAVE -->
            <div class="section-title">SHORT LEAVE</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="short-leave" class="form-label">Short leave details</label>
                    <input type="text" id="short-leave" name="short-leave" class="form-control" placeholder="Enter short leave details" required>
                </div>
            </div>

            <!-- Section: 21. CLUBS RECREATION -->
            <div class="section-title">CLUBS RECREATION</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="information-kiosk" class="form-label">Information Kiosk (Location)</label>
                    <input type="text" id="information-kiosk" name="information-kiosk" class="form-control" placeholder="Enter information kiosk location" required>
                </div>
                <div class="col-md-6">
                    <label for="foreign-exchange-banks" class="form-label">Foreign Exchange firms / Banks (Within / Near Port Area)</label>
                    <input type="text" id="foreign-exchange-banks" name="foreign-exchange-banks" class="form-control" placeholder="Enter foreign exchange firms/banks details" required>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="places-of-interest" class="form-label">Places of interest near port</label>
                    <input type="text" id="places-of-interest" name="places-of-interest" class="form-control" placeholder="Enter places of interest near port" required>
                </div>
            </div>

            <!-- Section: 22. VIEWS -->
            <div class="section-title"> VIEWS</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="photographs-duly-annotated" class="form-label">Photographs (Duly annotated) of the approaches, leading marks, the entrance to the harbour etc.</label>
                    <input type="file" id="photographs-duly-annotated" name="<portlet:namespace/>photographs-duly-annotated" class="form-control" accept=".pdf,.doc,.docx,.xls,.xlsx,.jpg,.jpeg,.png,.gif" required>
                </div>
            </div>

            <!-- Section: 23. ADDITIONAL DETAILS -->
            <div class="section-title">ADDITIONAL DETAILS</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="additional-details" class="form-label">Any other information considered to be useful for the mariners</label>
                    <textarea id="additional-details" name="additional-details" class="form-control" placeholder="Enter additional details" required></textarea>
                </div>
            </div>
            <div class="section-title">SIGNATURE OF THE OBSERVER / REPORTER / MASTER</div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="signature" class="form-label">Signature</label>
                    <input type="file" id="signature" name="<portlet:namespace/>signature" class="form-control" accept=".pdf,.doc,.docx,.xls,.xlsx,.jpg,.jpeg,.png,.gif" required>
                </div>
            </div>
            <div class="btn-outer-side">
                <button type="submit" class="btn" onClick='hydrographicNoteforPortData()'>Submit</button>
            </div>
        </form>
    </div>
<script>
 function hydrographicNoteforPortData(){
	date = $("#date").val();
	referenceNumber = $("#ref-no").val();
	nameOfShip = $("#ship-name").val();
	address = $("#address").val();
	telFaxEmail= $("#tel-fax-email").val();
	nameOfPort = $("#port-name").val();
	locationNameOfPort = $("#location-name-of-port").val();
	latitude=$("#latitude").val();
	longitude=$("#longitude").val();
	principalActivitiesAndTrade = $("#principal-activities").val();
	copyOfPort = $("#copyOfport").val();
	numberOfship = $("#ships-tonnage").val();
	maxSizeOfDraught = $("#max-draught").val();
	typePurpose  = $("#type-purpose").val();
	minimumDepthAtAnchorage = $("#min-depth").val();
	shelterAfforded = $("#shelter-afforded").val();
	holdingGround = $("#holding-ground").val();
	recommendedPilotage = $("#recommendedPilotage").val();
	authorityForRequest = $("#authority-request").val();
	embarkationPosition= $("#embarkation-position").val();
	regulations= $("#regulations").val();
	documentToBeProvided= $("#do-position").val();
	recommendedPilotagApproache= $("#rrg").val();
	informationOnVtms= $("#information-on-vtms").val();
	entryAndBerthing= $("#entry-berthing-info").val();
	tides= $("#tides-height").val();
	tidalStream= $("#tidal-stream-info").val();
	windSpeed= $("#wind-speed-direction").val();
	navigationalAids= $("#navigational-aids").val();
	localRegulation = $("#local-regulation").val();
	numberAvailable= $("#number-tugs-type").val();
	maximumHp= $("#max-hp-bollard").val();
	requestingAuthority= $("#requesting-authority").val();
	availabilityTiming= $("#availability-communication").val();
	hiringCharges= $("#hiring-charges-tugs").val();
	typeAndNumberOfBerths= $("#type-number-berths").val();
	length= $("#length-berths").val();
	depthAlongside= $("#depth-alongside").val();
	facilitiesAvailable= $("#facilities-available").val();
	procedureForRequesting= $("#berth-request-procedure").val(); 
	containers= $("#containers").val(); 
	lightersAndRoRo= $("#lighters-ro-ro").val(); 
	briefDetailsOfMax= $("#cranes-lifting-capacity").val(); 
	containerHandling= $("#container-handling-facilities").val(); 
	verticalClearance= $("#vertical-clearance").val(); 
	hullMachinery= $("#hull-machinery-underwater").val(); 
	shipAndBoat= $("#ship-boat-yards").val(); 
	dockingOrSlipway= $("#docking-slipway-facilities").val(); 
	hardsAndRamps= $("#hards-ramps").val(); 
	diversDivingAssistance= $("#divers-diving-assistance").val(); 
	radioFaxTelephone = $("#radio-fax-phone-internet").val(); 
	medical= $("#medical").val(); 
	quarantine= $("#quarantine").val(); 
	consul= $("#consul").val(); 
	shipChandlery= $("#ship-chandlery-stevedores").val(); 
	compassAdjustment= $("#compass-adjustment").val();
	tankCleaning= $("#tank-cleaning").val();
	hullPainting= $("#hull-painting").val();
	policeAmbulance = $("#police-ambulance-firefighting").val();
	navWarning = $("#nav-warning-weather").val();
	garbageDisposal = $("#garbage-disposal").val();
	helicopterLanding = $("#helicopter-landing").val();
	salvageLifeboat= $("#salvage-lifeboat").val();
	fuel = $("#fuel-type-quantities").val();
	freshWater  = $("#fresh-water-delivery").val();
	provisions = $("#provisions").val();
 	chartAgents = $("#chart-agents").val();
 	roadRailAndAirServices = $("#road-rail-air-services").val();
 	nearestAirport = $("#nearest-airport").val();
 	portRadioAndInformation = $("#port-radio-info-service").val();
 	designationAddress = $("#port-authority-details").val();
 	securityOfPorts = $("#port-security-isps").val();
 	customAndImmigration = $("#custom-immigration-regulations").val();
 	informationAndFacilities = $("#small-craft-yachts").val();
 	yachtClubs = $("#yacht-clubs-berths").val();
 	shortLeaveDetails = $("#short-leave").val();
 	informationKiosk = $("#information-kiosk").val();
 	foreignExchangeFirms  = $("#foreign-exchange-banks").val();
 	placesOfInterest  = $("#places-of-interest").val();
 	anyOtherInformation  = $("#additional-details").val();
	$.ajax({
		type : "POST",
		url : "${hydrographicNoteforPortDataUrl}",
		data : {
			"<portlet:namespace/>date" : date,
			"<portlet:namespace/>referenceNumber" : referenceNumber,
			"<portlet:namespace/>nameOfShip" : nameOfShip,
			"<portlet:namespace/>address" : address,
			"<portlet:namespace/>telFaxEmail" : telFaxEmail,
			"<portlet:namespace/>nameOfPort" : nameOfPort,
			"<portlet:namespace/>locationNameOfPort" : locationNameOfPort,
			"<portlet:namespace/>latitude" : latitude,
			"<portlet:namespace/>longitude" : longitude,
			"<portlet:namespace/>principalActivitiesAndTrade" : principalActivitiesAndTrade,
			"<portlet:namespace/>copyOfPort" : copyOfPort,
			"<portlet:namespace/>numberOfship" : numberOfship,
			"<portlet:namespace/>maxSizeOfDraught" : maxSizeOfDraught,
			"<portlet:namespace/>typePurpose" : typePurpose,
			"<portlet:namespace/>minimumDepthAtAnchorage" : minimumDepthAtAnchorage,
			"<portlet:namespace/>shelterAfforded" : shelterAfforded,
			"<portlet:namespace/>holdingGround" : holdingGround,
			"<portlet:namespace/>recommendedPilotage" : recommendedPilotage,
			"<portlet:namespace/>authorityForRequest" : authorityForRequest,
			"<portlet:namespace/>embarkationPosition" : embarkationPosition,
			"<portlet:namespace/>regulations" : regulations,
			"<portlet:namespace/>documentToBeProvided" : documentToBeProvided,
			"<portlet:namespace/>recommendedPilotagApproache" : recommendedPilotagApproache,
			"<portlet:namespace/>informationOnVtms" : informationOnVtms,
			"<portlet:namespace/>entryAndBerthing" : entryAndBerthing,
			"<portlet:namespace/>tides" : tides,
			"<portlet:namespace/>tidalStream" : tidalStream,
			"<portlet:namespace/>windSpeed" : windSpeed,
			"<portlet:namespace/>navigationalAids" : navigationalAids,
			"<portlet:namespace/>localRegulation" : localRegulation,
			"<portlet:namespace/>numberAvailable" : numberAvailable,
			"<portlet:namespace/>maximumHp" : maximumHp,
			"<portlet:namespace/>requestingAuthority" : requestingAuthority,
			"<portlet:namespace/>availabilityTiming" : availabilityTiming,
			"<portlet:namespace/>hiringCharges" : hiringCharges,
			"<portlet:namespace/>typeAndNumberOfBerths" : typeAndNumberOfBerths,
			"<portlet:namespace/>length" : length,
			"<portlet:namespace/>depthAlongside" : depthAlongside,
			"<portlet:namespace/>facilitiesAvailable" : facilitiesAvailable,
			"<portlet:namespace/>procedureForRequesting" : procedureForRequesting,
			"<portlet:namespace/>containers" : containers,
			"<portlet:namespace/>lightersAndRoRo" : lightersAndRoRo,
			"<portlet:namespace/>briefDetailsOfMax" : briefDetailsOfMax,
			"<portlet:namespace/>containerHandling" : containerHandling,
			"<portlet:namespace/>verticalClearance" : verticalClearance,
			"<portlet:namespace/>hullMachinery" : hullMachinery,
			"<portlet:namespace/>shipAndBoat" :shipAndBoat,
			"<portlet:namespace/>dockingOrSlipway" : dockingOrSlipway,
			"<portlet:namespace/>hardsAndRamps" : hardsAndRamps,
			"<portlet:namespace/>diversDivingAssistance" : diversDivingAssistance,
			"<portlet:namespace/>radioFaxTelephone" : radioFaxTelephone,
			"<portlet:namespace/>medical" : medical,
			"<portlet:namespace/>quarantine" : quarantine,
			"<portlet:namespace/>consul" : consul,
			"<portlet:namespace/>shipChandlery" : shipChandlery,
			"<portlet:namespace/>compassAdjustment" : compassAdjustment,
			"<portlet:namespace/>tankCleaning" : tankCleaning,
			"<portlet:namespace/>hullPainting" : hullPainting,
			"<portlet:namespace/>policeAmbulance" : policeAmbulance,
			"<portlet:namespace/>navWarning" : navWarning,
			"<portlet:namespace/>garbageDisposal" : garbageDisposal,
			"<portlet:namespace/>helicopterLanding" : helicopterLanding,
			"<portlet:namespace/>salvageLifeboat" : salvageLifeboat,
			"<portlet:namespace/>fuel" : fuel,
			"<portlet:namespace/>freshWater" : freshWater,
			"<portlet:namespace/>provisions" : provisions,
			"<portlet:namespace/>chartAgents" : chartAgents,
			"<portlet:namespace/>roadRailAndAirServices" : roadRailAndAirServices,
			"<portlet:namespace/>nearestAirport": nearestAirport,
			"<portlet:namespace/>portRadioAndInformation" : portRadioAndInformation,
			"<portlet:namespace/>designationAddress" : designationAddress,
			"<portlet:namespace/>securityOfPorts" : securityOfPorts,
			"<portlet:namespace/>customAndImmigration" : customAndImmigration,
			"<portlet:namespace/>informationAndFacilities" : informationAndFacilities,
			"<portlet:namespace/>yachtClubs" : yachtClubs,
			"<portlet:namespace/>shortLeaveDetails" : shortLeaveDetails,
			"<portlet:namespace/>informationKiosk" : informationKiosk,
			"<portlet:namespace/>foreignExchangeFirms" : foreignExchangeFirms,
			"<portlet:namespace/>placesOfInterest" : placesOfInterest,
			"<portlet:namespace/>anyOtherInformation" : anyOtherInformation,
		},
		 async: false,
		success : function(data) {
		debugger;
	   var result = data.APP_DATA;
       var hydrographicNoteForPortId = result["primaryKey"];
       uplaodDocumentInHydrographicNotes('photographs-duly-annotated','Hydrographic Notes Photographs Duly',hydrographicNoteForPortId);
       uplaodDocumentInHydrographicNotes('signature','Hydrographic Notes Signature',hydrographicNoteForPortId);
	   window.location.reload();
		},
	});
}
</script>