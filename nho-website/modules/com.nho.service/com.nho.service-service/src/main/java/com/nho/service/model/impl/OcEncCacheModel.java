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
		sb.append(", EncNum=");
		sb.append(EncNum);
		sb.append(", chartNum=");
		sb.append(chartNum);
		sb.append(", name=");
		sb.append(name);
		sb.append(", scale=");
		sb.append(scale);
		sb.append(", Dpub=");
		sb.append(Dpub);
		sb.append(", ENC=");
		sb.append(ENC);
		sb.append(", LongFrom=");
		sb.append(LongFrom);
		sb.append(", LatFrom=");
		sb.append(LatFrom);
		sb.append(", LatTo=");
		sb.append(LatTo);
		sb.append(", LongTo=");
		sb.append(LongTo);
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

		if (EncNum == null) {
			ocEncImpl.setEncNum("");
		}
		else {
			ocEncImpl.setEncNum(EncNum);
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

		if (Dpub == Long.MIN_VALUE) {
			ocEncImpl.setDpub(null);
		}
		else {
			ocEncImpl.setDpub(new Date(Dpub));
		}

		if (ENC == null) {
			ocEncImpl.setENC("");
		}
		else {
			ocEncImpl.setENC(ENC);
		}

		if (LongFrom == null) {
			ocEncImpl.setLongFrom("");
		}
		else {
			ocEncImpl.setLongFrom(LongFrom);
		}

		if (LatFrom == null) {
			ocEncImpl.setLatFrom("");
		}
		else {
			ocEncImpl.setLatFrom(LatFrom);
		}

		if (LatTo == null) {
			ocEncImpl.setLatTo("");
		}
		else {
			ocEncImpl.setLatTo(LatTo);
		}

		if (LongTo == null) {
			ocEncImpl.setLongTo("");
		}
		else {
			ocEncImpl.setLongTo(LongTo);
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
		EncNum = objectInput.readUTF();
		chartNum = objectInput.readUTF();
		name = objectInput.readUTF();
		scale = objectInput.readUTF();
		Dpub = objectInput.readLong();
		ENC = objectInput.readUTF();
		LongFrom = objectInput.readUTF();
		LatFrom = objectInput.readUTF();
		LatTo = objectInput.readUTF();
		LongTo = objectInput.readUTF();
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

		if (EncNum == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(EncNum);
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

		objectOutput.writeLong(Dpub);

		if (ENC == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(ENC);
		}

		if (LongFrom == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(LongFrom);
		}

		if (LatFrom == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(LatFrom);
		}

		if (LatTo == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(LatTo);
		}

		if (LongTo == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(LongTo);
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
	public String EncNum;
	public String chartNum;
	public String name;
	public String scale;
	public long Dpub;

	public String ENC;

	public String LongFrom;
	public String LatFrom;
	public String LatTo;
	public String LongTo;
	public String status;

}