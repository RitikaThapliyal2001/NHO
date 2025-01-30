<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/portlet_2_0" prefix="portlet" %>
<%@ taglib uri="http://liferay.com/tld/aui" prefix="aui" %><%@
taglib uri="http://liferay.com/tld/portlet" prefix="liferay-portlet" %><%@
taglib uri="http://liferay.com/tld/theme" prefix="liferay-theme" %><%@
taglib uri="http://liferay.com/tld/ui" prefix="liferay-ui" %>
<liferay-theme:defineObjects />
<portlet:defineObjects />
<portlet:resourceURL var="uplaodDocumentInHydrographicNotesUrl" id="/uplaod/document/in/hydrographic/notes"></portlet:resourceURL>
<script>
function uplaodDocumentInHydrographicNotes(fileID,folderName,primaryKey){
	debugger;
    $.ajaxFileUpload({
        secureuri: false,
        method: "POST",
        fileElementId: fileID,
        url: "${uplaodDocumentInHydrographicNotesUrl}",
        dataType: 'text',
        data: {
           "<portlet:namespace/>fileID": fileID,
           "<portlet:namespace/>command": "fileUpload",
           "<portlet:namespace/>folderName": folderName,
           "<portlet:namespace/>primaryKey": primaryKey,
       },
       	async: false,
        success: function (data, status) {
   		   window.location.reload();
        },
        error: function (data, status, e) {
        }
    });
}
</script>