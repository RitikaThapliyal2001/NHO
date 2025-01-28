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
 * The extended model interface for the IndiaWinsTAndPNoticeAdd service. Represents a row in the &quot;nbp_india_wins_t_and_p_add&quot; database table, with each column mapped to a property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see IndiaWinsTAndPNoticeAddModel
 * @generated
 */
@ImplementationClassName(
	"com.nho.service.model.impl.IndiaWinsTAndPNoticeAddImpl"
)
@ProviderType
public interface IndiaWinsTAndPNoticeAdd
	extends IndiaWinsTAndPNoticeAddModel, PersistedModel {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this interface directly. Add methods to <code>com.nho.service.model.impl.IndiaWinsTAndPNoticeAddImpl</code> and rerun ServiceBuilder to automatically copy the method declarations to this interface.
	 */
	public static final Accessor<IndiaWinsTAndPNoticeAdd, Long>
		INDIA_WINS_T_AND_P_NOTICE_ADD_ID_ACCESSOR =
			new Accessor<IndiaWinsTAndPNoticeAdd, Long>() {

				@Override
				public Long get(
					IndiaWinsTAndPNoticeAdd indiaWinsTAndPNoticeAdd) {

					return indiaWinsTAndPNoticeAdd.
						getIndiaWinsTAndPNoticeAddId();
				}

				@Override
				public Class<Long> getAttributeClass() {
					return Long.class;
				}

				@Override
				public Class<IndiaWinsTAndPNoticeAdd> getTypeClass() {
					return IndiaWinsTAndPNoticeAdd.class;
				}

			};

}