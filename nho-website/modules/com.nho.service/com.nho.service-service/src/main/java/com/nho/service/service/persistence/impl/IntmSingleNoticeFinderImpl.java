package com.nho.service.service.persistence.impl;

import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.bean.PortalBeanLocatorUtil;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.dao.orm.SQLQuery;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.dao.orm.SessionFactory;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.Validator;
import com.nho.service.model.IntmSingleNotice;
import com.nho.service.service.persistence.IntmSingleNoticeFinder;
import org.osgi.service.component.annotations.Component;

import java.util.List;
@Component(service = IntmSingleNoticeFinder.class)
public class IntmSingleNoticeFinderImpl extends IntmSingleNoticeFinderBaseImpl
        implements IntmSingleNoticeFinder {
Log _logger = LogFactoryUtil.getLog(IntmSingleNoticeFinderImpl.class);
    public List<Object> searchByChartNumber(String chartNumber) {
        StringBundler query = new StringBundler("SELECT nho_Intm_single_notice.noticeNum, \n" +
                "                                    nho_Intm_single_notice.fileEntryId, \n" +
                "                                    nho_Intm_monthly_report.year, \n" +
                "                                    nho_Intm_single_notice.createDate\n" +
                "                                FROM \n" +
                "                                    nho_intm_charts\n" +
                "                                INNER JOIN \n" +
                "                                    vsk5894_intm_notice ON nho_intm_charts.noticeId = nho_Intm_single_notice.intmSingleNoticeId\n" +
                "                                INNER JOIN \n" +
                "                                    nho_Intm_monthly_report ON nho_Intm_single_notice.intmMonthlyReportId = nho_Intm_monthly_report.intmMonthlyReportId");
        String subQuery = _generateQuery(chartNumber);
        query.append(subQuery);
        _logger.debug("Query----------" + query.toString());
        Session session = null;
        List<Object> searchResults = null;
        try{
            SessionFactory sessionFactory = (SessionFactory) PortalBeanLocatorUtil.locate("liferaySessionFactory");
            session = sessionFactory.openSession();
            SQLQuery q = session.createSQLQuery(query.toString());
            searchResults = (List<Object>) QueryUtil.list(q, getDialect(), -1, -1);
        }
        catch (Exception e) {
            try {
                throw new SystemException(e);
            }
            catch (SystemException se) {
                se.printStackTrace();
            }
        }
    finally {
            closeSession(session);
        }
        return searchResults;
    }

    private String _generateQuery(String chartNumber){
       StringBundler query = new StringBundler();
       if(Validator.isNotNull(chartNumber)){
        query.append("WHERE nho_intm_charts.chart_no="+chartNumber);
        query.append(" AND nho_intm_charts.status = 1");
        query.append("ORDER BY year DESC, edition ASC");
        query.append(" AND nho_intm_charts.status = 1");
       }
        _logger.debug("subquery----------"+query.toString());
       return query.toString();
    }
}
