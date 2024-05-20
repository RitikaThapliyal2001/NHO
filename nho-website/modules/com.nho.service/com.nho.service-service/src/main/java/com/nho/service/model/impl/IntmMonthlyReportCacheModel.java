/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model.impl;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import com.nho.service.model.IntmMonthlyReport;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing IntmMonthlyReport in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class IntmMonthlyReportCacheModel
	implements CacheModel<IntmMonthlyReport>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof IntmMonthlyReportCacheModel)) {
			return false;
		}

		IntmMonthlyReportCacheModel intmMonthlyReportCacheModel =
			(IntmMonthlyReportCacheModel)object;

		if (intmMonthlyReportId ==
				intmMonthlyReportCacheModel.intmMonthlyReportId) {

			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, intmMonthlyReportId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(23);

		sb.append("{intmMonthlyReportId=");
		sb.append(intmMonthlyReportId);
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
		sb.append(", edition=");
		sb.append(edition);
		sb.append(", year=");
		sb.append(year);
		sb.append(", status=");
		sb.append(status);
		sb.append(", fileEntryId=");
		sb.append(fileEntryId);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public IntmMonthlyReport toEntityModel() {
		IntmMonthlyReportImpl intmMonthlyReportImpl =
			new IntmMonthlyReportImpl();

		intmMonthlyReportImpl.setIntmMonthlyReportId(intmMonthlyReportId);
		intmMonthlyReportImpl.setGroupId(groupId);
		intmMonthlyReportImpl.setCompanyId(companyId);
		intmMonthlyReportImpl.setUserId(userId);

		if (userName == null) {
			intmMonthlyReportImpl.setUserName("");
		}
		else {
			intmMonthlyReportImpl.setUserName(userName);
		}

		if (createDate == Long.MIN_VALUE) {
			intmMonthlyReportImpl.setCreateDate(null);
		}
		else {
			intmMonthlyReportImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			intmMonthlyReportImpl.setModifiedDate(null);
		}
		else {
			intmMonthlyReportImpl.setModifiedDate(new Date(modifiedDate));
		}

		if (edition == null) {
			intmMonthlyReportImpl.setEdition("");
		}
		else {
			intmMonthlyReportImpl.setEdition(edition);
		}

		if (year == null) {
			intmMonthlyReportImpl.setYear("");
		}
		else {
			intmMonthlyReportImpl.setYear(year);
		}

		if (status == null) {
			intmMonthlyReportImpl.setStatus("");
		}
		else {
			intmMonthlyReportImpl.setStatus(status);
		}

		if (fileEntryId == null) {
			intmMonthlyReportImpl.setFileEntryId("");
		}
		else {
			intmMonthlyReportImpl.setFileEntryId(fileEntryId);
		}

		intmMonthlyReportImpl.resetOriginalValues();

		return intmMonthlyReportImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		intmMonthlyReportId = objectInput.readLong();

		groupId = objectInput.readLong();

		companyId = objectInput.readLong();

		userId = objectInput.readLong();
		userName = objectInput.readUTF();
		createDate = objectInput.readLong();
		modifiedDate = objectInput.readLong();
		edition = objectInput.readUTF();
		year = objectInput.readUTF();
		status = objectInput.readUTF();
		fileEntryId = objectInput.readUTF();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(intmMonthlyReportId);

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

		if (edition == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(edition);
		}

		if (year == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(year);
		}

		if (status == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(status);
		}

		if (fileEntryId == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(fileEntryId);
		}
	}

	public long intmMonthlyReportId;
	public long groupId;
	public long companyId;
	public long userId;
	public String userName;
	public long createDate;
	public long modifiedDate;
	public String edition;
	public String year;
	public String status;
	public String fileEntryId;

}