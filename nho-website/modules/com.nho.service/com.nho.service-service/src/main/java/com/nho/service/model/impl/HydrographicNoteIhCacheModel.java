/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model.impl;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import com.nho.service.model.HydrographicNoteIh;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing HydrographicNoteIh in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class HydrographicNoteIhCacheModel
	implements CacheModel<HydrographicNoteIh>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof HydrographicNoteIhCacheModel)) {
			return false;
		}

		HydrographicNoteIhCacheModel hydrographicNoteIhCacheModel =
			(HydrographicNoteIhCacheModel)object;

		if (hydrographicNoteIhId ==
				hydrographicNoteIhCacheModel.hydrographicNoteIhId) {

			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, hydrographicNoteIhId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(59);

		sb.append("{hydrographicNoteIhId=");
		sb.append(hydrographicNoteIhId);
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
		sb.append(", refNumber=");
		sb.append(refNumber);
		sb.append(", nameOfShip=");
		sb.append(nameOfShip);
		sb.append(", address=");
		sb.append(address);
		sb.append(", telFaxEmailAddress=");
		sb.append(telFaxEmailAddress);
		sb.append(", observationDataAndTime=");
		sb.append(observationDataAndTime);
		sb.append(", objectOfChangesObserved=");
		sb.append(objectOfChangesObserved);
		sb.append(", geographicalPositionLatitude=");
		sb.append(geographicalPositionLatitude);
		sb.append(", geographicalPositionLongitude=");
		sb.append(geographicalPositionLongitude);
		sb.append(", positionMethod=");
		sb.append(positionMethod);
		sb.append(", datumUsed=");
		sb.append(datumUsed);
		sb.append(", chartsAffected=");
		sb.append(chartsAffected);
		sb.append(", encsAffected=");
		sb.append(encsAffected);
		sb.append(", latestEditionOfIndian=");
		sb.append(latestEditionOfIndian);
		sb.append(", tracingPlotPhotograph=");
		sb.append(tracingPlotPhotograph);
		sb.append(", latestUpdateDiskHeld=");
		sb.append(latestUpdateDiskHeld);
		sb.append(", publicationAffectedEdition=");
		sb.append(publicationAffectedEdition);
		sb.append(", pageNum=");
		sb.append(pageNum);
		sb.append(", publicationAffected=");
		sb.append(publicationAffected);
		sb.append(", detailsOfDocuments=");
		sb.append(detailsOfDocuments);
		sb.append(", details=");
		sb.append(details);
		sb.append(", limitationsReporting=");
		sb.append(limitationsReporting);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public HydrographicNoteIh toEntityModel() {
		HydrographicNoteIhImpl hydrographicNoteIhImpl =
			new HydrographicNoteIhImpl();

		hydrographicNoteIhImpl.setHydrographicNoteIhId(hydrographicNoteIhId);
		hydrographicNoteIhImpl.setGroupId(groupId);
		hydrographicNoteIhImpl.setCompanyId(companyId);
		hydrographicNoteIhImpl.setUserId(userId);

		if (userName == null) {
			hydrographicNoteIhImpl.setUserName("");
		}
		else {
			hydrographicNoteIhImpl.setUserName(userName);
		}

		if (createDate == Long.MIN_VALUE) {
			hydrographicNoteIhImpl.setCreateDate(null);
		}
		else {
			hydrographicNoteIhImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			hydrographicNoteIhImpl.setModifiedDate(null);
		}
		else {
			hydrographicNoteIhImpl.setModifiedDate(new Date(modifiedDate));
		}

		if (date == null) {
			hydrographicNoteIhImpl.setDate("");
		}
		else {
			hydrographicNoteIhImpl.setDate(date);
		}

		if (refNumber == null) {
			hydrographicNoteIhImpl.setRefNumber("");
		}
		else {
			hydrographicNoteIhImpl.setRefNumber(refNumber);
		}

		if (nameOfShip == null) {
			hydrographicNoteIhImpl.setNameOfShip("");
		}
		else {
			hydrographicNoteIhImpl.setNameOfShip(nameOfShip);
		}

		if (address == null) {
			hydrographicNoteIhImpl.setAddress("");
		}
		else {
			hydrographicNoteIhImpl.setAddress(address);
		}

		if (telFaxEmailAddress == null) {
			hydrographicNoteIhImpl.setTelFaxEmailAddress("");
		}
		else {
			hydrographicNoteIhImpl.setTelFaxEmailAddress(telFaxEmailAddress);
		}

		if (observationDataAndTime == null) {
			hydrographicNoteIhImpl.setObservationDataAndTime("");
		}
		else {
			hydrographicNoteIhImpl.setObservationDataAndTime(
				observationDataAndTime);
		}

		if (objectOfChangesObserved == null) {
			hydrographicNoteIhImpl.setObjectOfChangesObserved("");
		}
		else {
			hydrographicNoteIhImpl.setObjectOfChangesObserved(
				objectOfChangesObserved);
		}

		if (geographicalPositionLatitude == null) {
			hydrographicNoteIhImpl.setGeographicalPositionLatitude("");
		}
		else {
			hydrographicNoteIhImpl.setGeographicalPositionLatitude(
				geographicalPositionLatitude);
		}

		if (geographicalPositionLongitude == null) {
			hydrographicNoteIhImpl.setGeographicalPositionLongitude("");
		}
		else {
			hydrographicNoteIhImpl.setGeographicalPositionLongitude(
				geographicalPositionLongitude);
		}

		if (positionMethod == null) {
			hydrographicNoteIhImpl.setPositionMethod("");
		}
		else {
			hydrographicNoteIhImpl.setPositionMethod(positionMethod);
		}

		if (datumUsed == null) {
			hydrographicNoteIhImpl.setDatumUsed("");
		}
		else {
			hydrographicNoteIhImpl.setDatumUsed(datumUsed);
		}

		if (chartsAffected == null) {
			hydrographicNoteIhImpl.setChartsAffected("");
		}
		else {
			hydrographicNoteIhImpl.setChartsAffected(chartsAffected);
		}

		if (encsAffected == null) {
			hydrographicNoteIhImpl.setEncsAffected("");
		}
		else {
			hydrographicNoteIhImpl.setEncsAffected(encsAffected);
		}

		if (latestEditionOfIndian == null) {
			hydrographicNoteIhImpl.setLatestEditionOfIndian("");
		}
		else {
			hydrographicNoteIhImpl.setLatestEditionOfIndian(
				latestEditionOfIndian);
		}

		if (tracingPlotPhotograph == null) {
			hydrographicNoteIhImpl.setTracingPlotPhotograph("");
		}
		else {
			hydrographicNoteIhImpl.setTracingPlotPhotograph(
				tracingPlotPhotograph);
		}

		if (latestUpdateDiskHeld == null) {
			hydrographicNoteIhImpl.setLatestUpdateDiskHeld("");
		}
		else {
			hydrographicNoteIhImpl.setLatestUpdateDiskHeld(
				latestUpdateDiskHeld);
		}

		if (publicationAffectedEdition == null) {
			hydrographicNoteIhImpl.setPublicationAffectedEdition("");
		}
		else {
			hydrographicNoteIhImpl.setPublicationAffectedEdition(
				publicationAffectedEdition);
		}

		if (pageNum == null) {
			hydrographicNoteIhImpl.setPageNum("");
		}
		else {
			hydrographicNoteIhImpl.setPageNum(pageNum);
		}

		if (publicationAffected == null) {
			hydrographicNoteIhImpl.setPublicationAffected("");
		}
		else {
			hydrographicNoteIhImpl.setPublicationAffected(publicationAffected);
		}

		if (detailsOfDocuments == null) {
			hydrographicNoteIhImpl.setDetailsOfDocuments("");
		}
		else {
			hydrographicNoteIhImpl.setDetailsOfDocuments(detailsOfDocuments);
		}

		if (details == null) {
			hydrographicNoteIhImpl.setDetails("");
		}
		else {
			hydrographicNoteIhImpl.setDetails(details);
		}

		if (limitationsReporting == null) {
			hydrographicNoteIhImpl.setLimitationsReporting("");
		}
		else {
			hydrographicNoteIhImpl.setLimitationsReporting(
				limitationsReporting);
		}

		hydrographicNoteIhImpl.resetOriginalValues();

		return hydrographicNoteIhImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		hydrographicNoteIhId = objectInput.readLong();

		groupId = objectInput.readLong();

		companyId = objectInput.readLong();

		userId = objectInput.readLong();
		userName = objectInput.readUTF();
		createDate = objectInput.readLong();
		modifiedDate = objectInput.readLong();
		date = objectInput.readUTF();
		refNumber = objectInput.readUTF();
		nameOfShip = objectInput.readUTF();
		address = objectInput.readUTF();
		telFaxEmailAddress = objectInput.readUTF();
		observationDataAndTime = objectInput.readUTF();
		objectOfChangesObserved = objectInput.readUTF();
		geographicalPositionLatitude = objectInput.readUTF();
		geographicalPositionLongitude = objectInput.readUTF();
		positionMethod = objectInput.readUTF();
		datumUsed = objectInput.readUTF();
		chartsAffected = objectInput.readUTF();
		encsAffected = objectInput.readUTF();
		latestEditionOfIndian = objectInput.readUTF();
		tracingPlotPhotograph = objectInput.readUTF();
		latestUpdateDiskHeld = objectInput.readUTF();
		publicationAffectedEdition = objectInput.readUTF();
		pageNum = objectInput.readUTF();
		publicationAffected = objectInput.readUTF();
		detailsOfDocuments = objectInput.readUTF();
		details = objectInput.readUTF();
		limitationsReporting = objectInput.readUTF();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(hydrographicNoteIhId);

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

		if (refNumber == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(refNumber);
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

		if (telFaxEmailAddress == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(telFaxEmailAddress);
		}

		if (observationDataAndTime == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(observationDataAndTime);
		}

		if (objectOfChangesObserved == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(objectOfChangesObserved);
		}

		if (geographicalPositionLatitude == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(geographicalPositionLatitude);
		}

		if (geographicalPositionLongitude == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(geographicalPositionLongitude);
		}

		if (positionMethod == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(positionMethod);
		}

		if (datumUsed == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(datumUsed);
		}

		if (chartsAffected == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(chartsAffected);
		}

		if (encsAffected == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encsAffected);
		}

		if (latestEditionOfIndian == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(latestEditionOfIndian);
		}

		if (tracingPlotPhotograph == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(tracingPlotPhotograph);
		}

		if (latestUpdateDiskHeld == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(latestUpdateDiskHeld);
		}

		if (publicationAffectedEdition == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(publicationAffectedEdition);
		}

		if (pageNum == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(pageNum);
		}

		if (publicationAffected == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(publicationAffected);
		}

		if (detailsOfDocuments == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(detailsOfDocuments);
		}

		if (details == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(details);
		}

		if (limitationsReporting == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(limitationsReporting);
		}
	}

	public long hydrographicNoteIhId;
	public long groupId;
	public long companyId;
	public long userId;
	public String userName;
	public long createDate;
	public long modifiedDate;
	public String date;
	public String refNumber;
	public String nameOfShip;
	public String address;
	public String telFaxEmailAddress;
	public String observationDataAndTime;
	public String objectOfChangesObserved;
	public String geographicalPositionLatitude;
	public String geographicalPositionLongitude;
	public String positionMethod;
	public String datumUsed;
	public String chartsAffected;
	public String encsAffected;
	public String latestEditionOfIndian;
	public String tracingPlotPhotograph;
	public String latestUpdateDiskHeld;
	public String publicationAffectedEdition;
	public String pageNum;
	public String publicationAffected;
	public String detailsOfDocuments;
	public String details;
	public String limitationsReporting;

}