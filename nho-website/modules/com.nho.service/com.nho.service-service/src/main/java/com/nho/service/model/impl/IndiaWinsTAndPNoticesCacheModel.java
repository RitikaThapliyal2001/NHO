/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model.impl;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import com.nho.service.model.IndiaWinsTAndPNotices;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing IndiaWinsTAndPNotices in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class IndiaWinsTAndPNoticesCacheModel
	implements CacheModel<IndiaWinsTAndPNotices>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof IndiaWinsTAndPNoticesCacheModel)) {
			return false;
		}

		IndiaWinsTAndPNoticesCacheModel indiaWinsTAndPNoticesCacheModel =
			(IndiaWinsTAndPNoticesCacheModel)object;

		if (indiaWinsTAndPNoticesId ==
				indiaWinsTAndPNoticesCacheModel.indiaWinsTAndPNoticesId) {

			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, indiaWinsTAndPNoticesId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(53);

		sb.append("{indiaWinsTAndPNoticesId=");
		sb.append(indiaWinsTAndPNoticesId);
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
		sb.append(", feature=");
		sb.append(feature);
		sb.append(", typeOfTAndPNotice=");
		sb.append(typeOfTAndPNotice);
		sb.append(", dateOfCreation=");
		sb.append(dateOfCreation);
		sb.append(", radius=");
		sb.append(radius);
		sb.append(", source=");
		sb.append(source);
		sb.append(", dtg=");
		sb.append(dtg);
		sb.append(", identifier=");
		sb.append(identifier);
		sb.append(", generalArea=");
		sb.append(generalArea);
		sb.append(", latitude=");
		sb.append(latitude);
		sb.append(", latitudeMinute=");
		sb.append(latitudeMinute);
		sb.append(", longitude=");
		sb.append(longitude);
		sb.append(", longitudeMinute=");
		sb.append(longitudeMinute);
		sb.append(", place=");
		sb.append(place);
		sb.append(", charts=");
		sb.append(charts);
		sb.append(", saveAsNavtex=");
		sb.append(saveAsNavtex);
		sb.append(", message=");
		sb.append(message);
		sb.append(", statusOfTAndPNotice=");
		sb.append(statusOfTAndPNotice);
		sb.append(", status=");
		sb.append(status);
		sb.append(", coordinates=");
		sb.append(coordinates);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public IndiaWinsTAndPNotices toEntityModel() {
		IndiaWinsTAndPNoticesImpl indiaWinsTAndPNoticesImpl =
			new IndiaWinsTAndPNoticesImpl();

		indiaWinsTAndPNoticesImpl.setIndiaWinsTAndPNoticesId(
			indiaWinsTAndPNoticesId);
		indiaWinsTAndPNoticesImpl.setGroupId(groupId);
		indiaWinsTAndPNoticesImpl.setCompanyId(companyId);
		indiaWinsTAndPNoticesImpl.setUserId(userId);

		if (userName == null) {
			indiaWinsTAndPNoticesImpl.setUserName("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setUserName(userName);
		}

		if (createDate == Long.MIN_VALUE) {
			indiaWinsTAndPNoticesImpl.setCreateDate(null);
		}
		else {
			indiaWinsTAndPNoticesImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			indiaWinsTAndPNoticesImpl.setModifiedDate(null);
		}
		else {
			indiaWinsTAndPNoticesImpl.setModifiedDate(new Date(modifiedDate));
		}

		if (feature == null) {
			indiaWinsTAndPNoticesImpl.setFeature("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setFeature(feature);
		}

		if (typeOfTAndPNotice == null) {
			indiaWinsTAndPNoticesImpl.setTypeOfTAndPNotice("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setTypeOfTAndPNotice(typeOfTAndPNotice);
		}

		if (dateOfCreation == Long.MIN_VALUE) {
			indiaWinsTAndPNoticesImpl.setDateOfCreation(null);
		}
		else {
			indiaWinsTAndPNoticesImpl.setDateOfCreation(
				new Date(dateOfCreation));
		}

		if (radius == null) {
			indiaWinsTAndPNoticesImpl.setRadius("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setRadius(radius);
		}

		if (source == null) {
			indiaWinsTAndPNoticesImpl.setSource("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setSource(source);
		}

		if (dtg == null) {
			indiaWinsTAndPNoticesImpl.setDtg("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setDtg(dtg);
		}

		if (identifier == null) {
			indiaWinsTAndPNoticesImpl.setIdentifier("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setIdentifier(identifier);
		}

		if (generalArea == null) {
			indiaWinsTAndPNoticesImpl.setGeneralArea("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setGeneralArea(generalArea);
		}

		if (latitude == null) {
			indiaWinsTAndPNoticesImpl.setLatitude("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setLatitude(latitude);
		}

		if (latitudeMinute == null) {
			indiaWinsTAndPNoticesImpl.setLatitudeMinute("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setLatitudeMinute(latitudeMinute);
		}

		if (longitude == null) {
			indiaWinsTAndPNoticesImpl.setLongitude("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setLongitude(longitude);
		}

		if (longitudeMinute == null) {
			indiaWinsTAndPNoticesImpl.setLongitudeMinute("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setLongitudeMinute(longitudeMinute);
		}

		if (place == null) {
			indiaWinsTAndPNoticesImpl.setPlace("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setPlace(place);
		}

		if (charts == null) {
			indiaWinsTAndPNoticesImpl.setCharts("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setCharts(charts);
		}

		if (saveAsNavtex == null) {
			indiaWinsTAndPNoticesImpl.setSaveAsNavtex("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setSaveAsNavtex(saveAsNavtex);
		}

		if (message == null) {
			indiaWinsTAndPNoticesImpl.setMessage("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setMessage(message);
		}

		if (statusOfTAndPNotice == null) {
			indiaWinsTAndPNoticesImpl.setStatusOfTAndPNotice("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setStatusOfTAndPNotice(
				statusOfTAndPNotice);
		}

		if (status == null) {
			indiaWinsTAndPNoticesImpl.setStatus("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setStatus(status);
		}

		if (coordinates == null) {
			indiaWinsTAndPNoticesImpl.setCoordinates("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setCoordinates(coordinates);
		}

		indiaWinsTAndPNoticesImpl.resetOriginalValues();

		return indiaWinsTAndPNoticesImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		indiaWinsTAndPNoticesId = objectInput.readLong();

		groupId = objectInput.readLong();

		companyId = objectInput.readLong();

		userId = objectInput.readLong();
		userName = objectInput.readUTF();
		createDate = objectInput.readLong();
		modifiedDate = objectInput.readLong();
		feature = objectInput.readUTF();
		typeOfTAndPNotice = objectInput.readUTF();
		dateOfCreation = objectInput.readLong();
		radius = objectInput.readUTF();
		source = objectInput.readUTF();
		dtg = objectInput.readUTF();
		identifier = objectInput.readUTF();
		generalArea = objectInput.readUTF();
		latitude = objectInput.readUTF();
		latitudeMinute = objectInput.readUTF();
		longitude = objectInput.readUTF();
		longitudeMinute = objectInput.readUTF();
		place = objectInput.readUTF();
		charts = objectInput.readUTF();
		saveAsNavtex = objectInput.readUTF();
		message = objectInput.readUTF();
		statusOfTAndPNotice = objectInput.readUTF();
		status = objectInput.readUTF();
		coordinates = objectInput.readUTF();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(indiaWinsTAndPNoticesId);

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

		if (feature == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(feature);
		}

		if (typeOfTAndPNotice == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(typeOfTAndPNotice);
		}

		objectOutput.writeLong(dateOfCreation);

		if (radius == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(radius);
		}

		if (source == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(source);
		}

		if (dtg == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(dtg);
		}

		if (identifier == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(identifier);
		}

		if (generalArea == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(generalArea);
		}

		if (latitude == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(latitude);
		}

		if (latitudeMinute == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(latitudeMinute);
		}

		if (longitude == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(longitude);
		}

		if (longitudeMinute == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(longitudeMinute);
		}

		if (place == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(place);
		}

		if (charts == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(charts);
		}

		if (saveAsNavtex == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(saveAsNavtex);
		}

		if (message == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(message);
		}

		if (statusOfTAndPNotice == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(statusOfTAndPNotice);
		}

		if (status == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(status);
		}

		if (coordinates == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(coordinates);
		}
	}

	public long indiaWinsTAndPNoticesId;
	public long groupId;
	public long companyId;
	public long userId;
	public String userName;
	public long createDate;
	public long modifiedDate;
	public String feature;
	public String typeOfTAndPNotice;
	public long dateOfCreation;
	public String radius;
	public String source;
	public String dtg;
	public String identifier;
	public String generalArea;
	public String latitude;
	public String latitudeMinute;
	public String longitude;
	public String longitudeMinute;
	public String place;
	public String charts;
	public String saveAsNavtex;
	public String message;
	public String statusOfTAndPNotice;
	public String status;
	public String coordinates;

}