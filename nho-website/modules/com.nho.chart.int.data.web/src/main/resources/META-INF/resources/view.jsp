<%@ include file="/init.jsp" %>
<portlet:resourceURL var ="chartIntDataUrl" id="/chart/int/data"></portlet:resourceURL>
    <title>ENCs Data Form</title>
    <style>
        .chart-int-top-heading{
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

        .chart-int {
            margin: 0 auto;
            padding: 20px;
            border: 1px solid #ccc;
            border-radius: 5px;
        }

        .chart-int .form-field {
            margin-bottom: 15px;
        }

        .chart-int label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
        }

        .chart-int input[type="text"],
        .chart-int input[type="number"],
        .chart-int input[type="date"] {
            width: calc(100% - 10px); /* Adjusting for padding */
            padding: 8px;
            font-size: 16px;
            border: 1px solid #ccc;
            border-radius: 5px;
        }

        .chart-int input[type="text"]:focus,
        .chart-int input[type="number"]:focus,
        .chart-int input[type="date"]:focus {
            border-color: #007cba;
            box-shadow: 0 0 0 1px #007cba;
            outline: 2px solid transparent;
        }
    </style>

<div class="chart-int">
    <h2 class="chart-int-top-heading">CHART INT Data</h2>
    <form id="publicData">
        <div id="hb_enc_form_meta_box" class="postbox">
            <div class="inside">

                <table cellspacing="2" cellpadding="5" style="width: 100%;" class="form-table">
                    <tbody>
                    <tr class="form-field">
                        <th valign="top" scope="row">
                            <label for="chartr_no">Chart No</label>
                        </th>
                        <td>
                            <input id="chart_no" name="chart_no" type="text" style="width: 95%" value="" size="50" class="code" placeholder="Chart No" fdprocessedid="4neohg"><input name="act" id="act" type="hidden">
                        </td>
                    </tr>
                    <tr class="form-field">
                        <th valign="top" scope="row">
                            <label for="int_no">INT No</label>
                        </th>
                        <td>
                            <input id="int_no" name="int_no" type="text" style="width: 95%" value="" size="50" class="code" placeholder="INT No" fdprocessedid="e0eqxi">
                        </td>
                    </tr>
                    <tr class="form-field">
                        <th valign="top" scope="row">
                            <label for="edition">Edition Title</label>
                        </th>
                        <td>
                            <input id="edition" name="edition" type="text" style="width: 95%" value="" size="50" class="code" placeholder="Edition Title" fdprocessedid="u64nyo">
                        </td>
                    </tr>
                    <tr class="form-field">
                        <th valign="top" scope="row">
                            <label for="edate">Published On</label>
                        </th>
                        <td>
                            <input id="edate" name="edate" type="text" style="width: 95%" value="1970-01-01" size="50" class="code" placeholder="Published On" fdprocessedid="ult11">
                        </td>
                    </tr>
                    <tr class="form-field">
                        <th valign="top" scope="row">
                            <label for="status">Status</label>
                        </th>
                        <td>
                            <select id="status" name="status" style="width: 95%" fdprocessedid="sedw2e">
                                <option value="1">Activate</option>
                                <option value="1">Activate</option>
                                <option value="0">Deactivate</option>
                            </select>
                        </td>
                    </tr>
                    </tbody>
                </table>
                </div>
        </div>
        <input type="submit" value="Save" id="submit" onClick="chartIntData();" class="button-primary" name="submit" fdprocessedid="9osca">
    </form>
</div>
<script>
function chartIntData(){
	debugger;
	chartNum= $("#chart_no").val();
	intNum= $("#int_no").val();
	editionTitle= $("#edition").val();
	publishedOn= $("#edate").val();
	status=$("#status").val();
	 $.ajax({
	   type: "POST",
	   url: "${chartIntDataUrl}",
	   data: {
		   "<portlet:namespace/>chartNum": chartNum,
		   "<portlet:namespace/>intNum": intNum,
		   "<portlet:namespace/>editionTitle": editionTitle,
		   "<portlet:namespace/>publishedOn": publishedOn,
		   "<portlet:namespace/>status": status,
	   },
	   success: function (data) {
	    },});
}
</script>