<%@ include file="/init.jsp" %>
<portlet:resourceURL var ="encDataUrl" id="/enc/data/url"></portlet:resourceURL>
<div class="add-new-button">
<h2>OC ENCs <button type="button" id="add-new">Add new</button></h2>
</div>
<%@ include file="/table.jsp" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>ENCs Data Form</title>
    <style>
        .oc-encs-top-heading{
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

        .oc-encs {
            margin: 0 auto;
            padding: 20px;
            border: 1px solid #ccc;
            border-radius: 5px;
        }

        .oc-encs .form-field {
            margin-bottom: 15px;
        }

        .oc-encs label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
        }

        .oc-encs input[type="text"],
        .oc-encs input[type="number"],
        .oc-encs input[type="date"] {
            width: calc(100% - 10px); /* Adjusting for padding */
            padding: 8px;
            font-size: 16px;
            border: 1px solid #ccc;
            border-radius: 5px;
        }

        .oc-encs input[type="text"]:focus,
        .oc-encs input[type="number"]:focus,
        .oc-encs input[type="date"]:focus {
            border-color: #007cba;
            box-shadow: 0 0 0 1px #007cba;
            outline: 2px solid transparent;
        }
    </style>
</head>
<body>

<div class="oc-encs hide">
    <h2 class="oc-encs-top-heading">ENCs Data</h2>
    <form id="encForm">
        <div id="hb_enc_form_meta_box" class="postbox">
            <div class="inside">
                <table cellspacing="2" cellpadding="5" style="width: 100%;" class="form-table">
                    <tbody>
                        <tr class="form-field">
                            <th valign="top" scope="row">
                                <label for="ENCNo">ENCNo</label>
                            </th>
                            <td>
                                <input id="ENCNo" name="ENCNo" type="text" style="width: 95%" value="" size="50" class="code" placeholder="ENC Number" fdprocessedid="0ty0dl">
                            </td>
                        </tr>
                        <tr class="form-field">
                            <th valign="top" scope="row">
                                <label for="ChartNo">ChartNo</label>
                            </th>
                            <td>
                                <input id="ChartNo" name="ChartNo" type="number" style="width: 95%" value="" size="50" class="code" placeholder="Chart Number" fdprocessedid="96txsj">
                            </td>
                        </tr>
                        <tr class="form-field">
                            <th valign="top" scope="row">
                                <label for="name">name</label>
                            </th>
                            <td>
                                <input id="name" name="name" type="text" style="width: 95%" value="" size="50" class="code" placeholder="name" fdprocessedid="xd6hhw">
                            </td>
                        </tr>
                        <tr class="form-field">
                            <th valign="top" scope="row">
                                <label for="Scale">Scale</label>
                            </th>
                            <td>
                                <input id="Scale" name="Scale" type="number" style="width: 95%" value="" size="50" class="code" placeholder="Scale" fdprocessedid="dq7jwn">
                            </td>
                        </tr>
                        <tr class="form-field">
                            <th valign="top" scope="row">
                                <label for="Dpub">date of publication</label>
                            </th>
                            <td>
                                <input id="Dpub" name="Dpub" type="date" style="width: 95%" value="" size="50" class="code" placeholder="Dpub">
                            </td>
                        </tr>
                        <tr class="form-field">
                            <th valign="top" scope="row">
                                <label for="Cat">Category</label>
                            </th>
                            <td>
                                <input id="Cat" name="Cat" type="text" style="width: 95%" value="" size="50" class="code" placeholder="Category" fdprocessedid="x6vc2">
                            </td>
                        </tr>
                        <tr class="form-field">
                            <th valign="top" scope="row">
                                <label for="ENC">ENC</label>
                            </th>
                            <td>
                                <input id="ENC" name="ENC" type="number" style="width: 95%" value="" size="50" class="code" placeholder="ENC" fdprocessedid="nexc4v">
                            </td>
                        </tr>
                        <tr class="form-field">
                            <th valign="top" scope="row">
                                <label for="LatFrom">LatFrom</label>
                            </th>
                            <td>
                                <input id="LatFrom" name="LatFrom" type="number" style="width: 95%" value="" size="50" class="code" placeholder="LatFrom" fdprocessedid="hwtdcf">
                            </td>
                        </tr>
                        <tr class="form-field">
                            <th valign="top" scope="row">
                                <label for="LongFrom">LongFrom</label>
                            </th>
                            <td>
                                <input id="LongFrom" name="LongFrom" type="number" style="width: 95%" value="" size="50" class="code" placeholder="LongFrom" fdprocessedid="cpxoyy">
                            </td>
                        </tr>
                        <tr class="form-field">
                            <th valign="top" scope="row">
                                <label for="LatTo">LatTo</label>
                            </th>
                            <td>
                                <input id="LatTo" name="LatTo" type="number" style="width: 95%" value="" size="50" class="code" placeholder="LatTo" fdprocessedid="jt7omk">
                            </td>
                        </tr>
                        <tr class="form-field">
                            <th valign="top" scope="row">
                                <label for="LongTo">LongTo</label>
                            </th>
                            <td>
                                <input id="LongTo" name="LongTo" type="number" style="width: 95%" value="" size="50" class="code" placeholder="LongTo" fdprocessedid="mg5cmr">
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
        <input type="submit" value="Save" id="submit" class="button-primary" onClick='encData();' name="submit" fdprocessedid="9osca">
    </form>
</div>

</body>
</html>
<script>
/*for fetch the value from jQuery for backend ritika thapliyal*/
function encData(){
	debugger;
	encNum= $("#ENCNo").val();
	chartNum= $("#ChartNo").val();
	name= $("#name").val();
	scale= $("#Scale").val();
	dpub= $("#Dpub").val();
	category= $("#Cat").val();
	enc= $("#ENC").val();
	latFrom= $("#LatFrom").val();
	longFrom= $("#LongFrom").val();
	latTo= $("#LatTo").val();
	longTo= $("#LongTo").val();
	 $.ajax({
	   type: "POST",
	   url: "${encDataUrl}",
	   data: {
		   "<portlet:namespace/>encNum": encNum,
		   "<portlet:namespace/>chartNum": chartNum,
		   "<portlet:namespace/>name": name,
		   "<portlet:namespace/>scale": scale,
		   "<portlet:namespace/>dpub": dpub,
		   "<portlet:namespace/>category": category,
		   "<portlet:namespace/>enc": enc,
		   "<portlet:namespace/>latFrom": latFrom,
		   "<portlet:namespace/>longFrom": longFrom,
		   "<portlet:namespace/>latTo": latTo,
		   "<portlet:namespace/>longTo": longTo,
	   },
	   success: function (data) {
		   $(".oc-encs").addClass("hide");
		   $(".table-nowrap").removeClass("hide");
		   $(".add-new-button").removeClass("hide");
		   window.location.reload();
	    },});
}

/*for show form in the click of add button and code by ritika thapliyal*/
$("#add-new").click(function () {
	$(".oc-encs").removeClass("hide");
	$(".table-nowrap").addClass("hide");
	$(".add-new-button").addClass("hide");
});
</script>