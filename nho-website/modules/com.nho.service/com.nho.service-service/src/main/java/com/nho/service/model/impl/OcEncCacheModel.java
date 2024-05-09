/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model.impl;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import com.nho.service.model.OcEnc;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing OcEnc in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class OcEncCacheModel implements CacheModel<OcEnc>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof OcEncCacheModel)) {
			return false;
		}

		OcEncCacheModel ocEncCacheModel = (OcEncCacheModel)object;

		if (ocEncId == ocEncCacheModel.ocEncId) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, ocEncId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(39);

		sb.append("{ocEncId=");
		sb.append(ocEncId);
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
		sb.append(", category=");
		sb.append(category);
		sb.append(", encNum=");
		sb.append(encNum);
		sb.append(", chartNum=");
		sb.append(chartNum);
		sb.append(", name=");
		sb.append(name);
		sb.append(", scale=");
		sb.append(scale);
		sb.append(", dpub=");
		sb.append(dpub);
		sb.append(", enc=");
		sb.append(enc);
		sb.append(", longFrom=");
		sb.append(longFrom);
		sb.append(", latFrom=");
		sb.append(latFrom);
		sb.append(", latTo=");
		sb.append(latTo);
		sb.append(", longTo=");
		sb.append(longTo);
		sb.append(", status=");
		sb.append(status);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public OcEnc toEntityModel() {
		OcEncImpl ocEncImpl = new OcEncImpl();

		ocEncImpl.setOcEncId(ocEncId);
		ocEncImpl.setGroupId(groupId);
		ocEncImpl.setCompanyId(companyId);
		ocEncImpl.setUserId(userId);

		if (userName == null) {
			ocEncImpl.setUserName("");
		}
		else {
			ocEncImpl.setUserName(userName);
		}

		if (createDate == Long.MIN_VALUE) {
			ocEncImpl.setCreateDate(null);
		}
		else {
			ocEncImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			ocEncImpl.setModifiedDate(null);
		}
		else {
			ocEncImpl.setModifiedDate(new Date(modifiedDate));
		}

		if (category == null) {
			ocEncImpl.setCategory("");
		}
		else {
			ocEncImpl.setCategory(category);
		}

		if (encNum == null) {
			ocEncImpl.setEncNum("");
		}
		else {
			ocEncImpl.setEncNum(encNum);
		}

		if (chartNum == null) {
			ocEncImpl.setChartNum("");
		}
		else {
			ocEncImpl.setChartNum(chartNum);
		}

		if (name == null) {
			ocEncImpl.setName("");
		}
		else {
			ocEncImpl.setName(name);
		}

		if (scale == null) {
			ocEncImpl.setScale("");
		}
		else {
			ocEncImpl.setScale(scale);
		}

		if (dpub == Long.MIN_VALUE) {
			ocEncImpl.setDpub(null);
		}
		else {
			ocEncImpl.setDpub(new Date(dpub));
		}

		if (enc == null) {
			ocEncImpl.setEnc("");
		}
		else {
			ocEncImpl.setEnc(enc);
		}

		if (longFrom == null) {
			ocEncImpl.setLongFrom("");
		}
		else {
			ocEncImpl.setLongFrom(longFrom);
		}

		if (latFrom == null) {
			ocEncImpl.setLatFrom("");
		}
		else {
			ocEncImpl.setLatFrom(latFrom);
		}

		if (latTo == null) {
			ocEncImpl.setLatTo("");
		}
		else {
			ocEncImpl.setLatTo(latTo);
		}

		if (longTo == null) {
			ocEncImpl.setLongTo("");
		}
		else {
			ocEncImpl.setLongTo(longTo);
		}

		if (status == null) {
			ocEncImpl.setStatus("");
		}
		else {
			ocEncImpl.setStatus(status);
		}

		ocEncImpl.resetOriginalValues();

		return ocEncImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		ocEncId = objectInput.readLong();

		groupId = objectInput.readLong();

		companyId = objectInput.readLong();

		userId = objectInput.readLong();
		userName = objectInput.readUTF();
		createDate = objectInput.readLong();
		modifiedDate = objectInput.readLong();
		category = objectInput.readUTF();
		encNum = objectInput.readUTF();
		chartNum = objectInput.readUTF();
		name = objectInput.readUTF();
		scale = objectInput.readUTF();
		dpub = objectInput.readLong();
		enc = objectInput.readUTF();
		longFrom = objectInput.readUTF();
		latFrom = objectInput.readUTF();
		latTo = objectInput.readUTF();
		longTo = objectInput.readUTF();
		status = objectInput.readUTF();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(ocEncId);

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

		if (category == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(category);
		}

		if (encNum == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(encNum);
		}

		if (chartNum == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(chartNum);
		}

		if (name == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(name);
		}

		if (scale == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(scale);
		}

		objectOutput.writeLong(dpub);

		if (enc == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(enc);
		}

		if (longFrom == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(longFrom);
		}

		if (latFrom == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(latFrom);
		}

		if (latTo == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(latTo);
		}

		if (longTo == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(longTo);
		}

		if (status == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(status);
		}
	}

	public long ocEncId;
	public long groupId;
	public long companyId;
	public long userId;
	public String userName;
	public long createDate;
	public long modifiedDate;
	public String category;
	public String encNum;
	public String chartNum;
	public String name;
	public String scale;
	public long dpub;
	public String enc;
	public String longFrom;
	public String latFrom;
	public String latTo;
	public String longTo;
	public String status;

}