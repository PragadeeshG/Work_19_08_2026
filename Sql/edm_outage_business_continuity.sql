create table if not exists edm_outage_business_continuity(
continuity_id bigint not null,
outage_id bigint null,
continuity_plan_name varchar(255) null,
critical_service varchar(255) null,
fallback_service varchar(255) null,
alternate_repository varchar(255) null,
failover_initiated_time varchar(255) null,
failover_completed_time varchar(255) null,
recovery_time_objective_minutes bigint null,
recovery_point_objective_minutes bigint null,
actual_recovery_time_minutes bigint null,
constraint edm_outage_business_continuity_pk primary key(continuity_id));