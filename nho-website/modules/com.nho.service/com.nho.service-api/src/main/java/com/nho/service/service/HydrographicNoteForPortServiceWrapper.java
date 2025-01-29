/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link HydrographicNoteForPortService}.
 *
 * @author Brian Wing Shun Chan
 * @see HydrographicNoteForPortService
 * @generated
 */
public class HydrographicNoteForPortServiceWrapper
	implements HydrographicNoteForPortService,
			   ServiceWrapper<HydrographicNoteForPortService> {

	public HydrographicNoteForPortServiceWrapper() {
		this(null);
	}

	public HydrographicNoteForPortServiceWrapper(
		HydrographicNoteForPortService hydrographicNoteForPortService) {

		_hydrographicNoteForPortService = hydrographicNoteForPortService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _hydrographicNoteForPortService.getOSGiServiceIdentifier();
	}

	@Override
	public HydrographicNoteForPortService getWrappedService() {
		return _hydrographicNoteForPortService;
	}

	@Override
	public void setWrappedService(
		HydrographicNoteForPortService hydrographicNoteForPortService) {

		_hydrographicNoteForPortService = hydrographicNoteForPortService;
	}

	private HydrographicNoteForPortService _hydrographicNoteForPortService;

}