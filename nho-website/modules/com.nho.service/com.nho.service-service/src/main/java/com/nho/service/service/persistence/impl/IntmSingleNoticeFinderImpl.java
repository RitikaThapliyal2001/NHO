package com.nho.service.service.persistence.impl;

import com.liferay.petra.sql.dsl.DSLFunctionFactoryUtil;
import com.liferay.petra.sql.dsl.DSLQueryFactoryUtil;
import com.liferay.petra.sql.dsl.factory.DSLQueryFactory;
import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.bean.PortalBeanLocatorUtil;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.dao.orm.SQLQuery;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.dao.orm.SessionFactory;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.Validator;
import com.nho.service.model.*;
import com.nho.service.service.persistence.IntmSingleNoticeFinder;
import org.osgi.service.component.annotations.Component;
import java.util.List;
@Component(service = IntmSingleNoticeFinder.class)
public class IntmSingleNoticeFinderImpl extends IntmSingleNoticeFinderBaseImpl
        implements IntmSingleNoticeFinder {
Log _logger = LogFactoryUtil.getLog(IntmSingleNoticeFinderImpl.class);

    /***
     *  Search by chart number
     * @param chartNumber
     * @return List of object having multiple fields
     */
    public List<Object> searchByChartNumber(String chartNumber) {
        StringBundler query = new StringBundler("SELECT nho_Intm_single_notice.noticeNum," +
                " nho_Intm_single_notice.fileEntryId," +
                " nho_Intm_monthly_report.year," +
                " nho_Intm_single_notice.createDate" +
                " FROM" +
                " nho_intm_charts" +
                " INNER JOIN" +
                " nho_Intm_single_notice ON nho_intm_charts.noticeId = nho_Intm_single_notice.intmSingleNoticeId" +
                " INNER JOIN" +
                " nho_Intm_monthly_report ON nho_Intm_single_notice.intmMonthlyReportId = nho_Intm_monthly_report.intmMonthlyReportId");
        String subQuery = _generateQuery(chartNumber);
        query.append(subQuery);
        _logger.info("Query----------" + query.toString());
        Session session = null;
        List<Object> searchResults = null;
        try{

          //  SessionFactory sessionFactory = (SessionFactory) PortalBeanLocatorUtil.locate("liferaySessionFactory");
            session = openSession();
            SQLQuery q = session.createSQLQuery(query.toString());
            searchResults = (List<Object>) QueryUtil.list(q, getDialect(), -1, -1);
            _logger.info("searchResults----------"+searchResults.size());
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

    /***
     *  Search by INT number
     * @param intNumber
     * @return List of object having multiple fields
     */
    public List<Object> searchByChartInt(String intNumber) {

      DSLQuery DslQuery = DSLQueryFactoryUtil.select(IntmChartIntTable.INSTANCE.intmChartIntId).from(IntmChartIntTable.INSTANCE).where(IntmChartIntTable.INSTANCE.intNum.like('%'+intNumber+'%').and(IntmChartIntTable.INSTANCE.statusInChartInt.eq("1")));
      String chartNumber = dslQuery(DslQuery);

        StringBundler query = new StringBundler("SELECT nho_Intm_single_notice.noticeNum," +
                " nho_Intm_single_notice.fileEntryId," +
                " nho_Intm_monthly_report.year," +
                " nho_Intm_single_notice.createDate" +
                " FROM" +
                " nho_intm_charts" +
                " INNER JOIN" +
                " nho_Intm_single_notice ON nho_intm_charts.noticeId = nho_Intm_single_notice.intmSingleNoticeId" +
                " INNER JOIN" +
                " nho_Intm_monthly_report ON nho_Intm_single_notice.intmMonthlyReportId = nho_Intm_monthly_report.intmMonthlyReportId");

        String subQuery = _generateQuery(chartNumber);
        query.append(subQuery);
        _logger.info("Query----------" + query.toString());
        Session session = null;
        List<Object> searchResults = null;
        try{

            //  SessionFactory sessionFactory = (SessionFactory) PortalBeanLocatorUtil.locate("liferaySessionFactory");
            session = openSession();
            SQLQuery q = session.createSQLQuery(query.toString());
            searchResults = (List<Object>) QueryUtil.list(q, getDialect(), -1, -1);
            _logger.info("searchResults----------"+searchResults.size());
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

    /***
     * Search by Notice and Year
     * @param notice
     * @param year
     * @return List of object having multiple fields
     */
    public List<Object> searchByNoticeAndYear(String notice,String year) {

        StringBundler query = new StringBundler("SELECT nho_Intm_single_notice.intmSingleNoticeId,nho_Intm_single_notice.noticeNum," +
                " nho_Intm_single_notice.fileEntryId," +
                " nho_Intm_monthly_report.year," +
                " nho_Intm_monthly_report.edition" +
                " FROM" +
                " nho_Intm_single_notice" +
                " INNER JOIN" +
                " nho_Intm_monthly_report ON nho_Intm_single_notice.intmMonthlyReportId = nho_Intm_monthly_report.intmMonthlyReportId");
        String subQuery = _generateNoticeAndYearQuery(notice,year);
        query.append(subQuery);
        _logger.info("Query----------" + query.toString());
        Session session = null;
        List<Object> searchResults = null;
        try{
            //  SessionFactory sessionFactory = (SessionFactory) PortalBeanLocatorUtil.locate("liferaySessionFactory");
            session = openSession();
            SQLQuery q = session.createSQLQuery(query.toString());
            searchResults = (List<Object>) QueryUtil.list(q, getDialect(), -1, -1);
            _logger.info("searchResults----------"+searchResults.size());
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

    /***
     * This method prepare comma separated Notices in Search by Notices and Year table
     * @param noticeNum
     * @return List of object having multiple fields
     */
    public List<Object> getNotices(String noticeNum){
        StringBundler query = new StringBundler("SELECT distinct nho_Intm_chart_iInt.chartNum,nho_intm_charts.noticeId," +
                " nho_Intm_chart_iInt.intNum," +
                " FROM" +
                " nho_intm_charts" +
                " INNER JOIN" +
                " nho_Intm_chart_iInt ON nho_intm_charts.intmChartIntId = nho_Intm_chart_iInt.intmChartIntId");
        String subQuery = _generateNoticeQuery(noticeNum);
        query.append(subQuery);
        _logger.info("Query----------" + query.toString());
        Session session = null;
        List<Object> searchResults = null;
        try{
            //  SessionFactory sessionFactory = (SessionFactory) PortalBeanLocatorUtil.locate("liferaySessionFactory");
            session = openSession();
            SQLQuery q = session.createSQLQuery(query.toString());
            searchResults = (List<Object>) QueryUtil.list(q, getDialect(), -1, -1);
            _logger.info("searchResults----------"+searchResults.size());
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

    /***
     *
     * @param chartNumber
     * @return
     */
    private String _generateQuery(String chartNumber){
       StringBundler query = new StringBundler();
       if(Validator.isNotNull(chartNumber)){
        query.append(" WHERE nho_intm_charts.intmChartIntId="+chartNumber);
        query.append(" AND nho_intm_charts.status = 1");
        query.append(" ORDER BY year DESC");
       }
        _logger.info("subquery----------"+query.toString());
       return query.toString();
    }

    /***
     *
     * @param noticeNum
     * @param year
     * @return
     */
    private String _generateNoticeAndYearQuery(String noticeNum,String year){
        StringBundler query = new StringBundler();
        if(Validator.isNotNull(noticeNum)){
            query.append(" WHERE nho_Intm_single_notice.noticeNum like ''%"+noticeNum+"'%'");
            query.append(" AND nho_Intm_monthly_report.year ="+year);
        }
        _logger.info("subquery----------"+query.toString());
        return query.toString();
    }

    /**
     *
     * @param noticeNum
     * @return
     */
    private String _generateNoticeQuery(String noticeNum){
        StringBundler query = new StringBundler();
        if(Validator.isNotNull(noticeNum)){
            query.append(" WHERE nho_intm_charts.noticeId="+noticeNum);
            query.append(" AND nho_Intm_chart_iInt.statusInChartInt=1");
        }
        _logger.info("subquery----------"+query.toString());
        return query.toString();
    }

}
