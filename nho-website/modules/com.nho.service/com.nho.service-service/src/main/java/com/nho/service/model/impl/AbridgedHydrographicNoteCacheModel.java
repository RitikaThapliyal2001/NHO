/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model.impl;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import com.nho.service.model.AbridgedHydrographicNote;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing AbridgedHydrographicNote in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class AbridgedHydrographicNoteCacheModel
	implements CacheModel<AbridgedHydrographicNote>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof AbridgedHydrographicNoteCacheModel)) {
			return false;
		}

		AbridgedHydrographicNoteCacheModel abridgedHydrographicNoteCacheModel =
			(AbridgedHydrographicNoteCacheModel)object;

		if (abridgedHydrographicNoteId ==
				abridgedHydrographicNoteCacheModel.abridgedHydrographicNoteId) {

			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, abridgedHydrographicNoteId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(43);

		sb.append("{abridgedHydrographicNoteId=");
		sb.append(abridgedHydrographicNoteId);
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
		sb.append(", generalLocality=");
		sb.append(generalLocality);
		sb.append(", chartAffected=");
		sb.append(chartAffected);
		sb.append(", editionNumber=");
		sb.append(editionNumber);
		sb.append(", EncAffected=");
		sb.append(EncAffected);
		sb.append(", latestUpdateHeld=");
		sb.append(latestUpdateHeld);
		sb.append(", dateTimeOfObservation=");
		sb.append(dateTimeOfObservation);
		sb.append(", detailsOfChanges=");
		sb.append(detailsOfChanges);
		sb.append(", positionOfDangerLatitude=");
		sb.append(positionOfDangerLatitude);
		sb.append(", positionOfDangerLongitude=");
		sb.append(positionOfDangerLongitude);
		sb.append(", datum=");
		sb.append(datum);
		sb.append(", nameAndAddress=");
		sb.append(nameAndAddress);
		sb.append(", faxNum=");
		sb.append(faxNum);
		sb.append(", email=");
		sb.append(email);
		sb.append(", phoneNumber=");
		sb.append(phoneNumber);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public AbridgedHydrographicNote toEntityModel() {
		AbridgedHydrographicNoteImpl abridgedHydrographicNoteImpl =
			new AbridgedHydrographicNoteImpl();

		abridgedHydrographicNoteImpl.setAbridgedHydrographicNoteId(
			abridgedHydrographicNoteId);
		abridgedHydrographicNoteImpl.setGroupId(groupId);
		abridgedHydrographicNoteImpl.setCompanyId(companyId);
		abridgedHydrographicNoteImpl.setUserId(userId);

		if (userName == null) {
			abridgedHydrographicNoteImpl.setUserName("");
		}
		else {
			abridgedHydrographicNoteImpl.setUserName(userName);
		}

		if (createDate == Long.MIN_VALUE) {
			abridgedHydrographicNoteImpl.setCreateDate(null);
		}
		else {
			abridgedHydrographicNoteImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			abridgedHydrographicNoteImpl.setModifiedDate(null);
		}
		else {
			abridgedHydrographicNoteImpl.setModifiedDate(
				new Date(modifiedDate));
		}

		if (generalLocality == null) {
			abridgedHydrographicNoteImpl.setGeneralLocality("");
		}
		else {
			abridgedHydrographicNoteImpl.setGeneralLocality(generalLocality);
		}

		if (chartAffected == null) {
			abridgedHydrographicNoteImpl.setChartAffected("");
		}
		else {
			abridgedHydrographicNoteImpl.setChartAffected(chartAffected);
		}

		if (editionNumber == null) {
			abridgedHydrographicNoteImpl.setEditionNumber("");
		}
		else {
			abridgedHydrographicNoteImpl.setEditionNumber(editionNumber);
		}

		if (EncAffected == null) {
			abridgedHydrographicNoteImpl.setEncAffected("");
		}
		else {
			abridgedHydrographicNoteImpl.setEncAffected(EncAffected);
		}

		if (latestUpdateHeld == null) {
			abridgedHydrographicNoteImpl.setLatestUpdateHeld("");
		}
		else {
			abridgedHydrographicNoteImpl.setLatestUpdateHeld(latestUpdateHeld);
		}

		if (dateTimeOfObservation == null) {
			abridgedHydrographicNoteImpl.setDateTimeOfObservation("");
		}
		else {
			abridgedHydrographicNoteImpl.setDateTimeOfObservation(
				dateTimeOfObservation);
		}

		if (detailsOfChanges == null) {
			abridgedHydrographicNoteImpl.setDetailsOfChanges("");
		}
		else {
			abridgedHydrographicNoteImpl.setDetailsOfChanges(detailsOfChanges);
		}

		if (positionOfDangerLatitude == null) {
			abridgedHydrographicNoteImpl.setPositionOfDangerLatitude("");
		}
		else {
			abridgedHydrographicNoteImpl.setPositionOfDangerLatitude(
				positionOfDangerLatitude);
		}

		if (positionOfDangerLongitude == null) {
			abridgedHydrographicNoteImpl.setPositionOfDangerLongitude("");
		}
		else {
			abridgedHydrographicNoteImpl.setPositionOfDangerLongitude(
				positionOfDangerLongitude);
		}

		if (datum == null) {
			abridgedHydrographicNoteImpl.setDatum("");
		}
		else {
			abridgedHydrographicNoteImpl.setDatum(datum);
		}

		if (nameAndAddress == null) {
			abridgedHydrographicNoteImpl.setNameAndAddress("");
		}
		else {
			abridgedHydrographicNoteImpl.setNameAndAddress(nameAndAddress);
		}

		if (faxNum == null) {
			abridgedHydrographicNoteImpl.setFaxNum("");
		}
		else {
			abridgedHydrographicNoteImpl.setFaxNum(faxNum);
		}

		if (email == null) {
			abridgedHydrographicNoteImpl.setEmail("");
		}
		else {
			abridgedHydrographicNoteImpl.setEmail(email);
		}

		if (phoneNumber == null) {
			abridgedHydrographicNoteImpl.setPhoneNumber("");
		}
		else {
			abridgedHydrographicNoteImpl.setPhoneNumber(phoneNumber);
		}

		abridgedHydrographicNoteImpl.resetOriginalValues();

		return abridgedHydrographicNoteImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		abridgedHydrographicNoteId = objectInput.readLong();

		groupId = objectInput.readLong();

		companyId = objectInput.readLong();

		userId = objectInput.readLong();
		userName = objectInput.readUTF();
		createDate = objectInput.readLong();
		modifiedDate = objectInput.readLong();
		generalLocality = objectInput.readUTF();
		chartAffected = objectInput.readUTF();
		editionNumber = objectInput.readUTF();
		EncAffected = objectInput.readUTF();
		latestUpdateHeld = objectInput.readUTF();
		dateTimeOfObservation = objectInput.readUTF();
		detailsOfChanges = objectInput.readUTF();
		positionOfDangerLatitude = objectInput.readUTF();
		positionOfDangerLongitude = objectInput.readUTF();
		datum = objectInput.readUTF();
		nameAndAddress = objectInput.readUTF();
		faxNum = objectInput.readUTF();
		email = objectInput.readUTF();
		phoneNumber = objectInput.readUTF();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(abridgedHydrographicNoteId);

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

		if (generalLocality == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(generalLocality);
		}

		if (chartAffected == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(chartAffected);
		}

		if (editionNumber == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(editionNumber);
		}

		if (EncAffected == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(EncAffected);
		}

		if (latestUpdateHeld == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(latestUpdateHeld);
		}

		if (dateTimeOfObservation == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(dateTimeOfObservation);
		}

		if (detailsOfChanges == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(detailsOfChanges);
		}

		if (positionOfDangerLatitude == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(positionOfDangerLatitude);
		}

		if (positionOfDangerLongitude == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(positionOfDangerLongitude);
		}

		if (datum == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(datum);
		}

		if (nameAndAddress == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(nameAndAddress);
		}

		if (faxNum == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(faxNum);
		}

		if (email == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(email);
		}

		if (phoneNumber == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(phoneNumber);
		}
	}

	public long abridgedHydrographicNoteId;
	public long groupId;
	public long companyId;
	public long userId;
	public String userName;
	public long createDate;
	public long modifiedDate;
	public String generalLocality;
	public String chartAffected;
	public String editionNumber;
	public String EncAffected;
	public String latestUpdateHeld;
	public String dateTimeOfObservation;
	public String detailsOfChanges;
	public String positionOfDangerLatitude;
	public String positionOfDangerLongitude;
	public String datum;
	public String nameAndAddress;
	public String faxNum;
	public String email;
	public String phoneNumber;

}