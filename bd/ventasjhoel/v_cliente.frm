TYPE=VIEW
query=select `c`.`ID_CLIENTE` AS `ID_CLIENTE`,`c`.`RUC_CLIE` AS `RUC_CLIE`,`c`.`NOMB_CLIE` AS `NOMB_CLIE`,`c`.`DIRE_CLIE` AS `DIRE_CLIE`,`d`.`NOMB_DIST` AS `NOMB_DIST`,`c`.`TELF_CLIE` AS `TELF_CLIE`,`c`.`CELU_CLIE` AS `CELU_CLIE`,`c`.`EMAI_CLIE` AS `EMAI_CLIE`,`c`.`OBSV_CLIE` AS `OBSV_CLIE` from (`ventasjhoel`.`cliente` `c` join `ventasjhoel`.`distrito` `d` on(`c`.`ID_DISTRITO` = `d`.`ID_DISTRITO`)) where `c`.`ESTA_CLIE` = 1 order by 1
md5=ed345833a56a5f4782095a963c8cc290
updatable=1
algorithm=0
definer_user=
definer_host=
suid=2
with_check_option=0
timestamp=0001764863388652276
create-version=2
source=SELECT C.ID_CLIENTE, C.RUC_CLIE, C.NOMB_CLIE, C.DIRE_CLIE, D.NOMB_DIST, C.TELF_CLIE, C.CELU_CLIE, C.EMAI_CLIE, C.OBSV_CLIE\nFROM CLIENTE C INNER JOIN DISTRITO D\nON C.ID_DISTRITO = D.ID_DISTRITO\nWHERE C.ESTA_CLIE = 1\nORDER BY 1
client_cs_name=utf8
connection_cl_name=utf8_general_ci
view_body_utf8=select `c`.`ID_CLIENTE` AS `ID_CLIENTE`,`c`.`RUC_CLIE` AS `RUC_CLIE`,`c`.`NOMB_CLIE` AS `NOMB_CLIE`,`c`.`DIRE_CLIE` AS `DIRE_CLIE`,`d`.`NOMB_DIST` AS `NOMB_DIST`,`c`.`TELF_CLIE` AS `TELF_CLIE`,`c`.`CELU_CLIE` AS `CELU_CLIE`,`c`.`EMAI_CLIE` AS `EMAI_CLIE`,`c`.`OBSV_CLIE` AS `OBSV_CLIE` from (`ventasjhoel`.`cliente` `c` join `ventasjhoel`.`distrito` `d` on(`c`.`ID_DISTRITO` = `d`.`ID_DISTRITO`)) where `c`.`ESTA_CLIE` = 1 order by 1
mariadb-version=100432
