TYPE=VIEW
query=select `ventasjhoel`.`producto`.`ID_PRODUCTO` AS `ID_PRODUCTO`,`ventasjhoel`.`producto`.`NOMB_PROD` AS `NOMB_PROD`,`ventasjhoel`.`producto`.`PREC_PROD` AS `PREC_PROD`,`ventasjhoel`.`producto`.`OBSV_PROD` AS `OBSV_PROD`,`ventasjhoel`.`producto`.`FOTO_PROD` AS `FOTO_PROD` from `ventasjhoel`.`producto` where `ventasjhoel`.`producto`.`ESTA_PROD` = 1
md5=ea11a83825d3b91662888e11b760f4d6
updatable=1
algorithm=0
definer_user=
definer_host=
suid=2
with_check_option=0
timestamp=0001761498387069156
create-version=2
source=SELECT ID_PRODUCTO, NOMB_PROD, PREC_PROD, OBSV_PROD, FOTO_PROD\nFROM PRODUCTO\nWHERE ESTA_PROD = 1
client_cs_name=utf8
connection_cl_name=utf8_general_ci
view_body_utf8=select `ventasjhoel`.`producto`.`ID_PRODUCTO` AS `ID_PRODUCTO`,`ventasjhoel`.`producto`.`NOMB_PROD` AS `NOMB_PROD`,`ventasjhoel`.`producto`.`PREC_PROD` AS `PREC_PROD`,`ventasjhoel`.`producto`.`OBSV_PROD` AS `OBSV_PROD`,`ventasjhoel`.`producto`.`FOTO_PROD` AS `FOTO_PROD` from `ventasjhoel`.`producto` where `ventasjhoel`.`producto`.`ESTA_PROD` = 1
mariadb-version=100432
