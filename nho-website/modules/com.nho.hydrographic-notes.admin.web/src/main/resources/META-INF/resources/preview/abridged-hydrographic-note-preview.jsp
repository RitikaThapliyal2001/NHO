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
                    <input type="text" id="general-locality" disabled>
                </div>
                <div class="col-md-6">
                    <label for="chart-affected" class="form-label">Chart Affected</label>
                    <input type="text" id="chart-affected" disabled>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="edition-num" class="form-label">Edition no </label>
                    <input type="text" id="edition-num" disabled>
                </div>
                <div class="col-md-6">
                    <label for="enc-affected" class="form-label">ENC Affected</label>
                    <input type="text" id="enc-affected" disabled>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="luh" class="form-label">Latest update held:</label>
                    <input type="luh" id="latest-update-held" disabled>
                </div>
                <div class="col-md-6">
                    <label for="date-time" class="form-label">Date/Time of Observation</label>
                    <input type="datetime-local" id="date-time" disabled>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-12">
                    <label for="details" class="form-label">Details of Changes / Dangers Observed</label>
                    <textarea id="details" name="details" class="form-control" rows="4"disabled></textarea>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-4">
                    <label for="latitude" class="form-label">Position of Danger / Changes Reported above Latitude</label>
                    <input type="text" id="latitude" disabled>
                </div>
                <div class="col-md-4">
                    <label for="longitude" class="form-label">Position of Danger / Changes Reported above Longitude</label>
                    <input type="text" id="longitude" disabled>
                </div>
                <div class="col-md-4">
                    <label for="datum" class="form-label">Datum (Specify WGS 84/Everest/ Local):</label>
                    <input type="text" id="datum" disabled>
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
                    <label for="phone" class="form-label">Fax No</label>
                    <input type="fax" id="fax" disabled>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label for="email" class="form-label">E-mail</label>
                    <input type="email" id="email" disabled>
                </div>
                <div class="col-md-6">
                    <label for="phone" class="form-label">Phone Number</label>
                    <input type="tel" id="phone" class="form-control" disabled>
                </div>
            </div>
        </form>
    </div>