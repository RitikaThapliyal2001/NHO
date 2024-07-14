/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.impl;

import com.liferay.petra.string.StringBundler;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.Validator;
import com.nho.service.exception.NoSuchIntmChartIntException;
import com.nho.service.model.IntmChartInt;
import com.nho.service.model.IntmSingleNotice;
import com.nho.service.service.INTMChartsLocalServiceUtil;
import com.nho.service.service.IntmChartIntLocalServiceUtil;
import com.nho.service.service.base.IntmSingleNoticeLocalServiceBaseImpl;

import java.util.Arrays;
import java.util.List;

import com.nho.service.service.persistence.IntmSingleNoticeFinder;
import com.nho.service.service.persistence.impl.IntmSingleNoticeFinderImpl;
import org.osgi.service.component.annotations.Component;

/**
 * @author Brian Wing Shun Chan
 */
@Component(property = "model.class.name=com.nho.service.model.IntmSingleNotice", service = AopService.class)
public class IntmSingleNoticeLocalServiceImpl extends IntmSingleNoticeLocalServiceBaseImpl {
	public List<IntmSingleNotice> getIntSingleNoticeData_byStatus(String status) {
		return intmSingleNoticePersistence.findBygetIntSingleNoticeData_byStatus(status);
	}

	public JSONArray getSearchResultsByCharNumber(String chartNumber){
		try {
			IntmChartInt intmChartInt =	IntmChartIntLocalServiceUtil.getIntChartData_byChartNumberStatus(chartNumber);
			List<Object> charts = intmSingleNoticeFinder.searchByChartNumber(String.valueOf(intmChartInt.getIntmChartIntId()));
			return castToJsonArray(charts);
		} catch (NoSuchIntmChartIntException e) {
			throw new RuntimeException(e);
		}

	}
	public JSONArray getSearchResultsByIntNumber(String intNumber){
		try {
			List<Object> charts = intmSingleNoticeFinder.searchByChartInt(intNumber);
			return castToJsonArray(charts);
		} catch (Exception e) {
			throw new RuntimeException(e);
		}

	}
	public JSONArray getSearchResultsByNoticeAndYear(String noticeNumber,String year){
		try {
			List<Object> charts = intmSingleNoticeFinder.searchByNoticeAndYear(noticeNumber,year);

			return castToNoticesJsonArray(charts);
		} catch (Exception e) {
			throw new RuntimeException(e);
		}

	}
	private JSONArray castToJsonArray(List<Object> charts){
		JSONArray resJSONArray = JSONFactoryUtil.createJSONArray();
		for(int i=0;i<charts.size();++i){
			JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
			Object[] row = (Object[]) charts.get(i);
			if (Validator.isNotNull(row[0])) {
				jsonObject.put("noticeNum",row[0].toString());

			} else {
				jsonObject.put("noticeNum","");
			}
			if (Validator.isNotNull(row[1])) {
				jsonObject.put("fileEntryId",row[1].toString());

			} else {
				jsonObject.put("fileEntryId","");
			}
			if (Validator.isNotNull(row[2])) {
				jsonObject.put("year",row[2].toString());

			} else {
				jsonObject.put("year","");
			}
			if (Validator.isNotNull(row[3])) {
				jsonObject.put("createDate",row[3].toString());

			} else {
				jsonObject.put("createDate","");
			}
			resJSONArray.put(jsonObject);
		}
		return resJSONArray;
	}

	private JSONArray castToNoticesJsonArray(List<Object> charts){
		JSONArray resJSONArray = JSONFactoryUtil.createJSONArray();
		for(int i=0;i<charts.size();++i){
			JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
			Object[] row = (Object[]) charts.get(i);
			String noticeId = "";
			if (Validator.isNotNull(row[0])) {
				noticeId = row[0].toString();

			} else {
				noticeId = "";
			}
			if (Validator.isNotNull(row[1])) {
				jsonObject.put("noticeNum",row[1].toString());

			} else {
				jsonObject.put("noticeNum","");
			}
			if (Validator.isNotNull(row[2])) {
				jsonObject.put("fileEntryId",row[2].toString());

			} else {
				jsonObject.put("fileEntryId","");
			}
			jsonObject.put("Charts",getChartsData(noticeId));
			if (Validator.isNotNull(row[4])) {
				jsonObject.put("edition",row[4].toString());

			} else {
				jsonObject.put("edition","");
			}
			resJSONArray.put(jsonObject);
		}
		return resJSONArray;
	}

	private String getChartsData(String noticeId){
		List<Object> notices = intmSingleNoticeFinder.getNotices(noticeId);
		String[] resArray= new String[notices.size()];
		for(int i=0;i<notices.size();++i) {
			String resStr = "";
			JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
			Object[] row = (Object[]) notices.get(i);
			if (Validator.isNotNull(row[0])) {
				resStr = row[0].toString();

			} else {
				noticeId = "";
			}if (Validator.isNotNull(row[2])) {
				resStr = resStr +"("+ row[2].toString() +")";

			} else {
				noticeId = "";
			}
			resArray[i]=resStr;
		}
		return Arrays.toString(resArray);
		
	}
//finder	
	public List<IntmSingleNotice> getIntmData_byChartNum(String chartNum) {
		return intmSingleNoticePersistence.findBygetIntmData_byChartNum(chartNum);
	}
}