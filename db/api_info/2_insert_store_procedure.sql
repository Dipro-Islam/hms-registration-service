create or replace procedure insert_reg_api_info(idVal varchar, methodVal varchar, uriVal varchar, moduleVal varchar)
language plpgsql
as $$
declare
-- variable declaration
begin

INSERT INTO reg_api_info (id, method, uri, module_enum_key) VALUES
(idVal, methodVal, uriVal, moduleVal);

end; $$




