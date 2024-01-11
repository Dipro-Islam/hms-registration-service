```
DO $$
    DECLARE
        v1  TEXT;
        arr1  text[] := array['test1','test2'];
    BEGIN
        foreach v1 in array arr1 loop
                raise info '%', v1;
                EXECUTE format('CREATE OR REPLACE TRIGGER trigger_%s AFTER INSERT OR UPDATE OR DELETE ON %s '
                               'FOR EACH ROW EXECUTE PROCEDURE trigger_function()', v1, v1);
            end loop;
    END;
$$ language 'plpgsql';


CREATE TRIGGER trigger_test1 AFTER INSERT OR UPDATE OR DELETE ON test1
    FOR EACH ROW EXECUTE PROCEDURE trigger_function();

CREATE TRIGGER trigger_test2 AFTER INSERT OR UPDATE OR DELETE ON test2
    FOR EACH ROW EXECUTE PROCEDURE trigger_function();



CREATE OR REPLACE FUNCTION trigger_function() RETURNS TRIGGER LANGUAGE PLPGSQL
AS $$
BEGIN
    IF TG_OP = 'INSERT'
    THEN
        INSERT INTO t_history (tabname, schemaname, operation, new_val)
        VALUES (TG_RELNAME, TG_TABLE_SCHEMA, TG_OP, row_to_json(NEW));
        RETURN NEW;
    ELSIF TG_OP = 'UPDATE'
    THEN
        INSERT INTO t_history (tabname, schemaname, operation, new_val, old_val)
        VALUES (TG_RELNAME, TG_TABLE_SCHEMA, TG_OP, row_to_json(NEW), row_to_json(OLD));
        RETURN NEW;
    ELSIF TG_OP = 'DELETE'
    THEN
        INSERT INTO t_history (tabname, schemaname, operation, old_val)
        VALUES (TG_RELNAME, TG_TABLE_SCHEMA, TG_OP, row_to_json(OLD));
        RETURN OLD;
    END IF;
END;
$$;
```