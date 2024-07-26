/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service.impl;

import com.liferay.portal.aop.AopService;
import com.nho.service.exception.NoSuchOcEncException;
import com.nho.service.model.OcEnc;
import com.nho.service.service.base.OcEncLocalServiceBaseImpl;

import java.util.List;

import org.osgi.service.component.annotations.Component;

/**
 * @author Brian Wing Shun Chan
 */
@Component(property = "model.class.name=com.nho.service.model.OcEnc", service = AopService.class)
public class OcEncLocalServiceImpl extends OcEncLocalServiceBaseImpl {
	public List<OcEnc> getOcEncData_byStatus(String status) {
		return ocEncPersistence.findBygetOcEncData_byStatus(status);
	}
	public OcEnc getOcEncData_byChartNum(String chartNum) throws NoSuchOcEncException {
		return ocEncPersistence.findBygetOcEncData_byChartNum(chartNum);
	}
	public OcEnc getOcEncData_byChartNumAndId(String chartNum,long ocEncId) throws NoSuchOcEncException {
		return ocEncPersistence.findBygetOcEncData_byChartNumAndId(chartNum, ocEncId);
	}
	public List<OcEnc> getOcEnc_byChartNum(String chartNum){
		return ocEncPersistence.findBygetOcEnc_byChartNum(chartNum);
	}
}
