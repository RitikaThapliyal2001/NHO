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
		StringBundler sb = new StringBundler(41);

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
		sb.append(", type=");
		sb.append(type);
		sb.append(", radius=");
		sb.append(radius);
		sb.append(", date=");
		sb.append(date);
		sb.append(", BChar=");
		sb.append(BChar);
		sb.append(", identifier=");
		sb.append(identifier);
		sb.append(", station=");
		sb.append(station);
		sb.append(", latitude=");
		sb.append(latitude);
		sb.append(", longitude=");
		sb.append(longitude);
		sb.append(", place=");
		sb.append(place);
		sb.append(", charts=");
		sb.append(charts);
		sb.append(", message=");
		sb.append(message);
		sb.append(", status=");
		sb.append(status);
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

		if (type == null) {
			indiaWinsNavtexImpl.setType("");
		}
		else {
			indiaWinsNavtexImpl.setType(type);
		}

		if (radius == null) {
			indiaWinsNavtexImpl.setRadius("");
		}
		else {
			indiaWinsNavtexImpl.setRadius(radius);
		}

		if (date == Long.MIN_VALUE) {
			indiaWinsNavtexImpl.setDate(null);
		}
		else {
			indiaWinsNavtexImpl.setDate(new Date(date));
		}

		if (BChar == null) {
			indiaWinsNavtexImpl.setBChar("");
		}
		else {
			indiaWinsNavtexImpl.setBChar(BChar);
		}

		if (identifier == null) {
			indiaWinsNavtexImpl.setIdentifier("");
		}
		else {
			indiaWinsNavtexImpl.setIdentifier(identifier);
		}

		if (station == null) {
			indiaWinsNavtexImpl.setStation("");
		}
		else {
			indiaWinsNavtexImpl.setStation(station);
		}

		if (latitude == null) {
			indiaWinsNavtexImpl.setLatitude("");
		}
		else {
			indiaWinsNavtexImpl.setLatitude(latitude);
		}

		if (longitude == null) {
			indiaWinsNavtexImpl.setLongitude("");
		}
		else {
			indiaWinsNavtexImpl.setLongitude(longitude);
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

		if (message == null) {
			indiaWinsNavtexImpl.setMessage("");
		}
		else {
			indiaWinsNavtexImpl.setMessage(message);
		}

		if (status == null) {
			indiaWinsNavtexImpl.setStatus("");
		}
		else {
			indiaWinsNavtexImpl.setStatus(status);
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
		type = objectInput.readUTF();
		radius = objectInput.readUTF();
		date = objectInput.readLong();
		BChar = objectInput.readUTF();
		identifier = objectInput.readUTF();
		station = objectInput.readUTF();
		latitude = objectInput.readUTF();
		longitude = objectInput.readUTF();
		place = objectInput.readUTF();
		charts = objectInput.readUTF();
		message = objectInput.readUTF();
		status = objectInput.readUTF();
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

		if (type == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(type);
		}

		if (radius == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(radius);
		}

		objectOutput.writeLong(date);

		if (BChar == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(BChar);
		}

		if (identifier == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(identifier);
		}

		if (station == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(station);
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

		if (message == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(message);
		}

		if (status == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(status);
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
	public String type;
	public String radius;
	public long date;
	public String BChar;
	public String identifier;
	public String station;
	public String latitude;
	public String longitude;
	public String place;
	public String charts;
	public String message;
	public String status;

}