/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link NauticalPublicationService}.
 *
 * @author Brian Wing Shun Chan
 * @see NauticalPublicationService
 * @generated
 */
public class NauticalPublicationServiceWrapper
	implements NauticalPublicationService,
			   ServiceWrapper<NauticalPublicationService> {

	public NauticalPublicationServiceWrapper() {
		this(null);
	}

	public NauticalPublicationServiceWrapper(
		NauticalPublicationService nauticalPublicationService) {

		_nauticalPublicationService = nauticalPublicationService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _nauticalPublicationService.getOSGiServiceIdentifier();
	}

	@Override
	public NauticalPublicationService getWrappedService() {
		return _nauticalPublicationService;
	}

	@Override
	public void setWrappedService(
		NauticalPublicationService nauticalPublicationService) {

		_nauticalPublicationService = nauticalPublicationService;
	}

	private NauticalPublicationService _nauticalPublicationService;

}