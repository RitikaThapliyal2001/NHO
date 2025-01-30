package com.nho.hydrographic.notes.web.portlet;

import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCResourceCommand;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.HtmlUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.util.WebKeys;
import com.nho.hydrographic.notes.web.constants.ComNhoHydrographicNotesWebPortletKeys;
import com.nho.service.model.HydrographicNoteForPort;
import com.nho.service.service.HydrographicNoteForPortLocalServiceUtil;

import java.io.IOException;

import javax.portlet.PortletException;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;

import org.osgi.service.component.annotations.Component;

@Component(immediate = true, property = { "javax.portlet.name=" + ComNhoHydrographicNotesWebPortletKeys.COMNHOHYDROGRAPHICNOTESWEB,

"mvc.command.name=/hydrographic/Note/for/port" }, service = MVCResourceCommand.class)
public class HydrographicNoteForPortDataResourceCommand implements MVCResourceCommand {
	private static Log _log=LogFactoryUtil.getLog(HydrographicNoteForPortDataResourceCommand.class.getName());

	@Override
	public boolean serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse)
			throws PortletException {
		_log.info("-----------------started HydrographicNoteForPortDataResourceCommand-----------------");
		JSONObject jsonFeed = JSONFactoryUtil.createJSONObject();
		JSONObject jsonOBJ = JSONFactoryUtil.createJSONObject();
		ThemeDisplay themeDisplay = (ThemeDisplay) resourceRequest.getAttribute(WebKeys.THEME_DISPLAY);
		String date = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "date"));
		String referenceNumber = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "referenceNumber"));
		String nameOfShip = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "nameOfShip"));
		String address = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "address"));
		String telFaxEmail = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "telFaxEmail"));
		String nameOfPort = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "nameOfPort"));
		String location = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "locationNameOfPort"));
		String latitude = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "latitude"));
		String longitude = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "longitude"));
		String principalActivitiesAndTrade = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "principalActivitiesAndTrade"));
		String copyOfPort = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "copyOfPort"));
		String numberOfship = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "numberOfship"));
		String maxSizeOfDraught = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "maxSizeOfDraught"));
		String typePurpose = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "typePurpose"));
		String minimumDepthAtAnchorage = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "minimumDepthAtAnchorage"));
		String shelterAfforded = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "shelterAfforded"));
		String holdingGround = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "holdingGround"));
		String recommendedPilotage = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "recommendedPilotage"));
		String authorityForRequest = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "authorityForRequest"));
		String embarkationPosition = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "embarkationPosition"));
		String regulations = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "regulations"));
		String documentToBeProvided = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "documentToBeProvided"));
		String recommendedPilotagApproache = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "recommendedPilotagApproache"));
		String informationOnVtms = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "informationOnVtms"));
		String entryAndBerthing = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "entryAndBerthing"));
		String tides = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "tides"));
		String tidalStream = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "tidalStream"));
		String windSpeed = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "windSpeed"));
		String navigationalAids = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "navigationalAids"));
		String localRegulation = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "localRegulation"));
		String numberAvailable = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "numberAvailable"));
		String maximumHp = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "maximumHp"));
		String requestingAuthority = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "requestingAuthority"));
		String availabilityTiming = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "availabilityTiming"));
		String hiringCharges = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "hiringCharges"));
		String typeAndNumberOfBerths = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "typeAndNumberOfBerths"));
		String length = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "length"));
		String depthAlongside = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "depthAlongside"));
		String facilitiesAvailable = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "facilitiesAvailable"));
		String procedureForRequesting = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "procedureForRequesting"));
		String containers = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "containers"));
		String lightersAndRoRo = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "lightersAndRoRo"));
		String briefDetailsOfMax = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "briefDetailsOfMax"));
		String containerHandling = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "containerHandling"));
		String verticalClearance = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "verticalClearance"));
		String hullMachinery = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "hullMachinery"));
		String shipAndBoat = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "shipAndBoat"));
		String dockingOrSlipway = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "dockingOrSlipway"));
		String hardsAndRamps = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "hardsAndRamps"));
		String diversDivingAssistance = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "diversDivingAssistance"));
		String radioFaxTelephone = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "radioFaxTelephone"));
		String medical = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "medical"));
		String quarantine = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "quarantine"));
		String consul = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "consul"));
		String shipChandlery = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "shipChandlery"));
		String compassAdjustment = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "compassAdjustment"));
		String tankCleaning = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "tankCleaning"));
		String hullPainting = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "hullPainting"));
		String policeAmbulance = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "policeAmbulance"));
		String navWarning = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "navWarning"));
		String garbageDisposal = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "garbageDisposal"));
		String helicopterLanding = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "helicopterLanding"));
		String salvageLifeboat = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "salvageLifeboat"));
		String fuel = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "fuel"));
		String freshWater = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "freshWater"));
		String provisions = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "provisions"));
		String chartAgents = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "chartAgents"));
		String roadRailAndAirServices = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "roadRailAndAirServices"));
		String nearestAirport = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "nearestAirport"));
		String portRadioAndInformation = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "portRadioAndInformation"));
		String designationAddress = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "diversDivingAssistance"));
		String securityOfPorts = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "securityOfPorts"));
		String customAndImmigration = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "customAndImmigration"));
		String informationAndFacilities = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "informationAndFacilities"));
		String yachtClubs = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "yachtClubs"));
		String shortLeaveDetails = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "shortLeaveDetails"));
		String informationKiosk = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "informationKiosk"));
		String foreignExchangeFirms = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "foreignExchangeFirms"));
		String placesOfInterest = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "placesOfInterest"));
		String anyOtherInformation = HtmlUtil.escape(ParamUtil.getString(resourceRequest, "anyOtherInformation"));
		
		HydrographicNoteForPort hydrographicNoteForPortData=null;
		if(Validator.isNull(hydrographicNoteForPortData)) {
			hydrographicNoteForPortData=HydrographicNoteForPortLocalServiceUtil.createHydrographicNoteForPort(CounterLocalServiceUtil.increment());
		}
		hydrographicNoteForPortData.setUserName(themeDisplay.getUser().getFullName());
		hydrographicNoteForPortData.setDate(date);
		hydrographicNoteForPortData.setReferenceNumber(referenceNumber);
		hydrographicNoteForPortData.setNameOfShip(nameOfShip);
		hydrographicNoteForPortData.setAddress(address);
		hydrographicNoteForPortData.setTelFaxEmail(telFaxEmail);
		hydrographicNoteForPortData.setNameOfPort(nameOfPort);
		hydrographicNoteForPortData.setLocation(location);
		hydrographicNoteForPortData.setLatitude(latitude);
		hydrographicNoteForPortData.setLongitude(longitude);
		hydrographicNoteForPortData.setPrincipalActivitiesAndTrade(principalActivitiesAndTrade);
		hydrographicNoteForPortData.setCopyOfPort(copyOfPort);
		hydrographicNoteForPortData.setNumberOfship(numberOfship);
		hydrographicNoteForPortData.setMaxSizeOfDraught(maxSizeOfDraught);
		hydrographicNoteForPortData.setTypePurpose(typePurpose);
		hydrographicNoteForPortData.setMinimumDepthAtAnchorage(minimumDepthAtAnchorage);
		hydrographicNoteForPortData.setShelterAfforded(shelterAfforded);
		hydrographicNoteForPortData.setHoldingGround(holdingGround);
		hydrographicNoteForPortData.setRecommendedPilotage(recommendedPilotage);
		hydrographicNoteForPortData.setAuthorityForRequest(authorityForRequest);
		hydrographicNoteForPortData.setEmbarkationPosition(embarkationPosition);
		hydrographicNoteForPortData.setRegulations(regulations);
		hydrographicNoteForPortData.setDocumentToBeProvided(documentToBeProvided);
		hydrographicNoteForPortData.setRecommendedPilotagApproache(recommendedPilotagApproache);
		hydrographicNoteForPortData.setInformationOnVtms(informationOnVtms);
		hydrographicNoteForPortData.setEntryAndBerthing(entryAndBerthing);
		hydrographicNoteForPortData.setTides(tides);
		hydrographicNoteForPortData.setTidalStream(tidalStream);
		hydrographicNoteForPortData.setWindSpeed(windSpeed);
		hydrographicNoteForPortData.setNavigationalAids(navigationalAids);
		hydrographicNoteForPortData.setLocalRegulation(localRegulation);
		hydrographicNoteForPortData.setNumberAvailable(numberAvailable);
		hydrographicNoteForPortData.setMaximumHp(maximumHp);
		hydrographicNoteForPortData.setRequestingAuthority(requestingAuthority);
		hydrographicNoteForPortData.setAvailabilityTiming(availabilityTiming);
		hydrographicNoteForPortData.setHiringCharges(hiringCharges);
		hydrographicNoteForPortData.setTypeAndNumberOfBerths(typeAndNumberOfBerths);
		hydrographicNoteForPortData.setLength(length);
		hydrographicNoteForPortData.setDepthAlongside(depthAlongside);
		hydrographicNoteForPortData.setFacilitiesAvailable(facilitiesAvailable);
		hydrographicNoteForPortData.setProcedureForRequesting(procedureForRequesting);
		hydrographicNoteForPortData.setContainers(containers);
		hydrographicNoteForPortData.setLightersAndRoRo(lightersAndRoRo);
		hydrographicNoteForPortData.setBriefDetailsOfMax(briefDetailsOfMax);
		hydrographicNoteForPortData.setContainerHandling(containerHandling);
		hydrographicNoteForPortData.setVerticalClearance(verticalClearance);
		hydrographicNoteForPortData.setHullMachinery(hullMachinery);
		hydrographicNoteForPortData.setShipAndBoat(shipAndBoat);
		hydrographicNoteForPortData.setDockingOrSlipway(dockingOrSlipway);
		hydrographicNoteForPortData.setHardsAndRamps(hardsAndRamps);
		hydrographicNoteForPortData.setDiversDivingAssistance(diversDivingAssistance);
		hydrographicNoteForPortData.setRadioFaxTelephone(radioFaxTelephone);
		hydrographicNoteForPortData.setMedical(medical);
		hydrographicNoteForPortData.setQuarantine(quarantine);
		hydrographicNoteForPortData.setConsul(consul);
		hydrographicNoteForPortData.setShipChandlery(shipChandlery);
		hydrographicNoteForPortData.setCompassAdjustment(compassAdjustment);
		hydrographicNoteForPortData.setTankCleaning(tankCleaning);
		hydrographicNoteForPortData.setHullPainting(hullPainting);
		hydrographicNoteForPortData.setPoliceAmbulance(policeAmbulance);
		hydrographicNoteForPortData.setNavWarning(navWarning);
		hydrographicNoteForPortData.setGarbageDisposal(garbageDisposal);
		hydrographicNoteForPortData.setHelicopterLanding(helicopterLanding);
		hydrographicNoteForPortData.setSalvageLifeboat(salvageLifeboat);
		hydrographicNoteForPortData.setFuel(fuel);
		hydrographicNoteForPortData.setFreshWater(freshWater);
		hydrographicNoteForPortData.setProvisions(provisions);
		hydrographicNoteForPortData.setChartAgents(chartAgents);
		hydrographicNoteForPortData.setRoadRailAndAirServices(roadRailAndAirServices);
		hydrographicNoteForPortData.setNearestAirport(nearestAirport);
		hydrographicNoteForPortData.setPortRadioAndInformation(portRadioAndInformation);
		hydrographicNoteForPortData.setDesignationAddress(designationAddress);
		hydrographicNoteForPortData.setSecurityOfPorts(securityOfPorts);
		hydrographicNoteForPortData.setCustomAndImmigration(customAndImmigration);
		hydrographicNoteForPortData.setInformationAndFacilities(informationAndFacilities);
		hydrographicNoteForPortData.setYachtClubs(yachtClubs);
		hydrographicNoteForPortData.setShortLeaveDetails(shortLeaveDetails);
		hydrographicNoteForPortData.setInformationKiosk(informationKiosk);
		hydrographicNoteForPortData.setForeignExchangeFirms(foreignExchangeFirms);
		hydrographicNoteForPortData.setPlacesOfInterest(placesOfInterest);
		hydrographicNoteForPortData.setAnyOtherInformation(anyOtherInformation);
		HydrographicNoteForPortLocalServiceUtil.updateHydrographicNoteForPort(hydrographicNoteForPortData);
		jsonOBJ.put("primaryKey", hydrographicNoteForPortData.getHydrographicNoteForPortId());
		jsonFeed.put("APP_DATA", jsonOBJ);
		resourceResponse.setContentType("application/json");
		try {
			resourceResponse.getWriter().write(jsonFeed.toString());
		} catch (IOException e) {
			e.printStackTrace();
		}
		return false;
	}
}