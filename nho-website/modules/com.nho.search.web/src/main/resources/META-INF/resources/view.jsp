<%@ include file="/init.jsp" %>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css" integrity="sha384-xOolHFLEh07PJGoPkLv1IbcEPTNtaed2xpHsD9ESMhqIYd0nLMwNLD69Npy4HI+N" crossorigin="anonymous">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-Fy6S3B9q64WdZWQUiU+q4/2Lc9npb8tCaSX9FK7E8HnRr0Jz8D6OP9dO5Vg3Q9ct" crossorigin="anonymous"></script>
<style>
	.dt-length{
	    gap: 10px;
	    text-transform: capitalize;
	}
.searchbyForm table{
width:100% !important;
}
.searchbyForm table.dataTable > thead > tr > th, .searchbyForm table.dataTable > tbody > tr > td {
text-align:start;
}
.searchbyForm table tr td{
white-space: pre-line !important;
}
.nav.nav-tabs.search-charts-tabs{
border:none;
gap:15px;
}
.nav.nav-tabs.search-charts-tabs .nav-item .nav-link.active {
    color: #FEA802;
    background-color: #F7F8FA;
    padding: 28px 43px 28px 43px;
    font-size: 17px;
    font-weight: 400;
    border: none;
    box-shadow: 0px 0px 40px 0px rgba(0, 0, 0, 0.04);
     border-radius:10px;
}
.nav.nav-tabs.search-charts-tabs .nav-item .nav-link {
    color: #FEA802;
    background-color: #fff;
    padding: 28px 43px 28px 43px;
    font-size: 17px;
    font-weight: 400;
    border: none;
    box-shadow: 0px 0px 40px 0px rgba(0, 0, 0, 0.04);
    border-radius:10px;
}
.searchbyForm .tabs-data-charts .tab-pane .tabs-forms-field{
display:flex;
justify-content:center; 
margin-top:3rem;
}
#chart-num {
    color: red;
}
#int-num {
    color: red;
}
#notice-num {
    color: red;
}
.btn{
background-color:#002e72;
}
.btn:hover{
background-color:#002e72;
}

</style>
<portlet:resourceURL var="showSearchResultByChartsURL" id="/show/chart/searchResults/"></portlet:resourceURL>
<portlet:resourceURL var="showSearchResultByIntNoURL" id="/show/IntNo/searchResults/"></portlet:resourceURL>
<portlet:resourceURL var="showSearchResultByNoticeYearURL" id="/show/noticeYear/searchResults/"></portlet:resourceURL>
<portlet:resourceURL var="showSearchResultByYearURL" id="/show/year/searchResults/"></portlet:resourceURL>
   <link rel="stylesheet" type="text/css" href="https://cdn.datatables.net/2.0.7/css/dataTables.dataTables.css">
   <script type="text/javascript" src="https://cdn.datatables.net/2.0.7/js/dataTables.js"></script>
<div class="searchbyForm">
<ul class="nav nav-tabs justify-content-center search-charts-tabs" id="myTab" role="tablist">
  <li class="nav-item" role="presentation">
    <button class="nav-link active" id="Search-by-Chart" data-toggle="tab" data-target="#SearchbyChart" type="button" role="tab" aria-controls="SearchbyChart" aria-selected="true"><span><svg width="18" height="18" viewBox="0 0 18 18" fill="none" xmlns="http://www.w3.org/2000/svg">
<path d="M17.71 16.29L14.31 12.9C15.407 11.5025 16.0022 9.77666 16 8C16 6.41775 15.5308 4.87103 14.6518 3.55544C13.7727 2.23985 12.5233 1.21447 11.0615 0.608967C9.59966 0.00346625 7.99113 -0.15496 6.43928 0.153721C4.88743 0.462403 3.46197 1.22433 2.34315 2.34315C1.22433 3.46197 0.462403 4.88743 0.153721 6.43928C-0.15496 7.99113 0.00346625 9.59966 0.608967 11.0615C1.21447 12.5233 2.23985 13.7727 3.55544 14.6518C4.87103 15.5308 6.41775 16 8 16C9.77666 16.0022 11.5025 15.407 12.9 14.31L16.29 17.71C16.383 17.8037 16.4936 17.8781 16.6154 17.9289C16.7373 17.9797 16.868 18.0058 17 18.0058C17.132 18.0058 17.2627 17.9797 17.3846 17.9289C17.5064 17.8781 17.617 17.8037 17.71 17.71C17.8037 17.617 17.8781 17.5064 17.9289 17.3846C17.9797 17.2627 18.0058 17.132 18.0058 17C18.0058 16.868 17.9797 16.7373 17.9289 16.6154C17.8781 16.4936 17.8037 16.383 17.71 16.29ZM2 8C2 6.81332 2.3519 5.65328 3.01119 4.66658C3.67047 3.67989 4.60755 2.91085 5.7039 2.45673C6.80026 2.0026 8.00666 1.88378 9.17055 2.11529C10.3344 2.3468 11.4035 2.91825 12.2426 3.75736C13.0818 4.59648 13.6532 5.66558 13.8847 6.82946C14.1162 7.99335 13.9974 9.19975 13.5433 10.2961C13.0892 11.3925 12.3201 12.3295 11.3334 12.9888C10.3467 13.6481 9.18669 14 8 14C6.4087 14 4.88258 13.3679 3.75736 12.2426C2.63214 11.1174 2 9.5913 2 8Z" fill="#002E72"/>
</svg>
    </span>Search by Chart</button>
  </li>
  <li class="nav-item" role="presentation">
    <button class="nav-link" id="Search-by-INT" data-toggle="tab" data-target="#SearchbyINT" type="button" role="tab" aria-controls="SearchbyINT" aria-selected="false"><span><svg width="18" height="18" viewBox="0 0 18 18" fill="none" xmlns="http://www.w3.org/2000/svg">
<path d="M17.71 16.29L14.31 12.9C15.407 11.5025 16.0022 9.77666 16 8C16 6.41775 15.5308 4.87103 14.6518 3.55544C13.7727 2.23985 12.5233 1.21447 11.0615 0.608967C9.59966 0.00346625 7.99113 -0.15496 6.43928 0.153721C4.88743 0.462403 3.46197 1.22433 2.34315 2.34315C1.22433 3.46197 0.462403 4.88743 0.153721 6.43928C-0.15496 7.99113 0.00346625 9.59966 0.608967 11.0615C1.21447 12.5233 2.23985 13.7727 3.55544 14.6518C4.87103 15.5308 6.41775 16 8 16C9.77666 16.0022 11.5025 15.407 12.9 14.31L16.29 17.71C16.383 17.8037 16.4936 17.8781 16.6154 17.9289C16.7373 17.9797 16.868 18.0058 17 18.0058C17.132 18.0058 17.2627 17.9797 17.3846 17.9289C17.5064 17.8781 17.617 17.8037 17.71 17.71C17.8037 17.617 17.8781 17.5064 17.9289 17.3846C17.9797 17.2627 18.0058 17.132 18.0058 17C18.0058 16.868 17.9797 16.7373 17.9289 16.6154C17.8781 16.4936 17.8037 16.383 17.71 16.29ZM2 8C2 6.81332 2.3519 5.65328 3.01119 4.66658C3.67047 3.67989 4.60755 2.91085 5.7039 2.45673C6.80026 2.0026 8.00666 1.88378 9.17055 2.11529C10.3344 2.3468 11.4035 2.91825 12.2426 3.75736C13.0818 4.59648 13.6532 5.66558 13.8847 6.82946C14.1162 7.99335 13.9974 9.19975 13.5433 10.2961C13.0892 11.3925 12.3201 12.3295 11.3334 12.9888C10.3467 13.6481 9.18669 14 8 14C6.4087 14 4.88258 13.3679 3.75736 12.2426C2.63214 11.1174 2 9.5913 2 8Z" fill="#002E72"/>
</svg>
    </span>Search by INT</button>
  </li>
  <li class="nav-item" role="presentation">
    <button class="nav-link" id="Search-by-Notice" data-toggle="tab" data-target="#SearchbyNotice" type="button" role="tab" aria-controls="SearchbyNotice" aria-selected="false"><span><svg width="18" height="18" viewBox="0 0 18 18" fill="none" xmlns="http://www.w3.org/2000/svg">
<path d="M17.71 16.29L14.31 12.9C15.407 11.5025 16.0022 9.77666 16 8C16 6.41775 15.5308 4.87103 14.6518 3.55544C13.7727 2.23985 12.5233 1.21447 11.0615 0.608967C9.59966 0.00346625 7.99113 -0.15496 6.43928 0.153721C4.88743 0.462403 3.46197 1.22433 2.34315 2.34315C1.22433 3.46197 0.462403 4.88743 0.153721 6.43928C-0.15496 7.99113 0.00346625 9.59966 0.608967 11.0615C1.21447 12.5233 2.23985 13.7727 3.55544 14.6518C4.87103 15.5308 6.41775 16 8 16C9.77666 16.0022 11.5025 15.407 12.9 14.31L16.29 17.71C16.383 17.8037 16.4936 17.8781 16.6154 17.9289C16.7373 17.9797 16.868 18.0058 17 18.0058C17.132 18.0058 17.2627 17.9797 17.3846 17.9289C17.5064 17.8781 17.617 17.8037 17.71 17.71C17.8037 17.617 17.8781 17.5064 17.9289 17.3846C17.9797 17.2627 18.0058 17.132 18.0058 17C18.0058 16.868 17.9797 16.7373 17.9289 16.6154C17.8781 16.4936 17.8037 16.383 17.71 16.29ZM2 8C2 6.81332 2.3519 5.65328 3.01119 4.66658C3.67047 3.67989 4.60755 2.91085 5.7039 2.45673C6.80026 2.0026 8.00666 1.88378 9.17055 2.11529C10.3344 2.3468 11.4035 2.91825 12.2426 3.75736C13.0818 4.59648 13.6532 5.66558 13.8847 6.82946C14.1162 7.99335 13.9974 9.19975 13.5433 10.2961C13.0892 11.3925 12.3201 12.3295 11.3334 12.9888C10.3467 13.6481 9.18669 14 8 14C6.4087 14 4.88258 13.3679 3.75736 12.2426C2.63214 11.1174 2 9.5913 2 8Z" fill="#002E72"/>
</svg>
    </span>Search by Notice</button>
  </li>
   <li class="nav-item" role="presentation">
    <button class="nav-link" id="Search-by-Year" data-toggle="tab" data-target="#SearchbyYear" type="button" role="tab" aria-controls="SearchbyYear" aria-selected="false"><span><svg width="18" height="18" viewBox="0 0 18 18" fill="none" xmlns="http://www.w3.org/2000/svg">
<path d="M17.71 16.29L14.31 12.9C15.407 11.5025 16.0022 9.77666 16 8C16 6.41775 15.5308 4.87103 14.6518 3.55544C13.7727 2.23985 12.5233 1.21447 11.0615 0.608967C9.59966 0.00346625 7.99113 -0.15496 6.43928 0.153721C4.88743 0.462403 3.46197 1.22433 2.34315 2.34315C1.22433 3.46197 0.462403 4.88743 0.153721 6.43928C-0.15496 7.99113 0.00346625 9.59966 0.608967 11.0615C1.21447 12.5233 2.23985 13.7727 3.55544 14.6518C4.87103 15.5308 6.41775 16 8 16C9.77666 16.0022 11.5025 15.407 12.9 14.31L16.29 17.71C16.383 17.8037 16.4936 17.8781 16.6154 17.9289C16.7373 17.9797 16.868 18.0058 17 18.0058C17.132 18.0058 17.2627 17.9797 17.3846 17.9289C17.5064 17.8781 17.617 17.8037 17.71 17.71C17.8037 17.617 17.8781 17.5064 17.9289 17.3846C17.9797 17.2627 18.0058 17.132 18.0058 17C18.0058 16.868 17.9797 16.7373 17.9289 16.6154C17.8781 16.4936 17.8037 16.383 17.71 16.29ZM2 8C2 6.81332 2.3519 5.65328 3.01119 4.66658C3.67047 3.67989 4.60755 2.91085 5.7039 2.45673C6.80026 2.0026 8.00666 1.88378 9.17055 2.11529C10.3344 2.3468 11.4035 2.91825 12.2426 3.75736C13.0818 4.59648 13.6532 5.66558 13.8847 6.82946C14.1162 7.99335 13.9974 9.19975 13.5433 10.2961C13.0892 11.3925 12.3201 12.3295 11.3334 12.9888C10.3467 13.6481 9.18669 14 8 14C6.4087 14 4.88258 13.3679 3.75736 12.2426C2.63214 11.1174 2 9.5913 2 8Z" fill="#002E72"/>
</svg>
    </span>Search by Year</button>
  </li>
</ul>
<div class="tab-content tabs-data-charts" id="myTabContent">
			  <div class="tab-pane fade show active" id="SearchbyChart" role="tabpanel" aria-labelledby="Search-by-Chart">
					<div class="tabs-forms-field">
					<div>
					<label for="chartNumber">Chart No.</label>
			        <div class="form-group form-float">
			          <input id="chartNumber" name="ChartNo" type="text" style="width: 100%" value="" size="50" class="code">
			        
			           
			        <button onclick="showSearchByChartNoSearchResults()" class="btn btn-primary"><span><svg width="18" height="18" viewBox="0 0 18 18" fill="none" xmlns="http://www.w3.org/2000/svg">
						<path d="M17.71 16.29L14.31 12.9C15.407 11.5025 16.0022 9.77666 16 8C16 6.41775 15.5308 4.87103 14.6518 3.55544C13.7727 2.23985 12.5233 1.21447 11.0615 0.608967C9.59966 0.00346625 7.99113 -0.15496 6.43928 0.153721C4.88743 0.462403 3.46197 1.22433 2.34315 2.34315C1.22433 3.46197 0.462403 4.88743 0.153721 6.43928C-0.15496 7.99113 0.00346625 9.59966 0.608967 11.0615C1.21447 12.5233 2.23985 13.7727 3.55544 14.6518C4.87103 15.5308 6.41775 16 8 16C9.77666 16.0022 11.5025 15.407 12.9 14.31L16.29 17.71C16.383 17.8037 16.4936 17.8781 16.6154 17.9289C16.7373 17.9797 16.868 18.0058 17 18.0058C17.132 18.0058 17.2627 17.9797 17.3846 17.9289C17.5064 17.8781 17.617 17.8037 17.71 17.71C17.8037 17.617 17.8781 17.5064 17.9289 17.3846C17.9797 17.2627 18.0058 17.132 18.0058 17C18.0058 16.868 17.9797 16.7373 17.9289 16.6154C17.8781 16.4936 17.8037 16.383 17.71 16.29ZM2 8C2 6.81332 2.3519 5.65328 3.01119 4.66658C3.67047 3.67989 4.60755 2.91085 5.7039 2.45673C6.80026 2.0026 8.00666 1.88378 9.17055 2.11529C10.3344 2.3468 11.4035 2.91825 12.2426 3.75736C13.0818 4.59648 13.6532 5.66558 13.8847 6.82946C14.1162 7.99335 13.9974 9.19975 13.5433 10.2961C13.0892 11.3925 12.3201 12.3295 11.3334 12.9888C10.3467 13.6481 9.18669 14 8 14C6.4087 14 4.88258 13.3679 3.75736 12.2426C2.63214 11.1174 2 9.5913 2 8Z" fill="white"/>
						</svg>
			        	</span>Search
			        </button> 
			        <h6 id="chart-num" class="hide">This Chart Number does not exist</h6>
			        </div>
			        </div>
			        </div>
			        <div class="container">
			        <div id="content-box-of-search-by-chart"></div>
			        </div>       
			</div>
		<div class="tab-pane fade" id="SearchbyINT" role="tabpanel"
			aria-labelledby="Search-by-INT">
			<div class="tabs-forms-field">
			<div>
			<label for="intNumber">INT No.</label>
			<div class="form-group form-float">
				<input id="intNumber" name="intNumber" type="text"
					style="width: 100%" value="" size="50" class="code">

				<button onclick="showSearchByIntNoSearchResults()"
					class="btn btn-primary">
					<span><svg width="18" height="18" viewBox="0 0 18 18"
							fill="none" xmlns="http://www.w3.org/2000/svg">
							<path
								d="M17.71 16.29L14.31 12.9C15.407 11.5025 16.0022 9.77666 16 8C16 6.41775 15.5308 4.87103 14.6518 3.55544C13.7727 2.23985 12.5233 1.21447 11.0615 0.608967C9.59966 0.00346625 7.99113 -0.15496 6.43928 0.153721C4.88743 0.462403 3.46197 1.22433 2.34315 2.34315C1.22433 3.46197 0.462403 4.88743 0.153721 6.43928C-0.15496 7.99113 0.00346625 9.59966 0.608967 11.0615C1.21447 12.5233 2.23985 13.7727 3.55544 14.6518C4.87103 15.5308 6.41775 16 8 16C9.77666 16.0022 11.5025 15.407 12.9 14.31L16.29 17.71C16.383 17.8037 16.4936 17.8781 16.6154 17.9289C16.7373 17.9797 16.868 18.0058 17 18.0058C17.132 18.0058 17.2627 17.9797 17.3846 17.9289C17.5064 17.8781 17.617 17.8037 17.71 17.71C17.8037 17.617 17.8781 17.5064 17.9289 17.3846C17.9797 17.2627 18.0058 17.132 18.0058 17C18.0058 16.868 17.9797 16.7373 17.9289 16.6154C17.8781 16.4936 17.8037 16.383 17.71 16.29ZM2 8C2 6.81332 2.3519 5.65328 3.01119 4.66658C3.67047 3.67989 4.60755 2.91085 5.7039 2.45673C6.80026 2.0026 8.00666 1.88378 9.17055 2.11529C10.3344 2.3468 11.4035 2.91825 12.2426 3.75736C13.0818 4.59648 13.6532 5.66558 13.8847 6.82946C14.1162 7.99335 13.9974 9.19975 13.5433 10.2961C13.0892 11.3925 12.3201 12.3295 11.3334 12.9888C10.3467 13.6481 9.18669 14 8 14C6.4087 14 4.88258 13.3679 3.75736 12.2426C2.63214 11.1174 2 9.5913 2 8Z"
								fill="white" />
							</svg> </span>Search
				</button>
				<h6 id="int-num" class="hide">This Int Number does not
					exist</h6>
				
			</div>
			</div>
			</div>
			<div class="container">
					<div id="content-box-of-search-by-int"></div>
				</div>
		</div>
		<div class="tab-pane fade" id="SearchbyNotice" role="tabpanel"
			aria-labelledby="Search-by-Notice">
			<div class="tabs-forms-field" >
			<div>
			<label for="noticeNumber">Notice No.</label>
			
			<div class="form-group form-float">
				<input id="noticeNumber" name="noticeNumber" type="text"
					style="width: 100%" value="" size="50" class="code"> <select
					class="mb-2" name="bi_year" id="bi_year">
					<option>--Select Year--</option>
					<option value="2024">2024</option>
					<option value="2023">2023</option>
					<option value="2022">2022</option>
					<option value="2021">2021</option>
					<option value="2020">2020</option>
					<option value="2019">2019</option>
					<option value="2018">2018</option>
					<option value="2017">2017</option>
					<option value="2016">2016</option>
					<option value="2015">2015</option>
					<option value="2014">2014</option>
					<option value="2013">2013</option>
					<option value="2012">2012</option>
					<option value="2011">2011</option>
					<option value="2010">2010</option>
					<option value="2009">2009</option>
					<option value="2008">2008</option>
					<option value="2007">2007</option>
					<option value="2006">2006</option>
					<option value="2005">2005</option>
					<option value="2004">2004</option>
					<option value="2003">2003</option>
					<option value="2002">2002</option>
					<option value="2001">2001</option>
					<option value="2000">2000</option>
					<option value="1999">1999</option>
					<option value="1998">1998</option>
					<option value="1997">1997</option>
					<option value="1996">1996</option>
					<option value="1995">1995</option>
					<option value="1994">1994</option>
					<option value="1993">1993</option>
					<option value="1992">1992</option>
					<option value="1991">1991</option>
					<option value="1990">1990</option>
				</select>

				<button onclick="showSearchByNoticeYearSearchResults()"
					class="btn btn-primary">
					<span><svg width="18" height="18" viewBox="0 0 18 18"
							fill="none" xmlns="http://www.w3.org/2000/svg">
							<path
								d="M17.71 16.29L14.31 12.9C15.407 11.5025 16.0022 9.77666 16 8C16 6.41775 15.5308 4.87103 14.6518 3.55544C13.7727 2.23985 12.5233 1.21447 11.0615 0.608967C9.59966 0.00346625 7.99113 -0.15496 6.43928 0.153721C4.88743 0.462403 3.46197 1.22433 2.34315 2.34315C1.22433 3.46197 0.462403 4.88743 0.153721 6.43928C-0.15496 7.99113 0.00346625 9.59966 0.608967 11.0615C1.21447 12.5233 2.23985 13.7727 3.55544 14.6518C4.87103 15.5308 6.41775 16 8 16C9.77666 16.0022 11.5025 15.407 12.9 14.31L16.29 17.71C16.383 17.8037 16.4936 17.8781 16.6154 17.9289C16.7373 17.9797 16.868 18.0058 17 18.0058C17.132 18.0058 17.2627 17.9797 17.3846 17.9289C17.5064 17.8781 17.617 17.8037 17.71 17.71C17.8037 17.617 17.8781 17.5064 17.9289 17.3846C17.9797 17.2627 18.0058 17.132 18.0058 17C18.0058 16.868 17.9797 16.7373 17.9289 16.6154C17.8781 16.4936 17.8037 16.383 17.71 16.29ZM2 8C2 6.81332 2.3519 5.65328 3.01119 4.66658C3.67047 3.67989 4.60755 2.91085 5.7039 2.45673C6.80026 2.0026 8.00666 1.88378 9.17055 2.11529C10.3344 2.3468 11.4035 2.91825 12.2426 3.75736C13.0818 4.59648 13.6532 5.66558 13.8847 6.82946C14.1162 7.99335 13.9974 9.19975 13.5433 10.2961C13.0892 11.3925 12.3201 12.3295 11.3334 12.9888C10.3467 13.6481 9.18669 14 8 14C6.4087 14 4.88258 13.3679 3.75736 12.2426C2.63214 11.1174 2 9.5913 2 8Z"
								fill="white" />
							</svg> </span>Search
				</button>
				<h6 id="notice-num" class="hide">This Notice Number does not
					exist</h6>
				</div>

			</div>
			</div>
			<div class="container">
					<div id="content-box-of-search-by-notice"></div>
				</div>
		</div>
		<div class="tab-pane fade" id="SearchbyYear" role="tabpanel" aria-labelledby="Search-by-Year">
		<div class="tabs-forms-field">
		<div>
		<label for="year">Search by Year</label>
		
			                        <div class="form-group form-float">
			                   <input id="year" name="year" type="text" style="width: 100%" value="" size="50" class="code">
			        
			          
			        <button onclick="showSearchByYearSearchResults()" class="btn btn-primary"><span><svg width="18" height="18" viewBox="0 0 18 18" fill="none" xmlns="http://www.w3.org/2000/svg">
                    <path d="M17.71 16.29L14.31 12.9C15.407 11.5025 16.0022 9.77666 16 8C16 6.41775 15.5308 4.87103 14.6518 3.55544C13.7727 2.23985 12.5233 1.21447 11.0615 0.608967C9.59966 0.00346625 7.99113 -0.15496 6.43928 0.153721C4.88743 0.462403 3.46197 1.22433 2.34315 2.34315C1.22433 3.46197 0.462403 4.88743 0.153721 6.43928C-0.15496 7.99113 0.00346625 9.59966 0.608967 11.0615C1.21447 12.5233 2.23985 13.7727 3.55544 14.6518C4.87103 15.5308 6.41775 16 8 16C9.77666 16.0022 11.5025 15.407 12.9 14.31L16.29 17.71C16.383 17.8037 16.4936 17.8781 16.6154 17.9289C16.7373 17.9797 16.868 18.0058 17 18.0058C17.132 18.0058 17.2627 17.9797 17.3846 17.9289C17.5064 17.8781 17.617 17.8037 17.71 17.71C17.8037 17.617 17.8781 17.5064 17.9289 17.3846C17.9797 17.2627 18.0058 17.132 18.0058 17C18.0058 16.868 17.9797 16.7373 17.9289 16.6154C17.8781 16.4936 17.8037 16.383 17.71 16.29ZM2 8C2 6.81332 2.3519 5.65328 3.01119 4.66658C3.67047 3.67989 4.60755 2.91085 5.7039 2.45673C6.80026 2.0026 8.00666 1.88378 9.17055 2.11529C10.3344 2.3468 11.4035 2.91825 12.2426 3.75736C13.0818 4.59648 13.6532 5.66558 13.8847 6.82946C14.1162 7.99335 13.9974 9.19975 13.5433 10.2961C13.0892 11.3925 12.3201 12.3295 11.3334 12.9888C10.3467 13.6481 9.18669 14 8 14C6.4087 14 4.88258 13.3679 3.75736 12.2426C2.63214 11.1174 2 9.5913 2 8Z" fill="white"/>
                    </svg>
			        </span>Search</button>
			  </div>
			  </div>
			  </div>
			  <div class="container">
			        <div id="content-box-of-search-by-year"></div>
			        </div>
		 </div>
</div>
</div>
<div id="content-box"></div>
<script>
        function showSearchByChartNoSearchResults(){
        var chartNumber = $("#chartNumber").val();
            $
            .ajax({
                type : "POST",
                url : "${showSearchResultByChartsURL}",
                data : {
           	         "<portlet:namespace/>chartNumber" : chartNumber,
                },
                success : function(data) {
                	if (!data || data.length === 0) {
                        $("#chart-num").removeClass("hide");
                    } else {
                        $('#content-box-of-search-by-chart').html(data);
                        $("#chart-num").addClass("hide");
                    }},
                error : function(data) {
                },
            });
        }
        function showSearchByIntNoSearchResults(){
            var intNumber = $("#intNumber").val();
                $
                .ajax({
                    type : "POST",
                    url : "${showSearchResultByIntNoURL}",
                    data : {
                        "<portlet:namespace/>intNumber" : intNumber,
                    },
                    success : function(data) {
                    	if (!data || data.length === 0) {
                            $("#int-num").removeClass("hide");
                        } else {
                            $('#content-box-of-search-by-int').html(data);
                            $("#int-num").addClass("hide");
                        }},
                    error : function(data) {
                    },
                });
        }
                function showSearchByNoticeYearSearchResults(){
                    var noticeNumber = $("#noticeNumber").val();
                     var bi_year = $("#bi_year").val();
                        $
                        .ajax({
                            type : "POST",
                            url : "${showSearchResultByNoticeYearURL}",
                            data : {
                                "<portlet:namespace/>noticeNumber" : noticeNumber,
                                 "<portlet:namespace/>bi_year" : bi_year,
                            },
                            success : function(data) {
                            	debugger;
                            if (!data || data.length === 0) {
                                $("#notice-num").removeClass("hide");
                            } else {
                                $('#content-box-of-search-by-notice').html(data);
                                $("#notice-num").addClass("hide");
                            }},
                            error : function(data) {
                            },
                        });
                }
                function showSearchByYearSearchResults(){
                    var year = $("#year").val();
                        $
                        .ajax({
                            type : "POST",
                            url : "${showSearchResultByYearURL}",
                            data : {
                                "<portlet:namespace/>year" : year,
                            },
                            success : function(data) {
                            	$('#content-box-of-search-by-year').html(data)
                            },
                            error : function(data) {
                            },
                        });
                }
</script>
