create table test1(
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
                INSERT INTO test1 (id, name, created_at, enabled, amount)
                values (gen_random_uuid (), CONCAT (gen_random_uuid(), ' ', r) , now(),true,r);
end loop;
end; $$;

