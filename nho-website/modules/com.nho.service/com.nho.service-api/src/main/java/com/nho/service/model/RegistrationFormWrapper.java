/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model;

import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * This class is a wrapper for {@link RegistrationForm}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see RegistrationForm
 * @generated
 */
public class RegistrationFormWrapper
	extends BaseModelWrapper<RegistrationForm>
	implements ModelWrapper<RegistrationForm>, RegistrationForm {

	public RegistrationFormWrapper(RegistrationForm registrationForm) {
		super(registrationForm);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("registrationFormId", getRegistrationFormId());
		attributes.put("groupId", getGroupId());
		attributes.put("companyId", getCompanyId());
		attributes.put("userId", getUserId());
		attributes.put("userName", getUserName());
		attributes.put("createDate", getCreateDate());
		attributes.put("modifiedDate", getModifiedDate());
		attributes.put("nameOfTheShip", getNameOfTheShip());
		attributes.put("address", getAddress());
		attributes.put("emailAddress", getEmailAddress());
		attributes.put("mobileNumber", getMobileNumber());
		attributes.put("registrationNumber", getRegistrationNumber());
		attributes.put("status", getStatus());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		Long registrationFormId = (Long)attributes.get("registrationFormId");

		if (registrationFormId != null) {
			setRegistrationFormId(registrationFormId);
		}

		Long groupId = (Long)attributes.get("groupId");

		if (groupId != null) {
			setGroupId(groupId);
		}

		Long companyId = (Long)attributes.get("companyId");

		if (companyId != null) {
			setCompanyId(companyId);
		}

		Long userId = (Long)attributes.get("userId");

		if (userId != null) {
			setUserId(userId);
		}

		String userName = (String)attributes.get("userName");

		if (userName != null) {
			setUserName(userName);
		}

		Date createDate = (Date)attributes.get("createDate");

		if (createDate != null) {
			setCreateDate(createDate);
		}

		Date modifiedDate = (Date)attributes.get("modifiedDate");

		if (modifiedDate != null) {
			setModifiedDate(modifiedDate);
		}

		String nameOfTheShip = (String)attributes.get("nameOfTheShip");

		if (nameOfTheShip != null) {
			setNameOfTheShip(nameOfTheShip);
		}

		String address = (String)attributes.get("address");

		if (address != null) {
			setAddress(address);
		}

		String emailAddress = (String)attributes.get("emailAddress");

		if (emailAddress != null) {
			setEmailAddress(emailAddress);
		}

		String mobileNumber = (String)attributes.get("mobileNumber");

		if (mobileNumber != null) {
			setMobileNumber(mobileNumber);
		}

		String registrationNumber = (String)attributes.get(
			"registrationNumber");

		if (registrationNumber != null) {
			setRegistrationNumber(registrationNumber);
		}

		String status = (String)attributes.get("status");

		if (status != null) {
			setStatus(status);
		}
	}

	@Override
	public RegistrationForm cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the address of this registration form.
	 *
	 * @return the address of this registration form
	 */
	@Override
	public String getAddress() {
		return model.getAddress();
	}

	/**
	 * Returns the company ID of this registration form.
	 *
	 * @return the company ID of this registration form
	 */
	@Override
	public long getCompanyId() {
		return model.getCompanyId();
	}

	/**
	 * Returns the create date of this registration form.
	 *
	 * @return the create date of this registration form
	 */
	@Override
	public Date getCreateDate() {
		return model.getCreateDate();
	}

	/**
	 * Returns the email address of this registration form.
	 *
	 * @return the email address of this registration form
	 */
	@Override
	public String getEmailAddress() {
		return model.getEmailAddress();
	}

	/**
	 * Returns the group ID of this registration form.
	 *
	 * @return the group ID of this registration form
	 */
	@Override
	public long getGroupId() {
		return model.getGroupId();
	}

	/**
	 * Returns the mobile number of this registration form.
	 *
	 * @return the mobile number of this registration form
	 */
	@Override
	public String getMobileNumber() {
		return model.getMobileNumber();
	}

	/**
	 * Returns the modified date of this registration form.
	 *
	 * @return the modified date of this registration form
	 */
	@Override
	public Date getModifiedDate() {
		return model.getModifiedDate();
	}

	/**
	 * Returns the name of the ship of this registration form.
	 *
	 * @return the name of the ship of this registration form
	 */
	@Override
	public String getNameOfTheShip() {
		return model.getNameOfTheShip();
	}

	/**
	 * Returns the primary key of this registration form.
	 *
	 * @return the primary key of this registration form
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the registration form ID of this registration form.
	 *
	 * @return the registration form ID of this registration form
	 */
	@Override
	public long getRegistrationFormId() {
		return model.getRegistrationFormId();
	}

	/**
	 * Returns the registration number of this registration form.
	 *
	 * @return the registration number of this registration form
	 */
	@Override
	public String getRegistrationNumber() {
		return model.getRegistrationNumber();
	}

	/**
	 * Returns the status of this registration form.
	 *
	 * @return the status of this registration form
	 */
	@Override
	public String getStatus() {
		return model.getStatus();
	}

	/**
	 * Returns the user ID of this registration form.
	 *
	 * @return the user ID of this registration form
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user name of this registration form.
	 *
	 * @return the user name of this registration form
	 */
	@Override
	public String getUserName() {
		return model.getUserName();
	}

	/**
	 * Returns the user uuid of this registration form.
	 *
	 * @return the user uuid of this registration form
	 */
	@Override
	public String getUserUuid() {
		return model.getUserUuid();
	}

	@Override
	public void persist() {
		model.persist();
	}

	/**
	 * Sets the address of this registration form.
	 *
	 * @param address the address of this registration form
	 */
	@Override
	public void setAddress(String address) {
		model.setAddress(address);
	}

	/**
	 * Sets the company ID of this registration form.
	 *
	 * @param companyId the company ID of this registration form
	 */
	@Override
	public void setCompanyId(long companyId) {
		model.setCompanyId(companyId);
	}

	/**
	 * Sets the create date of this registration form.
	 *
	 * @param createDate the create date of this registration form
	 */
	@Override
	public void setCreateDate(Date createDate) {
		model.setCreateDate(createDate);
	}

	/**
	 * Sets the email address of this registration form.
	 *
	 * @param emailAddress the email address of this registration form
	 */
	@Override
	public void setEmailAddress(String emailAddress) {
		model.setEmailAddress(emailAddress);
	}

	/**
	 * Sets the group ID of this registration form.
	 *
	 * @param groupId the group ID of this registration form
	 */
	@Override
	public void setGroupId(long groupId) {
		model.setGroupId(groupId);
	}

	/**
	 * Sets the mobile number of this registration form.
	 *
	 * @param mobileNumber the mobile number of this registration form
	 */
	@Override
	public void setMobileNumber(String mobileNumber) {
		model.setMobileNumber(mobileNumber);
	}

	/**
	 * Sets the modified date of this registration form.
	 *
	 * @param modifiedDate the modified date of this registration form
	 */
	@Override
	public void setModifiedDate(Date modifiedDate) {
		model.setModifiedDate(modifiedDate);
	}

	/**
	 * Sets the name of the ship of this registration form.
	 *
	 * @param nameOfTheShip the name of the ship of this registration form
	 */
	@Override
	public void setNameOfTheShip(String nameOfTheShip) {
		model.setNameOfTheShip(nameOfTheShip);
	}

	/**
	 * Sets the primary key of this registration form.
	 *
	 * @param primaryKey the primary key of this registration form
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the registration form ID of this registration form.
	 *
	 * @param registrationFormId the registration form ID of this registration form
	 */
	@Override
	public void setRegistrationFormId(long registrationFormId) {
		model.setRegistrationFormId(registrationFormId);
	}

	/**
	 * Sets the registration number of this registration form.
	 *
	 * @param registrationNumber the registration number of this registration form
	 */
	@Override
	public void setRegistrationNumber(String registrationNumber) {
		model.setRegistrationNumber(registrationNumber);
	}

	/**
	 * Sets the status of this registration form.
	 *
	 * @param status the status of this registration form
	 */
	@Override
	public void setStatus(String status) {
		model.setStatus(status);
	}

	/**
	 * Sets the user ID of this registration form.
	 *
	 * @param userId the user ID of this registration form
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user name of this registration form.
	 *
	 * @param userName the user name of this registration form
	 */
	@Override
	public void setUserName(String userName) {
		model.setUserName(userName);
	}

	/**
	 * Sets the user uuid of this registration form.
	 *
	 * @param userUuid the user uuid of this registration form
	 */
	@Override
	public void setUserUuid(String userUuid) {
		model.setUserUuid(userUuid);
	}

	@Override
	public String toXmlString() {
		return model.toXmlString();
	}

	@Override
	protected RegistrationFormWrapper wrap(RegistrationForm registrationForm) {
		return new RegistrationFormWrapper(registrationForm);
	}

}