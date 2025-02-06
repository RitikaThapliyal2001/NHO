/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.impl;

import com.liferay.portal.aop.AopService;
import com.nho.service.exception.NoSuchIndiawinsNavareaAddException;
import com.nho.service.model.IndiawinsNavareaAdd;
import com.nho.service.service.base.IndiawinsNavareaAddLocalServiceBaseImpl;

import java.util.List;

import org.osgi.service.component.annotations.Component;

/**
 * @author Brian Wing Shun Chan
 */
@Component(
	property = "model.class.name=com.nho.service.model.IndiawinsNavareaAdd",
	service = AopService.class
)
public class IndiawinsNavareaAddLocalServiceImpl
	extends IndiawinsNavareaAddLocalServiceBaseImpl {
	public void removeAllByIndiaWinsNavareaId(long indiaWinsNavareaId) throws NoSuchIndiawinsNavareaAddException {
	    // Fetch all records with the specific indiaWinsNavareaId
	    List<IndiawinsNavareaAdd> indiaWinsNavareaAddList = indiawinsNavareaAddPersistence.findBygetlatitude_longitude(indiaWinsNavareaId);

	    // If no records found, you can choose to throw an exception or handle it gracefully.
	    if (indiaWinsNavareaAddList.isEmpty()) {
	        throw new NoSuchIndiawinsNavareaAddException("No records found for indiaWinsNavareaId: " + indiaWinsNavareaId);
	    }

	    // Loop through the records and remove each one by checking the shared key
	    for (IndiawinsNavareaAdd indiaWinsNavareaAdd : indiaWinsNavareaAddList) {
	        // Remove the records by the shared indiaWinsNavareaId (this assumes that 'indiaWinsNavareaAdd' represents each row to be deleted)
			indiawinsNavareaAddPersistence.remove(indiaWinsNavareaAdd);
	    }

	}


	public List<IndiawinsNavareaAdd>  getlatitude_longitude(long indiaWinsNavareaId){
		return indiawinsNavareaAddPersistence.findBygetlatitude_longitude(indiaWinsNavareaId);
	}
}