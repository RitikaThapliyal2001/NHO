<%@ include file="/init.jsp" %>
<portlet:resourceURL var="fetchActiveUserCountUrl" id="fetch/active/user/count"></portlet:resourceURL>
<script>
$(document).ready(function () {
    fetchActiveUserCount();
});
 
 
function fetchActiveUserCount() {
    debugger;
    var registrationNum = 1;

    $.ajax({
        type: "POST",
        url: '${fetchActiveUserCountUrl}',
        data: {
            "<portlet:namespace/>registrationNum": registrationNum,
        },
        success: function (data) {
            debugger;
            var result = data.APP_DATA;
            var response = result["apiResponse"];

            // Step 1: Parse apiResponse if it's a string
            if (typeof response === 'string') {
                response = JSON.parse(response);
            }

            // Step 2: Extract and parse 'activeUsersByCountry'
            var activeUsersByCountry = response["activeUsersByCountry"];
            if (typeof activeUsersByCountry === 'string') {
                activeUsersByCountry = JSON.parse(activeUsersByCountry);
            }

            var rows = activeUsersByCountry.rows || [];

            // Step 3: Calculate total active users
            var totalActiveUsers = rows.reduce((sum, row) => {
                var value = parseInt(row.metricValues[0].value || '0', 10);
                return sum + value;
            }, 0);

            console.log("Total Active Users:", totalActiveUsers);

            // Optional: Display result in the HTML
            $("#total-active-users").text("Total Active Users: " + totalActiveUsers);
        },
        error: function (data) {
            console.error("Error fetching active user count", data);
        }
    });
}


</script>


