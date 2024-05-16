/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model.impl;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import com.nho.service.model.IndiaWinsNavarea;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing IndiaWinsNavarea in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class IndiaWinsNavareaCacheModel
	implements CacheModel<IndiaWinsNavarea>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof IndiaWinsNavareaCacheModel)) {
			return false;
		}

		IndiaWinsNavareaCacheModel indiaWinsNavareaCacheModel =
			(IndiaWinsNavareaCacheModel)object;

		if (indiaWinsNavareaId ==
				indiaWinsNavareaCacheModel.indiaWinsNavareaId) {

			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, indiaWinsNavareaId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(51);

		sb.append("{indiaWinsNavareaId=");
		sb.append(indiaWinsNavareaId);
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
		sb.append(", radius=");
		sb.append(radius);
		sb.append(", dateOfCreation=");
		sb.append(dateOfCreation);
		sb.append(", navAreaType=");
		sb.append(navAreaType);
		sb.append(", identifier=");
		sb.append(identifier);
		sb.append(", dtg=");
		sb.append(dtg);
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
		sb.append(", statusOfNavarea=");
		sb.append(statusOfNavarea);
		sb.append(", status=");
		sb.append(status);
		sb.append(", coordinates=");
		sb.append(coordinates);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public IndiaWinsNavarea toEntityModel() {
		IndiaWinsNavareaImpl indiaWinsNavareaImpl = new IndiaWinsNavareaImpl();

		indiaWinsNavareaImpl.setIndiaWinsNavareaId(indiaWinsNavareaId);
		indiaWinsNavareaImpl.setGroupId(groupId);
		indiaWinsNavareaImpl.setCompanyId(companyId);
		indiaWinsNavareaImpl.setUserId(userId);

		if (userName == null) {
			indiaWinsNavareaImpl.setUserName("");
		}
		else {
			indiaWinsNavareaImpl.setUserName(userName);
		}

		if (createDate == Long.MIN_VALUE) {
			indiaWinsNavareaImpl.setCreateDate(null);
		}
		else {
			indiaWinsNavareaImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			indiaWinsNavareaImpl.setModifiedDate(null);
		}
		else {
			indiaWinsNavareaImpl.setModifiedDate(new Date(modifiedDate));
		}

		if (feature == null) {
			indiaWinsNavareaImpl.setFeature("");
		}
		else {
			indiaWinsNavareaImpl.setFeature(feature);
		}

		if (radius == null) {
			indiaWinsNavareaImpl.setRadius("");
		}
		else {
			indiaWinsNavareaImpl.setRadius(radius);
		}

		if (dateOfCreation == Long.MIN_VALUE) {
			indiaWinsNavareaImpl.setDateOfCreation(null);
		}
		else {
			indiaWinsNavareaImpl.setDateOfCreation(new Date(dateOfCreation));
		}

		if (navAreaType == null) {
			indiaWinsNavareaImpl.setNavAreaType("");
		}
		else {
			indiaWinsNavareaImpl.setNavAreaType(navAreaType);
		}

		if (identifier == null) {
			indiaWinsNavareaImpl.setIdentifier("");
		}
		else {
			indiaWinsNavareaImpl.setIdentifier(identifier);
		}

		if (dtg == null) {
			indiaWinsNavareaImpl.setDtg("");
		}
		else {
			indiaWinsNavareaImpl.setDtg(dtg);
		}

		if (generalArea == null) {
			indiaWinsNavareaImpl.setGeneralArea("");
		}
		else {
			indiaWinsNavareaImpl.setGeneralArea(generalArea);
		}

		if (latitude == null) {
			indiaWinsNavareaImpl.setLatitude("");
		}
		else {
			indiaWinsNavareaImpl.setLatitude(latitude);
		}

		if (latitudeMinute == null) {
			indiaWinsNavareaImpl.setLatitudeMinute("");
		}
		else {
			indiaWinsNavareaImpl.setLatitudeMinute(latitudeMinute);
		}

		if (longitude == null) {
			indiaWinsNavareaImpl.setLongitude("");
		}
		else {
			indiaWinsNavareaImpl.setLongitude(longitude);
		}

		if (longitudeMinute == null) {
			indiaWinsNavareaImpl.setLongitudeMinute("");
		}
		else {
			indiaWinsNavareaImpl.setLongitudeMinute(longitudeMinute);
		}

		if (place == null) {
			indiaWinsNavareaImpl.setPlace("");
		}
		else {
			indiaWinsNavareaImpl.setPlace(place);
		}

		if (charts == null) {
			indiaWinsNavareaImpl.setCharts("");
		}
		else {
			indiaWinsNavareaImpl.setCharts(charts);
		}

		if (saveAsNavtex == null) {
			indiaWinsNavareaImpl.setSaveAsNavtex("");
		}
		else {
			indiaWinsNavareaImpl.setSaveAsNavtex(saveAsNavtex);
		}

		if (message == null) {
			indiaWinsNavareaImpl.setMessage("");
		}
		else {
			indiaWinsNavareaImpl.setMessage(message);
		}

		if (statusOfNavarea == null) {
			indiaWinsNavareaImpl.setStatusOfNavarea("");
		}
		else {
			indiaWinsNavareaImpl.setStatusOfNavarea(statusOfNavarea);
		}

		if (status == null) {
			indiaWinsNavareaImpl.setStatus("");
		}
		else {
			indiaWinsNavareaImpl.setStatus(status);
		}

		if (coordinates == null) {
			indiaWinsNavareaImpl.setCoordinates("");
		}
		else {
			indiaWinsNavareaImpl.setCoordinates(coordinates);
		}

		indiaWinsNavareaImpl.resetOriginalValues();

		return indiaWinsNavareaImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		indiaWinsNavareaId = objectInput.readLong();

		groupId = objectInput.readLong();

		companyId = objectInput.readLong();

		userId = objectInput.readLong();
		userName = objectInput.readUTF();
		createDate = objectInput.readLong();
		modifiedDate = objectInput.readLong();
		feature = objectInput.readUTF();
		radius = objectInput.readUTF();
		dateOfCreation = objectInput.readLong();
		navAreaType = objectInput.readUTF();
		identifier = objectInput.readUTF();
		dtg = objectInput.readUTF();
		generalArea = objectInput.readUTF();
		latitude = objectInput.readUTF();
		latitudeMinute = objectInput.readUTF();
		longitude = objectInput.readUTF();
		longitudeMinute = objectInput.readUTF();
		place = objectInput.readUTF();
		charts = objectInput.readUTF();
		saveAsNavtex = objectInput.readUTF();
		message = objectInput.readUTF();
		statusOfNavarea = objectInput.readUTF();
		status = objectInput.readUTF();
		coordinates = objectInput.readUTF();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(indiaWinsNavareaId);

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

		if (radius == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(radius);
		}

		objectOutput.writeLong(dateOfCreation);

		if (navAreaType == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(navAreaType);
		}

		if (identifier == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(identifier);
		}

		if (dtg == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(dtg);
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

		if (statusOfNavarea == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(statusOfNavarea);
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

	public long indiaWinsNavareaId;
	public long groupId;
	public long companyId;
	public long userId;
	public String userName;
	public long createDate;
	public long modifiedDate;
	public String feature;
	public String radius;
	public long dateOfCreation;
	public String navAreaType;
	public String identifier;
	public String dtg;
	public String generalArea;
	public String latitude;
	public String latitudeMinute;
	public String longitude;
	public String longitudeMinute;
	public String place;
	public String charts;
	public String saveAsNavtex;
	public String message;
	public String statusOfNavarea;
	public String status;
	public String coordinates;

}