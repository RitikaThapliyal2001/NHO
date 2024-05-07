create table nho_India_wins_navarea (
	indiaWinsNavareaId LONG not null primary key,
	groupId LONG,
	companyId LONG,
	userId LONG,
	userName VARCHAR(75) null,
	createDate DATE null,
	modifiedDate DATE null,
	feature VARCHAR(75) null,
	radius VARCHAR(75) null,
	date_ DATE null,
	Type VARCHAR(75) null,
	identifier VARCHAR(75) null,
	dtg VARCHAR(75) null,
	generalArea VARCHAR(75) null,
	latitude VARCHAR(75) null,
	longitude VARCHAR(75) null,
	place VARCHAR(75) null,
	charts VARCHAR(75) null,
	saveAsNavtex VARCHAR(75) null,
	message VARCHAR(75) null,
	status VARCHAR(75) null
);

create table nho_India_wins_navtex (
	indiaWinsNavtexId LONG not null primary key,
	groupId LONG,
	companyId LONG,
	userId LONG,
	userName VARCHAR(75) null,
	createDate DATE null,
	modifiedDate DATE null,
	feature VARCHAR(75) null,
	type_ VARCHAR(75) null,
	radius VARCHAR(75) null,
	date_ DATE null,
	BChar VARCHAR(75) null,
	identifier VARCHAR(75) null,
	station VARCHAR(75) null,
	latitude VARCHAR(75) null,
	longitude VARCHAR(75) null,
	place VARCHAR(75) null,
	charts VARCHAR(75) null,
	message VARCHAR(75) null,
	status VARCHAR(75) null
);

create table nho_Intm_chart_iInt (
	intmChartIntId LONG not null primary key,
	groupId LONG,
	companyId LONG,
	userId LONG,
	userName VARCHAR(75) null,
	createDate DATE null,
	modifiedDate DATE null,
	chartNum VARCHAR(75) null,
	intNum VARCHAR(75) null,
	editionTitle VARCHAR(75) null,
	publishedOn VARCHAR(75) null,
	status VARCHAR(75) null
);

create table nho_Intm_monthly_report (
	intmMonthlyReportId LONG not null primary key,
	groupId LONG,
	companyId LONG,
	userId LONG,
	userName VARCHAR(75) null,
	createDate DATE null,
	modifiedDate DATE null,
	edition VARCHAR(75) null,
	year VARCHAR(75) null,
	status VARCHAR(75) null
);

create table nho_Intm_single_notice (
	intmSingleNoticeId LONG not null primary key,
	groupId LONG,
	companyId LONG,
	userId LONG,
	userName VARCHAR(75) null,
	createDate DATE null,
	modifiedDate DATE null,
	edition VARCHAR(75) null,
	year VARCHAR(75) null,
	noticeNum VARCHAR(75) null,
	chartNum VARCHAR(75) null,
	PAndT VARCHAR(75) null,
	oldNoticeNum VARCHAR(75) null,
	status VARCHAR(75) null
);

create table nho_india_wins_t_and_p_notice (
	indiaWinsTAndPNoticesId LONG not null primary key,
	groupId LONG,
	companyId LONG,
	userId LONG,
	userName VARCHAR(75) null,
	createDate DATE null,
	modifiedDate DATE null,
	feature VARCHAR(75) null,
	date_ DATE null,
	radius VARCHAR(75) null,
	source VARCHAR(75) null,
	identifier VARCHAR(75) null,
	latitude VARCHAR(75) null,
	longitude VARCHAR(75) null,
	place VARCHAR(75) null,
	charts VARCHAR(75) null,
	notice VARCHAR(75) null,
	message VARCHAR(75) null,
	status VARCHAR(75) null
);

create table nho_nautical_publication (
	nauticalPublicationId LONG not null primary key,
	groupId LONG,
	companyId LONG,
	userId LONG,
	userName VARCHAR(75) null,
	createDate DATE null,
	modifiedDate DATE null,
	name VARCHAR(75) null,
	description VARCHAR(75) null,
	details VARCHAR(75) null,
	pubNum VARCHAR(75) null,
	edition VARCHAR(75) null,
	status VARCHAR(75) null
);

create table nho_oc_chart (
	ocChartId LONG not null primary key,
	groupId LONG,
	companyId LONG,
	userId LONG,
	userName VARCHAR(75) null,
	createDate DATE null,
	modifiedDate DATE null,
	ChartNo VARCHAR(75) null,
	Int VARCHAR(75) null,
	folio VARCHAR(75) null,
	name VARCHAR(75) null,
	category VARCHAR(75) null,
	generalArea VARCHAR(75) null,
	dpub VARCHAR(75) null,
	reprint VARCHAR(75) null,
	edition VARCHAR(75) null,
	scale VARCHAR(75) null,
	enc VARCHAR(75) null,
	latFrom VARCHAR(75) null,
	longFrom VARCHAR(75) null,
	latTo VARCHAR(75) null,
	status VARCHAR(75) null
);

create table nho_oc_enc (
	ocEncId LONG not null primary key,
	groupId LONG,
	companyId LONG,
	userId LONG,
	userName VARCHAR(75) null,
	createDate DATE null,
	modifiedDate DATE null,
	category VARCHAR(75) null,
	EncNum VARCHAR(75) null,
	chartNum VARCHAR(75) null,
	name VARCHAR(75) null,
	scale VARCHAR(75) null,
	Dpub DATE null,
	ENC VARCHAR(75) null,
	LongFrom VARCHAR(75) null,
	LatFrom VARCHAR(75) null,
	LatTo VARCHAR(75) null,
	LongTo VARCHAR(75) null,
	status VARCHAR(75) null
);