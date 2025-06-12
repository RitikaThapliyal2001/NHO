<%@page import="java.util.ArrayList"%>
<%@ include file="/init.jsp" %>
 <%@page import="com.liferay.portal.kernel.util.Validator"%>
 <%@page import="com.nho.service.service.OcChartLocalServiceUtil"%>
 <%@page import="com.nho.service.service.OcChartLocalService"%>
 <%@page import="com.nho.service.model.OcChart"%>
 <%@page import="java.util.List"%>
 <%@page import="com.liferay.portal.kernel.util.PortalUtil"%>
<div id="content-box">
    <link rel="stylesheet" type="text/css" href="https://cdn.datatables.net/2.0.7/css/dataTables.dataTables.css">
     <script type="text/javascript" src="https://cdn.datatables.net/2.0.7/js/dataTables.js"></script>
    <div class="add-new-button  d-flex justify-content-between py-3">
        <h2 class="heading-color">OC Chart</h2>
        	<button class="btn btn-primary addbtn-here" type="button" id="add-new">
    <svg class="lexicon-icon lexicon-icon-plus" focusable="false" role="presentation" viewBox="0 0 512 512" style="margin-right: 8px;">
        <path d="M480 224H288V32c0-17.673-14.327-32-32-32s-32 14.327-32 32v192H32c-17.673 0-32 14.327-32 32s14.327 32 32 32h192v192c0 17.673 14.327 32 32 32s32-14.327 32-32V288h192c17.673 0 32-14.327 32-32s-14.327-32-32-32z"></path>
    </svg>
    Add new
</button>
    </div>

     <portlet:resourceURL var="deleteRowInOcChartUrl" id="/delete/row/in/oc/chart"></portlet:resourceURL>
     <portlet:resourceURL var="addOcChartUrl" id="/add/ocChart"></portlet:resourceURL>
     <portlet:resourceURL var="editFormDataInOcChartUrl" id="/edit/form/data/in/ocChart"></portlet:resourceURL>
     <portlet:resourceURL var="showQRCodeUrl" id="/show/chart/QR/"></portlet:resourceURL>
     <%
     List<OcChart> ocChartdatas=null;
     try{
    	 ocChartdatas= OcChartLocalServiceUtil.getOcCharts(-1, -1);
     }catch(Exception e){
     }
     long ocChartId=0;
     for(OcChart applications :ocChartdatas){
    	 ocChartId= applications.getOcChartId();
     }
     OcChart ocChart=null;
     try{
     ocChart=OcChartLocalServiceUtil.getOcChart(ocChartId);
     }catch(Exception e){
     }

     
 %>
 <style>
.dt-container .dt-layout-row:first-child {
  display: flex;
  justify-content: space-between;
  padding: 12px 3px;
  flex-wrap: wrap;
  gap: 10px;
}
.addbtn-here{
 border-radius:5px;
}
.dt-container .dt-length {
  display: flex;
  font-size: 14px;
  gap: 8px;
}

.dt-container .dt-length label {
  margin: 0;
  font-weight: 500;
  color: #333;
  white-space: nowrap;
  align-items: normal !important;
}

.dt-container .dt-length select {
  padding: 4px 8px;
  font-size: 14px;
  border: 1px solid #ccc;
  border-radius: 4px;
  margin-bottom: 0px !important;
}


.dt-container .dt-search {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
}

.dt-container .dt-search label {
  margin: 0;
  font-weight: 500;
  color: #333;
}

.dt-container .dt-search input[type="search"] {
  padding: 6px 10px;
  font-size: 14px;
  border: 1px solid #ccc;
  border-radius: 4px;
  width: 200px;
}


.dt-container table.dataTable th.dt-type-numeric, 
.dt-container table.dataTable th.dt-type-date, 
.dt-container table.dataTable td.dt-type-numeric, 
.dt-container table.dataTable td.dt-type-date {
  text-align: left !important;
}


.dt-container .dt-layout-row label {
  margin-bottom: 0px !important;
}
 .addbtn-here{
 border-radius:5px;
}
 </style>
     <table id="ocCharts"  class="show-quick-actions-on-hover table table-autofit table-lis table-nowrap">
        <thead>
            <tr>
                <th><span class="inline-item">Name</span></th>
                <th><span class="inline-item">Chart number</span></th>
                <th><span class="inline-item">General Area</span></th>
                <th><span class="inline-item">Action</span></th>
                <th><span class="inline-item">Qr Code</span></th>
            </tr>
        </thead>
        <tbody>
                <%
                try{
                 int counter =1;
                for(OcChart ocChartData:ocChartdatas){
                    %>
                   <tr id="row<%=counter%>">
                        <td><%=Validator.isNotNull(ocChartData)&&Validator.isNotNull(ocChartData.getName())?ocChartData.getName():""%></td>
                        <td><%=Validator.isNotNull(ocChartData)&&Validator.isNotNull(ocChartData.getChartNo())?ocChartData.getChartNo():""%></td>
                        <td><%=Validator.isNotNull(ocChartData)&&Validator.isNotNull(ocChartData.getGeneralArea())?ocChartData.getGeneralArea():""%></td>
                        <td>
                            <div class="d-flex">
                                <span>
                                    <div id="edit-oc-chart" onClick="editFormDataInOcChart('<%=counter%>','<%=ocChartData.getOcChartId()%>')" class="action-btn">
                                <svg width="16" height="16" viewBox="0 0 16 16" fill="none"
                                        xmlns="http://www.w3.org/2000/svg">
                                        <g clip-path="url(#clip0_5435_1776)">
                                            <path
                                                d="M2 11.64V13.6666C2 13.8533 2.14667 14 2.33333 14H4.36C4.44667 14 4.53333 13.9666 4.59333 13.9L11.8733 6.62662L9.37333 4.12662L2.1 11.4C2.03333 11.4666 2 11.5466 2 11.64ZM13.8067 4.69329C14.0667 4.43329 14.0667 4.01329 13.8067 3.75329L12.2467 2.19329C11.9867 1.93329 11.5667 1.93329 11.3067 2.19329L10.0867 3.41329L12.5867 5.91329L13.8067 4.69329Z"
                                                fill="#fff" />
                                        </g>
                                        <defs>
                                            <clipPath id="clip0_5435_1776">
                                                <rect width="16" height="16" fill="white" />
                                            </clipPath>
                                        </defs>
                                    </svg>
                                    </div>
                                </span>
                                <span>
                                <div onClick="deleteRowInOcChart('<%=counter%>','<%=ocChartData.getOcChartId()%>')" class="action-btn">
                                <svg width="16" height="16" viewBox="0 0 16 16" fill="none"
                                        xmlns="http://www.w3.org/2000/svg">
                                        <path
                                            d="M12.1 6.09652L11.9 12.15C11.883 12.6685 11.6646 13.1599 11.2912 13.5199C10.9178 13.88 10.4187 14.0804 9.90001 14.0785H6.10001C5.58162 14.0804 5.08289 13.8803 4.70954 13.5206C4.33618 13.161 4.11756 12.6701 4.10001 12.152L3.90001 6.09652C3.89564 5.96391 3.94412 5.83499 4.03479 5.73813C4.12547 5.64127 4.25091 5.58439 4.38351 5.58002C4.51612 5.57564 4.64504 5.62412 4.7419 5.71479C4.83876 5.80547 4.89564 5.93091 4.90001 6.06352L5.10001 12.1185C5.10997 12.377 5.21971 12.6216 5.40618 12.8009C5.59265 12.9802 5.84133 13.0802 6.10001 13.08H9.90001C10.159 13.0802 10.408 12.9799 10.5945 12.8001C10.781 12.6204 10.8906 12.3754 10.9 12.1165L11.1 6.06352C11.1044 5.93091 11.1613 5.80547 11.2581 5.71479C11.355 5.62412 11.4839 5.57564 11.6165 5.58002C11.7491 5.58439 11.8746 5.64127 11.9652 5.73813C12.0559 5.83499 12.1044 5.96391 12.1 6.09652ZM12.7615 4.08202C12.7615 4.21462 12.7088 4.3418 12.6151 4.43557C12.5213 4.52934 12.3941 4.58202 12.2615 4.58202H3.73901C3.60641 4.58202 3.47923 4.52934 3.38546 4.43557C3.29169 4.3418 3.23901 4.21462 3.23901 4.08202C3.23901 3.94941 3.29169 3.82223 3.38546 3.72846C3.47923 3.63469 3.60641 3.58202 3.73901 3.58202H5.28901C5.44744 3.58244 5.60035 3.52391 5.718 3.41781C5.83565 3.31172 5.90962 3.16564 5.92551 3.00802C5.96241 2.63826 6.13564 2.29548 6.41146 2.04647C6.68728 1.79746 7.04592 1.66005 7.41751 1.66102H8.58251C8.95411 1.66005 9.31275 1.79746 9.58857 2.04647C9.86438 2.29548 10.0376 2.63826 10.0745 3.00802C10.0904 3.16564 10.1644 3.31172 10.282 3.41781C10.3997 3.52391 10.5526 3.58244 10.711 3.58202H12.261C12.3936 3.58202 12.5208 3.63469 12.6146 3.72846C12.7083 3.82223 12.761 3.94941 12.761 4.08202H12.7615ZM6.79351 3.58202H9.20751C9.14181 3.43189 9.09884 3.27281 9.08001 3.11002C9.06763 2.98677 9.00993 2.87251 8.91811 2.78937C8.82629 2.70623 8.70688 2.66014 8.58301 2.66002H7.41801C7.29415 2.66014 7.17474 2.70623 7.08291 2.78937C6.99109 2.87251 6.9334 2.98677 6.92101 3.11002C6.90203 3.27283 6.85939 3.43191 6.79351 3.58202ZM7.29701 11.1575V6.90002C7.29701 6.76741 7.24434 6.64023 7.15057 6.54646C7.0568 6.45269 6.92962 6.40002 6.79701 6.40002C6.66441 6.40002 6.53723 6.45269 6.44346 6.54646C6.34969 6.64023 6.29701 6.76741 6.29701 6.90002V11.1595C6.29701 11.2921 6.34969 11.4193 6.44346 11.5131C6.53723 11.6068 6.66441 11.6595 6.79701 11.6595C6.92962 11.6595 7.0568 11.6068 7.15057 11.5131C7.24434 11.4193 7.29701 11.2921 7.29701 11.1595V11.1575ZM9.70401 11.1575V6.90002C9.70401 6.76741 9.65133 6.64023 9.55757 6.54646C9.4638 6.45269 9.33662 6.40002 9.20401 6.40002C9.07141 6.40002 8.94423 6.45269 8.85046 6.54646C8.75669 6.64023 8.70401 6.76741 8.70401 6.90002V11.1595C8.70401 11.2921 8.75669 11.4193 8.85046 11.5131C8.94423 11.6068 9.07141 11.6595 9.20401 11.6595C9.33662 11.6595 9.4638 11.6068 9.55757 11.5131C9.65133 11.4193 9.70401 11.2921 9.70401 11.1595V11.1575Z"
                                            fill="#fff" />
                                </svg>
                                </div>
                                </span>
                                <span>
					<div class="action-btn">
					    <svg width="16" height="16" viewBox="0 0 16 16" fill="none" xmlns="http://www.w3.org/2000/svg">
                            <path d="M8 3.5C4.75 3.5 2.015 5.4425 0.5 8.25C2.015 11.0575 4.75 13 8 13C11.25 13 13.985 11.0575 15.5 8.25C13.985 5.4425 11.25 3.5 8 3.5ZM8 11.125C6.2075 11.125 4.75 9.6675 4.75 7.875C4.75 6.0825 6.2075 4.625 8 4.625C9.7925 4.625 11.25 6.0825 11.25 7.875C11.25 9.6675 9.7925 11.125 8 11.125ZM8 6C7.035 6 6.25 6.785 6.25 7.75C6.25 8.715 7.035 9.5 8 9.5C8.965 9.5 9.75 8.715 9.75 7.75C9.75 6.785 8.965 6 8 6Z" fill="#fff"/>
                        </svg>
					</div>
					</span>
                                
                            </div>
                        </td>
                        <td>
                            <div class="d-flex">
                                <span>
                                    <div id="Qr-code" onClick="getOcChartDetail('<%=ocChartData.getOcChartId()%>')" class="action-btn">
                                <svg width="40px" height="20px" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
	                        <path d="M12.5 4V17M12.5 17L7 12.2105M12.5 17L18 12.2105" stroke="#fff" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"></path>
	                        <path d="M6 21H19" stroke="#fff" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"></path>
                               </svg>
                                    </div>
                                </span>
                            </div>
                        </td>
                   </tr>
                <%
                counter++;
            }}catch(Exception e){
            }
        %>
        </tbody>
     </table>
     <script type="text/javascript">
         $(document).ready(function() {
             $('#ocCharts').DataTable();
         });

         /*for delete row code by ritika thapliyal*/
        function deleteRowInOcChart(counter,ocChartId){
            $
            .ajax({
                type : "POST",
                url : "${deleteRowInOcChartUrl}",
                data : {
                    "<portlet:namespace/>ocChartId" : ocChartId,
                },
                success : function(data) {
                	window.location.reload();
                },
                error : function(data) {
                },
            });
        }

        $("#add-new").click(function () {
             $
                        .ajax({
                            type : "POST",
                            url : "${addOcChartUrl}",
                            data : {

                            },
                            success : function(data) {
                                $('#content-box').html(data)
                            },
                            error : function(data) {
                            },
                        });
        });
        
        /*for Edit form data code by ritika thapliyal*/
        function editFormDataInOcChart(counter,ocChartId){
            $
            .ajax({
                type : "POST",
                url : "${editFormDataInOcChartUrl}",
                data : {
                    "<portlet:namespace/>ocChartId" : ocChartId,
                },
                success : function(data) {
                	$('#content-box').html(data)
                },
                error : function(data) {
                },
            });
        }
        function getOcChartDetail(ocChartId) {
            var qrURL="<%=showQRCodeUrl.toString()%>"+"&<portlet:namespace/>ocChartId="+ocChartId;
            window.open(qrURL);
    	}
     </script>
</div>
