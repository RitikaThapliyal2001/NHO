<%@page import="com.nho.service.model.OcChart"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="com.liferay.portal.kernel.util.Validator"%>
<%@page import="java.util.List"%>
<style>
label {
    display: block;
    margin-bottom: 8px;
    font-weight: bold;
}
</style>
<h2 class="heading-color py-3">T & P Details</h2>
<%
try{
for(IndiaWinsTAndPNotices noticeData :dataOfArayList){
%>
    <div class="chart detail">
        <div id="chart_detail_box" class="postbox ">
            <div class="inside">
            <div id="chart_detail-table">
                <div class="row clearfix">
                </div>
                <div class="row clearfix">
                    <div class="col-sm-3">
                        <label>Feature</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=Validator.isNotNull(noticeData)&&Validator.isNotNull(noticeData.getFeature())?noticeData.getFeature():""%>" class="code" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="date">Date</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=noticeData!=null&&noticeData.getDateOfCreation()!=null?new SimpleDateFormat("yyyy-MM-dd").format(noticeData.getDateOfCreation()):StringPool.BLANK %>" class="code" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Source</label>
                        <div class="form-group form-float">
                            <input id="itnNum" name="itnNum" type="text" style="width: 100%" value="<%=Validator.isNotNull(noticeData)&&Validator.isNotNull(noticeData.getSource())?noticeData.getSource():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Identifier</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=Validator.isNotNull(noticeData)&&Validator.isNotNull(noticeData.getIdentifier())?noticeData.getIdentifier():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Place</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=Validator.isNotNull(noticeData)&&Validator.isNotNull(noticeData.getPlace())?noticeData.getPlace():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                    </div>
                </div>
                 <div class="row clearfix">
                    <div class="col-sm-3">
                        <label for="date">Other Charts</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="" class="code" readonly>
                        </div>
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Notice</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=Validator.isNotNull(noticeData)&&Validator.isNotNull(noticeData.getNotice())?noticeData.getNotice():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                        
                    </div>
                    <div class="col-sm-3">
                        <label for="dtg">Status</label>
                        <div class="form-group form-float">
                            <input id="" name="" type="text" style="width: 100%" value="<%=Validator.isNotNull(noticeData)&&Validator.isNotNull(noticeData.getStatus())?noticeData.getStatus():"" %>" size="50" class="code" placeholder="" fdprocessedid="ch9x5w" readonly>
                        </div>
                        
                    </div>
                      <div class="col-md-12">
							<div class="form-group">
								<label for="message">Message</label>
								<div id="message"><%=Validator.isNotNull(noticeData)&&Validator.isNotNull(noticeData.getMessage())?noticeData.getMessage():"" %></div>
							</div>
					</div>
                </div>
            </div>
            </div>
        </div>
    </div>
    <%}}catch(Exception e){
    }%>