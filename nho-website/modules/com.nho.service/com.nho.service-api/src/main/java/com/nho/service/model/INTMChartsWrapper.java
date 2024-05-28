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
 * This class is a wrapper for {@link INTMCharts}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see INTMCharts
 * @generated
 */
public class INTMChartsWrapper
	extends BaseModelWrapper<INTMCharts>
	implements INTMCharts, ModelWrapper<INTMCharts> {

	public INTMChartsWrapper(INTMCharts intmCharts) {
		super(intmCharts);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("intmChartsId", getIntmChartsId());
		attributes.put("groupId", getGroupId());
		attributes.put("companyId", getCompanyId());
		attributes.put("userId", getUserId());
		attributes.put("userName", getUserName());
		attributes.put("createDate", getCreateDate());
		attributes.put("modifiedDate", getModifiedDate());
		attributes.put("noticeId", getNoticeId());
		attributes.put("intmChartIntId", getIntmChartIntId());
		attributes.put("status", getStatus());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		Long intmChartsId = (Long)attributes.get("intmChartsId");

		if (intmChartsId != null) {
			setIntmChartsId(intmChartsId);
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

		Long noticeId = (Long)attributes.get("noticeId");

		if (noticeId != null) {
			setNoticeId(noticeId);
		}

		Long intmChartIntId = (Long)attributes.get("intmChartIntId");

		if (intmChartIntId != null) {
			setIntmChartIntId(intmChartIntId);
		}

		String status = (String)attributes.get("status");

		if (status != null) {
			setStatus(status);
		}
	}

	@Override
	public INTMCharts cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the company ID of this intm charts.
	 *
	 * @return the company ID of this intm charts
	 */
	@Override
	public long getCompanyId() {
		return model.getCompanyId();
	}

	/**
	 * Returns the create date of this intm charts.
	 *
	 * @return the create date of this intm charts
	 */
	@Override
	public Date getCreateDate() {
		return model.getCreateDate();
	}

	/**
	 * Returns the group ID of this intm charts.
	 *
	 * @return the group ID of this intm charts
	 */
	@Override
	public long getGroupId() {
		return model.getGroupId();
	}

	/**
	 * Returns the intm chart int ID of this intm charts.
	 *
	 * @return the intm chart int ID of this intm charts
	 */
	@Override
	public long getIntmChartIntId() {
		return model.getIntmChartIntId();
	}

	/**
	 * Returns the intm charts ID of this intm charts.
	 *
	 * @return the intm charts ID of this intm charts
	 */
	@Override
	public long getIntmChartsId() {
		return model.getIntmChartsId();
	}

	/**
	 * Returns the modified date of this intm charts.
	 *
	 * @return the modified date of this intm charts
	 */
	@Override
	public Date getModifiedDate() {
		return model.getModifiedDate();
	}

	/**
	 * Returns the notice ID of this intm charts.
	 *
	 * @return the notice ID of this intm charts
	 */
	@Override
	public long getNoticeId() {
		return model.getNoticeId();
	}

	/**
	 * Returns the primary key of this intm charts.
	 *
	 * @return the primary key of this intm charts
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the status of this intm charts.
	 *
	 * @return the status of this intm charts
	 */
	@Override
	public String getStatus() {
		return model.getStatus();
	}

	/**
	 * Returns the user ID of this intm charts.
	 *
	 * @return the user ID of this intm charts
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user name of this intm charts.
	 *
	 * @return the user name of this intm charts
	 */
	@Override
	public String getUserName() {
		return model.getUserName();
	}

	/**
	 * Returns the user uuid of this intm charts.
	 *
	 * @return the user uuid of this intm charts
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
	 * Sets the company ID of this intm charts.
	 *
	 * @param companyId the company ID of this intm charts
	 */
	@Override
	public void setCompanyId(long companyId) {
		model.setCompanyId(companyId);
	}

	/**
	 * Sets the create date of this intm charts.
	 *
	 * @param createDate the create date of this intm charts
	 */
	@Override
	public void setCreateDate(Date createDate) {
		model.setCreateDate(createDate);
	}

	/**
	 * Sets the group ID of this intm charts.
	 *
	 * @param groupId the group ID of this intm charts
	 */
	@Override
	public void setGroupId(long groupId) {
		model.setGroupId(groupId);
	}

	/**
	 * Sets the intm chart int ID of this intm charts.
	 *
	 * @param intmChartIntId the intm chart int ID of this intm charts
	 */
	@Override
	public void setIntmChartIntId(long intmChartIntId) {
		model.setIntmChartIntId(intmChartIntId);
	}

	/**
	 * Sets the intm charts ID of this intm charts.
	 *
	 * @param intmChartsId the intm charts ID of this intm charts
	 */
	@Override
	public void setIntmChartsId(long intmChartsId) {
		model.setIntmChartsId(intmChartsId);
	}

	/**
	 * Sets the modified date of this intm charts.
	 *
	 * @param modifiedDate the modified date of this intm charts
	 */
	@Override
	public void setModifiedDate(Date modifiedDate) {
		model.setModifiedDate(modifiedDate);
	}

	/**
	 * Sets the notice ID of this intm charts.
	 *
	 * @param noticeId the notice ID of this intm charts
	 */
	@Override
	public void setNoticeId(long noticeId) {
		model.setNoticeId(noticeId);
	}

	/**
	 * Sets the primary key of this intm charts.
	 *
	 * @param primaryKey the primary key of this intm charts
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the status of this intm charts.
	 *
	 * @param status the status of this intm charts
	 */
	@Override
	public void setStatus(String status) {
		model.setStatus(status);
	}

	/**
	 * Sets the user ID of this intm charts.
	 *
	 * @param userId the user ID of this intm charts
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user name of this intm charts.
	 *
	 * @param userName the user name of this intm charts
	 */
	@Override
	public void setUserName(String userName) {
		model.setUserName(userName);
	}

	/**
	 * Sets the user uuid of this intm charts.
	 *
	 * @param userUuid the user uuid of this intm charts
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
	protected INTMChartsWrapper wrap(INTMCharts intmCharts) {
		return new INTMChartsWrapper(intmCharts);
	}

}