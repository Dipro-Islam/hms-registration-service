```
CREATE TRIGGER trigger_for_test1
    AFTER INSERT OR UPDATE OR DELETE ON test1
    FOR EACH ROW EXECUTE PROCEDURE change_trigger();



CREATE FUNCTION change_trigger() RETURNS trigger AS $$
BEGIN
    IF TG_OP = 'INSERT'
    THEN
        INSERT INTO t_history (tabname, schemaname, operation, new_val)
        VALUES (TG_RELNAME, TG_TABLE_SCHEMA, TG_OP, row_to_json(NEW));
        RETURN NEW;
    ELSIF TG_OP = 'UPDATE'
    THEN
        INSERT INTO t_history (tabname, schemaname, operation, new_val, old_val)
        VALUES (TG_RELNAME, TG_TABLE_SCHEMA, TG_OP,
                row_to_json(NEW), row_to_json(OLD));
        RETURN NEW;
    ELSIF TG_OP = 'DELETE'
    THEN
        INSERT INTO t_history (tabname, schemaname, operation, old_val)
        VALUES (TG_RELNAME, TG_TABLE_SCHEMA, TG_OP, row_to_json(OLD));
        RETURN OLD;
    END IF;
END;
$$ LANGUAGE 'plpgsql' SECURITY DEFINER;



insert into test1(id,name,created_at,enabled,amount) values(gen_random_uuid (), CONCAT (gen_random_uuid()) , now(),true,5);
update test1 set  name = 'name 1' where id= '337e828d-fd1c-4643-9a36-def55e6eb681';
delete from test1 where id= '337e828d-fd1c-4643-9a36-def55e6eb681';

```