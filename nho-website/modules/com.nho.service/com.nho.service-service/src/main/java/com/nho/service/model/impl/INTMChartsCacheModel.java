/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model.impl;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import com.nho.service.model.INTMCharts;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing INTMCharts in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class INTMChartsCacheModel
	implements CacheModel<INTMCharts>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof INTMChartsCacheModel)) {
			return false;
		}

		INTMChartsCacheModel intmChartsCacheModel =
			(INTMChartsCacheModel)object;

		if (intmChartsId == intmChartsCacheModel.intmChartsId) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, intmChartsId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(21);

		sb.append("{intmChartsId=");
		sb.append(intmChartsId);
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
		sb.append(", noticeId=");
		sb.append(noticeId);
		sb.append(", intmChartIntId=");
		sb.append(intmChartIntId);
		sb.append(", status=");
		sb.append(status);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public INTMCharts toEntityModel() {
		INTMChartsImpl intmChartsImpl = new INTMChartsImpl();

		intmChartsImpl.setIntmChartsId(intmChartsId);
		intmChartsImpl.setGroupId(groupId);
		intmChartsImpl.setCompanyId(companyId);
		intmChartsImpl.setUserId(userId);

		if (userName == null) {
			intmChartsImpl.setUserName("");
		}
		else {
			intmChartsImpl.setUserName(userName);
		}

		if (createDate == Long.MIN_VALUE) {
			intmChartsImpl.setCreateDate(null);
		}
		else {
			intmChartsImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			intmChartsImpl.setModifiedDate(null);
		}
		else {
			intmChartsImpl.setModifiedDate(new Date(modifiedDate));
		}

		intmChartsImpl.setNoticeId(noticeId);
		intmChartsImpl.setIntmChartIntId(intmChartIntId);

		if (status == null) {
			intmChartsImpl.setStatus("");
		}
		else {
			intmChartsImpl.setStatus(status);
		}

		intmChartsImpl.resetOriginalValues();

		return intmChartsImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		intmChartsId = objectInput.readLong();

		groupId = objectInput.readLong();

		companyId = objectInput.readLong();

		userId = objectInput.readLong();
		userName = objectInput.readUTF();
		createDate = objectInput.readLong();
		modifiedDate = objectInput.readLong();

		noticeId = objectInput.readLong();

		intmChartIntId = objectInput.readLong();
		status = objectInput.readUTF();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(intmChartsId);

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

		objectOutput.writeLong(noticeId);

		objectOutput.writeLong(intmChartIntId);

		if (status == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(status);
		}
	}

	public long intmChartsId;
	public long groupId;
	public long companyId;
	public long userId;
	public String userName;
	public long createDate;
	public long modifiedDate;
	public long noticeId;
	public long intmChartIntId;
	public String status;

}