<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!-- Bootstrap CSS -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<!-- Custom CSS -->
<style>
.abridged-hydro.modal-header {
  background-color: #002E72;
  color: white;
  border-bottom: none;
}
.abridged-hydro .modal-title {
  font-size: 1.5rem;
  font-weight: bold;
}
.abridged-hydro-form-container {
  max-width: 100%;
  margin: 0;
  padding: 12px;
  background-color: #f8f9fa;
  border-radius: 8px;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}
.abridged-hydro-form-container h1,
.abridged-hydro-form-container p {
  color: #002E72;
  text-align: center;
}
.abridged-hydro-form-container h1 {
  font-size: 1.8rem;
  margin-bottom: 1rem;
}
.abridged-hydro-form-container p {
  font-size: 15px;
  font-weight: 500;
  margin-bottom: 2rem;
}
.abridged-hydro-form-container .btn {
  background-color: #002E72;
  color: #fff;
  border: none;
  padding: 10px 25px;
  font-size: 15px;
  border-radius: 10px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}
.abridged-hydro-form-container .btn:hover {
  background-color: #004099;
}
.abridged-hydro-form-container .form-control::placeholder {
  color: #6c757d;
}
.abridged-hydro-form-container .form-check-label {
  margin-left: 0.5rem;
}
.abridged-hydro-form-container .form-label {
  font-weight: 500;
}
.abridged-hydro.modal-footer {
  border-top: none;
  background-color: #f8f9fa;
}
.abridged-hydro .modal-body::-webkit-scrollbar {
  width: 6px;
}
.abridged-hydro .modal-body::-webkit-scrollbar-track {
  background: #f1f1f1;
  border-radius: 6px;
}
.abridged-hydro .modal-body::-webkit-scrollbar-thumb {
  background: #888;
  border-radius: 6px;
}
.abridged-hydro .modal-body::-webkit-scrollbar-thumb:hover {
  background: #555;
}
</style>
<div class="modal fade hide" id="abridgedHydrographicModal" tabindex="-1" role="dialog" aria-labelledby="abridgedHydrographicModalLabel" aria-hidden="true">
    <div class="modal-dialog modal-lg" role="document">
        <div class="modal-content">
            <div class="modal-header abridged-hydro">
                <h5 class="modal-title" id="abridgedHydrographicModalLabel">Abridged Hydrographic Note</h5>
                <button type="button" class="close" data-bs-dismiss="modal" aria-label="Close">
                    <span aria-hidden="true">&times;</span>
                </button>
            </div>
            <div class="modal-body">
                <div class="abridged-hydro-form-container">
                     <form class="hydrographic-form" method="post">
            <h2>Abridged Hydrographic Note</h2>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="general-locality" class="form-label">General Locality</label>
                    <input type="text" id="general-locality" class="form-control" disabled>
                </div>
                <div class="col-md-6">
                    <label for="chart-affected" class="form-label">Chart Affected</label>
                    <input type="text" id="chart-affected" class="form-control" disabled>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="edition-num" class="form-label">Edition no </label>
                    <input type="text" id="edition-num" class="form-control" disabled>
                </div>
                <div class="col-md-6">
                    <label for="enc-affected" class="form-label">ENC Affected</label>
                    <input type="text" id="enc-affected" class="form-control" disabled>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="luh" class="form-label">Latest update held:</label>
                    <input type="text" id="latest-update-held" class="form-control" disabled>
                </div>
                <div class="col-md-6">
                    <label for="date-time" class="form-label">Date/Time of Observation</label>
                    <input type="datetime-local" id="date-time" class="form-control" disabled>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-12">
                    <label for="details" class="form-label">Details of Changes / Dangers Observed</label>
                    <textarea id="details" name="details" class="form-control" rows="4" disabled></textarea>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-4">
                    <label for="latitude" class="form-label">Position of Danger / Changes Reported above Latitude</label>
                    <input type="text" id="latitude" class="form-control" disabled>
                </div>
                <div class="col-md-4">
                    <label for="longitude" class="form-label">Position of Danger / Changes Reported above Longitude</label>
                    <input type="text" id="longitude" class="form-control" disabled>
                </div>
                <div class="col-md-4">
                    <label for="datum" class="form-label">Datum (Specify WGS 84/Everest/ Local):</label>
                    <input type="text" id="datum" class="form-control" disabled>
                </div>
            </div>
            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="upload-doc" class="form-label">Accompanying plots/photographs (if any)</label>
                    <input type="file" id="upload-doc" name="<portlet:namespace/>upload-doc" class="form-control" accept=".pdf,.doc,.docx,.xls,.xlsx,.jpg,.jpeg,.png,.gif" disabled>
                     <a id="upload-doc-link" href="#" target="_blank" style="display:none;">Download Signature</a>
                </div>
            </div>
            
  <%--    <div class="row mb-3">
        <label for="signature-of-master" class="form-label">Signature of the Master/Reporter/Observer</label>
        <input type="file" id="signature-of-master" name="<portlet:namespace/>signature-of-master" class="form-control" accept=".pdf,.doc,.docx,.xls,.xlsx,.jpg,.jpeg,.png,.gif" disabled>
        <!-- Link will appear here -->
        <a id="signature-of-master-link" href="#" target="_blank" style="display:none;">Download Signature</a>
    </div> --%>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="name-ship" class="form-label">Name and Address of Sender/Ship</label>
                    <textarea id="name-ship" class="form-control" rows="3" placeholder="Enter name and address" disabled></textarea>
                </div>
                <div class="col-md-6">
                    <label for="fax" class="form-label">Fax No</label>
                    <input type="text" id="fax" class="form-control" disabled>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="email" class="form-label">E-mail</label>
                    <input type="email" id="email" class="form-control" disabled>
                </div>
                <div class="col-md-6">
                    <label for="phone" class="form-label">Phone Number</label>
                    <input type="tel" id="phone" class="form-control" disabled>
                </div>
            </div>
        </form>
                </div>
            </div>
            <div class="modal-footer abridged-hydro">
               <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Close</button>
            </div>
        </div>
    </div>
</div>
<!-- Bootstrap JS and dependencies -->
  <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.11.6/dist/umd/popper.min.js"></script>
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.min.js"></script>