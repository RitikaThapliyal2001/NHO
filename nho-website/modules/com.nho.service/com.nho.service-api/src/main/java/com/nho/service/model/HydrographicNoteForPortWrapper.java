/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * This class is a wrapper for {@link HydrographicNoteForPort}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see HydrographicNoteForPort
 * @generated
 */
public class HydrographicNoteForPortWrapper
	extends BaseModelWrapper<HydrographicNoteForPort>
	implements HydrographicNoteForPort, ModelWrapper<HydrographicNoteForPort> {

	public HydrographicNoteForPortWrapper(
		HydrographicNoteForPort hydrographicNoteForPort) {

		super(hydrographicNoteForPort);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put(
			"hydrographicNoteForPortId", getHydrographicNoteForPortId());
		attributes.put("groupId", getGroupId());
		attributes.put("companyId", getCompanyId());
		attributes.put("userId", getUserId());
		attributes.put("userName", getUserName());
		attributes.put("createDate", getCreateDate());
		attributes.put("modifiedDate", getModifiedDate());
		attributes.put("date", getDate());
		attributes.put("referenceNumber", getReferenceNumber());
		attributes.put("nameOfShip", getNameOfShip());
		attributes.put("address", getAddress());
		attributes.put("telFaxEmail", getTelFaxEmail());
		attributes.put("nameOfPort", getNameOfPort());
		attributes.put("location", getLocation());
		attributes.put("latitude", getLatitude());
		attributes.put("longitude", getLongitude());
		attributes.put(
			"principalActivitiesAndTrade", getPrincipalActivitiesAndTrade());
		attributes.put("copyOfPort", getCopyOfPort());
		attributes.put("numberOfship", getNumberOfship());
		attributes.put("maxSizeOfDraught", getMaxSizeOfDraught());
		attributes.put("typePurpose", getTypePurpose());
		attributes.put("minimumDepthAtAnchorage", getMinimumDepthAtAnchorage());
		attributes.put("shelterAfforded", getShelterAfforded());
		attributes.put("holdingGround", getHoldingGround());
		attributes.put("recommendedPilotage", getRecommendedPilotage());
		attributes.put("authorityForRequest", getAuthorityForRequest());
		attributes.put("embarkationPosition", getEmbarkationPosition());
		attributes.put("regulations", getRegulations());
		attributes.put("documentToBeProvided", getDocumentToBeProvided());
		attributes.put(
			"recommendedPilotagApproache", getRecommendedPilotagApproache());
		attributes.put("informationOnVtms", getInformationOnVtms());
		attributes.put("entryAndBerthing", getEntryAndBerthing());
		attributes.put("tides", getTides());
		attributes.put("tidalStream", getTidalStream());
		attributes.put("windSpeed", getWindSpeed());
		attributes.put("navigationalAids", getNavigationalAids());
		attributes.put("localRegulation", getLocalRegulation());
		attributes.put("numberAvailable", getNumberAvailable());
		attributes.put("maximumHp", getMaximumHp());
		attributes.put("requestingAuthority", getRequestingAuthority());
		attributes.put("availabilityTiming", getAvailabilityTiming());
		attributes.put("hiringCharges", getHiringCharges());
		attributes.put("typeAndNumberOfBerths", getTypeAndNumberOfBerths());
		attributes.put("length", getLength());
		attributes.put("depthAlongside", getDepthAlongside());
		attributes.put("facilitiesAvailable", getFacilitiesAvailable());
		attributes.put("procedureForRequesting", getProcedureForRequesting());
		attributes.put("containers", getContainers());
		attributes.put("lightersAndRoRo", getLightersAndRoRo());
		attributes.put("briefDetailsOfMax", getBriefDetailsOfMax());
		attributes.put("containerHandling", getContainerHandling());
		attributes.put("verticalClearance", getVerticalClearance());
		attributes.put("hullMachinery", getHullMachinery());
		attributes.put("shipAndBoat", getShipAndBoat());
		attributes.put("dockingOrSlipway", getDockingOrSlipway());
		attributes.put("hardsAndRamps", getHardsAndRamps());
		attributes.put("diversDivingAssistance", getDiversDivingAssistance());
		attributes.put("radioFaxTelephone", getRadioFaxTelephone());
		attributes.put("medical", getMedical());
		attributes.put("quarantine", getQuarantine());
		attributes.put("consul", getConsul());
		attributes.put("shipChandlery", getShipChandlery());
		attributes.put("compassAdjustment", getCompassAdjustment());
		attributes.put("tankCleaning", getTankCleaning());
		attributes.put("hullPainting", getHullPainting());
		attributes.put("policeAmbulance", getPoliceAmbulance());
		attributes.put("navWarning", getNavWarning());
		attributes.put("garbageDisposal", getGarbageDisposal());
		attributes.put("helicopterLanding", getHelicopterLanding());
		attributes.put("salvageLifeboat", getSalvageLifeboat());
		attributes.put("fuel", getFuel());
		attributes.put("freshWater", getFreshWater());
		attributes.put("provisions", getProvisions());
		attributes.put("chartAgents", getChartAgents());
		attributes.put("roadRailAndAirServices", getRoadRailAndAirServices());
		attributes.put("nearestAirport", getNearestAirport());
		attributes.put("portRadioAndInformation", getPortRadioAndInformation());
		attributes.put("designationAddress", getDesignationAddress());
		attributes.put("securityOfPorts", getSecurityOfPorts());
		attributes.put("customAndImmigration", getCustomAndImmigration());
		attributes.put(
			"informationAndFacilities", getInformationAndFacilities());
		attributes.put("yachtClubs", getYachtClubs());
		attributes.put("shortLeaveDetails", getShortLeaveDetails());
		attributes.put("informationKiosk", getInformationKiosk());
		attributes.put("foreignExchangeFirms", getForeignExchangeFirms());
		attributes.put("placesOfInterest", getPlacesOfInterest());
		attributes.put("anyOtherInformation", getAnyOtherInformation());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		Long hydrographicNoteForPortId = (Long)attributes.get(
			"hydrographicNoteForPortId");

		if (hydrographicNoteForPortId != null) {
			setHydrographicNoteForPortId(hydrographicNoteForPortId);
		}

		Long groupId = (Long)attributes.get("groupId");

		if (groupId != null) {
			setGroupId(groupId);
		}

		Long companyId = (Long)attributes.get("companyId");

		if (companyId != null) {
			setCompanyId(companyId);
		}

		Long userId = (Long)attributes.get("userId");

		if (userId != null) {
			setUserId(userId);
		}

		String userName = (String)attributes.get("userName");

		if (userName != null) {
			setUserName(userName);
		}

		Date createDate = (Date)attributes.get("createDate");

		if (createDate != null) {
			setCreateDate(createDate);
		}

		Date modifiedDate = (Date)attributes.get("modifiedDate");

		if (modifiedDate != null) {
			setModifiedDate(modifiedDate);
		}

		String date = (String)attributes.get("date");

		if (date != null) {
			setDate(date);
		}

		String referenceNumber = (String)attributes.get("referenceNumber");

		if (referenceNumber != null) {
			setReferenceNumber(referenceNumber);
		}

		String nameOfShip = (String)attributes.get("nameOfShip");

		if (nameOfShip != null) {
			setNameOfShip(nameOfShip);
		}

		String address = (String)attributes.get("address");

		if (address != null) {
			setAddress(address);
		}

		String telFaxEmail = (String)attributes.get("telFaxEmail");

		if (telFaxEmail != null) {
			setTelFaxEmail(telFaxEmail);
		}

		String nameOfPort = (String)attributes.get("nameOfPort");

		if (nameOfPort != null) {
			setNameOfPort(nameOfPort);
		}

		String location = (String)attributes.get("location");

		if (location != null) {
			setLocation(location);
		}

		String latitude = (String)attributes.get("latitude");

		if (latitude != null) {
			setLatitude(latitude);
		}

		String longitude = (String)attributes.get("longitude");

		if (longitude != null) {
			setLongitude(longitude);
		}

		String principalActivitiesAndTrade = (String)attributes.get(
			"principalActivitiesAndTrade");

		if (principalActivitiesAndTrade != null) {
			setPrincipalActivitiesAndTrade(principalActivitiesAndTrade);
		}

		String copyOfPort = (String)attributes.get("copyOfPort");

		if (copyOfPort != null) {
			setCopyOfPort(copyOfPort);
		}

		String numberOfship = (String)attributes.get("numberOfship");

		if (numberOfship != null) {
			setNumberOfship(numberOfship);
		}

		String maxSizeOfDraught = (String)attributes.get("maxSizeOfDraught");

		if (maxSizeOfDraught != null) {
			setMaxSizeOfDraught(maxSizeOfDraught);
		}

		String typePurpose = (String)attributes.get("typePurpose");

		if (typePurpose != null) {
			setTypePurpose(typePurpose);
		}

		String minimumDepthAtAnchorage = (String)attributes.get(
			"minimumDepthAtAnchorage");

		if (minimumDepthAtAnchorage != null) {
			setMinimumDepthAtAnchorage(minimumDepthAtAnchorage);
		}

		String shelterAfforded = (String)attributes.get("shelterAfforded");

		if (shelterAfforded != null) {
			setShelterAfforded(shelterAfforded);
		}

		String holdingGround = (String)attributes.get("holdingGround");

		if (holdingGround != null) {
			setHoldingGround(holdingGround);
		}

		String recommendedPilotage = (String)attributes.get(
			"recommendedPilotage");

		if (recommendedPilotage != null) {
			setRecommendedPilotage(recommendedPilotage);
		}

		String authorityForRequest = (String)attributes.get(
			"authorityForRequest");

		if (authorityForRequest != null) {
			setAuthorityForRequest(authorityForRequest);
		}

		String embarkationPosition = (String)attributes.get(
			"embarkationPosition");

		if (embarkationPosition != null) {
			setEmbarkationPosition(embarkationPosition);
		}

		String regulations = (String)attributes.get("regulations");

		if (regulations != null) {
			setRegulations(regulations);
		}

		String documentToBeProvided = (String)attributes.get(
			"documentToBeProvided");

		if (documentToBeProvided != null) {
			setDocumentToBeProvided(documentToBeProvided);
		}

		String recommendedPilotagApproache = (String)attributes.get(
			"recommendedPilotagApproache");

		if (recommendedPilotagApproache != null) {
			setRecommendedPilotagApproache(recommendedPilotagApproache);
		}

		String informationOnVtms = (String)attributes.get("informationOnVtms");

		if (informationOnVtms != null) {
			setInformationOnVtms(informationOnVtms);
		}

		String entryAndBerthing = (String)attributes.get("entryAndBerthing");

		if (entryAndBerthing != null) {
			setEntryAndBerthing(entryAndBerthing);
		}

		String tides = (String)attributes.get("tides");

		if (tides != null) {
			setTides(tides);
		}

		String tidalStream = (String)attributes.get("tidalStream");

		if (tidalStream != null) {
			setTidalStream(tidalStream);
		}

		String windSpeed = (String)attributes.get("windSpeed");

		if (windSpeed != null) {
			setWindSpeed(windSpeed);
		}

		String navigationalAids = (String)attributes.get("navigationalAids");

		if (navigationalAids != null) {
			setNavigationalAids(navigationalAids);
		}

		String localRegulation = (String)attributes.get("localRegulation");

		if (localRegulation != null) {
			setLocalRegulation(localRegulation);
		}

		String numberAvailable = (String)attributes.get("numberAvailable");

		if (numberAvailable != null) {
			setNumberAvailable(numberAvailable);
		}

		String maximumHp = (String)attributes.get("maximumHp");

		if (maximumHp != null) {
			setMaximumHp(maximumHp);
		}

		String requestingAuthority = (String)attributes.get(
			"requestingAuthority");

		if (requestingAuthority != null) {
			setRequestingAuthority(requestingAuthority);
		}

		String availabilityTiming = (String)attributes.get(
			"availabilityTiming");

		if (availabilityTiming != null) {
			setAvailabilityTiming(availabilityTiming);
		}

		String hiringCharges = (String)attributes.get("hiringCharges");

		if (hiringCharges != null) {
			setHiringCharges(hiringCharges);
		}

		String typeAndNumberOfBerths = (String)attributes.get(
			"typeAndNumberOfBerths");

		if (typeAndNumberOfBerths != null) {
			setTypeAndNumberOfBerths(typeAndNumberOfBerths);
		}

		String length = (String)attributes.get("length");

		if (length != null) {
			setLength(length);
		}

		String depthAlongside = (String)attributes.get("depthAlongside");

		if (depthAlongside != null) {
			setDepthAlongside(depthAlongside);
		}

		String facilitiesAvailable = (String)attributes.get(
			"facilitiesAvailable");

		if (facilitiesAvailable != null) {
			setFacilitiesAvailable(facilitiesAvailable);
		}

		String procedureForRequesting = (String)attributes.get(
			"procedureForRequesting");

		if (procedureForRequesting != null) {
			setProcedureForRequesting(procedureForRequesting);
		}

		String containers = (String)attributes.get("containers");

		if (containers != null) {
			setContainers(containers);
		}

		String lightersAndRoRo = (String)attributes.get("lightersAndRoRo");

		if (lightersAndRoRo != null) {
			setLightersAndRoRo(lightersAndRoRo);
		}

		String briefDetailsOfMax = (String)attributes.get("briefDetailsOfMax");

		if (briefDetailsOfMax != null) {
			setBriefDetailsOfMax(briefDetailsOfMax);
		}

		String containerHandling = (String)attributes.get("containerHandling");

		if (containerHandling != null) {
			setContainerHandling(containerHandling);
		}

		String verticalClearance = (String)attributes.get("verticalClearance");

		if (verticalClearance != null) {
			setVerticalClearance(verticalClearance);
		}

		String hullMachinery = (String)attributes.get("hullMachinery");

		if (hullMachinery != null) {
			setHullMachinery(hullMachinery);
		}

		String shipAndBoat = (String)attributes.get("shipAndBoat");

		if (shipAndBoat != null) {
			setShipAndBoat(shipAndBoat);
		}

		String dockingOrSlipway = (String)attributes.get("dockingOrSlipway");

		if (dockingOrSlipway != null) {
			setDockingOrSlipway(dockingOrSlipway);
		}

		String hardsAndRamps = (String)attributes.get("hardsAndRamps");

		if (hardsAndRamps != null) {
			setHardsAndRamps(hardsAndRamps);
		}

		String diversDivingAssistance = (String)attributes.get(
			"diversDivingAssistance");

		if (diversDivingAssistance != null) {
			setDiversDivingAssistance(diversDivingAssistance);
		}

		String radioFaxTelephone = (String)attributes.get("radioFaxTelephone");

		if (radioFaxTelephone != null) {
			setRadioFaxTelephone(radioFaxTelephone);
		}

		String medical = (String)attributes.get("medical");

		if (medical != null) {
			setMedical(medical);
		}

		String quarantine = (String)attributes.get("quarantine");

		if (quarantine != null) {
			setQuarantine(quarantine);
		}

		String consul = (String)attributes.get("consul");

		if (consul != null) {
			setConsul(consul);
		}

		String shipChandlery = (String)attributes.get("shipChandlery");

		if (shipChandlery != null) {
			setShipChandlery(shipChandlery);
		}

		String compassAdjustment = (String)attributes.get("compassAdjustment");

		if (compassAdjustment != null) {
			setCompassAdjustment(compassAdjustment);
		}

		String tankCleaning = (String)attributes.get("tankCleaning");

		if (tankCleaning != null) {
			setTankCleaning(tankCleaning);
		}

		String hullPainting = (String)attributes.get("hullPainting");

		if (hullPainting != null) {
			setHullPainting(hullPainting);
		}

		String policeAmbulance = (String)attributes.get("policeAmbulance");

		if (policeAmbulance != null) {
			setPoliceAmbulance(policeAmbulance);
		}

		String navWarning = (String)attributes.get("navWarning");

		if (navWarning != null) {
			setNavWarning(navWarning);
		}

		String garbageDisposal = (String)attributes.get("garbageDisposal");

		if (garbageDisposal != null) {
			setGarbageDisposal(garbageDisposal);
		}

		String helicopterLanding = (String)attributes.get("helicopterLanding");

		if (helicopterLanding != null) {
			setHelicopterLanding(helicopterLanding);
		}

		String salvageLifeboat = (String)attributes.get("salvageLifeboat");

		if (salvageLifeboat != null) {
			setSalvageLifeboat(salvageLifeboat);
		}

		String fuel = (String)attributes.get("fuel");

		if (fuel != null) {
			setFuel(fuel);
		}

		String freshWater = (String)attributes.get("freshWater");

		if (freshWater != null) {
			setFreshWater(freshWater);
		}

		String provisions = (String)attributes.get("provisions");

		if (provisions != null) {
			setProvisions(provisions);
		}

		String chartAgents = (String)attributes.get("chartAgents");

		if (chartAgents != null) {
			setChartAgents(chartAgents);
		}

		String roadRailAndAirServices = (String)attributes.get(
			"roadRailAndAirServices");

		if (roadRailAndAirServices != null) {
			setRoadRailAndAirServices(roadRailAndAirServices);
		}

		String nearestAirport = (String)attributes.get("nearestAirport");

		if (nearestAirport != null) {
			setNearestAirport(nearestAirport);
		}

		String portRadioAndInformation = (String)attributes.get(
			"portRadioAndInformation");

		if (portRadioAndInformation != null) {
			setPortRadioAndInformation(portRadioAndInformation);
		}

		String designationAddress = (String)attributes.get(
			"designationAddress");

		if (designationAddress != null) {
			setDesignationAddress(designationAddress);
		}

		String securityOfPorts = (String)attributes.get("securityOfPorts");

		if (securityOfPorts != null) {
			setSecurityOfPorts(securityOfPorts);
		}

		String customAndImmigration = (String)attributes.get(
			"customAndImmigration");

		if (customAndImmigration != null) {
			setCustomAndImmigration(customAndImmigration);
		}

		String informationAndFacilities = (String)attributes.get(
			"informationAndFacilities");

		if (informationAndFacilities != null) {
			setInformationAndFacilities(informationAndFacilities);
		}

		String yachtClubs = (String)attributes.get("yachtClubs");

		if (yachtClubs != null) {
			setYachtClubs(yachtClubs);
		}

		String shortLeaveDetails = (String)attributes.get("shortLeaveDetails");

		if (shortLeaveDetails != null) {
			setShortLeaveDetails(shortLeaveDetails);
		}

		String informationKiosk = (String)attributes.get("informationKiosk");

		if (informationKiosk != null) {
			setInformationKiosk(informationKiosk);
		}

		String foreignExchangeFirms = (String)attributes.get(
			"foreignExchangeFirms");

		if (foreignExchangeFirms != null) {
			setForeignExchangeFirms(foreignExchangeFirms);
		}

		String placesOfInterest = (String)attributes.get("placesOfInterest");

		if (placesOfInterest != null) {
			setPlacesOfInterest(placesOfInterest);
		}

		String anyOtherInformation = (String)attributes.get(
			"anyOtherInformation");

		if (anyOtherInformation != null) {
			setAnyOtherInformation(anyOtherInformation);
		}
	}

	@Override
	public HydrographicNoteForPort cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the address of this hydrographic note for port.
	 *
	 * @return the address of this hydrographic note for port
	 */
	@Override
	public String getAddress() {
		return model.getAddress();
	}

	/**
	 * Returns the any other information of this hydrographic note for port.
	 *
	 * @return the any other information of this hydrographic note for port
	 */
	@Override
	public String getAnyOtherInformation() {
		return model.getAnyOtherInformation();
	}

	/**
	 * Returns the authority for request of this hydrographic note for port.
	 *
	 * @return the authority for request of this hydrographic note for port
	 */
	@Override
	public String getAuthorityForRequest() {
		return model.getAuthorityForRequest();
	}

	/**
	 * Returns the availability timing of this hydrographic note for port.
	 *
	 * @return the availability timing of this hydrographic note for port
	 */
	@Override
	public String getAvailabilityTiming() {
		return model.getAvailabilityTiming();
	}

	/**
	 * Returns the brief details of max of this hydrographic note for port.
	 *
	 * @return the brief details of max of this hydrographic note for port
	 */
	@Override
	public String getBriefDetailsOfMax() {
		return model.getBriefDetailsOfMax();
	}

	/**
	 * Returns the chart agents of this hydrographic note for port.
	 *
	 * @return the chart agents of this hydrographic note for port
	 */
	@Override
	public String getChartAgents() {
		return model.getChartAgents();
	}

	/**
	 * Returns the company ID of this hydrographic note for port.
	 *
	 * @return the company ID of this hydrographic note for port
	 */
	@Override
	public long getCompanyId() {
		return model.getCompanyId();
	}

	/**
	 * Returns the compass adjustment of this hydrographic note for port.
	 *
	 * @return the compass adjustment of this hydrographic note for port
	 */
	@Override
	public String getCompassAdjustment() {
		return model.getCompassAdjustment();
	}

	/**
	 * Returns the consul of this hydrographic note for port.
	 *
	 * @return the consul of this hydrographic note for port
	 */
	@Override
	public String getConsul() {
		return model.getConsul();
	}

	/**
	 * Returns the container handling of this hydrographic note for port.
	 *
	 * @return the container handling of this hydrographic note for port
	 */
	@Override
	public String getContainerHandling() {
		return model.getContainerHandling();
	}

	/**
	 * Returns the containers of this hydrographic note for port.
	 *
	 * @return the containers of this hydrographic note for port
	 */
	@Override
	public String getContainers() {
		return model.getContainers();
	}

	/**
	 * Returns the copy of port of this hydrographic note for port.
	 *
	 * @return the copy of port of this hydrographic note for port
	 */
	@Override
	public String getCopyOfPort() {
		return model.getCopyOfPort();
	}

	/**
	 * Returns the create date of this hydrographic note for port.
	 *
	 * @return the create date of this hydrographic note for port
	 */
	@Override
	public Date getCreateDate() {
		return model.getCreateDate();
	}

	/**
	 * Returns the custom and immigration of this hydrographic note for port.
	 *
	 * @return the custom and immigration of this hydrographic note for port
	 */
	@Override
	public String getCustomAndImmigration() {
		return model.getCustomAndImmigration();
	}

	/**
	 * Returns the date of this hydrographic note for port.
	 *
	 * @return the date of this hydrographic note for port
	 */
	@Override
	public String getDate() {
		return model.getDate();
	}

	/**
	 * Returns the depth alongside of this hydrographic note for port.
	 *
	 * @return the depth alongside of this hydrographic note for port
	 */
	@Override
	public String getDepthAlongside() {
		return model.getDepthAlongside();
	}

	/**
	 * Returns the designation address of this hydrographic note for port.
	 *
	 * @return the designation address of this hydrographic note for port
	 */
	@Override
	public String getDesignationAddress() {
		return model.getDesignationAddress();
	}

	/**
	 * Returns the divers diving assistance of this hydrographic note for port.
	 *
	 * @return the divers diving assistance of this hydrographic note for port
	 */
	@Override
	public String getDiversDivingAssistance() {
		return model.getDiversDivingAssistance();
	}

	/**
	 * Returns the docking or slipway of this hydrographic note for port.
	 *
	 * @return the docking or slipway of this hydrographic note for port
	 */
	@Override
	public String getDockingOrSlipway() {
		return model.getDockingOrSlipway();
	}

	/**
	 * Returns the document to be provided of this hydrographic note for port.
	 *
	 * @return the document to be provided of this hydrographic note for port
	 */
	@Override
	public String getDocumentToBeProvided() {
		return model.getDocumentToBeProvided();
	}

	/**
	 * Returns the embarkation position of this hydrographic note for port.
	 *
	 * @return the embarkation position of this hydrographic note for port
	 */
	@Override
	public String getEmbarkationPosition() {
		return model.getEmbarkationPosition();
	}

	/**
	 * Returns the entry and berthing of this hydrographic note for port.
	 *
	 * @return the entry and berthing of this hydrographic note for port
	 */
	@Override
	public String getEntryAndBerthing() {
		return model.getEntryAndBerthing();
	}

	/**
	 * Returns the facilities available of this hydrographic note for port.
	 *
	 * @return the facilities available of this hydrographic note for port
	 */
	@Override
	public String getFacilitiesAvailable() {
		return model.getFacilitiesAvailable();
	}

	/**
	 * Returns the foreign exchange firms of this hydrographic note for port.
	 *
	 * @return the foreign exchange firms of this hydrographic note for port
	 */
	@Override
	public String getForeignExchangeFirms() {
		return model.getForeignExchangeFirms();
	}

	/**
	 * Returns the fresh water of this hydrographic note for port.
	 *
	 * @return the fresh water of this hydrographic note for port
	 */
	@Override
	public String getFreshWater() {
		return model.getFreshWater();
	}

	/**
	 * Returns the fuel of this hydrographic note for port.
	 *
	 * @return the fuel of this hydrographic note for port
	 */
	@Override
	public String getFuel() {
		return model.getFuel();
	}

	/**
	 * Returns the garbage disposal of this hydrographic note for port.
	 *
	 * @return the garbage disposal of this hydrographic note for port
	 */
	@Override
	public String getGarbageDisposal() {
		return model.getGarbageDisposal();
	}

	/**
	 * Returns the group ID of this hydrographic note for port.
	 *
	 * @return the group ID of this hydrographic note for port
	 */
	@Override
	public long getGroupId() {
		return model.getGroupId();
	}

	/**
	 * Returns the hards and ramps of this hydrographic note for port.
	 *
	 * @return the hards and ramps of this hydrographic note for port
	 */
	@Override
	public String getHardsAndRamps() {
		return model.getHardsAndRamps();
	}

	/**
	 * Returns the helicopter landing of this hydrographic note for port.
	 *
	 * @return the helicopter landing of this hydrographic note for port
	 */
	@Override
	public String getHelicopterLanding() {
		return model.getHelicopterLanding();
	}

	/**
	 * Returns the hiring charges of this hydrographic note for port.
	 *
	 * @return the hiring charges of this hydrographic note for port
	 */
	@Override
	public String getHiringCharges() {
		return model.getHiringCharges();
	}

	/**
	 * Returns the holding ground of this hydrographic note for port.
	 *
	 * @return the holding ground of this hydrographic note for port
	 */
	@Override
	public String getHoldingGround() {
		return model.getHoldingGround();
	}

	/**
	 * Returns the hull machinery of this hydrographic note for port.
	 *
	 * @return the hull machinery of this hydrographic note for port
	 */
	@Override
	public String getHullMachinery() {
		return model.getHullMachinery();
	}

	/**
	 * Returns the hull painting of this hydrographic note for port.
	 *
	 * @return the hull painting of this hydrographic note for port
	 */
	@Override
	public String getHullPainting() {
		return model.getHullPainting();
	}

	/**
	 * Returns the hydrographic note for port ID of this hydrographic note for port.
	 *
	 * @return the hydrographic note for port ID of this hydrographic note for port
	 */
	@Override
	public long getHydrographicNoteForPortId() {
		return model.getHydrographicNoteForPortId();
	}

	/**
	 * Returns the information and facilities of this hydrographic note for port.
	 *
	 * @return the information and facilities of this hydrographic note for port
	 */
	@Override
	public String getInformationAndFacilities() {
		return model.getInformationAndFacilities();
	}

	/**
	 * Returns the information kiosk of this hydrographic note for port.
	 *
	 * @return the information kiosk of this hydrographic note for port
	 */
	@Override
	public String getInformationKiosk() {
		return model.getInformationKiosk();
	}

	/**
	 * Returns the information on vtms of this hydrographic note for port.
	 *
	 * @return the information on vtms of this hydrographic note for port
	 */
	@Override
	public String getInformationOnVtms() {
		return model.getInformationOnVtms();
	}

	/**
	 * Returns the latitude of this hydrographic note for port.
	 *
	 * @return the latitude of this hydrographic note for port
	 */
	@Override
	public String getLatitude() {
		return model.getLatitude();
	}

	/**
	 * Returns the length of this hydrographic note for port.
	 *
	 * @return the length of this hydrographic note for port
	 */
	@Override
	public String getLength() {
		return model.getLength();
	}

	/**
	 * Returns the lighters and ro ro of this hydrographic note for port.
	 *
	 * @return the lighters and ro ro of this hydrographic note for port
	 */
	@Override
	public String getLightersAndRoRo() {
		return model.getLightersAndRoRo();
	}

	/**
	 * Returns the local regulation of this hydrographic note for port.
	 *
	 * @return the local regulation of this hydrographic note for port
	 */
	@Override
	public String getLocalRegulation() {
		return model.getLocalRegulation();
	}

	/**
	 * Returns the location of this hydrographic note for port.
	 *
	 * @return the location of this hydrographic note for port
	 */
	@Override
	public String getLocation() {
		return model.getLocation();
	}

	/**
	 * Returns the longitude of this hydrographic note for port.
	 *
	 * @return the longitude of this hydrographic note for port
	 */
	@Override
	public String getLongitude() {
		return model.getLongitude();
	}

	/**
	 * Returns the maximum hp of this hydrographic note for port.
	 *
	 * @return the maximum hp of this hydrographic note for port
	 */
	@Override
	public String getMaximumHp() {
		return model.getMaximumHp();
	}

	/**
	 * Returns the max size of draught of this hydrographic note for port.
	 *
	 * @return the max size of draught of this hydrographic note for port
	 */
	@Override
	public String getMaxSizeOfDraught() {
		return model.getMaxSizeOfDraught();
	}

	/**
	 * Returns the medical of this hydrographic note for port.
	 *
	 * @return the medical of this hydrographic note for port
	 */
	@Override
	public String getMedical() {
		return model.getMedical();
	}

	/**
	 * Returns the minimum depth at anchorage of this hydrographic note for port.
	 *
	 * @return the minimum depth at anchorage of this hydrographic note for port
	 */
	@Override
	public String getMinimumDepthAtAnchorage() {
		return model.getMinimumDepthAtAnchorage();
	}

	/**
	 * Returns the modified date of this hydrographic note for port.
	 *
	 * @return the modified date of this hydrographic note for port
	 */
	@Override
	public Date getModifiedDate() {
		return model.getModifiedDate();
	}

	/**
	 * Returns the name of port of this hydrographic note for port.
	 *
	 * @return the name of port of this hydrographic note for port
	 */
	@Override
	public String getNameOfPort() {
		return model.getNameOfPort();
	}

	/**
	 * Returns the name of ship of this hydrographic note for port.
	 *
	 * @return the name of ship of this hydrographic note for port
	 */
	@Override
	public String getNameOfShip() {
		return model.getNameOfShip();
	}

	/**
	 * Returns the navigational aids of this hydrographic note for port.
	 *
	 * @return the navigational aids of this hydrographic note for port
	 */
	@Override
	public String getNavigationalAids() {
		return model.getNavigationalAids();
	}

	/**
	 * Returns the nav warning of this hydrographic note for port.
	 *
	 * @return the nav warning of this hydrographic note for port
	 */
	@Override
	public String getNavWarning() {
		return model.getNavWarning();
	}

	/**
	 * Returns the nearest airport of this hydrographic note for port.
	 *
	 * @return the nearest airport of this hydrographic note for port
	 */
	@Override
	public String getNearestAirport() {
		return model.getNearestAirport();
	}

	/**
	 * Returns the number available of this hydrographic note for port.
	 *
	 * @return the number available of this hydrographic note for port
	 */
	@Override
	public String getNumberAvailable() {
		return model.getNumberAvailable();
	}

	/**
	 * Returns the number ofship of this hydrographic note for port.
	 *
	 * @return the number ofship of this hydrographic note for port
	 */
	@Override
	public String getNumberOfship() {
		return model.getNumberOfship();
	}

	/**
	 * Returns the places of interest of this hydrographic note for port.
	 *
	 * @return the places of interest of this hydrographic note for port
	 */
	@Override
	public String getPlacesOfInterest() {
		return model.getPlacesOfInterest();
	}

	/**
	 * Returns the police ambulance of this hydrographic note for port.
	 *
	 * @return the police ambulance of this hydrographic note for port
	 */
	@Override
	public String getPoliceAmbulance() {
		return model.getPoliceAmbulance();
	}

	/**
	 * Returns the port radio and information of this hydrographic note for port.
	 *
	 * @return the port radio and information of this hydrographic note for port
	 */
	@Override
	public String getPortRadioAndInformation() {
		return model.getPortRadioAndInformation();
	}

	/**
	 * Returns the primary key of this hydrographic note for port.
	 *
	 * @return the primary key of this hydrographic note for port
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the principal activities and trade of this hydrographic note for port.
	 *
	 * @return the principal activities and trade of this hydrographic note for port
	 */
	@Override
	public String getPrincipalActivitiesAndTrade() {
		return model.getPrincipalActivitiesAndTrade();
	}

	/**
	 * Returns the procedure for requesting of this hydrographic note for port.
	 *
	 * @return the procedure for requesting of this hydrographic note for port
	 */
	@Override
	public String getProcedureForRequesting() {
		return model.getProcedureForRequesting();
	}

	/**
	 * Returns the provisions of this hydrographic note for port.
	 *
	 * @return the provisions of this hydrographic note for port
	 */
	@Override
	public String getProvisions() {
		return model.getProvisions();
	}

	/**
	 * Returns the quarantine of this hydrographic note for port.
	 *
	 * @return the quarantine of this hydrographic note for port
	 */
	@Override
	public String getQuarantine() {
		return model.getQuarantine();
	}

	/**
	 * Returns the radio fax telephone of this hydrographic note for port.
	 *
	 * @return the radio fax telephone of this hydrographic note for port
	 */
	@Override
	public String getRadioFaxTelephone() {
		return model.getRadioFaxTelephone();
	}

	/**
	 * Returns the recommended pilotag approache of this hydrographic note for port.
	 *
	 * @return the recommended pilotag approache of this hydrographic note for port
	 */
	@Override
	public String getRecommendedPilotagApproache() {
		return model.getRecommendedPilotagApproache();
	}

	/**
	 * Returns the recommended pilotage of this hydrographic note for port.
	 *
	 * @return the recommended pilotage of this hydrographic note for port
	 */
	@Override
	public String getRecommendedPilotage() {
		return model.getRecommendedPilotage();
	}

	/**
	 * Returns the reference number of this hydrographic note for port.
	 *
	 * @return the reference number of this hydrographic note for port
	 */
	@Override
	public String getReferenceNumber() {
		return model.getReferenceNumber();
	}

	/**
	 * Returns the regulations of this hydrographic note for port.
	 *
	 * @return the regulations of this hydrographic note for port
	 */
	@Override
	public String getRegulations() {
		return model.getRegulations();
	}

	/**
	 * Returns the requesting authority of this hydrographic note for port.
	 *
	 * @return the requesting authority of this hydrographic note for port
	 */
	@Override
	public String getRequestingAuthority() {
		return model.getRequestingAuthority();
	}

	/**
	 * Returns the road rail and air services of this hydrographic note for port.
	 *
	 * @return the road rail and air services of this hydrographic note for port
	 */
	@Override
	public String getRoadRailAndAirServices() {
		return model.getRoadRailAndAirServices();
	}

	/**
	 * Returns the salvage lifeboat of this hydrographic note for port.
	 *
	 * @return the salvage lifeboat of this hydrographic note for port
	 */
	@Override
	public String getSalvageLifeboat() {
		return model.getSalvageLifeboat();
	}

	/**
	 * Returns the security of ports of this hydrographic note for port.
	 *
	 * @return the security of ports of this hydrographic note for port
	 */
	@Override
	public String getSecurityOfPorts() {
		return model.getSecurityOfPorts();
	}

	/**
	 * Returns the shelter afforded of this hydrographic note for port.
	 *
	 * @return the shelter afforded of this hydrographic note for port
	 */
	@Override
	public String getShelterAfforded() {
		return model.getShelterAfforded();
	}

	/**
	 * Returns the ship and boat of this hydrographic note for port.
	 *
	 * @return the ship and boat of this hydrographic note for port
	 */
	@Override
	public String getShipAndBoat() {
		return model.getShipAndBoat();
	}

	/**
	 * Returns the ship chandlery of this hydrographic note for port.
	 *
	 * @return the ship chandlery of this hydrographic note for port
	 */
	@Override
	public String getShipChandlery() {
		return model.getShipChandlery();
	}

	/**
	 * Returns the short leave details of this hydrographic note for port.
	 *
	 * @return the short leave details of this hydrographic note for port
	 */
	@Override
	public String getShortLeaveDetails() {
		return model.getShortLeaveDetails();
	}

	/**
	 * Returns the tank cleaning of this hydrographic note for port.
	 *
	 * @return the tank cleaning of this hydrographic note for port
	 */
	@Override
	public String getTankCleaning() {
		return model.getTankCleaning();
	}

	/**
	 * Returns the tel fax email of this hydrographic note for port.
	 *
	 * @return the tel fax email of this hydrographic note for port
	 */
	@Override
	public String getTelFaxEmail() {
		return model.getTelFaxEmail();
	}

	/**
	 * Returns the tidal stream of this hydrographic note for port.
	 *
	 * @return the tidal stream of this hydrographic note for port
	 */
	@Override
	public String getTidalStream() {
		return model.getTidalStream();
	}

	/**
	 * Returns the tides of this hydrographic note for port.
	 *
	 * @return the tides of this hydrographic note for port
	 */
	@Override
	public String getTides() {
		return model.getTides();
	}

	/**
	 * Returns the type and number of berths of this hydrographic note for port.
	 *
	 * @return the type and number of berths of this hydrographic note for port
	 */
	@Override
	public String getTypeAndNumberOfBerths() {
		return model.getTypeAndNumberOfBerths();
	}

	/**
	 * Returns the type purpose of this hydrographic note for port.
	 *
	 * @return the type purpose of this hydrographic note for port
	 */
	@Override
	public String getTypePurpose() {
		return model.getTypePurpose();
	}

	/**
	 * Returns the user ID of this hydrographic note for port.
	 *
	 * @return the user ID of this hydrographic note for port
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user name of this hydrographic note for port.
	 *
	 * @return the user name of this hydrographic note for port
	 */
	@Override
	public String getUserName() {
		return model.getUserName();
	}

	/**
	 * Returns the user uuid of this hydrographic note for port.
	 *
	 * @return the user uuid of this hydrographic note for port
	 */
	@Override
	public String getUserUuid() {
		return model.getUserUuid();
	}

	/**
	 * Returns the vertical clearance of this hydrographic note for port.
	 *
	 * @return the vertical clearance of this hydrographic note for port
	 */
	@Override
	public String getVerticalClearance() {
		return model.getVerticalClearance();
	}

	/**
	 * Returns the wind speed of this hydrographic note for port.
	 *
	 * @return the wind speed of this hydrographic note for port
	 */
	@Override
	public String getWindSpeed() {
		return model.getWindSpeed();
	}

	/**
	 * Returns the yacht clubs of this hydrographic note for port.
	 *
	 * @return the yacht clubs of this hydrographic note for port
	 */
	@Override
	public String getYachtClubs() {
		return model.getYachtClubs();
	}

	@Override
	public void persist() {
		model.persist();
	}

	/**
	 * Sets the address of this hydrographic note for port.
	 *
	 * @param address the address of this hydrographic note for port
	 */
	@Override
	public void setAddress(String address) {
		model.setAddress(address);
	}

	/**
	 * Sets the any other information of this hydrographic note for port.
	 *
	 * @param anyOtherInformation the any other information of this hydrographic note for port
	 */
	@Override
	public void setAnyOtherInformation(String anyOtherInformation) {
		model.setAnyOtherInformation(anyOtherInformation);
	}

	/**
	 * Sets the authority for request of this hydrographic note for port.
	 *
	 * @param authorityForRequest the authority for request of this hydrographic note for port
	 */
	@Override
	public void setAuthorityForRequest(String authorityForRequest) {
		model.setAuthorityForRequest(authorityForRequest);
	}

	/**
	 * Sets the availability timing of this hydrographic note for port.
	 *
	 * @param availabilityTiming the availability timing of this hydrographic note for port
	 */
	@Override
	public void setAvailabilityTiming(String availabilityTiming) {
		model.setAvailabilityTiming(availabilityTiming);
	}

	/**
	 * Sets the brief details of max of this hydrographic note for port.
	 *
	 * @param briefDetailsOfMax the brief details of max of this hydrographic note for port
	 */
	@Override
	public void setBriefDetailsOfMax(String briefDetailsOfMax) {
		model.setBriefDetailsOfMax(briefDetailsOfMax);
	}

	/**
	 * Sets the chart agents of this hydrographic note for port.
	 *
	 * @param chartAgents the chart agents of this hydrographic note for port
	 */
	@Override
	public void setChartAgents(String chartAgents) {
		model.setChartAgents(chartAgents);
	}

	/**
	 * Sets the company ID of this hydrographic note for port.
	 *
	 * @param companyId the company ID of this hydrographic note for port
	 */
	@Override
	public void setCompanyId(long companyId) {
		model.setCompanyId(companyId);
	}

	/**
	 * Sets the compass adjustment of this hydrographic note for port.
	 *
	 * @param compassAdjustment the compass adjustment of this hydrographic note for port
	 */
	@Override
	public void setCompassAdjustment(String compassAdjustment) {
		model.setCompassAdjustment(compassAdjustment);
	}

	/**
	 * Sets the consul of this hydrographic note for port.
	 *
	 * @param consul the consul of this hydrographic note for port
	 */
	@Override
	public void setConsul(String consul) {
		model.setConsul(consul);
	}

	/**
	 * Sets the container handling of this hydrographic note for port.
	 *
	 * @param containerHandling the container handling of this hydrographic note for port
	 */
	@Override
	public void setContainerHandling(String containerHandling) {
		model.setContainerHandling(containerHandling);
	}

	/**
	 * Sets the containers of this hydrographic note for port.
	 *
	 * @param containers the containers of this hydrographic note for port
	 */
	@Override
	public void setContainers(String containers) {
		model.setContainers(containers);
	}

	/**
	 * Sets the copy of port of this hydrographic note for port.
	 *
	 * @param copyOfPort the copy of port of this hydrographic note for port
	 */
	@Override
	public void setCopyOfPort(String copyOfPort) {
		model.setCopyOfPort(copyOfPort);
	}

	/**
	 * Sets the create date of this hydrographic note for port.
	 *
	 * @param createDate the create date of this hydrographic note for port
	 */
	@Override
	public void setCreateDate(Date createDate) {
		model.setCreateDate(createDate);
	}

	/**
	 * Sets the custom and immigration of this hydrographic note for port.
	 *
	 * @param customAndImmigration the custom and immigration of this hydrographic note for port
	 */
	@Override
	public void setCustomAndImmigration(String customAndImmigration) {
		model.setCustomAndImmigration(customAndImmigration);
	}

	/**
	 * Sets the date of this hydrographic note for port.
	 *
	 * @param date the date of this hydrographic note for port
	 */
	@Override
	public void setDate(String date) {
		model.setDate(date);
	}

	/**
	 * Sets the depth alongside of this hydrographic note for port.
	 *
	 * @param depthAlongside the depth alongside of this hydrographic note for port
	 */
	@Override
	public void setDepthAlongside(String depthAlongside) {
		model.setDepthAlongside(depthAlongside);
	}

	/**
	 * Sets the designation address of this hydrographic note for port.
	 *
	 * @param designationAddress the designation address of this hydrographic note for port
	 */
	@Override
	public void setDesignationAddress(String designationAddress) {
		model.setDesignationAddress(designationAddress);
	}

	/**
	 * Sets the divers diving assistance of this hydrographic note for port.
	 *
	 * @param diversDivingAssistance the divers diving assistance of this hydrographic note for port
	 */
	@Override
	public void setDiversDivingAssistance(String diversDivingAssistance) {
		model.setDiversDivingAssistance(diversDivingAssistance);
	}

	/**
	 * Sets the docking or slipway of this hydrographic note for port.
	 *
	 * @param dockingOrSlipway the docking or slipway of this hydrographic note for port
	 */
	@Override
	public void setDockingOrSlipway(String dockingOrSlipway) {
		model.setDockingOrSlipway(dockingOrSlipway);
	}

	/**
	 * Sets the document to be provided of this hydrographic note for port.
	 *
	 * @param documentToBeProvided the document to be provided of this hydrographic note for port
	 */
	@Override
	public void setDocumentToBeProvided(String documentToBeProvided) {
		model.setDocumentToBeProvided(documentToBeProvided);
	}

	/**
	 * Sets the embarkation position of this hydrographic note for port.
	 *
	 * @param embarkationPosition the embarkation position of this hydrographic note for port
	 */
	@Override
	public void setEmbarkationPosition(String embarkationPosition) {
		model.setEmbarkationPosition(embarkationPosition);
	}

	/**
	 * Sets the entry and berthing of this hydrographic note for port.
	 *
	 * @param entryAndBerthing the entry and berthing of this hydrographic note for port
	 */
	@Override
	public void setEntryAndBerthing(String entryAndBerthing) {
		model.setEntryAndBerthing(entryAndBerthing);
	}

	/**
	 * Sets the facilities available of this hydrographic note for port.
	 *
	 * @param facilitiesAvailable the facilities available of this hydrographic note for port
	 */
	@Override
	public void setFacilitiesAvailable(String facilitiesAvailable) {
		model.setFacilitiesAvailable(facilitiesAvailable);
	}

	/**
	 * Sets the foreign exchange firms of this hydrographic note for port.
	 *
	 * @param foreignExchangeFirms the foreign exchange firms of this hydrographic note for port
	 */
	@Override
	public void setForeignExchangeFirms(String foreignExchangeFirms) {
		model.setForeignExchangeFirms(foreignExchangeFirms);
	}

	/**
	 * Sets the fresh water of this hydrographic note for port.
	 *
	 * @param freshWater the fresh water of this hydrographic note for port
	 */
	@Override
	public void setFreshWater(String freshWater) {
		model.setFreshWater(freshWater);
	}

	/**
	 * Sets the fuel of this hydrographic note for port.
	 *
	 * @param fuel the fuel of this hydrographic note for port
	 */
	@Override
	public void setFuel(String fuel) {
		model.setFuel(fuel);
	}

	/**
	 * Sets the garbage disposal of this hydrographic note for port.
	 *
	 * @param garbageDisposal the garbage disposal of this hydrographic note for port
	 */
	@Override
	public void setGarbageDisposal(String garbageDisposal) {
		model.setGarbageDisposal(garbageDisposal);
	}

	/**
	 * Sets the group ID of this hydrographic note for port.
	 *
	 * @param groupId the group ID of this hydrographic note for port
	 */
	@Override
	public void setGroupId(long groupId) {
		model.setGroupId(groupId);
	}

	/**
	 * Sets the hards and ramps of this hydrographic note for port.
	 *
	 * @param hardsAndRamps the hards and ramps of this hydrographic note for port
	 */
	@Override
	public void setHardsAndRamps(String hardsAndRamps) {
		model.setHardsAndRamps(hardsAndRamps);
	}

	/**
	 * Sets the helicopter landing of this hydrographic note for port.
	 *
	 * @param helicopterLanding the helicopter landing of this hydrographic note for port
	 */
	@Override
	public void setHelicopterLanding(String helicopterLanding) {
		model.setHelicopterLanding(helicopterLanding);
	}

	/**
	 * Sets the hiring charges of this hydrographic note for port.
	 *
	 * @param hiringCharges the hiring charges of this hydrographic note for port
	 */
	@Override
	public void setHiringCharges(String hiringCharges) {
		model.setHiringCharges(hiringCharges);
	}

	/**
	 * Sets the holding ground of this hydrographic note for port.
	 *
	 * @param holdingGround the holding ground of this hydrographic note for port
	 */
	@Override
	public void setHoldingGround(String holdingGround) {
		model.setHoldingGround(holdingGround);
	}

	/**
	 * Sets the hull machinery of this hydrographic note for port.
	 *
	 * @param hullMachinery the hull machinery of this hydrographic note for port
	 */
	@Override
	public void setHullMachinery(String hullMachinery) {
		model.setHullMachinery(hullMachinery);
	}

	/**
	 * Sets the hull painting of this hydrographic note for port.
	 *
	 * @param hullPainting the hull painting of this hydrographic note for port
	 */
	@Override
	public void setHullPainting(String hullPainting) {
		model.setHullPainting(hullPainting);
	}

	/**
	 * Sets the hydrographic note for port ID of this hydrographic note for port.
	 *
	 * @param hydrographicNoteForPortId the hydrographic note for port ID of this hydrographic note for port
	 */
	@Override
	public void setHydrographicNoteForPortId(long hydrographicNoteForPortId) {
		model.setHydrographicNoteForPortId(hydrographicNoteForPortId);
	}

	/**
	 * Sets the information and facilities of this hydrographic note for port.
	 *
	 * @param informationAndFacilities the information and facilities of this hydrographic note for port
	 */
	@Override
	public void setInformationAndFacilities(String informationAndFacilities) {
		model.setInformationAndFacilities(informationAndFacilities);
	}

	/**
	 * Sets the information kiosk of this hydrographic note for port.
	 *
	 * @param informationKiosk the information kiosk of this hydrographic note for port
	 */
	@Override
	public void setInformationKiosk(String informationKiosk) {
		model.setInformationKiosk(informationKiosk);
	}

	/**
	 * Sets the information on vtms of this hydrographic note for port.
	 *
	 * @param informationOnVtms the information on vtms of this hydrographic note for port
	 */
	@Override
	public void setInformationOnVtms(String informationOnVtms) {
		model.setInformationOnVtms(informationOnVtms);
	}

	/**
	 * Sets the latitude of this hydrographic note for port.
	 *
	 * @param latitude the latitude of this hydrographic note for port
	 */
	@Override
	public void setLatitude(String latitude) {
		model.setLatitude(latitude);
	}

	/**
	 * Sets the length of this hydrographic note for port.
	 *
	 * @param length the length of this hydrographic note for port
	 */
	@Override
	public void setLength(String length) {
		model.setLength(length);
	}

	/**
	 * Sets the lighters and ro ro of this hydrographic note for port.
	 *
	 * @param lightersAndRoRo the lighters and ro ro of this hydrographic note for port
	 */
	@Override
	public void setLightersAndRoRo(String lightersAndRoRo) {
		model.setLightersAndRoRo(lightersAndRoRo);
	}

	/**
	 * Sets the local regulation of this hydrographic note for port.
	 *
	 * @param localRegulation the local regulation of this hydrographic note for port
	 */
	@Override
	public void setLocalRegulation(String localRegulation) {
		model.setLocalRegulation(localRegulation);
	}

	/**
	 * Sets the location of this hydrographic note for port.
	 *
	 * @param location the location of this hydrographic note for port
	 */
	@Override
	public void setLocation(String location) {
		model.setLocation(location);
	}

	/**
	 * Sets the longitude of this hydrographic note for port.
	 *
	 * @param longitude the longitude of this hydrographic note for port
	 */
	@Override
	public void setLongitude(String longitude) {
		model.setLongitude(longitude);
	}

	/**
	 * Sets the maximum hp of this hydrographic note for port.
	 *
	 * @param maximumHp the maximum hp of this hydrographic note for port
	 */
	@Override
	public void setMaximumHp(String maximumHp) {
		model.setMaximumHp(maximumHp);
	}

	/**
	 * Sets the max size of draught of this hydrographic note for port.
	 *
	 * @param maxSizeOfDraught the max size of draught of this hydrographic note for port
	 */
	@Override
	public void setMaxSizeOfDraught(String maxSizeOfDraught) {
		model.setMaxSizeOfDraught(maxSizeOfDraught);
	}

	/**
	 * Sets the medical of this hydrographic note for port.
	 *
	 * @param medical the medical of this hydrographic note for port
	 */
	@Override
	public void setMedical(String medical) {
		model.setMedical(medical);
	}

	/**
	 * Sets the minimum depth at anchorage of this hydrographic note for port.
	 *
	 * @param minimumDepthAtAnchorage the minimum depth at anchorage of this hydrographic note for port
	 */
	@Override
	public void setMinimumDepthAtAnchorage(String minimumDepthAtAnchorage) {
		model.setMinimumDepthAtAnchorage(minimumDepthAtAnchorage);
	}

	/**
	 * Sets the modified date of this hydrographic note for port.
	 *
	 * @param modifiedDate the modified date of this hydrographic note for port
	 */
	@Override
	public void setModifiedDate(Date modifiedDate) {
		model.setModifiedDate(modifiedDate);
	}

	/**
	 * Sets the name of port of this hydrographic note for port.
	 *
	 * @param nameOfPort the name of port of this hydrographic note for port
	 */
	@Override
	public void setNameOfPort(String nameOfPort) {
		model.setNameOfPort(nameOfPort);
	}

	/**
	 * Sets the name of ship of this hydrographic note for port.
	 *
	 * @param nameOfShip the name of ship of this hydrographic note for port
	 */
	@Override
	public void setNameOfShip(String nameOfShip) {
		model.setNameOfShip(nameOfShip);
	}

	/**
	 * Sets the navigational aids of this hydrographic note for port.
	 *
	 * @param navigationalAids the navigational aids of this hydrographic note for port
	 */
	@Override
	public void setNavigationalAids(String navigationalAids) {
		model.setNavigationalAids(navigationalAids);
	}

	/**
	 * Sets the nav warning of this hydrographic note for port.
	 *
	 * @param navWarning the nav warning of this hydrographic note for port
	 */
	@Override
	public void setNavWarning(String navWarning) {
		model.setNavWarning(navWarning);
	}

	/**
	 * Sets the nearest airport of this hydrographic note for port.
	 *
	 * @param nearestAirport the nearest airport of this hydrographic note for port
	 */
	@Override
	public void setNearestAirport(String nearestAirport) {
		model.setNearestAirport(nearestAirport);
	}

	/**
	 * Sets the number available of this hydrographic note for port.
	 *
	 * @param numberAvailable the number available of this hydrographic note for port
	 */
	@Override
	public void setNumberAvailable(String numberAvailable) {
		model.setNumberAvailable(numberAvailable);
	}

	/**
	 * Sets the number ofship of this hydrographic note for port.
	 *
	 * @param numberOfship the number ofship of this hydrographic note for port
	 */
	@Override
	public void setNumberOfship(String numberOfship) {
		model.setNumberOfship(numberOfship);
	}

	/**
	 * Sets the places of interest of this hydrographic note for port.
	 *
	 * @param placesOfInterest the places of interest of this hydrographic note for port
	 */
	@Override
	public void setPlacesOfInterest(String placesOfInterest) {
		model.setPlacesOfInterest(placesOfInterest);
	}

	/**
	 * Sets the police ambulance of this hydrographic note for port.
	 *
	 * @param policeAmbulance the police ambulance of this hydrographic note for port
	 */
	@Override
	public void setPoliceAmbulance(String policeAmbulance) {
		model.setPoliceAmbulance(policeAmbulance);
	}

	/**
	 * Sets the port radio and information of this hydrographic note for port.
	 *
	 * @param portRadioAndInformation the port radio and information of this hydrographic note for port
	 */
	@Override
	public void setPortRadioAndInformation(String portRadioAndInformation) {
		model.setPortRadioAndInformation(portRadioAndInformation);
	}

	/**
	 * Sets the primary key of this hydrographic note for port.
	 *
	 * @param primaryKey the primary key of this hydrographic note for port
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the principal activities and trade of this hydrographic note for port.
	 *
	 * @param principalActivitiesAndTrade the principal activities and trade of this hydrographic note for port
	 */
	@Override
	public void setPrincipalActivitiesAndTrade(
		String principalActivitiesAndTrade) {

		model.setPrincipalActivitiesAndTrade(principalActivitiesAndTrade);
	}

	/**
	 * Sets the procedure for requesting of this hydrographic note for port.
	 *
	 * @param procedureForRequesting the procedure for requesting of this hydrographic note for port
	 */
	@Override
	public void setProcedureForRequesting(String procedureForRequesting) {
		model.setProcedureForRequesting(procedureForRequesting);
	}

	/**
	 * Sets the provisions of this hydrographic note for port.
	 *
	 * @param provisions the provisions of this hydrographic note for port
	 */
	@Override
	public void setProvisions(String provisions) {
		model.setProvisions(provisions);
	}

	/**
	 * Sets the quarantine of this hydrographic note for port.
	 *
	 * @param quarantine the quarantine of this hydrographic note for port
	 */
	@Override
	public void setQuarantine(String quarantine) {
		model.setQuarantine(quarantine);
	}

	/**
	 * Sets the radio fax telephone of this hydrographic note for port.
	 *
	 * @param radioFaxTelephone the radio fax telephone of this hydrographic note for port
	 */
	@Override
	public void setRadioFaxTelephone(String radioFaxTelephone) {
		model.setRadioFaxTelephone(radioFaxTelephone);
	}

	/**
	 * Sets the recommended pilotag approache of this hydrographic note for port.
	 *
	 * @param recommendedPilotagApproache the recommended pilotag approache of this hydrographic note for port
	 */
	@Override
	public void setRecommendedPilotagApproache(
		String recommendedPilotagApproache) {

		model.setRecommendedPilotagApproache(recommendedPilotagApproache);
	}

	/**
	 * Sets the recommended pilotage of this hydrographic note for port.
	 *
	 * @param recommendedPilotage the recommended pilotage of this hydrographic note for port
	 */
	@Override
	public void setRecommendedPilotage(String recommendedPilotage) {
		model.setRecommendedPilotage(recommendedPilotage);
	}

	/**
	 * Sets the reference number of this hydrographic note for port.
	 *
	 * @param referenceNumber the reference number of this hydrographic note for port
	 */
	@Override
	public void setReferenceNumber(String referenceNumber) {
		model.setReferenceNumber(referenceNumber);
	}

	/**
	 * Sets the regulations of this hydrographic note for port.
	 *
	 * @param regulations the regulations of this hydrographic note for port
	 */
	@Override
	public void setRegulations(String regulations) {
		model.setRegulations(regulations);
	}

	/**
	 * Sets the requesting authority of this hydrographic note for port.
	 *
	 * @param requestingAuthority the requesting authority of this hydrographic note for port
	 */
	@Override
	public void setRequestingAuthority(String requestingAuthority) {
		model.setRequestingAuthority(requestingAuthority);
	}

	/**
	 * Sets the road rail and air services of this hydrographic note for port.
	 *
	 * @param roadRailAndAirServices the road rail and air services of this hydrographic note for port
	 */
	@Override
	public void setRoadRailAndAirServices(String roadRailAndAirServices) {
		model.setRoadRailAndAirServices(roadRailAndAirServices);
	}

	/**
	 * Sets the salvage lifeboat of this hydrographic note for port.
	 *
	 * @param salvageLifeboat the salvage lifeboat of this hydrographic note for port
	 */
	@Override
	public void setSalvageLifeboat(String salvageLifeboat) {
		model.setSalvageLifeboat(salvageLifeboat);
	}

	/**
	 * Sets the security of ports of this hydrographic note for port.
	 *
	 * @param securityOfPorts the security of ports of this hydrographic note for port
	 */
	@Override
	public void setSecurityOfPorts(String securityOfPorts) {
		model.setSecurityOfPorts(securityOfPorts);
	}

	/**
	 * Sets the shelter afforded of this hydrographic note for port.
	 *
	 * @param shelterAfforded the shelter afforded of this hydrographic note for port
	 */
	@Override
	public void setShelterAfforded(String shelterAfforded) {
		model.setShelterAfforded(shelterAfforded);
	}

	/**
	 * Sets the ship and boat of this hydrographic note for port.
	 *
	 * @param shipAndBoat the ship and boat of this hydrographic note for port
	 */
	@Override
	public void setShipAndBoat(String shipAndBoat) {
		model.setShipAndBoat(shipAndBoat);
	}

	/**
	 * Sets the ship chandlery of this hydrographic note for port.
	 *
	 * @param shipChandlery the ship chandlery of this hydrographic note for port
	 */
	@Override
	public void setShipChandlery(String shipChandlery) {
		model.setShipChandlery(shipChandlery);
	}

	/**
	 * Sets the short leave details of this hydrographic note for port.
	 *
	 * @param shortLeaveDetails the short leave details of this hydrographic note for port
	 */
	@Override
	public void setShortLeaveDetails(String shortLeaveDetails) {
		model.setShortLeaveDetails(shortLeaveDetails);
	}

	/**
	 * Sets the tank cleaning of this hydrographic note for port.
	 *
	 * @param tankCleaning the tank cleaning of this hydrographic note for port
	 */
	@Override
	public void setTankCleaning(String tankCleaning) {
		model.setTankCleaning(tankCleaning);
	}

	/**
	 * Sets the tel fax email of this hydrographic note for port.
	 *
	 * @param telFaxEmail the tel fax email of this hydrographic note for port
	 */
	@Override
	public void setTelFaxEmail(String telFaxEmail) {
		model.setTelFaxEmail(telFaxEmail);
	}

	/**
	 * Sets the tidal stream of this hydrographic note for port.
	 *
	 * @param tidalStream the tidal stream of this hydrographic note for port
	 */
	@Override
	public void setTidalStream(String tidalStream) {
		model.setTidalStream(tidalStream);
	}

	/**
	 * Sets the tides of this hydrographic note for port.
	 *
	 * @param tides the tides of this hydrographic note for port
	 */
	@Override
	public void setTides(String tides) {
		model.setTides(tides);
	}

	/**
	 * Sets the type and number of berths of this hydrographic note for port.
	 *
	 * @param typeAndNumberOfBerths the type and number of berths of this hydrographic note for port
	 */
	@Override
	public void setTypeAndNumberOfBerths(String typeAndNumberOfBerths) {
		model.setTypeAndNumberOfBerths(typeAndNumberOfBerths);
	}

	/**
	 * Sets the type purpose of this hydrographic note for port.
	 *
	 * @param typePurpose the type purpose of this hydrographic note for port
	 */
	@Override
	public void setTypePurpose(String typePurpose) {
		model.setTypePurpose(typePurpose);
	}

	/**
	 * Sets the user ID of this hydrographic note for port.
	 *
	 * @param userId the user ID of this hydrographic note for port
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user name of this hydrographic note for port.
	 *
	 * @param userName the user name of this hydrographic note for port
	 */
	@Override
	public void setUserName(String userName) {
		model.setUserName(userName);
	}

	/**
	 * Sets the user uuid of this hydrographic note for port.
	 *
	 * @param userUuid the user uuid of this hydrographic note for port
	 */
	@Override
	public void setUserUuid(String userUuid) {
		model.setUserUuid(userUuid);
	}

	/**
	 * Sets the vertical clearance of this hydrographic note for port.
	 *
	 * @param verticalClearance the vertical clearance of this hydrographic note for port
	 */
	@Override
	public void setVerticalClearance(String verticalClearance) {
		model.setVerticalClearance(verticalClearance);
	}

	/**
	 * Sets the wind speed of this hydrographic note for port.
	 *
	 * @param windSpeed the wind speed of this hydrographic note for port
	 */
	@Override
	public void setWindSpeed(String windSpeed) {
		model.setWindSpeed(windSpeed);
	}

	/**
	 * Sets the yacht clubs of this hydrographic note for port.
	 *
	 * @param yachtClubs the yacht clubs of this hydrographic note for port
	 */
	@Override
	public void setYachtClubs(String yachtClubs) {
		model.setYachtClubs(yachtClubs);
	}

	@Override
	public String toXmlString() {
		return model.toXmlString();
	}

	@Override
	protected HydrographicNoteForPortWrapper wrap(
		HydrographicNoteForPort hydrographicNoteForPort) {

		return new HydrographicNoteForPortWrapper(hydrographicNoteForPort);
	}

}