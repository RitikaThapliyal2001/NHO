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
 * This class is a wrapper for {@link IndiaWinsNavtexAdd}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsNavtexAdd
 * @generated
 */
public class IndiaWinsNavtexAddWrapper
	extends BaseModelWrapper<IndiaWinsNavtexAdd>
	implements IndiaWinsNavtexAdd, ModelWrapper<IndiaWinsNavtexAdd> {

	public IndiaWinsNavtexAddWrapper(IndiaWinsNavtexAdd indiaWinsNavtexAdd) {
		super(indiaWinsNavtexAdd);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("indiaWinsNavtexAddId", getIndiaWinsNavtexAddId());
		attributes.put("groupId", getGroupId());
		attributes.put("companyId", getCompanyId());
		attributes.put("userId", getUserId());
		attributes.put("userName", getUserName());
		attributes.put("createDate", getCreateDate());
		attributes.put("modifiedDate", getModifiedDate());
		attributes.put("latitude", getLatitude());
		attributes.put("latitudeMinute", getLatitudeMinute());
		attributes.put("latitudeAndLatitudeMin", getLatitudeAndLatitudeMin());
		attributes.put("longitude", getLongitude());
		attributes.put("longitudeMinute", getLongitudeMinute());
		attributes.put(
			"longitudeAndLongitudeMinute", getLongitudeAndLongitudeMinute());
		attributes.put("counter", getCounter());
		attributes.put("indiaWinsNavtexId", getIndiaWinsNavtexId());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		Long indiaWinsNavtexAddId = (Long)attributes.get(
			"indiaWinsNavtexAddId");

		if (indiaWinsNavtexAddId != null) {
			setIndiaWinsNavtexAddId(indiaWinsNavtexAddId);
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

		String latitudeAndLatitudeMin = (String)attributes.get(
			"latitudeAndLatitudeMin");

		if (latitudeAndLatitudeMin != null) {
			setLatitudeAndLatitudeMin(latitudeAndLatitudeMin);
		}

		String longitude = (String)attributes.get("longitude");

		if (longitude != null) {
			setLongitude(longitude);
		}

		String longitudeMinute = (String)attributes.get("longitudeMinute");

		if (longitudeMinute != null) {
			setLongitudeMinute(longitudeMinute);
		}

		String longitudeAndLongitudeMinute = (String)attributes.get(
			"longitudeAndLongitudeMinute");

		if (longitudeAndLongitudeMinute != null) {
			setLongitudeAndLongitudeMinute(longitudeAndLongitudeMinute);
		}

		String counter = (String)attributes.get("counter");

		if (counter != null) {
			setCounter(counter);
		}

		Long indiaWinsNavtexId = (Long)attributes.get("indiaWinsNavtexId");

		if (indiaWinsNavtexId != null) {
			setIndiaWinsNavtexId(indiaWinsNavtexId);
		}
	}

	@Override
	public IndiaWinsNavtexAdd cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the company ID of this india wins navtex add.
	 *
	 * @return the company ID of this india wins navtex add
	 */
	@Override
	public long getCompanyId() {
		return model.getCompanyId();
	}

	/**
	 * Returns the counter of this india wins navtex add.
	 *
	 * @return the counter of this india wins navtex add
	 */
	@Override
	public String getCounter() {
		return model.getCounter();
	}

	/**
	 * Returns the create date of this india wins navtex add.
	 *
	 * @return the create date of this india wins navtex add
	 */
	@Override
	public Date getCreateDate() {
		return model.getCreateDate();
	}

	/**
	 * Returns the group ID of this india wins navtex add.
	 *
	 * @return the group ID of this india wins navtex add
	 */
	@Override
	public long getGroupId() {
		return model.getGroupId();
	}

	/**
	 * Returns the india wins navtex add ID of this india wins navtex add.
	 *
	 * @return the india wins navtex add ID of this india wins navtex add
	 */
	@Override
	public long getIndiaWinsNavtexAddId() {
		return model.getIndiaWinsNavtexAddId();
	}

	/**
	 * Returns the india wins navtex ID of this india wins navtex add.
	 *
	 * @return the india wins navtex ID of this india wins navtex add
	 */
	@Override
	public long getIndiaWinsNavtexId() {
		return model.getIndiaWinsNavtexId();
	}

	/**
	 * Returns the latitude of this india wins navtex add.
	 *
	 * @return the latitude of this india wins navtex add
	 */
	@Override
	public String getLatitude() {
		return model.getLatitude();
	}

	/**
	 * Returns the latitude and latitude min of this india wins navtex add.
	 *
	 * @return the latitude and latitude min of this india wins navtex add
	 */
	@Override
	public String getLatitudeAndLatitudeMin() {
		return model.getLatitudeAndLatitudeMin();
	}

	/**
	 * Returns the latitude minute of this india wins navtex add.
	 *
	 * @return the latitude minute of this india wins navtex add
	 */
	@Override
	public String getLatitudeMinute() {
		return model.getLatitudeMinute();
	}

	/**
	 * Returns the longitude of this india wins navtex add.
	 *
	 * @return the longitude of this india wins navtex add
	 */
	@Override
	public String getLongitude() {
		return model.getLongitude();
	}

	/**
	 * Returns the longitude and longitude minute of this india wins navtex add.
	 *
	 * @return the longitude and longitude minute of this india wins navtex add
	 */
	@Override
	public String getLongitudeAndLongitudeMinute() {
		return model.getLongitudeAndLongitudeMinute();
	}

	/**
	 * Returns the longitude minute of this india wins navtex add.
	 *
	 * @return the longitude minute of this india wins navtex add
	 */
	@Override
	public String getLongitudeMinute() {
		return model.getLongitudeMinute();
	}

	/**
	 * Returns the modified date of this india wins navtex add.
	 *
	 * @return the modified date of this india wins navtex add
	 */
	@Override
	public Date getModifiedDate() {
		return model.getModifiedDate();
	}

	/**
	 * Returns the primary key of this india wins navtex add.
	 *
	 * @return the primary key of this india wins navtex add
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the user ID of this india wins navtex add.
	 *
	 * @return the user ID of this india wins navtex add
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user name of this india wins navtex add.
	 *
	 * @return the user name of this india wins navtex add
	 */
	@Override
	public String getUserName() {
		return model.getUserName();
	}

	/**
	 * Returns the user uuid of this india wins navtex add.
	 *
	 * @return the user uuid of this india wins navtex add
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
	 * Sets the company ID of this india wins navtex add.
	 *
	 * @param companyId the company ID of this india wins navtex add
	 */
	@Override
	public void setCompanyId(long companyId) {
		model.setCompanyId(companyId);
	}

	/**
	 * Sets the counter of this india wins navtex add.
	 *
	 * @param counter the counter of this india wins navtex add
	 */
	@Override
	public void setCounter(String counter) {
		model.setCounter(counter);
	}

	/**
	 * Sets the create date of this india wins navtex add.
	 *
	 * @param createDate the create date of this india wins navtex add
	 */
	@Override
	public void setCreateDate(Date createDate) {
		model.setCreateDate(createDate);
	}

	/**
	 * Sets the group ID of this india wins navtex add.
	 *
	 * @param groupId the group ID of this india wins navtex add
	 */
	@Override
	public void setGroupId(long groupId) {
		model.setGroupId(groupId);
	}

	/**
	 * Sets the india wins navtex add ID of this india wins navtex add.
	 *
	 * @param indiaWinsNavtexAddId the india wins navtex add ID of this india wins navtex add
	 */
	@Override
	public void setIndiaWinsNavtexAddId(long indiaWinsNavtexAddId) {
		model.setIndiaWinsNavtexAddId(indiaWinsNavtexAddId);
	}

	/**
	 * Sets the india wins navtex ID of this india wins navtex add.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID of this india wins navtex add
	 */
	@Override
	public void setIndiaWinsNavtexId(long indiaWinsNavtexId) {
		model.setIndiaWinsNavtexId(indiaWinsNavtexId);
	}

	/**
	 * Sets the latitude of this india wins navtex add.
	 *
	 * @param latitude the latitude of this india wins navtex add
	 */
	@Override
	public void setLatitude(String latitude) {
		model.setLatitude(latitude);
	}

	/**
	 * Sets the latitude and latitude min of this india wins navtex add.
	 *
	 * @param latitudeAndLatitudeMin the latitude and latitude min of this india wins navtex add
	 */
	@Override
	public void setLatitudeAndLatitudeMin(String latitudeAndLatitudeMin) {
		model.setLatitudeAndLatitudeMin(latitudeAndLatitudeMin);
	}

	/**
	 * Sets the latitude minute of this india wins navtex add.
	 *
	 * @param latitudeMinute the latitude minute of this india wins navtex add
	 */
	@Override
	public void setLatitudeMinute(String latitudeMinute) {
		model.setLatitudeMinute(latitudeMinute);
	}

	/**
	 * Sets the longitude of this india wins navtex add.
	 *
	 * @param longitude the longitude of this india wins navtex add
	 */
	@Override
	public void setLongitude(String longitude) {
		model.setLongitude(longitude);
	}

	/**
	 * Sets the longitude and longitude minute of this india wins navtex add.
	 *
	 * @param longitudeAndLongitudeMinute the longitude and longitude minute of this india wins navtex add
	 */
	@Override
	public void setLongitudeAndLongitudeMinute(
		String longitudeAndLongitudeMinute) {

		model.setLongitudeAndLongitudeMinute(longitudeAndLongitudeMinute);
	}

	/**
	 * Sets the longitude minute of this india wins navtex add.
	 *
	 * @param longitudeMinute the longitude minute of this india wins navtex add
	 */
	@Override
	public void setLongitudeMinute(String longitudeMinute) {
		model.setLongitudeMinute(longitudeMinute);
	}

	/**
	 * Sets the modified date of this india wins navtex add.
	 *
	 * @param modifiedDate the modified date of this india wins navtex add
	 */
	@Override
	public void setModifiedDate(Date modifiedDate) {
		model.setModifiedDate(modifiedDate);
	}

	/**
	 * Sets the primary key of this india wins navtex add.
	 *
	 * @param primaryKey the primary key of this india wins navtex add
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the user ID of this india wins navtex add.
	 *
	 * @param userId the user ID of this india wins navtex add
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user name of this india wins navtex add.
	 *
	 * @param userName the user name of this india wins navtex add
	 */
	@Override
	public void setUserName(String userName) {
		model.setUserName(userName);
	}

	/**
	 * Sets the user uuid of this india wins navtex add.
	 *
	 * @param userUuid the user uuid of this india wins navtex add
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
	protected IndiaWinsNavtexAddWrapper wrap(
		IndiaWinsNavtexAdd indiaWinsNavtexAdd) {

		return new IndiaWinsNavtexAddWrapper(indiaWinsNavtexAdd);
	}

}