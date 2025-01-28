/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model.impl;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import com.nho.service.model.IndiawinsNavareaAdd;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing IndiawinsNavareaAdd in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class IndiawinsNavareaAddCacheModel
	implements CacheModel<IndiawinsNavareaAdd>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof IndiawinsNavareaAddCacheModel)) {
			return false;
		}

		IndiawinsNavareaAddCacheModel indiawinsNavareaAddCacheModel =
			(IndiawinsNavareaAddCacheModel)object;

		if (indiawinsNavareaAddId ==
				indiawinsNavareaAddCacheModel.indiawinsNavareaAddId) {

			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, indiawinsNavareaAddId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(27);

		sb.append("{indiawinsNavareaAddId=");
		sb.append(indiawinsNavareaAddId);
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
		sb.append(", indiaWinsNavareaId=");
		sb.append(indiaWinsNavareaId);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public IndiawinsNavareaAdd toEntityModel() {
		IndiawinsNavareaAddImpl indiawinsNavareaAddImpl =
			new IndiawinsNavareaAddImpl();

		indiawinsNavareaAddImpl.setIndiawinsNavareaAddId(indiawinsNavareaAddId);
		indiawinsNavareaAddImpl.setGroupId(groupId);
		indiawinsNavareaAddImpl.setCompanyId(companyId);
		indiawinsNavareaAddImpl.setUserId(userId);

		if (userName == null) {
			indiawinsNavareaAddImpl.setUserName("");
		}
		else {
			indiawinsNavareaAddImpl.setUserName(userName);
		}

		if (createDate == Long.MIN_VALUE) {
			indiawinsNavareaAddImpl.setCreateDate(null);
		}
		else {
			indiawinsNavareaAddImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			indiawinsNavareaAddImpl.setModifiedDate(null);
		}
		else {
			indiawinsNavareaAddImpl.setModifiedDate(new Date(modifiedDate));
		}

		if (latitude == null) {
			indiawinsNavareaAddImpl.setLatitude("");
		}
		else {
			indiawinsNavareaAddImpl.setLatitude(latitude);
		}

		if (latitudeMinute == null) {
			indiawinsNavareaAddImpl.setLatitudeMinute("");
		}
		else {
			indiawinsNavareaAddImpl.setLatitudeMinute(latitudeMinute);
		}

		if (longitude == null) {
			indiawinsNavareaAddImpl.setLongitude("");
		}
		else {
			indiawinsNavareaAddImpl.setLongitude(longitude);
		}

		if (longitudeMinute == null) {
			indiawinsNavareaAddImpl.setLongitudeMinute("");
		}
		else {
			indiawinsNavareaAddImpl.setLongitudeMinute(longitudeMinute);
		}

		if (counter == null) {
			indiawinsNavareaAddImpl.setCounter("");
		}
		else {
			indiawinsNavareaAddImpl.setCounter(counter);
		}

		indiawinsNavareaAddImpl.setIndiaWinsNavareaId(indiaWinsNavareaId);

		indiawinsNavareaAddImpl.resetOriginalValues();

		return indiawinsNavareaAddImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		indiawinsNavareaAddId = objectInput.readLong();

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

		indiaWinsNavareaId = objectInput.readLong();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(indiawinsNavareaAddId);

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

		objectOutput.writeLong(indiaWinsNavareaId);
	}

	public long indiawinsNavareaAddId;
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
	public long indiaWinsNavareaId;

}