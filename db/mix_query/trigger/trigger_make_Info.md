# make table
```
create table reg_history_log
(
    id         varchar(255) not null primary key,
    tbl_name   varchar(255),
    schemaname varchar(255),
    tgr_at     timestamp,
    operation  varchar(255),
    new_val    text,
    old_val    text

);
```

# function
```
CREATE FUNCTION history_log_fn() RETURNS trigger AS
$$
BEGIN
    IF TG_OP = 'INSERT'
    THEN
        INSERT INTO reg_history_log (id, tbl_name, schemaname, tgr_at, operation, new_val)
        VALUES (gen_random_uuid(), TG_RELNAME, TG_TABLE_SCHEMA, now(), TG_OP, row_to_json(NEW));
        RETURN NEW;
    ELSIF TG_OP = 'UPDATE'
    THEN
        INSERT INTO reg_history_log (id, tbl_name, schemaname, tgr_at, operation, new_val, old_val)
        VALUES (gen_random_uuid(), TG_RELNAME, TG_TABLE_SCHEMA, now(), TG_OP, row_to_json(NEW), row_to_json(OLD));
        RETURN NEW;
    ELSIF TG_OP = 'DELETE'
    THEN
        INSERT INTO reg_history_log (id, tbl_name, schemaname, tgr_at, operation, old_val)
        VALUES (gen_random_uuid(), TG_RELNAME, TG_TABLE_SCHEMA, now(), TG_OP, row_to_json(OLD));
        RETURN OLD;
    END IF;
END;
$$ LANGUAGE 'plpgsql' SECURITY DEFINER;
```


# trigger
```
CREATE TRIGGER tgr_hl_file_info AFTER INSERT OR UPDATE OR DELETE ON file_info  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_hl_lookup_detail_relation AFTER INSERT OR UPDATE OR DELETE ON lookup_detail_relation  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_hl_reg_api_info AFTER INSERT OR UPDATE OR DELETE ON reg_api_info  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_hl_reg_appointment_queue_display_doctor AFTER INSERT OR UPDATE OR DELETE ON reg_appointment_queue_display_doctor  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_hl_reg_appointment_queue_display_room AFTER INSERT OR UPDATE OR DELETE ON reg_appointment_queue_display_room  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_hl_reg_branch AFTER INSERT OR UPDATE OR DELETE ON reg_branch  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_hl_reg_department AFTER INSERT OR UPDATE OR DELETE ON reg_department  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_hl_reg_department_room AFTER INSERT OR UPDATE OR DELETE ON reg_department_room  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_hl_reg_doctor_room_log AFTER INSERT OR UPDATE OR DELETE ON reg_doctor_room_log  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_hl_reg_employee AFTER INSERT OR UPDATE OR DELETE ON reg_employee  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_hl_reg_employee_department AFTER INSERT OR UPDATE OR DELETE ON reg_employee_department  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_hl_reg_employee_resource_wise_access AFTER INSERT OR UPDATE OR DELETE ON reg_employee_resource_wise_access  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_hl_reg_employee_roaster AFTER INSERT OR UPDATE OR DELETE ON reg_employee_roaster  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_hl_reg_employee_role AFTER INSERT OR UPDATE OR DELETE ON reg_employee_role  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_hl_reg_hr_shift AFTER INSERT OR UPDATE OR DELETE ON reg_hr_shift  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_hl_reg_login_log AFTER INSERT OR UPDATE OR DELETE ON reg_login_log  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_hl_reg_lookup_detail AFTER INSERT OR UPDATE OR DELETE ON reg_lookup_detail  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_hl_reg_patient_account AFTER INSERT OR UPDATE OR DELETE ON reg_patient_account  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_hl_reg_patient_reg_doc AFTER INSERT OR UPDATE OR DELETE ON reg_patient_reg_doc  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_hl_reg_patient_reg_info AFTER INSERT OR UPDATE OR DELETE ON reg_patient_reg_info  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_hl_reg_role AFTER INSERT OR UPDATE OR DELETE ON reg_role  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_hl_reg_role_api_info AFTER INSERT OR UPDATE OR DELETE ON reg_role_api_info  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_hl_reg_room AFTER INSERT OR UPDATE OR DELETE ON reg_room  FOR EACH ROW EXECUTE PROCEDURE history_log_fn();

```
