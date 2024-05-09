/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model.impl;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import com.nho.service.model.OcChart;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing OcChart in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class OcChartCacheModel implements CacheModel<OcChart>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof OcChartCacheModel)) {
			return false;
		}

		OcChartCacheModel ocChartCacheModel = (OcChartCacheModel)object;

		if (ocChartId == ocChartCacheModel.ocChartId) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, ocChartId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(47);

		sb.append("{ocChartId=");
		sb.append(ocChartId);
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
		sb.append(", chartNo=");
		sb.append(chartNo);
		sb.append(", intValue=");
		sb.append(intValue);
		sb.append(", folio=");
		sb.append(folio);
		sb.append(", name=");
		sb.append(name);
		sb.append(", category=");
		sb.append(category);
		sb.append(", generalArea=");
		sb.append(generalArea);
		sb.append(", dpub=");
		sb.append(dpub);
		sb.append(", reprint=");
		sb.append(reprint);
		sb.append(", edition=");
		sb.append(edition);
		sb.append(", scale=");
		sb.append(scale);
		sb.append(", enc=");
		sb.append(enc);
		sb.append(", latFrom=");
		sb.append(latFrom);
		sb.append(", longFrom=");
		sb.append(longFrom);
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
	public OcChart toEntityModel() {
		OcChartImpl ocChartImpl = new OcChartImpl();

		ocChartImpl.setOcChartId(ocChartId);
		ocChartImpl.setGroupId(groupId);
		ocChartImpl.setCompanyId(companyId);
		ocChartImpl.setUserId(userId);

		if (userName == null) {
			ocChartImpl.setUserName("");
		}
		else {
			ocChartImpl.setUserName(userName);
		}

		if (createDate == Long.MIN_VALUE) {
			ocChartImpl.setCreateDate(null);
		}
		else {
			ocChartImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			ocChartImpl.setModifiedDate(null);
		}
		else {
			ocChartImpl.setModifiedDate(new Date(modifiedDate));
		}

		if (chartNo == null) {
			ocChartImpl.setChartNo("");
		}
		else {
			ocChartImpl.setChartNo(chartNo);
		}

		if (intValue == null) {
			ocChartImpl.setIntValue("");
		}
		else {
			ocChartImpl.setIntValue(intValue);
		}

		if (folio == null) {
			ocChartImpl.setFolio("");
		}
		else {
			ocChartImpl.setFolio(folio);
		}

		if (name == null) {
			ocChartImpl.setName("");
		}
		else {
			ocChartImpl.setName(name);
		}

		if (category == null) {
			ocChartImpl.setCategory("");
		}
		else {
			ocChartImpl.setCategory(category);
		}

		if (generalArea == null) {
			ocChartImpl.setGeneralArea("");
		}
		else {
			ocChartImpl.setGeneralArea(generalArea);
		}

		if (dpub == null) {
			ocChartImpl.setDpub("");
		}
		else {
			ocChartImpl.setDpub(dpub);
		}

		if (reprint == null) {
			ocChartImpl.setReprint("");
		}
		else {
			ocChartImpl.setReprint(reprint);
		}

		if (edition == null) {
			ocChartImpl.setEdition("");
		}
		else {
			ocChartImpl.setEdition(edition);
		}

		if (scale == null) {
			ocChartImpl.setScale("");
		}
		else {
			ocChartImpl.setScale(scale);
		}

		if (enc == null) {
			ocChartImpl.setEnc("");
		}
		else {
			ocChartImpl.setEnc(enc);
		}

		if (latFrom == null) {
			ocChartImpl.setLatFrom("");
		}
		else {
			ocChartImpl.setLatFrom(latFrom);
		}

		if (longFrom == null) {
			ocChartImpl.setLongFrom("");
		}
		else {
			ocChartImpl.setLongFrom(longFrom);
		}

		if (latTo == null) {
			ocChartImpl.setLatTo("");
		}
		else {
			ocChartImpl.setLatTo(latTo);
		}

		if (longTo == null) {
			ocChartImpl.setLongTo("");
		}
		else {
			ocChartImpl.setLongTo(longTo);
		}

		if (status == null) {
			ocChartImpl.setStatus("");
		}
		else {
			ocChartImpl.setStatus(status);
		}

		ocChartImpl.resetOriginalValues();

		return ocChartImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		ocChartId = objectInput.readLong();

		groupId = objectInput.readLong();

		companyId = objectInput.readLong();

		userId = objectInput.readLong();
		userName = objectInput.readUTF();
		createDate = objectInput.readLong();
		modifiedDate = objectInput.readLong();
		chartNo = objectInput.readUTF();
		intValue = objectInput.readUTF();
		folio = objectInput.readUTF();
		name = objectInput.readUTF();
		category = objectInput.readUTF();
		generalArea = objectInput.readUTF();
		dpub = objectInput.readUTF();
		reprint = objectInput.readUTF();
		edition = objectInput.readUTF();
		scale = objectInput.readUTF();
		enc = objectInput.readUTF();
		latFrom = objectInput.readUTF();
		longFrom = objectInput.readUTF();
		latTo = objectInput.readUTF();
		longTo = objectInput.readUTF();
		status = objectInput.readUTF();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(ocChartId);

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

		if (chartNo == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(chartNo);
		}

		if (intValue == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(intValue);
		}

		if (folio == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(folio);
		}

		if (name == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(name);
		}

		if (category == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(category);
		}

		if (generalArea == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(generalArea);
		}

		if (dpub == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(dpub);
		}

		if (reprint == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(reprint);
		}

		if (edition == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(edition);
		}

		if (scale == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(scale);
		}

		if (enc == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(enc);
		}

		if (latFrom == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(latFrom);
		}

		if (longFrom == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(longFrom);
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

	public long ocChartId;
	public long groupId;
	public long companyId;
	public long userId;
	public String userName;
	public long createDate;
	public long modifiedDate;
	public String chartNo;
	public String intValue;
	public String folio;
	public String name;
	public String category;
	public String generalArea;
	public String dpub;
	public String reprint;
	public String edition;
	public String scale;
	public String enc;
	public String latFrom;
	public String longFrom;
	public String latTo;
	public String longTo;
	public String status;

}