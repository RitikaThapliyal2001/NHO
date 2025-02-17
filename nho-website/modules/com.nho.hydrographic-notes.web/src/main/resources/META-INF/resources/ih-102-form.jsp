<portlet:resourceURL var ="hydrographicNoteIhDataUrl" id="/hydrographic/Note/Ih/Data"></portlet:resourceURL>
    <style>
        .ih102-form-container {
            max-width: 1366px;
            margin: 2rem auto;
            padding: 2rem;
            background-color: #f8f9fa;
            border: 1px solid #ddd;
            border-radius: 8px;
            box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
        }

        .ih102-form-container h1 {
            font-size: 1.8rem;
            color: #002E72;
            text-align: center;
            margin-bottom: 1rem;
        }

        .ih102-form-container p {
            font-size: 15px;
            font-weight: 500;
            color: #002E72;
            text-align: center;
            margin-bottom: 2rem;
        }

        .ih102-form-container .btn {
            background-color: #002E72;
            color: #fff;
            border: none;
            padding: 10px 25px;
            font-size: 15px;
            border-radius: 10px;
            cursor: pointer;
            transition: background-color 0.3s ease;
        }

        .ih102-form-container .btn:hover {
            background-color: #004099;
        }

        .ih102-form-container .form-control::placeholder {
            color: #6c757d;
        }

        .ih102-form-container .form-check-label {
            margin-left: 0.5rem;
        }
        .ih102-form-container .form-label {
            font-weight: 500;
        }
    </style>
    <div class="container ih102-form-container hide">
        <form method="post">
            <h1>HYDROGRAPHIC NOTE IH.102</h1>
            <p>For Forwarding Information for Indian Charts, ENCs and Publications and Reporting of ENC Related Issues</p>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="date" class="form-label">Date</label>
                    <input type="date" id="date" class="form-control" placeholder="Select date">
                </div>
                <div class="col-md-6">
                    <label for="refNumber" class="form-label">Ref. Number</label>
                    <input type="text" id="refNumber" class="form-control" placeholder="Enter reference number">
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="shipName" class="form-label">Name of the Ship or Sender</label>
                    <input type="text" id="shipName" class="form-control" placeholder="Enter ship or sender name">
                </div>
                <div class="col-md-6">
                    <label for="address" class="form-label">Address</label>
                    <textarea id="address" class="form-control" rows="3" placeholder="Enter address"></textarea>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="tel" class="form-label">Tel/FAX/E-mail address  </label>
                    <input type="text" id="tel" class="form-control" placeholder="Enter telephone number">
                </div>
            </div>

            <div class="row mb-3">
              <div class="col-md-6">
                    <label for="date-time" class="form-label">Date/Time of Observation</label>
                    <input type="datetime-local" id="date-time-in-ih" name="date-time-in-ih" class="form-control" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label">Object of Changes Observed</label>
                    <div class="form-check">
                        <input type="checkbox" id="bathymetry" class="form-check-input" value="Bathymetry" name="objectOfChanges">
                        <label for="bathymetry" class="form-check-label">Bathymetry</label>
                    </div>
                    <div class="form-check">
                        <input type="checkbox" id="navDangers" class="form-check-input" value="Nav. Dangers"  name="objectOfChanges">
                        <label for="navDangers" class="form-check-label">Nav. Dangers</label>
                    </div>
                    <div class="form-check">
                        <input type="checkbox" id="navAids" class="form-check-input" value="Nav. Aids" name="objectOfChanges">
                        <label for="navAids" class="form-check-label">Nav. Aids</label>
                    </div>
                    <div class="form-check">
                        <input type="checkbox" id="designatedAreas" class="form-check-input" value="Designated Areas" name="objectOfChanges">
                        <label for="designatedAreas" class="form-check-label">Designated Areas</label>
                    </div>
                    <div class="form-check">
                        <input type="checkbox" id="others" class="form-check-input" value="Others" name="objectOfChanges">
                        <label for="others" class="form-check-label">Others</label>
                    </div>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="latitude" class="form-label">
                        Geographical Position Latitude</label>
                    <input type="text" id="latitudeInIh" class="form-control" placeholder="Enter latitude">
                </div>
                <div class="col-md-6">
                    <label for="longitude" class="form-label">Geographical Position Longitude</label>
                    <input type="text" id="longitudeInIh" class="form-control" placeholder="Enter longitude">
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="positionMethod" class="form-label">Position Method</label>
                    <div class="form-check">
                        <input type="checkbox" id="dgps" value="DGPS" class="form-check-input" name="positionMethod">
                        <label for="dgps" class="form-check-label">DGPS</label>
                    </div>
                    <div class="form-check">
                        <input type="checkbox" id="gps" class="form-check-input" value="GPS" name="positionMethod">
                        <label for="gps" class="form-check-label">GPS</label>
                    </div>
                    <div class="form-check">
                        <input type="checkbox" id="radar" class="form-check-input" value="Radar" name="positionMethod">
                        <label for="radar" class="form-check-label">Radar</label>
                    </div>
                    <div class="form-check">
                        <input type="checkbox" id="positionOthers" class="form-check-input" value="Others" name="positionMethod">
                        <label for="positionOthers" class="form-check-label">Others</label>
                    </div>
                </div>
                <div class="col-md-6">
                    <label for="datumUsed" class="form-label">Datum Used</label>
                    <div class="form-check">
                        <input type="checkbox" id="wgs84" class="form-check-input" value="WGS84" name="datumUsed">
                        <label for="wgs84" class="form-check-label">WGS84</label>
                    </div>
                    <div class="form-check">
                        <input type="checkbox" id="everest" class="form-check-input" value="Everest" name="datumUsed">
                        <label for="everest" class="form-check-label">Everest</label>
                    </div>
                    <div class="form-check">
                        <input type="checkbox" id="datumOthers" class="form-check-input" value="Others" name="datumUsed">
                        <label for="datumOthers" class="form-check-label">Others</label>
                    </div>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="chartsAffected" class="form-label">Charts Affected</label>
                    <input type="text" id="chartsAffected" class="form-control" placeholder="Enter affected charts">
                </div>
                <div class="col-md-6">
                    <label for="encAffected" class="form-label">ENCs Affected</label>
                    <input type="text" id="encAffected" class="form-control" placeholder="Enter affected ENCs">
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="latestNotices" class="form-label">Latest Edition of Indian Notices to Mariners Held</label>
                    <input type="text" id="latestNotices" class="form-control" placeholder="Enter latest edition details">
                </div>
                <div class="col-md-6">
                    <label for="tracingPlot" class="form-label">Tracing/Plot/Photograph if enclosed</label>
                    <input type="text" id="tracingPlot" class="form-control" placeholder="Enter details of tracing/plot/photograph">
                </div>
            </div>
            
            <div class="row mb-3">
               <!--  <div class="col-md-6">
                    <label for="encsAffected" class="form-label">ENCs Affected</label>
                    <input type="text" id="encsAffected" class="form-control" placeholder="Enter affected ENCs">
                </div> -->
                <div class="col-md-6">
                    <label for="latestUpdate" class="form-label">Latest Update Disk Held</label>
                    <input type="text" id="latestUpdate" class="form-control" placeholder="Enter latest update details">
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="publicationAffected" class="form-label">Publication Affected Edition</label>
                    <input type="text" id="publicationAffected" class="form-control" placeholder="Enter affected publication edition">
                </div>
                <div class="col-md-6">
                    <label for="pageOrLightNo" class="form-label">Page No./Light No. etc</label>
                    <input type="text" id="pageOrLightNo" class="form-control" placeholder="Enter page or light number">
                </div>
            </div>
            
            

            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="publicationsAffected" class="form-label">Publication Affected</label>
                    <input type="text" id="publicationsAffected" class="form-control" placeholder="Enter affected publications">
                </div>
                <div class="col-md-6">
                    <label for="documentsAttached" class="form-label">Details of Documents/Photos attached</label>
                    <textarea id="documentsAttached" class="form-control" rows="3" placeholder="Enter details of attachments"></textarea>
                </div>
            </div>
            <div class="row mb-3">
            <div class="col-md-6">
                <label for="details" class="form-label">Details</label>
                <textarea id="details" class="form-control" rows="5" placeholder="Enter detailed information"></textarea>
            </div>

            <div class="col-md-6">
                <label for="limitations" class="form-label">Limitations if any in Reporting the Changes Above</label>
                <textarea id="limitations" class="form-control" rows="3" placeholder="Enter limitations"></textarea>
            </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="signature-of-master" class="form-label">Signature of the Master/Reporter/Observer</label>
                    <input type="file" id="signature-of-master" name="<portlet:namespace/>signature-of-master" class="form-control" accept=".pdf,.doc,.docx,.xls,.xlsx,.jpg,.jpeg,.png,.gif" required>
                </div>
            </div>

            <div class="text-center">
                <button type="submit" class="btn" onClick='hydrographicNoteIhData();'>Submit</button>
            </div>
        </form>
    </div>
<script>
function hydrographicNoteIhData(){
	date = $("#date").val();
	refNumber = $("#refNumber").val();
	nameOfShip = $("#shipName").val();
	address = $("#address").val();
	telFaxEmailAddress = $("#tel").val();
	observationDataAndTime = $("#date-time-in-ih").val();
	var objectOfChanges= new Array();
	$("input:checkbox[name=objectOfChanges]:checked").each(function(){
		objectOfChanges.push($(this).val());
	});
	var objectOfChangesObserved = objectOfChanges.toString();
	geographicalPositionLatitude=$("#latitudeInIh").val();
	geographicalPositionLongitude = $("#longitudeInIh").val();
	var positionMethodData= new Array();
	$("input:checkbox[name=positionMethod]:checked").each(function(){
		positionMethodData.push($(this).val());
	});
	var positionMethod = positionMethodData.toString();
	var datumUsedData= new Array();
	$("input:checkbox[name=datumUsed]:checked").each(function(){
		datumUsedData.push($(this).val());
	});
	var datumUsed = datumUsedData.toString();
	chartsAffected = $("#chartsAffected").val();
	encsAffected = $("#encAffected").val();
	latestEditionOfIndian  = $("#latestNotices").val();
	tracingPlotPhotograph = $("#tracingPlot").val();
	latestUpdateDiskHeld = $("#latestUpdate").val();
	publicationAffectedEdition = $("#publicationAffected").val();
	pageNum = $("#pageOrLightNo").val();
	publicationAffected = $("#publicationsAffected").val();
	detailsOfDocuments= $("#documentsAttached").val();
	details= $("#details").val();
	limitationsReporting= $("#limitations").val();
	$.ajax({
		type : "POST",
		url : "${hydrographicNoteIhDataUrl}",
		data : {
			"<portlet:namespace/>date" : date,
			"<portlet:namespace/>refNumber" : refNumber,
			"<portlet:namespace/>nameOfShip" : nameOfShip,
			"<portlet:namespace/>address" : address,
			"<portlet:namespace/>telFaxEmailAddress" : telFaxEmailAddress,
			"<portlet:namespace/>observationDataAndTime" : observationDataAndTime,
			"<portlet:namespace/>objectOfChangesObserved" : objectOfChangesObserved,
			"<portlet:namespace/>geographicalPositionLatitude" : geographicalPositionLatitude,
			"<portlet:namespace/>geographicalPositionLongitude" : geographicalPositionLongitude,
			"<portlet:namespace/>positionMethod" : positionMethod,
			"<portlet:namespace/>datumUsed" : datumUsed,
			"<portlet:namespace/>chartsAffected" : chartsAffected,
			"<portlet:namespace/>encsAffected" : encsAffected,
			"<portlet:namespace/>latestEditionOfIndian" : latestEditionOfIndian,
			"<portlet:namespace/>tracingPlotPhotograph" : tracingPlotPhotograph,
			"<portlet:namespace/>latestUpdateDiskHeld" : latestUpdateDiskHeld,
			"<portlet:namespace/>publicationAffectedEdition" : publicationAffectedEdition,
			"<portlet:namespace/>pageNum" : pageNum,
			"<portlet:namespace/>publicationAffected" : publicationAffected,
			"<portlet:namespace/>detailsOfDocuments" : detailsOfDocuments,
			"<portlet:namespace/>details" : details,
			"<portlet:namespace/>limitationsReporting" : limitationsReporting,
		},
		async: false,
		success : function(data) {
		   var result = data.APP_DATA;
	       var hydrographicNoteIhId = result["primaryKey"];
	       uplaodDocumentInHydrographicNotes('signature-of-master','Hydro Ih Signature of master',hydrographicNoteIhId);
		   window.location.reload();
		},
	});
}
</script>