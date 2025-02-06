/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.impl;

import com.liferay.portal.aop.AopService;
import com.nho.service.exception.NoSuchIndiawinsNavareaAddException;
import com.nho.service.model.IndiaWinsTAndPNoticeAdd;
import com.nho.service.service.base.IndiaWinsTAndPNoticeAddLocalServiceBaseImpl;

import java.util.List;

import org.osgi.service.component.annotations.Component;

/**
 * @author Brian Wing Shun Chan
 */
@Component(
	property = "model.class.name=com.nho.service.model.IndiaWinsTAndPNoticeAdd",
	service = AopService.class
)
public class IndiaWinsTAndPNoticeAddLocalServiceImpl
	extends IndiaWinsTAndPNoticeAddLocalServiceBaseImpl {
	public void removeAllByIndiaWinsTAndPNoticeAddId(long indiaWinsTAndPNoticesId) throws NoSuchIndiawinsNavareaAddException {
	    // Fetch all records with the specific indiaWinsNavareaId
	    List<IndiaWinsTAndPNoticeAdd> indiaWinsTAndPNoticeAddList = indiaWinsTAndPNoticeAddPersistence.findBygetlatitude_longitude(indiaWinsTAndPNoticesId);
	    // If no records found, you can choose to throw an exception or handle it gracefully.
	    if (indiaWinsTAndPNoticeAddList.isEmpty()) {
	        throw new NoSuchIndiawinsNavareaAddException("No records found for indiaWinsTAndPNoticesId: " + indiaWinsTAndPNoticesId);
	    }
	    // Loop through the records and remove each one by checking the shared key
	    for (IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd : indiaWinsTAndPNoticeAddList) {
	        // Remove the records by the shared indiaWinsNavareaId (this assumes that 'indiaWinsNavareaAdd' represents each row to be deleted)
	    	indiaWinsTAndPNoticeAddPersistence.remove(indiaWinsTAndPNoticeAdd);
	    }
	}
	public List<IndiaWinsTAndPNoticeAdd>  getlatitude_longitude(long indiaWinsTAndPNoticesId){
		return indiaWinsTAndPNoticeAddPersistence.findBygetlatitude_longitude(indiaWinsTAndPNoticesId);
	}
}