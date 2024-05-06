import { GoogleMap, useJsApiLoader } from '@react-google-maps/api';

function App() {
  const googleMapsApiKey = "AIzaSyDiCaUv3ZKC-Zlo0Jjt3_AJ6Obs2vFc6w0";
  const { isLoaded } = useJsApiLoader({
    id: 'google-map-script',
    googleMapsApiKey: googleMapsApiKey,
  });

  const mapContainerStyle = {
    width: '100%',
    height: '100vh',
  };

  return (<>
  <main className="india-wins-wrapper">
    <section className="container-fluid">
      <div className="row">
          <aside className="col-2">
              <div className='aside-wrapper'>
                <div className='logo-wrapper'>
                  <img src="/logo.png" alt='Indian national hydrographic office' width="30" className='img-fluid me-2'/>
                  <h1 className='title'>India Wins</h1>
                </div>
                <hr className='mt-1 mb-5'/>
                <h2 className='warnings-heading'> Warnings</h2>
                <div className='checkbox-form-wrapper'>
                  <hr/>
                  <div className='d-flex'>
                    <input type='checkbox' id="allWarnings"/>
                    <label htmlFor='allWarnings'>All</label>
                  </div>
                  <div className='d-flex'>
                    <input type='checkbox' id="navarea"/>
                    <label htmlFor='navarea'>Navarea</label>
                  </div>
                  <div className='d-flex'>
                    <input type='checkbox' id="t_p_notices"/>
                    <label htmlFor='t_p_notices'>T&P Notices</label>
                  </div>
                  <div className='d-flex'>
                    <input type='checkbox' id="navtex"/>
                    <label htmlFor='navtex'>Navtex</label>
                  </div>
                  <div className='d-flex'>
                    <input type='checkbox' id="miscellaneous"/>
                    <label htmlFor='miscellaneous'>Miscellaneous</label>
                  </div>
                </div>
                <hr className="mt-5"/>
                <div className='show-all-charts-wrapper'>
                    <input type='checkbox' id="allCharts"/>
                    <label htmlFor='allCharts'>Show All Charts</label>
                  </div>
                  <hr/>
                  <div className='text-center'>
                  <button type='button' className='refresh-btn btn'>Refresh</button>
                  </div>
                  <div className='copyright-section'>
                    <hr/>
                    <p className='copyright-text'>@Copyright Government of India</p>
                  </div>
              </div>
          </aside>
          <section className="col-10">
          <>
    {isLoaded ?
    <GoogleMap
    mapContainerStyle={mapContainerStyle}
    center={{ lat: -4.861277, lng: 86.359059 }}
    zoom={4} 
	  mapTypeId="hybrid"
  />
  :
  <div className="loader">
      
  </div>
   }</>
          </section>
      </div>
    </section>
  </main>
  </>
  );
}

export default App;
