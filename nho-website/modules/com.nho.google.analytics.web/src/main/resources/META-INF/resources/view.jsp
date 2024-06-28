<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="com.google.gson.Gson" %>
<portlet:defineObjects />

<%
    List<Map<String, Object>> analyticsData = (List<Map<String, Object>>) request.getAttribute("analyticsData");
    System.out.print("analyticsData***********"+analyticsData);
    Gson gson = new Gson();
    String jsonData = gson.toJson(analyticsData);
%>

<!DOCTYPE html>
<html>
<head>
    <title>Google Analytics Active Users by Country</title>
    <!-- Include amCharts library -->
    <script src="https://cdn.amcharts.com/lib/4/core.js"></script>
    <script src="https://cdn.amcharts.com/lib/4/charts.js"></script>
    <script src="https://cdn.amcharts.com/lib/4/themes/animated.js"></script>
</head>
<body>
    <div id="chartdiv" style="width: 100%; height: 500px;"></div>

    <script>
        // Parse JSON data passed from the portlet
        var analyticsData = <%= jsonData %>;

        // Use amCharts to render the chart
        am4core.ready(function() {
            // Themes begin
            am4core.useTheme(am4themes_animated);
            // Themes end

            // Create chart instance
            var chart = am4core.create("chartdiv", am4charts.XYChart);

            // Add data
            chart.data = analyticsData;

            // Create axes
            var categoryAxis = chart.xAxes.push(new am4charts.CategoryAxis());
            categoryAxis.dataFields.category = "country";
            categoryAxis.title.text = "Country";

            var valueAxis = chart.yAxes.push(new am4charts.ValueAxis());
            valueAxis.title.text = "Active Users";

            // Create series
            var series = chart.series.push(new am4charts.ColumnSeries());
            series.dataFields.valueY = "activeUsers";
            series.dataFields.categoryX = "country";
            series.name = "Active Users";
            series.columns.template.tooltipText = "{categoryX}: [bold]{valueY}[/]";
            series.columns.template.fillOpacity = .8;

            var columnTemplate = series.columns.template;
            columnTemplate.strokeWidth = 2;
            columnTemplate.strokeOpacity = 1;

        });
    </script>
</body>
</html>
