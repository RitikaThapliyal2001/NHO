<%@ include file="/init.jsp" %>
<portlet:resourceURL var="intmMothlyDataUrl" id="/intm/monthly/data"></portlet:resourceURL>
<portlet:resourceURL var="uplaodDocumentInIntmMonthUrl" id="/upload/document/in/intm/month"></portlet:resourceURL>
<div class="add-new-button">
<h2>INTM Monthly Data <button type="button" id="add-new">Add new</button></h2>
</div>
<%@ include file="/table.jsp" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>INTM Monthly Data Form</title>
<style>

.form-table {
    width: 100%;
}

.form-table td, .form-table th {
    padding: 15px 10px;
    font-size: 14px;
    vertical-align: middle;
}

.form-table th {
    font-weight: 600;
    text-align: left;
}

.form-table input[type="text"],
.form-table input[type="number"],
.form-table input[type="date"],
.form-table select {
    width: calc(100% - 10px);
    padding: 8px;
    font-size: 16px;
    border: 1px solid #ccc;
    border-radius: 5px;
}

.form-table input[type="text"]:focus,
.form-table input[type="number"]:focus,
.form-table input[type="date"]:focus {
    border-color: #007cba;
    box-shadow: 0 0 0 1px #007cba;
    outline: 2px solid transparent;
}

/* Specific Styles */
.INTM-Monthly-Data {
    margin: 0 auto;
    padding: 20px;
    border: 1px solid #ccc;
    border-radius: 5px;
}

.INTM-Monthly-Data h2 {
    margin-top: 0;
}

.form-field {
    display: flex;
    align-items: center;
}

.form-field th {
    width: 25%;
}

.form-field td {
    width: 75%;
}

.form-field input[type="file"] {
    width: 100%;
}

.button-primary {
    margin-top: 20px;
    padding: 10px 20px;
    font-size: 16px;
    background-color: #007cba;
    color: #fff;
    border: none;
    border-radius: 5px;
    cursor: pointer;
}

.button-primary:hover {
    background-color: #005f85;
}

</style>
</head>
<body>

            <div class="INTM-Monthly-Data postbox hide">
                <h2 class="hndle"><span>INTM Monthly Data</span></h2>
                <div class="inside">
                    <form class="intmData">
                    <table cellspacing="2" cellpadding="5" style="width: 100%;" class="form-table">
                        <tbody>
                            <tr class="form-field">
                                <th>
                                    <label for="bi_year">Year</label>
                                </th>
                                <td>
                                    <select name="bi_year" id="bi_year" required="">
                                        <option>Select Year</option>
                                        <option value="2024">2024</option>
                                        <option value="2023">2023</option>
                                        <option value="2022">2022</option>
                                        <option value="2021">2021</option>
                                        <option value="2020">2020</option>
                                        <option value="2019">2019</option>
                                    </select>
                                </td>
                                <th>
                                    <label for="edition">Edition</label>
                                </th>
                                <td>
                                    <select name="edition" id="edition">
                                        <option value="1">1</option>
                                        <option value="2">2</option>
                                        <option value="3">3</option>
                                        <option value="4">4</option>
                                        <option value="5">5</option>
                                        <option value="6">6</option>
                                    </select>
                                </td>
                            </tr>
                            <tr class="form-field">
                                <th>
                                    <label for="bimonth_file">File Upload</label>
                                </th>
                                <td>
                                    <input id="file_upload_bimonth" name="<portlet:namespace/>file_upload_bimonth" type="file" value="" class="code" placeholder="File Upload" multiple="">
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </form>

        <input type="submit" value="Save" id="submit" class="button-primary" onClick="intmMonthlyData();uplaodDocumentInIntmMonth('file_upload_bimonth','Intm Monthly Supported Documents');" name="submit">
            </div>
</body>
</html>
<script>
/*for fetch the value from jQuery for backend code by ritika thapliyal*/
function intmMonthlyData(){
	secureuri: false,
	fileID='file_upload_bimonth';
	year= $("#bi_year").val();
	edition= $("#edition").val();
	fileElementId: fileID,
	$.ajaxFileUpload({
	   type: "POST",
	   url: "${intmMothlyDataUrl}",
	   /* dataType: 'text', */
	   data: {
		   "<portlet:namespace/>year": year,
		   "<portlet:namespace/>edition": edition,
		   /* "<portlet:namespace/>command": fileUpload, */
		   "<portlet:namespace/>fileID": fileID,
	   },
	   success: function (data) {
	       $(".add-new-button").removeClass("hide");
		   $(".INTM-Monthly-Data").addClass("hide");
		   $(".table-nowrap").removeClass("hide");
		   window.location.reload();
	    },});
}

/*save file in document and media folder code by ritika thapliyal*/
function uplaodDocumentInIntmMonth(fileID,folderName){
	year= $("#bi_year").val();
	edition= $("#edition").val();
    $.ajaxFileUpload({
        secureuri: false,
        method: "POST",
        fileElementId: fileID,
        url: "${uplaodDocumentInIntmMonthUrl}",
        dataType: 'text',
        data: {
        	"<portlet:namespace/>year": year,
  		    "<portlet:namespace/>edition": edition,
            "<portlet:namespace/>fileID": fileID,
            "<portlet:namespace/>command": "fileUpload",
            "<portlet:namespace/>folderName": folderName,
       },
       	async: false,
        success: function (data, status) {
        },
        error: function (data, status, e) {
        }
    });
}

/*for show form in the click of add button and code by ritika thapliyal*/
$("#add-new").click(function () {
	$(".table-nowrap").addClass("hide");
	$(".INTM-Monthly-Data").removeClass("hide");
	$(".add-new-button").addClass("hide");
});
</script>