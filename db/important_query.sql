ALTER TABLE table_name DROP COLUMN column_name;

ALTER TABLE table_name ADD column_name varchar(255);

ALTER TABLE reg_employee_resource_wise_access RENAME COLUMN isdefault to is_default;

alter table reg_lookup_detail  add constraint fk_reg_lookup_detail_parent_id
    foreign key (parent_lookup_detail_id) references reg_lookup_detail;


create table test(
    id         varchar(255) not null primary key,
    name       varchar(255),
    created_at timestamp,
    enabled    boolean      not null,
    amount     numeric(19, 2)
);

do $$
declare
    name1 varchar(50) := gen_random_uuid();
begin
for r in 1..10
            loop
                INSERT INTO test (id, name, created_at, enabled, amount)
                values (gen_random_uuid (), CONCAT (gen_random_uuid(), ' ', r) , now(),true,r);
end loop;
end; $$;

