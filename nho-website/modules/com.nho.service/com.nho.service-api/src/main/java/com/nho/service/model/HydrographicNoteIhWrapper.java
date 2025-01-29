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
 * This class is a wrapper for {@link HydrographicNoteIh}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see HydrographicNoteIh
 * @generated
 */
public class HydrographicNoteIhWrapper
	extends BaseModelWrapper<HydrographicNoteIh>
	implements HydrographicNoteIh, ModelWrapper<HydrographicNoteIh> {

	public HydrographicNoteIhWrapper(HydrographicNoteIh hydrographicNoteIh) {
		super(hydrographicNoteIh);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("hydrographicNoteIhId", getHydrographicNoteIhId());
		attributes.put("groupId", getGroupId());
		attributes.put("companyId", getCompanyId());
		attributes.put("userId", getUserId());
		attributes.put("userName", getUserName());
		attributes.put("createDate", getCreateDate());
		attributes.put("modifiedDate", getModifiedDate());
		attributes.put("date", getDate());
		attributes.put("refNumber", getRefNumber());
		attributes.put("nameOfShip", getNameOfShip());
		attributes.put("address", getAddress());
		attributes.put("telFaxEmailAddress", getTelFaxEmailAddress());
		attributes.put("observationDataAndTime", getObservationDataAndTime());
		attributes.put("objectOfChangesObserved", getObjectOfChangesObserved());
		attributes.put(
			"geographicalPositionLatitude", getGeographicalPositionLatitude());
		attributes.put(
			"geographicalPositionLongitude",
			getGeographicalPositionLongitude());
		attributes.put("positionMethod", getPositionMethod());
		attributes.put("datumUsed", getDatumUsed());
		attributes.put("chartsAffected", getChartsAffected());
		attributes.put("encsAffected", getEncsAffected());
		attributes.put("latestEditionOfIndian", getLatestEditionOfIndian());
		attributes.put("tracingPlotPhotograph", getTracingPlotPhotograph());
		attributes.put("latestUpdateDiskHeld", getLatestUpdateDiskHeld());
		attributes.put(
			"publicationAffectedEdition", getPublicationAffectedEdition());
		attributes.put("pageNum", getPageNum());
		attributes.put("publicationAffected", getPublicationAffected());
		attributes.put("detailsOfDocuments", getDetailsOfDocuments());
		attributes.put("details", getDetails());
		attributes.put("limitationsReporting", getLimitationsReporting());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		Long hydrographicNoteIhId = (Long)attributes.get(
			"hydrographicNoteIhId");

		if (hydrographicNoteIhId != null) {
			setHydrographicNoteIhId(hydrographicNoteIhId);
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

		String date = (String)attributes.get("date");

		if (date != null) {
			setDate(date);
		}

		String refNumber = (String)attributes.get("refNumber");

		if (refNumber != null) {
			setRefNumber(refNumber);
		}

		String nameOfShip = (String)attributes.get("nameOfShip");

		if (nameOfShip != null) {
			setNameOfShip(nameOfShip);
		}

		String address = (String)attributes.get("address");

		if (address != null) {
			setAddress(address);
		}

		String telFaxEmailAddress = (String)attributes.get(
			"telFaxEmailAddress");

		if (telFaxEmailAddress != null) {
			setTelFaxEmailAddress(telFaxEmailAddress);
		}

		String observationDataAndTime = (String)attributes.get(
			"observationDataAndTime");

		if (observationDataAndTime != null) {
			setObservationDataAndTime(observationDataAndTime);
		}

		String objectOfChangesObserved = (String)attributes.get(
			"objectOfChangesObserved");

		if (objectOfChangesObserved != null) {
			setObjectOfChangesObserved(objectOfChangesObserved);
		}

		String geographicalPositionLatitude = (String)attributes.get(
			"geographicalPositionLatitude");

		if (geographicalPositionLatitude != null) {
			setGeographicalPositionLatitude(geographicalPositionLatitude);
		}

		String geographicalPositionLongitude = (String)attributes.get(
			"geographicalPositionLongitude");

		if (geographicalPositionLongitude != null) {
			setGeographicalPositionLongitude(geographicalPositionLongitude);
		}

		String positionMethod = (String)attributes.get("positionMethod");

		if (positionMethod != null) {
			setPositionMethod(positionMethod);
		}

		String datumUsed = (String)attributes.get("datumUsed");

		if (datumUsed != null) {
			setDatumUsed(datumUsed);
		}

		String chartsAffected = (String)attributes.get("chartsAffected");

		if (chartsAffected != null) {
			setChartsAffected(chartsAffected);
		}

		String encsAffected = (String)attributes.get("encsAffected");

		if (encsAffected != null) {
			setEncsAffected(encsAffected);
		}

		String latestEditionOfIndian = (String)attributes.get(
			"latestEditionOfIndian");

		if (latestEditionOfIndian != null) {
			setLatestEditionOfIndian(latestEditionOfIndian);
		}

		String tracingPlotPhotograph = (String)attributes.get(
			"tracingPlotPhotograph");

		if (tracingPlotPhotograph != null) {
			setTracingPlotPhotograph(tracingPlotPhotograph);
		}

		String latestUpdateDiskHeld = (String)attributes.get(
			"latestUpdateDiskHeld");

		if (latestUpdateDiskHeld != null) {
			setLatestUpdateDiskHeld(latestUpdateDiskHeld);
		}

		String publicationAffectedEdition = (String)attributes.get(
			"publicationAffectedEdition");

		if (publicationAffectedEdition != null) {
			setPublicationAffectedEdition(publicationAffectedEdition);
		}

		String pageNum = (String)attributes.get("pageNum");

		if (pageNum != null) {
			setPageNum(pageNum);
		}

		String publicationAffected = (String)attributes.get(
			"publicationAffected");

		if (publicationAffected != null) {
			setPublicationAffected(publicationAffected);
		}

		String detailsOfDocuments = (String)attributes.get(
			"detailsOfDocuments");

		if (detailsOfDocuments != null) {
			setDetailsOfDocuments(detailsOfDocuments);
		}

		String details = (String)attributes.get("details");

		if (details != null) {
			setDetails(details);
		}

		String limitationsReporting = (String)attributes.get(
			"limitationsReporting");

		if (limitationsReporting != null) {
			setLimitationsReporting(limitationsReporting);
		}
	}

	@Override
	public HydrographicNoteIh cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the address of this hydrographic note ih.
	 *
	 * @return the address of this hydrographic note ih
	 */
	@Override
	public String getAddress() {
		return model.getAddress();
	}

	/**
	 * Returns the charts affected of this hydrographic note ih.
	 *
	 * @return the charts affected of this hydrographic note ih
	 */
	@Override
	public String getChartsAffected() {
		return model.getChartsAffected();
	}

	/**
	 * Returns the company ID of this hydrographic note ih.
	 *
	 * @return the company ID of this hydrographic note ih
	 */
	@Override
	public long getCompanyId() {
		return model.getCompanyId();
	}

	/**
	 * Returns the create date of this hydrographic note ih.
	 *
	 * @return the create date of this hydrographic note ih
	 */
	@Override
	public Date getCreateDate() {
		return model.getCreateDate();
	}

	/**
	 * Returns the date of this hydrographic note ih.
	 *
	 * @return the date of this hydrographic note ih
	 */
	@Override
	public String getDate() {
		return model.getDate();
	}

	/**
	 * Returns the datum used of this hydrographic note ih.
	 *
	 * @return the datum used of this hydrographic note ih
	 */
	@Override
	public String getDatumUsed() {
		return model.getDatumUsed();
	}

	/**
	 * Returns the details of this hydrographic note ih.
	 *
	 * @return the details of this hydrographic note ih
	 */
	@Override
	public String getDetails() {
		return model.getDetails();
	}

	/**
	 * Returns the details of documents of this hydrographic note ih.
	 *
	 * @return the details of documents of this hydrographic note ih
	 */
	@Override
	public String getDetailsOfDocuments() {
		return model.getDetailsOfDocuments();
	}

	/**
	 * Returns the encs affected of this hydrographic note ih.
	 *
	 * @return the encs affected of this hydrographic note ih
	 */
	@Override
	public String getEncsAffected() {
		return model.getEncsAffected();
	}

	/**
	 * Returns the geographical position latitude of this hydrographic note ih.
	 *
	 * @return the geographical position latitude of this hydrographic note ih
	 */
	@Override
	public String getGeographicalPositionLatitude() {
		return model.getGeographicalPositionLatitude();
	}

	/**
	 * Returns the geographical position longitude of this hydrographic note ih.
	 *
	 * @return the geographical position longitude of this hydrographic note ih
	 */
	@Override
	public String getGeographicalPositionLongitude() {
		return model.getGeographicalPositionLongitude();
	}

	/**
	 * Returns the group ID of this hydrographic note ih.
	 *
	 * @return the group ID of this hydrographic note ih
	 */
	@Override
	public long getGroupId() {
		return model.getGroupId();
	}

	/**
	 * Returns the hydrographic note ih ID of this hydrographic note ih.
	 *
	 * @return the hydrographic note ih ID of this hydrographic note ih
	 */
	@Override
	public long getHydrographicNoteIhId() {
		return model.getHydrographicNoteIhId();
	}

	/**
	 * Returns the latest edition of indian of this hydrographic note ih.
	 *
	 * @return the latest edition of indian of this hydrographic note ih
	 */
	@Override
	public String getLatestEditionOfIndian() {
		return model.getLatestEditionOfIndian();
	}

	/**
	 * Returns the latest update disk held of this hydrographic note ih.
	 *
	 * @return the latest update disk held of this hydrographic note ih
	 */
	@Override
	public String getLatestUpdateDiskHeld() {
		return model.getLatestUpdateDiskHeld();
	}

	/**
	 * Returns the limitations reporting of this hydrographic note ih.
	 *
	 * @return the limitations reporting of this hydrographic note ih
	 */
	@Override
	public String getLimitationsReporting() {
		return model.getLimitationsReporting();
	}

	/**
	 * Returns the modified date of this hydrographic note ih.
	 *
	 * @return the modified date of this hydrographic note ih
	 */
	@Override
	public Date getModifiedDate() {
		return model.getModifiedDate();
	}

	/**
	 * Returns the name of ship of this hydrographic note ih.
	 *
	 * @return the name of ship of this hydrographic note ih
	 */
	@Override
	public String getNameOfShip() {
		return model.getNameOfShip();
	}

	/**
	 * Returns the object of changes observed of this hydrographic note ih.
	 *
	 * @return the object of changes observed of this hydrographic note ih
	 */
	@Override
	public String getObjectOfChangesObserved() {
		return model.getObjectOfChangesObserved();
	}

	/**
	 * Returns the observation data and time of this hydrographic note ih.
	 *
	 * @return the observation data and time of this hydrographic note ih
	 */
	@Override
	public String getObservationDataAndTime() {
		return model.getObservationDataAndTime();
	}

	/**
	 * Returns the page num of this hydrographic note ih.
	 *
	 * @return the page num of this hydrographic note ih
	 */
	@Override
	public String getPageNum() {
		return model.getPageNum();
	}

	/**
	 * Returns the position method of this hydrographic note ih.
	 *
	 * @return the position method of this hydrographic note ih
	 */
	@Override
	public String getPositionMethod() {
		return model.getPositionMethod();
	}

	/**
	 * Returns the primary key of this hydrographic note ih.
	 *
	 * @return the primary key of this hydrographic note ih
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the publication affected of this hydrographic note ih.
	 *
	 * @return the publication affected of this hydrographic note ih
	 */
	@Override
	public String getPublicationAffected() {
		return model.getPublicationAffected();
	}

	/**
	 * Returns the publication affected edition of this hydrographic note ih.
	 *
	 * @return the publication affected edition of this hydrographic note ih
	 */
	@Override
	public String getPublicationAffectedEdition() {
		return model.getPublicationAffectedEdition();
	}

	/**
	 * Returns the ref number of this hydrographic note ih.
	 *
	 * @return the ref number of this hydrographic note ih
	 */
	@Override
	public String getRefNumber() {
		return model.getRefNumber();
	}

	/**
	 * Returns the tel fax email address of this hydrographic note ih.
	 *
	 * @return the tel fax email address of this hydrographic note ih
	 */
	@Override
	public String getTelFaxEmailAddress() {
		return model.getTelFaxEmailAddress();
	}

	/**
	 * Returns the tracing plot photograph of this hydrographic note ih.
	 *
	 * @return the tracing plot photograph of this hydrographic note ih
	 */
	@Override
	public String getTracingPlotPhotograph() {
		return model.getTracingPlotPhotograph();
	}

	/**
	 * Returns the user ID of this hydrographic note ih.
	 *
	 * @return the user ID of this hydrographic note ih
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user name of this hydrographic note ih.
	 *
	 * @return the user name of this hydrographic note ih
	 */
	@Override
	public String getUserName() {
		return model.getUserName();
	}

	/**
	 * Returns the user uuid of this hydrographic note ih.
	 *
	 * @return the user uuid of this hydrographic note ih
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
	 * Sets the address of this hydrographic note ih.
	 *
	 * @param address the address of this hydrographic note ih
	 */
	@Override
	public void setAddress(String address) {
		model.setAddress(address);
	}

	/**
	 * Sets the charts affected of this hydrographic note ih.
	 *
	 * @param chartsAffected the charts affected of this hydrographic note ih
	 */
	@Override
	public void setChartsAffected(String chartsAffected) {
		model.setChartsAffected(chartsAffected);
	}

	/**
	 * Sets the company ID of this hydrographic note ih.
	 *
	 * @param companyId the company ID of this hydrographic note ih
	 */
	@Override
	public void setCompanyId(long companyId) {
		model.setCompanyId(companyId);
	}

	/**
	 * Sets the create date of this hydrographic note ih.
	 *
	 * @param createDate the create date of this hydrographic note ih
	 */
	@Override
	public void setCreateDate(Date createDate) {
		model.setCreateDate(createDate);
	}

	/**
	 * Sets the date of this hydrographic note ih.
	 *
	 * @param date the date of this hydrographic note ih
	 */
	@Override
	public void setDate(String date) {
		model.setDate(date);
	}

	/**
	 * Sets the datum used of this hydrographic note ih.
	 *
	 * @param datumUsed the datum used of this hydrographic note ih
	 */
	@Override
	public void setDatumUsed(String datumUsed) {
		model.setDatumUsed(datumUsed);
	}

	/**
	 * Sets the details of this hydrographic note ih.
	 *
	 * @param details the details of this hydrographic note ih
	 */
	@Override
	public void setDetails(String details) {
		model.setDetails(details);
	}

	/**
	 * Sets the details of documents of this hydrographic note ih.
	 *
	 * @param detailsOfDocuments the details of documents of this hydrographic note ih
	 */
	@Override
	public void setDetailsOfDocuments(String detailsOfDocuments) {
		model.setDetailsOfDocuments(detailsOfDocuments);
	}

	/**
	 * Sets the encs affected of this hydrographic note ih.
	 *
	 * @param encsAffected the encs affected of this hydrographic note ih
	 */
	@Override
	public void setEncsAffected(String encsAffected) {
		model.setEncsAffected(encsAffected);
	}

	/**
	 * Sets the geographical position latitude of this hydrographic note ih.
	 *
	 * @param geographicalPositionLatitude the geographical position latitude of this hydrographic note ih
	 */
	@Override
	public void setGeographicalPositionLatitude(
		String geographicalPositionLatitude) {

		model.setGeographicalPositionLatitude(geographicalPositionLatitude);
	}

	/**
	 * Sets the geographical position longitude of this hydrographic note ih.
	 *
	 * @param geographicalPositionLongitude the geographical position longitude of this hydrographic note ih
	 */
	@Override
	public void setGeographicalPositionLongitude(
		String geographicalPositionLongitude) {

		model.setGeographicalPositionLongitude(geographicalPositionLongitude);
	}

	/**
	 * Sets the group ID of this hydrographic note ih.
	 *
	 * @param groupId the group ID of this hydrographic note ih
	 */
	@Override
	public void setGroupId(long groupId) {
		model.setGroupId(groupId);
	}

	/**
	 * Sets the hydrographic note ih ID of this hydrographic note ih.
	 *
	 * @param hydrographicNoteIhId the hydrographic note ih ID of this hydrographic note ih
	 */
	@Override
	public void setHydrographicNoteIhId(long hydrographicNoteIhId) {
		model.setHydrographicNoteIhId(hydrographicNoteIhId);
	}

	/**
	 * Sets the latest edition of indian of this hydrographic note ih.
	 *
	 * @param latestEditionOfIndian the latest edition of indian of this hydrographic note ih
	 */
	@Override
	public void setLatestEditionOfIndian(String latestEditionOfIndian) {
		model.setLatestEditionOfIndian(latestEditionOfIndian);
	}

	/**
	 * Sets the latest update disk held of this hydrographic note ih.
	 *
	 * @param latestUpdateDiskHeld the latest update disk held of this hydrographic note ih
	 */
	@Override
	public void setLatestUpdateDiskHeld(String latestUpdateDiskHeld) {
		model.setLatestUpdateDiskHeld(latestUpdateDiskHeld);
	}

	/**
	 * Sets the limitations reporting of this hydrographic note ih.
	 *
	 * @param limitationsReporting the limitations reporting of this hydrographic note ih
	 */
	@Override
	public void setLimitationsReporting(String limitationsReporting) {
		model.setLimitationsReporting(limitationsReporting);
	}

	/**
	 * Sets the modified date of this hydrographic note ih.
	 *
	 * @param modifiedDate the modified date of this hydrographic note ih
	 */
	@Override
	public void setModifiedDate(Date modifiedDate) {
		model.setModifiedDate(modifiedDate);
	}

	/**
	 * Sets the name of ship of this hydrographic note ih.
	 *
	 * @param nameOfShip the name of ship of this hydrographic note ih
	 */
	@Override
	public void setNameOfShip(String nameOfShip) {
		model.setNameOfShip(nameOfShip);
	}

	/**
	 * Sets the object of changes observed of this hydrographic note ih.
	 *
	 * @param objectOfChangesObserved the object of changes observed of this hydrographic note ih
	 */
	@Override
	public void setObjectOfChangesObserved(String objectOfChangesObserved) {
		model.setObjectOfChangesObserved(objectOfChangesObserved);
	}

	/**
	 * Sets the observation data and time of this hydrographic note ih.
	 *
	 * @param observationDataAndTime the observation data and time of this hydrographic note ih
	 */
	@Override
	public void setObservationDataAndTime(String observationDataAndTime) {
		model.setObservationDataAndTime(observationDataAndTime);
	}

	/**
	 * Sets the page num of this hydrographic note ih.
	 *
	 * @param pageNum the page num of this hydrographic note ih
	 */
	@Override
	public void setPageNum(String pageNum) {
		model.setPageNum(pageNum);
	}

	/**
	 * Sets the position method of this hydrographic note ih.
	 *
	 * @param positionMethod the position method of this hydrographic note ih
	 */
	@Override
	public void setPositionMethod(String positionMethod) {
		model.setPositionMethod(positionMethod);
	}

	/**
	 * Sets the primary key of this hydrographic note ih.
	 *
	 * @param primaryKey the primary key of this hydrographic note ih
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the publication affected of this hydrographic note ih.
	 *
	 * @param publicationAffected the publication affected of this hydrographic note ih
	 */
	@Override
	public void setPublicationAffected(String publicationAffected) {
		model.setPublicationAffected(publicationAffected);
	}

	/**
	 * Sets the publication affected edition of this hydrographic note ih.
	 *
	 * @param publicationAffectedEdition the publication affected edition of this hydrographic note ih
	 */
	@Override
	public void setPublicationAffectedEdition(
		String publicationAffectedEdition) {

		model.setPublicationAffectedEdition(publicationAffectedEdition);
	}

	/**
	 * Sets the ref number of this hydrographic note ih.
	 *
	 * @param refNumber the ref number of this hydrographic note ih
	 */
	@Override
	public void setRefNumber(String refNumber) {
		model.setRefNumber(refNumber);
	}

	/**
	 * Sets the tel fax email address of this hydrographic note ih.
	 *
	 * @param telFaxEmailAddress the tel fax email address of this hydrographic note ih
	 */
	@Override
	public void setTelFaxEmailAddress(String telFaxEmailAddress) {
		model.setTelFaxEmailAddress(telFaxEmailAddress);
	}

	/**
	 * Sets the tracing plot photograph of this hydrographic note ih.
	 *
	 * @param tracingPlotPhotograph the tracing plot photograph of this hydrographic note ih
	 */
	@Override
	public void setTracingPlotPhotograph(String tracingPlotPhotograph) {
		model.setTracingPlotPhotograph(tracingPlotPhotograph);
	}

	/**
	 * Sets the user ID of this hydrographic note ih.
	 *
	 * @param userId the user ID of this hydrographic note ih
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user name of this hydrographic note ih.
	 *
	 * @param userName the user name of this hydrographic note ih
	 */
	@Override
	public void setUserName(String userName) {
		model.setUserName(userName);
	}

	/**
	 * Sets the user uuid of this hydrographic note ih.
	 *
	 * @param userUuid the user uuid of this hydrographic note ih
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
	protected HydrographicNoteIhWrapper wrap(
		HydrographicNoteIh hydrographicNoteIh) {

		return new HydrographicNoteIhWrapper(hydrographicNoteIh);
	}

}