/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;

/**
 * The table class for the &quot;nho_hydrographic_note_for_port&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see HydrographicNoteForPort
 * @generated
 */
public class HydrographicNoteForPortTable
	extends BaseTable<HydrographicNoteForPortTable> {

	public static final HydrographicNoteForPortTable INSTANCE =
		new HydrographicNoteForPortTable();

	public final Column<HydrographicNoteForPortTable, Long>
		hydrographicNoteForPortId = createColumn(
			"hydrographicNoteForPortId", Long.class, Types.BIGINT,
			Column.FLAG_PRIMARY);
	public final Column<HydrographicNoteForPortTable, Long> groupId =
		createColumn("groupId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, Long> companyId =
		createColumn(
			"companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, Long> userId =
		createColumn("userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> userName =
		createColumn(
			"userName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, Date> createDate =
		createColumn(
			"createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, Date> modifiedDate =
		createColumn(
			"modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> date =
		createColumn("date_", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> referenceNumber =
		createColumn(
			"referenceNumber", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> nameOfShip =
		createColumn(
			"nameOfShip", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> address =
		createColumn(
			"address", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> telFaxEmail =
		createColumn(
			"telFaxEmail", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> nameOfPort =
		createColumn(
			"nameOfPort", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> location =
		createColumn(
			"location", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> latitude =
		createColumn(
			"latitude", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> longitude =
		createColumn(
			"longitude", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		principalActivitiesAndTrade = createColumn(
			"principalActivitiesAndTrade", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> copyOfPort =
		createColumn(
			"copyOfPort", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> numberOfship =
		createColumn(
			"numberOfship", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> maxSizeOfDraught =
		createColumn(
			"maxSizeOfDraught", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> typePurpose =
		createColumn(
			"typePurpose", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		minimumDepthAtAnchorage = createColumn(
			"minimumDepthAtAnchorage", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> shelterAfforded =
		createColumn(
			"shelterAfforded", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> holdingGround =
		createColumn(
			"holdingGround", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		recommendedPilotage = createColumn(
			"recommendedPilotage", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		authorityForRequest = createColumn(
			"authorityForRequest", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		embarkationPosition = createColumn(
			"embarkationPosition", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> regulations =
		createColumn(
			"regulations", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		documentToBeProvided = createColumn(
			"documentToBeProvided", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		recommendedPilotagApproache = createColumn(
			"recommendedPilotagApproache", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		informationOnVtms = createColumn(
			"informationOnVtms", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> entryAndBerthing =
		createColumn(
			"entryAndBerthing", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> tides =
		createColumn("tides", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> tidalStream =
		createColumn(
			"tidalStream", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> windSpeed =
		createColumn(
			"windSpeed", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> navigationalAids =
		createColumn(
			"navigationalAids", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> localRegulation =
		createColumn(
			"localRegulation", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> numberAvailable =
		createColumn(
			"numberAvailable", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> maximumHp =
		createColumn(
			"maximumHp", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		requestingAuthority = createColumn(
			"requestingAuthority", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		availabilityTiming = createColumn(
			"availabilityTiming", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> hiringCharges =
		createColumn(
			"hiringCharges", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		typeAndNumberOfBerths = createColumn(
			"typeAndNumberOfBerths", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> length =
		createColumn(
			"length", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> depthAlongside =
		createColumn(
			"depthAlongside", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		facilitiesAvailable = createColumn(
			"facilitiesAvailable", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		procedureForRequesting = createColumn(
			"procedureForRequesting", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> containers =
		createColumn(
			"containers", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> lightersAndRoRo =
		createColumn(
			"lightersAndRoRo", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		briefDetailsOfMax = createColumn(
			"briefDetailsOfMax", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		containerHandling = createColumn(
			"containerHandling", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		verticalClearance = createColumn(
			"verticalClearance", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> hullMachinery =
		createColumn(
			"hullMachinery", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> shipAndBoat =
		createColumn(
			"shipAndBoat", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> dockingOrSlipway =
		createColumn(
			"dockingOrSlipway", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> hardsAndRamps =
		createColumn(
			"hardsAndRamps", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		diversDivingAssistance = createColumn(
			"diversDivingAssistance", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		radioFaxTelephone = createColumn(
			"radioFaxTelephone", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> medical =
		createColumn(
			"medical", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> quarantine =
		createColumn(
			"quarantine", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> consul =
		createColumn(
			"consul", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> shipChandlery =
		createColumn(
			"shipChandlery", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		compassAdjustment = createColumn(
			"compassAdjustment", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> tankCleaning =
		createColumn(
			"tankCleaning", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> hullPainting =
		createColumn(
			"hullPainting", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> policeAmbulance =
		createColumn(
			"policeAmbulance", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> navWarning =
		createColumn(
			"navWarning", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> garbageDisposal =
		createColumn(
			"garbageDisposal", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		helicopterLanding = createColumn(
			"helicopterLanding", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> salvageLifeboat =
		createColumn(
			"salvageLifeboat", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> fuel =
		createColumn("fuel", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> freshWater =
		createColumn(
			"freshWater", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> provisions =
		createColumn(
			"provisions", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> chartAgents =
		createColumn(
			"chartAgents", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		roadRailAndAirServices = createColumn(
			"roadRailAndAirServices", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> nearestAirport =
		createColumn(
			"nearestAirport", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		portRadioAndInformation = createColumn(
			"portRadioAndInformation", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		designationAddress = createColumn(
			"designationAddress", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> securityOfPorts =
		createColumn(
			"securityOfPorts", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		customAndImmigration = createColumn(
			"customAndImmigration", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		informationAndFacilities = createColumn(
			"informationAndFacilities", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> yachtClubs =
		createColumn(
			"yachtClubs", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		shortLeaveDetails = createColumn(
			"shortLeaveDetails", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> informationKiosk =
		createColumn(
			"informationKiosk", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		foreignExchangeFirms = createColumn(
			"foreignExchangeFirms", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String> placesOfInterest =
		createColumn(
			"placesOfInterest", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);
	public final Column<HydrographicNoteForPortTable, String>
		anyOtherInformation = createColumn(
			"anyOtherInformation", String.class, Types.VARCHAR,
			Column.FLAG_DEFAULT);

	private HydrographicNoteForPortTable() {
		super(
			"nho_hydrographic_note_for_port",
			HydrographicNoteForPortTable::new);
	}

}