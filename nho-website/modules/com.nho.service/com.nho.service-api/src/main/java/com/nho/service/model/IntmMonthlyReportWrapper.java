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
 * This class is a wrapper for {@link IntmMonthlyReport}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IntmMonthlyReport
 * @generated
 */
public class IntmMonthlyReportWrapper
	extends BaseModelWrapper<IntmMonthlyReport>
	implements IntmMonthlyReport, ModelWrapper<IntmMonthlyReport> {

	public IntmMonthlyReportWrapper(IntmMonthlyReport intmMonthlyReport) {
		super(intmMonthlyReport);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("intmMonthlyReportId", getIntmMonthlyReportId());
		attributes.put("groupId", getGroupId());
		attributes.put("companyId", getCompanyId());
		attributes.put("userId", getUserId());
		attributes.put("userName", getUserName());
		attributes.put("createDate", getCreateDate());
		attributes.put("modifiedDate", getModifiedDate());
		attributes.put("edition", getEdition());
		attributes.put("year", getYear());
		attributes.put("status", getStatus());
		attributes.put("fileEntryId", getFileEntryId());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		Long intmMonthlyReportId = (Long)attributes.get("intmMonthlyReportId");

		if (intmMonthlyReportId != null) {
			setIntmMonthlyReportId(intmMonthlyReportId);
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

		String edition = (String)attributes.get("edition");

		if (edition != null) {
			setEdition(edition);
		}

		String year = (String)attributes.get("year");

		if (year != null) {
			setYear(year);
		}

		String status = (String)attributes.get("status");

		if (status != null) {
			setStatus(status);
		}

		String fileEntryId = (String)attributes.get("fileEntryId");

		if (fileEntryId != null) {
			setFileEntryId(fileEntryId);
		}
	}

	@Override
	public IntmMonthlyReport cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the company ID of this intm monthly report.
	 *
	 * @return the company ID of this intm monthly report
	 */
	@Override
	public long getCompanyId() {
		return model.getCompanyId();
	}

	/**
	 * Returns the create date of this intm monthly report.
	 *
	 * @return the create date of this intm monthly report
	 */
	@Override
	public Date getCreateDate() {
		return model.getCreateDate();
	}

	/**
	 * Returns the edition of this intm monthly report.
	 *
	 * @return the edition of this intm monthly report
	 */
	@Override
	public String getEdition() {
		return model.getEdition();
	}

	/**
	 * Returns the file entry ID of this intm monthly report.
	 *
	 * @return the file entry ID of this intm monthly report
	 */
	@Override
	public String getFileEntryId() {
		return model.getFileEntryId();
	}

	/**
	 * Returns the group ID of this intm monthly report.
	 *
	 * @return the group ID of this intm monthly report
	 */
	@Override
	public long getGroupId() {
		return model.getGroupId();
	}

	/**
	 * Returns the intm monthly report ID of this intm monthly report.
	 *
	 * @return the intm monthly report ID of this intm monthly report
	 */
	@Override
	public long getIntmMonthlyReportId() {
		return model.getIntmMonthlyReportId();
	}

	/**
	 * Returns the modified date of this intm monthly report.
	 *
	 * @return the modified date of this intm monthly report
	 */
	@Override
	public Date getModifiedDate() {
		return model.getModifiedDate();
	}

	/**
	 * Returns the primary key of this intm monthly report.
	 *
	 * @return the primary key of this intm monthly report
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the status of this intm monthly report.
	 *
	 * @return the status of this intm monthly report
	 */
	@Override
	public String getStatus() {
		return model.getStatus();
	}

	/**
	 * Returns the user ID of this intm monthly report.
	 *
	 * @return the user ID of this intm monthly report
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user name of this intm monthly report.
	 *
	 * @return the user name of this intm monthly report
	 */
	@Override
	public String getUserName() {
		return model.getUserName();
	}

	/**
	 * Returns the user uuid of this intm monthly report.
	 *
	 * @return the user uuid of this intm monthly report
	 */
	@Override
	public String getUserUuid() {
		return model.getUserUuid();
	}

	/**
	 * Returns the year of this intm monthly report.
	 *
	 * @return the year of this intm monthly report
	 */
	@Override
	public String getYear() {
		return model.getYear();
	}

	@Override
	public void persist() {
		model.persist();
	}

	/**
	 * Sets the company ID of this intm monthly report.
	 *
	 * @param companyId the company ID of this intm monthly report
	 */
	@Override
	public void setCompanyId(long companyId) {
		model.setCompanyId(companyId);
	}

	/**
	 * Sets the create date of this intm monthly report.
	 *
	 * @param createDate the create date of this intm monthly report
	 */
	@Override
	public void setCreateDate(Date createDate) {
		model.setCreateDate(createDate);
	}

	/**
	 * Sets the edition of this intm monthly report.
	 *
	 * @param edition the edition of this intm monthly report
	 */
	@Override
	public void setEdition(String edition) {
		model.setEdition(edition);
	}

	/**
	 * Sets the file entry ID of this intm monthly report.
	 *
	 * @param fileEntryId the file entry ID of this intm monthly report
	 */
	@Override
	public void setFileEntryId(String fileEntryId) {
		model.setFileEntryId(fileEntryId);
	}

	/**
	 * Sets the group ID of this intm monthly report.
	 *
	 * @param groupId the group ID of this intm monthly report
	 */
	@Override
	public void setGroupId(long groupId) {
		model.setGroupId(groupId);
	}

	/**
	 * Sets the intm monthly report ID of this intm monthly report.
	 *
	 * @param intmMonthlyReportId the intm monthly report ID of this intm monthly report
	 */
	@Override
	public void setIntmMonthlyReportId(long intmMonthlyReportId) {
		model.setIntmMonthlyReportId(intmMonthlyReportId);
	}

	/**
	 * Sets the modified date of this intm monthly report.
	 *
	 * @param modifiedDate the modified date of this intm monthly report
	 */
	@Override
	public void setModifiedDate(Date modifiedDate) {
		model.setModifiedDate(modifiedDate);
	}

	/**
	 * Sets the primary key of this intm monthly report.
	 *
	 * @param primaryKey the primary key of this intm monthly report
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the status of this intm monthly report.
	 *
	 * @param status the status of this intm monthly report
	 */
	@Override
	public void setStatus(String status) {
		model.setStatus(status);
	}

	/**
	 * Sets the user ID of this intm monthly report.
	 *
	 * @param userId the user ID of this intm monthly report
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user name of this intm monthly report.
	 *
	 * @param userName the user name of this intm monthly report
	 */
	@Override
	public void setUserName(String userName) {
		model.setUserName(userName);
	}

	/**
	 * Sets the user uuid of this intm monthly report.
	 *
	 * @param userUuid the user uuid of this intm monthly report
	 */
	@Override
	public void setUserUuid(String userUuid) {
		model.setUserUuid(userUuid);
	}

	/**
	 * Sets the year of this intm monthly report.
	 *
	 * @param year the year of this intm monthly report
	 */
	@Override
	public void setYear(String year) {
		model.setYear(year);
	}

	@Override
	public String toXmlString() {
		return model.toXmlString();
	}

	@Override
	protected IntmMonthlyReportWrapper wrap(
		IntmMonthlyReport intmMonthlyReport) {

		return new IntmMonthlyReportWrapper(intmMonthlyReport);
	}

}