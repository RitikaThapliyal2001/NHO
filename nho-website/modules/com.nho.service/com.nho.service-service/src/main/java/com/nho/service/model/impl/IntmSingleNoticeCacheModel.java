/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model.impl;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import com.nho.service.model.IntmSingleNotice;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing IntmSingleNotice in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class IntmSingleNoticeCacheModel
	implements CacheModel<IntmSingleNotice>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof IntmSingleNoticeCacheModel)) {
			return false;
		}

		IntmSingleNoticeCacheModel intmSingleNoticeCacheModel =
			(IntmSingleNoticeCacheModel)object;

		if (intmSingleNoticeId ==
				intmSingleNoticeCacheModel.intmSingleNoticeId) {

			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, intmSingleNoticeId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(33);

		sb.append("{intmSingleNoticeId=");
		sb.append(intmSingleNoticeId);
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
		sb.append(", intmMonthlyReportId=");
		sb.append(intmMonthlyReportId);
		sb.append(", edition=");
		sb.append(edition);
		sb.append(", year=");
		sb.append(year);
		sb.append(", noticeNum=");
		sb.append(noticeNum);
		sb.append(", chartNum=");
		sb.append(chartNum);
		sb.append(", PAndT=");
		sb.append(PAndT);
		sb.append(", oldNoticeNum=");
		sb.append(oldNoticeNum);
		sb.append(", status=");
		sb.append(status);
		sb.append(", fileEntryId=");
		sb.append(fileEntryId);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public IntmSingleNotice toEntityModel() {
		IntmSingleNoticeImpl intmSingleNoticeImpl = new IntmSingleNoticeImpl();

		intmSingleNoticeImpl.setIntmSingleNoticeId(intmSingleNoticeId);
		intmSingleNoticeImpl.setGroupId(groupId);
		intmSingleNoticeImpl.setCompanyId(companyId);
		intmSingleNoticeImpl.setUserId(userId);

		if (userName == null) {
			intmSingleNoticeImpl.setUserName("");
		}
		else {
			intmSingleNoticeImpl.setUserName(userName);
		}

		if (createDate == Long.MIN_VALUE) {
			intmSingleNoticeImpl.setCreateDate(null);
		}
		else {
			intmSingleNoticeImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			intmSingleNoticeImpl.setModifiedDate(null);
		}
		else {
			intmSingleNoticeImpl.setModifiedDate(new Date(modifiedDate));
		}

		intmSingleNoticeImpl.setIntmMonthlyReportId(intmMonthlyReportId);

		if (edition == null) {
			intmSingleNoticeImpl.setEdition("");
		}
		else {
			intmSingleNoticeImpl.setEdition(edition);
		}

		if (year == null) {
			intmSingleNoticeImpl.setYear("");
		}
		else {
			intmSingleNoticeImpl.setYear(year);
		}

		if (noticeNum == null) {
			intmSingleNoticeImpl.setNoticeNum("");
		}
		else {
			intmSingleNoticeImpl.setNoticeNum(noticeNum);
		}

		if (chartNum == null) {
			intmSingleNoticeImpl.setChartNum("");
		}
		else {
			intmSingleNoticeImpl.setChartNum(chartNum);
		}

		if (PAndT == null) {
			intmSingleNoticeImpl.setPAndT("");
		}
		else {
			intmSingleNoticeImpl.setPAndT(PAndT);
		}

		if (oldNoticeNum == null) {
			intmSingleNoticeImpl.setOldNoticeNum("");
		}
		else {
			intmSingleNoticeImpl.setOldNoticeNum(oldNoticeNum);
		}

		if (status == null) {
			intmSingleNoticeImpl.setStatus("");
		}
		else {
			intmSingleNoticeImpl.setStatus(status);
		}

		if (fileEntryId == null) {
			intmSingleNoticeImpl.setFileEntryId("");
		}
		else {
			intmSingleNoticeImpl.setFileEntryId(fileEntryId);
		}

		intmSingleNoticeImpl.resetOriginalValues();

		return intmSingleNoticeImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		intmSingleNoticeId = objectInput.readLong();

		groupId = objectInput.readLong();

		companyId = objectInput.readLong();

		userId = objectInput.readLong();
		userName = objectInput.readUTF();
		createDate = objectInput.readLong();
		modifiedDate = objectInput.readLong();

		intmMonthlyReportId = objectInput.readLong();
		edition = objectInput.readUTF();
		year = objectInput.readUTF();
		noticeNum = objectInput.readUTF();
		chartNum = objectInput.readUTF();
		PAndT = objectInput.readUTF();
		oldNoticeNum = objectInput.readUTF();
		status = objectInput.readUTF();
		fileEntryId = objectInput.readUTF();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(intmSingleNoticeId);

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

		objectOutput.writeLong(intmMonthlyReportId);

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

		if (noticeNum == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(noticeNum);
		}

		if (chartNum == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(chartNum);
		}

		if (PAndT == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(PAndT);
		}

		if (oldNoticeNum == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(oldNoticeNum);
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

	public long intmSingleNoticeId;
	public long groupId;
	public long companyId;
	public long userId;
	public String userName;
	public long createDate;
	public long modifiedDate;
	public long intmMonthlyReportId;
	public String edition;
	public String year;
	public String noticeNum;
	public String chartNum;
	public String PAndT;
	public String oldNoticeNum;
	public String status;
	public String fileEntryId;

}