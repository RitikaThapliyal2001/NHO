/**
 * SPDX-FileCopyrightText: (c) 2025 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.nho.service.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The extended model interface for the IndiawinsNavareaAdd service. Represents a row in the &quot;nho_india_wins_navarea_add&quot; database table, with each column mapped to a property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see IndiawinsNavareaAddModel
 * @generated
 */
@ImplementationClassName("com.nho.service.model.impl.IndiawinsNavareaAddImpl")
@ProviderType
public interface IndiawinsNavareaAdd
	extends IndiawinsNavareaAddModel, PersistedModel {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this interface directly. Add methods to <code>com.nho.service.model.impl.IndiawinsNavareaAddImpl</code> and rerun ServiceBuilder to automatically copy the method declarations to this interface.
	 */
	public static final Accessor<IndiawinsNavareaAdd, Long>
		INDIAWINS_NAVAREA_ADD_ID_ACCESSOR =
			new Accessor<IndiawinsNavareaAdd, Long>() {

				@Override
				public Long get(IndiawinsNavareaAdd indiawinsNavareaAdd) {
					return indiawinsNavareaAdd.getIndiawinsNavareaAddId();
				}

				@Override
				public Class<Long> getAttributeClass() {
					return Long.class;
				}

				@Override
				public Class<IndiawinsNavareaAdd> getTypeClass() {
					return IndiawinsNavareaAdd.class;
				}

			};

}