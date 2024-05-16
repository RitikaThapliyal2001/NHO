/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model.impl;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import com.nho.service.model.IndiaWinsNavtex;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing IndiaWinsNavtex in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class IndiaWinsNavtexCacheModel
	implements CacheModel<IndiaWinsNavtex>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof IndiaWinsNavtexCacheModel)) {
			return false;
		}

		IndiaWinsNavtexCacheModel indiaWinsNavtexCacheModel =
			(IndiaWinsNavtexCacheModel)object;

		if (indiaWinsNavtexId == indiaWinsNavtexCacheModel.indiaWinsNavtexId) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, indiaWinsNavtexId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(51);

		sb.append("{indiaWinsNavtexId=");
		sb.append(indiaWinsNavtexId);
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
		sb.append(", typeOfNavTex=");
		sb.append(typeOfNavTex);
		sb.append(", dateOfCreation=");
		sb.append(dateOfCreation);
		sb.append(", radius=");
		sb.append(radius);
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
		sb.append(", statusofNavtex=");
		sb.append(statusofNavtex);
		sb.append(", status=");
		sb.append(status);
		sb.append(", coordinates=");
		sb.append(coordinates);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public IndiaWinsNavtex toEntityModel() {
		IndiaWinsNavtexImpl indiaWinsNavtexImpl = new IndiaWinsNavtexImpl();

		indiaWinsNavtexImpl.setIndiaWinsNavtexId(indiaWinsNavtexId);
		indiaWinsNavtexImpl.setGroupId(groupId);
		indiaWinsNavtexImpl.setCompanyId(companyId);
		indiaWinsNavtexImpl.setUserId(userId);

		if (userName == null) {
			indiaWinsNavtexImpl.setUserName("");
		}
		else {
			indiaWinsNavtexImpl.setUserName(userName);
		}

		if (createDate == Long.MIN_VALUE) {
			indiaWinsNavtexImpl.setCreateDate(null);
		}
		else {
			indiaWinsNavtexImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			indiaWinsNavtexImpl.setModifiedDate(null);
		}
		else {
			indiaWinsNavtexImpl.setModifiedDate(new Date(modifiedDate));
		}

		if (feature == null) {
			indiaWinsNavtexImpl.setFeature("");
		}
		else {
			indiaWinsNavtexImpl.setFeature(feature);
		}

		if (typeOfNavTex == null) {
			indiaWinsNavtexImpl.setTypeOfNavTex("");
		}
		else {
			indiaWinsNavtexImpl.setTypeOfNavTex(typeOfNavTex);
		}

		if (dateOfCreation == Long.MIN_VALUE) {
			indiaWinsNavtexImpl.setDateOfCreation(null);
		}
		else {
			indiaWinsNavtexImpl.setDateOfCreation(new Date(dateOfCreation));
		}

		if (radius == null) {
			indiaWinsNavtexImpl.setRadius("");
		}
		else {
			indiaWinsNavtexImpl.setRadius(radius);
		}

		if (dtg == null) {
			indiaWinsNavtexImpl.setDtg("");
		}
		else {
			indiaWinsNavtexImpl.setDtg(dtg);
		}

		if (identifier == null) {
			indiaWinsNavtexImpl.setIdentifier("");
		}
		else {
			indiaWinsNavtexImpl.setIdentifier(identifier);
		}

		if (generalArea == null) {
			indiaWinsNavtexImpl.setGeneralArea("");
		}
		else {
			indiaWinsNavtexImpl.setGeneralArea(generalArea);
		}

		if (latitude == null) {
			indiaWinsNavtexImpl.setLatitude("");
		}
		else {
			indiaWinsNavtexImpl.setLatitude(latitude);
		}

		if (latitudeMinute == null) {
			indiaWinsNavtexImpl.setLatitudeMinute("");
		}
		else {
			indiaWinsNavtexImpl.setLatitudeMinute(latitudeMinute);
		}

		if (longitude == null) {
			indiaWinsNavtexImpl.setLongitude("");
		}
		else {
			indiaWinsNavtexImpl.setLongitude(longitude);
		}

		if (longitudeMinute == null) {
			indiaWinsNavtexImpl.setLongitudeMinute("");
		}
		else {
			indiaWinsNavtexImpl.setLongitudeMinute(longitudeMinute);
		}

		if (place == null) {
			indiaWinsNavtexImpl.setPlace("");
		}
		else {
			indiaWinsNavtexImpl.setPlace(place);
		}

		if (charts == null) {
			indiaWinsNavtexImpl.setCharts("");
		}
		else {
			indiaWinsNavtexImpl.setCharts(charts);
		}

		if (saveAsNavtex == null) {
			indiaWinsNavtexImpl.setSaveAsNavtex("");
		}
		else {
			indiaWinsNavtexImpl.setSaveAsNavtex(saveAsNavtex);
		}

		if (message == null) {
			indiaWinsNavtexImpl.setMessage("");
		}
		else {
			indiaWinsNavtexImpl.setMessage(message);
		}

		if (statusofNavtex == null) {
			indiaWinsNavtexImpl.setStatusofNavtex("");
		}
		else {
			indiaWinsNavtexImpl.setStatusofNavtex(statusofNavtex);
		}

		if (status == null) {
			indiaWinsNavtexImpl.setStatus("");
		}
		else {
			indiaWinsNavtexImpl.setStatus(status);
		}

		if (coordinates == null) {
			indiaWinsNavtexImpl.setCoordinates("");
		}
		else {
			indiaWinsNavtexImpl.setCoordinates(coordinates);
		}

		indiaWinsNavtexImpl.resetOriginalValues();

		return indiaWinsNavtexImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		indiaWinsNavtexId = objectInput.readLong();

		groupId = objectInput.readLong();

		companyId = objectInput.readLong();

		userId = objectInput.readLong();
		userName = objectInput.readUTF();
		createDate = objectInput.readLong();
		modifiedDate = objectInput.readLong();
		feature = objectInput.readUTF();
		typeOfNavTex = objectInput.readUTF();
		dateOfCreation = objectInput.readLong();
		radius = objectInput.readUTF();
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
		statusofNavtex = objectInput.readUTF();
		status = objectInput.readUTF();
		coordinates = objectInput.readUTF();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(indiaWinsNavtexId);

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

		if (typeOfNavTex == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(typeOfNavTex);
		}

		objectOutput.writeLong(dateOfCreation);

		if (radius == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(radius);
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

		if (statusofNavtex == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(statusofNavtex);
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

	public long indiaWinsNavtexId;
	public long groupId;
	public long companyId;
	public long userId;
	public String userName;
	public long createDate;
	public long modifiedDate;
	public String feature;
	public String typeOfNavTex;
	public long dateOfCreation;
	public String radius;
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
	public String statusofNavtex;
	public String status;
	public String coordinates;

}