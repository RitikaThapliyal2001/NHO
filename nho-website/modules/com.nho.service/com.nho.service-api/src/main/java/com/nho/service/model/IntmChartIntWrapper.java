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
 * This class is a wrapper for {@link IntmChartInt}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IntmChartInt
 * @generated
 */
public class IntmChartIntWrapper
	extends BaseModelWrapper<IntmChartInt>
	implements IntmChartInt, ModelWrapper<IntmChartInt> {

	public IntmChartIntWrapper(IntmChartInt intmChartInt) {
		super(intmChartInt);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("intmChartIntId", getIntmChartIntId());
		attributes.put("groupId", getGroupId());
		attributes.put("companyId", getCompanyId());
		attributes.put("userId", getUserId());
		attributes.put("userName", getUserName());
		attributes.put("createDate", getCreateDate());
		attributes.put("modifiedDate", getModifiedDate());
		attributes.put("chartNum", getChartNum());
		attributes.put("intNum", getIntNum());
		attributes.put("editionTitle", getEditionTitle());
		attributes.put("publishedOn", getPublishedOn());
		attributes.put("eDate", getEDate());
		attributes.put("statusInChartInt", getStatusInChartInt());
		attributes.put("status", getStatus());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		Long intmChartIntId = (Long)attributes.get("intmChartIntId");

		if (intmChartIntId != null) {
			setIntmChartIntId(intmChartIntId);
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

		String chartNum = (String)attributes.get("chartNum");

		if (chartNum != null) {
			setChartNum(chartNum);
		}

		String intNum = (String)attributes.get("intNum");

		if (intNum != null) {
			setIntNum(intNum);
		}

		String editionTitle = (String)attributes.get("editionTitle");

		if (editionTitle != null) {
			setEditionTitle(editionTitle);
		}

		Date publishedOn = (Date)attributes.get("publishedOn");

		if (publishedOn != null) {
			setPublishedOn(publishedOn);
		}

		String eDate = (String)attributes.get("eDate");

		if (eDate != null) {
			setEDate(eDate);
		}

		String statusInChartInt = (String)attributes.get("statusInChartInt");

		if (statusInChartInt != null) {
			setStatusInChartInt(statusInChartInt);
		}

		String status = (String)attributes.get("status");

		if (status != null) {
			setStatus(status);
		}
	}

	@Override
	public IntmChartInt cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the chart num of this intm chart int.
	 *
	 * @return the chart num of this intm chart int
	 */
	@Override
	public String getChartNum() {
		return model.getChartNum();
	}

	/**
	 * Returns the company ID of this intm chart int.
	 *
	 * @return the company ID of this intm chart int
	 */
	@Override
	public long getCompanyId() {
		return model.getCompanyId();
	}

	/**
	 * Returns the create date of this intm chart int.
	 *
	 * @return the create date of this intm chart int
	 */
	@Override
	public Date getCreateDate() {
		return model.getCreateDate();
	}

	/**
	 * Returns the e date of this intm chart int.
	 *
	 * @return the e date of this intm chart int
	 */
	@Override
	public String getEDate() {
		return model.getEDate();
	}

	/**
	 * Returns the edition title of this intm chart int.
	 *
	 * @return the edition title of this intm chart int
	 */
	@Override
	public String getEditionTitle() {
		return model.getEditionTitle();
	}

	/**
	 * Returns the group ID of this intm chart int.
	 *
	 * @return the group ID of this intm chart int
	 */
	@Override
	public long getGroupId() {
		return model.getGroupId();
	}

	/**
	 * Returns the intm chart int ID of this intm chart int.
	 *
	 * @return the intm chart int ID of this intm chart int
	 */
	@Override
	public long getIntmChartIntId() {
		return model.getIntmChartIntId();
	}

	/**
	 * Returns the int num of this intm chart int.
	 *
	 * @return the int num of this intm chart int
	 */
	@Override
	public String getIntNum() {
		return model.getIntNum();
	}

	/**
	 * Returns the modified date of this intm chart int.
	 *
	 * @return the modified date of this intm chart int
	 */
	@Override
	public Date getModifiedDate() {
		return model.getModifiedDate();
	}

	/**
	 * Returns the primary key of this intm chart int.
	 *
	 * @return the primary key of this intm chart int
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the published on of this intm chart int.
	 *
	 * @return the published on of this intm chart int
	 */
	@Override
	public Date getPublishedOn() {
		return model.getPublishedOn();
	}

	/**
	 * Returns the status of this intm chart int.
	 *
	 * @return the status of this intm chart int
	 */
	@Override
	public String getStatus() {
		return model.getStatus();
	}

	/**
	 * Returns the status in chart int of this intm chart int.
	 *
	 * @return the status in chart int of this intm chart int
	 */
	@Override
	public String getStatusInChartInt() {
		return model.getStatusInChartInt();
	}

	/**
	 * Returns the user ID of this intm chart int.
	 *
	 * @return the user ID of this intm chart int
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user name of this intm chart int.
	 *
	 * @return the user name of this intm chart int
	 */
	@Override
	public String getUserName() {
		return model.getUserName();
	}

	/**
	 * Returns the user uuid of this intm chart int.
	 *
	 * @return the user uuid of this intm chart int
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
	 * Sets the chart num of this intm chart int.
	 *
	 * @param chartNum the chart num of this intm chart int
	 */
	@Override
	public void setChartNum(String chartNum) {
		model.setChartNum(chartNum);
	}

	/**
	 * Sets the company ID of this intm chart int.
	 *
	 * @param companyId the company ID of this intm chart int
	 */
	@Override
	public void setCompanyId(long companyId) {
		model.setCompanyId(companyId);
	}

	/**
	 * Sets the create date of this intm chart int.
	 *
	 * @param createDate the create date of this intm chart int
	 */
	@Override
	public void setCreateDate(Date createDate) {
		model.setCreateDate(createDate);
	}

	/**
	 * Sets the e date of this intm chart int.
	 *
	 * @param eDate the e date of this intm chart int
	 */
	@Override
	public void setEDate(String eDate) {
		model.setEDate(eDate);
	}

	/**
	 * Sets the edition title of this intm chart int.
	 *
	 * @param editionTitle the edition title of this intm chart int
	 */
	@Override
	public void setEditionTitle(String editionTitle) {
		model.setEditionTitle(editionTitle);
	}

	/**
	 * Sets the group ID of this intm chart int.
	 *
	 * @param groupId the group ID of this intm chart int
	 */
	@Override
	public void setGroupId(long groupId) {
		model.setGroupId(groupId);
	}

	/**
	 * Sets the intm chart int ID of this intm chart int.
	 *
	 * @param intmChartIntId the intm chart int ID of this intm chart int
	 */
	@Override
	public void setIntmChartIntId(long intmChartIntId) {
		model.setIntmChartIntId(intmChartIntId);
	}

	/**
	 * Sets the int num of this intm chart int.
	 *
	 * @param intNum the int num of this intm chart int
	 */
	@Override
	public void setIntNum(String intNum) {
		model.setIntNum(intNum);
	}

	/**
	 * Sets the modified date of this intm chart int.
	 *
	 * @param modifiedDate the modified date of this intm chart int
	 */
	@Override
	public void setModifiedDate(Date modifiedDate) {
		model.setModifiedDate(modifiedDate);
	}

	/**
	 * Sets the primary key of this intm chart int.
	 *
	 * @param primaryKey the primary key of this intm chart int
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the published on of this intm chart int.
	 *
	 * @param publishedOn the published on of this intm chart int
	 */
	@Override
	public void setPublishedOn(Date publishedOn) {
		model.setPublishedOn(publishedOn);
	}

	/**
	 * Sets the status of this intm chart int.
	 *
	 * @param status the status of this intm chart int
	 */
	@Override
	public void setStatus(String status) {
		model.setStatus(status);
	}

	/**
	 * Sets the status in chart int of this intm chart int.
	 *
	 * @param statusInChartInt the status in chart int of this intm chart int
	 */
	@Override
	public void setStatusInChartInt(String statusInChartInt) {
		model.setStatusInChartInt(statusInChartInt);
	}

	/**
	 * Sets the user ID of this intm chart int.
	 *
	 * @param userId the user ID of this intm chart int
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user name of this intm chart int.
	 *
	 * @param userName the user name of this intm chart int
	 */
	@Override
	public void setUserName(String userName) {
		model.setUserName(userName);
	}

	/**
	 * Sets the user uuid of this intm chart int.
	 *
	 * @param userUuid the user uuid of this intm chart int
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
	protected IntmChartIntWrapper wrap(IntmChartInt intmChartInt) {
		return new IntmChartIntWrapper(intmChartInt);
	}

}