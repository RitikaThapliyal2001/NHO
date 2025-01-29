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
 * The extended model interface for the AbridgedHydrographicNote service. Represents a row in the &quot;nho_abridged_hydro_note&quot; database table, with each column mapped to a property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see AbridgedHydrographicNoteModel
 * @generated
 */
@ImplementationClassName(
	"com.nho.service.model.impl.AbridgedHydrographicNoteImpl"
)
@ProviderType
public interface AbridgedHydrographicNote
	extends AbridgedHydrographicNoteModel, PersistedModel {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this interface directly. Add methods to <code>com.nho.service.model.impl.AbridgedHydrographicNoteImpl</code> and rerun ServiceBuilder to automatically copy the method declarations to this interface.
	 */
	public static final Accessor<AbridgedHydrographicNote, Long>
		ABRIDGED_HYDROGRAPHIC_NOTE_ID_ACCESSOR =
			new Accessor<AbridgedHydrographicNote, Long>() {

				@Override
				public Long get(
					AbridgedHydrographicNote abridgedHydrographicNote) {

					return abridgedHydrographicNote.
						getAbridgedHydrographicNoteId();
				}

				@Override
				public Class<Long> getAttributeClass() {
					return Long.class;
				}

				@Override
				public Class<AbridgedHydrographicNote> getTypeClass() {
					return AbridgedHydrographicNote.class;
				}

			};

}