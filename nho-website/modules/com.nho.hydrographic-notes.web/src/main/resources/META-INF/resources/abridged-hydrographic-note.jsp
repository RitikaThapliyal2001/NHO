<portlet:resourceURL var ="abridgedHydrographicNoteDataUrl" id="/abridged/hydrographic/Note/Data"></portlet:resourceURL>
    <style>
        .hydrographic-form-container {
            max-width: 1366px;
            margin: 2rem auto;
            padding: 2rem;
            background-color: #f8f9fa;
            border: 1px solid #ddd;
            border-radius: 8px;
            box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
        }

        .hydrographic-form h1 {
            font-size: 1.8rem;
            color: #002E72;
            text-align: center;
        }
        .hydrographic-form p{
         font-size: 15px;
         font-weight: 500;
         color: #002E72;
         text-align: center;
         margin-bottom: 20px;
        }

        .hydrographic-form .form-label {
            font-weight: 500;
        }

        .hydrographic-form .btn {
            background-color: #002E72;
            color: #fff;
            border: none;
            padding: 10px 25px;
            font-size: 15px;
            border-radius: 10px;
            cursor: pointer;
        }
        .hydrographic-form .btn-outer-side{
            display: flex;
            justify-content: center;
            align-items: center;
            padding-top: 25px;
        }

        .hydrographic-form .btn:hover {
            background-color: #0045a4;
        }
    </style>
    <div class="container hydrographic-form-container hide" id="abridgedHydrographicFormContainer">
        <form class="hydrographic-form" method="post">
            <h1>Abridged Hydrographic Note</h1>
            <p>(For Reporting Navigational Dangers/ Changes observed at Sea by Mariners)</p>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="general-locality" class="form-label">General Locality</label>
                    <input type="text" id="general-locality" name="general-locality" class="form-control" placeholder="Enter general locality" required>
                </div>
                <div class="col-md-6">
                    <label for="chart-affected" class="form-label">Chart Affected</label>
                    <input type="text" id="chart-affected" name="chart-affected" class="form-control" placeholder="Enter chart details" required>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="edition-num" class="form-label">Edition no </label>
                    <input type="text" id="edition-num" name="edition-num" class="form-control" placeholder="Enter Edition Number" required>
                </div>
                <div class="col-md-6">
                    <label for="enc-affected" class="form-label">ENC Affected</label>
                    <input type="text" id="enc-affected" name="enc-affected" class="form-control" placeholder="Enter ENC details" required>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="luh" class="form-label">Latest update held:</label>
                    <input type="luh" id="latest-update-held" name="latest-update-held" class="form-control" required>
                </div>
                <div class="col-md-6">
                    <label for="date-time" class="form-label">Date/Time of Observation</label>
                    <input type="datetime-local" id="date-time-in-abridged" name="date-time-in-abridged" class="form-control" required>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-12">
                    <label for="details" class="form-label">Details of Changes / Dangers Observed</label>
                    <textarea id="details-in-abridged" name="details-in-abridged" class="form-control" rows="4" placeholder="Describe changes or dangers observed" required></textarea>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-4">
                    <label for="latitude" class="form-label">Position of Danger / Changes Reported above Latitude</label>
                    <input type="text" id="latitude" name="latitude" class="form-control" placeholder="Enter latitude" required>
                </div>
                <div class="col-md-4">
                    <label for="longitude" class="form-label">Position of Danger / Changes Reported above Longitude</label>
                    <input type="text" id="longitude" name="longitude" class="form-control" placeholder="Enter longitude" required>
                </div>
                <div class="col-md-4">
                    <label for="datum" class="form-label">Datum (Specify WGS 84/Everest/ Local):</label>
                    <input type="text" id="datum" name="datum" class="form-control" placeholder="Enter datum details" required>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="upload-doc" class="form-label">Accompanying plots/photographs (if any)</label>
                    <input type="file" id="upload-doc" name="<portlet:namespace/>upload-doc" class="form-control" accept=".pdf,.doc,.docx,.xls,.xlsx,.jpg,.jpeg,.png,.gif" required>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="name-ship" class="form-label">Name and Address of Sender/Ship</label>
                    <textarea id="name-ship" name="name-ship" class="form-control" rows="3" placeholder="Enter name and address" required></textarea>
                </div>
                <div class="col-md-6">
                    <label for="phone" class="form-label">Fax No</label>
                    <input type="fax" id="fax" name="fax" class="form-control" placeholder="Enter Fax">
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="email" class="form-label">E-mail</label>
                    <input type="email" id="email" name="email" class="form-control" placeholder="Enter email address" required>
                </div>
                <div class="col-md-6">
                    <label for="phone" class="form-label">Phone Number</label>
                    <input type="tel" id="phone" name="phone" class="form-control" placeholder="Enter phone number">
                </div>
            </div>
            <div class="btn-outer-side">
                <button type="submit" class="btn" onClick='abridgedHydrographicNoteData();'>Submit</button>
            </div>
        </form>
    </div>
<script>
function abridgedHydrographicNoteData(){
	generalLocality = $("#general-locality").val();
	chartAffected = $("#chart-affected").val();
	editionNumber = $("#edition-num").val();
	encAffected = $("#enc-affected").val();
	latestUpdateHeld = $("#latest-update-held").val();
	dateTimeOfObservation = $("#date-time-in-abridged").val();
	detailsOfChanges = $("#details-in-abridged").val();
	positionOfDangerLatitude = $("#latitude").val();
	positionOfDangerLongitude = $("#longitude").val();
	datum  = $("#datum").val();
	nameAndAddress = $("#name-ship").val();
	faxNum = $("#fax").val();
	email = $("#email").val();
	phoneNumber = $("#phone").val();
	$.ajax({
		type : "POST",
		url : "${abridgedHydrographicNoteDataUrl}",
		data : {
			"<portlet:namespace/>generalLocality" : generalLocality,
			"<portlet:namespace/>chartAffected" : chartAffected,
			"<portlet:namespace/>editionNumber" : editionNumber,
			"<portlet:namespace/>encAffected" : encAffected,
			"<portlet:namespace/>latestUpdateHeld" : latestUpdateHeld,
			"<portlet:namespace/>dateTimeOfObservation" : dateTimeOfObservation,
			"<portlet:namespace/>detailsOfChanges" : detailsOfChanges,
			"<portlet:namespace/>positionOfDangerLatitude" : positionOfDangerLatitude,
			"<portlet:namespace/>positionOfDangerLongitude" : positionOfDangerLongitude,
			"<portlet:namespace/>datum" : datum,
			"<portlet:namespace/>nameAndAddress" : nameAndAddress,
			"<portlet:namespace/>faxNum" : faxNum,
			"<portlet:namespace/>email" : email,
			"<portlet:namespace/>phoneNumber" : phoneNumber,
		},
		success : function(data) {
			   var result = data.APP_DATA;
		       var abridgedHydrographicNoteId = result["primaryKey"];
		       uplaodDocumentInHydrographicNotes('upload-doc','Accompanying plots',abridgedHydrographicNoteId);
		},
	});
}
</script>