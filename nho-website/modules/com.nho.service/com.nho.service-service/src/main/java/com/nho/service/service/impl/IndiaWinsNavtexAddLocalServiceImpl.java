/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.impl;

import com.liferay.portal.aop.AopService;
import com.nho.service.exception.NoSuchIndiaWinsNavtexAddException;
import com.nho.service.model.IndiaWinsNavtexAdd;
import com.nho.service.service.IndiaWinsNavtexAddLocalServiceUtil;
import com.nho.service.service.base.IndiaWinsNavtexAddLocalServiceBaseImpl;

import java.util.List;

import org.osgi.service.component.annotations.Component;

/**
 * @author Brian Wing Shun Chan
 */
@Component(
	property = "model.class.name=com.nho.service.model.IndiaWinsNavtexAdd",
	service = AopService.class
)
public class IndiaWinsNavtexAddLocalServiceImpl
	extends IndiaWinsNavtexAddLocalServiceBaseImpl {
	public List<IndiaWinsNavtexAdd>  getlatitude_longitude(long indiaWinsNavtexId){
		return indiaWinsNavtexAddPersistence.findBygetlatitude_longitude(indiaWinsNavtexId);
	}
	public IndiaWinsNavtexAdd  removeLatitude_longitude(long indiaWinsNavtexId) throws NoSuchIndiaWinsNavtexAddException{
		return indiaWinsNavtexAddPersistence.removeByremoveLat_long_By_primary_key(indiaWinsNavtexId);
	}
	public interface IndiaWinsNavtexAddPersistence {
	    // Declare the custom finder method
	    List<IndiaWinsNavtexAdd> findByIndiaWinsNavtexId(long indiaWinsNavtexId);
	}

	public void removeAllByIndiaWinsNavtexId(long indiaWinsNavtexId) throws NoSuchIndiaWinsNavtexAddException {
	    // Fetch all records with the specific indiaWinsNavtexId
	    List<IndiaWinsNavtexAdd> indiaWinsNavtexAddList = indiaWinsNavtexAddPersistence.findBygetlatitude_longitude(indiaWinsNavtexId);

	    // If no records found, throw exception (optional)
	    if (indiaWinsNavtexAddList.isEmpty()) {
	        throw new NoSuchIndiaWinsNavtexAddException("No records found for indiaWinsNavtexId: " + indiaWinsNavtexId);
	    }

	    // Loop through the records and remove each one
	    for (IndiaWinsNavtexAdd indiaWinsNavtexAdd : indiaWinsNavtexAddList) {
	        indiaWinsNavtexAddPersistence.remove(indiaWinsNavtexAdd);
	    }
	}

	@Override
	public void removeMultipleLatitude_longitude(List<Long> indiaWinsNavtexIds) {
		// TODO Auto-generated method stub
		
	}
}