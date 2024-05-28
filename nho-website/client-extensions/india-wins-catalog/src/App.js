import { DrawingManagerF, GoogleMap, RectangleF, useJsApiLoader } from '@react-google-maps/api';
import { useEffect, useMemo, useState } from 'react';
import Cookies from 'universal-cookie';
import axios from 'axios';
import { IoIosArrowBack } from "react-icons/io";
import { IoIosArrowForward } from "react-icons/io";
import { appURL, googleMapsApiKey, logo, mapOptions, params, toChartCord } from './utils';

function App() {

  const [loading,setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [data,setData] = useState(null);
  const [hideInfo,setHideInfo] = useState(true);
  const cookies = new Cookies();

  // Online Catalogue State
  const [searchType,setSearchType] = useState('chart')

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
      const response = await axios.get(`${appURL}/o/nho-headless/map/combined`, {
        headers: {
          Authorization: `Bearer ${token}`,
        },
      });
      const [ { NavTex }, { NavArea }, { NAVTP }, { OCCharts }, { ENCCharts } ] = response.data;
      setData({NavTex, NavArea, NAVTP, OCCharts, ENCCharts});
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

  const allCharts = useMemo(()=>{
    return data && data.OCCharts && Array.isArray(data.OCCharts) && data.OCCharts.length > 0 ? data.OCCharts : [];
  },[data])

  const allEncs = useMemo(()=>{
    return data && data.ENCCharts && Array.isArray(data.ENCCharts) && data.ENCCharts.length > 0 ? data.ENCCharts : [];
  },[data])

  const { isLoaded } = useJsApiLoader({
    id: 'google-map-script',
    googleMapsApiKey: googleMapsApiKey,
    libraries:['drawing']
  });

  const mapContainerStyle = {
    width: '100%',
    height: '100vh',
  };

  return (<>
  {loading ? 
  <div className="loader">
  Loading...
  </div>
  :
  <main className="india-wins-wrapper">
    <aside className="warning-control px-3">
      <div className='aside-wrapper'>
        <div className='logo-wrapper'>
          <img src={logo} alt='Indian national hydrographic office' width="40" className='img-fluid me-2'/>
          <h1 className='title'>INHO CHART<br/> ENC CATALOGUE</h1>
        </div>
        <hr className='my-1'/>
        <div className='search-form-wrapper'>
          <label htmlFor='searchIn'>Search in:</label>
          <select className='form-control mb-1' value={searchType} onChange={(e)=>setSearchType(e.target.value)}>
            <option value='chart'>Chart</option>
            <option value="enc">ENC</option>
          </select>
          {searchType === 'chart' ? <>
          <input type='text' className='form-control my-1' placeholder='INT NO.'/>
          <input type='text' className='form-control my-1' placeholder='CHART NO.'/>
          <input type='text' className='form-control my-1' placeholder='CHART TITLE'/>
          <label htmlFor='searchIn'>PUB YEAR:</label>
          <select className='form-control mb-1'>
            <option value='chart'>Chart</option>
            <option value="enc">ENC</option>
          </select>
          <label htmlFor='searchIn'>FOLIO:</label>
          <select className='form-control mb-1'>
            <option value='chart'>Chart</option>
            <option value="enc">ENC</option>
          </select>
          <label htmlFor='searchIn'>SCALES:</label>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="scale1"/><label htmlFor='scale1'>1500K-11000K</label>
          </div>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="scale1"/><label htmlFor='scale2'>350K-1500K</label>
          </div>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="scale1"/><label htmlFor='scale3'>90K-350K</label>
          </div>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="scale1"/><label htmlFor='scale4'>45K-90K</label>
          </div>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="scale1"/><label htmlFor='scale5'>22K-45K</label>
          </div>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="scale1"/><label htmlFor='scale6'>{"<-22K"}</label>
          </div>
          <button type='button' className='btn btn-primary mt-3 w-100'>Search</button>
          </>
          :
          <>
          <input type='text' className='form-control my-1' placeholder='ENC NO.'/>
          <input type='text' className='form-control my-1' placeholder='CHART NO.'/>
          <input type='text' className='form-control my-1' placeholder='CHART TITLE'/>
          <label htmlFor='searchIn'>CATEGORIES:</label>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="scale1"/><label htmlFor='scale1'>Overview</label>
          </div>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="scale1"/><label htmlFor='scale2'>General</label>
          </div>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="scale1"/><label htmlFor='scale3'>Coastal</label>
          </div>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="scale1"/><label htmlFor='scale4'>Approach</label>
          </div>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="scale1"/><label htmlFor='scale5'>Harbour</label>
          </div>
          <div className='d-flex g-2'>
          <input type='checkbox' className='mr-2' id="scale1"/><label htmlFor='scale6'>Berthing</label>
          </div>
          <button type='button' className='btn btn-primary mt-3 w-100'>Search</button>
          </>
          }
          <button type='button' className='btn btn-warning mt-2 w-100'>Notices To Mariners</button>
        </div>
          <div className='copyright-section'>
            <hr/>
            <p className='copyright-text'>@Copyright Government of India</p>
          </div>
      </div>
    </aside>
    <section className={`google-map-info-area ${hideInfo ? 'toggle-info' : ''}`}>
      <div className='map-area toggle-info'>
        <aside className="info-aside-wrapper">
          <div className='container'>
            {/* Bootstrap 4.0 Tabs */}
            <ul class="nav nav-pills justify-content-center" id="pills-tab" role="tablist">
            <li class="nav-item">
              <a class="nav-link active" id="pills-home-tab" data-toggle="pill" href="#pills-home" role="tab" aria-controls="pills-home" aria-selected="true">Warning Info</a>
            </li>
            <li class="nav-item">
              <a class="nav-link" id="pills-profile-tab" data-toggle="pill" href="#pills-profile" role="tab" aria-controls="pills-profile" aria-selected="false">Chart Info</a>
            </li>
            <li class="nav-item">
              <a class="nav-link" id="pills-contact-tab" data-toggle="pill" href="#pills-contact" role="tab" aria-controls="pills-contact" aria-selected="false">ENC Info</a>
            </li>
          </ul>
          <div class="tab-content text-white" id="pills-tabContent">
            <div class="tab-pane fade show active" id="pills-home" role="tabpanel" aria-labelledby="pills-home-tab">
              {/* Warning Info */}
              <div className='warning-info-wrapper'>
                  <h2 className='warning-title'>
                    Navarea
                  </h2>
                  <hr/>
                  {/* Date */}
                  <div className='common-details'>
                    <p>Date:</p>
                    <p>22-11-2002</p>
                  </div> 
                  
                  {/* message */}
                  <hr/>
                  <div className='message-wrapper'>
                    <h6 className='message-heading'>Message:</h6>
                    <div className='message-content' dangerouslySetInnerHTML={{ __html: 'dshoidsj ojh oisdh oih foisdh so' }}>
                    </div>
                  </div>
                </div>
            </div>
            <div class="tab-pane fade" id="pills-profile" role="tabpanel" aria-labelledby="pills-profile-tab">
              {/* Chart Info */}
              <div className='warning-info-wrapper'>
                  <h2 className='warning-title'>
                  Navarea
                  </h2>
                          <hr/>
                        {/* <h6 className='chart-title'>{item.name}</h6>
                        <div className='common-details'>
                          <p>Chart coordinates:</p>
                          <p>{decodeHtml(format(item.latFrom, 1) + " || " + format(item.longFrom, 2) + " || " + format(item.latTo, 1) + " || " + format(item.longTo, 2))}</p>
                        </div>
                        <div className='common-details'>
                          <p>Chart Scale:</p>
                          <p>{item.scale}</p>
                        </div>
                        <div className='common-details'>
                          <p>General Area:</p>
                          <p>{item.generalArea}</p>
                        </div>
                        <div className='common-details'>
                          <p>Year of Publication:</p>
                          <p>{item.Dpub}</p>
                        </div> */}
                </div>
            </div>
            <div class="tab-pane fade" id="pills-contact" role="tabpanel" aria-labelledby="pills-contact-tab">
              {/* ENC Info */}
                <div className='warning-info-wrapper'>
                  <h2 className='warning-title'>
                  Navarea
                  </h2>
                  {/* {currentWarningEncs && Array.isArray(currentWarningEncs) && currentWarningEncs.length > 0 && currentWarningEncs.map((item)=>{
                    return (<>
                  <hr/>
                  <h6 className='chart-title'>
                    {item.EncNum}
                  </h6>
                  <div className='common-details'>
                    <p>ENC No:</p>
                    <p>{item.EncNum}</p>
                  </div>
                  <div className='common-details'>
                    <p>Chart No:</p>
                    <p>{item.chartNum}</p>
                  </div>
                  <div className='common-details'>
                    <p>ENC Name:</p>
                    <p>{item.name}</p>
                  </div>
                  <div className='common-details'>
                    <p>ENC Coordinates:</p>
                    <p>{decodeHtml(format(item.LatFrom, 1) + " || " + format(item.LongFrom, 2) + " || " + format(item.LatTo, 1) + " || " + format(item.LongTo, 2))}</p>
                  </div>
                  <div className='common-details'>
                    <p>ENC Scale: </p>
                    <p>{item.scale}</p>
                  </div>
                  <div className='common-details'>
                    <p>Category: </p>
                    <p>{item.category}</p>
                  </div>
                  <div className='common-details'>
                    <p>Year of Publication: </p>
                    <p>{item.Dpub}</p>
                  </div>
                  </>
                  )})} */}
                </div>
            </div>
          </div>
          </div>
          {hideInfo ? 
            null
            :
            <button className='toggle-info-aside-btn close-btn' type='button' onClick={()=>setHideInfo(true)}>
            <IoIosArrowBack/>
          </button>
          }
          {hideInfo ? 
            <button className='toggle-info-aside-btn open-btn' type='button' onClick={()=>setHideInfo(false)}>
              <IoIosArrowForward/>
            </button>
             :
            null
          } 
        </aside>
        <div className='custom-google-map-wrapper'>
          <div className='position-relative'>
            {isLoaded ?
              <>            
                  <GoogleMap
                    mapContainerStyle={mapContainerStyle}
                    options={mapOptions}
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
                    {/* Show All rectangles */}

                    { allCharts && Array.isArray(allCharts) && allCharts.length > 0 && allCharts.map((item,index)=>{
                      let title = "Chart No: " + item.chartNo;
                      return <RectangleF
                      key={data.key + ('chart' + index)}
                      bounds= {{
                        north: toChartCord(item.latTo),
                        south: toChartCord(item.latFrom),
                        east: toChartCord(item.longTo),
                        west: toChartCord(item.longFrom),
                      }}
                      options={{
                        fillColor: '#eac600',
                        fillOpacity: 0.0001,
                        strokeColor: '#eac600',
                        strokeOpacity: 0.8,
                        strokeWeight: 2,
                      }}

                      // onMouseOver={function(e){handleMouseOver(this,e,title)}}
                      // onMouseMove={(e)=>moveTooltip(e)}
                      // onMouseOut={handleMouseOut}
                      // onClick={()=>showChartsData(item)}
                    /> 
                    })}
                  </GoogleMap>
                </>
                :
                <div className="loader">
                  Loading...
                </div>
              }
          </div>
          {/* {renderOption && Array.isArray(renderOption) && (renderOption.length === 0 || renderOption.includes('misc')) && allMisc && Array.isArray(allMisc) && allMisc.length > 0 ?
          <div className='misc-warnings-wrapper'>
            <h2>All Miscellaneous Warnings</h2>
            <table border="4">
              <thead>
                <tr>
                  <th>Date</th>
                  <th>Identifier</th>
                  <th>Place</th>
                  <th>Charts</th>
                  <th>Message</th>
                </tr>
              </thead>
              <tbody>
                {allMisc.map((item,index)=>{
                return (<tr key={"miscellaniousWarning"+index}>
                  <td>
                    {formatDate(item.date)}
                  </td>
                  <td>
                  {item.identifier}
                  </td>
                  <td>
                    {item.place}
                  </td>
                  <td>
                    {JSON.parse(item.charts).join(', ')}
                  </td>
                  <td>
                    {item.message}
                  </td>
                </tr>)
                })}
              </tbody>
            </table>
          </div>
          :
          null
        } */}
        </div>
      </div>
    </section>
  </main>
  }
  </>
  );
}

export default App;
