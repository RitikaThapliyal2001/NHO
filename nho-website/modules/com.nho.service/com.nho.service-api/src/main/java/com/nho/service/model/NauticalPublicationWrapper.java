/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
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
 * This class is a wrapper for {@link NauticalPublication}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see NauticalPublication
 * @generated
 */
public class NauticalPublicationWrapper
	extends BaseModelWrapper<NauticalPublication>
	implements ModelWrapper<NauticalPublication>, NauticalPublication {

	public NauticalPublicationWrapper(NauticalPublication nauticalPublication) {
		super(nauticalPublication);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("nauticalPublicationId", getNauticalPublicationId());
		attributes.put("groupId", getGroupId());
		attributes.put("companyId", getCompanyId());
		attributes.put("userId", getUserId());
		attributes.put("userName", getUserName());
		attributes.put("createDate", getCreateDate());
		attributes.put("modifiedDate", getModifiedDate());
		attributes.put("name", getName());
		attributes.put("description", getDescription());
		attributes.put("details", getDetails());
		attributes.put("pubNum", getPubNum());
		attributes.put("edition", getEdition());
		attributes.put(
			"statusInNauticalPublication", getStatusInNauticalPublication());
		attributes.put("status", getStatus());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		Long nauticalPublicationId = (Long)attributes.get(
			"nauticalPublicationId");

		if (nauticalPublicationId != null) {
			setNauticalPublicationId(nauticalPublicationId);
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

		String name = (String)attributes.get("name");

		if (name != null) {
			setName(name);
		}

		String description = (String)attributes.get("description");

		if (description != null) {
			setDescription(description);
		}

		String details = (String)attributes.get("details");

		if (details != null) {
			setDetails(details);
		}

		String pubNum = (String)attributes.get("pubNum");

		if (pubNum != null) {
			setPubNum(pubNum);
		}

		String edition = (String)attributes.get("edition");

		if (edition != null) {
			setEdition(edition);
		}

		String statusInNauticalPublication = (String)attributes.get(
			"statusInNauticalPublication");

		if (statusInNauticalPublication != null) {
			setStatusInNauticalPublication(statusInNauticalPublication);
		}

		String status = (String)attributes.get("status");

		if (status != null) {
			setStatus(status);
		}
	}

	@Override
	public NauticalPublication cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the company ID of this nautical publication.
	 *
	 * @return the company ID of this nautical publication
	 */
	@Override
	public long getCompanyId() {
		return model.getCompanyId();
	}

	/**
	 * Returns the create date of this nautical publication.
	 *
	 * @return the create date of this nautical publication
	 */
	@Override
	public Date getCreateDate() {
		return model.getCreateDate();
	}

	/**
	 * Returns the description of this nautical publication.
	 *
	 * @return the description of this nautical publication
	 */
	@Override
	public String getDescription() {
		return model.getDescription();
	}

	/**
	 * Returns the details of this nautical publication.
	 *
	 * @return the details of this nautical publication
	 */
	@Override
	public String getDetails() {
		return model.getDetails();
	}

	/**
	 * Returns the edition of this nautical publication.
	 *
	 * @return the edition of this nautical publication
	 */
	@Override
	public String getEdition() {
		return model.getEdition();
	}

	/**
	 * Returns the group ID of this nautical publication.
	 *
	 * @return the group ID of this nautical publication
	 */
	@Override
	public long getGroupId() {
		return model.getGroupId();
	}

	/**
	 * Returns the modified date of this nautical publication.
	 *
	 * @return the modified date of this nautical publication
	 */
	@Override
	public Date getModifiedDate() {
		return model.getModifiedDate();
	}

	/**
	 * Returns the name of this nautical publication.
	 *
	 * @return the name of this nautical publication
	 */
	@Override
	public String getName() {
		return model.getName();
	}

	/**
	 * Returns the nautical publication ID of this nautical publication.
	 *
	 * @return the nautical publication ID of this nautical publication
	 */
	@Override
	public long getNauticalPublicationId() {
		return model.getNauticalPublicationId();
	}

	/**
	 * Returns the primary key of this nautical publication.
	 *
	 * @return the primary key of this nautical publication
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the pub num of this nautical publication.
	 *
	 * @return the pub num of this nautical publication
	 */
	@Override
	public String getPubNum() {
		return model.getPubNum();
	}

	/**
	 * Returns the status of this nautical publication.
	 *
	 * @return the status of this nautical publication
	 */
	@Override
	public String getStatus() {
		return model.getStatus();
	}

	/**
	 * Returns the status in nautical publication of this nautical publication.
	 *
	 * @return the status in nautical publication of this nautical publication
	 */
	@Override
	public String getStatusInNauticalPublication() {
		return model.getStatusInNauticalPublication();
	}

	/**
	 * Returns the user ID of this nautical publication.
	 *
	 * @return the user ID of this nautical publication
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user name of this nautical publication.
	 *
	 * @return the user name of this nautical publication
	 */
	@Override
	public String getUserName() {
		return model.getUserName();
	}

	/**
	 * Returns the user uuid of this nautical publication.
	 *
	 * @return the user uuid of this nautical publication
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
	 * Sets the company ID of this nautical publication.
	 *
	 * @param companyId the company ID of this nautical publication
	 */
	@Override
	public void setCompanyId(long companyId) {
		model.setCompanyId(companyId);
	}

	/**
	 * Sets the create date of this nautical publication.
	 *
	 * @param createDate the create date of this nautical publication
	 */
	@Override
	public void setCreateDate(Date createDate) {
		model.setCreateDate(createDate);
	}

	/**
	 * Sets the description of this nautical publication.
	 *
	 * @param description the description of this nautical publication
	 */
	@Override
	public void setDescription(String description) {
		model.setDescription(description);
	}

	/**
	 * Sets the details of this nautical publication.
	 *
	 * @param details the details of this nautical publication
	 */
	@Override
	public void setDetails(String details) {
		model.setDetails(details);
	}

	/**
	 * Sets the edition of this nautical publication.
	 *
	 * @param edition the edition of this nautical publication
	 */
	@Override
	public void setEdition(String edition) {
		model.setEdition(edition);
	}

	/**
	 * Sets the group ID of this nautical publication.
	 *
	 * @param groupId the group ID of this nautical publication
	 */
	@Override
	public void setGroupId(long groupId) {
		model.setGroupId(groupId);
	}

	/**
	 * Sets the modified date of this nautical publication.
	 *
	 * @param modifiedDate the modified date of this nautical publication
	 */
	@Override
	public void setModifiedDate(Date modifiedDate) {
		model.setModifiedDate(modifiedDate);
	}

	/**
	 * Sets the name of this nautical publication.
	 *
	 * @param name the name of this nautical publication
	 */
	@Override
	public void setName(String name) {
		model.setName(name);
	}

	/**
	 * Sets the nautical publication ID of this nautical publication.
	 *
	 * @param nauticalPublicationId the nautical publication ID of this nautical publication
	 */
	@Override
	public void setNauticalPublicationId(long nauticalPublicationId) {
		model.setNauticalPublicationId(nauticalPublicationId);
	}

	/**
	 * Sets the primary key of this nautical publication.
	 *
	 * @param primaryKey the primary key of this nautical publication
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the pub num of this nautical publication.
	 *
	 * @param pubNum the pub num of this nautical publication
	 */
	@Override
	public void setPubNum(String pubNum) {
		model.setPubNum(pubNum);
	}

	/**
	 * Sets the status of this nautical publication.
	 *
	 * @param status the status of this nautical publication
	 */
	@Override
	public void setStatus(String status) {
		model.setStatus(status);
	}

	/**
	 * Sets the status in nautical publication of this nautical publication.
	 *
	 * @param statusInNauticalPublication the status in nautical publication of this nautical publication
	 */
	@Override
	public void setStatusInNauticalPublication(
		String statusInNauticalPublication) {

		model.setStatusInNauticalPublication(statusInNauticalPublication);
	}

	/**
	 * Sets the user ID of this nautical publication.
	 *
	 * @param userId the user ID of this nautical publication
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user name of this nautical publication.
	 *
	 * @param userName the user name of this nautical publication
	 */
	@Override
	public void setUserName(String userName) {
		model.setUserName(userName);
	}

	/**
	 * Sets the user uuid of this nautical publication.
	 *
	 * @param userUuid the user uuid of this nautical publication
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
	protected NauticalPublicationWrapper wrap(
		NauticalPublication nauticalPublication) {

		return new NauticalPublicationWrapper(nauticalPublication);
	}

}