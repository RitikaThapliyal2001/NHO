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
 * This class is a wrapper for {@link AbridgedHydrographicNote}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see AbridgedHydrographicNote
 * @generated
 */
public class AbridgedHydrographicNoteWrapper
	extends BaseModelWrapper<AbridgedHydrographicNote>
	implements AbridgedHydrographicNote,
			   ModelWrapper<AbridgedHydrographicNote> {

	public AbridgedHydrographicNoteWrapper(
		AbridgedHydrographicNote abridgedHydrographicNote) {

		super(abridgedHydrographicNote);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put(
			"abridgedHydrographicNoteId", getAbridgedHydrographicNoteId());
		attributes.put("groupId", getGroupId());
		attributes.put("companyId", getCompanyId());
		attributes.put("userId", getUserId());
		attributes.put("userName", getUserName());
		attributes.put("createDate", getCreateDate());
		attributes.put("modifiedDate", getModifiedDate());
		attributes.put("generalLocality", getGeneralLocality());
		attributes.put("chartAffected", getChartAffected());
		attributes.put("editionNumber", getEditionNumber());
		attributes.put("EncAffected", getEncAffected());
		attributes.put("latestUpdateHeld", getLatestUpdateHeld());
		attributes.put("dateTimeOfObservation", getDateTimeOfObservation());
		attributes.put("detailsOfChanges", getDetailsOfChanges());
		attributes.put(
			"positionOfDangerLatitude", getPositionOfDangerLatitude());
		attributes.put(
			"positionOfDangerLongitude", getPositionOfDangerLongitude());
		attributes.put("datum", getDatum());
		attributes.put("nameAndAddress", getNameAndAddress());
		attributes.put("faxNum", getFaxNum());
		attributes.put("email", getEmail());
		attributes.put("phoneNumber", getPhoneNumber());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		Long abridgedHydrographicNoteId = (Long)attributes.get(
			"abridgedHydrographicNoteId");

		if (abridgedHydrographicNoteId != null) {
			setAbridgedHydrographicNoteId(abridgedHydrographicNoteId);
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

		String generalLocality = (String)attributes.get("generalLocality");

		if (generalLocality != null) {
			setGeneralLocality(generalLocality);
		}

		String chartAffected = (String)attributes.get("chartAffected");

		if (chartAffected != null) {
			setChartAffected(chartAffected);
		}

		String editionNumber = (String)attributes.get("editionNumber");

		if (editionNumber != null) {
			setEditionNumber(editionNumber);
		}

		String EncAffected = (String)attributes.get("EncAffected");

		if (EncAffected != null) {
			setEncAffected(EncAffected);
		}

		String latestUpdateHeld = (String)attributes.get("latestUpdateHeld");

		if (latestUpdateHeld != null) {
			setLatestUpdateHeld(latestUpdateHeld);
		}

		String dateTimeOfObservation = (String)attributes.get(
			"dateTimeOfObservation");

		if (dateTimeOfObservation != null) {
			setDateTimeOfObservation(dateTimeOfObservation);
		}

		String detailsOfChanges = (String)attributes.get("detailsOfChanges");

		if (detailsOfChanges != null) {
			setDetailsOfChanges(detailsOfChanges);
		}

		String positionOfDangerLatitude = (String)attributes.get(
			"positionOfDangerLatitude");

		if (positionOfDangerLatitude != null) {
			setPositionOfDangerLatitude(positionOfDangerLatitude);
		}

		String positionOfDangerLongitude = (String)attributes.get(
			"positionOfDangerLongitude");

		if (positionOfDangerLongitude != null) {
			setPositionOfDangerLongitude(positionOfDangerLongitude);
		}

		String datum = (String)attributes.get("datum");

		if (datum != null) {
			setDatum(datum);
		}

		String nameAndAddress = (String)attributes.get("nameAndAddress");

		if (nameAndAddress != null) {
			setNameAndAddress(nameAndAddress);
		}

		String faxNum = (String)attributes.get("faxNum");

		if (faxNum != null) {
			setFaxNum(faxNum);
		}

		String email = (String)attributes.get("email");

		if (email != null) {
			setEmail(email);
		}

		String phoneNumber = (String)attributes.get("phoneNumber");

		if (phoneNumber != null) {
			setPhoneNumber(phoneNumber);
		}
	}

	@Override
	public AbridgedHydrographicNote cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the abridged hydrographic note ID of this abridged hydrographic note.
	 *
	 * @return the abridged hydrographic note ID of this abridged hydrographic note
	 */
	@Override
	public long getAbridgedHydrographicNoteId() {
		return model.getAbridgedHydrographicNoteId();
	}

	/**
	 * Returns the chart affected of this abridged hydrographic note.
	 *
	 * @return the chart affected of this abridged hydrographic note
	 */
	@Override
	public String getChartAffected() {
		return model.getChartAffected();
	}

	/**
	 * Returns the company ID of this abridged hydrographic note.
	 *
	 * @return the company ID of this abridged hydrographic note
	 */
	@Override
	public long getCompanyId() {
		return model.getCompanyId();
	}

	/**
	 * Returns the create date of this abridged hydrographic note.
	 *
	 * @return the create date of this abridged hydrographic note
	 */
	@Override
	public Date getCreateDate() {
		return model.getCreateDate();
	}

	/**
	 * Returns the date time of observation of this abridged hydrographic note.
	 *
	 * @return the date time of observation of this abridged hydrographic note
	 */
	@Override
	public String getDateTimeOfObservation() {
		return model.getDateTimeOfObservation();
	}

	/**
	 * Returns the datum of this abridged hydrographic note.
	 *
	 * @return the datum of this abridged hydrographic note
	 */
	@Override
	public String getDatum() {
		return model.getDatum();
	}

	/**
	 * Returns the details of changes of this abridged hydrographic note.
	 *
	 * @return the details of changes of this abridged hydrographic note
	 */
	@Override
	public String getDetailsOfChanges() {
		return model.getDetailsOfChanges();
	}

	/**
	 * Returns the edition number of this abridged hydrographic note.
	 *
	 * @return the edition number of this abridged hydrographic note
	 */
	@Override
	public String getEditionNumber() {
		return model.getEditionNumber();
	}

	/**
	 * Returns the email of this abridged hydrographic note.
	 *
	 * @return the email of this abridged hydrographic note
	 */
	@Override
	public String getEmail() {
		return model.getEmail();
	}

	/**
	 * Returns the enc affected of this abridged hydrographic note.
	 *
	 * @return the enc affected of this abridged hydrographic note
	 */
	@Override
	public String getEncAffected() {
		return model.getEncAffected();
	}

	/**
	 * Returns the fax num of this abridged hydrographic note.
	 *
	 * @return the fax num of this abridged hydrographic note
	 */
	@Override
	public String getFaxNum() {
		return model.getFaxNum();
	}

	/**
	 * Returns the general locality of this abridged hydrographic note.
	 *
	 * @return the general locality of this abridged hydrographic note
	 */
	@Override
	public String getGeneralLocality() {
		return model.getGeneralLocality();
	}

	/**
	 * Returns the group ID of this abridged hydrographic note.
	 *
	 * @return the group ID of this abridged hydrographic note
	 */
	@Override
	public long getGroupId() {
		return model.getGroupId();
	}

	/**
	 * Returns the latest update held of this abridged hydrographic note.
	 *
	 * @return the latest update held of this abridged hydrographic note
	 */
	@Override
	public String getLatestUpdateHeld() {
		return model.getLatestUpdateHeld();
	}

	/**
	 * Returns the modified date of this abridged hydrographic note.
	 *
	 * @return the modified date of this abridged hydrographic note
	 */
	@Override
	public Date getModifiedDate() {
		return model.getModifiedDate();
	}

	/**
	 * Returns the name and address of this abridged hydrographic note.
	 *
	 * @return the name and address of this abridged hydrographic note
	 */
	@Override
	public String getNameAndAddress() {
		return model.getNameAndAddress();
	}

	/**
	 * Returns the phone number of this abridged hydrographic note.
	 *
	 * @return the phone number of this abridged hydrographic note
	 */
	@Override
	public String getPhoneNumber() {
		return model.getPhoneNumber();
	}

	/**
	 * Returns the position of danger latitude of this abridged hydrographic note.
	 *
	 * @return the position of danger latitude of this abridged hydrographic note
	 */
	@Override
	public String getPositionOfDangerLatitude() {
		return model.getPositionOfDangerLatitude();
	}

	/**
	 * Returns the position of danger longitude of this abridged hydrographic note.
	 *
	 * @return the position of danger longitude of this abridged hydrographic note
	 */
	@Override
	public String getPositionOfDangerLongitude() {
		return model.getPositionOfDangerLongitude();
	}

	/**
	 * Returns the primary key of this abridged hydrographic note.
	 *
	 * @return the primary key of this abridged hydrographic note
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the user ID of this abridged hydrographic note.
	 *
	 * @return the user ID of this abridged hydrographic note
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user name of this abridged hydrographic note.
	 *
	 * @return the user name of this abridged hydrographic note
	 */
	@Override
	public String getUserName() {
		return model.getUserName();
	}

	/**
	 * Returns the user uuid of this abridged hydrographic note.
	 *
	 * @return the user uuid of this abridged hydrographic note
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
	 * Sets the abridged hydrographic note ID of this abridged hydrographic note.
	 *
	 * @param abridgedHydrographicNoteId the abridged hydrographic note ID of this abridged hydrographic note
	 */
	@Override
	public void setAbridgedHydrographicNoteId(long abridgedHydrographicNoteId) {
		model.setAbridgedHydrographicNoteId(abridgedHydrographicNoteId);
	}

	/**
	 * Sets the chart affected of this abridged hydrographic note.
	 *
	 * @param chartAffected the chart affected of this abridged hydrographic note
	 */
	@Override
	public void setChartAffected(String chartAffected) {
		model.setChartAffected(chartAffected);
	}

	/**
	 * Sets the company ID of this abridged hydrographic note.
	 *
	 * @param companyId the company ID of this abridged hydrographic note
	 */
	@Override
	public void setCompanyId(long companyId) {
		model.setCompanyId(companyId);
	}

	/**
	 * Sets the create date of this abridged hydrographic note.
	 *
	 * @param createDate the create date of this abridged hydrographic note
	 */
	@Override
	public void setCreateDate(Date createDate) {
		model.setCreateDate(createDate);
	}

	/**
	 * Sets the date time of observation of this abridged hydrographic note.
	 *
	 * @param dateTimeOfObservation the date time of observation of this abridged hydrographic note
	 */
	@Override
	public void setDateTimeOfObservation(String dateTimeOfObservation) {
		model.setDateTimeOfObservation(dateTimeOfObservation);
	}

	/**
	 * Sets the datum of this abridged hydrographic note.
	 *
	 * @param datum the datum of this abridged hydrographic note
	 */
	@Override
	public void setDatum(String datum) {
		model.setDatum(datum);
	}

	/**
	 * Sets the details of changes of this abridged hydrographic note.
	 *
	 * @param detailsOfChanges the details of changes of this abridged hydrographic note
	 */
	@Override
	public void setDetailsOfChanges(String detailsOfChanges) {
		model.setDetailsOfChanges(detailsOfChanges);
	}

	/**
	 * Sets the edition number of this abridged hydrographic note.
	 *
	 * @param editionNumber the edition number of this abridged hydrographic note
	 */
	@Override
	public void setEditionNumber(String editionNumber) {
		model.setEditionNumber(editionNumber);
	}

	/**
	 * Sets the email of this abridged hydrographic note.
	 *
	 * @param email the email of this abridged hydrographic note
	 */
	@Override
	public void setEmail(String email) {
		model.setEmail(email);
	}

	/**
	 * Sets the enc affected of this abridged hydrographic note.
	 *
	 * @param EncAffected the enc affected of this abridged hydrographic note
	 */
	@Override
	public void setEncAffected(String EncAffected) {
		model.setEncAffected(EncAffected);
	}

	/**
	 * Sets the fax num of this abridged hydrographic note.
	 *
	 * @param faxNum the fax num of this abridged hydrographic note
	 */
	@Override
	public void setFaxNum(String faxNum) {
		model.setFaxNum(faxNum);
	}

	/**
	 * Sets the general locality of this abridged hydrographic note.
	 *
	 * @param generalLocality the general locality of this abridged hydrographic note
	 */
	@Override
	public void setGeneralLocality(String generalLocality) {
		model.setGeneralLocality(generalLocality);
	}

	/**
	 * Sets the group ID of this abridged hydrographic note.
	 *
	 * @param groupId the group ID of this abridged hydrographic note
	 */
	@Override
	public void setGroupId(long groupId) {
		model.setGroupId(groupId);
	}

	/**
	 * Sets the latest update held of this abridged hydrographic note.
	 *
	 * @param latestUpdateHeld the latest update held of this abridged hydrographic note
	 */
	@Override
	public void setLatestUpdateHeld(String latestUpdateHeld) {
		model.setLatestUpdateHeld(latestUpdateHeld);
	}

	/**
	 * Sets the modified date of this abridged hydrographic note.
	 *
	 * @param modifiedDate the modified date of this abridged hydrographic note
	 */
	@Override
	public void setModifiedDate(Date modifiedDate) {
		model.setModifiedDate(modifiedDate);
	}

	/**
	 * Sets the name and address of this abridged hydrographic note.
	 *
	 * @param nameAndAddress the name and address of this abridged hydrographic note
	 */
	@Override
	public void setNameAndAddress(String nameAndAddress) {
		model.setNameAndAddress(nameAndAddress);
	}

	/**
	 * Sets the phone number of this abridged hydrographic note.
	 *
	 * @param phoneNumber the phone number of this abridged hydrographic note
	 */
	@Override
	public void setPhoneNumber(String phoneNumber) {
		model.setPhoneNumber(phoneNumber);
	}

	/**
	 * Sets the position of danger latitude of this abridged hydrographic note.
	 *
	 * @param positionOfDangerLatitude the position of danger latitude of this abridged hydrographic note
	 */
	@Override
	public void setPositionOfDangerLatitude(String positionOfDangerLatitude) {
		model.setPositionOfDangerLatitude(positionOfDangerLatitude);
	}

	/**
	 * Sets the position of danger longitude of this abridged hydrographic note.
	 *
	 * @param positionOfDangerLongitude the position of danger longitude of this abridged hydrographic note
	 */
	@Override
	public void setPositionOfDangerLongitude(String positionOfDangerLongitude) {
		model.setPositionOfDangerLongitude(positionOfDangerLongitude);
	}

	/**
	 * Sets the primary key of this abridged hydrographic note.
	 *
	 * @param primaryKey the primary key of this abridged hydrographic note
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the user ID of this abridged hydrographic note.
	 *
	 * @param userId the user ID of this abridged hydrographic note
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user name of this abridged hydrographic note.
	 *
	 * @param userName the user name of this abridged hydrographic note
	 */
	@Override
	public void setUserName(String userName) {
		model.setUserName(userName);
	}

	/**
	 * Sets the user uuid of this abridged hydrographic note.
	 *
	 * @param userUuid the user uuid of this abridged hydrographic note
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
	protected AbridgedHydrographicNoteWrapper wrap(
		AbridgedHydrographicNote abridgedHydrographicNote) {

		return new AbridgedHydrographicNoteWrapper(abridgedHydrographicNote);
	}

}