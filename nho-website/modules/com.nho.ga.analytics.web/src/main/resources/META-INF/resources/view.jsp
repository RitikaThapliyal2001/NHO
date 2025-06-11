<%@ include file="/init.jsp" %>
<script src="https://cdn.amcharts.com/lib/5/index.js"></script>
<script src="https://cdn.amcharts.com/lib/5/xy.js"></script>
<script src="https://cdn.amcharts.com/lib/5/themes/Animated.js"></script>
<script src="https://cdn.amcharts.com/lib/5/themes/Responsive.js"></script>
<script src="https://cdn.amcharts.com/lib/5/percent.js"></script>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
<link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&display=swap" rel="stylesheet">

<style>
:root {
  --primary-color: #4361ee;
  --secondary-color: #3f37c9;
  --accent-color: #4895ef;
  --light-color: #f8f9fa;
  --dark-color: #212529;
  --success-color: #4cc9f0;
  --warning-color: #f8961e;
  --danger-color: #f72585;
  --border-radius: 8px;
  --box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
  --transition: all 0.3s ease;
}

body {
  background-color: #f5f7fa;
  color: var(--dark-color);
}

.dt-containerr .dt-layout-row:first-child {
  display: flex;
  justify-content: space-between;
  padding: 12px 16px;
  background-color: #f9f9f9;
  border-bottom: 1px solid #ddd;
  flex-wrap: wrap;
  gap: 10px;
}

/* Style entries selector */
.dt-container .dt-length {
  display: flex;
  font-size: 14px;
  gap: 8px;
}

.dt-container .dt-length label {
  margin: 0;
  font-weight: 500;
  color: #333;
  text-wrap-mode: nowrap;
  align-items: normal !important;
}

.dt-container .dt-length select {
  padding: 4px 8px;
  font-size: 14px;
  border: 1px solid #ccc;
  border-radius: 4px;
  margin-bottom:0px !important;
  
}
.dt-layout-row label{
margin-bottom:0px !important;
}

/* Style search box */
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
table.dataTable th.dt-type-numeric, table.dataTable th.dt-type-date, table.dataTable td.dt-type-numeric, table.dataTable td.dt-type-date{
text-align: left !important;
}

.header {
  align-items: center;
  margin-bottom: 24px;
  padding-bottom: 16px;
  border-bottom: 1px solid #e9ecef;
}

.header h1 {
  font-size: 24px;
  font-weight: 600;
  color: var(--dark-color);
  margin: 15px 0px;
}

.date-filter {
  background: white;
  padding: 16px;
  border-radius: var(--border-radius);
  box-shadow: var(--box-shadow);
  display: flex;
  align-items: center;
  gap: 20px;
  justify-content: space-between;
}

.date-filter-group {
  display: flex;
  align-items: center;
  gap: 70px;
}

.date-filter label {
  font-size: 14px;
  font-weight: 500;
  color: #495057;
  margin-bottom: 4px;
}

.date-filter input {
  padding: 8px 12px;
  border: 1px solid #ced4da;
  border-radius: var(--border-radius);
  font-size: 14px;
  transition: var(--transition);
}

.date-filter input:focus {
  outline: none;
  border-color: var(--primary-color);
  box-shadow: 0 0 0 3px rgba(67, 97, 238, 0.2);
}

.toggle-view-btn {
  background: var(--primary-color);
  color: white;
  border: none;
  padding: 8px 16px;
  border-radius: var(--border-radius);
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 8px;
  transition: var(--transition);
  font-weight: 500;
}

.toggle-view-btn:hover {
  background: var(--secondary-color);
  transform: translateY(-1px);
}
.table table-striped dataTable{
width:100% !important;
}

.table.dataTable{
width:100% !important;
}
/* Metrics Grid */
.metrics-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
  margin-bottom: 24px;
}

.metric-card {
  background: white;
  border-radius: var(--border-radius);
  padding: 20px;
  box-shadow: var(--box-shadow);
  transition: var(--transition);
  text-align: center;
}

.metric-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 6px 12px rgba(0, 0, 0, 0.1);
}

.metric-card h3 {
  font-size: 14px;
  font-weight: 500;
  color: #6c757d;
  margin: 0 0 12px 0;
  text-transform: uppercase;
  letter-spacing: 0.5px;
}

.metric-value {
  font-size: 28px;
  font-weight: 700;
  color: var(--dark-color);
  margin: 0;
}

.metric-trend {
  display: flex;
  align-items: center;
  justify-content: center;
  margin-top: 8px;
  font-size: 12px;
}

.trend-up {
  color: #2ecc71;
}

.trend-down {
  color: #e74c3c;
}

/* Charts Grid */
.charts-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
  margin-bottom: 20px;
}

.chart-card {
  background: white;
  border-radius: var(--border-radius);
  padding: 20px;
  box-shadow: var(--box-shadow);
}

.chart-card h3 {
  font-size: 16px;
  font-weight: 600;
  margin: 0 0 16px 0;
  color: var(--dark-color);
}

#semichartdiv, #chartdiv, #sidechartdiv, #piechartdiv, #legendpiechartdiv {
  width: 100%;
  height: 350px;
}

.full-width-chart {
  grid-column: span 1;
}

#tableRow {
  display: none;
}

.card {
  box-shadow: 0 4px 8px 0 rgba(0, 0, 0, 0.2), 0 6px 20px 0 rgba(0, 0, 0, 0.19);
  padding: 15px;
  border-radius: 8px;
  margin-bottom: 20px;
}

.card-heading {
  padding: 15px;
  font-weight: bold;
}

/* Responsive */
@media (max-width: 1200px) {
  .metrics-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .charts-grid {
    grid-template-columns: 1fr;
  }
  
  .full-width-chart {
    grid-column: span 1;
  }
}

@media (max-width: 768px) {
  .metrics-grid {
    grid-template-columns: 1fr;
  }
  
  .date-filter {
    flex-direction: column;
    align-items: flex-start;
  }
  
  .header {
    flex-direction: column;
    align-items: flex-start;
    gap: 16px;
  }
}

/* AMCharts customizations */
.am5-label {
  font-size: 12px !important;
  overflow: hidden;
  white-space: nowrap;
  text-overflow: ellipsis;
  max-width: 80px;
}

/* No data message */
.no-data-message {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 100%;
  color: #6c757d;
  text-align: center;
  padding: 20px;
}

.no-data-message img {
  width: 200px;
  opacity: 0.7;
  margin-bottom: 16px;
}

.no-data-message p {
  font-size: 16px;
  margin: 0;
}

</style>

<div class="dashboard-container">
  <div class="header">
    <h1>Google Analytics Dashboard</h1>
    <div class="date-filter">
      <div class="date-filter-group">
        <div class="form-group">
          <label for="start-date">Start Date</label>
          <input type="date" class="form-control" id="start-date" placeholder="DD-MM-YYYY"/>
        </div>
        <div class="form-group">
          <label for="end-date">End Date</label>
          <input type="date" id="end-date" class="form-control" placeholder="DD-MM-YYYY" onchange="getStartDateAndEndDate()"/>
        </div>
      </div>
      <button class="toggle-view-btn" onclick="toggleDivs()" id="viewBtn">
        <i class="fa-solid fa-table"></i>
        <span>Table View</span>
      </button>
    </div>
  </div>

  <div id="cardRow">
    <!-- Metrics Overview -->
    <div class="metrics-grid">
      <div class="metric-card">
        <h3>Pageviews</h3>
        <p class="metric-value" id="pageviewsCount">0</p>
        <div class="metric-trend">
          <i class="fas fa-arrow-up trend-up"></i>
          <span>12% from last period</span>
        </div>
      </div>
      <div class="metric-card">
        <h3>Sessions</h3>
        <p class="metric-value" id="sessionsCount">0</p>
        <div class="metric-trend">
          <i class="fas fa-arrow-up trend-up"></i>
          <span>8% from last period</span>
        </div>
      </div>
      <div class="metric-card">
        <h3>Active Users</h3>
        <p class="metric-value" id="activeUsers">0</p>
        <div class="metric-trend">
          <i class="fas fa-arrow-down trend-down"></i>
          <span>3% from last period</span>
        </div>
      </div>
    </div>

    <!-- Charts Grid -->
    <div class="charts-grid">
      <div class="chart-card">
        <h3>Active User In Last 30 Minutes by Country</h3>
        <div id="legendpiechartdiv"></div>
      </div>
      <div class="chart-card">
        <h3>Active user count by Country</h3>
        <div id="piechartdiv"></div>
      </div>
      <div class="chart-card">
        <h3>Active user count by Gender</h3>
        <div id="sidechartdiv"></div>
      </div>
      <div class="chart-card full-width-chart">
        <h3>Active User By City</h3>
        <div id="semichartdiv"></div>
      </div>
    </div>
  </div>

  <div id="tableRow" class="hide">
    <div class="row">
      <div class="col-12">
        <div class="card">
          <div class="card-heading"><h5>Active User By City</h5></div>
          <div id="newdiv">
            <table id="data-table" class="table table-striped">
              <thead>
                <tr>
                  <th>Serial Number</th>
                  <th>City</th>
                  <th>Active User</th>
                </tr>
              </thead>
              <tbody>
                <!-- Data rows will be inserted here dynamically -->
              </tbody>
            </table>
          </div>
        </div>
      </div>
      <div class="col-12">
        <div class="card">
          <div class="card-heading"><h5>Active User By Country</h5></div>
          <div id="newdiv">
            <table id="data-table-in-country" class="table table-striped">
              <thead>
                <tr>
                  <th>Serial Number</th>
                  <th>Country</th>
                  <th>Active User</th>
                </tr>
              </thead>
              <tbody>
                <!-- Data rows will be inserted here dynamically -->
              </tbody>
            </table>
          </div>
        </div>
      </div>
      <div class="col-12">
        <div class="card">
          <div class="card-heading"><h5>Active User In Last 30 Minutes by Country</h5></div>
          <div id="newdiv">
            <table id="data-table-in-country-last-30-min" class="table table-striped">
              <thead>
                <tr>
                  <th>Serial Number</th>
                  <th>Country</th>
                  <th>Active User in last 30 minutes</th>
                </tr>
              </thead>
              <tbody>
                <!-- Data rows will be inserted here dynamically -->
              </tbody>
            </table>
          </div>
        </div>
      </div>
    </div>
  </div>
</div>

<link rel="stylesheet" type="text/css" href="https://cdn.datatables.net/2.0.7/css/dataTables.dataTables.css">
<script type="text/javascript" src="https://cdn.datatables.net/2.0.7/js/dataTables.js"></script>
<script src="https://cdn.ckeditor.com/ckeditor5/41.3.1/classic/ckeditor.js"></script>
<script>
function isDateSelected() {
	debugger;
    const startDate = document.getElementById('start-date').value;
    const endDate = document.getElementById('end-date').value;
    return startDate !== "" && endDate !== "";
}

function showNoDateMessage(divId) {
    const container = document.getElementById(divId);
    container.innerHTML = `
      <div class="no-data-message">
        <img src="/documents/d/guest/2953962-1-" alt="No data illustration">
        <p>Please select Start date and End date</p>
      </div>
    `;
}

$(document).ready(function() {
	debugger;
    $('#data-table').DataTable();
    $('#data-table-in-country').DataTable();
    $('#data-table-in-country-last-30-min').DataTable();
    getCountOfActiveUserByCountry();
    getCountOfActiveUserByCity();
    getActiveUsersByCountryLast30Minutes();
    getActiveUsersByGender();
  /*   fetchActiveUsers();
    fetchSessionsCount();
    fetchPageviewsCount(); */
    activeUserByCitydPopulateIntoTable();
    activeUserByCountryPopulateIntoTable();
    activeUserOfCountryLast30MinPopulateIntoTable(); 
});

am5.ready(function() {

// Create root element
// https://www.amcharts.com/docs/v5/getting-started/#Root_element
var root = am5.Root.new("chartdiv");

const myTheme = am5.Theme.new(root);

myTheme.rule("AxisLabel", ["minor"]).setAll({
  dy:1
});

myTheme.rule("AxisLabel").setAll({
  fontSize:"0.9em"
});


// Set themes
// https://www.amcharts.com/docs/v5/concepts/themes/
root.setThemes([
  am5themes_Animated.new(root),
  myTheme,
  am5themes_Responsive.new(root)
]);


// Create chart
// https://www.amcharts.com/docs/v5/charts/xy-chart/
var chart = root.container.children.push(am5xy.XYChart.new(root, {
  wheelX: "panX",
  wheelY: "zoomX",
  pinchZoomX: true,
  paddingLeft: 0
}));


// Add cursor
// https://www.amcharts.com/docs/v5/charts/xy-chart/cursor/
var cursor = chart.set("cursor", am5xy.XYCursor.new(root, {
  behavior: "none"
}));
cursor.lineY.set("visible", false);

// Generate random data
var date = new Date();
date.setHours(0, 0, 0, 0);
var value = 100;

function generateData() {
  value = Math.round((Math.random() * 10 - 5) + value);
  am5.time.add(date, "day", 1);
  return {
    date: date.getTime(),
    value: value
  };
}

function generateDatas(count) {
  var data = [];
  for (var i = 0; i < count; ++i) {
    data.push(generateData());
  }
  return data;
}


// Create axes
// https://www.amcharts.com/docs/v5/charts/xy-chart/axes/
var xAxis = chart.xAxes.push(am5xy.DateAxis.new(root, {
  maxDeviation: 0.2,
  baseInterval: {
    timeUnit: "day",
    count: 1
  },
  renderer: am5xy.AxisRendererX.new(root, {
    minorGridEnabled: true,
    minorLabelsEnabled: true
  }),
  tooltip: am5.Tooltip.new(root, {})
}));

xAxis.set("minorDateFormats", {
  "day":"dd",
  "month":"MMM"
});

var yAxis = chart.yAxes.push(am5xy.ValueAxis.new(root, {
  renderer: am5xy.AxisRendererY.new(root, {
    pan: "zoom"
  })
}));


// Add series
// https://www.amcharts.com/docs/v5/charts/xy-chart/series/
var series = chart.series.push(am5xy.LineSeries.new(root, {
  name: "Series",
  xAxis: xAxis,
  yAxis: yAxis,
  valueYField: "value",
  valueXField: "date",
  tooltip: am5.Tooltip.new(root, {
    labelText: "{valueY}"
  })
}));

series.bullets.push(function() {
  var graphics = am5.Circle.new(root, {
    radius: 4,
    interactive: true,
    cursorOverStyle: "ns-resize",
    stroke: series.get("stroke"),
    fill: am5.color(0xffffff)
  });

  return am5.Bullet.new(root, {
    sprite: graphics
  });
});

// Add scrollbar
// https://www.amcharts.com/docs/v5/charts/xy-chart/scrollbars/
chart.set("scrollbarX", am5.Scrollbar.new(root, {
  orientation: "horizontal"
}));

// manipulating with mouse code
var isDown = false;

// register down
chart.plotContainer.events.on("pointerdown", function() {
  isDown = true;
})
// register up
chart.plotContainer.events.on("globalpointerup", function() {
  isDown = false;
})

chart.plotContainer.events.on("globalpointermove", function(e) {
  // if pointer is down
  if (isDown) {
    // get tooltip data item 
    var tooltipDataItem = series.get("tooltipDataItem");
    if (tooltipDataItem) {
      if (e.originalEvent) {

        var position = yAxis.coordinateToPosition(chart.plotContainer.toLocal(e.point).y);
        var value = yAxis.positionToValue(position);
        // need to set bot working and original value
        tooltipDataItem.set("valueY", value);
        tooltipDataItem.set("valueYWorking", value);
      }
    }
  }
})

chart.plotContainer.children.push(am5.Label.new(root, {
  x: am5.p100,
  centerX: am5.p100,
  text: "Click and move mouse anywhere on plot area to change the graph"
}))

// Set data
var data = generateDatas(40);
series.data.setAll(data);


// Make stuff animate on load
// https://www.amcharts.com/docs/v5/concepts/animations/
series.appear(1000);
chart.appear(1000, 100);

}); // end am5.ready()

/* fetch activeUsersByCountry */
function getStartDateAndEndDate(){
	getCountOfActiveUserByCountry();
	getCountOfActiveUserByCity();
	getActiveUsersByCountryLast30Minutes();
	getActiveUsersByGender();
	fetchActiveUsers();
	fetchSessionsCount();
	fetchPageviewsCount(); 
	activeUserByCitydPopulateIntoTable();
	activeUserByCountryPopulateIntoTable();
	activeUserOfCountryLast30MinPopulateIntoTable();
}
function getCountOfActiveUserByCountry() {
	debugger;
	   if (!isDateSelected()) {
	        showNoDateMessage('piechartdiv');
	        return;
	    }
	   document.getElementById('piechartdiv').innerHTML = "";
	  const startDate = $("#start-date").val();
	  const endDate = $("#end-date").val();
	  const apiEndpoint = 'https://nho.giksindia.com/o/nho-headless/ga4/activeUsersByCountry?' + 'startDate=' + startDate + '&endDate=' + endDate;
	  const authHeader = 'Basic ' + btoa('nho@liferay.com' + ':' + 'Giks@2017');

	  fetch(apiEndpoint, {
	    headers: {
	      'Authorization': authHeader
	    }
	  })
	  .then(response => {
	    if (!response.ok) {
	      return response.text().then(text => {
	        throw new Error(`Network response was not ok: ${response.status} - ${response.statusText} - ${text}`);
	      });
	    }
	    return response.json();
	  })
	  .then(data => {
	    let activeUsersByCountry = data.activeUsersByCountry;
	    if (typeof activeUsersByCountry === 'string') {
	      activeUsersByCountry = JSON.parse(activeUsersByCountry);
	    }

	    if (!activeUsersByCountry.rows) {
	      throw new Error('Unexpected data format: ' + JSON.stringify(activeUsersByCountry));
	    }

	    // Map data and sort by activeUsers in descending order
	    const dataArray = activeUsersByCountry.rows.map(row => ({
	      country: row.dimensionValues[0].value,
	      activeUsers: row.metricValues[0].value ? parseInt(row.metricValues[0].value) : 0 // Validate data
	    })).sort((a, b) => b.activeUsers - a.activeUsers);

	    // Take top 10 entries or less if there are fewer than 10
	    const top10Data = dataArray.slice(0, 10);

	    console.log(top10Data);

	    // Create root element
	    var root = am5.Root.new("piechartdiv");

	    // Set themes
	    root.setThemes([
	      am5themes_Animated.new(root)
	    ]);

	    // Create chart
	    var chart = root.container.children.push(
	      am5percent.PieChart.new(root, {
	        endAngle: 270
	      })
	    );

	    // Create series
	    var series = chart.series.push(
	      am5percent.PieSeries.new(root, {
	        valueField: "activeUsers",
	        categoryField: "country",
	        endAngle: 270
	      })
	    );

	    series.states.create("hidden", {
	      endAngle: -90
	    });

	    // Set data to top 10 entries
	    series.data.setAll(top10Data);

	    series.appear(1000, 100);
	  })
	  .catch(error => {
	    console.error('Error fetching active users by country:', error);
	  });
	}


/*Active User In Last 30 Minutes by Country  */	
function getActiveUsersByCountryLast30Minutes() {
   if (!isDateSelected()) {
        showNoDateMessage('legendpiechartdiv');
        return;
    }
   document.getElementById('legendpiechartdiv').innerHTML = "";
  const startDate = $("#start-date").val();
  const endDate = $("#end-date").val();
  const apiEndpoint = 'https://nho.giksindia.com/o/nho-headless/ga4/activeUsersByCountryLast30Minutes?' + 'startDate=' + startDate + '&endDate=' + endDate;
  const authHeader = 'Basic ' + btoa('nho@liferay.com' + ':' + 'Giks@2017');

  fetch(apiEndpoint, {
    headers: {
      'Authorization': authHeader
    }
  })
  .then(response => {
    if (!response.ok) {
      return response.text().then(text => {
        throw new Error(`Network response was not ok: ${response.status} - ${response.statusText} - ${text}`);
      });
    }
    return response.json();
  })
  .then(data => {
    let activeUsersByCountryLast30Minutes = data.activeUsersByCountryLast30Minutes;
    if (typeof activeUsersByCountryLast30Minutes === 'string') {
      activeUsersByCountryLast30Minutes = JSON.parse(activeUsersByCountryLast30Minutes);
    }

    if (!activeUsersByCountryLast30Minutes.rows) {
      throw new Error('Unexpected data format: ' + JSON.stringify(activeUsersByCountryLast30Minutes));
    }

    // Map data and sort by activeUsers in descending order
    const dataArray = activeUsersByCountryLast30Minutes.rows.map(row => ({
      country: row.dimensionValues[0].value,
      activeUsers: row.metricValues[0].value ? parseInt(row.metricValues[0].value) : 0 // Validate data
    })).sort((a, b) => b.activeUsers - a.activeUsers);

    // Take top 10 entries or less if there are fewer than 10
    const top10Data = dataArray.slice(0, 10);

    console.log(top10Data);

    // Create root element
    var root = am5.Root.new("legendpiechartdiv");

    // Set themes
    root.setThemes([
      am5themes_Animated.new(root)
    ]);

    // Create chart
    var chart = root.container.children.push(am5percent.PieChart.new(root, {
      layout: root.verticalLayout
    }));

    // Create series
    var series = chart.series.push(am5percent.PieSeries.new(root, {
      valueField: "activeUsers",
      categoryField: "country"
    }));

    // Set data to top 10 entries
    series.data.setAll(top10Data);

    // Create legend
    var legend = chart.children.push(am5.Legend.new(root, {
      centerX: am5.percent(50),
      x: am5.percent(50),
      marginTop: 15,
      marginBottom: 15
    }));

    legend.data.setAll(series.dataItems);

    // Play initial series animation
    series.appear(1000, 100);
  })
  .catch(error => {
    console.error('Error fetching active users by CountryLast30Minutes:', error);
  });
}

/*show Active User By Gender*/
function getActiveUsersByGender() {
	  if (!isDateSelected()) {
	        showNoDateMessage('sidechartdiv');
	        return;
	    }
	  document.getElementById('sidechartdiv').innerHTML = "";
	  const startDate = $("#start-date").val();
	  const endDate = $("#end-date").val();
	  const apiEndpoint = 'https://nho.giksindia.com/o/nho-headless/ga4/activeUsersByGender?' + 'startDate=' + startDate + '&endDate=' + endDate;
	  const authHeader = 'Basic ' + btoa('nho@liferay.com' + ':' + 'Giks@2017');
	 
	  fetch(apiEndpoint, {
	    headers: {
	      'Authorization': authHeader
	    }
	  })
	    .then(response => response.json())
	    .then(data => {
	      const total = (data.male || 0) + (data.female || 0) + (data.unknown || 0);
	 
	      // Clear previous chart or message
	      document.getElementById("sidechartdiv").innerHTML = "";
	 
	      if (total === 0) {
	        // Show "No data" message
	        const msg = document.createElement("div");
	        msg.innerText = "No active users by gender for selected date range.";
	        msg.style.textAlign = "center";
	        msg.style.marginTop = "100px";
	        msg.style.color = "#555";
	        msg.style.fontSize = "16px";
	        document.getElementById("sidechartdiv").appendChild(msg);
	        return;
	      }
	 
	      // Prepare data for AMCharts
	      const chartData = [];
	 
	      if (data.male > 0) {
	        chartData.push({ gender: "Male", value: data.male });
	      }
	      if (data.female > 0) {
	        chartData.push({ gender: "Female", value: data.female });
	      }
	      if (data.unknown > 0) {
	        chartData.push({ gender: "Unknown", value: data.unknown });
	      }
	 
	      // Create root element
	      var root = am5.Root.new("sidechartdiv");
	 
	      // Set themes
	      root.setThemes([am5themes_Animated.new(root)]);
	 
	      // Create chart
	      var chart = root.container.children.push(
	        am5percent.PieChart.new(root, {
	          layout: root.verticalLayout
	        })
	      );
	 
	      // Create series
	      var series = chart.series.push(
	        am5percent.PieSeries.new(root, {
	          name: "Gender",
	          categoryField: "gender",
	          valueField: "value",
	          legendLabelText: "{category}",
	          legendValueText: "{value}"
	        })
	      );
	 
	      series.data.setAll(chartData);
	 
	      // Add legend
	      var legend = chart.children.push(
	        am5.Legend.new(root, {
	          centerX: am5.percent(50),
	          x: am5.percent(50),
	          layout: root.horizontalLayout
	        })
	      );
	 
	      legend.data.setAll(series.dataItems);
	    })
	    .catch(error => {
	      console.error("Failed to fetch gender data:", error);
	    });
	}




// semicircle
/*get count by city   */
function getCountOfActiveUserByCity() {
	  if (!isDateSelected()) {
	        showNoDateMessage('semichartdiv');
	        return;
	    }
	  document.getElementById('semichartdiv').innerHTML = "";
  const startDate = $("#start-date").val();
  const endDate = $("#end-date").val();
  const apiEndpoint = 'https://nho.giksindia.com/o/nho-headless/ga4/activeUsersByCity?' + 'startDate=' + startDate + '&endDate=' + endDate;
  const authHeader = 'Basic ' + btoa('nho@liferay.com' + ':' + 'Giks@2017');

  fetch(apiEndpoint, {
    headers: {
      'Authorization': authHeader
    }
  })
  .then(response => {
    if (!response.ok) {
      return response.text().then(text => {
        throw new Error(`Network response was not ok: ${response.status} - ${response.statusText} - ${text}`);
      });
    }
    return response.json();
  })
  .then(data => {
    let activeUsersByCity = data.activeUsersByCity;
    if (typeof activeUsersByCity === 'string') {
      activeUsersByCity = JSON.parse(activeUsersByCity);
    }

    if (!activeUsersByCity.rows) {
      throw new Error('Unexpected data format: ' + JSON.stringify(activeUsersByCity));
    }

    // Map data and sort by activeUsers in descending order
    const dataArray = activeUsersByCity.rows.map(row => {
      const fullCityName = row.dimensionValues[0].value;
      const shortCityName = fullCityName.length > 4 ? fullCityName.substring(0, 4) + '.' : fullCityName; // Shorten city names
      return {
        city: shortCityName,
        fullCity: fullCityName, // Store full name for tooltip
        activeUsers: row.metricValues[0].value ? parseInt(row.metricValues[0].value) : 0 // Validate data
      };
    }).sort((a, b) => b.activeUsers - a.activeUsers);

    // Take top 10 entries or less if there are fewer than 10
    const top10Data = dataArray.slice(0, 10);

    console.log(top10Data);

    var root = am5.Root.new("semichartdiv");

    // Set themes
    root.setThemes([
      am5themes_Animated.new(root)
    ]);

    // Create chart
    var chart = root.container.children.push(am5percent.PieChart.new(root, {
      startAngle: 180,
      endAngle: 360,
      layout: root.verticalLayout,
      innerRadius: am5.percent(50)
    }));

    // Create series
    var series = chart.series.push(am5percent.PieSeries.new(root, {
      startAngle: 180,
      endAngle: 360,
      valueField: "activeUsers",
      categoryField: "city",
      alignLabels: false
    }));

    series.states.create("hidden", {
      startAngle: 180,
      endAngle: 180
    });

    series.slices.template.setAll({
      cornerRadius: 5,
      tooltipText: "{fullCity}: {value}"
    });

    series.labels.template.setAll({
      textType: "circular",
      radius: 10,
      inside: true,
      maxWidth: 40, // Ensuring text does not overlap
      oversizedBehavior: "truncate"
    });

    series.ticks.template.setAll({
      forceHidden: true
    });

    // Set data to top 10 entries
    series.data.setAll(top10Data);

    series.appear(1000, 100);

    // Add a legend
    var legend = chart.children.push(am5.Legend.new(root, {
      centerX: am5.p50,
      x: am5.p50,
      y: am5.percent(95),
      verticalLayout: new am5.VerticalLayout({
        inside: true
      })
    }));

    legend.data.setAll(series.dataItems);
  })
  .catch(error => {
    console.error('Error fetching active users by city:', error);
  });
}


function fetchActiveUsers() {
	  const startDate = $("#start-date").val();
	  const endDate = $("#end-date").val();
	  const apiEndpoint = 'https://nho.giksindia.com/o/nho-headless/ga4/activeUsers?'+'startDate='+startDate+'&endDate='+endDate;
	  const authHeader = 'Basic ' + btoa('nho@liferay.com' + ':' + 'Giks@2017');
	  fetch(apiEndpoint, {
	    headers: {
	      'Authorization': authHeader
	    }
	  })
	  .then(response => {
	    if (!response.ok) {
	      return response.text().then(text => {
	        throw new Error(`Network response was not ok: ${response.status} - ${response.statusText} - ${text}`);
	      });
	    }
	    return response.json();
	  })
	  .then(data => {
	    const activeUsers = data.activeUsers;
	    document.getElementById('activeUsers').textContent = activeUsers;
	  })
	  .catch(error => {
	    console.error('Error fetching active users count:', error);
	    document.getElementById('activeUsers').textContent = 'Error fetching data';
	  });
}

function fetchSessionsCount() {
	  const startDate = $("#start-date").val();
	  const endDate = $("#end-date").val();
	  const apiEndpoint = 'https://nho.giksindia.com/o/nho-headless/ga4/sessionsCount?'+'startDate='+startDate+'&endDate='+endDate;
	  const authHeader = 'Basic ' + btoa('nho@liferay.com' + ':' + 'Giks@2017');
	  fetch(apiEndpoint, {
	    headers: {
	      'Authorization': authHeader
	    }
	  })
	  .then(response => {
	    if (!response.ok) {
	      return response.text().then(text => {
	        throw new Error(`Network response was not ok: ${response.status} - ${response.statusText} - ${text}`);
	      });
	    }
	    return response.json();
	  })
	  .then(data => {
	    const sessionsCount = data.sessionsCount;
	    document.getElementById('sessionsCount').textContent = sessionsCount;
	  })
	  .catch(error => {
	    console.error('Error fetching session count:', error);
	    document.getElementById('sessionsCount').textContent = 'Error fetching data';
	  });
}

function fetchPageviewsCount() {
	  const startDate = $("#start-date").val();
	  const endDate = $("#end-date").val();
	  const apiEndpoint = 'https://nho.giksindia.com/o/nho-headless/ga4/pageviewsCount?'+'startDate='+startDate+'&endDate='+endDate;
	  const authHeader = 'Basic ' + btoa('nho@liferay.com' + ':' + 'Giks@2017');

	  fetch(apiEndpoint, {
	    headers: {
	      'Authorization': authHeader
	    }
	  })
	  .then(response => {
	    if (!response.ok) {
	      return response.text().then(text => {
	        throw new Error(`Network response was not ok: ${response.status} - ${response.statusText} - ${text}`);
	      });
	    }
	    return response.json();
	  })
	  .then(data => {
	    const pageviewsCount = data.pageviewsCount;
	    document.getElementById('pageviewsCount').textContent = pageviewsCount;
	  })
	  .catch(error => {
	    console.error('Error fetching pageviews count:', error);
	    document.getElementById('pageviewsCount').textContent = 'Error fetching data';
	  });
}
	  
/*fetch data of API's in Tabular form*/	
	/*fetch Data of Active User by city */
function activeUserByCitydPopulateIntoTable() {
    const startDate = document.getElementById('start-date').value;
    const endDate = document.getElementById('end-date').value;
    const apiEndpoint = 'https://nho.giksindia.com/o/nho-headless/ga4/activeUsersByCity?' + 'startDate=' + startDate + '&endDate=' + endDate;
    const authHeader = 'Basic ' + btoa('nho@liferay.com' + ':' + 'Giks@2017');

    fetch(apiEndpoint, {
        headers: {
            'Authorization': authHeader
        }
    })
    .then(response => {
        if (!response.ok) {
            return response.text().then(text => {
                throw new Error(`Network response was not ok: ${response.status} - ${response.statusText} - ${text}`);
            });
        }
        return response.json();
    })
    .then(data => {
        let activeUsersByCity = data.activeUsersByCity;
        if (typeof activeUsersByCity === 'string') {
            activeUsersByCity = JSON.parse(activeUsersByCity);
        }

        if (!activeUsersByCity.rows) {
            throw new Error('Unexpected data format: ' + JSON.stringify(activeUsersByCity));
        }

        // Map data and sort by activeUsers in descending order
        const dataArray = activeUsersByCity.rows.map((row, index) => ({
            serialNo: index + 1,
            city: row.dimensionValues[0].value,
            activeUsers: row.metricValues[0].value ? parseInt(row.metricValues[0].value) : 0 // Validate data
        })).sort((a, b) => b.activeUsers - a.activeUsers);

        // Initialize DataTable or clear and repopulate
        const table = $('#data-table').DataTable();

        // Clear any existing data in the table
        table.clear();

        // Add new rows to the table
        dataArray.forEach(item => {
            table.row.add([
                item.serialNo,
                item.city,
                item.activeUsers
            ]);
        });
        // Redraw the table to reflect the new data
        table.draw();
    })
    .catch(error => {
        console.error('Error fetching active users by city:', error);
    });
}

/*fetch Data of Active User by country */
function activeUserByCountryPopulateIntoTable() {
    const startDate = document.getElementById('start-date').value;
    const endDate = document.getElementById('end-date').value;
    const apiEndpoint = 'https://nho.giksindia.com/o/nho-headless/ga4/activeUsersByCountry?' + 'startDate=' + startDate + '&endDate=' + endDate;
    const authHeader = 'Basic ' + btoa('nho@liferay.com' + ':' + 'Giks@2017');

    fetch(apiEndpoint, {
        headers: {
            'Authorization': authHeader
        }
    })
    .then(response => {
        if (!response.ok) {
            return response.text().then(text => {
                throw new Error(`Network response was not ok: ${response.status} - ${response.statusText} - ${text}`);
            });
        }
        return response.json();
    })
    .then(data => {
        let activeUsersByCountry = data.activeUsersByCountry;
        if (typeof activeUsersByCountry === 'string') {
            activeUsersByCountry = JSON.parse(activeUsersByCountry);
        }
        if (!activeUsersByCountry.rows) {
            throw new Error('Unexpected data format: ' + JSON.stringify(activeUsersByCountry));
        }
        // Map data and sort by activeUsers in descending order
        const dataArray = activeUsersByCountry.rows.map((row, index) => ({
            serialNo: index + 1,
            country: row.dimensionValues[0].value,
            activeUsers: row.metricValues[0].value ? parseInt(row.metricValues[0].value) : 0 // Validate data
        })).sort((a, b) => b.activeUsers - a.activeUsers);

        // Initialize DataTable or clear and repopulate
        const table = $('#data-table-in-country').DataTable();

        // Clear any existing data in the table
        table.clear();

        // Add new rows to the table
        dataArray.forEach(item => {
            table.row.add([
                item.serialNo,
                item.country,
                item.activeUsers
            ]);
        });
        // Redraw the table to reflect the new data
        table.draw();
    })
    .catch(error => {
        console.error('Error fetching active users by country:', error);
    });
}

/*fetch Data of Active User by last 30 min */
function activeUserOfCountryLast30MinPopulateIntoTable() {
    const startDate = document.getElementById('start-date').value;
    const endDate = document.getElementById('end-date').value;
    const apiEndpoint = 'https://nho.giksindia.com/o/nho-headless/ga4/activeUsersByCountryLast30Minutes?' + 'startDate=' + startDate + '&endDate=' + endDate;
    const authHeader = 'Basic ' + btoa('nho@liferay.com' + ':' + 'Giks@2017');

    fetch(apiEndpoint, {
        headers: {
            'Authorization': authHeader
        }
    })
    .then(response => {
        if (!response.ok) {
            return response.text().then(text => {
                throw new Error(`Network response was not ok: ${response.status} - ${response.statusText} - ${text}`);
            });
        }
        return response.json();
    })
    .then(data => {
        let activeUsersByCountryLast30Minutes = data.activeUsersByCountryLast30Minutes;
        if (typeof activeUsersByCountryLast30Minutes === 'string') {
            activeUsersByCountryLast30Minutes = JSON.parse(activeUsersByCountryLast30Minutes);
        }

        if (!activeUsersByCountryLast30Minutes.rows) {
            throw new Error('Unexpected data format: ' + JSON.stringify(activeUsersByCountryLast30Minutes));
        }
        // Map data and sort by activeUsers in descending order
        const dataArray = activeUsersByCountryLast30Minutes.rows.map((row, index) => ({
            serialNo: index + 1,
            country: row.dimensionValues[0].value,
            activeUsers: row.metricValues[0].value ? parseInt(row.metricValues[0].value) : 0 // Validate data
        })).sort((a, b) => b.activeUsers - a.activeUsers);

        // Initialize DataTable or clear and repopulate
        const table = $('#data-table-in-country-last-30-min').DataTable();

        // Clear any existing data
        table.clear();

        // Add new rows
        dataArray.forEach(item => {
            table.row.add([
                item.serialNo,
                item.country,
                item.activeUsers
            ]);
        });
        // Redraw the table to reflect the new data
        table.draw();
     })
    .catch(error => {
        console.error('Error fetching active users CountryLast30Minutes:', error);
    });
}
function toggleDivs() {
	$("#tableRow").removeClass("hide");
    var card = document.getElementById('cardRow');
    var table = document.getElementById('tableRow');
    var button = document.getElementById('viewBtn');
    var icon = button.querySelector('i');
    if (card.style.display === 'block') {
    	card.style.display = 'none';
    	table.style.display = 'block';
    	icon.className = 'fa-solid fa-id-card';
    }else {
    	card.style.display = 'block'; 
    	table.style.display = 'none';
    	icon.className = 'fa-solid fa-table';
    }
}
</script>