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
 * The extended model interface for the RegistrationForm service. Represents a row in the &quot;nho_registration_form&quot; database table, with each column mapped to a property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see RegistrationFormModel
 * @generated
 */
@ImplementationClassName("com.nho.service.model.impl.RegistrationFormImpl")
@ProviderType
public interface RegistrationForm
	extends PersistedModel, RegistrationFormModel {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this interface directly. Add methods to <code>com.nho.service.model.impl.RegistrationFormImpl</code> and rerun ServiceBuilder to automatically copy the method declarations to this interface.
	 */
	public static final Accessor<RegistrationForm, Long>
		REGISTRATION_FORM_ID_ACCESSOR = new Accessor<RegistrationForm, Long>() {

			@Override
			public Long get(RegistrationForm registrationForm) {
				return registrationForm.getRegistrationFormId();
			}

			@Override
			public Class<Long> getAttributeClass() {
				return Long.class;
			}

			@Override
			public Class<RegistrationForm> getTypeClass() {
				return RegistrationForm.class;
			}

		};

}