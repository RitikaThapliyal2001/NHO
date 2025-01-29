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
 * The extended model interface for the HydrographicNoteForPort service. Represents a row in the &quot;nho_hydrographic_note_for_port&quot; database table, with each column mapped to a property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see HydrographicNoteForPortModel
 * @generated
 */
@ImplementationClassName(
	"com.nho.service.model.impl.HydrographicNoteForPortImpl"
)
@ProviderType
public interface HydrographicNoteForPort
	extends HydrographicNoteForPortModel, PersistedModel {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this interface directly. Add methods to <code>com.nho.service.model.impl.HydrographicNoteForPortImpl</code> and rerun ServiceBuilder to automatically copy the method declarations to this interface.
	 */
	public static final Accessor<HydrographicNoteForPort, Long>
		HYDROGRAPHIC_NOTE_FOR_PORT_ID_ACCESSOR =
			new Accessor<HydrographicNoteForPort, Long>() {

				@Override
				public Long get(
					HydrographicNoteForPort hydrographicNoteForPort) {

					return hydrographicNoteForPort.
						getHydrographicNoteForPortId();
				}

				@Override
				public Class<Long> getAttributeClass() {
					return Long.class;
				}

				@Override
				public Class<HydrographicNoteForPort> getTypeClass() {
					return HydrographicNoteForPort.class;
				}

			};

}