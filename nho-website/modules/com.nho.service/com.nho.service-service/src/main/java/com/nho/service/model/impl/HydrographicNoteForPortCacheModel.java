/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model.impl;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import com.nho.service.model.HydrographicNoteForPort;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing HydrographicNoteForPort in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class HydrographicNoteForPortCacheModel
	implements CacheModel<HydrographicNoteForPort>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof HydrographicNoteForPortCacheModel)) {
			return false;
		}

		HydrographicNoteForPortCacheModel hydrographicNoteForPortCacheModel =
			(HydrographicNoteForPortCacheModel)object;

		if (hydrographicNoteForPortId ==
				hydrographicNoteForPortCacheModel.hydrographicNoteForPortId) {

			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, hydrographicNoteForPortId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(175);

		sb.append("{hydrographicNoteForPortId=");
		sb.append(hydrographicNoteForPortId);
		sb.append(", groupId=");
		sb.append(groupId);
		sb.append(", companyId=");
		sb.append(companyId);
		sb.append(", userId=");
		sb.append(userId);
		sb.append(", userName=");
		sb.append(userName);
		sb.append(", createDate=");
		sb.append(createDate);
		sb.append(", modifiedDate=");
		sb.append(modifiedDate);
		sb.append(", date=");
		sb.append(date);
		sb.append(", referenceNumber=");
		sb.append(referenceNumber);
		sb.append(", nameOfShip=");
		sb.append(nameOfShip);
		sb.append(", address=");
		sb.append(address);
		sb.append(", telFaxEmail=");
		sb.append(telFaxEmail);
		sb.append(", nameOfPort=");
		sb.append(nameOfPort);
		sb.append(", location=");
		sb.append(location);
		sb.append(", latitude=");
		sb.append(latitude);
		sb.append(", longitude=");
		sb.append(longitude);
		sb.append(", principalActivitiesAndTrade=");
		sb.append(principalActivitiesAndTrade);
		sb.append(", copyOfPort=");
		sb.append(copyOfPort);
		sb.append(", numberOfship=");
		sb.append(numberOfship);
		sb.append(", maxSizeOfDraught=");
		sb.append(maxSizeOfDraught);
		sb.append(", typePurpose=");
		sb.append(typePurpose);
		sb.append(", minimumDepthAtAnchorage=");
		sb.append(minimumDepthAtAnchorage);
		sb.append(", shelterAfforded=");
		sb.append(shelterAfforded);
		sb.append(", holdingGround=");
		sb.append(holdingGround);
		sb.append(", recommendedPilotage=");
		sb.append(recommendedPilotage);
		sb.append(", authorityForRequest=");
		sb.append(authorityForRequest);
		sb.append(", embarkationPosition=");
		sb.append(embarkationPosition);
		sb.append(", regulations=");
		sb.append(regulations);
		sb.append(", documentToBeProvided=");
		sb.append(documentToBeProvided);
		sb.append(", recommendedPilotagApproache=");
		sb.append(recommendedPilotagApproache);
		sb.append(", informationOnVtms=");
		sb.append(informationOnVtms);
		sb.append(", entryAndBerthing=");
		sb.append(entryAndBerthing);
		sb.append(", tides=");
		sb.append(tides);
		sb.append(", tidalStream=");
		sb.append(tidalStream);
		sb.append(", windSpeed=");
		sb.append(windSpeed);
		sb.append(", navigationalAids=");
		sb.append(navigationalAids);
		sb.append(", localRegulation=");
		sb.append(localRegulation);
		sb.append(", numberAvailable=");
		sb.append(numberAvailable);
		sb.append(", maximumHp=");
		sb.append(maximumHp);
		sb.append(", requestingAuthority=");
		sb.append(requestingAuthority);
		sb.append(", availabilityTiming=");
		sb.append(availabilityTiming);
		sb.append(", hiringCharges=");
		sb.append(hiringCharges);
		sb.append(", typeAndNumberOfBerths=");
		sb.append(typeAndNumberOfBerths);
		sb.append(", length=");
		sb.append(length);
		sb.append(", depthAlongside=");
		sb.append(depthAlongside);
		sb.append(", facilitiesAvailable=");
		sb.append(facilitiesAvailable);
		sb.append(", procedureForRequesting=");
		sb.append(procedureForRequesting);
		sb.append(", containers=");
		sb.append(containers);
		sb.append(", lightersAndRoRo=");
		sb.append(lightersAndRoRo);
		sb.append(", briefDetailsOfMax=");
		sb.append(briefDetailsOfMax);
		sb.append(", containerHandling=");
		sb.append(containerHandling);
		sb.append(", verticalClearance=");
		sb.append(verticalClearance);
		sb.append(", hullMachinery=");
		sb.append(hullMachinery);
		sb.append(", shipAndBoat=");
		sb.append(shipAndBoat);
		sb.append(", dockingOrSlipway=");
		sb.append(dockingOrSlipway);
		sb.append(", hardsAndRamps=");
		sb.append(hardsAndRamps);
		sb.append(", diversDivingAssistance=");
		sb.append(diversDivingAssistance);
		sb.append(", radioFaxTelephone=");
		sb.append(radioFaxTelephone);
		sb.append(", medical=");
		sb.append(medical);
		sb.append(", quarantine=");
		sb.append(quarantine);
		sb.append(", consul=");
		sb.append(consul);
		sb.append(", shipChandlery=");
		sb.append(shipChandlery);
		sb.append(", compassAdjustment=");
		sb.append(compassAdjustment);
		sb.append(", tankCleaning=");
		sb.append(tankCleaning);
		sb.append(", hullPainting=");
		sb.append(hullPainting);
		sb.append(", policeAmbulance=");
		sb.append(policeAmbulance);
		sb.append(", navWarning=");
		sb.append(navWarning);
		sb.append(", garbageDisposal=");
		sb.append(garbageDisposal);
		sb.append(", helicopterLanding=");
		sb.append(helicopterLanding);
		sb.append(", salvageLifeboat=");
		sb.append(salvageLifeboat);
		sb.append(", fuel=");
		sb.append(fuel);
		sb.append(", freshWater=");
		sb.append(freshWater);
		sb.append(", provisions=");
		sb.append(provisions);
		sb.append(", chartAgents=");
		sb.append(chartAgents);
		sb.append(", roadRailAndAirServices=");
		sb.append(roadRailAndAirServices);
		sb.append(", nearestAirport=");
		sb.append(nearestAirport);
		sb.append(", portRadioAndInformation=");
		sb.append(portRadioAndInformation);
		sb.append(", designationAddress=");
		sb.append(designationAddress);
		sb.append(", securityOfPorts=");
		sb.append(securityOfPorts);
		sb.append(", customAndImmigration=");
		sb.append(customAndImmigration);
		sb.append(", informationAndFacilities=");
		sb.append(informationAndFacilities);
		sb.append(", yachtClubs=");
		sb.append(yachtClubs);
		sb.append(", shortLeaveDetails=");
		sb.append(shortLeaveDetails);
		sb.append(", informationKiosk=");
		sb.append(informationKiosk);
		sb.append(", foreignExchangeFirms=");
		sb.append(foreignExchangeFirms);
		sb.append(", placesOfInterest=");
		sb.append(placesOfInterest);
		sb.append(", anyOtherInformation=");
		sb.append(anyOtherInformation);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public HydrographicNoteForPort toEntityModel() {
		HydrographicNoteForPortImpl hydrographicNoteForPortImpl =
			new HydrographicNoteForPortImpl();

		hydrographicNoteForPortImpl.setHydrographicNoteForPortId(
			hydrographicNoteForPortId);
		hydrographicNoteForPortImpl.setGroupId(groupId);
		hydrographicNoteForPortImpl.setCompanyId(companyId);
		hydrographicNoteForPortImpl.setUserId(userId);

		if (userName == null) {
			hydrographicNoteForPortImpl.setUserName("");
		}
		else {
			hydrographicNoteForPortImpl.setUserName(userName);
		}

		if (createDate == Long.MIN_VALUE) {
			hydrographicNoteForPortImpl.setCreateDate(null);
		}
		else {
			hydrographicNoteForPortImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			hydrographicNoteForPortImpl.setModifiedDate(null);
		}
		else {
			hydrographicNoteForPortImpl.setModifiedDate(new Date(modifiedDate));
		}

		if (date == null) {
			hydrographicNoteForPortImpl.setDate("");
		}
		else {
			hydrographicNoteForPortImpl.setDate(date);
		}

		if (referenceNumber == null) {
			hydrographicNoteForPortImpl.setReferenceNumber("");
		}
		else {
			hydrographicNoteForPortImpl.setReferenceNumber(referenceNumber);
		}

		if (nameOfShip == null) {
			hydrographicNoteForPortImpl.setNameOfShip("");
		}
		else {
			hydrographicNoteForPortImpl.setNameOfShip(nameOfShip);
		}

		if (address == null) {
			hydrographicNoteForPortImpl.setAddress("");
		}
		else {
			hydrographicNoteForPortImpl.setAddress(address);
		}

		if (telFaxEmail == null) {
			hydrographicNoteForPortImpl.setTelFaxEmail("");
		}
		else {
			hydrographicNoteForPortImpl.setTelFaxEmail(telFaxEmail);
		}

		if (nameOfPort == null) {
			hydrographicNoteForPortImpl.setNameOfPort("");
		}
		else {
			hydrographicNoteForPortImpl.setNameOfPort(nameOfPort);
		}

		if (location == null) {
			hydrographicNoteForPortImpl.setLocation("");
		}
		else {
			hydrographicNoteForPortImpl.setLocation(location);
		}

		if (latitude == null) {
			hydrographicNoteForPortImpl.setLatitude("");
		}
		else {
			hydrographicNoteForPortImpl.setLatitude(latitude);
		}

		if (longitude == null) {
			hydrographicNoteForPortImpl.setLongitude("");
		}
		else {
			hydrographicNoteForPortImpl.setLongitude(longitude);
		}

		if (principalActivitiesAndTrade == null) {
			hydrographicNoteForPortImpl.setPrincipalActivitiesAndTrade("");
		}
		else {
			hydrographicNoteForPortImpl.setPrincipalActivitiesAndTrade(
				principalActivitiesAndTrade);
		}

		if (copyOfPort == null) {
			hydrographicNoteForPortImpl.setCopyOfPort("");
		}
		else {
			hydrographicNoteForPortImpl.setCopyOfPort(copyOfPort);
		}

		if (numberOfship == null) {
			hydrographicNoteForPortImpl.setNumberOfship("");
		}
		else {
			hydrographicNoteForPortImpl.setNumberOfship(numberOfship);
		}

		if (maxSizeOfDraught == null) {
			hydrographicNoteForPortImpl.setMaxSizeOfDraught("");
		}
		else {
			hydrographicNoteForPortImpl.setMaxSizeOfDraught(maxSizeOfDraught);
		}

		if (typePurpose == null) {
			hydrographicNoteForPortImpl.setTypePurpose("");
		}
		else {
			hydrographicNoteForPortImpl.setTypePurpose(typePurpose);
		}

		if (minimumDepthAtAnchorage == null) {
			hydrographicNoteForPortImpl.setMinimumDepthAtAnchorage("");
		}
		else {
			hydrographicNoteForPortImpl.setMinimumDepthAtAnchorage(
				minimumDepthAtAnchorage);
		}

		if (shelterAfforded == null) {
			hydrographicNoteForPortImpl.setShelterAfforded("");
		}
		else {
			hydrographicNoteForPortImpl.setShelterAfforded(shelterAfforded);
		}

		if (holdingGround == null) {
			hydrographicNoteForPortImpl.setHoldingGround("");
		}
		else {
			hydrographicNoteForPortImpl.setHoldingGround(holdingGround);
		}

		if (recommendedPilotage == null) {
			hydrographicNoteForPortImpl.setRecommendedPilotage("");
		}
		else {
			hydrographicNoteForPortImpl.setRecommendedPilotage(
				recommendedPilotage);
		}

		if (authorityForRequest == null) {
			hydrographicNoteForPortImpl.setAuthorityForRequest("");
		}
		else {
			hydrographicNoteForPortImpl.setAuthorityForRequest(
				authorityForRequest);
		}

		if (embarkationPosition == null) {
			hydrographicNoteForPortImpl.setEmbarkationPosition("");
		}
		else {
			hydrographicNoteForPortImpl.setEmbarkationPosition(
				embarkationPosition);
		}

		if (regulations == null) {
			hydrographicNoteForPortImpl.setRegulations("");
		}
		else {
			hydrographicNoteForPortImpl.setRegulations(regulations);
		}

		if (documentToBeProvided == null) {
			hydrographicNoteForPortImpl.setDocumentToBeProvided("");
		}
		else {
			hydrographicNoteForPortImpl.setDocumentToBeProvided(
				documentToBeProvided);
		}

		if (recommendedPilotagApproache == null) {
			hydrographicNoteForPortImpl.setRecommendedPilotagApproache("");
		}
		else {
			hydrographicNoteForPortImpl.setRecommendedPilotagApproache(
				recommendedPilotagApproache);
		}

		if (informationOnVtms == null) {
			hydrographicNoteForPortImpl.setInformationOnVtms("");
		}
		else {
			hydrographicNoteForPortImpl.setInformationOnVtms(informationOnVtms);
		}

		if (entryAndBerthing == null) {
			hydrographicNoteForPortImpl.setEntryAndBerthing("");
		}
		else {
			hydrographicNoteForPortImpl.setEntryAndBerthing(entryAndBerthing);
		}

		if (tides == null) {
			hydrographicNoteForPortImpl.setTides("");
		}
		else {
			hydrographicNoteForPortImpl.setTides(tides);
		}

		if (tidalStream == null) {
			hydrographicNoteForPortImpl.setTidalStream("");
		}
		else {
			hydrographicNoteForPortImpl.setTidalStream(tidalStream);
		}

		if (windSpeed == null) {
			hydrographicNoteForPortImpl.setWindSpeed("");
		}
		else {
			hydrographicNoteForPortImpl.setWindSpeed(windSpeed);
		}

		if (navigationalAids == null) {
			hydrographicNoteForPortImpl.setNavigationalAids("");
		}
		else {
			hydrographicNoteForPortImpl.setNavigationalAids(navigationalAids);
		}

		if (localRegulation == null) {
			hydrographicNoteForPortImpl.setLocalRegulation("");
		}
		else {
			hydrographicNoteForPortImpl.setLocalRegulation(localRegulation);
		}

		if (numberAvailable == null) {
			hydrographicNoteForPortImpl.setNumberAvailable("");
		}
		else {
			hydrographicNoteForPortImpl.setNumberAvailable(numberAvailable);
		}

		if (maximumHp == null) {
			hydrographicNoteForPortImpl.setMaximumHp("");
		}
		else {
			hydrographicNoteForPortImpl.setMaximumHp(maximumHp);
		}

		if (requestingAuthority == null) {
			hydrographicNoteForPortImpl.setRequestingAuthority("");
		}
		else {
			hydrographicNoteForPortImpl.setRequestingAuthority(
				requestingAuthority);
		}

		if (availabilityTiming == null) {
			hydrographicNoteForPortImpl.setAvailabilityTiming("");
		}
		else {
			hydrographicNoteForPortImpl.setAvailabilityTiming(
				availabilityTiming);
		}

		if (hiringCharges == null) {
			hydrographicNoteForPortImpl.setHiringCharges("");
		}
		else {
			hydrographicNoteForPortImpl.setHiringCharges(hiringCharges);
		}

		if (typeAndNumberOfBerths == null) {
			hydrographicNoteForPortImpl.setTypeAndNumberOfBerths("");
		}
		else {
			hydrographicNoteForPortImpl.setTypeAndNumberOfBerths(
				typeAndNumberOfBerths);
		}

		if (length == null) {
			hydrographicNoteForPortImpl.setLength("");
		}
		else {
			hydrographicNoteForPortImpl.setLength(length);
		}

		if (depthAlongside == null) {
			hydrographicNoteForPortImpl.setDepthAlongside("");
		}
		else {
			hydrographicNoteForPortImpl.setDepthAlongside(depthAlongside);
		}

		if (facilitiesAvailable == null) {
			hydrographicNoteForPortImpl.setFacilitiesAvailable("");
		}
		else {
			hydrographicNoteForPortImpl.setFacilitiesAvailable(
				facilitiesAvailable);
		}

		if (procedureForRequesting == null) {
			hydrographicNoteForPortImpl.setProcedureForRequesting("");
		}
		else {
			hydrographicNoteForPortImpl.setProcedureForRequesting(
				procedureForRequesting);
		}

		if (containers == null) {
			hydrographicNoteForPortImpl.setContainers("");
		}
		else {
			hydrographicNoteForPortImpl.setContainers(containers);
		}

		if (lightersAndRoRo == null) {
			hydrographicNoteForPortImpl.setLightersAndRoRo("");
		}
		else {
			hydrographicNoteForPortImpl.setLightersAndRoRo(lightersAndRoRo);
		}

		if (briefDetailsOfMax == null) {
			hydrographicNoteForPortImpl.setBriefDetailsOfMax("");
		}
		else {
			hydrographicNoteForPortImpl.setBriefDetailsOfMax(briefDetailsOfMax);
		}

		if (containerHandling == null) {
			hydrographicNoteForPortImpl.setContainerHandling("");
		}
		else {
			hydrographicNoteForPortImpl.setContainerHandling(containerHandling);
		}

		if (verticalClearance == null) {
			hydrographicNoteForPortImpl.setVerticalClearance("");
		}
		else {
			hydrographicNoteForPortImpl.setVerticalClearance(verticalClearance);
		}

		if (hullMachinery == null) {
			hydrographicNoteForPortImpl.setHullMachinery("");
		}
		else {
			hydrographicNoteForPortImpl.setHullMachinery(hullMachinery);
		}

		if (shipAndBoat == null) {
			hydrographicNoteForPortImpl.setShipAndBoat("");
		}
		else {
			hydrographicNoteForPortImpl.setShipAndBoat(shipAndBoat);
		}

		if (dockingOrSlipway == null) {
			hydrographicNoteForPortImpl.setDockingOrSlipway("");
		}
		else {
			hydrographicNoteForPortImpl.setDockingOrSlipway(dockingOrSlipway);
		}

		if (hardsAndRamps == null) {
			hydrographicNoteForPortImpl.setHardsAndRamps("");
		}
		else {
			hydrographicNoteForPortImpl.setHardsAndRamps(hardsAndRamps);
		}

		if (diversDivingAssistance == null) {
			hydrographicNoteForPortImpl.setDiversDivingAssistance("");
		}
		else {
			hydrographicNoteForPortImpl.setDiversDivingAssistance(
				diversDivingAssistance);
		}

		if (radioFaxTelephone == null) {
			hydrographicNoteForPortImpl.setRadioFaxTelephone("");
		}
		else {
			hydrographicNoteForPortImpl.setRadioFaxTelephone(radioFaxTelephone);
		}

		if (medical == null) {
			hydrographicNoteForPortImpl.setMedical("");
		}
		else {
			hydrographicNoteForPortImpl.setMedical(medical);
		}

		if (quarantine == null) {
			hydrographicNoteForPortImpl.setQuarantine("");
		}
		else {
			hydrographicNoteForPortImpl.setQuarantine(quarantine);
		}

		if (consul == null) {
			hydrographicNoteForPortImpl.setConsul("");
		}
		else {
			hydrographicNoteForPortImpl.setConsul(consul);
		}

		if (shipChandlery == null) {
			hydrographicNoteForPortImpl.setShipChandlery("");
		}
		else {
			hydrographicNoteForPortImpl.setShipChandlery(shipChandlery);
		}

		if (compassAdjustment == null) {
			hydrographicNoteForPortImpl.setCompassAdjustment("");
		}
		else {
			hydrographicNoteForPortImpl.setCompassAdjustment(compassAdjustment);
		}

		if (tankCleaning == null) {
			hydrographicNoteForPortImpl.setTankCleaning("");
		}
		else {
			hydrographicNoteForPortImpl.setTankCleaning(tankCleaning);
		}

		if (hullPainting == null) {
			hydrographicNoteForPortImpl.setHullPainting("");
		}
		else {
			hydrographicNoteForPortImpl.setHullPainting(hullPainting);
		}

		if (policeAmbulance == null) {
			hydrographicNoteForPortImpl.setPoliceAmbulance("");
		}
		else {
			hydrographicNoteForPortImpl.setPoliceAmbulance(policeAmbulance);
		}

		if (navWarning == null) {
			hydrographicNoteForPortImpl.setNavWarning("");
		}
		else {
			hydrographicNoteForPortImpl.setNavWarning(navWarning);
		}

		if (garbageDisposal == null) {
			hydrographicNoteForPortImpl.setGarbageDisposal("");
		}
		else {
			hydrographicNoteForPortImpl.setGarbageDisposal(garbageDisposal);
		}

		if (helicopterLanding == null) {
			hydrographicNoteForPortImpl.setHelicopterLanding("");
		}
		else {
			hydrographicNoteForPortImpl.setHelicopterLanding(helicopterLanding);
		}

		if (salvageLifeboat == null) {
			hydrographicNoteForPortImpl.setSalvageLifeboat("");
		}
		else {
			hydrographicNoteForPortImpl.setSalvageLifeboat(salvageLifeboat);
		}

		if (fuel == null) {
			hydrographicNoteForPortImpl.setFuel("");
		}
		else {
			hydrographicNoteForPortImpl.setFuel(fuel);
		}

		if (freshWater == null) {
			hydrographicNoteForPortImpl.setFreshWater("");
		}
		else {
			hydrographicNoteForPortImpl.setFreshWater(freshWater);
		}

		if (provisions == null) {
			hydrographicNoteForPortImpl.setProvisions("");
		}
		else {
			hydrographicNoteForPortImpl.setProvisions(provisions);
		}

		if (chartAgents == null) {
			hydrographicNoteForPortImpl.setChartAgents("");
		}
		else {
			hydrographicNoteForPortImpl.setChartAgents(chartAgents);
		}

		if (roadRailAndAirServices == null) {
			hydrographicNoteForPortImpl.setRoadRailAndAirServices("");
		}
		else {
			hydrographicNoteForPortImpl.setRoadRailAndAirServices(
				roadRailAndAirServices);
		}

		if (nearestAirport == null) {
			hydrographicNoteForPortImpl.setNearestAirport("");
		}
		else {
			hydrographicNoteForPortImpl.setNearestAirport(nearestAirport);
		}

		if (portRadioAndInformation == null) {
			hydrographicNoteForPortImpl.setPortRadioAndInformation("");
		}
		else {
			hydrographicNoteForPortImpl.setPortRadioAndInformation(
				portRadioAndInformation);
		}

		if (designationAddress == null) {
			hydrographicNoteForPortImpl.setDesignationAddress("");
		}
		else {
			hydrographicNoteForPortImpl.setDesignationAddress(
				designationAddress);
		}

		if (securityOfPorts == null) {
			hydrographicNoteForPortImpl.setSecurityOfPorts("");
		}
		else {
			hydrographicNoteForPortImpl.setSecurityOfPorts(securityOfPorts);
		}

		if (customAndImmigration == null) {
			hydrographicNoteForPortImpl.setCustomAndImmigration("");
		}
		else {
			hydrographicNoteForPortImpl.setCustomAndImmigration(
				customAndImmigration);
		}

		if (informationAndFacilities == null) {
			hydrographicNoteForPortImpl.setInformationAndFacilities("");
		}
		else {
			hydrographicNoteForPortImpl.setInformationAndFacilities(
				informationAndFacilities);
		}

		if (yachtClubs == null) {
			hydrographicNoteForPortImpl.setYachtClubs("");
		}
		else {
			hydrographicNoteForPortImpl.setYachtClubs(yachtClubs);
		}

		if (shortLeaveDetails == null) {
			hydrographicNoteForPortImpl.setShortLeaveDetails("");
		}
		else {
			hydrographicNoteForPortImpl.setShortLeaveDetails(shortLeaveDetails);
		}

		if (informationKiosk == null) {
			hydrographicNoteForPortImpl.setInformationKiosk("");
		}
		else {
			hydrographicNoteForPortImpl.setInformationKiosk(informationKiosk);
		}

		if (foreignExchangeFirms == null) {
			hydrographicNoteForPortImpl.setForeignExchangeFirms("");
		}
		else {
			hydrographicNoteForPortImpl.setForeignExchangeFirms(
				foreignExchangeFirms);
		}

		if (placesOfInterest == null) {
			hydrographicNoteForPortImpl.setPlacesOfInterest("");
		}
		else {
			hydrographicNoteForPortImpl.setPlacesOfInterest(placesOfInterest);
		}

		if (anyOtherInformation == null) {
			hydrographicNoteForPortImpl.setAnyOtherInformation("");
		}
		else {
			hydrographicNoteForPortImpl.setAnyOtherInformation(
				anyOtherInformation);
		}

		hydrographicNoteForPortImpl.resetOriginalValues();

		return hydrographicNoteForPortImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		hydrographicNoteForPortId = objectInput.readLong();

		groupId = objectInput.readLong();

		companyId = objectInput.readLong();

		userId = objectInput.readLong();
		userName = objectInput.readUTF();
		createDate = objectInput.readLong();
		modifiedDate = objectInput.readLong();
		date = objectInput.readUTF();
		referenceNumber = objectInput.readUTF();
		nameOfShip = objectInput.readUTF();
		address = objectInput.readUTF();
		telFaxEmail = objectInput.readUTF();
		nameOfPort = objectInput.readUTF();
		location = objectInput.readUTF();
		latitude = objectInput.readUTF();
		longitude = objectInput.readUTF();
		principalActivitiesAndTrade = objectInput.readUTF();
		copyOfPort = objectInput.readUTF();
		numberOfship = objectInput.readUTF();
		maxSizeOfDraught = objectInput.readUTF();
		typePurpose = objectInput.readUTF();
		minimumDepthAtAnchorage = objectInput.readUTF();
		shelterAfforded = objectInput.readUTF();
		holdingGround = objectInput.readUTF();
		recommendedPilotage = objectInput.readUTF();
		authorityForRequest = objectInput.readUTF();
		embarkationPosition = objectInput.readUTF();
		regulations = objectInput.readUTF();
		documentToBeProvided = objectInput.readUTF();
		recommendedPilotagApproache = objectInput.readUTF();
		informationOnVtms = objectInput.readUTF();
		entryAndBerthing = objectInput.readUTF();
		tides = objectInput.readUTF();
		tidalStream = objectInput.readUTF();
		windSpeed = objectInput.readUTF();
		navigationalAids = objectInput.readUTF();
		localRegulation = objectInput.readUTF();
		numberAvailable = objectInput.readUTF();
		maximumHp = objectInput.readUTF();
		requestingAuthority = objectInput.readUTF();
		availabilityTiming = objectInput.readUTF();
		hiringCharges = objectInput.readUTF();
		typeAndNumberOfBerths = objectInput.readUTF();
		length = objectInput.readUTF();
		depthAlongside = objectInput.readUTF();
		facilitiesAvailable = objectInput.readUTF();
		procedureForRequesting = objectInput.readUTF();
		containers = objectInput.readUTF();
		lightersAndRoRo = objectInput.readUTF();
		briefDetailsOfMax = objectInput.readUTF();
		containerHandling = objectInput.readUTF();
		verticalClearance = objectInput.readUTF();
		hullMachinery = objectInput.readUTF();
		shipAndBoat = objectInput.readUTF();
		dockingOrSlipway = objectInput.readUTF();
		hardsAndRamps = objectInput.readUTF();
		diversDivingAssistance = objectInput.readUTF();
		radioFaxTelephone = objectInput.readUTF();
		medical = objectInput.readUTF();
		quarantine = objectInput.readUTF();
		consul = objectInput.readUTF();
		shipChandlery = objectInput.readUTF();
		compassAdjustment = objectInput.readUTF();
		tankCleaning = objectInput.readUTF();
		hullPainting = objectInput.readUTF();
		policeAmbulance = objectInput.readUTF();
		navWarning = objectInput.readUTF();
		garbageDisposal = objectInput.readUTF();
		helicopterLanding = objectInput.readUTF();
		salvageLifeboat = objectInput.readUTF();
		fuel = objectInput.readUTF();
		freshWater = objectInput.readUTF();
		provisions = objectInput.readUTF();
		chartAgents = objectInput.readUTF();
		roadRailAndAirServices = objectInput.readUTF();
		nearestAirport = objectInput.readUTF();
		portRadioAndInformation = objectInput.readUTF();
		designationAddress = objectInput.readUTF();
		securityOfPorts = objectInput.readUTF();
		customAndImmigration = objectInput.readUTF();
		informationAndFacilities = objectInput.readUTF();
		yachtClubs = objectInput.readUTF();
		shortLeaveDetails = objectInput.readUTF();
		informationKiosk = objectInput.readUTF();
		foreignExchangeFirms = objectInput.readUTF();
		placesOfInterest = objectInput.readUTF();
		anyOtherInformation = objectInput.readUTF();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(hydrographicNoteForPortId);

		objectOutput.writeLong(groupId);

		objectOutput.writeLong(companyId);

		objectOutput.writeLong(userId);

		if (userName == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(userName);
		}

		objectOutput.writeLong(createDate);
		objectOutput.writeLong(modifiedDate);

		if (date == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(date);
		}

		if (referenceNumber == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(referenceNumber);
		}

		if (nameOfShip == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(nameOfShip);
		}

		if (address == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(address);
		}

		if (telFaxEmail == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(telFaxEmail);
		}

		if (nameOfPort == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(nameOfPort);
		}

		if (location == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(location);
		}

		if (latitude == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(latitude);
		}

		if (longitude == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(longitude);
		}

		if (principalActivitiesAndTrade == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(principalActivitiesAndTrade);
		}

		if (copyOfPort == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(copyOfPort);
		}

		if (numberOfship == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(numberOfship);
		}

		if (maxSizeOfDraught == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(maxSizeOfDraught);
		}

		if (typePurpose == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(typePurpose);
		}

		if (minimumDepthAtAnchorage == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(minimumDepthAtAnchorage);
		}

		if (shelterAfforded == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(shelterAfforded);
		}

		if (holdingGround == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(holdingGround);
		}

		if (recommendedPilotage == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(recommendedPilotage);
		}

		if (authorityForRequest == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(authorityForRequest);
		}

		if (embarkationPosition == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(embarkationPosition);
		}

		if (regulations == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(regulations);
		}

		if (documentToBeProvided == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(documentToBeProvided);
		}

		if (recommendedPilotagApproache == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(recommendedPilotagApproache);
		}

		if (informationOnVtms == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(informationOnVtms);
		}

		if (entryAndBerthing == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(entryAndBerthing);
		}

		if (tides == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(tides);
		}

		if (tidalStream == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(tidalStream);
		}

		if (windSpeed == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(windSpeed);
		}

		if (navigationalAids == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(navigationalAids);
		}

		if (localRegulation == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(localRegulation);
		}

		if (numberAvailable == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(numberAvailable);
		}

		if (maximumHp == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(maximumHp);
		}

		if (requestingAuthority == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(requestingAuthority);
		}

		if (availabilityTiming == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(availabilityTiming);
		}

		if (hiringCharges == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(hiringCharges);
		}

		if (typeAndNumberOfBerths == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(typeAndNumberOfBerths);
		}

		if (length == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(length);
		}

		if (depthAlongside == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(depthAlongside);
		}

		if (facilitiesAvailable == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(facilitiesAvailable);
		}

		if (procedureForRequesting == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(procedureForRequesting);
		}

		if (containers == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(containers);
		}

		if (lightersAndRoRo == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(lightersAndRoRo);
		}

		if (briefDetailsOfMax == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(briefDetailsOfMax);
		}

		if (containerHandling == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(containerHandling);
		}

		if (verticalClearance == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(verticalClearance);
		}

		if (hullMachinery == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(hullMachinery);
		}

		if (shipAndBoat == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(shipAndBoat);
		}

		if (dockingOrSlipway == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(dockingOrSlipway);
		}

		if (hardsAndRamps == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(hardsAndRamps);
		}

		if (diversDivingAssistance == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(diversDivingAssistance);
		}

		if (radioFaxTelephone == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(radioFaxTelephone);
		}

		if (medical == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(medical);
		}

		if (quarantine == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(quarantine);
		}

		if (consul == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(consul);
		}

		if (shipChandlery == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(shipChandlery);
		}

		if (compassAdjustment == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(compassAdjustment);
		}

		if (tankCleaning == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(tankCleaning);
		}

		if (hullPainting == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(hullPainting);
		}

		if (policeAmbulance == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(policeAmbulance);
		}

		if (navWarning == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(navWarning);
		}

		if (garbageDisposal == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(garbageDisposal);
		}

		if (helicopterLanding == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(helicopterLanding);
		}

		if (salvageLifeboat == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(salvageLifeboat);
		}

		if (fuel == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(fuel);
		}

		if (freshWater == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(freshWater);
		}

		if (provisions == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(provisions);
		}

		if (chartAgents == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(chartAgents);
		}

		if (roadRailAndAirServices == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(roadRailAndAirServices);
		}

		if (nearestAirport == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(nearestAirport);
		}

		if (portRadioAndInformation == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(portRadioAndInformation);
		}

		if (designationAddress == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(designationAddress);
		}

		if (securityOfPorts == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(securityOfPorts);
		}

		if (customAndImmigration == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(customAndImmigration);
		}

		if (informationAndFacilities == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(informationAndFacilities);
		}

		if (yachtClubs == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(yachtClubs);
		}

		if (shortLeaveDetails == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(shortLeaveDetails);
		}

		if (informationKiosk == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(informationKiosk);
		}

		if (foreignExchangeFirms == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(foreignExchangeFirms);
		}

		if (placesOfInterest == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(placesOfInterest);
		}

		if (anyOtherInformation == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(anyOtherInformation);
		}
	}

	public long hydrographicNoteForPortId;
	public long groupId;
	public long companyId;
	public long userId;
	public String userName;
	public long createDate;
	public long modifiedDate;
	public String date;
	public String referenceNumber;
	public String nameOfShip;
	public String address;
	public String telFaxEmail;
	public String nameOfPort;
	public String location;
	public String latitude;
	public String longitude;
	public String principalActivitiesAndTrade;
	public String copyOfPort;
	public String numberOfship;
	public String maxSizeOfDraught;
	public String typePurpose;
	public String minimumDepthAtAnchorage;
	public String shelterAfforded;
	public String holdingGround;
	public String recommendedPilotage;
	public String authorityForRequest;
	public String embarkationPosition;
	public String regulations;
	public String documentToBeProvided;
	public String recommendedPilotagApproache;
	public String informationOnVtms;
	public String entryAndBerthing;
	public String tides;
	public String tidalStream;
	public String windSpeed;
	public String navigationalAids;
	public String localRegulation;
	public String numberAvailable;
	public String maximumHp;
	public String requestingAuthority;
	public String availabilityTiming;
	public String hiringCharges;
	public String typeAndNumberOfBerths;
	public String length;
	public String depthAlongside;
	public String facilitiesAvailable;
	public String procedureForRequesting;
	public String containers;
	public String lightersAndRoRo;
	public String briefDetailsOfMax;
	public String containerHandling;
	public String verticalClearance;
	public String hullMachinery;
	public String shipAndBoat;
	public String dockingOrSlipway;
	public String hardsAndRamps;
	public String diversDivingAssistance;
	public String radioFaxTelephone;
	public String medical;
	public String quarantine;
	public String consul;
	public String shipChandlery;
	public String compassAdjustment;
	public String tankCleaning;
	public String hullPainting;
	public String policeAmbulance;
	public String navWarning;
	public String garbageDisposal;
	public String helicopterLanding;
	public String salvageLifeboat;
	public String fuel;
	public String freshWater;
	public String provisions;
	public String chartAgents;
	public String roadRailAndAirServices;
	public String nearestAirport;
	public String portRadioAndInformation;
	public String designationAddress;
	public String securityOfPorts;
	public String customAndImmigration;
	public String informationAndFacilities;
	public String yachtClubs;
	public String shortLeaveDetails;
	public String informationKiosk;
	public String foreignExchangeFirms;
	public String placesOfInterest;
	public String anyOtherInformation;

}