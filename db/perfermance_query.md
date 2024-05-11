SELECT queryid, query, calls, total_exec_time , rows,
100.0 * shared_blks_hit / nullif(shared_blks_hit + shared_blks_read, 0) AS hit_percent
FROM pg_stat_statements ORDER BY total_exec_time DESC LIMIT 10;

SELECT * FROM pg_stat_activity WHERE datname = 'somch_opd_qa';

SELECT pid ,datname ,usename ,application_name ,client_hostname ,client_port ,backend_start ,query_start ,query ,state
FROM pg_stat_activity WHERE state = 'active' and datname = 'somch_opd_qa';