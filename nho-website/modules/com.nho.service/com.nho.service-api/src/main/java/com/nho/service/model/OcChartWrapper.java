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
 * This class is a wrapper for {@link OcChart}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see OcChart
 * @generated
 */
public class OcChartWrapper
	extends BaseModelWrapper<OcChart>
	implements ModelWrapper<OcChart>, OcChart {

	public OcChartWrapper(OcChart ocChart) {
		super(ocChart);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("ocChartId", getOcChartId());
		attributes.put("groupId", getGroupId());
		attributes.put("companyId", getCompanyId());
		attributes.put("userId", getUserId());
		attributes.put("userName", getUserName());
		attributes.put("createDate", getCreateDate());
		attributes.put("modifiedDate", getModifiedDate());
		attributes.put("chartNo", getChartNo());
		attributes.put("intValue", getIntValue());
		attributes.put("folio", getFolio());
		attributes.put("name", getName());
		attributes.put("category", getCategory());
		attributes.put("generalArea", getGeneralArea());
		attributes.put("dpub", getDpub());
		attributes.put("reprint", getReprint());
		attributes.put("edition", getEdition());
		attributes.put("scale", getScale());
		attributes.put("enc", getEnc());
		attributes.put("latFrom", getLatFrom());
		attributes.put("longFrom", getLongFrom());
		attributes.put("latTo", getLatTo());
		attributes.put("longTo", getLongTo());
		attributes.put("status", getStatus());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		Long ocChartId = (Long)attributes.get("ocChartId");

		if (ocChartId != null) {
			setOcChartId(ocChartId);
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

		String chartNo = (String)attributes.get("chartNo");

		if (chartNo != null) {
			setChartNo(chartNo);
		}

		String intValue = (String)attributes.get("intValue");

		if (intValue != null) {
			setIntValue(intValue);
		}

		String folio = (String)attributes.get("folio");

		if (folio != null) {
			setFolio(folio);
		}

		String name = (String)attributes.get("name");

		if (name != null) {
			setName(name);
		}

		String category = (String)attributes.get("category");

		if (category != null) {
			setCategory(category);
		}

		String generalArea = (String)attributes.get("generalArea");

		if (generalArea != null) {
			setGeneralArea(generalArea);
		}

		String dpub = (String)attributes.get("dpub");

		if (dpub != null) {
			setDpub(dpub);
		}

		String reprint = (String)attributes.get("reprint");

		if (reprint != null) {
			setReprint(reprint);
		}

		String edition = (String)attributes.get("edition");

		if (edition != null) {
			setEdition(edition);
		}

		String scale = (String)attributes.get("scale");

		if (scale != null) {
			setScale(scale);
		}

		String enc = (String)attributes.get("enc");

		if (enc != null) {
			setEnc(enc);
		}

		String latFrom = (String)attributes.get("latFrom");

		if (latFrom != null) {
			setLatFrom(latFrom);
		}

		String longFrom = (String)attributes.get("longFrom");

		if (longFrom != null) {
			setLongFrom(longFrom);
		}

		String latTo = (String)attributes.get("latTo");

		if (latTo != null) {
			setLatTo(latTo);
		}

		String longTo = (String)attributes.get("longTo");

		if (longTo != null) {
			setLongTo(longTo);
		}

		String status = (String)attributes.get("status");

		if (status != null) {
			setStatus(status);
		}
	}

	@Override
	public OcChart cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the category of this oc chart.
	 *
	 * @return the category of this oc chart
	 */
	@Override
	public String getCategory() {
		return model.getCategory();
	}

	/**
	 * Returns the chart no of this oc chart.
	 *
	 * @return the chart no of this oc chart
	 */
	@Override
	public String getChartNo() {
		return model.getChartNo();
	}

	/**
	 * Returns the company ID of this oc chart.
	 *
	 * @return the company ID of this oc chart
	 */
	@Override
	public long getCompanyId() {
		return model.getCompanyId();
	}

	/**
	 * Returns the create date of this oc chart.
	 *
	 * @return the create date of this oc chart
	 */
	@Override
	public Date getCreateDate() {
		return model.getCreateDate();
	}

	/**
	 * Returns the dpub of this oc chart.
	 *
	 * @return the dpub of this oc chart
	 */
	@Override
	public String getDpub() {
		return model.getDpub();
	}

	/**
	 * Returns the edition of this oc chart.
	 *
	 * @return the edition of this oc chart
	 */
	@Override
	public String getEdition() {
		return model.getEdition();
	}

	/**
	 * Returns the enc of this oc chart.
	 *
	 * @return the enc of this oc chart
	 */
	@Override
	public String getEnc() {
		return model.getEnc();
	}

	/**
	 * Returns the folio of this oc chart.
	 *
	 * @return the folio of this oc chart
	 */
	@Override
	public String getFolio() {
		return model.getFolio();
	}

	/**
	 * Returns the general area of this oc chart.
	 *
	 * @return the general area of this oc chart
	 */
	@Override
	public String getGeneralArea() {
		return model.getGeneralArea();
	}

	/**
	 * Returns the group ID of this oc chart.
	 *
	 * @return the group ID of this oc chart
	 */
	@Override
	public long getGroupId() {
		return model.getGroupId();
	}

	/**
	 * Returns the int value of this oc chart.
	 *
	 * @return the int value of this oc chart
	 */
	@Override
	public String getIntValue() {
		return model.getIntValue();
	}

	/**
	 * Returns the lat from of this oc chart.
	 *
	 * @return the lat from of this oc chart
	 */
	@Override
	public String getLatFrom() {
		return model.getLatFrom();
	}

	/**
	 * Returns the lat to of this oc chart.
	 *
	 * @return the lat to of this oc chart
	 */
	@Override
	public String getLatTo() {
		return model.getLatTo();
	}

	/**
	 * Returns the long from of this oc chart.
	 *
	 * @return the long from of this oc chart
	 */
	@Override
	public String getLongFrom() {
		return model.getLongFrom();
	}

	/**
	 * Returns the long to of this oc chart.
	 *
	 * @return the long to of this oc chart
	 */
	@Override
	public String getLongTo() {
		return model.getLongTo();
	}

	/**
	 * Returns the modified date of this oc chart.
	 *
	 * @return the modified date of this oc chart
	 */
	@Override
	public Date getModifiedDate() {
		return model.getModifiedDate();
	}

	/**
	 * Returns the name of this oc chart.
	 *
	 * @return the name of this oc chart
	 */
	@Override
	public String getName() {
		return model.getName();
	}

	/**
	 * Returns the oc chart ID of this oc chart.
	 *
	 * @return the oc chart ID of this oc chart
	 */
	@Override
	public long getOcChartId() {
		return model.getOcChartId();
	}

	/**
	 * Returns the primary key of this oc chart.
	 *
	 * @return the primary key of this oc chart
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the reprint of this oc chart.
	 *
	 * @return the reprint of this oc chart
	 */
	@Override
	public String getReprint() {
		return model.getReprint();
	}

	/**
	 * Returns the scale of this oc chart.
	 *
	 * @return the scale of this oc chart
	 */
	@Override
	public String getScale() {
		return model.getScale();
	}

	/**
	 * Returns the status of this oc chart.
	 *
	 * @return the status of this oc chart
	 */
	@Override
	public String getStatus() {
		return model.getStatus();
	}

	/**
	 * Returns the user ID of this oc chart.
	 *
	 * @return the user ID of this oc chart
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user name of this oc chart.
	 *
	 * @return the user name of this oc chart
	 */
	@Override
	public String getUserName() {
		return model.getUserName();
	}

	/**
	 * Returns the user uuid of this oc chart.
	 *
	 * @return the user uuid of this oc chart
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
	 * Sets the category of this oc chart.
	 *
	 * @param category the category of this oc chart
	 */
	@Override
	public void setCategory(String category) {
		model.setCategory(category);
	}

	/**
	 * Sets the chart no of this oc chart.
	 *
	 * @param chartNo the chart no of this oc chart
	 */
	@Override
	public void setChartNo(String chartNo) {
		model.setChartNo(chartNo);
	}

	/**
	 * Sets the company ID of this oc chart.
	 *
	 * @param companyId the company ID of this oc chart
	 */
	@Override
	public void setCompanyId(long companyId) {
		model.setCompanyId(companyId);
	}

	/**
	 * Sets the create date of this oc chart.
	 *
	 * @param createDate the create date of this oc chart
	 */
	@Override
	public void setCreateDate(Date createDate) {
		model.setCreateDate(createDate);
	}

	/**
	 * Sets the dpub of this oc chart.
	 *
	 * @param dpub the dpub of this oc chart
	 */
	@Override
	public void setDpub(String dpub) {
		model.setDpub(dpub);
	}

	/**
	 * Sets the edition of this oc chart.
	 *
	 * @param edition the edition of this oc chart
	 */
	@Override
	public void setEdition(String edition) {
		model.setEdition(edition);
	}

	/**
	 * Sets the enc of this oc chart.
	 *
	 * @param enc the enc of this oc chart
	 */
	@Override
	public void setEnc(String enc) {
		model.setEnc(enc);
	}

	/**
	 * Sets the folio of this oc chart.
	 *
	 * @param folio the folio of this oc chart
	 */
	@Override
	public void setFolio(String folio) {
		model.setFolio(folio);
	}

	/**
	 * Sets the general area of this oc chart.
	 *
	 * @param generalArea the general area of this oc chart
	 */
	@Override
	public void setGeneralArea(String generalArea) {
		model.setGeneralArea(generalArea);
	}

	/**
	 * Sets the group ID of this oc chart.
	 *
	 * @param groupId the group ID of this oc chart
	 */
	@Override
	public void setGroupId(long groupId) {
		model.setGroupId(groupId);
	}

	/**
	 * Sets the int value of this oc chart.
	 *
	 * @param intValue the int value of this oc chart
	 */
	@Override
	public void setIntValue(String intValue) {
		model.setIntValue(intValue);
	}

	/**
	 * Sets the lat from of this oc chart.
	 *
	 * @param latFrom the lat from of this oc chart
	 */
	@Override
	public void setLatFrom(String latFrom) {
		model.setLatFrom(latFrom);
	}

	/**
	 * Sets the lat to of this oc chart.
	 *
	 * @param latTo the lat to of this oc chart
	 */
	@Override
	public void setLatTo(String latTo) {
		model.setLatTo(latTo);
	}

	/**
	 * Sets the long from of this oc chart.
	 *
	 * @param longFrom the long from of this oc chart
	 */
	@Override
	public void setLongFrom(String longFrom) {
		model.setLongFrom(longFrom);
	}

	/**
	 * Sets the long to of this oc chart.
	 *
	 * @param longTo the long to of this oc chart
	 */
	@Override
	public void setLongTo(String longTo) {
		model.setLongTo(longTo);
	}

	/**
	 * Sets the modified date of this oc chart.
	 *
	 * @param modifiedDate the modified date of this oc chart
	 */
	@Override
	public void setModifiedDate(Date modifiedDate) {
		model.setModifiedDate(modifiedDate);
	}

	/**
	 * Sets the name of this oc chart.
	 *
	 * @param name the name of this oc chart
	 */
	@Override
	public void setName(String name) {
		model.setName(name);
	}

	/**
	 * Sets the oc chart ID of this oc chart.
	 *
	 * @param ocChartId the oc chart ID of this oc chart
	 */
	@Override
	public void setOcChartId(long ocChartId) {
		model.setOcChartId(ocChartId);
	}

	/**
	 * Sets the primary key of this oc chart.
	 *
	 * @param primaryKey the primary key of this oc chart
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the reprint of this oc chart.
	 *
	 * @param reprint the reprint of this oc chart
	 */
	@Override
	public void setReprint(String reprint) {
		model.setReprint(reprint);
	}

	/**
	 * Sets the scale of this oc chart.
	 *
	 * @param scale the scale of this oc chart
	 */
	@Override
	public void setScale(String scale) {
		model.setScale(scale);
	}

	/**
	 * Sets the status of this oc chart.
	 *
	 * @param status the status of this oc chart
	 */
	@Override
	public void setStatus(String status) {
		model.setStatus(status);
	}

	/**
	 * Sets the user ID of this oc chart.
	 *
	 * @param userId the user ID of this oc chart
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user name of this oc chart.
	 *
	 * @param userName the user name of this oc chart
	 */
	@Override
	public void setUserName(String userName) {
		model.setUserName(userName);
	}

	/**
	 * Sets the user uuid of this oc chart.
	 *
	 * @param userUuid the user uuid of this oc chart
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
	protected OcChartWrapper wrap(OcChart ocChart) {
		return new OcChartWrapper(ocChart);
	}

}