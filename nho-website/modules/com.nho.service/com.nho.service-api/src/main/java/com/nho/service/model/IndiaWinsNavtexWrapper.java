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
 * This class is a wrapper for {@link IndiaWinsNavtex}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsNavtex
 * @generated
 */
public class IndiaWinsNavtexWrapper
	extends BaseModelWrapper<IndiaWinsNavtex>
	implements IndiaWinsNavtex, ModelWrapper<IndiaWinsNavtex> {

	public IndiaWinsNavtexWrapper(IndiaWinsNavtex indiaWinsNavtex) {
		super(indiaWinsNavtex);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("indiaWinsNavtexId", getIndiaWinsNavtexId());
		attributes.put("groupId", getGroupId());
		attributes.put("companyId", getCompanyId());
		attributes.put("userId", getUserId());
		attributes.put("userName", getUserName());
		attributes.put("createDate", getCreateDate());
		attributes.put("modifiedDate", getModifiedDate());
		attributes.put("feature", getFeature());
		attributes.put("type", getType());
		attributes.put("radius", getRadius());
		attributes.put("date", getDate());
		attributes.put("BChar", getBChar());
		attributes.put("identifier", getIdentifier());
		attributes.put("station", getStation());
		attributes.put("latitude", getLatitude());
		attributes.put("longitude", getLongitude());
		attributes.put("place", getPlace());
		attributes.put("charts", getCharts());
		attributes.put("message", getMessage());
		attributes.put("status", getStatus());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		Long indiaWinsNavtexId = (Long)attributes.get("indiaWinsNavtexId");

		if (indiaWinsNavtexId != null) {
			setIndiaWinsNavtexId(indiaWinsNavtexId);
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

		String feature = (String)attributes.get("feature");

		if (feature != null) {
			setFeature(feature);
		}

		String type = (String)attributes.get("type");

		if (type != null) {
			setType(type);
		}

		String radius = (String)attributes.get("radius");

		if (radius != null) {
			setRadius(radius);
		}

		Date date = (Date)attributes.get("date");

		if (date != null) {
			setDate(date);
		}

		String BChar = (String)attributes.get("BChar");

		if (BChar != null) {
			setBChar(BChar);
		}

		String identifier = (String)attributes.get("identifier");

		if (identifier != null) {
			setIdentifier(identifier);
		}

		String station = (String)attributes.get("station");

		if (station != null) {
			setStation(station);
		}

		String latitude = (String)attributes.get("latitude");

		if (latitude != null) {
			setLatitude(latitude);
		}

		String longitude = (String)attributes.get("longitude");

		if (longitude != null) {
			setLongitude(longitude);
		}

		String place = (String)attributes.get("place");

		if (place != null) {
			setPlace(place);
		}

		String charts = (String)attributes.get("charts");

		if (charts != null) {
			setCharts(charts);
		}

		String message = (String)attributes.get("message");

		if (message != null) {
			setMessage(message);
		}

		String status = (String)attributes.get("status");

		if (status != null) {
			setStatus(status);
		}
	}

	@Override
	public IndiaWinsNavtex cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the b char of this india wins navtex.
	 *
	 * @return the b char of this india wins navtex
	 */
	@Override
	public String getBChar() {
		return model.getBChar();
	}

	/**
	 * Returns the charts of this india wins navtex.
	 *
	 * @return the charts of this india wins navtex
	 */
	@Override
	public String getCharts() {
		return model.getCharts();
	}

	/**
	 * Returns the company ID of this india wins navtex.
	 *
	 * @return the company ID of this india wins navtex
	 */
	@Override
	public long getCompanyId() {
		return model.getCompanyId();
	}

	/**
	 * Returns the create date of this india wins navtex.
	 *
	 * @return the create date of this india wins navtex
	 */
	@Override
	public Date getCreateDate() {
		return model.getCreateDate();
	}

	/**
	 * Returns the date of this india wins navtex.
	 *
	 * @return the date of this india wins navtex
	 */
	@Override
	public Date getDate() {
		return model.getDate();
	}

	/**
	 * Returns the feature of this india wins navtex.
	 *
	 * @return the feature of this india wins navtex
	 */
	@Override
	public String getFeature() {
		return model.getFeature();
	}

	/**
	 * Returns the group ID of this india wins navtex.
	 *
	 * @return the group ID of this india wins navtex
	 */
	@Override
	public long getGroupId() {
		return model.getGroupId();
	}

	/**
	 * Returns the identifier of this india wins navtex.
	 *
	 * @return the identifier of this india wins navtex
	 */
	@Override
	public String getIdentifier() {
		return model.getIdentifier();
	}

	/**
	 * Returns the india wins navtex ID of this india wins navtex.
	 *
	 * @return the india wins navtex ID of this india wins navtex
	 */
	@Override
	public long getIndiaWinsNavtexId() {
		return model.getIndiaWinsNavtexId();
	}

	/**
	 * Returns the latitude of this india wins navtex.
	 *
	 * @return the latitude of this india wins navtex
	 */
	@Override
	public String getLatitude() {
		return model.getLatitude();
	}

	/**
	 * Returns the longitude of this india wins navtex.
	 *
	 * @return the longitude of this india wins navtex
	 */
	@Override
	public String getLongitude() {
		return model.getLongitude();
	}

	/**
	 * Returns the message of this india wins navtex.
	 *
	 * @return the message of this india wins navtex
	 */
	@Override
	public String getMessage() {
		return model.getMessage();
	}

	/**
	 * Returns the modified date of this india wins navtex.
	 *
	 * @return the modified date of this india wins navtex
	 */
	@Override
	public Date getModifiedDate() {
		return model.getModifiedDate();
	}

	/**
	 * Returns the place of this india wins navtex.
	 *
	 * @return the place of this india wins navtex
	 */
	@Override
	public String getPlace() {
		return model.getPlace();
	}

	/**
	 * Returns the primary key of this india wins navtex.
	 *
	 * @return the primary key of this india wins navtex
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the radius of this india wins navtex.
	 *
	 * @return the radius of this india wins navtex
	 */
	@Override
	public String getRadius() {
		return model.getRadius();
	}

	/**
	 * Returns the station of this india wins navtex.
	 *
	 * @return the station of this india wins navtex
	 */
	@Override
	public String getStation() {
		return model.getStation();
	}

	/**
	 * Returns the status of this india wins navtex.
	 *
	 * @return the status of this india wins navtex
	 */
	@Override
	public String getStatus() {
		return model.getStatus();
	}

	/**
	 * Returns the type of this india wins navtex.
	 *
	 * @return the type of this india wins navtex
	 */
	@Override
	public String getType() {
		return model.getType();
	}

	/**
	 * Returns the user ID of this india wins navtex.
	 *
	 * @return the user ID of this india wins navtex
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user name of this india wins navtex.
	 *
	 * @return the user name of this india wins navtex
	 */
	@Override
	public String getUserName() {
		return model.getUserName();
	}

	/**
	 * Returns the user uuid of this india wins navtex.
	 *
	 * @return the user uuid of this india wins navtex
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
	 * Sets the b char of this india wins navtex.
	 *
	 * @param BChar the b char of this india wins navtex
	 */
	@Override
	public void setBChar(String BChar) {
		model.setBChar(BChar);
	}

	/**
	 * Sets the charts of this india wins navtex.
	 *
	 * @param charts the charts of this india wins navtex
	 */
	@Override
	public void setCharts(String charts) {
		model.setCharts(charts);
	}

	/**
	 * Sets the company ID of this india wins navtex.
	 *
	 * @param companyId the company ID of this india wins navtex
	 */
	@Override
	public void setCompanyId(long companyId) {
		model.setCompanyId(companyId);
	}

	/**
	 * Sets the create date of this india wins navtex.
	 *
	 * @param createDate the create date of this india wins navtex
	 */
	@Override
	public void setCreateDate(Date createDate) {
		model.setCreateDate(createDate);
	}

	/**
	 * Sets the date of this india wins navtex.
	 *
	 * @param date the date of this india wins navtex
	 */
	@Override
	public void setDate(Date date) {
		model.setDate(date);
	}

	/**
	 * Sets the feature of this india wins navtex.
	 *
	 * @param feature the feature of this india wins navtex
	 */
	@Override
	public void setFeature(String feature) {
		model.setFeature(feature);
	}

	/**
	 * Sets the group ID of this india wins navtex.
	 *
	 * @param groupId the group ID of this india wins navtex
	 */
	@Override
	public void setGroupId(long groupId) {
		model.setGroupId(groupId);
	}

	/**
	 * Sets the identifier of this india wins navtex.
	 *
	 * @param identifier the identifier of this india wins navtex
	 */
	@Override
	public void setIdentifier(String identifier) {
		model.setIdentifier(identifier);
	}

	/**
	 * Sets the india wins navtex ID of this india wins navtex.
	 *
	 * @param indiaWinsNavtexId the india wins navtex ID of this india wins navtex
	 */
	@Override
	public void setIndiaWinsNavtexId(long indiaWinsNavtexId) {
		model.setIndiaWinsNavtexId(indiaWinsNavtexId);
	}

	/**
	 * Sets the latitude of this india wins navtex.
	 *
	 * @param latitude the latitude of this india wins navtex
	 */
	@Override
	public void setLatitude(String latitude) {
		model.setLatitude(latitude);
	}

	/**
	 * Sets the longitude of this india wins navtex.
	 *
	 * @param longitude the longitude of this india wins navtex
	 */
	@Override
	public void setLongitude(String longitude) {
		model.setLongitude(longitude);
	}

	/**
	 * Sets the message of this india wins navtex.
	 *
	 * @param message the message of this india wins navtex
	 */
	@Override
	public void setMessage(String message) {
		model.setMessage(message);
	}

	/**
	 * Sets the modified date of this india wins navtex.
	 *
	 * @param modifiedDate the modified date of this india wins navtex
	 */
	@Override
	public void setModifiedDate(Date modifiedDate) {
		model.setModifiedDate(modifiedDate);
	}

	/**
	 * Sets the place of this india wins navtex.
	 *
	 * @param place the place of this india wins navtex
	 */
	@Override
	public void setPlace(String place) {
		model.setPlace(place);
	}

	/**
	 * Sets the primary key of this india wins navtex.
	 *
	 * @param primaryKey the primary key of this india wins navtex
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the radius of this india wins navtex.
	 *
	 * @param radius the radius of this india wins navtex
	 */
	@Override
	public void setRadius(String radius) {
		model.setRadius(radius);
	}

	/**
	 * Sets the station of this india wins navtex.
	 *
	 * @param station the station of this india wins navtex
	 */
	@Override
	public void setStation(String station) {
		model.setStation(station);
	}

	/**
	 * Sets the status of this india wins navtex.
	 *
	 * @param status the status of this india wins navtex
	 */
	@Override
	public void setStatus(String status) {
		model.setStatus(status);
	}

	/**
	 * Sets the type of this india wins navtex.
	 *
	 * @param type the type of this india wins navtex
	 */
	@Override
	public void setType(String type) {
		model.setType(type);
	}

	/**
	 * Sets the user ID of this india wins navtex.
	 *
	 * @param userId the user ID of this india wins navtex
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user name of this india wins navtex.
	 *
	 * @param userName the user name of this india wins navtex
	 */
	@Override
	public void setUserName(String userName) {
		model.setUserName(userName);
	}

	/**
	 * Sets the user uuid of this india wins navtex.
	 *
	 * @param userUuid the user uuid of this india wins navtex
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
	protected IndiaWinsNavtexWrapper wrap(IndiaWinsNavtex indiaWinsNavtex) {
		return new IndiaWinsNavtexWrapper(indiaWinsNavtex);
	}

}