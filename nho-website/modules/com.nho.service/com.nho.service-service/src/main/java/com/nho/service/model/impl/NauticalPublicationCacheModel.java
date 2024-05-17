/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model.impl;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import com.nho.service.model.NauticalPublication;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing NauticalPublication in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class NauticalPublicationCacheModel
	implements CacheModel<NauticalPublication>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof NauticalPublicationCacheModel)) {
			return false;
		}

		NauticalPublicationCacheModel nauticalPublicationCacheModel =
			(NauticalPublicationCacheModel)object;

		if (nauticalPublicationId ==
				nauticalPublicationCacheModel.nauticalPublicationId) {

			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, nauticalPublicationId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(29);

		sb.append("{nauticalPublicationId=");
		sb.append(nauticalPublicationId);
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
		sb.append(", name=");
		sb.append(name);
		sb.append(", description=");
		sb.append(description);
		sb.append(", details=");
		sb.append(details);
		sb.append(", pubNum=");
		sb.append(pubNum);
		sb.append(", edition=");
		sb.append(edition);
		sb.append(", statusInNauticalPublication=");
		sb.append(statusInNauticalPublication);
		sb.append(", status=");
		sb.append(status);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public NauticalPublication toEntityModel() {
		NauticalPublicationImpl nauticalPublicationImpl =
			new NauticalPublicationImpl();

		nauticalPublicationImpl.setNauticalPublicationId(nauticalPublicationId);
		nauticalPublicationImpl.setGroupId(groupId);
		nauticalPublicationImpl.setCompanyId(companyId);
		nauticalPublicationImpl.setUserId(userId);

		if (userName == null) {
			nauticalPublicationImpl.setUserName("");
		}
		else {
			nauticalPublicationImpl.setUserName(userName);
		}

		if (createDate == Long.MIN_VALUE) {
			nauticalPublicationImpl.setCreateDate(null);
		}
		else {
			nauticalPublicationImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			nauticalPublicationImpl.setModifiedDate(null);
		}
		else {
			nauticalPublicationImpl.setModifiedDate(new Date(modifiedDate));
		}

		if (name == null) {
			nauticalPublicationImpl.setName("");
		}
		else {
			nauticalPublicationImpl.setName(name);
		}

		if (description == null) {
			nauticalPublicationImpl.setDescription("");
		}
		else {
			nauticalPublicationImpl.setDescription(description);
		}

		if (details == null) {
			nauticalPublicationImpl.setDetails("");
		}
		else {
			nauticalPublicationImpl.setDetails(details);
		}

		if (pubNum == null) {
			nauticalPublicationImpl.setPubNum("");
		}
		else {
			nauticalPublicationImpl.setPubNum(pubNum);
		}

		if (edition == null) {
			nauticalPublicationImpl.setEdition("");
		}
		else {
			nauticalPublicationImpl.setEdition(edition);
		}

		if (statusInNauticalPublication == null) {
			nauticalPublicationImpl.setStatusInNauticalPublication("");
		}
		else {
			nauticalPublicationImpl.setStatusInNauticalPublication(
				statusInNauticalPublication);
		}

		if (status == null) {
			nauticalPublicationImpl.setStatus("");
		}
		else {
			nauticalPublicationImpl.setStatus(status);
		}

		nauticalPublicationImpl.resetOriginalValues();

		return nauticalPublicationImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		nauticalPublicationId = objectInput.readLong();

		groupId = objectInput.readLong();

		companyId = objectInput.readLong();

		userId = objectInput.readLong();
		userName = objectInput.readUTF();
		createDate = objectInput.readLong();
		modifiedDate = objectInput.readLong();
		name = objectInput.readUTF();
		description = objectInput.readUTF();
		details = objectInput.readUTF();
		pubNum = objectInput.readUTF();
		edition = objectInput.readUTF();
		statusInNauticalPublication = objectInput.readUTF();
		status = objectInput.readUTF();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(nauticalPublicationId);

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

		if (name == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(name);
		}

		if (description == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(description);
		}

		if (details == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(details);
		}

		if (pubNum == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(pubNum);
		}

		if (edition == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(edition);
		}

		if (statusInNauticalPublication == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(statusInNauticalPublication);
		}

		if (status == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(status);
		}
	}

	public long nauticalPublicationId;
	public long groupId;
	public long companyId;
	public long userId;
	public String userName;
	public long createDate;
	public long modifiedDate;
	public String name;
	public String description;
	public String details;
	public String pubNum;
	public String edition;
	public String statusInNauticalPublication;
	public String status;

}