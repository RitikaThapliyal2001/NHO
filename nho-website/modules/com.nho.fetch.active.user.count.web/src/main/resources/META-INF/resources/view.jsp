<%@ include file="/init.jsp" %>
<portlet:resourceURL var="fetchActiveUserCountUrl" id="fetch/active/user/count"></portlet:resourceURL>

<div id="total-active-users">Total Active Users: </div>

<script>
$(document).ready(function () {
    fetchActiveUserCount();
});

function fetchActiveUserCount() {
    var registrationNum = 1;

    $.ajax({
        type: "POST",
        url: '${fetchActiveUserCountUrl}',
        data: {
            "<portlet:namespace/>registrationNum": registrationNum,
        },
        success: function (data) {
            var result = data.APP_DATA;
            var response = result.apiResponse;

            if (typeof response === 'string') {
                response = JSON.parse(response);
            }

            const totalActiveUsers = response.activeUsers;

            document.getElementById("total-active-users").innerText = "Total Active Users: " + totalActiveUsers;
        },
        error: function (data) {
            console.error("Error fetching active user count", data);
            document.getElementById("total-active-users").innerText = "Total Active Users: Error loading data";
        }
    });
}
</script>
