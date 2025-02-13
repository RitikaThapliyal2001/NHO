/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model.impl;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import com.nho.service.model.RegistrationForm;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing RegistrationForm in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class RegistrationFormCacheModel
	implements CacheModel<RegistrationForm>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof RegistrationFormCacheModel)) {
			return false;
		}

		RegistrationFormCacheModel registrationFormCacheModel =
			(RegistrationFormCacheModel)object;

		if (registrationFormId ==
				registrationFormCacheModel.registrationFormId) {

			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, registrationFormId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(27);

		sb.append("{registrationFormId=");
		sb.append(registrationFormId);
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
		sb.append(", nameOfTheShip=");
		sb.append(nameOfTheShip);
		sb.append(", address=");
		sb.append(address);
		sb.append(", emailAddress=");
		sb.append(emailAddress);
		sb.append(", mobileNumber=");
		sb.append(mobileNumber);
		sb.append(", registrationNumber=");
		sb.append(registrationNumber);
		sb.append(", status=");
		sb.append(status);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public RegistrationForm toEntityModel() {
		RegistrationFormImpl registrationFormImpl = new RegistrationFormImpl();

		registrationFormImpl.setRegistrationFormId(registrationFormId);
		registrationFormImpl.setGroupId(groupId);
		registrationFormImpl.setCompanyId(companyId);
		registrationFormImpl.setUserId(userId);

		if (userName == null) {
			registrationFormImpl.setUserName("");
		}
		else {
			registrationFormImpl.setUserName(userName);
		}

		if (createDate == Long.MIN_VALUE) {
			registrationFormImpl.setCreateDate(null);
		}
		else {
			registrationFormImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			registrationFormImpl.setModifiedDate(null);
		}
		else {
			registrationFormImpl.setModifiedDate(new Date(modifiedDate));
		}

		if (nameOfTheShip == null) {
			registrationFormImpl.setNameOfTheShip("");
		}
		else {
			registrationFormImpl.setNameOfTheShip(nameOfTheShip);
		}

		if (address == null) {
			registrationFormImpl.setAddress("");
		}
		else {
			registrationFormImpl.setAddress(address);
		}

		if (emailAddress == null) {
			registrationFormImpl.setEmailAddress("");
		}
		else {
			registrationFormImpl.setEmailAddress(emailAddress);
		}

		if (mobileNumber == null) {
			registrationFormImpl.setMobileNumber("");
		}
		else {
			registrationFormImpl.setMobileNumber(mobileNumber);
		}

		if (registrationNumber == null) {
			registrationFormImpl.setRegistrationNumber("");
		}
		else {
			registrationFormImpl.setRegistrationNumber(registrationNumber);
		}

		if (status == null) {
			registrationFormImpl.setStatus("");
		}
		else {
			registrationFormImpl.setStatus(status);
		}

		registrationFormImpl.resetOriginalValues();

		return registrationFormImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		registrationFormId = objectInput.readLong();

		groupId = objectInput.readLong();

		companyId = objectInput.readLong();

		userId = objectInput.readLong();
		userName = objectInput.readUTF();
		createDate = objectInput.readLong();
		modifiedDate = objectInput.readLong();
		nameOfTheShip = objectInput.readUTF();
		address = objectInput.readUTF();
		emailAddress = objectInput.readUTF();
		mobileNumber = objectInput.readUTF();
		registrationNumber = objectInput.readUTF();
		status = objectInput.readUTF();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		objectOutput.writeLong(registrationFormId);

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

		if (nameOfTheShip == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(nameOfTheShip);
		}

		if (address == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(address);
		}

		if (emailAddress == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(emailAddress);
		}

		if (mobileNumber == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(mobileNumber);
		}

		if (registrationNumber == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(registrationNumber);
		}

		if (status == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(status);
		}
	}

	public long registrationFormId;
	public long groupId;
	public long companyId;
	public long userId;
	public String userName;
	public long createDate;
	public long modifiedDate;
	public String nameOfTheShip;
	public String address;
	public String emailAddress;
	public String mobileNumber;
	public String registrationNumber;
	public String status;

}