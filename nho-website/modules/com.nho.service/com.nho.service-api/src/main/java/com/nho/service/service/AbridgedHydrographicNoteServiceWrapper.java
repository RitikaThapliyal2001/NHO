/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link AbridgedHydrographicNoteService}.
 *
 * @author Brian Wing Shun Chan
 * @see AbridgedHydrographicNoteService
 * @generated
 */
public class AbridgedHydrographicNoteServiceWrapper
	implements AbridgedHydrographicNoteService,
			   ServiceWrapper<AbridgedHydrographicNoteService> {

	public AbridgedHydrographicNoteServiceWrapper() {
		this(null);
	}

	public AbridgedHydrographicNoteServiceWrapper(
		AbridgedHydrographicNoteService abridgedHydrographicNoteService) {

		_abridgedHydrographicNoteService = abridgedHydrographicNoteService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _abridgedHydrographicNoteService.getOSGiServiceIdentifier();
	}

	@Override
	public AbridgedHydrographicNoteService getWrappedService() {
		return _abridgedHydrographicNoteService;
	}

	@Override
	public void setWrappedService(
		AbridgedHydrographicNoteService abridgedHydrographicNoteService) {

		_abridgedHydrographicNoteService = abridgedHydrographicNoteService;
	}

	private AbridgedHydrographicNoteService _abridgedHydrographicNoteService;

}