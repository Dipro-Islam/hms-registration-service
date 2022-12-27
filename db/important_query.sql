ALTER TABLE table_name DROP COLUMN column_name;

ALTER TABLE table_name ADD column_name varchar(255);

ALTER TABLE reg_employee_resource_wise_access RENAME COLUMN isdefault to is_default;

alter table reg_lookup_detail  add constraint fk_reg_lookup_detail_parent_id
    foreign key (parent_lookup_detail_id) references reg_lookup_detail;