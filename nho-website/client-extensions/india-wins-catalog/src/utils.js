export const params = {
    client_id: 'id-5e75518f-50b0-d798-cd87-47697def7a',
    client_secret: 'secret-cbec6aa7-d95c-a9f7-748d-3a0e6289e8b',
    grant_type:"client_credentials"
  };

export const appURL = "http://nho.giksindia.com";

export const googleMapsApiKey = "AIzaSyARU2rr8X3qHbrz72oVswps5VMjldNFHW4";

export const logo = "http://nho.giksindia.com/documents/d/guest/nho-png";

export const mapOptions = {
	zoom: 3,
	center:  {lat: -4, lng: 81},
	minZoom: 2,
	restriction: {
	latLngBounds: {
	  north: 84,
	  south: -84,
	  east: 179,
	  west: -179,
	}
  },
  styles:[{
	"featureType": "administrative",
	"elementType": "geometry",
	"stylers": [{"visibility": "off"}]
},
{
	"featureType": "poi",
	"stylers": [{"visibility": "off"}]
},
{
	"featureType": "road",
	"stylers": [{"visibility": "off"}]
},
{
	"featureType": "road",
	"elementType": "labels.icon",
	"stylers": [{"visibility": "off"}]
},
{
	"featureType": "transit",
	"stylers": [{"visibility": "off"}]
}],
  mapTypeControl:false,
  streetViewControl: false,
  scaleControl:true,
  gestureHandling: 'cooperative'
}

export function toChartCord(v) {
	var spl, cd, cm, neg = false;
	spl = v.length - 4;
	v = v.toString();
	cd = v.substr(0, spl);
	if (cd == "-" || cd == "" || cd == undefined) { cd = 0; }
	if (eval(cd) < 0) { cd = -cd; neg = true; }
	cm = v.substr(spl, 4);
	spl = (neg ? "-" : "") + (v = eval(cd == "" ? 0 : cd) + eval((cm / 6000).toString().substr(0, 6)));
	return eval(spl);
}


export function format(str, dir) {
	var minus = 0;
	if (eval(str) < 0) {
		str = -str;
		minus = 1;
	}
	if (dir == 1) { if (minus) str += "S"; else str += "N"; }
	if (dir == 2) { if (minus) str += "W"; else str += "E"; }

	let len = str.length;
	let split = len - 5;
	return str.substr(0, split) + "&ordm; " + str.substr(split, 2) + "'." + str.substr(split + 2, 3);
}

export function getColor(a){
	if(a <= 5000) a = "peru";
	else if(a <= 25000) a = "blue";
	else if(a <= 50000) a = "tomato";
	else if(a <= 250000) a = "green";
	else if(a <= 500000) a = "yellow";
	else if(a <= 3500000) a = "pink";
	else a = "red";
	return a;
}

export const decodeHtml = (html) => {
	const txt = document.createElement("textarea");
	txt.innerHTML = html;
	return txt.value;
  };

  /*-------------------
---------------------
create a global variable that will point to the tooltip in the DOM
---------------------
--------------------*/
var tipObj = null;
//offset along x and y in px
var offset = {
	x: 20,
	y: 20
};

export function injectTooltip(event, data) {
	if (!tipObj && event) {
		//create the tooltip object

		tipObj = document.createElement("div");
		tipObj.style.position = 'fixed';
		tipObj.style.background = "white";
		tipObj.style.borderRadius = "5px";
		tipObj.style.padding = "5px";
		tipObj.style.fontFamily = "Arial,Helvetica";
		tipObj.style.textAlign = "left";
		tipObj.innerHTML = data;
		//position it

		tipObj.style.top = event.domEvent.clientY + window.scrollY + offset.y + "px";
		tipObj.style.left = event.domEvent.clientX + window.scrollX + offset.x + "px";
		//add it to the body
		document.body.appendChild(tipObj);
	}
}

export function moveTooltip(event) {
	if (tipObj && event) {
		//position it

		tipObj.style.top = event.domEvent.clientY + window.scrollY + offset.y + "px";
		tipObj.style.left = event.domEvent.clientX + window.scrollX + offset.x + "px";
	}
}

export function deleteTooltip(event) {
	if (tipObj) {
		//delete the tooltip if it exists in the DOM
		document.body.removeChild(tipObj);
		tipObj = null;
	}
}