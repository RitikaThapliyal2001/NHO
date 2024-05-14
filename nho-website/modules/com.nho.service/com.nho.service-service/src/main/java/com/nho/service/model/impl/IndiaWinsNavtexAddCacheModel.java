/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model.impl;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import com.nho.service.model.IndiaWinsNavtexAdd;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing IndiaWinsNavtexAdd in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class IndiaWinsNavtexAddCacheModel
	implements CacheModel<IndiaWinsNavtexAdd>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof IndiaWinsNavtexAddCacheModel)) {
			return false;
		}

		IndiaWinsNavtexAddCacheModel indiaWinsNavtexAddCacheModel =
			(IndiaWinsNavtexAddCacheModel)object;

		if (indiaWinsNavtexAddId ==
				indiaWinsNavtexAddCacheModel.indiaWinsNavtexAddId) {

			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, indiaWinsNavtexAddId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(31);

		sb.append("{indiaWinsNavtexAddId=");
		sb.append(indiaWinsNavtexAddId);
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
		sb.append(", latitudeAndLatitudeMin=");
		sb.append(latitudeAndLatitudeMin);
		sb.append(", longitude=");
		sb.append(longitude);
		sb.append(", longitudeMinute=");
		sb.append(longitudeMinute);
		sb.append(", longitudeAndLongitudeMinute=");
		sb.append(longitudeAndLongitudeMinute);
		sb.append(", counter=");
		sb.append(counter);
		sb.append(", indiaWinsNavtexId=");
		sb.append(indiaWinsNavtexId);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public IndiaWinsNavtexAdd toEntityModel() {
		IndiaWinsNavtexAddImpl indiaWinsNavtexAddImpl =
			new IndiaWinsNavtexAddImpl();

		indiaWinsNavtexAddImpl.setIndiaWinsNavtexAddId(indiaWinsNavtexAddId);
		indiaWinsNavtexAddImpl.setGroupId(groupId);
		indiaWinsNavtexAddImpl.setCompanyId(companyId);
		indiaWinsNavtexAddImpl.setUserId(userId);

		if (userName == null) {
			indiaWinsNavtexAddImpl.setUserName("");
		}
		else {
			indiaWinsNavtexAddImpl.setUserName(userName);
		}

		if (createDate == Long.MIN_VALUE) {
			indiaWinsNavtexAddImpl.setCreateDate(null);
		}
		else {
			indiaWinsNavtexAddImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			indiaWinsNavtexAddImpl.setModifiedDate(null);
		}
		else {
			indiaWinsNavtexAddImpl.setModifiedDate(new Date(modifiedDate));
		}

		if (latitude == null) {
			indiaWinsNavtexAddImpl.setLatitude("");
		}
		else {
			indiaWinsNavtexAddImpl.setLatitude(latitude);
		}

		if (latitudeMinute == null) {
			indiaWinsNavtexAddImpl.setLatitudeMinute("");
		}
		else {
			indiaWinsNavtexAddImpl.setLatitudeMinute(latitudeMinute);
		}

		if (latitudeAndLatitudeMin == null) {
			indiaWinsNavtexAddImpl.setLatitudeAndLatitudeMin("");
		}
		else {
			indiaWinsNavtexAddImpl.setLatitudeAndLatitudeMin(
				latitudeAndLatitudeMin);
		}

		if (longitude == null) {
			indiaWinsNavtexAddImpl.setLongitude("");
		}
		else {
			indiaWinsNavtexAddImpl.setLongitude(longitude);
		}

		if (longitudeMinute == null) {
			indiaWinsNavtexAddImpl.setLongitudeMinute("");
		}
		else {
			indiaWinsNavtexAddImpl.setLongitudeMinute(longitudeMinute);
		}

		if (longitudeAndLongitudeMinute == null) {
			indiaWinsNavtexAddImpl.setLongitudeAndLongitudeMinute("");
		}
		else {
			indiaWinsNavtexAddImpl.setLongitudeAndLongitudeMinute(
				longitudeAndLongitudeMinute);
		}

		if (counter == null) {
			indiaWinsNavtexAddImpl.setCounter("");
		}
		else {
			indiaWinsNavtexAddImpl.setCounter(counter);
		}

		indiaWinsNavtexAddImpl.setIndiaWinsNavtexId(indiaWinsNavtexId);

		indiaWinsNavtexAddImpl.resetOriginalValues();

		return indiaWinsNavtexAddImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		indiaWinsNavtexAddId = objectInput.readLong();

		groupId = objectInput.readLong();

		companyId = objectInput.readLong();

		userId = objectInput.readLong();
		userName = objectInput.readUTF();
		createDate = objectInput.readLong();
		modifiedDate = objectInput.readLong();
		latitude = objectInput.readUTF();
		latitudeMinute = objectInput.readUTF();
		latitudeAndLatitudeMin = objectInput.readUTF();
		longitude = objectInput.readUTF();
		longitudeMinute = objectInput.readUTF();
		longitudeAndLongitudeMinute = objectInput.readUTF();
		counter = objectInput.readUTF();

		indiaWinsNavtexId = objectInput.readLong();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(indiaWinsNavtexAddId);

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

		if (latitudeAndLatitudeMin == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(latitudeAndLatitudeMin);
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

		if (longitudeAndLongitudeMinute == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(longitudeAndLongitudeMinute);
		}

		if (counter == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(counter);
		}

		objectOutput.writeLong(indiaWinsNavtexId);
	}

	public long indiaWinsNavtexAddId;
	public long groupId;
	public long companyId;
	public long userId;
	public String userName;
	public long createDate;
	public long modifiedDate;
	public String latitude;
	public String latitudeMinute;
	public String latitudeAndLatitudeMin;
	public String longitude;
	public String longitudeMinute;
	public String longitudeAndLongitudeMinute;
	public String counter;
	public long indiaWinsNavtexId;

}