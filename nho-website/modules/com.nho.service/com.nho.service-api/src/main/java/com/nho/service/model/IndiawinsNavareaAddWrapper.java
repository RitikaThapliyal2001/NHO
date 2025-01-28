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
 * This class is a wrapper for {@link IndiawinsNavareaAdd}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IndiawinsNavareaAdd
 * @generated
 */
public class IndiawinsNavareaAddWrapper
	extends BaseModelWrapper<IndiawinsNavareaAdd>
	implements IndiawinsNavareaAdd, ModelWrapper<IndiawinsNavareaAdd> {

	public IndiawinsNavareaAddWrapper(IndiawinsNavareaAdd indiawinsNavareaAdd) {
		super(indiawinsNavareaAdd);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("indiawinsNavareaAddId", getIndiawinsNavareaAddId());
		attributes.put("groupId", getGroupId());
		attributes.put("companyId", getCompanyId());
		attributes.put("userId", getUserId());
		attributes.put("userName", getUserName());
		attributes.put("createDate", getCreateDate());
		attributes.put("modifiedDate", getModifiedDate());
		attributes.put("latitude", getLatitude());
		attributes.put("latitudeMinute", getLatitudeMinute());
		attributes.put("longitude", getLongitude());
		attributes.put("longitudeMinute", getLongitudeMinute());
		attributes.put("counter", getCounter());
		attributes.put("indiaWinsNavareaId", getIndiaWinsNavareaId());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		Long indiawinsNavareaAddId = (Long)attributes.get(
			"indiawinsNavareaAddId");

		if (indiawinsNavareaAddId != null) {
			setIndiawinsNavareaAddId(indiawinsNavareaAddId);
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

		String latitude = (String)attributes.get("latitude");

		if (latitude != null) {
			setLatitude(latitude);
		}

		String latitudeMinute = (String)attributes.get("latitudeMinute");

		if (latitudeMinute != null) {
			setLatitudeMinute(latitudeMinute);
		}

		String longitude = (String)attributes.get("longitude");

		if (longitude != null) {
			setLongitude(longitude);
		}

		String longitudeMinute = (String)attributes.get("longitudeMinute");

		if (longitudeMinute != null) {
			setLongitudeMinute(longitudeMinute);
		}

		String counter = (String)attributes.get("counter");

		if (counter != null) {
			setCounter(counter);
		}

		Long indiaWinsNavareaId = (Long)attributes.get("indiaWinsNavareaId");

		if (indiaWinsNavareaId != null) {
			setIndiaWinsNavareaId(indiaWinsNavareaId);
		}
	}

	@Override
	public IndiawinsNavareaAdd cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the company ID of this indiawins navarea add.
	 *
	 * @return the company ID of this indiawins navarea add
	 */
	@Override
	public long getCompanyId() {
		return model.getCompanyId();
	}

	/**
	 * Returns the counter of this indiawins navarea add.
	 *
	 * @return the counter of this indiawins navarea add
	 */
	@Override
	public String getCounter() {
		return model.getCounter();
	}

	/**
	 * Returns the create date of this indiawins navarea add.
	 *
	 * @return the create date of this indiawins navarea add
	 */
	@Override
	public Date getCreateDate() {
		return model.getCreateDate();
	}

	/**
	 * Returns the group ID of this indiawins navarea add.
	 *
	 * @return the group ID of this indiawins navarea add
	 */
	@Override
	public long getGroupId() {
		return model.getGroupId();
	}

	/**
	 * Returns the indiawins navarea add ID of this indiawins navarea add.
	 *
	 * @return the indiawins navarea add ID of this indiawins navarea add
	 */
	@Override
	public long getIndiawinsNavareaAddId() {
		return model.getIndiawinsNavareaAddId();
	}

	/**
	 * Returns the india wins navarea ID of this indiawins navarea add.
	 *
	 * @return the india wins navarea ID of this indiawins navarea add
	 */
	@Override
	public long getIndiaWinsNavareaId() {
		return model.getIndiaWinsNavareaId();
	}

	/**
	 * Returns the latitude of this indiawins navarea add.
	 *
	 * @return the latitude of this indiawins navarea add
	 */
	@Override
	public String getLatitude() {
		return model.getLatitude();
	}

	/**
	 * Returns the latitude minute of this indiawins navarea add.
	 *
	 * @return the latitude minute of this indiawins navarea add
	 */
	@Override
	public String getLatitudeMinute() {
		return model.getLatitudeMinute();
	}

	/**
	 * Returns the longitude of this indiawins navarea add.
	 *
	 * @return the longitude of this indiawins navarea add
	 */
	@Override
	public String getLongitude() {
		return model.getLongitude();
	}

	/**
	 * Returns the longitude minute of this indiawins navarea add.
	 *
	 * @return the longitude minute of this indiawins navarea add
	 */
	@Override
	public String getLongitudeMinute() {
		return model.getLongitudeMinute();
	}

	/**
	 * Returns the modified date of this indiawins navarea add.
	 *
	 * @return the modified date of this indiawins navarea add
	 */
	@Override
	public Date getModifiedDate() {
		return model.getModifiedDate();
	}

	/**
	 * Returns the primary key of this indiawins navarea add.
	 *
	 * @return the primary key of this indiawins navarea add
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the user ID of this indiawins navarea add.
	 *
	 * @return the user ID of this indiawins navarea add
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user name of this indiawins navarea add.
	 *
	 * @return the user name of this indiawins navarea add
	 */
	@Override
	public String getUserName() {
		return model.getUserName();
	}

	/**
	 * Returns the user uuid of this indiawins navarea add.
	 *
	 * @return the user uuid of this indiawins navarea add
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
	 * Sets the company ID of this indiawins navarea add.
	 *
	 * @param companyId the company ID of this indiawins navarea add
	 */
	@Override
	public void setCompanyId(long companyId) {
		model.setCompanyId(companyId);
	}

	/**
	 * Sets the counter of this indiawins navarea add.
	 *
	 * @param counter the counter of this indiawins navarea add
	 */
	@Override
	public void setCounter(String counter) {
		model.setCounter(counter);
	}

	/**
	 * Sets the create date of this indiawins navarea add.
	 *
	 * @param createDate the create date of this indiawins navarea add
	 */
	@Override
	public void setCreateDate(Date createDate) {
		model.setCreateDate(createDate);
	}

	/**
	 * Sets the group ID of this indiawins navarea add.
	 *
	 * @param groupId the group ID of this indiawins navarea add
	 */
	@Override
	public void setGroupId(long groupId) {
		model.setGroupId(groupId);
	}

	/**
	 * Sets the indiawins navarea add ID of this indiawins navarea add.
	 *
	 * @param indiawinsNavareaAddId the indiawins navarea add ID of this indiawins navarea add
	 */
	@Override
	public void setIndiawinsNavareaAddId(long indiawinsNavareaAddId) {
		model.setIndiawinsNavareaAddId(indiawinsNavareaAddId);
	}

	/**
	 * Sets the india wins navarea ID of this indiawins navarea add.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID of this indiawins navarea add
	 */
	@Override
	public void setIndiaWinsNavareaId(long indiaWinsNavareaId) {
		model.setIndiaWinsNavareaId(indiaWinsNavareaId);
	}

	/**
	 * Sets the latitude of this indiawins navarea add.
	 *
	 * @param latitude the latitude of this indiawins navarea add
	 */
	@Override
	public void setLatitude(String latitude) {
		model.setLatitude(latitude);
	}

	/**
	 * Sets the latitude minute of this indiawins navarea add.
	 *
	 * @param latitudeMinute the latitude minute of this indiawins navarea add
	 */
	@Override
	public void setLatitudeMinute(String latitudeMinute) {
		model.setLatitudeMinute(latitudeMinute);
	}

	/**
	 * Sets the longitude of this indiawins navarea add.
	 *
	 * @param longitude the longitude of this indiawins navarea add
	 */
	@Override
	public void setLongitude(String longitude) {
		model.setLongitude(longitude);
	}

	/**
	 * Sets the longitude minute of this indiawins navarea add.
	 *
	 * @param longitudeMinute the longitude minute of this indiawins navarea add
	 */
	@Override
	public void setLongitudeMinute(String longitudeMinute) {
		model.setLongitudeMinute(longitudeMinute);
	}

	/**
	 * Sets the modified date of this indiawins navarea add.
	 *
	 * @param modifiedDate the modified date of this indiawins navarea add
	 */
	@Override
	public void setModifiedDate(Date modifiedDate) {
		model.setModifiedDate(modifiedDate);
	}

	/**
	 * Sets the primary key of this indiawins navarea add.
	 *
	 * @param primaryKey the primary key of this indiawins navarea add
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the user ID of this indiawins navarea add.
	 *
	 * @param userId the user ID of this indiawins navarea add
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user name of this indiawins navarea add.
	 *
	 * @param userName the user name of this indiawins navarea add
	 */
	@Override
	public void setUserName(String userName) {
		model.setUserName(userName);
	}

	/**
	 * Sets the user uuid of this indiawins navarea add.
	 *
	 * @param userUuid the user uuid of this indiawins navarea add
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
	protected IndiawinsNavareaAddWrapper wrap(
		IndiawinsNavareaAdd indiawinsNavareaAdd) {

		return new IndiawinsNavareaAddWrapper(indiawinsNavareaAdd);
	}

}