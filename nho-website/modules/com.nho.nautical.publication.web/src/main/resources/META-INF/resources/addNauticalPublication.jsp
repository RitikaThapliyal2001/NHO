<%@page import="com.liferay.portal.kernel.util.Validator"%>
<%@page import="com.nho.service.model.NauticalPublication"%>
<%@ include file="/init.jsp" %>
<portlet:resourceURL var="nauticalPublicationDataUrl" id="/nautical/publication"></portlet:resourceURL>
<%
NauticalPublication data=null;
if(Validator.isNotNull(request.getAttribute("data"))){
	data=(NauticalPublication)request.getAttribute("data");
} %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>ENCs Data Form</title>
    <style>
        .publication-data-top-heading{
            position: relative;
            min-width: 255px;
            box-shadow: 0 1px 1px rgba(0,0,0,.04);
            background: #fff;
            text-align: left;
        }
        .form-table {
            border-collapse: collapse;
            margin-top: .5em;
            width: 100%;
            clear: both
        }

        .form-table,.form-table td,.form-table td p,.form-table th {
            font-size: 14px
        }

        .form-table td {
            margin-bottom: 9px;
            padding: 15px 10px;
            line-height: 1.3;
            vertical-align: middle
        }

        .form-table th,.form-wrap label {
            color: #23282d;
            font-weight: 400;
            text-shadow: none;
            vertical-align: baseline
        }

        .form-table th {
            vertical-align: top;
            text-align: left;
            padding: 20px 10px 20px 0;
            width: 200px;
            line-height: 1.3;
            font-weight: 600
        }

        .form-table .td-full,.form-table th.th-full {
            width: auto;
            padding: 20px 10px 20px 0;
            font-weight: 400
        }

        .form-table td p {
            margin-top: 4px;
            margin-bottom: 0
        }

        .form-table .date-time-doc {
            margin-top: 1em
        }

        .form-table p.timezone-info {
            margin: 1em 0
        }

        .form-table td fieldset label {
            margin: .25em 0 .5em!important;
            display: inline-block
        }

        .form-table td fieldset label,.form-table td fieldset li,.form-table td fieldset p {
            line-height: 1.4
        }

        .form-table input.tog,.form-table input[type=radio] {
            margin-top: -4px;
            margin-right: 4px;
            float: none
        }

        .form-table .pre {
            padding: 8px;
            margin: 0
        }

        table.form-table td .updated {
            font-size: 13px
        }

        table.form-table td .updated p {
            font-size: 13px;
            margin: .3em 0
        }

        #profile-page .form-table textarea {
            width: 500px;
            margin-bottom: 6px
        }

        #profile-page .form-table #rich_editing {
            margin-right: 5px
        }

        .publication-data {
            margin: 0 auto;
            padding: 20px;
            border: 1px solid #ccc;
            border-radius: 5px;
        }

        .publication-data .form-field {
            margin-bottom: 15px;
        }

        .publication-data label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
        }

        .publication-data input[type="text"],
        .publication-data input[type="number"],
        .publication-data input[type="date"] {
            width: calc(100% - 10px); /* Adjusting for padding */
            padding: 8px;
            font-size: 16px;
            border: 1px solid #ccc;
            border-radius: 5px;
        }

        .publication-data input[type="text"]:focus,
        .publication-data input[type="number"]:focus,
        .publication-data input[type="date"]:focus {
            border-color: #007cba;
            box-shadow: 0 0 0 1px #007cba;
            outline: 2px solid transparent;
        }
	    .nho-btn-group{
	    gap:10px;        
	     }
    </style>
</head>
<body>
<div class="publication-data">
    <h2 class="publication-data-top-heading heading-color py-3">Publications Data</h2>
        <div id="hb_enc_form_meta_box" class="postbox">
            <div class="inside">

                <table cellspacing="2" cellpadding="5" style="width: 100%;" class="form-table">
                    <tbody>
                    <tr class="form-field">
                        <th valign="top" scope="row">
                            <label for="name">Name*</label>
                        </th>
                        <td>
                            <input id="name" name="name" type="text" style="width: 95%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getName())?data.getName():""%>" size="50" class="code" placeholder="Name" fdprocessedid="2piwo">
                            <p class="tab-form-sub-heading fieldAlert hide" id="nameValidation" style="color: red;">Please Enter Name</p>
                        </td>
                    </tr>
                    <tr class="form-field">
                        <th valign="top" scope="row">
                            <label for="desc">Description*</label>
                        </th>
                        <td>
                            <input id="desc" name="desc" type="text" style="width: 95%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getDescription())?data.getDescription():""%>" size="50" class="code" placeholder="Description" fdprocessedid="twg85g">
                         <p class="tab-form-sub-heading fieldAlert hide" id="descriptionValidation" style="color: red;">Please Enter Description</p>
                        </td>
                    </tr>
                    <tr class="form-field">
                        <th valign="top" scope="row">
                            <label for="desc">Details*</label>
                        </th>
                        <td>
                            <input id="Details" name="Details" type="text" style="width: 95%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getDetails())?data.getDetails():""%>" size="50" class="code" placeholder="Details" fdprocessedid="twg85g">
                            <p class="tab-form-sub-heading fieldAlert hide" id="detailValidation" style="color: red;">Please Enter Detials</p>
                        </td>
                    </tr>
                    <tr class="form-field">
                        <th valign="top" scope="row">
                            <label for="pubno">Pub No*</label>
                        </th>
                        <td>
                            <input id="pubno" name="pubno" type="text" style="width: 95%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getPubNum())?data.getPubNum():""%>" size="50" class="code" placeholder="Pub No" fdprocessedid="vln5ay">
                        <p class="tab-form-sub-heading fieldAlert hide" id="pubNumValidation" style="color: red;">Please Enter PubNo</p>
                        </td>
                    </tr>
                    <tr class="form-field">
                        <th valign="top" scope="row">
                            <label for="edition">Edition*</label>
                        </th>
                        <td>
                            <input id="edition" name="edition" type="text" style="width: 95%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getEdition())?data.getEdition():""%>" size="50" class="code" placeholder="Edition" fdprocessedid="bkcis9">
                         <p class="tab-form-sub-heading fieldAlert hide" id="editionValidation" style="color: red;">Please Enter Edition</p>
                        </td>
                    </tr>
                    <tr class="form-field">
                        <th valign="top" scope="row">
                            <label for="status">Status</label>
                        </th>
                        <td>
                            <input id="status" name="status" type="text" style="width: 95%" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getStatusInNauticalPublication())?data.getStatusInNauticalPublication():""%>" size="50" class="code" placeholder="Status" fdprocessedid="9lkgqe">
                        </td>
                    </tr>
                    </tbody>
                </table>
            </div>
        </div>
         <div class="col-md-6">
					<div class="d-flex align-items-center h-100 nho-btn-group">
					<%if(data==null){ %>
					<button type="button" id="submit"  class="btn btn-primary sub" onClick="nauticalPublicationData('<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getNauticalPublicationId())?data.getNauticalPublicationId():""%>');" name="submit">
						Save
					</button>
					<%}if(data!=null){ %>
					<button type="button" id="submit"  class="btn btn-primary sub" onClick="nauticalPublicationData('<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getNauticalPublicationId())?data.getNauticalPublicationId():""%>');" name="submit">
						Update
					</button>
			        <button type="button" class="btn btn-primary sub" id="naticalPublicationDataCancle">
					 Cancle
				    </button>
				    <%}%>
				</div>
				 </div>
</div>
<script>

/*for fetch the value from jQuery for backend ritika thapliyal*/
function nauticalPublicationData(nauticalPublicationId){
	name= $("#name").val();
	description= $("#desc").val();
	details= $("#Details").val();
	pubNo= $("#pubno").val();
	edition= $("#edition").val();
	status= $("#status").val();
	submitForm= true;
	if(!name){
		$("#nameValidation").removeClass("hide");
		$("#name").focus();
		submitForm= false;
	}else{
		$("#nameValidation").addClass("hide");
	}
	if(!description){
		$("#descriptionValidation").removeClass("hide");
		$("#desc").focus();
		submitForm= false;
	}else{
		$("#descriptionValidation").addClass("hide");
	}
	if(!details){
		$("#detailValidation").removeClass("hide");
		$("#Details").focus();
		submitForm= false;
	}else{
		$("#detailValidation").addClass("hide");
	}
	if(!pubNo){
		$("#pubNumValidation").removeClass("hide");
		$("#pubno").focus();
		submitForm= false;
	}else{
		$("#pubNumValidation").addClass("hide");
	}if(!edition){
		$("#editionValidation").removeClass("hide");
		$("#edition").focus();
		submitForm= false;
	}else{
		$("#editionValidation").addClass("hide");
	}
	if(submitForm){
	 $.ajax({
	   type: "POST",
	   url: "${nauticalPublicationDataUrl}",
	   data: {
		   "<portlet:namespace/>name": name,
		   "<portlet:namespace/>description": description,
		   "<portlet:namespace/>details": details,
		   "<portlet:namespace/>pubNo": pubNo,
		   "<portlet:namespace/>edition": edition,
		   "<portlet:namespace/>status": status,
		   "<portlet:namespace/>nauticalPublicationId": nauticalPublicationId,
	   },
	   success: function (data) {
		   $(".add-new-button").removeClass("hide");
		   $(".publication-data").addClass("hide");
		   $(".table-nowrap").removeClass("hide");
		   window.location.reload();
	    },});
}}

$("#naticalPublicationDataCancle").click(function () {
	window.location.reload();
});
</script>