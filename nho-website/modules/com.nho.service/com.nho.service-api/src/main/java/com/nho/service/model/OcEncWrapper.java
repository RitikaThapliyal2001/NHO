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
 * This class is a wrapper for {@link OcEnc}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see OcEnc
 * @generated
 */
public class OcEncWrapper
	extends BaseModelWrapper<OcEnc> implements ModelWrapper<OcEnc>, OcEnc {

	public OcEncWrapper(OcEnc ocEnc) {
		super(ocEnc);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("ocEncId", getOcEncId());
		attributes.put("groupId", getGroupId());
		attributes.put("companyId", getCompanyId());
		attributes.put("userId", getUserId());
		attributes.put("userName", getUserName());
		attributes.put("createDate", getCreateDate());
		attributes.put("modifiedDate", getModifiedDate());
		attributes.put("category", getCategory());
		attributes.put("EncNum", getEncNum());
		attributes.put("chartNum", getChartNum());
		attributes.put("name", getName());
		attributes.put("scale", getScale());
		attributes.put("Dpub", getDpub());
		attributes.put("ENC", getENC());
		attributes.put("LongFrom", getLongFrom());
		attributes.put("LatFrom", getLatFrom());
		attributes.put("LatTo", getLatTo());
		attributes.put("LongTo", getLongTo());
		attributes.put("status", getStatus());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		Long ocEncId = (Long)attributes.get("ocEncId");

		if (ocEncId != null) {
			setOcEncId(ocEncId);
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

		String category = (String)attributes.get("category");

		if (category != null) {
			setCategory(category);
		}

		String EncNum = (String)attributes.get("EncNum");

		if (EncNum != null) {
			setEncNum(EncNum);
		}

		String chartNum = (String)attributes.get("chartNum");

		if (chartNum != null) {
			setChartNum(chartNum);
		}

		String name = (String)attributes.get("name");

		if (name != null) {
			setName(name);
		}

		String scale = (String)attributes.get("scale");

		if (scale != null) {
			setScale(scale);
		}

		Date Dpub = (Date)attributes.get("Dpub");

		if (Dpub != null) {
			setDpub(Dpub);
		}

		String ENC = (String)attributes.get("ENC");

		if (ENC != null) {
			setENC(ENC);
		}

		String LongFrom = (String)attributes.get("LongFrom");

		if (LongFrom != null) {
			setLongFrom(LongFrom);
		}

		String LatFrom = (String)attributes.get("LatFrom");

		if (LatFrom != null) {
			setLatFrom(LatFrom);
		}

		String LatTo = (String)attributes.get("LatTo");

		if (LatTo != null) {
			setLatTo(LatTo);
		}

		String LongTo = (String)attributes.get("LongTo");

		if (LongTo != null) {
			setLongTo(LongTo);
		}

		String status = (String)attributes.get("status");

		if (status != null) {
			setStatus(status);
		}
	}

	@Override
	public OcEnc cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the category of this oc enc.
	 *
	 * @return the category of this oc enc
	 */
	@Override
	public String getCategory() {
		return model.getCategory();
	}

	/**
	 * Returns the chart num of this oc enc.
	 *
	 * @return the chart num of this oc enc
	 */
	@Override
	public String getChartNum() {
		return model.getChartNum();
	}

	/**
	 * Returns the company ID of this oc enc.
	 *
	 * @return the company ID of this oc enc
	 */
	@Override
	public long getCompanyId() {
		return model.getCompanyId();
	}

	/**
	 * Returns the create date of this oc enc.
	 *
	 * @return the create date of this oc enc
	 */
	@Override
	public Date getCreateDate() {
		return model.getCreateDate();
	}

	/**
	 * Returns the dpub of this oc enc.
	 *
	 * @return the dpub of this oc enc
	 */
	@Override
	public Date getDpub() {
		return model.getDpub();
	}

	/**
	 * Returns the enc of this oc enc.
	 *
	 * @return the enc of this oc enc
	 */
	@Override
	public String getENC() {
		return model.getENC();
	}

	/**
	 * Returns the enc num of this oc enc.
	 *
	 * @return the enc num of this oc enc
	 */
	@Override
	public String getEncNum() {
		return model.getEncNum();
	}

	/**
	 * Returns the group ID of this oc enc.
	 *
	 * @return the group ID of this oc enc
	 */
	@Override
	public long getGroupId() {
		return model.getGroupId();
	}

	/**
	 * Returns the lat from of this oc enc.
	 *
	 * @return the lat from of this oc enc
	 */
	@Override
	public String getLatFrom() {
		return model.getLatFrom();
	}

	/**
	 * Returns the lat to of this oc enc.
	 *
	 * @return the lat to of this oc enc
	 */
	@Override
	public String getLatTo() {
		return model.getLatTo();
	}

	/**
	 * Returns the long from of this oc enc.
	 *
	 * @return the long from of this oc enc
	 */
	@Override
	public String getLongFrom() {
		return model.getLongFrom();
	}

	/**
	 * Returns the long to of this oc enc.
	 *
	 * @return the long to of this oc enc
	 */
	@Override
	public String getLongTo() {
		return model.getLongTo();
	}

	/**
	 * Returns the modified date of this oc enc.
	 *
	 * @return the modified date of this oc enc
	 */
	@Override
	public Date getModifiedDate() {
		return model.getModifiedDate();
	}

	/**
	 * Returns the name of this oc enc.
	 *
	 * @return the name of this oc enc
	 */
	@Override
	public String getName() {
		return model.getName();
	}

	/**
	 * Returns the oc enc ID of this oc enc.
	 *
	 * @return the oc enc ID of this oc enc
	 */
	@Override
	public long getOcEncId() {
		return model.getOcEncId();
	}

	/**
	 * Returns the primary key of this oc enc.
	 *
	 * @return the primary key of this oc enc
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the scale of this oc enc.
	 *
	 * @return the scale of this oc enc
	 */
	@Override
	public String getScale() {
		return model.getScale();
	}

	/**
	 * Returns the status of this oc enc.
	 *
	 * @return the status of this oc enc
	 */
	@Override
	public String getStatus() {
		return model.getStatus();
	}

	/**
	 * Returns the user ID of this oc enc.
	 *
	 * @return the user ID of this oc enc
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user name of this oc enc.
	 *
	 * @return the user name of this oc enc
	 */
	@Override
	public String getUserName() {
		return model.getUserName();
	}

	/**
	 * Returns the user uuid of this oc enc.
	 *
	 * @return the user uuid of this oc enc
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
	 * Sets the category of this oc enc.
	 *
	 * @param category the category of this oc enc
	 */
	@Override
	public void setCategory(String category) {
		model.setCategory(category);
	}

	/**
	 * Sets the chart num of this oc enc.
	 *
	 * @param chartNum the chart num of this oc enc
	 */
	@Override
	public void setChartNum(String chartNum) {
		model.setChartNum(chartNum);
	}

	/**
	 * Sets the company ID of this oc enc.
	 *
	 * @param companyId the company ID of this oc enc
	 */
	@Override
	public void setCompanyId(long companyId) {
		model.setCompanyId(companyId);
	}

	/**
	 * Sets the create date of this oc enc.
	 *
	 * @param createDate the create date of this oc enc
	 */
	@Override
	public void setCreateDate(Date createDate) {
		model.setCreateDate(createDate);
	}

	/**
	 * Sets the dpub of this oc enc.
	 *
	 * @param Dpub the dpub of this oc enc
	 */
	@Override
	public void setDpub(Date Dpub) {
		model.setDpub(Dpub);
	}

	/**
	 * Sets the enc of this oc enc.
	 *
	 * @param ENC the enc of this oc enc
	 */
	@Override
	public void setENC(String ENC) {
		model.setENC(ENC);
	}

	/**
	 * Sets the enc num of this oc enc.
	 *
	 * @param EncNum the enc num of this oc enc
	 */
	@Override
	public void setEncNum(String EncNum) {
		model.setEncNum(EncNum);
	}

	/**
	 * Sets the group ID of this oc enc.
	 *
	 * @param groupId the group ID of this oc enc
	 */
	@Override
	public void setGroupId(long groupId) {
		model.setGroupId(groupId);
	}

	/**
	 * Sets the lat from of this oc enc.
	 *
	 * @param LatFrom the lat from of this oc enc
	 */
	@Override
	public void setLatFrom(String LatFrom) {
		model.setLatFrom(LatFrom);
	}

	/**
	 * Sets the lat to of this oc enc.
	 *
	 * @param LatTo the lat to of this oc enc
	 */
	@Override
	public void setLatTo(String LatTo) {
		model.setLatTo(LatTo);
	}

	/**
	 * Sets the long from of this oc enc.
	 *
	 * @param LongFrom the long from of this oc enc
	 */
	@Override
	public void setLongFrom(String LongFrom) {
		model.setLongFrom(LongFrom);
	}

	/**
	 * Sets the long to of this oc enc.
	 *
	 * @param LongTo the long to of this oc enc
	 */
	@Override
	public void setLongTo(String LongTo) {
		model.setLongTo(LongTo);
	}

	/**
	 * Sets the modified date of this oc enc.
	 *
	 * @param modifiedDate the modified date of this oc enc
	 */
	@Override
	public void setModifiedDate(Date modifiedDate) {
		model.setModifiedDate(modifiedDate);
	}

	/**
	 * Sets the name of this oc enc.
	 *
	 * @param name the name of this oc enc
	 */
	@Override
	public void setName(String name) {
		model.setName(name);
	}

	/**
	 * Sets the oc enc ID of this oc enc.
	 *
	 * @param ocEncId the oc enc ID of this oc enc
	 */
	@Override
	public void setOcEncId(long ocEncId) {
		model.setOcEncId(ocEncId);
	}

	/**
	 * Sets the primary key of this oc enc.
	 *
	 * @param primaryKey the primary key of this oc enc
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the scale of this oc enc.
	 *
	 * @param scale the scale of this oc enc
	 */
	@Override
	public void setScale(String scale) {
		model.setScale(scale);
	}

	/**
	 * Sets the status of this oc enc.
	 *
	 * @param status the status of this oc enc
	 */
	@Override
	public void setStatus(String status) {
		model.setStatus(status);
	}

	/**
	 * Sets the user ID of this oc enc.
	 *
	 * @param userId the user ID of this oc enc
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user name of this oc enc.
	 *
	 * @param userName the user name of this oc enc
	 */
	@Override
	public void setUserName(String userName) {
		model.setUserName(userName);
	}

	/**
	 * Sets the user uuid of this oc enc.
	 *
	 * @param userUuid the user uuid of this oc enc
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
	protected OcEncWrapper wrap(OcEnc ocEnc) {
		return new OcEncWrapper(ocEnc);
	}

}