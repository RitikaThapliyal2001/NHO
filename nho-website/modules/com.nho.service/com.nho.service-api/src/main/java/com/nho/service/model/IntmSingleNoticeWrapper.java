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
 * This class is a wrapper for {@link IntmSingleNotice}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see IntmSingleNotice
 * @generated
 */
public class IntmSingleNoticeWrapper
	extends BaseModelWrapper<IntmSingleNotice>
	implements IntmSingleNotice, ModelWrapper<IntmSingleNotice> {

	public IntmSingleNoticeWrapper(IntmSingleNotice intmSingleNotice) {
		super(intmSingleNotice);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("intmSingleNoticeId", getIntmSingleNoticeId());
		attributes.put("groupId", getGroupId());
		attributes.put("companyId", getCompanyId());
		attributes.put("userId", getUserId());
		attributes.put("userName", getUserName());
		attributes.put("createDate", getCreateDate());
		attributes.put("modifiedDate", getModifiedDate());
		attributes.put("intmMonthlyReportId", getIntmMonthlyReportId());
		attributes.put("edition", getEdition());
		attributes.put("year", getYear());
		attributes.put("noticeNum", getNoticeNum());
		attributes.put("chartNum", getChartNum());
		attributes.put("PAndT", getPAndT());
		attributes.put("oldNoticeNum", getOldNoticeNum());
		attributes.put("status", getStatus());
		attributes.put("fileEntryId", getFileEntryId());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		Long intmSingleNoticeId = (Long)attributes.get("intmSingleNoticeId");

		if (intmSingleNoticeId != null) {
			setIntmSingleNoticeId(intmSingleNoticeId);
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

		Long intmMonthlyReportId = (Long)attributes.get("intmMonthlyReportId");

		if (intmMonthlyReportId != null) {
			setIntmMonthlyReportId(intmMonthlyReportId);
		}

		String edition = (String)attributes.get("edition");

		if (edition != null) {
			setEdition(edition);
		}

		String year = (String)attributes.get("year");

		if (year != null) {
			setYear(year);
		}

		String noticeNum = (String)attributes.get("noticeNum");

		if (noticeNum != null) {
			setNoticeNum(noticeNum);
		}

		String chartNum = (String)attributes.get("chartNum");

		if (chartNum != null) {
			setChartNum(chartNum);
		}

		String PAndT = (String)attributes.get("PAndT");

		if (PAndT != null) {
			setPAndT(PAndT);
		}

		String oldNoticeNum = (String)attributes.get("oldNoticeNum");

		if (oldNoticeNum != null) {
			setOldNoticeNum(oldNoticeNum);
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
	public IntmSingleNotice cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the chart num of this intm single notice.
	 *
	 * @return the chart num of this intm single notice
	 */
	@Override
	public String getChartNum() {
		return model.getChartNum();
	}

	/**
	 * Returns the company ID of this intm single notice.
	 *
	 * @return the company ID of this intm single notice
	 */
	@Override
	public long getCompanyId() {
		return model.getCompanyId();
	}

	/**
	 * Returns the create date of this intm single notice.
	 *
	 * @return the create date of this intm single notice
	 */
	@Override
	public Date getCreateDate() {
		return model.getCreateDate();
	}

	/**
	 * Returns the edition of this intm single notice.
	 *
	 * @return the edition of this intm single notice
	 */
	@Override
	public String getEdition() {
		return model.getEdition();
	}

	/**
	 * Returns the file entry ID of this intm single notice.
	 *
	 * @return the file entry ID of this intm single notice
	 */
	@Override
	public String getFileEntryId() {
		return model.getFileEntryId();
	}

	/**
	 * Returns the group ID of this intm single notice.
	 *
	 * @return the group ID of this intm single notice
	 */
	@Override
	public long getGroupId() {
		return model.getGroupId();
	}

	/**
	 * Returns the intm monthly report ID of this intm single notice.
	 *
	 * @return the intm monthly report ID of this intm single notice
	 */
	@Override
	public long getIntmMonthlyReportId() {
		return model.getIntmMonthlyReportId();
	}

	/**
	 * Returns the intm single notice ID of this intm single notice.
	 *
	 * @return the intm single notice ID of this intm single notice
	 */
	@Override
	public long getIntmSingleNoticeId() {
		return model.getIntmSingleNoticeId();
	}

	/**
	 * Returns the modified date of this intm single notice.
	 *
	 * @return the modified date of this intm single notice
	 */
	@Override
	public Date getModifiedDate() {
		return model.getModifiedDate();
	}

	/**
	 * Returns the notice num of this intm single notice.
	 *
	 * @return the notice num of this intm single notice
	 */
	@Override
	public String getNoticeNum() {
		return model.getNoticeNum();
	}

	/**
	 * Returns the old notice num of this intm single notice.
	 *
	 * @return the old notice num of this intm single notice
	 */
	@Override
	public String getOldNoticeNum() {
		return model.getOldNoticeNum();
	}

	/**
	 * Returns the p and t of this intm single notice.
	 *
	 * @return the p and t of this intm single notice
	 */
	@Override
	public String getPAndT() {
		return model.getPAndT();
	}

	/**
	 * Returns the primary key of this intm single notice.
	 *
	 * @return the primary key of this intm single notice
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the status of this intm single notice.
	 *
	 * @return the status of this intm single notice
	 */
	@Override
	public String getStatus() {
		return model.getStatus();
	}

	/**
	 * Returns the user ID of this intm single notice.
	 *
	 * @return the user ID of this intm single notice
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user name of this intm single notice.
	 *
	 * @return the user name of this intm single notice
	 */
	@Override
	public String getUserName() {
		return model.getUserName();
	}

	/**
	 * Returns the user uuid of this intm single notice.
	 *
	 * @return the user uuid of this intm single notice
	 */
	@Override
	public String getUserUuid() {
		return model.getUserUuid();
	}

	/**
	 * Returns the year of this intm single notice.
	 *
	 * @return the year of this intm single notice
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
	 * Sets the chart num of this intm single notice.
	 *
	 * @param chartNum the chart num of this intm single notice
	 */
	@Override
	public void setChartNum(String chartNum) {
		model.setChartNum(chartNum);
	}

	/**
	 * Sets the company ID of this intm single notice.
	 *
	 * @param companyId the company ID of this intm single notice
	 */
	@Override
	public void setCompanyId(long companyId) {
		model.setCompanyId(companyId);
	}

	/**
	 * Sets the create date of this intm single notice.
	 *
	 * @param createDate the create date of this intm single notice
	 */
	@Override
	public void setCreateDate(Date createDate) {
		model.setCreateDate(createDate);
	}

	/**
	 * Sets the edition of this intm single notice.
	 *
	 * @param edition the edition of this intm single notice
	 */
	@Override
	public void setEdition(String edition) {
		model.setEdition(edition);
	}

	/**
	 * Sets the file entry ID of this intm single notice.
	 *
	 * @param fileEntryId the file entry ID of this intm single notice
	 */
	@Override
	public void setFileEntryId(String fileEntryId) {
		model.setFileEntryId(fileEntryId);
	}

	/**
	 * Sets the group ID of this intm single notice.
	 *
	 * @param groupId the group ID of this intm single notice
	 */
	@Override
	public void setGroupId(long groupId) {
		model.setGroupId(groupId);
	}

	/**
	 * Sets the intm monthly report ID of this intm single notice.
	 *
	 * @param intmMonthlyReportId the intm monthly report ID of this intm single notice
	 */
	@Override
	public void setIntmMonthlyReportId(long intmMonthlyReportId) {
		model.setIntmMonthlyReportId(intmMonthlyReportId);
	}

	/**
	 * Sets the intm single notice ID of this intm single notice.
	 *
	 * @param intmSingleNoticeId the intm single notice ID of this intm single notice
	 */
	@Override
	public void setIntmSingleNoticeId(long intmSingleNoticeId) {
		model.setIntmSingleNoticeId(intmSingleNoticeId);
	}

	/**
	 * Sets the modified date of this intm single notice.
	 *
	 * @param modifiedDate the modified date of this intm single notice
	 */
	@Override
	public void setModifiedDate(Date modifiedDate) {
		model.setModifiedDate(modifiedDate);
	}

	/**
	 * Sets the notice num of this intm single notice.
	 *
	 * @param noticeNum the notice num of this intm single notice
	 */
	@Override
	public void setNoticeNum(String noticeNum) {
		model.setNoticeNum(noticeNum);
	}

	/**
	 * Sets the old notice num of this intm single notice.
	 *
	 * @param oldNoticeNum the old notice num of this intm single notice
	 */
	@Override
	public void setOldNoticeNum(String oldNoticeNum) {
		model.setOldNoticeNum(oldNoticeNum);
	}

	/**
	 * Sets the p and t of this intm single notice.
	 *
	 * @param PAndT the p and t of this intm single notice
	 */
	@Override
	public void setPAndT(String PAndT) {
		model.setPAndT(PAndT);
	}

	/**
	 * Sets the primary key of this intm single notice.
	 *
	 * @param primaryKey the primary key of this intm single notice
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the status of this intm single notice.
	 *
	 * @param status the status of this intm single notice
	 */
	@Override
	public void setStatus(String status) {
		model.setStatus(status);
	}

	/**
	 * Sets the user ID of this intm single notice.
	 *
	 * @param userId the user ID of this intm single notice
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user name of this intm single notice.
	 *
	 * @param userName the user name of this intm single notice
	 */
	@Override
	public void setUserName(String userName) {
		model.setUserName(userName);
	}

	/**
	 * Sets the user uuid of this intm single notice.
	 *
	 * @param userUuid the user uuid of this intm single notice
	 */
	@Override
	public void setUserUuid(String userUuid) {
		model.setUserUuid(userUuid);
	}

	/**
	 * Sets the year of this intm single notice.
	 *
	 * @param year the year of this intm single notice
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
	protected IntmSingleNoticeWrapper wrap(IntmSingleNotice intmSingleNotice) {
		return new IntmSingleNoticeWrapper(intmSingleNotice);
	}

}