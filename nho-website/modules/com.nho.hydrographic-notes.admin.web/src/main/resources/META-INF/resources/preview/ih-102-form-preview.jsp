<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/portlet_2_0" prefix="portlet" %>

<style>
/* Modal Overlay */
.ih102-modal-overlay {
    display: none;
    position: fixed;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    background: rgba(0, 0, 0, 0.5);
    justify-content: center;
    align-items: center;
    z-index: 1000;
}

/* Modal Box */
.ih102-modal {
    background: #ffffff;
    border-radius: 10px;
    box-shadow: 0px 5px 15px rgba(0, 0, 0, 0.3);
    width: 90%;
    max-width: 750px;
    max-height: 85vh;
    overflow-y: auto;
    position: relative;
}

/* Header */
.ih102-modal-header {
    background: #003366;
    color: white;
    padding: 18px 22px;
    border-top-left-radius: 10px;
    border-top-right-radius: 10px;
    display: flex;
    justify-content: space-between;
    align-items: center;
}

.ih102-modal-header h5 {
    margin: 0;
    font-size: 18px;
    font-weight: bold;
}

.ih102-close-btn {
    background: none;
    border: none;
    color: white;
    font-size: 22px;
    cursor: pointer;
}

.ih102-close-btn:hover {
    opacity: 0.7;
}

/* Body */
.ih102-modal-body {
    padding: 20px;
    background: #f7f7f7;
}

/* Preview Items */
.ih102-preview-item {
    background: #ffffff;
    padding: 12px;
    border-radius: 6px;
    margin-bottom: 10px;
    box-shadow: 0px 2px 4px rgba(0, 0, 0, 0.1);
}

.ih102-preview-item label {
    font-weight: bold;
    color: #003366;
    font-size: 14px;
    text-transform: uppercase;
}

.ih102-preview-item span, 
.ih102-preview-item p {
    font-size: 15px;
    color: #333;
    font-weight: 500;
    background: #eef2f6;
    padding: 8px 10px;
    border-radius: 5px;
    display: block;
}

/* Footer */
.ih102-modal-footer {
    background: #eeeeee;
    padding: 16px;
    border-bottom-left-radius: 10px;
    border-bottom-right-radius: 10px;
    text-align: right;
}

.ih102-modal-footer button {
    background: #003366;
    color: white;
    border: none;
    padding: 10px 16px;
    border-radius: 5px;
    font-size: 14px;
    font-weight: bold;
    cursor: pointer;
    transition: background 0.3s ease;
}

.ih102-modal-footer button:hover {
    background: #002244;
}
/* Custom Scrollbar for the modal */
.ih102-modal-body {
    max-height: 60vh; /* Ensures the modal body doesn't expand too much */
    overflow-y: auto; /* Enables vertical scrolling */
    padding-right: 10px; /* Prevents content shift when scrollbar appears */
}

/* Customizing scrollbar only inside the modal */
.ih102-modal-body::-webkit-scrollbar {
    width: 6px; /* Thin scrollbar */
}

.ih102-modal-body::-webkit-scrollbar-track {
    background: #f1f1f1; /* Light gray background */
    border-radius: 6px;
}

.ih102-modal-body::-webkit-scrollbar-thumb {
    background: #888; /* Darker gray for scrollbar handle */
    border-radius: 6px;
}

.ih102-modal-body::-webkit-scrollbar-thumb:hover {
    background: #555; /* Slightly darker on hover */
}

</style>

<!-- Modal -->
<div id="ih102PreviewModal" class="ih102-modal-overlay">
    <div class="ih102-modal">
        <div class="ih102-modal-header">
            <h5>IH 102 Form Preview</h5>
            <button class="ih102-close-btn" onclick="closeModal()">&times;</button>
        </div>
        <div class="ih102-modal-body">
            <div class="container-fluid">
                <div class="row">
                    <div class="col-md-6">
                        <div class="ih102-preview-item"><label>Date:</label><span id="date"></span></div>
                        <div class="ih102-preview-item"><label>Ref. Number:</label><span id="refNumber"></span></div>
                        <div class="ih102-preview-item"><label>Ship/Sender Name:</label><span id="shipName"></span></div>
                        <div class="ih102-preview-item"><label>Address:</label><span id="address"></span></div>
                        <div class="ih102-preview-item"><label>Tel/Fax/Email:</label><span id="tel"></span></div>
                        <div class="ih102-preview-item"><label>Observation Date & Time:</label><span id="date-time"></span></div>
                        <div class="ih102-preview-item"><label>Object of Changes:</label><span id="objectOfChanges"></span></div>
                    </div>
                    <div class="col-md-6">
                        <div class="ih102-preview-item"><label>Latitude:</label><span id="latitude"></span></div>
                        <div class="ih102-preview-item"><label>Longitude:</label><span id="longitude"></span></div>
                        <div class="ih102-preview-item"><label>Position Method:</label><span id="positionMethod"></span></div>
                        <div class="ih102-preview-item"><label>Datum Used:</label><span id="datumUsed"></span></div>
                        <div class="ih102-preview-item"><label>Charts Affected:</label><span id="chartsAffected"></span></div>
                        <div class="ih102-preview-item"><label>ENCs Affected:</label><span id="encAffected"></span></div>
                    </div>
                </div>
                <div class="ih102-preview-item"><label>Details:</label><p id="details"></p></div>
            </div>
        </div>
        <div class="ih102-modal-footer">
            <button onclick="closeModal()">Close</button>
        </div>
    </div>
</div>

<script>
function openModal() {
    document.getElementById("ih102PreviewModal").style.display = "flex";
}

function closeModal() {
    document.getElementById("ih102PreviewModal").style.display = "none";
}

function showDataOfIhInClickOfViewButton(hydrographicNoteIhId) {
    $.ajax({
        type: "POST",
        url: "${showDataOfIhInClickOfViewButtonUrl}",
        data: {
            "<portlet:namespace/>hydrographicNoteIhId": hydrographicNoteIhId,
        },
        success: function(data) {
            var parsedData = typeof data.APP_DATA === "string" ? JSON.parse(data.APP_DATA) : data.APP_DATA;

            $("#date").text(parsedData.date);
            $("#refNumber").text(parsedData.refNumber);
            $("#shipName").text(parsedData.nameOfShip);
            $("#address").text(parsedData.address);
            $("#tel").text(parsedData.telFaxEmailAddress);
            $("#date-time").text(parsedData.observationDataAndTime);
            $("#objectOfChanges").text(parsedData.objectOfChangesObserved);
            $("#latitude").text(parsedData.geographicalPositionLatitude);
            $("#longitude").text(parsedData.geographicalPositionLongitude);
            $("#positionMethod").text(parsedData.positionMethod);
            $("#datumUsed").text(parsedData.datumUsed);
            $("#chartsAffected").text(parsedData.chartsAffected);
            $("#encAffected").text(parsedData.encsAffected);
            $("#details").text(parsedData.details);

            openModal();
        },
        error: function(data) {
            console.error("Error fetching data:", data);
        }
    });
}
</script>
