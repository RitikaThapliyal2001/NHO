<%@ include file="/init.jsp" %>
<%@taglib uri="http://liferay.com/tld/editor" prefix="liferay-editor" %>
<%
boolean customAbstract =false;
%>
 <div class="alloy-editor-container">
     <liferay-editor:editor
         contents="Default Content"
         cssClass="my-alloy-editor"
         editorName="alloyeditor"
         name="myAlloyEditor"
         onInitMethod="OnDescriptionEditorInit"
         placeholder="description"
         showSource="true" />
 </div>
 <aui:script>
     function <portlet:namespace />OnDescriptionEditorInit() {
         <c:if test="<%= !customAbstract %>">
             document.getElementById(
               '<portlet:namespace />myAlloyEditor'
             ).setAttribute('contenteditable', false);
         </c:if>
     }
 </aui:script>