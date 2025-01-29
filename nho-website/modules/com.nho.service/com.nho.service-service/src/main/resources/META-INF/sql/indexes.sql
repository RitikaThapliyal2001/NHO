create index IX_7A4027AC on nbp_india_wins_navarea_add (indiaWinsNavareaId);

create index IX_1A66143F on nbp_india_wins_t_and_p_add (indiaWinsTAndPNoticesId);

create index IX_ACA5365A on nho_India_wins_navarea (charts[$COLUMN_LENGTH:5000$], indiaWinsNavareaId);
create index IX_431090E6 on nho_India_wins_navarea (status[$COLUMN_LENGTH:75$]);
create index IX_B21CA3F7 on nho_India_wins_navarea (statusOfNavarea[$COLUMN_LENGTH:75$]);

create index IX_2BF85A14 on nho_India_wins_navtex (charts[$COLUMN_LENGTH:500$], indiaWinsNavtexId);
create index IX_2C3EB686 on nho_India_wins_navtex (status[$COLUMN_LENGTH:75$]);
create index IX_8654B4A1 on nho_India_wins_navtex (statusofNavtex[$COLUMN_LENGTH:75$]);

create index IX_C7D8A286 on nho_Intm_chart_iInt (chartNum[$COLUMN_LENGTH:75$], status[$COLUMN_LENGTH:75$]);
create index IX_278A79C on nho_Intm_chart_iInt (chartNum[$COLUMN_LENGTH:75$], statusInChartInt[$COLUMN_LENGTH:75$]);
create index IX_31AB7BCA on nho_Intm_chart_iInt (status[$COLUMN_LENGTH:75$]);

create index IX_833AF0A9 on nho_Intm_monthly_report (status[$COLUMN_LENGTH:75$]);
create index IX_24BA09FD on nho_Intm_monthly_report (userId);

create index IX_B66FAD3A on nho_Intm_single_notice (chartNum[$COLUMN_LENGTH:75$]);
create index IX_2759FC00 on nho_Intm_single_notice (noticeNum[$COLUMN_LENGTH:75$]);
create index IX_B9C4C3E4 on nho_Intm_single_notice (status[$COLUMN_LENGTH:75$]);

create index IX_81A57F93 on nho_india_wins_navarea_add (indiaWinsNavareaId);

create index IX_D7AB6EF1 on nho_india_wins_navtex_Add (indiaWinsNavtexId, counter[$COLUMN_LENGTH:75$]);

create index IX_E9EE94B8 on nho_india_wins_t_and_p_add (indiaWinsTAndPNoticesId);

create index IX_CA149408 on nho_india_wins_t_and_p_notice (charts[$COLUMN_LENGTH:500$], indiaWinsTAndPNoticesId);
create index IX_529E21DC on nho_india_wins_t_and_p_notice (status[$COLUMN_LENGTH:75$]);
create index IX_AC53DFF6 on nho_india_wins_t_and_p_notice (statusOfTAndPNotice[$COLUMN_LENGTH:75$]);

create index IX_AE47DAF0 on nho_intm_charts (intmChartIntId);
create index IX_CAEA3499 on nho_intm_charts (noticeId);

create index IX_A729D27A on nho_nautical_publication (status[$COLUMN_LENGTH:75$]);

create index IX_97E29929 on nho_oc_chart (status[$COLUMN_LENGTH:75$]);

create index IX_1320D776 on nho_oc_enc (chartNum[$COLUMN_LENGTH:75$], ocEncId);
create index IX_9D643AE5 on nho_oc_enc (status[$COLUMN_LENGTH:75$]);