/**
 * SPDX-FileCopyrightText: (c) 2024 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The extended model interface for the IntmSingleNotice service. Represents a row in the &quot;nho_Intm_single_notice&quot; database table, with each column mapped to a property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see IntmSingleNoticeModel
 * @generated
 */
@ImplementationClassName("com.nho.service.model.impl.IntmSingleNoticeImpl")
@ProviderType
public interface IntmSingleNotice
	extends IntmSingleNoticeModel, PersistedModel {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this interface directly. Add methods to <code>com.nho.service.model.impl.IntmSingleNoticeImpl</code> and rerun ServiceBuilder to automatically copy the method declarations to this interface.
	 */
	public static final Accessor<IntmSingleNotice, Long>
		INTM_SINGLE_NOTICE_ID_ACCESSOR =
			new Accessor<IntmSingleNotice, Long>() {

				@Override
				public Long get(IntmSingleNotice intmSingleNotice) {
					return intmSingleNotice.getIntmSingleNoticeId();
				}

				@Override
				public Class<Long> getAttributeClass() {
					return Long.class;
				}

				@Override
				public Class<IntmSingleNotice> getTypeClass() {
					return IntmSingleNotice.class;
				}

			};

}