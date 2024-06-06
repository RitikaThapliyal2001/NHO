/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model.impl;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import com.nho.service.model.IntmChartInt;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing IntmChartInt in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class IntmChartIntCacheModel
	implements CacheModel<IntmChartInt>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof IntmChartIntCacheModel)) {
			return false;
		}

		IntmChartIntCacheModel intmChartIntCacheModel =
			(IntmChartIntCacheModel)object;

		if (intmChartIntId == intmChartIntCacheModel.intmChartIntId) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, intmChartIntId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(29);

		sb.append("{intmChartIntId=");
		sb.append(intmChartIntId);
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
		sb.append(", chartNum=");
		sb.append(chartNum);
		sb.append(", intNum=");
		sb.append(intNum);
		sb.append(", editionTitle=");
		sb.append(editionTitle);
		sb.append(", publishedOn=");
		sb.append(publishedOn);
		sb.append(", eDate=");
		sb.append(eDate);
		sb.append(", statusInChartInt=");
		sb.append(statusInChartInt);
		sb.append(", status=");
		sb.append(status);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public IntmChartInt toEntityModel() {
		IntmChartIntImpl intmChartIntImpl = new IntmChartIntImpl();

		intmChartIntImpl.setIntmChartIntId(intmChartIntId);
		intmChartIntImpl.setGroupId(groupId);
		intmChartIntImpl.setCompanyId(companyId);
		intmChartIntImpl.setUserId(userId);

		if (userName == null) {
			intmChartIntImpl.setUserName("");
		}
		else {
			intmChartIntImpl.setUserName(userName);
		}

		if (createDate == Long.MIN_VALUE) {
			intmChartIntImpl.setCreateDate(null);
		}
		else {
			intmChartIntImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			intmChartIntImpl.setModifiedDate(null);
		}
		else {
			intmChartIntImpl.setModifiedDate(new Date(modifiedDate));
		}

		if (chartNum == null) {
			intmChartIntImpl.setChartNum("");
		}
		else {
			intmChartIntImpl.setChartNum(chartNum);
		}

		if (intNum == null) {
			intmChartIntImpl.setIntNum("");
		}
		else {
			intmChartIntImpl.setIntNum(intNum);
		}

		if (editionTitle == null) {
			intmChartIntImpl.setEditionTitle("");
		}
		else {
			intmChartIntImpl.setEditionTitle(editionTitle);
		}

		if (publishedOn == Long.MIN_VALUE) {
			intmChartIntImpl.setPublishedOn(null);
		}
		else {
			intmChartIntImpl.setPublishedOn(new Date(publishedOn));
		}

		if (eDate == null) {
			intmChartIntImpl.setEDate("");
		}
		else {
			intmChartIntImpl.setEDate(eDate);
		}

		if (statusInChartInt == null) {
			intmChartIntImpl.setStatusInChartInt("");
		}
		else {
			intmChartIntImpl.setStatusInChartInt(statusInChartInt);
		}

		if (status == null) {
			intmChartIntImpl.setStatus("");
		}
		else {
			intmChartIntImpl.setStatus(status);
		}

		intmChartIntImpl.resetOriginalValues();

		return intmChartIntImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		intmChartIntId = objectInput.readLong();

		groupId = objectInput.readLong();

		companyId = objectInput.readLong();

		userId = objectInput.readLong();
		userName = objectInput.readUTF();
		createDate = objectInput.readLong();
		modifiedDate = objectInput.readLong();
		chartNum = objectInput.readUTF();
		intNum = objectInput.readUTF();
		editionTitle = objectInput.readUTF();
		publishedOn = objectInput.readLong();
		eDate = objectInput.readUTF();
		statusInChartInt = objectInput.readUTF();
		status = objectInput.readUTF();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(intmChartIntId);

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

		if (chartNum == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(chartNum);
		}

		if (intNum == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(intNum);
		}

		if (editionTitle == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(editionTitle);
		}

		objectOutput.writeLong(publishedOn);

		if (eDate == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(eDate);
		}

		if (statusInChartInt == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(statusInChartInt);
		}

		if (status == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(status);
		}
	}

	public long intmChartIntId;
	public long groupId;
	public long companyId;
	public long userId;
	public String userName;
	public long createDate;
	public long modifiedDate;
	public String chartNum;
	public String intNum;
	public String editionTitle;
	public long publishedOn;
	public String eDate;
	public String statusInChartInt;
	public String status;

}