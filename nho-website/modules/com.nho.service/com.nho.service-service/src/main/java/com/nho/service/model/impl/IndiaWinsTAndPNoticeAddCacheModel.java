/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model.impl;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import com.nho.service.model.IndiaWinsTAndPNoticeAdd;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing IndiaWinsTAndPNoticeAdd in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class IndiaWinsTAndPNoticeAddCacheModel
	implements CacheModel<IndiaWinsTAndPNoticeAdd>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof IndiaWinsTAndPNoticeAddCacheModel)) {
			return false;
		}

		IndiaWinsTAndPNoticeAddCacheModel indiaWinsTAndPNoticeAddCacheModel =
			(IndiaWinsTAndPNoticeAddCacheModel)object;

		if (indiaWinsTAndPNoticeAddId ==
				indiaWinsTAndPNoticeAddCacheModel.indiaWinsTAndPNoticeAddId) {

			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, indiaWinsTAndPNoticeAddId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(27);

		sb.append("{indiaWinsTAndPNoticeAddId=");
		sb.append(indiaWinsTAndPNoticeAddId);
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
		sb.append(", latitude=");
		sb.append(latitude);
		sb.append(", latitudeMinute=");
		sb.append(latitudeMinute);
		sb.append(", longitude=");
		sb.append(longitude);
		sb.append(", longitudeMinute=");
		sb.append(longitudeMinute);
		sb.append(", counter=");
		sb.append(counter);
		sb.append(", indiaWinsTAndPNoticesId=");
		sb.append(indiaWinsTAndPNoticesId);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public IndiaWinsTAndPNoticeAdd toEntityModel() {
		IndiaWinsTAndPNoticeAddImpl indiaWinsTAndPNoticeAddImpl =
			new IndiaWinsTAndPNoticeAddImpl();

		indiaWinsTAndPNoticeAddImpl.setIndiaWinsTAndPNoticeAddId(
			indiaWinsTAndPNoticeAddId);
		indiaWinsTAndPNoticeAddImpl.setGroupId(groupId);
		indiaWinsTAndPNoticeAddImpl.setCompanyId(companyId);
		indiaWinsTAndPNoticeAddImpl.setUserId(userId);

		if (userName == null) {
			indiaWinsTAndPNoticeAddImpl.setUserName("");
		}
		else {
			indiaWinsTAndPNoticeAddImpl.setUserName(userName);
		}

		if (createDate == Long.MIN_VALUE) {
			indiaWinsTAndPNoticeAddImpl.setCreateDate(null);
		}
		else {
			indiaWinsTAndPNoticeAddImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			indiaWinsTAndPNoticeAddImpl.setModifiedDate(null);
		}
		else {
			indiaWinsTAndPNoticeAddImpl.setModifiedDate(new Date(modifiedDate));
		}

		if (latitude == null) {
			indiaWinsTAndPNoticeAddImpl.setLatitude("");
		}
		else {
			indiaWinsTAndPNoticeAddImpl.setLatitude(latitude);
		}

		if (latitudeMinute == null) {
			indiaWinsTAndPNoticeAddImpl.setLatitudeMinute("");
		}
		else {
			indiaWinsTAndPNoticeAddImpl.setLatitudeMinute(latitudeMinute);
		}

		if (longitude == null) {
			indiaWinsTAndPNoticeAddImpl.setLongitude("");
		}
		else {
			indiaWinsTAndPNoticeAddImpl.setLongitude(longitude);
		}

		if (longitudeMinute == null) {
			indiaWinsTAndPNoticeAddImpl.setLongitudeMinute("");
		}
		else {
			indiaWinsTAndPNoticeAddImpl.setLongitudeMinute(longitudeMinute);
		}

		if (counter == null) {
			indiaWinsTAndPNoticeAddImpl.setCounter("");
		}
		else {
			indiaWinsTAndPNoticeAddImpl.setCounter(counter);
		}

		indiaWinsTAndPNoticeAddImpl.setIndiaWinsTAndPNoticesId(
			indiaWinsTAndPNoticesId);

		indiaWinsTAndPNoticeAddImpl.resetOriginalValues();

		return indiaWinsTAndPNoticeAddImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		indiaWinsTAndPNoticeAddId = objectInput.readLong();

		groupId = objectInput.readLong();

		companyId = objectInput.readLong();

		userId = objectInput.readLong();
		userName = objectInput.readUTF();
		createDate = objectInput.readLong();
		modifiedDate = objectInput.readLong();
		latitude = objectInput.readUTF();
		latitudeMinute = objectInput.readUTF();
		longitude = objectInput.readUTF();
		longitudeMinute = objectInput.readUTF();
		counter = objectInput.readUTF();

		indiaWinsTAndPNoticesId = objectInput.readLong();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(indiaWinsTAndPNoticeAddId);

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

		if (counter == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(counter);
		}

		objectOutput.writeLong(indiaWinsTAndPNoticesId);
	}

	public long indiaWinsTAndPNoticeAddId;
	public long groupId;
	public long companyId;
	public long userId;
	public String userName;
	public long createDate;
	public long modifiedDate;
	public String latitude;
	public String latitudeMinute;
	public String longitude;
	public String longitudeMinute;
	public String counter;
	public long indiaWinsTAndPNoticesId;

}