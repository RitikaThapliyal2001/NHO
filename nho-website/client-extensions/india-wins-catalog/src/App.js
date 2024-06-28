import { GoogleMap, RectangleF, useJsApiLoader, DrawingManagerF } from '@react-google-maps/api';
import { useEffect, useMemo, useRef, useState } from 'react';
import { appURL, decodeHtml, deleteTooltip, format, getColor, googleMapsApiKey, injectTooltip, logo, mapOptions, moveTooltip, params, toChartCord } from './utils';
import Cookies from 'universal-cookie';
import axios from 'axios';
import { IoIosArrowBack } from "react-icons/io";
import { IoIosArrowForward } from "react-icons/io";
import Loader from './loader';
import { IoMdHome } from "react-icons/io";
import { useForm } from 'react-hook-form';

function App() {

  const {register, handleSubmit, reset} = useForm(); 
  const [loading,setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [hideInfo,setHideInfo] = useState(true);
  const [searchType,setSearchType] = useState('chart');
  const [scaleRange,setScaleRange] = useState(["1500K-11000K","350K-1500K","90K-350K","45K-90K","22K-45K","<-22K"])
  const [encOptions,setEncOptions] = useState(["Overview","General","Coastal","Approach","Harbour","Berthing"])
  const cookies = new Cookies();
  const currentYear = new Date().getFullYear();
  const years = [];
  for (let year = currentYear; year >= 1980; year--) {
        years.push(year);
  }

  const [width, setWidth] = useState(window.innerWidth);
  const [showSidebar,setShowSidebar] = useState(false);
  const sidebarRef = useRef(null);
  const mapRef = useRef(null);
  const openModal = useRef(null);
  const [modalData,setModalData] = useState(null);
  const [allCharts,setAllCharts] = useState([]);
  const [allEncs,setAllEncs] = useState([]);
  const [renderData,setRenderData] = useState([]);
  const [renderMode,setRenderMode] = useState('chart')

  useEffect(() => {
    const handleResize = () => {
      setWidth(window.innerWidth);
    };

    window.addEventListener('resize', handleResize);

    // Cleanup the event listener on component unmount
    return () => {
      window.removeEventListener('resize', handleResize);
    };
  }, []);

  useEffect(()=>{
    let token = cookies.get('X-ACCESS-TOKEN')
    if(token){
      getWarningsData(token);
    }
    else{
      getAuthToken()
    }

  },[])

  useEffect(()=>{
    if(error){
      console.error(error);
    }
  },[error])

  const getAuthToken = async () => {
    try {
      const response = await axios.post(`${appURL}/o/oauth2/token`, params, {
        headers: {
          'Content-Type': 'application/x-www-form-urlencoded',
          'Accept': 'application/json',
        },
      });

      if(response.data.access_token){
        cookies.set('X-ACCESS-TOKEN',response.data.access_token,{sameSite:'strict',path:'/',expires: new Date(new Date().getTime()+60*60*24*1000)});
        getWarningsData(response.data.access_token);
      }
      else{
        setError("Token not available.")
        console.warn("Unable to generate access token.")
      }
    } catch (err) {
      setError(err);
      console.warn(err.message);
    }
  };

  const getWarningsData = async (token) => {
    setLoading(true);
    try {
      const response = await axios.get(`${appURL}/o/nho-headless/map/catalog`, {
        headers: {
          Authorization: `Bearer ${token}`,
        },
      });
      const [{ OCCharts }, { ENCCharts } ] = response.data;

      if (OCCharts && Array.isArray(OCCharts) && OCCharts.length > 0) {
        let renderChartData = OCCharts.slice().sort((a, b) => parseFloat(b.scale) - parseFloat(a.scale));
        setAllCharts(renderChartData);
        setRenderData(renderChartData);
      }

      if (ENCCharts && Array.isArray(ENCCharts) && ENCCharts.length > 0) {
        let encDataCopy = ENCCharts.map((item)=>{
          return ({...item,latFrom:item.LatFrom,latTo:item.LatTo,longFrom:item.LongFrom,longTo:item.LongTo});
        });
        setAllEncs(encDataCopy.slice().sort((a, b) => parseFloat(b.scale) - parseFloat(a.scale)));
      }
      
      setLoading(false);
    } catch (err) {
      if (err.response && err.response.status === 401) {
        getAuthToken();
      } else {
        setError(err);
        console.warn(err.message);
        setLoading(false);
      }
    }
  };

  const { isLoaded } = useJsApiLoader({
    id: 'google-map-script',
    googleMapsApiKey: googleMapsApiKey,
    libraries:['drawing']
  });

  const mapContainerStyle = {
    width: '100%',
    height: width < 1024 ? `calc(100vh - 60px)` : '100vh',
  };

  const wrapperClass = useMemo(()=>{
    return width < 1024 &&  showSidebar ? 'india-wins-md-wrapper' : '';
  })

  const handleOnBlur = (event) => {
    if (event.target === sidebarRef.current) {
      setShowSidebar(prev => !prev) 
    } else {
      event.stopPropagation(); // Prevent bubbling to parent if clicked on child
    }
  };

  function handleMouseOver(props,e,title){
    props.setOptions({ fillOpacity: 0.6 });
    injectTooltip(e, title);
  }

  function handleMouseOut(e){
    this.setOptions({ fillOpacity: 0.1});
    deleteTooltip(e);
  }

  const handleRectangleClick = (bounds,chart) => {
    if(!hideInfo){
    setHideInfo(true);
    }
    if (mapRef.current) {
      mapRef.current.fitBounds(bounds, {
        left: 50,
        right: 50,
        top: 50,
        bottom: 50
      });

      // Calculate the center of the bounds
      const center = {
        lat: (bounds.north + bounds.south) / 2,
        lng: (bounds.east + bounds.west) / 2
      };

      // Set the center after fitting the bounds to ensure it's centered
      mapRef.current.panTo(center);
    }
    if(chart){
      setModalData(chart);
    }
    else{
      setModalData(null);
    }
    if(openModal && openModal.current){
      openModal.current.click();
    }
  };

  const handleFocusChart = (bounds) => {
    if(!hideInfo){
      setHideInfo(true);
    }
      if (mapRef.current) {
        mapRef.current.fitBounds(bounds, {
          left: 50,
          right: 50,
          top: 50,
          bottom: 50
        });
  
        // Calculate the center of the bounds
        const center = {
          lat: (bounds.north + bounds.south) / 2,
          lng: (bounds.east + bounds.west) / 2
        };
  
        // Set the center after fitting the bounds to ensure it's centered
        mapRef.current.panTo(center);
      }
  }


  const handleScaleChange = (e) =>{
    const value = e.target.value;
    if(scaleRange.includes(value)){
      let filterScaleRange = [...scaleRange].filter((el) => el !== value);
      setScaleRange(filterScaleRange);
    }else{
      let filterScaleRange = [...scaleRange,value]
      setScaleRange(filterScaleRange);
    }
  }

  const handleEncOptionChange = (e) =>{
    const value = e.target.value;
    if(encOptions.includes(value)){
      let filteredOption = [...encOptions].filter((el) => el !== value);
      setEncOptions(filteredOption);
    }else{
      let filteredOption = [...encOptions,value]
      setEncOptions(filteredOption);
    }
  }

  const handleSearchInChart = (data) =>{
    if(searchType !== renderMode){
      setRenderMode(searchType);
    }

    if(searchType == "chart"){
      let filteredChartData = [...allCharts]
      if(data.intNo.trim() && filteredChartData.length > 0){
        filteredChartData = filteredChartData.filter((el)=> el.intValue.trim() == data.intNo.trim());
      }
      if(data.chartNo.trim() && filteredChartData.length > 0){
        filteredChartData = filteredChartData.filter((el)=> el.chartNo.trim() == data.chartNo.trim());
      }
      if(data.chartTitle.trim() && filteredChartData.length > 0){
        filteredChartData = filteredChartData.filter((el)=> el.name.trim().toLowerCase().includes(data.chartTitle.trim().toLowerCase()));
      }
      if(data.folio.trim() && filteredChartData.length > 0){
        filteredChartData = filteredChartData.filter((el)=> el.folio.trim() == data.folio.trim());
      }
      if(data.pubYear.trim() && filteredChartData.length > 0){
        filteredChartData = filteredChartData.filter((el)=> new Date(el.Dpub).getFullYear() == data.pubYear.trim());
      }
      let allScaleRange = ["1500K-11000K","350K-1500K","90K-350K","45K-90K","22K-45K","<-22K"];
      let allScaleEnable = true;

      for (let i = 0; i < allScaleRange.length; i++) {
        if(!scaleRange.includes(allScaleRange[i])){
          allScaleEnable = false;
        }
      }
      if(!allScaleEnable && scaleRange.length > 0){
        let filteredChartDataCOpy = [];
        if(scaleRange.includes("1500K-11000K")){
          let rangeItem = filteredChartData.filter((item) => Number(item.scale) <= 11000000 && Number(item.scale) > 1500000);
          filteredChartDataCOpy = [...filteredChartDataCOpy,...rangeItem]
        }
        if(scaleRange.includes("350K-1500K")){
          let rangeItem = filteredChartData.filter((item) => Number(item.scale) <= 1500000 && Number(item.scale) > 350000);
          filteredChartDataCOpy = [...filteredChartDataCOpy,...rangeItem]
        }
        if(scaleRange.includes("90K-350K")){
          let rangeItem = filteredChartData.filter((item) => Number(item.scale) <= 350000 && Number(item.scale) > 90000);
          filteredChartDataCOpy = [...filteredChartDataCOpy,...rangeItem]
        }
        if(scaleRange.includes("45K-90K")){
          let rangeItem = filteredChartData.filter((item) => Number(item.scale) <= 90000 && Number(item.scale) > 45000);
          filteredChartDataCOpy = [...filteredChartDataCOpy,...rangeItem]
        }
        if(scaleRange.includes("22K-45K")){
          let rangeItem = filteredChartData.filter((item) => Number(item.scale) <= 45000 && Number(item.scale) > 22000);
          filteredChartDataCOpy = [...filteredChartDataCOpy,...rangeItem]
        }
        if(scaleRange.includes("<-22K")){
          let rangeItem = filteredChartData.filter((item) => Number(item.scale) <= 22000);
          filteredChartDataCOpy = [...filteredChartDataCOpy,...rangeItem]
        }
        filteredChartData = filteredChartDataCOpy;
      }
      let renderChartData = filteredChartData.slice().sort((a, b) => parseFloat(b.scale) - parseFloat(a.scale));
      setRenderData(renderChartData);
        if(renderChartData.length === 1){
      let bounds = {
        north: toChartCord(renderChartData[0].latTo),
        south: toChartCord(renderChartData[0].latFrom),
        east: toChartCord(renderChartData[0].longTo),
        west: toChartCord(renderChartData[0].longFrom),
      }

      if (mapRef.current) {
        mapRef.current.fitBounds(bounds, {
          left: 50,
          right: 50,
          top: 50,
          bottom: 50
        });
  
        // Calculate the center of the bounds
        const center = {
          lat: (bounds.north + bounds.south) / 2,
          lng: (bounds.east + bounds.west) / 2
        };
  
        // Set the center after fitting the bounds to ensure it's centered
        mapRef.current.panTo(center);
      }
    }
    }
    else{
      let filteredChartData = [...allEncs]
      if(data.encNo.trim() && filteredChartData.length > 0){
        filteredChartData = filteredChartData.filter((el)=> el.EncNum.trim() == data.encNo.trim());
      }
      if(data.chartNo.trim() && filteredChartData.length > 0){
        filteredChartData = filteredChartData.filter((el)=> el.chartNum.trim() == data.chartNo.trim());
      }
      if(data.chartTitle.trim() && filteredChartData.length > 0){
        filteredChartData = filteredChartData.filter((el)=> el.name.trim().toLowerCase().includes(data.chartTitle.trim().toLowerCase()));
      }
      let allScaleRange = ["Overview","General","Coastal","Approach","Harbour","Berthing"];
      let allScaleEnable = true;
      for (let i = 0; i < allScaleRange.length; i++) {
        if(!encOptions.includes(allScaleRange[i])){
          allScaleEnable = false;
        }
      }
      if(!allScaleEnable && encOptions.length > 0){
        let filteredChartDataCOpy = [];
        if(encOptions.includes("Overview")){
          let rangeItem = filteredChartData.filter((item) =>item.category.trim().toLowerCase() == "Overview".toLowerCase());
          filteredChartDataCOpy = [...filteredChartDataCOpy,...rangeItem]
        }
        if(encOptions.includes("General")){
          let rangeItem = filteredChartData.filter((item) =>item.category.trim().toLowerCase() == "General".toLowerCase());
          filteredChartDataCOpy = [...filteredChartDataCOpy,...rangeItem]
        }
        if(encOptions.includes("Coastal")){
          let rangeItem = filteredChartData.filter((item) =>item.category.trim().toLowerCase() == "Coastal".toLowerCase());
          filteredChartDataCOpy = [...filteredChartDataCOpy,...rangeItem]
        }
        if(encOptions.includes("Approach")){
          let rangeItem = filteredChartData.filter((item) =>item.category.trim().toLowerCase() == "Approach".toLowerCase());
          filteredChartDataCOpy = [...filteredChartDataCOpy,...rangeItem]
        }
        if(encOptions.includes("Harbour")){
          let rangeItem = filteredChartData.filter((item) =>item.category.trim().toLowerCase() == "Harbour".toLowerCase());
          filteredChartDataCOpy = [...filteredChartDataCOpy,...rangeItem]
        }
        if(encOptions.includes("Berthing")){
          let rangeItem = filteredChartData.filter((item) =>item.category.trim().toLowerCase() == "Berthing".toLowerCase());
          filteredChartDataCOpy = [...filteredChartDataCOpy,...rangeItem]
        }
        filteredChartData = filteredChartDataCOpy;
      }
      let renderChartData = filteredChartData.slice().sort((a, b) => parseFloat(b.scale) - parseFloat(a.scale));
      console.log(renderChartData, 'renderChartData')
      setRenderData(renderChartData);
      if(renderChartData.length === 1){
        let bounds = {
          north: toChartCord(renderChartData[0].latTo),
          south: toChartCord(renderChartData[0].latFrom),
          east: toChartCord(renderChartData[0].longTo),
          west: toChartCord(renderChartData[0].longFrom),
        }
  
        if (mapRef.current) {
          mapRef.current.fitBounds(bounds, {
            left: 50,
            right: 50,
            top: 50,
            bottom: 50
          });
    
          // Calculate the center of the bounds
          const center = {
            lat: (bounds.north + bounds.south) / 2,
            lng: (bounds.east + bounds.west) / 2
          };
    
          // Set the center after fitting the bounds to ensure it's centered
          mapRef.current.panTo(center);
        }
      }
    }
    if(hideInfo){
      setHideInfo(false)
    }
  }

  return (<>
  {loading ? 
  <Loader/>
  :
  <main className={`india-wins-wrapper ${wrapperClass}`}>
    <header>
        <div className='logo-wrapper'>
          <img src={logo} alt='Indian national hydrographic office' width="40" className='img-fluid me-2'/>
          <h1 className='title'>Indian Warnings Information and Navigation Services</h1>
        </div>
        <div className='toggle-btn'>
          <button type="button" className='btn p-0' onClick={()=>{setShowSidebar(prev => !prev)}}>
          <svg width="40px" height="40px" viewBox="0 -0.5 25 25" fill="none" xmlns="http://www.w3.org/2000/svg">
          <path d="M5.5 7.75C5.08579 7.75 4.75 8.08579 4.75 8.5C4.75 8.91421 5.08579 9.25 5.5 9.25V7.75ZM19.5 9.25C19.9142 9.25 20.25 8.91421 20.25 8.5C20.25 8.08579 19.9142 7.75 19.5 7.75V9.25ZM5.5 11.75C5.08579 11.75 4.75 12.0858 4.75 12.5C4.75 12.9142 5.08579 13.25 5.5 13.25V11.75ZM17.5 13.25C17.9142 13.25 18.25 12.9142 18.25 12.5C18.25 12.0858 17.9142 11.75 17.5 11.75V13.25ZM5.5 15.75C5.08579 15.75 4.75 16.0858 4.75 16.5C4.75 16.9142 5.08579 17.25 5.5 17.25V15.75ZM12.5 17.25C12.9142 17.25 13.25 16.9142 13.25 16.5C13.25 16.0858 12.9142 15.75 12.5 15.75V17.25ZM5.5 9.25H19.5V7.75H5.5V9.25ZM5.5 13.25H17.5V11.75H5.5V13.25ZM5.5 17.25H12.5V15.75H5.5V17.25Z" fill="#000000"/>
          </svg>
          </button>
        </div>
    </header>
    <aside className="warning-control px-3" ref={sidebarRef} onClick={width < 1024 ? handleOnBlur : null}>
      <div className='aside-wrapper'>
        <div className='logo-wrapper'>
          <div className='children'>
          <img src={logo} alt='Indian national hydrographic office' width="40" className='img-fluid me-2'/>
          <h1 className='title'>INHO CHART<br/> ENC CATALOGUE</h1>
          </div>
          <div className='children'>
            <a href='http://nho.giksindia.com' className='back-to-home'>
            <IoMdHome/>
            </a>
          {width < 1024 ? <button type='button ' className='btn p-0' onClick={()=>{setShowSidebar(prev => !prev)}}>
          <svg width="40px" height="40px" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
          <path fill-rule="evenodd" clip-rule="evenodd" d="M22 12C22 17.5228 17.5228 22 12 22C6.47715 22 2 17.5228 2 12C2 6.47715 6.47715 2 12 2C17.5228 2 22 6.47715 22 12ZM8.96963 8.96965C9.26252 8.67676 9.73739 8.67676 10.0303 8.96965L12 10.9393L13.9696 8.96967C14.2625 8.67678 14.7374 8.67678 15.0303 8.96967C15.3232 9.26256 15.3232 9.73744 15.0303 10.0303L13.0606 12L15.0303 13.9696C15.3232 14.2625 15.3232 14.7374 15.0303 15.0303C14.7374 15.3232 14.2625 15.3232 13.9696 15.0303L12 13.0607L10.0303 15.0303C9.73742 15.3232 9.26254 15.3232 8.96965 15.0303C8.67676 14.7374 8.67676 14.2625 8.96965 13.9697L10.9393 12L8.96963 10.0303C8.67673 9.73742 8.67673 9.26254 8.96963 8.96965Z" fill="#1C274C"/>
          </svg>
          </button> : ''}
          </div>
        </div>
        <hr className='mt-1 mb-3'/>
        <div className='search-form-wrapper'>
          <label htmlFor='searchIn'>Search in:</label>
          <select className='form-control mb-1' value={searchType} onChange={(e)=>{setSearchType(e.target.value);reset()}}>
            <option value='chart'>Chart</option>
            <option value="enc">ENC</option>
          </select>
          {searchType === 'chart' ? <>
          <form onSubmit={handleSubmit(handleSearchInChart)}>
          <input type='text' className='form-control my-1' name="intNo" placeholder='INT NO.' {...register('intNo')}/>
          <input type='text' className='form-control my-1' name="chartNo" placeholder='CHART NO.' {...register('chartNo')}/>
          <input type='text' className='form-control my-1' name="chartTitle" placeholder='CHART TITLE' {...register('chartTitle')}/>
          <label htmlFor='searchIn'>PUB YEAR:</label>
          <select className='form-control mb-1' name="pubYear" {...register('pubYear')} defaultValue="">
            <option value="" hidden>--Select--</option>
            <option value='all'>All</option>
            {years.map((item,ind)=>{
              return (<option value={item} key={item +"year"+ ind}>{item}</option>)
            })}
          </select>
          <label htmlFor='searchIn'>FOLIO:</label>
          <select className='form-control mb-1' name="folio" {...register('folio')} defaultValue="">
            <option value="" hidden>--Select--</option>
            <option value='all'>All</option>
            <option value="1">1</option>
            <option value="2">2</option>
            <option value="3">3</option>
            <option value="4">4</option>
            <option value="5">5</option>
            <option value="6">6</option>
          </select>
          <label htmlFor='searchIn'>SCALES:</label>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="scale1" checked={scaleRange.includes('1500K-11000K')} value="1500K-11000K" onChange={handleScaleChange}/><label htmlFor='scale1'>1500K-11000K</label>
          </div>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="scale2" checked={scaleRange.includes('350K-1500K')} value="350K-1500K" onChange={handleScaleChange}/><label htmlFor='scale2'>350K-1500K</label>
          </div>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="scale3" checked={scaleRange.includes('90K-350K')} value="90K-350K" onChange={handleScaleChange}/><label htmlFor='scale3'>90K-350K</label>
          </div>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="scale4" checked={scaleRange.includes('45K-90K')} value="45K-90K" onChange={handleScaleChange}/><label htmlFor='scale4'>45K-90K</label>
          </div>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="scale5" checked={scaleRange.includes('22K-45K')} value="22K-45K" onChange={handleScaleChange}/><label htmlFor='scale5'>22K-45K</label>
          </div>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="scale6" checked={scaleRange.includes('<-22K')} value="<-22K" onChange={handleScaleChange}/><label htmlFor='scale6'>{"<-22K"}</label>
          </div>
          <button type='submit' className='btn india-wins-primary-btn mt-3 w-100'>Search</button>
          </form>
          </>
          :
          <>
           <form onSubmit={handleSubmit(handleSearchInChart)}>
          <input type='text' className='form-control my-1' placeholder='ENC NO.' name="encNo" {...register('encNo')}/>
          <input type='text' className='form-control my-1' placeholder='CHART NO.' name="chartNo" {...register('chartNo')}/>
          <input type='text' className='form-control my-1' placeholder='CHART TITLE' {...register('chartTitle')}/>
          <label htmlFor='searchIn'>CATEGORIES:</label>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="Overview" value="Overview" checked={encOptions.includes("Overview")} onChange={handleEncOptionChange}/><label htmlFor='Overview'>Overview</label>
          </div>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="General" value="General" checked={encOptions.includes("General")} onChange={handleEncOptionChange}/><label htmlFor='General'>General</label>
          </div>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="Coastal" value="Coastal" checked={encOptions.includes("Coastal")} onChange={handleEncOptionChange}/><label htmlFor='Coastal'>Coastal</label>
          </div>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="Approach" value="Approach" checked={encOptions.includes("Approach")} onChange={handleEncOptionChange}/><label htmlFor='Approach'>Approach</label>
          </div>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="Harbour" value="Harbour" checked={encOptions.includes("Harbour")} onChange={handleEncOptionChange}/><label htmlFor='Harbour'>Harbour</label>
          </div>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="Berthing" value="Berthing" checked={encOptions.includes("Berthing")} onChange={handleEncOptionChange}/><label htmlFor='Berthing'>Berthing</label>
          </div>
          <button type='submit' className='btn india-wins-primary-btn mt-3 w-100'>Search</button>
          </form>
          </>
          }
          <a href='http://nho.giksindia.com/web/guest/search-by-chart' target='_blank' className='btn india-wins-secondary-btn mt-2 w-100'>Notices To Mariners</a>
          <button type='button' className='btn india-wins-tertiary-btn mt-2 w-100' onClick={()=>{window.location.reload()}}>Reset & Refresh</button>
        </div>
          <div className='copyright-section'>
            <hr/>
            <p className='copyright-text'>@Copyright Government of India</p>
          </div>
      </div>
    </aside>
    <section className={`google-map-info-area ${hideInfo ? 'toggle-info' : ''}`}>
      <div className='map-area toggle-info'>
        <aside className="info-aside-wrapper text-white">
          <div className='container'>
            <h2 className='warning-title my-3'>Charts Search Result</h2>
            <p>{renderData.length > 0 ? `${renderData.length} item(s) found` : "No Record Found"}</p>
            <div className='table-data-wrapper'>
            {renderData.length > 0 ? <>
            <table>
              <thead>
                <tr>
                  {renderMode == "chart" ?
                  <>
                  <th>Chart No</th>
                  <th>Folio</th>
                  <th>Chart Title</th>
                  <th>Gen Area</th>
                  <th>Pub</th>
                  <th>Scale</th>
                  </>
                  :
                  <>
                  <th>Enc No</th>
                  <th>Chart No</th>
                  <th>Chart Title</th>
                  <th>Category</th>
                  <th>Pub</th>
                  <th>Scale</th>
                  </>
                  }
                </tr>
              </thead>
              <tbody>
                {renderData.map((item,ind)=>{
                  return (<tr key={renderMode + ind}>
                  {renderMode == "chart" ?
                  <>
                  <td className='chart-link' onClick={()=>handleFocusChart({
                        north: toChartCord(item.latTo),
                        south: toChartCord(item.latFrom),
                        east: toChartCord(item.longTo),
                        west: toChartCord(item.longFrom),
                      })}>{item.chartNo}{item.intValue ? `[${item.intValue}]`:""}</td>
                  <td>{item.folio}</td>
                  <td>{item.name}</td>
                  <td>{item.generalArea}</td>
                  <td>{new Date(item.Dpub).getFullYear()}</td>
                  <td>{item.scale.split('.')[0]}</td>
                  </>
                  :
                  <>
                   <td className='chart-link' onClick={()=>handleFocusChart({
                        north: toChartCord(item.latTo),
                        south: toChartCord(item.latFrom),
                        east: toChartCord(item.longTo),
                        west: toChartCord(item.longFrom),
                      })}>{item.EncNum}</td>
                    <td>{item.chartNum}</td>
                    <td>{item.name}</td>
                    <td>{item.category}</td>
                    <td>{new Date(item.Dpub).getFullYear()}</td>
                    <td>{item.scale.split('.')[0]}</td>
                  </>
                  }
                  </tr>)
                })}
              </tbody>
            </table>
            </>
            :
            null}
            </div>
          </div>
          {hideInfo ? 
            null
            :
            <button className='toggle-info-aside-btn close-btn' type='button' onClick={()=>setHideInfo(true)}>
            <IoIosArrowBack/>
          </button>
          }
          
        </aside>
        <div className='custom-google-map-wrapper'>
          <div className='position-relative'>
          {hideInfo ? 
            <button className='toggle-info-aside-btn open-btn' type='button' onClick={()=>setHideInfo(false)}>
              <IoIosArrowForward/>
            </button>
             :
            null
          } 
            {isLoaded ?
              <>            
                  <GoogleMap
                    mapContainerStyle={mapContainerStyle}
                    options={mapOptions}
                    onLoad={map => mapRef.current = map}
                  >
                    <DrawingManagerF 
                      options={{
                        drawingControlOptions:{
                          drawingModes:['marker','rectangle']
                        },
                        rectangleOptions:{
                          fillColor:"black",
                          fillOpacity:0.1,
                          strokeColor:"black",
                          strokeWeight:1
                        }
                      }}
                    />

                    { renderData && Array.isArray(renderData) && renderData.length > 0 && renderData.map((item,index)=>{
                      let title = renderMode == "chart" ? `${item.name ? item.name : ''}${item.chartNo ? ` - ${item.chartNo}` : ""}` : `${item.name ? item.name : ""}${item?.chartNum ? ` - ${item?.chartNum}` : ""}` ;
                      return <RectangleF
                      key={('chart' + index)}
                      bounds= {{
                        north: toChartCord(item.latTo),
                        south: toChartCord(item.latFrom),
                        east: toChartCord(item.longTo),
                        west: toChartCord(item.longFrom),
                      }}
                      options={{
                        fillColor: '#eac600',
                        fillOpacity: 0.10,
                        strokeColor: getColor(item.scale),
                        strokeOpacity: 0.6,
                        strokeWeight: 1,
				                fillColor: "white",
                        zIndex:index
                      }}

                      onClick={() => handleRectangleClick({
                        north: toChartCord(item.latTo),
                        south: toChartCord(item.latFrom),
                        east: toChartCord(item.longTo),
                        west: toChartCord(item.longFrom),
                      },item)}
                      onMouseOver={function(e){handleMouseOver(this,e,title)}}
                      onMouseMove={(e)=>moveTooltip(e)}
                      onMouseOut={handleMouseOut}
                    /> 
                    })}
                  </GoogleMap>
                </>
                :
                <Loader/>
              }
          </div>
        </div>
      </div>
    </section>
    {/* Chart Data modal */}
<button type="button" className="d-none" data-toggle="modal" data-target="#exampleModalCenter" ref={openModal}>
</button>
<div className="modal chart-info-modal fade" id="exampleModalCenter" tabindex="-1" role="dialog" aria-labelledby="exampleModalCenterTitle" aria-hidden="true">
  <div className="modal-dialog modal-dialog-centered" role="document">
    <div className="modal-content">
      {modalData ? 
      <>
      <div className="modal-header">
        <h5 className="modal-title" id="exampleModalLongTitle">
          {renderMode == "chart" ? <>
          {modalData.name ? modalData.name : 'Chart'} - {modalData.chartNo ? modalData.chartNo : '0000'}
          </>
          :
          <>
          {modalData.name ? modalData.name : 'Chart'} - {modalData.chartNum ? modalData.chartNum : '0000'}
          </>
          }
          </h5>
        <button type="button" className="close" data-dismiss="modal" aria-label="Close">
          <span aria-hidden="true">&times;</span>
        </button>
      </div>
      <div className="modal-body px-5">
      {renderMode == "chart" ? <>
          {modalData.name ? <div className='chart-modal-details'><span>Chart Name:</span><span>{modalData.name}</span></div>: null}
          {modalData.latFrom && modalData.longFrom && modalData.latTo && modalData.longTo ? <div className='chart-modal-details'><span>Chart Coordinates:</span><span>{decodeHtml(format(modalData.latFrom,1)+" || "+format(modalData.longFrom,2))} <br/>{decodeHtml(format(modalData.latTo,1)+" || "+format(modalData.longTo,2))}</span></div>: null}
          {modalData.scale ? <div className='chart-modal-details'><span>Chart Scale:</span><span>{modalData.scale}</span></div>: null}
          {modalData.generalArea ? <div className='chart-modal-details'><span>General Area:</span><span>{modalData.generalArea}</span></div>: null}
          {modalData.Dpub ? <div className='chart-modal-details'><span>Date of Publication:</span><span>{modalData.Dpub}</span></div>: null}
          {modalData.reprint ? <div className='chart-modal-details'><span>Reprint:</span><span>{modalData.reprint}</span></div>: null}
        </>
        :
        <>
          {modalData.EncNum ? <div className='chart-modal-details'><span>ENC No:</span><span>{modalData.EncNum}</span></div>: null}
          {modalData.chartNum ? <div className='chart-modal-details'><span>Chart No:</span><span>{modalData.chartNum}</span></div>: null}
          {modalData.name ? <div className='chart-modal-details'><span>ENC Name:</span><span>{modalData.name}</span></div>: null}
          {modalData.latFrom && modalData.longFrom && modalData.latTo && modalData.longTo ? <div className='chart-modal-details'><span>ENC Coordinates:</span><span>{decodeHtml(format(modalData.latFrom,1)+" || "+format(modalData.longFrom,2))} <br/>{decodeHtml(format(modalData.latTo,1)+" || "+format(modalData.longTo,2))}</span></div>: null}
          {modalData.scale ? <div className='chart-modal-details'><span>ENC Scale:</span><span>{modalData.scale}</span></div>: null}
          {modalData.category ? <div className='chart-modal-details'><span>Category:</span><span>{modalData.category}</span></div>: null}
          {modalData.Dpub ? <div className='chart-modal-details'><span>Date of Publication:</span><span>{modalData.Dpub}</span></div>: null}
        </>
      }
      </div>
      </>
      :
      null
      }
    </div>
  </div>
</div>

  </main>
  }
  </>
  );
}

export default App;
