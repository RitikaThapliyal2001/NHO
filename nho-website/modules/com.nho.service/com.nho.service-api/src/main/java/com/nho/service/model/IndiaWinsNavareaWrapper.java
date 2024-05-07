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
 * This class is a wrapper for {@link IndiaWinsNavarea}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsNavarea
 * @generated
 */
public class IndiaWinsNavareaWrapper
	extends BaseModelWrapper<IndiaWinsNavarea>
	implements IndiaWinsNavarea, ModelWrapper<IndiaWinsNavarea> {

	public IndiaWinsNavareaWrapper(IndiaWinsNavarea indiaWinsNavarea) {
		super(indiaWinsNavarea);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("indiaWinsNavareaId", getIndiaWinsNavareaId());
		attributes.put("groupId", getGroupId());
		attributes.put("companyId", getCompanyId());
		attributes.put("userId", getUserId());
		attributes.put("userName", getUserName());
		attributes.put("createDate", getCreateDate());
		attributes.put("modifiedDate", getModifiedDate());
		attributes.put("feature", getFeature());
		attributes.put("radius", getRadius());
		attributes.put("date", getDate());
		attributes.put("Type", getType());
		attributes.put("identifier", getIdentifier());
		attributes.put("dtg", getDtg());
		attributes.put("generalArea", getGeneralArea());
		attributes.put("latitude", getLatitude());
		attributes.put("longitude", getLongitude());
		attributes.put("place", getPlace());
		attributes.put("charts", getCharts());
		attributes.put("saveAsNavtex", getSaveAsNavtex());
		attributes.put("message", getMessage());
		attributes.put("status", getStatus());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		Long indiaWinsNavareaId = (Long)attributes.get("indiaWinsNavareaId");

		if (indiaWinsNavareaId != null) {
			setIndiaWinsNavareaId(indiaWinsNavareaId);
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

		String radius = (String)attributes.get("radius");

		if (radius != null) {
			setRadius(radius);
		}

		Date date = (Date)attributes.get("date");

		if (date != null) {
			setDate(date);
		}

		String Type = (String)attributes.get("Type");

		if (Type != null) {
			setType(Type);
		}

		String identifier = (String)attributes.get("identifier");

		if (identifier != null) {
			setIdentifier(identifier);
		}

		String dtg = (String)attributes.get("dtg");

		if (dtg != null) {
			setDtg(dtg);
		}

		String generalArea = (String)attributes.get("generalArea");

		if (generalArea != null) {
			setGeneralArea(generalArea);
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

		String saveAsNavtex = (String)attributes.get("saveAsNavtex");

		if (saveAsNavtex != null) {
			setSaveAsNavtex(saveAsNavtex);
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
	public IndiaWinsNavarea cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the charts of this india wins navarea.
	 *
	 * @return the charts of this india wins navarea
	 */
	@Override
	public String getCharts() {
		return model.getCharts();
	}

	/**
	 * Returns the company ID of this india wins navarea.
	 *
	 * @return the company ID of this india wins navarea
	 */
	@Override
	public long getCompanyId() {
		return model.getCompanyId();
	}

	/**
	 * Returns the create date of this india wins navarea.
	 *
	 * @return the create date of this india wins navarea
	 */
	@Override
	public Date getCreateDate() {
		return model.getCreateDate();
	}

	/**
	 * Returns the date of this india wins navarea.
	 *
	 * @return the date of this india wins navarea
	 */
	@Override
	public Date getDate() {
		return model.getDate();
	}

	/**
	 * Returns the dtg of this india wins navarea.
	 *
	 * @return the dtg of this india wins navarea
	 */
	@Override
	public String getDtg() {
		return model.getDtg();
	}

	/**
	 * Returns the feature of this india wins navarea.
	 *
	 * @return the feature of this india wins navarea
	 */
	@Override
	public String getFeature() {
		return model.getFeature();
	}

	/**
	 * Returns the general area of this india wins navarea.
	 *
	 * @return the general area of this india wins navarea
	 */
	@Override
	public String getGeneralArea() {
		return model.getGeneralArea();
	}

	/**
	 * Returns the group ID of this india wins navarea.
	 *
	 * @return the group ID of this india wins navarea
	 */
	@Override
	public long getGroupId() {
		return model.getGroupId();
	}

	/**
	 * Returns the identifier of this india wins navarea.
	 *
	 * @return the identifier of this india wins navarea
	 */
	@Override
	public String getIdentifier() {
		return model.getIdentifier();
	}

	/**
	 * Returns the india wins navarea ID of this india wins navarea.
	 *
	 * @return the india wins navarea ID of this india wins navarea
	 */
	@Override
	public long getIndiaWinsNavareaId() {
		return model.getIndiaWinsNavareaId();
	}

	/**
	 * Returns the latitude of this india wins navarea.
	 *
	 * @return the latitude of this india wins navarea
	 */
	@Override
	public String getLatitude() {
		return model.getLatitude();
	}

	/**
	 * Returns the longitude of this india wins navarea.
	 *
	 * @return the longitude of this india wins navarea
	 */
	@Override
	public String getLongitude() {
		return model.getLongitude();
	}

	/**
	 * Returns the message of this india wins navarea.
	 *
	 * @return the message of this india wins navarea
	 */
	@Override
	public String getMessage() {
		return model.getMessage();
	}

	/**
	 * Returns the modified date of this india wins navarea.
	 *
	 * @return the modified date of this india wins navarea
	 */
	@Override
	public Date getModifiedDate() {
		return model.getModifiedDate();
	}

	/**
	 * Returns the place of this india wins navarea.
	 *
	 * @return the place of this india wins navarea
	 */
	@Override
	public String getPlace() {
		return model.getPlace();
	}

	/**
	 * Returns the primary key of this india wins navarea.
	 *
	 * @return the primary key of this india wins navarea
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the radius of this india wins navarea.
	 *
	 * @return the radius of this india wins navarea
	 */
	@Override
	public String getRadius() {
		return model.getRadius();
	}

	/**
	 * Returns the save as navtex of this india wins navarea.
	 *
	 * @return the save as navtex of this india wins navarea
	 */
	@Override
	public String getSaveAsNavtex() {
		return model.getSaveAsNavtex();
	}

	/**
	 * Returns the status of this india wins navarea.
	 *
	 * @return the status of this india wins navarea
	 */
	@Override
	public String getStatus() {
		return model.getStatus();
	}

	/**
	 * Returns the type of this india wins navarea.
	 *
	 * @return the type of this india wins navarea
	 */
	@Override
	public String getType() {
		return model.getType();
	}

	/**
	 * Returns the user ID of this india wins navarea.
	 *
	 * @return the user ID of this india wins navarea
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user name of this india wins navarea.
	 *
	 * @return the user name of this india wins navarea
	 */
	@Override
	public String getUserName() {
		return model.getUserName();
	}

	/**
	 * Returns the user uuid of this india wins navarea.
	 *
	 * @return the user uuid of this india wins navarea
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
	 * Sets the charts of this india wins navarea.
	 *
	 * @param charts the charts of this india wins navarea
	 */
	@Override
	public void setCharts(String charts) {
		model.setCharts(charts);
	}

	/**
	 * Sets the company ID of this india wins navarea.
	 *
	 * @param companyId the company ID of this india wins navarea
	 */
	@Override
	public void setCompanyId(long companyId) {
		model.setCompanyId(companyId);
	}

	/**
	 * Sets the create date of this india wins navarea.
	 *
	 * @param createDate the create date of this india wins navarea
	 */
	@Override
	public void setCreateDate(Date createDate) {
		model.setCreateDate(createDate);
	}

	/**
	 * Sets the date of this india wins navarea.
	 *
	 * @param date the date of this india wins navarea
	 */
	@Override
	public void setDate(Date date) {
		model.setDate(date);
	}

	/**
	 * Sets the dtg of this india wins navarea.
	 *
	 * @param dtg the dtg of this india wins navarea
	 */
	@Override
	public void setDtg(String dtg) {
		model.setDtg(dtg);
	}

	/**
	 * Sets the feature of this india wins navarea.
	 *
	 * @param feature the feature of this india wins navarea
	 */
	@Override
	public void setFeature(String feature) {
		model.setFeature(feature);
	}

	/**
	 * Sets the general area of this india wins navarea.
	 *
	 * @param generalArea the general area of this india wins navarea
	 */
	@Override
	public void setGeneralArea(String generalArea) {
		model.setGeneralArea(generalArea);
	}

	/**
	 * Sets the group ID of this india wins navarea.
	 *
	 * @param groupId the group ID of this india wins navarea
	 */
	@Override
	public void setGroupId(long groupId) {
		model.setGroupId(groupId);
	}

	/**
	 * Sets the identifier of this india wins navarea.
	 *
	 * @param identifier the identifier of this india wins navarea
	 */
	@Override
	public void setIdentifier(String identifier) {
		model.setIdentifier(identifier);
	}

	/**
	 * Sets the india wins navarea ID of this india wins navarea.
	 *
	 * @param indiaWinsNavareaId the india wins navarea ID of this india wins navarea
	 */
	@Override
	public void setIndiaWinsNavareaId(long indiaWinsNavareaId) {
		model.setIndiaWinsNavareaId(indiaWinsNavareaId);
	}

	/**
	 * Sets the latitude of this india wins navarea.
	 *
	 * @param latitude the latitude of this india wins navarea
	 */
	@Override
	public void setLatitude(String latitude) {
		model.setLatitude(latitude);
	}

	/**
	 * Sets the longitude of this india wins navarea.
	 *
	 * @param longitude the longitude of this india wins navarea
	 */
	@Override
	public void setLongitude(String longitude) {
		model.setLongitude(longitude);
	}

	/**
	 * Sets the message of this india wins navarea.
	 *
	 * @param message the message of this india wins navarea
	 */
	@Override
	public void setMessage(String message) {
		model.setMessage(message);
	}

	/**
	 * Sets the modified date of this india wins navarea.
	 *
	 * @param modifiedDate the modified date of this india wins navarea
	 */
	@Override
	public void setModifiedDate(Date modifiedDate) {
		model.setModifiedDate(modifiedDate);
	}

	/**
	 * Sets the place of this india wins navarea.
	 *
	 * @param place the place of this india wins navarea
	 */
	@Override
	public void setPlace(String place) {
		model.setPlace(place);
	}

	/**
	 * Sets the primary key of this india wins navarea.
	 *
	 * @param primaryKey the primary key of this india wins navarea
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the radius of this india wins navarea.
	 *
	 * @param radius the radius of this india wins navarea
	 */
	@Override
	public void setRadius(String radius) {
		model.setRadius(radius);
	}

	/**
	 * Sets the save as navtex of this india wins navarea.
	 *
	 * @param saveAsNavtex the save as navtex of this india wins navarea
	 */
	@Override
	public void setSaveAsNavtex(String saveAsNavtex) {
		model.setSaveAsNavtex(saveAsNavtex);
	}

	/**
	 * Sets the status of this india wins navarea.
	 *
	 * @param status the status of this india wins navarea
	 */
	@Override
	public void setStatus(String status) {
		model.setStatus(status);
	}

	/**
	 * Sets the type of this india wins navarea.
	 *
	 * @param Type the type of this india wins navarea
	 */
	@Override
	public void setType(String Type) {
		model.setType(Type);
	}

	/**
	 * Sets the user ID of this india wins navarea.
	 *
	 * @param userId the user ID of this india wins navarea
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user name of this india wins navarea.
	 *
	 * @param userName the user name of this india wins navarea
	 */
	@Override
	public void setUserName(String userName) {
		model.setUserName(userName);
	}

	/**
	 * Sets the user uuid of this india wins navarea.
	 *
	 * @param userUuid the user uuid of this india wins navarea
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
	protected IndiaWinsNavareaWrapper wrap(IndiaWinsNavarea indiaWinsNavarea) {
		return new IndiaWinsNavareaWrapper(indiaWinsNavarea);
	}

}