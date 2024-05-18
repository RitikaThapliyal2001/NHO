<%@ include file="/init.jsp" %>
<script src="https://cdn.amcharts.com/lib/5/percent.js"></script>
<script src="https://cdn.amcharts.com/lib/5/index.js"></script>
<script src="https://cdn.amcharts.com/lib/5/xy.js"></script>
<script src="https://cdn.amcharts.com/lib/5/themes/Animated.js"></script>

<style>
#chartdiv, #piechartdiv, #columnchartdiv {
  width: 100%;
  height: 500px;
}

.dashboard-cards .chart-card{
  background-color: #E8F1FF;
}
</style>




 	<div id="content" class="dashboard-cards">
 	  <div class="container-fluid">
 		<div class="row">
 		  
 		  <div class="col-xl-3 col-md-6 mb-4">
 			<div class="card card-body-bg shadow cust-card h-100 py-2">
 			  <div class="card-body">
 				<div class="row align-items-center">
 				  <div class="col">
 					<div class="text-xs mb-1">Charts</div>
 					<div class="h5 card-data">16</div>
 				  </div>
 				  <div class="col-auto">
 					<i
 					  class="fa-regular box-icons fa-user fa-2xl"
 					  style="color: #020203"
 					></i>
 				  </div>
 				</div>
 			  </div>
 			</div>
 		  </div>

 		  <!-- Earnings (Monthly) Card Example -->
 		  <div class="col-xl-3 col-md-6 mb-4">
 			<div class="card card-body-bg shadow cust-card h-100 py-2">
 			  <div class="card-body">
 				<div class="row align-items-center">
 				  <div class="col">
 					<div class="text-xs mb-1">ENC</div>
 					<div class="h5 card-data">36</div>
 				  </div>
 				  <div class="col-auto">
 					<i
 					  class="fa-regular box-icons fa-user fa-2xl"
 					  style="color: #020203"
 					></i>
 				  </div>
 				</div>
 			  </div>
 			</div>
 		  </div>

 		  <!-- Earnings (Monthly) Card Example -->
 		  <div class="col-xl-3 col-md-6 mb-4">
 			<div class="card card-body-bg shadow cust-card h-100 py-2">
 			  <div class="card-body">
 				<div class="row align-items-center">
 				  <div class="col">
 					<div class="text-xs mb-1">Batches</div>
 					<div class="h5 card-data">45</div>
 				  </div>
 				  <div class="col-auto">
 					<i
 					  class="fa-regular box-icons fa-user fa-2xl"
 					  style="color: #020203"
 					></i>
 				  </div>
 				</div>
 			  </div>
 			</div>
 		  </div>
 		  <!-- Pending Requests Card Example -->
 		  <div class="col-xl-3 col-md-6 mb-4">
 			<div class="card card-body-bg shadow cust-card h-100 py-2">
 			  <div class="card-body">
 				<div class="row align-items-center">
 				  <div class="col">
 					<div class="text-xs mb-1">Batches</div>
 					<div class="h5 card-data">15</div>
 				  </div>
 				  <div class="col-auto">
 					<i
 					  class="fa-regular box-icons fa-user fa-2xl"
 					  style="color: #020203"
 					></i>
 				  </div>
 				</div>
 			  </div>
 			</div>
 		  </div>
 		</div>
		<div class="row">
			<div class="col-md-6">
				<div class="card chart-card">
				<div id="chartdiv"></div>
			</div>
			</div>
			<div class="col-md-6">
				<div class="card chart-card">
					<div id="piechartdiv"></div>
				</div>
			</div>
		</div>
		<div class="row">
			<div class="col-md-5">
			<div class="row">
			<div class="col-md-6">
			<div class="card chart-card p-4 align-items-center justify-content-center d-flex">
				<div class="text-center">
				<span class="">
				<svg width="46" height="45" viewBox="0 0 46 45" fill="none" xmlns="http://www.w3.org/2000/svg">
					<g clip-path="url(#clip0_2109_5754)">
					<path d="M41.2773 7.48843C41.2773 7.76247 41.2773 8.03229 41.2773 8.30633C41.2773 9.04834 41.2773 9.79034 41.2773 10.5324C41.2773 11.6285 41.2773 12.7247 41.2773 13.8208C41.2773 15.1573 41.2773 16.4937 41.2773 17.8302C41.2773 19.2931 41.2773 20.7561 41.2773 22.219C41.2773 23.6946 41.2773 25.1702 41.2773 26.6458C41.2773 28.0202 41.2773 29.3904 41.2773 30.7648C41.2773 31.9199 41.2773 33.0751 41.2773 34.2303C41.2773 35.0566 41.2773 35.8787 41.2773 36.7051C41.2773 37.0845 41.2773 37.4639 41.2773 37.8434C41.2773 37.9319 41.2731 38.0247 41.2647 38.1132C41.2815 37.9994 41.2942 37.8897 41.3111 37.7759C41.2858 37.9445 41.2436 38.1048 41.1761 38.265C41.2183 38.1638 41.2605 38.0626 41.3026 37.9614C41.2562 38.0626 41.2014 38.1553 41.1424 38.2523C41.0412 38.4167 41.3279 38.0499 41.2267 38.1511C41.1888 38.1891 41.1551 38.2355 41.1171 38.2734C41.0834 38.3071 41.0497 38.3366 41.0159 38.3661C40.8642 38.5137 41.2815 38.1975 41.096 38.3029C40.9991 38.3577 40.9063 38.4167 40.8051 38.4631C40.9063 38.421 41.0075 38.3788 41.1087 38.3366C40.9527 38.4041 40.7883 38.4462 40.6196 38.4715C40.7335 38.4547 40.8431 38.442 40.9569 38.4252C40.6407 38.4589 40.3161 38.4378 40.0041 38.4378C39.3717 38.4378 38.7393 38.4378 38.1069 38.4378C36.6398 38.4378 35.1726 38.4378 33.7012 38.4378C33.3597 38.4378 33.0183 38.4378 32.681 38.4378C33.0435 39.0702 33.4103 39.7068 33.7729 40.3392C35.4635 37.4302 35.8177 33.7497 34.5824 30.6003C33.5284 27.9106 31.5174 25.6213 28.8824 24.386C26.18 23.1212 23.0222 22.8893 20.1975 23.9138C17.4909 24.8961 15.1679 26.8692 13.8694 29.4536C13.1779 30.8322 12.7732 32.3036 12.6594 33.8466C12.5202 35.6932 12.887 37.5314 13.6164 39.222C13.7808 39.6056 13.9705 39.9766 14.1771 40.335C14.5397 39.7026 14.9065 39.066 15.2691 38.4336C14.3415 38.4336 13.414 38.4336 12.4907 38.4336C11.0362 38.4336 9.58594 38.4336 8.13143 38.4336C7.75621 38.4336 7.36412 38.4589 6.9889 38.421C7.10273 38.4378 7.21235 38.4505 7.32618 38.4673C7.15754 38.442 6.99733 38.3999 6.83713 38.3324C6.93831 38.3746 7.03949 38.4167 7.14068 38.4589C7.03949 38.4125 6.94674 38.3577 6.84978 38.2987C6.68535 38.1975 7.05214 38.4842 6.95096 38.383C6.91302 38.3451 6.86664 38.3113 6.8287 38.2734C6.79497 38.2397 6.76546 38.2059 6.73595 38.1722C6.58839 38.0204 6.90458 38.4378 6.79919 38.2523C6.74438 38.1553 6.68535 38.0626 6.63898 37.9614C6.68114 38.0626 6.7233 38.1638 6.76546 38.265C6.698 38.1048 6.65584 37.9445 6.63055 37.7759C6.64741 37.8897 6.66006 37.9994 6.67692 38.1132C6.63898 37.7843 6.66427 37.4428 6.66427 37.114C6.66427 36.3804 6.66427 35.6511 6.66427 34.9175C6.66427 33.8298 6.66427 32.7421 6.66427 31.6543C6.66427 30.3179 6.66427 28.9772 6.66427 27.6407C6.66427 26.1736 6.66427 24.7022 6.66427 23.2351C6.66427 21.751 6.66427 20.2712 6.66427 18.7872C6.66427 17.4044 6.66427 16.0258 6.66427 14.6429C6.66427 13.4835 6.66427 12.3284 6.66427 11.169C6.66427 10.3384 6.66427 9.50788 6.66427 8.67311C6.66427 8.28946 6.66427 7.91003 6.66427 7.52637C6.66427 7.43784 6.66849 7.34509 6.67692 7.25655C6.66006 7.37038 6.64741 7.48 6.63055 7.59383C6.65584 7.42519 6.698 7.26498 6.76546 7.10478C6.7233 7.20596 6.68114 7.30714 6.63898 7.40833C6.68535 7.30714 6.74016 7.21439 6.79919 7.11742C6.90037 6.953 6.61368 7.31979 6.71487 7.21861C6.75281 7.18066 6.78654 7.13429 6.82448 7.09634C6.85821 7.06262 6.89194 7.0331 6.92566 7.00359C7.07744 6.85603 6.66006 7.17223 6.84556 7.06683C6.94253 7.01203 7.03528 6.953 7.13646 6.90663C7.03528 6.94879 6.9341 6.99095 6.83291 7.0331C6.9889 6.96565 7.15333 6.92349 7.32196 6.89819C7.20813 6.91506 7.09852 6.92771 6.98469 6.94457C7.33883 6.90663 7.70562 6.93192 8.06397 6.93192C8.87344 6.93192 9.6829 6.93192 10.4924 6.93192C11.6939 6.93192 12.8955 6.93192 14.1012 6.93192C15.5726 6.93192 17.044 6.93192 18.5153 6.93192C20.1385 6.93192 21.7574 6.93192 23.3806 6.93192C25.0121 6.93192 26.6395 6.93192 28.2711 6.93192C29.7888 6.93192 31.3066 6.93192 32.8243 6.93192C34.106 6.93192 35.3834 6.93192 36.6651 6.93192C37.5799 6.93192 38.4948 6.93192 39.4097 6.93192C39.8312 6.93192 40.2571 6.93192 40.6787 6.93192C40.7714 6.93192 40.8599 6.93614 40.9527 6.94457C40.8389 6.92771 40.7292 6.91506 40.6154 6.89819C40.7841 6.92349 40.9443 6.96565 41.1045 7.0331C41.0033 6.99095 40.9021 6.94879 40.8009 6.90663C40.9021 6.953 40.9949 7.00781 41.0918 7.06683C41.2562 7.16802 40.8895 6.88133 40.9906 6.98251C41.0286 7.02046 41.075 7.05418 41.1129 7.09213C41.1466 7.12586 41.1761 7.15958 41.2057 7.19331C41.3532 7.34509 41.037 6.92771 41.1424 7.11321C41.1972 7.21018 41.2562 7.30293 41.3026 7.40411C41.2605 7.30293 41.2183 7.20174 41.1761 7.10056C41.2436 7.25655 41.2858 7.42097 41.3111 7.58961C41.2942 7.47578 41.2815 7.36617 41.2647 7.25233C41.2689 7.33665 41.2731 7.41254 41.2773 7.48843C41.2858 8.15034 41.8507 8.78273 42.5421 8.75322C43.2167 8.72371 43.8195 8.19671 43.8069 7.48843C43.7816 5.79361 42.4156 4.42342 40.7166 4.40234C40.5859 4.40234 40.4552 4.40234 40.3287 4.40234C39.5446 4.40234 38.7562 4.40234 37.972 4.40234C36.6482 4.40234 35.3244 4.40234 34.0006 4.40234C32.3142 4.40234 30.632 4.40234 28.9456 4.40234C27.0906 4.40234 25.2398 4.40234 23.3848 4.40234C21.5508 4.40234 19.7169 4.40234 17.8829 4.40234C16.2556 4.40234 14.6324 4.40234 13.0051 4.40234C11.7782 4.40234 10.5514 4.40234 9.32876 4.40234C8.6795 4.40234 8.03446 4.40234 7.3852 4.40234C6.79918 4.40234 6.23425 4.51196 5.71568 4.79443C4.71228 5.3425 4.13891 6.43022 4.1347 7.55167C4.1347 8.13769 4.1347 8.72371 4.1347 9.30972C4.1347 10.545 4.1347 11.7845 4.1347 13.0198C4.1347 14.6766 4.1347 16.3377 4.1347 17.9946C4.1347 19.8412 4.1347 21.6836 4.1347 23.5302C4.1347 25.3472 4.1347 27.1643 4.1347 28.9814C4.1347 30.5371 4.1347 32.0886 4.1347 33.6443C4.1347 34.7067 4.1347 35.7733 4.1347 36.8358C4.1347 37.5019 4.06724 38.2565 4.30755 38.8889C4.66169 39.8207 5.36154 40.5247 6.31857 40.8325C6.65163 40.9421 7.00998 40.9674 7.35991 40.9674C7.92485 40.9674 8.494 40.9674 9.05894 40.9674C10.7833 40.9674 12.5034 40.9674 14.2277 40.9674C14.5734 40.9674 14.9191 40.9674 15.2648 40.9674C16.2261 40.9674 16.8374 39.8923 16.3568 39.066C16.1418 38.695 15.9478 38.3113 15.7792 37.9193C15.8213 38.0204 15.8635 38.1216 15.9057 38.2228C15.5557 37.3923 15.3196 36.5238 15.1974 35.6342C15.2142 35.748 15.2269 35.8576 15.2438 35.9715C15.1257 35.0777 15.1257 34.1713 15.2438 33.2775C15.2269 33.3913 15.2142 33.5009 15.1974 33.6148C15.3196 32.7336 15.5515 31.8693 15.8972 31.0472C15.8551 31.1484 15.8129 31.2496 15.7708 31.3508C15.9647 30.8912 16.1923 30.4443 16.4537 30.0143C16.5844 29.8035 16.7193 29.5927 16.8669 29.3904C16.9048 29.3398 16.9428 29.285 16.9807 29.2344C16.9976 29.2133 17.0145 29.1922 17.0313 29.1669C17.103 29.0657 16.9133 29.3356 16.9175 29.3145C16.9386 29.2217 17.0988 29.091 17.162 29.0151C17.4824 28.6357 17.8281 28.2816 18.2034 27.9527C18.2919 27.8726 18.3846 27.7967 18.4774 27.7208C18.528 27.6787 18.5786 27.6407 18.6292 27.5986C18.7725 27.4805 18.3678 27.7925 18.5702 27.645C18.7683 27.4974 18.9749 27.354 19.1815 27.2191C19.6663 26.9072 20.1764 26.6416 20.7034 26.4181C20.6022 26.4603 20.5011 26.5024 20.3999 26.5446C21.222 26.1989 22.082 25.967 22.9674 25.8447C22.8536 25.8616 22.744 25.8742 22.6301 25.8911C23.5239 25.7731 24.4261 25.7731 25.3199 25.8911C25.2061 25.8742 25.0965 25.8616 24.9826 25.8447C25.8638 25.967 26.728 26.1989 27.5502 26.5446C27.449 26.5024 27.3478 26.4603 27.2466 26.4181C27.7061 26.612 28.153 26.8397 28.5831 27.1011C28.7939 27.2318 29.0047 27.3667 29.207 27.5143C29.2576 27.5522 29.3124 27.5901 29.363 27.6281C29.3841 27.6449 29.4052 27.6618 29.4305 27.6787C29.5317 27.7503 29.2618 27.5606 29.2829 27.5648C29.3757 27.5859 29.5064 27.7461 29.5822 27.8094C29.9617 28.1298 30.3158 28.4755 30.6447 28.8507C30.7248 28.9393 30.8007 29.032 30.8765 29.1248C30.9187 29.1753 30.9566 29.2259 30.9988 29.2765C31.1169 29.4199 30.8049 29.0151 30.9524 29.2175C31.1 29.4157 31.2433 29.6222 31.3782 29.8288C31.6902 30.3137 31.9558 30.8238 32.1793 31.3508C32.1371 31.2496 32.095 31.1484 32.0528 31.0472C32.3985 31.8693 32.6304 32.7294 32.7526 33.6148C32.7358 33.5009 32.7231 33.3913 32.7063 33.2775C32.8243 34.1713 32.8201 35.0735 32.7063 35.9715C32.7231 35.8576 32.7358 35.748 32.7526 35.6342C32.6304 36.528 32.3943 37.3923 32.0444 38.2228C32.0865 38.1216 32.1287 38.0204 32.1708 37.9193C32.0022 38.3113 31.8083 38.695 31.5933 39.066C31.1126 39.8965 31.724 40.9674 32.6852 40.9674C33.9711 40.9674 35.2527 40.9674 36.5386 40.9674C37.9298 40.9674 39.3169 40.98 40.7082 40.9674C42.4114 40.9505 43.7943 39.5888 43.8153 37.8813C43.8153 37.7464 43.8153 37.6115 43.8153 37.4766C43.8153 36.587 43.8153 35.7017 43.8153 34.8121C43.8153 33.3154 43.8153 31.8188 43.8153 30.3263C43.8153 28.4797 43.8153 26.6331 43.8153 24.7865C43.8153 22.843 43.8153 20.8952 43.8153 18.9516C43.8153 17.1725 43.8153 15.3934 43.8153 13.6142C43.8153 12.2651 43.8153 10.9202 43.8153 9.57111C43.8153 8.90499 43.8153 8.24309 43.8153 7.57696C43.8153 7.54745 43.8153 7.51794 43.8153 7.48843C43.8153 6.82652 43.2335 6.19413 42.5505 6.22364C41.8549 6.25737 41.2773 6.78015 41.2773 7.48843Z" fill="#1E1E1E"/>
					<path d="M27.39 5.66813C27.39 6.96664 27.39 8.26516 27.39 9.56368C27.39 11.6168 27.39 13.67 27.39 15.7232C27.39 16.1954 27.39 16.6718 27.39 17.144C28.0224 16.7814 28.659 16.4146 29.2914 16.052C27.9086 15.3269 26.53 14.606 25.1471 13.8808C24.9701 13.7881 24.7888 13.6869 24.6075 13.5984C24.1479 13.3749 23.7179 13.396 23.2752 13.6236C23.1825 13.6742 23.0855 13.7206 22.9928 13.7712C22.1959 14.1886 21.3949 14.606 20.5981 15.0276C19.9488 15.3691 19.2954 15.7106 18.6461 16.052C19.2785 16.4146 19.9151 16.7814 20.5475 17.144C20.5475 15.8455 20.5475 14.5469 20.5475 13.2484C20.5475 11.1953 20.5475 9.14208 20.5475 7.08891C20.5475 6.61672 20.5475 6.14031 20.5475 5.66813C20.1259 6.08972 19.7043 6.51132 19.2827 6.93292C20.3409 6.93292 21.3991 6.93292 22.4573 6.93292C24.1353 6.93292 25.8132 6.93292 27.4912 6.93292C27.8791 6.93292 28.2669 6.93292 28.6506 6.93292C29.3125 6.93292 29.9449 6.35111 29.9154 5.66813C29.8859 4.98092 29.3589 4.40334 28.6506 4.40334C27.5924 4.40334 26.5342 4.40334 25.476 4.40334C23.798 4.40334 22.1201 4.40334 20.4421 4.40334C20.0542 4.40334 19.6664 4.40334 19.2827 4.40334C18.5997 4.40334 18.0179 4.98092 18.0179 5.66813C18.0179 6.96664 18.0179 8.26516 18.0179 9.56368C18.0179 11.6168 18.0179 13.67 18.0179 15.7232C18.0179 16.1954 18.0179 16.6718 18.0179 17.144C18.0179 18.1347 19.0846 18.6744 19.9193 18.2359C21.2853 17.5192 22.6471 16.8067 24.013 16.09C24.2112 15.9888 24.4051 15.8834 24.6033 15.7822C24.1774 15.7822 23.7516 15.7822 23.3258 15.7822C24.6918 16.4989 26.0536 17.2114 27.4195 17.9281C27.6177 18.0293 27.8116 18.1347 28.0098 18.2359C28.8487 18.6744 29.9112 18.1347 29.9112 17.144C29.9112 15.8455 29.9112 14.5469 29.9112 13.2484C29.9112 11.1953 29.9112 9.14208 29.9112 7.08891C29.9112 6.61672 29.9112 6.14031 29.9112 5.66813C29.9112 5.00622 29.3294 4.37383 28.6464 4.40334C27.9676 4.43707 27.39 4.95984 27.39 5.66813ZM32.7864 34.6191C32.7864 35.0703 32.7569 35.5214 32.6979 35.9683C32.7148 35.8544 32.7274 35.7448 32.7443 35.631C32.622 36.5248 32.3859 37.389 32.036 38.2196C32.0782 38.1184 32.1203 38.0172 32.1625 37.916C31.8884 38.5526 31.5554 39.1597 31.1591 39.7289C31.079 39.8469 30.9904 39.9566 30.9103 40.0746C31.1549 39.7289 30.982 39.9818 30.9188 40.0577C30.8682 40.121 30.8176 40.1842 30.7628 40.2432C30.5646 40.4751 30.358 40.6986 30.143 40.9094C29.928 41.1202 29.7004 41.3267 29.4643 41.5165C29.401 41.5671 29.3378 41.6176 29.2745 41.6682C29.6034 41.3984 29.3673 41.5966 29.2872 41.6556C29.1734 41.7399 29.0553 41.82 28.9373 41.9001C28.4103 42.2543 27.8538 42.5536 27.272 42.8023C27.3731 42.7602 27.4743 42.718 27.5755 42.6758C26.7492 43.0258 25.8807 43.2619 24.9911 43.3841C25.105 43.3673 25.2146 43.3546 25.3284 43.3378C24.4304 43.4558 23.524 43.4558 22.626 43.3378C22.7398 43.3546 22.8494 43.3673 22.9633 43.3841C22.0737 43.2619 21.2052 43.0258 20.3789 42.6758C20.48 42.718 20.5812 42.7602 20.6824 42.8023C20.1006 42.5536 19.5399 42.2543 19.0171 41.9001C18.8991 41.82 18.781 41.7399 18.6672 41.6556C18.5913 41.5966 18.351 41.3984 18.6798 41.6682C18.6166 41.6176 18.5534 41.5671 18.4901 41.5165C18.254 41.3225 18.0306 41.1202 17.8113 40.9094C17.5963 40.6986 17.3898 40.4751 17.1916 40.2432C17.141 40.18 17.0862 40.121 17.0356 40.0577C16.9724 39.9818 16.7995 39.7289 17.044 40.0746C16.9639 39.9608 16.8754 39.8469 16.7953 39.7289C16.399 39.1597 16.0659 38.5526 15.7919 37.916C15.8341 38.0172 15.8762 38.1184 15.9184 38.2196C15.5685 37.389 15.3324 36.5205 15.2101 35.631C15.227 35.7448 15.2396 35.8544 15.2565 35.9683C15.1384 35.0745 15.1384 34.168 15.2565 33.2743C15.2396 33.3881 15.227 33.4977 15.2101 33.6115C15.3324 32.7304 15.5642 31.8661 15.9099 31.044C15.8678 31.1452 15.8256 31.2464 15.7835 31.3476C15.9774 30.888 16.2051 30.4411 16.4665 30.0111C16.5971 29.8003 16.7321 29.5895 16.8796 29.3871C16.9176 29.3365 16.9555 29.2817 16.9935 29.2311C17.0103 29.2101 17.0272 29.189 17.044 29.1637C17.1157 29.0625 16.926 29.3323 16.9302 29.3112C16.9513 29.2185 17.1115 29.0878 17.1747 29.0119C17.4951 28.6325 17.8409 28.2783 18.2161 27.9495C18.3046 27.8694 18.3974 27.7935 18.4901 27.7176C18.5407 27.6755 18.5913 27.6375 18.6419 27.5954C18.7852 27.4773 18.3805 27.7893 18.5829 27.6417C18.781 27.4942 18.9876 27.3508 19.1942 27.2159C19.679 26.9039 20.1891 26.6383 20.7161 26.4149C20.615 26.457 20.5138 26.4992 20.4126 26.5414C21.2347 26.1957 22.0948 25.9638 22.9801 25.8415C22.8663 25.8584 22.7567 25.871 22.6428 25.8879C23.5366 25.7698 24.4388 25.7698 25.3326 25.8879C25.2188 25.871 25.1092 25.8584 24.9953 25.8415C25.8765 25.9638 26.7408 26.1957 27.5629 26.5414C27.4617 26.4992 27.3605 26.457 27.2593 26.4149C27.7189 26.6088 28.1657 26.8365 28.5958 27.0979C28.8066 27.2286 29.0174 27.3635 29.2197 27.511C29.2703 27.549 29.3251 27.5869 29.3757 27.6249C29.3968 27.6417 29.4179 27.6586 29.4432 27.6755C29.5444 27.7471 29.2745 27.5574 29.2956 27.5616C29.3884 27.5827 29.5191 27.7429 29.595 27.8061C29.9744 28.1266 30.3285 28.4723 30.6574 28.8475C30.7375 28.936 30.8134 29.0288 30.8893 29.1215C30.9314 29.1721 30.9694 29.2227 31.0115 29.2733C31.1296 29.4166 30.8176 29.0119 30.9651 29.2143C31.1127 29.4124 31.256 29.619 31.391 29.8256C31.7029 30.3104 31.9685 30.8206 32.192 31.3476C32.1498 31.2464 32.1077 31.1452 32.0655 31.044C32.4112 31.8661 32.6431 32.7262 32.7654 33.6115C32.7485 33.4977 32.7359 33.3881 32.719 33.2743C32.7569 33.7211 32.7864 34.168 32.7864 34.6191C32.7864 35.281 33.3682 35.9134 34.0512 35.8839C34.7342 35.8544 35.316 35.3274 35.316 34.6191C35.3118 32.4606 34.6921 30.2893 33.5116 28.4765C32.3606 26.7142 30.7248 25.2344 28.8024 24.3575C27.8243 23.9106 26.8082 23.5733 25.7374 23.4215C24.5147 23.2487 23.3385 23.2487 22.1201 23.4342C20.0079 23.7504 18.0306 24.7454 16.4327 26.1451C14.8475 27.5363 13.6755 29.4082 13.081 31.4319C12.3812 33.8055 12.4782 36.47 13.4141 38.7634C13.9116 39.9861 14.5693 41.0822 15.4293 42.0856C16.1756 42.9541 17.082 43.7045 18.0601 44.3074C20.0753 45.5469 22.5206 46.1372 24.8773 45.9264C27.3352 45.7071 29.6203 44.7417 31.4837 43.1185C33.3387 41.5038 34.6625 39.2019 35.1052 36.7819C35.2359 36.0694 35.3118 35.3485 35.316 34.6234C35.3202 33.9615 34.7342 33.3291 34.0512 33.3586C33.364 33.3839 32.7864 33.9066 32.7864 34.6191Z" fill="#1E1E1E"/>
					<path d="M17.9128 36.0528C18.853 36.9929 19.7931 37.9331 20.7333 38.8733C20.8682 39.0082 21.0031 39.1431 21.1338 39.2738C21.6186 39.7586 22.4365 39.7586 22.9214 39.2738C23.676 38.5191 24.4265 37.7687 25.1811 37.014C26.3827 35.8125 27.58 34.6151 28.7816 33.4136C29.0556 33.1395 29.3296 32.8655 29.6079 32.5873C30.0759 32.1193 30.1096 31.2592 29.6079 30.7997C29.102 30.3359 28.3178 30.298 27.8203 30.7997C27.0657 31.5543 26.3152 32.3048 25.5606 33.0594C24.359 34.261 23.1617 35.4583 21.9601 36.6599C21.6861 36.9339 21.4121 37.2079 21.1338 37.4862C21.7283 37.4862 22.3269 37.4862 22.9214 37.4862C21.9812 36.546 21.0411 35.6059 20.1009 34.6657C19.966 34.5308 19.8311 34.3959 19.7004 34.2652C19.2324 33.7972 18.3724 33.7635 17.9128 34.2652C17.4491 34.7711 17.4153 35.5511 17.9128 36.0528Z" fill="#1E1E1E"/>
					</g>
					<defs>
					<clipPath id="clip0_2109_5754">
					<rect width="44.9703" height="44.9703" fill="white" transform="translate(0.586426)"/>
					</clipPath>
					</defs>
				</svg>
				</span>
				<h4 class="mt-3">Navarea</h4>
				<p>85 New Items</p>
				</div>
			</div>
			</div>
			<div class="col-md-6">
			<div class="card chart-card  p-4 align-items-center justify-content-center d-flex">
				<div class="text-center">
				<span class="">
				<svg width="46" height="45" viewBox="0 0 46 45" fill="none" xmlns="http://www.w3.org/2000/svg">
					<g clip-path="url(#clip0_2109_5756)">
					<path d="M7.18551 44.9701H39.4468C40.1598 44.9701 40.8436 44.6869 41.3478 44.1827C41.852 43.6785 42.1352 42.9947 42.1352 42.2817V4.64352C42.1352 3.9305 41.852 3.24668 41.3478 2.7425C40.8436 2.23832 40.1598 1.95508 39.4468 1.95508H7.18551C6.47249 1.95508 5.78868 2.23832 5.2845 2.7425C4.78032 3.24668 4.49707 3.9305 4.49707 4.64352V42.2817C4.49707 42.9947 4.78032 43.6785 5.2845 44.1827C5.78868 44.6869 6.47249 44.9701 7.18551 44.9701ZM7.18551 4.64352H39.4468V42.2817H7.18551V4.64352ZM32.7257 10.0204H21.9719C21.6154 10.0204 21.2735 10.162 21.0214 10.4141C20.7693 10.6662 20.6277 11.0081 20.6277 11.3646C20.6277 11.7211 20.7693 12.063 21.0214 12.3151C21.2735 12.5672 21.6154 12.7088 21.9719 12.7088H32.7257C33.0822 12.7088 33.4241 12.5672 33.6762 12.3151C33.9283 12.063 34.0699 11.7211 34.0699 11.3646C34.0699 11.0081 33.9283 10.6662 33.6762 10.4141C33.4241 10.162 33.0822 10.0204 32.7257 10.0204ZM32.7257 18.0857H13.9066C13.5501 18.0857 13.2082 18.2273 12.9561 18.4794C12.704 18.7315 12.5624 19.0734 12.5624 19.4299C12.5624 19.7864 12.704 20.1284 12.9561 20.3804C13.2082 20.6325 13.5501 20.7742 13.9066 20.7742H32.7257C33.0822 20.7742 33.4241 20.6325 33.6762 20.3804C33.9283 20.1284 34.0699 19.7864 34.0699 19.4299C34.0699 19.0734 33.9283 18.7315 33.6762 18.4794C33.4241 18.2273 33.0822 18.0857 32.7257 18.0857ZM32.7257 26.151H13.9066C13.5501 26.151 13.2082 26.2927 12.9561 26.5447C12.704 26.7968 12.5624 27.1387 12.5624 27.4953C12.5624 27.8518 12.704 28.1937 12.9561 28.4458C13.2082 28.6979 13.5501 28.8395 13.9066 28.8395H32.7257C33.0822 28.8395 33.4241 28.6979 33.6762 28.4458C33.9283 28.1937 34.0699 27.8518 34.0699 27.4953C34.0699 27.1387 33.9283 26.7968 33.6762 26.5447C33.4241 26.2927 33.0822 26.151 32.7257 26.151ZM32.7257 34.2164H13.9066C13.5501 34.2164 13.2082 34.358 12.9561 34.6101C12.704 34.8622 12.5624 35.2041 12.5624 35.5606C12.5624 35.9171 12.704 36.259 12.9561 36.5111C13.2082 36.7632 13.5501 36.9048 13.9066 36.9048H32.7257C33.0822 36.9048 33.4241 36.7632 33.6762 36.5111C33.9283 36.259 34.0699 35.9171 34.0699 35.5606C34.0699 35.2041 33.9283 34.8622 33.6762 34.6101C33.4241 34.358 33.0822 34.2164 32.7257 34.2164Z" fill="#1E1E1E"/>
					</g>
					<defs>
					<clipPath id="clip0_2109_5756">
					<rect width="44.9703" height="44.9703" fill="white" transform="translate(0.586426)"/>
					</clipPath>
					</defs>
				</svg>

				</span>
				<h4 class="mt-3">T&P Notices</h4>
				<p>30 Support New Cases</p>
				</div>
			</div>
			</div>
			<div class="col-md-6">
			<div class="card chart-card  p-4 align-items-center justify-content-center d-flex">
				<div class="text-center">
				<span class="">
				<svg width="44" height="52" viewBox="0 0 44 52" fill="none" xmlns="http://www.w3.org/2000/svg">
				<path d="M42.9952 13.3664L30.8913 1.65034C30.1553 0.934247 29.1508 0.526471 28.1164 0.526471L5.32076 0.466797C2.55584 0.466797 0.308105 2.69464 0.308105 5.43967V46.3962C0.308105 49.0915 2.62546 51.379 5.37049 51.379H39.0866C41.7819 51.379 43.9699 49.1413 43.9699 46.3863V15.7435C43.9699 14.8185 43.6218 13.9731 42.9952 13.3664V13.3664ZM30.8415 7.14039L37.0974 13.1874H31.9256C31.3488 13.1874 30.8415 12.7398 30.8415 12.2326V7.14039ZM39.0866 47.4007H5.37049C4.81353 47.4007 4.2864 46.9134 4.2864 46.3863V5.43967C4.2864 4.91254 4.77374 4.44509 5.32076 4.44509L26.8632 4.50477V12.2326C26.8632 14.9478 29.1309 17.1657 31.9256 17.1657H39.9916V46.3863C39.9916 46.8836 39.6535 47.4007 39.0866 47.4007Z" fill="#1E1E1E"/>
				</svg>

				</span>
				<h4 class="mt-3">Navtex</h4>
				<p>20 New Packages</p>
				</div>
			</div>
			</div>
			<div class="col-md-6">
			<div class="card chart-card  p-4 align-items-center justify-content-center d-flex">
				<div class="text-center">
				<span class="">
				<svg width="44" height="52" viewBox="0 0 44 36" fill="none" xmlns="http://www.w3.org/2000/svg">
				<path d="M42.3615 0.610708L1.04511 17.334C0.6546 17.4916 0.408189 17.8806 0.431725 18.3014C0.455742 18.7222 0.744903 19.0805 1.15079 19.1939L13.6798 22.6744L21.6745 35.4897C21.8566 35.7808 22.1741 35.9527 22.5093 35.9527C22.5684 35.9527 22.6285 35.947 22.688 35.9364C23.0857 35.8634 23.3975 35.5541 23.4748 35.1573L25.2232 26.1827L36.8324 30.3568C37.1004 30.452 37.3992 30.4279 37.6495 30.2867C37.8988 30.1465 38.0741 29.9034 38.1298 29.6229L43.6949 1.71452C43.766 1.36003 43.6363 0.994976 43.3578 0.764415C43.0787 0.534816 42.6968 0.475254 42.3615 0.610708ZM22.0213 32.3281L15.7019 22.1981L31.6386 13.6143L23.6881 24.2816C23.6862 24.2841 23.6861 24.2871 23.6842 24.2897C23.6636 24.318 23.6572 24.3536 23.6397 24.3841C23.588 24.4737 23.541 24.564 23.52 24.6612C23.5184 24.6685 23.5127 24.6739 23.5113 24.6812L22.0213 32.3281ZM36.4236 28.1185L26.0591 24.3925L35.8679 11.2319C36.1436 10.862 36.1254 10.35 35.8237 10.0012C35.5221 9.6506 35.0177 9.55934 34.6128 9.77741L14.1938 20.7749L4.46461 18.0718L41.409 3.11805L36.4236 28.1185Z" fill="#1E1E1E"/>
				</svg>

				</span>
				<h4 class="mt-3">Total</h4>
				<p>24 Upgraded Boxed</p>
				</div>
			</div>
			</div>
			</div>
				
			</div>
			<div class="col-md-7">
				<div class="card chart-card">
					<div id="columnchartdiv"></div>
				</div>
			</div>
		</div>
 	  </div>



 	</div>


	<script>
//line chart
am5.ready(function() {

// Create root element
// https://www.amcharts.com/docs/v5/getting-started/#Root_element
var root = am5.Root.new("chartdiv");


// Set themes
// https://www.amcharts.com/docs/v5/concepts/themes/
root.setThemes([
  am5themes_Animated.new(root)
]);


// Create chart
// https://www.amcharts.com/docs/v5/charts/xy-chart/
var chart = root.container.children.push(am5xy.XYChart.new(root, {
  panX: true,
  panY: true,
  wheelX: "panX",
  wheelY: "zoomX",
  pinchZoomX:true
}));

chart.get("colors").set("step", 3);


// Add cursor
// https://www.amcharts.com/docs/v5/charts/xy-chart/cursor/
var cursor = chart.set("cursor", am5xy.XYCursor.new(root, {}));
cursor.lineY.set("visible", false);


// Create axes
// https://www.amcharts.com/docs/v5/charts/xy-chart/axes/
var xAxis = chart.xAxes.push(am5xy.DateAxis.new(root, {
  maxDeviation: 0.3,
  baseInterval: {
    timeUnit: "day",
    count: 1
  },
  renderer: am5xy.AxisRendererX.new(root, { minorGridEnabled: true }),
  tooltip: am5.Tooltip.new(root, {})
}));

var yAxis = chart.yAxes.push(am5xy.ValueAxis.new(root, {
  maxDeviation: 0.3,
  renderer: am5xy.AxisRendererY.new(root, {})
}));


// Add series
// https://www.amcharts.com/docs/v5/charts/xy-chart/series/
var series = chart.series.push(am5xy.LineSeries.new(root, {
  name: "Series 1",
  xAxis: xAxis,
  yAxis: yAxis,
  valueYField: "value1",
  valueXField: "date",
  tooltip: am5.Tooltip.new(root, {
    labelText: "{valueX}: {valueY}\n{previousDate}: {value2}"
  })
}));

series.strokes.template.setAll({
  strokeWidth: 2
});

series.get("tooltip").get("background").set("fillOpacity", 0.5);

var series2 = chart.series.push(am5xy.LineSeries.new(root, {
  name: "Series 2",
  xAxis: xAxis,
  yAxis: yAxis,
  valueYField: "value2",
  valueXField: "date"
}));
series2.strokes.template.setAll({
  strokeDasharray: [2, 2],
  strokeWidth: 2
});

// Set date fields
// https://www.amcharts.com/docs/v5/concepts/data/#Parsing_dates
root.dateFormatter.setAll({
  dateFormat: "yyyy-MM-dd",
  dateFields: ["valueX"]
});


// Set data
var data = [{
  date: new Date(2019, 5, 12).getTime(),
  value1: 50,
  value2: 48,
  previousDate: new Date(2019, 5, 5)
}, {
  date: new Date(2019, 5, 13).getTime(),
  value1: 53,
  value2: 51,
  previousDate: "2019-05-06"
}, {
  date: new Date(2019, 5, 14).getTime(),
  value1: 56,
  value2: 58,
  previousDate: "2019-05-07"
}, {
  date: new Date(2019, 5, 15).getTime(),
  value1: 52,
  value2: 53,
  previousDate: "2019-05-08"
}, {
  date: new Date(2019, 5, 16).getTime(),
  value1: 48,
  value2: 44,
  previousDate: "2019-05-09"
}, {
  date: new Date(2019, 5, 17).getTime(),
  value1: 47,
  value2: 42,
  previousDate: "2019-05-10"
}, {
  date: new Date(2019, 5, 18).getTime(),
  value1: 59,
  value2: 55,
  previousDate: "2019-05-11"
}]

series.data.setAll(data);
series2.data.setAll(data);


// Make stuff animate on load
// https://www.amcharts.com/docs/v5/concepts/animations/
series.appear(1000);
series2.appear(1000);
chart.appear(1000, 100);

}); // end am5.ready()

//end line chart

//pie chart start
am5.ready(function() {

// Create root element
// https://www.amcharts.com/docs/v5/getting-started/#Root_element
var root = am5.Root.new("piechartdiv");

// Set themes
// https://www.amcharts.com/docs/v5/concepts/themes/
root.setThemes([
	  am5themes_Animated.new(root)
	]);

	// Create chart
	// https://www.amcharts.com/docs/v5/charts/percent-charts/pie-chart/
	var chart = root.container.children.push(
	  am5percent.PieChart.new(root, {
	    endAngle: 270
	  })
	);

	// Create series
	// https://www.amcharts.com/docs/v5/charts/percent-charts/pie-chart/#Series
	var series = chart.series.push(
	  am5percent.PieSeries.new(root, {
	    valueField: "value",
	    categoryField: "category",
	    endAngle: 270
	  })
	);

	series.states.create("hidden", {
	  endAngle: -90
	});

	// Set data
	// https://www.amcharts.com/docs/v5/charts/percent-charts/pie-chart/#Setting_data
	series.data.setAll([{
	  category: "Indian East Coast",
	  value: 501.9
	}, {
	  category: "Indian West Coast",
	  value: 301.9
	}, {
	  category: "Bay of Bengal",
	  value: 201.1
	}, {
	  category: "Andaman Sea",
	  value: 165.8
	}, {
	  category: "Arabian Sea",
	  value: 139.9
	}, {
	  category: "Indian Ocean",
	  value: 128.3
	}, {
	  category: "Lakshadweep Sea",
	  value: 99
	}]);

	series.appear(1000, 100);

	}); // end am5.ready()
	
	
	//column chart
	
	am5.ready(function() {


// Create root element
// https://www.amcharts.com/docs/v5/getting-started/#Root_element
var root = am5.Root.new("columnchartdiv");

// Set themes
// https://www.amcharts.com/docs/v5/concepts/themes/
root.setThemes([
  am5themes_Animated.new(root)
]);

root.dateFormatter.setAll({
  dateFormat: "yyyy-MM-dd",
  dateFields: ["valueX"]
});

var data = [
  {
    date: "2021-01-01",
    steps: 4561
  },
  {
    date: "2021-01-02",
    steps: 5687
  },
  {
    date: "2021-01-03",
    steps: 6348
  },
  {
    date: "2021-01-04",
    steps: 4878
  },
  {
    date: "2021-01-05",
    steps: 9867
  },
  {
    date: "2021-01-06",
    steps: 7561
  },
  {
    date: "2021-01-07",
    steps: 1287
  },
  {
    date: "2021-01-08",
    steps: 3298
  },
  {
    date: "2021-01-09",
    steps: 5697
  },
  {
    date: "2021-01-10",
    steps: 4878
  },
  {
    date: "2021-01-11",
    steps: 8788
  },
  {
    date: "2021-01-12",
    steps: 9560
  },
  {
    date: "2021-01-13",
    steps: 11687
  },
  {
    date: "2021-01-14",
    steps: 5878
  },
  {
    date: "2021-01-15",
    steps: 9789
  },
  {
    date: "2021-01-16",
    steps: 3987
  },
  {
    date: "2021-01-17",
    steps: 5898
  },
  {
    date: "2021-01-18",
    steps: 9878
  },
  {
    date: "2021-01-19",
    steps: 13687
  },
  {
    date: "2021-01-20",
    steps: 6789
  },
  {
    date: "2021-01-21",
    steps: 4531
  },
  {
    date: "2021-01-22",
    steps: 5856
  },
  {
    date: "2021-01-23",
    steps: 5737
  },
  {
    date: "2021-01-24",
    steps: 9987
  },
  {
    date: "2021-01-25",
    steps: 16457
  },
  {
    date: "2021-01-26",
    steps: 7878
  },
  {
    date: "2021-01-27",
    steps: 6845
  },
  {
    date: "2021-01-28",
    steps: 4659
  },
  {
    date: "2021-01-29",
    steps: 7892
  },
  {
    date: "2021-01-30",
    steps: 7362
  },
  {
    date: "2021-01-31",
    steps: 3268
  }
];

// Create chart
// https://www.amcharts.com/docs/v5/charts/xy-chart/
var chart = root.container.children.push(
  am5xy.XYChart.new(root, {
    focusable: true,
    panX: true,
    panY: false,
    wheelX: "panX",
    wheelY: "none",
    paddingLeft: 0,
    paddingRight: 0
  })
);

var easing = am5.ease.linear;

// hide zoomout button
chart.zoomOutButton.set("forceHidden", true);

// add label
chart.plotContainer.children.push(
  am5.Label.new(root, { text: "Pan chart to change date", x: 100, y: 50 })
);

// Create axes
// https://www.amcharts.com/docs/v5/charts/xy-chart/axes/
var xRenderer = am5xy.AxisRendererX.new(root, {
  minGridDistance: 50,
  strokeOpacity: 0.2,
  minorGridEnabled: true
});
xRenderer.grid.template.set("forceHidden", true);

var xAxis = chart.xAxes.push(
  am5xy.DateAxis.new(root, {
    maxDeviation: 0.49,
    snapTooltip: false,
    baseInterval: {
      timeUnit: "day",
      count: 1
    },
    renderer: xRenderer,
    tooltip: am5.Tooltip.new(root, {})
  })
);

var yRenderer = am5xy.AxisRendererY.new(root, { inside: true });
yRenderer.grid.template.set("forceHidden", true);

var yAxis = chart.yAxes.push(
  am5xy.ValueAxis.new(root, {
    maxDeviation: 0,
    renderer: yRenderer
  })
);

// Add series
// https://www.amcharts.com/docs/v5/charts/xy-chart/series/
var series = chart.series.push(
  am5xy.ColumnSeries.new(root, {
    xAxis: xAxis,
    yAxis: yAxis,
    valueYField: "steps",
    valueXField: "date",
    tooltip: am5.Tooltip.new(root, {
      pointerOrientation: "vertical",
      labelText: "{valueY}"
    })
  })
);

series.columns.template.setAll({
  cornerRadiusTL: 15,
  cornerRadiusTR: 15,
  maxWidth: 30,
  strokeOpacity: 0
});

series.columns.template.adapters.add("fill", function (fill, target) {
  if (target.dataItem.get("valueY") < 6000) {
    return am5.color(0xdadada);
  }
  return fill;
});

// Set up data processor to parse string dates
// https://www.amcharts.com/docs/v5/concepts/data/#Pre_processing_data
series.data.processor = am5.DataProcessor.new(root, {
  dateFormat: "yyyy-MM-dd",
  dateFields: ["date"]
});

series.data.setAll(data);

// do not allow tooltip  to move horizontally
series.get("tooltip").adapters.add("x", function (x) {
  return chart.plotContainer.toGlobal({
    x: chart.plotContainer.width() / 2,
    y: 0
  }).x;
});

// add ranges
var goalRange = yAxis.createAxisRange(yAxis.makeDataItem({
  value: 6000
}));

goalRange.get("grid").setAll({
  forceHidden: false,
  strokeOpacity: 0.2
});

var goalLabel = goalRange.get("label");

goalLabel.setAll({
  centerY: am5.p100,
  centerX: am5.p100,
  text: "Goal"
});

// put to other side
goalLabel.adapters.add("x", function (x) {
  return chart.plotContainer.width();
});

var goalRange2 = yAxis.createAxisRange(yAxis.makeDataItem({
  value: 12000
}));

goalRange2.get("grid").setAll({
  forceHidden: false,
  strokeOpacity: 0.2
});

var goalLabel2 = goalRange2.get("label");

goalLabel2.setAll({
  centerY: am5.p100,
  centerX: am5.p100,
  text: "2 x Goal"
});

// put to other side
goalLabel2.adapters.add("x", function (x) {
  return chart.plotContainer.width();
});

// reposition when width changes
chart.plotContainer.onPrivate("width", function () {
  goalLabel.markDirtyPosition();
  goalLabel2.markDirtyPosition();
});

// Add cursor
// https://www.amcharts.com/docs/v5/charts/xy-chart/cursor/
var cursor = chart.set("cursor", am5xy.XYCursor.new(root, {
  alwaysShow: true,
  behavior: "none",
  positionX: 0.5 // make it always be at the center
}));
cursor.lineY.set("visible", false);

// zoom to last 11 days
series.events.on("datavalidated", function () {
  var toTime =
    series.dataItems[series.dataItems.length - 1].get("valueX") +
    am5.time.getDuration("day", 1);
  var fromTime = series.dataItems[series.dataItems.length - 11].get("valueX");

  xAxis.zoomToValues(fromTime, toTime);
});

// when plot are is released, round zoom to nearest days
chart.plotContainer.events.on("globalpointerup", function () {
  var dayDuration = am5.time.getDuration("day", 1);

  var firstTime = am5.time
    .round(new Date(series.dataItems[0].get("valueX")), "day", 1)
    .getTime();
  var lastTime =
    series.dataItems[series.dataItems.length - 1].get("valueX") + dayDuration;
  var totalTime = lastTime - firstTime;
  var days = totalTime / dayDuration;

  var roundedStart =
    firstTime + Math.round(days * xAxis.get("start")) * dayDuration;
  var roundedEnd =
    firstTime + Math.round(days * xAxis.get("end")) * dayDuration;

  xAxis.zoomToValues(roundedStart, roundedEnd);
});

// Make stuff animate on load
// https://www.amcharts.com/docs/v5/concepts/animations/
chart.appear(1000, 50);

});

</script>

  