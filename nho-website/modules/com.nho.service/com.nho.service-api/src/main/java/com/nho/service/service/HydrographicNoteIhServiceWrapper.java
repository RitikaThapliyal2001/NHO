/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link HydrographicNoteIhService}.
 *
 * @author Brian Wing Shun Chan
 * @see HydrographicNoteIhService
 * @generated
 */
public class HydrographicNoteIhServiceWrapper
	implements HydrographicNoteIhService,
			   ServiceWrapper<HydrographicNoteIhService> {

	public HydrographicNoteIhServiceWrapper() {
		this(null);
	}

	public HydrographicNoteIhServiceWrapper(
		HydrographicNoteIhService hydrographicNoteIhService) {

		_hydrographicNoteIhService = hydrographicNoteIhService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _hydrographicNoteIhService.getOSGiServiceIdentifier();
	}

	@Override
	public HydrographicNoteIhService getWrappedService() {
		return _hydrographicNoteIhService;
	}

	@Override
	public void setWrappedService(
		HydrographicNoteIhService hydrographicNoteIhService) {

		_hydrographicNoteIhService = hydrographicNoteIhService;
	}

	private HydrographicNoteIhService _hydrographicNoteIhService;

}