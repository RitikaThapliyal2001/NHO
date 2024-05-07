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
		StringBundler sb = new StringBundler(39);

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
		sb.append(", date=");
		sb.append(date);
		sb.append(", radius=");
		sb.append(radius);
		sb.append(", source=");
		sb.append(source);
		sb.append(", identifier=");
		sb.append(identifier);
		sb.append(", latitude=");
		sb.append(latitude);
		sb.append(", longitude=");
		sb.append(longitude);
		sb.append(", place=");
		sb.append(place);
		sb.append(", charts=");
		sb.append(charts);
		sb.append(", notice=");
		sb.append(notice);
		sb.append(", message=");
		sb.append(message);
		sb.append(", status=");
		sb.append(status);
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

		if (date == Long.MIN_VALUE) {
			indiaWinsTAndPNoticesImpl.setDate(null);
		}
		else {
			indiaWinsTAndPNoticesImpl.setDate(new Date(date));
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

		if (identifier == null) {
			indiaWinsTAndPNoticesImpl.setIdentifier("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setIdentifier(identifier);
		}

		if (latitude == null) {
			indiaWinsTAndPNoticesImpl.setLatitude("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setLatitude(latitude);
		}

		if (longitude == null) {
			indiaWinsTAndPNoticesImpl.setLongitude("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setLongitude(longitude);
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

		if (notice == null) {
			indiaWinsTAndPNoticesImpl.setNotice("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setNotice(notice);
		}

		if (message == null) {
			indiaWinsTAndPNoticesImpl.setMessage("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setMessage(message);
		}

		if (status == null) {
			indiaWinsTAndPNoticesImpl.setStatus("");
		}
		else {
			indiaWinsTAndPNoticesImpl.setStatus(status);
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
		date = objectInput.readLong();
		radius = objectInput.readUTF();
		source = objectInput.readUTF();
		identifier = objectInput.readUTF();
		latitude = objectInput.readUTF();
		longitude = objectInput.readUTF();
		place = objectInput.readUTF();
		charts = objectInput.readUTF();
		notice = objectInput.readUTF();
		message = objectInput.readUTF();
		status = objectInput.readUTF();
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

		objectOutput.writeLong(date);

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

		if (identifier == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(identifier);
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

		if (notice == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(notice);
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

	public long indiaWinsTAndPNoticesId;
	public long groupId;
	public long companyId;
	public long userId;
	public String userName;
	public long createDate;
	public long modifiedDate;
	public String feature;
	public long date;
	public String radius;
	public String source;
	public String identifier;
	public String latitude;
	public String longitude;
	public String place;
	public String charts;
	public String notice;
	public String message;
	public String status;

}