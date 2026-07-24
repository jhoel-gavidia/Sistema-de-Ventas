TYPE=VIEW
query=select `h`.`ID_FACTURA` AS `ID_FACTURA`,`h`.`FECH_FACT` AS `FECH_FACT`,`h`.`ID_CLIENTE` AS `ID_CLIENTE`,`c`.`NOMB_CLIE` AS `NOMB_CLIE`,`h`.`ID_EMPLEADO` AS `ID_EMPLEADO`,`e`.`NOMB_EMPL` AS `NOMB_EMPL`,`e`.`APAT_EMPL` AS `APAT_EMPL`,`h`.`STOT_FACT` AS `STOT_FACT`,`h`.`IGV_FACT` AS `IGV_FACT`,`h`.`TOTA_FACT` AS `TOTA_FACT`,`h`.`OBSV_FACT` AS `OBSV_FACT`,`h`.`ESTA_FACT` AS `ESTA_FACT`,`h`.`TRANSA` AS `TRANSA`,`h`.`USUARIO` AS `USUARIO`,`h`.`FECHAHORA` AS `FECHAHORA` from ((`ventasjhoel`.`h_factura` `h` join `ventasjhoel`.`cliente` `c` on(`h`.`ID_CLIENTE` = `c`.`ID_CLIENTE`)) join `ventasjhoel`.`empleado` `e` on(`h`.`ID_EMPLEADO` = `e`.`ID_EMPLEADO`))
md5=5114ee466d5c13a5ff37fd9aad57634b
updatable=1
algorithm=0
definer_user=
definer_host=
suid=2
with_check_option=0
timestamp=0001766589485303347
create-version=2
source=SELECT H.ID_FACTURA, H.FECH_FACT, H.ID_CLIENTE, C.NOMB_CLIE, H.ID_EMPLEADO, E.NOMB_EMPL, E.APAT_EMPL, H.STOT_FACT, H.IGV_FACT, H.TOTA_FACT,\nH.OBSV_FACT, H.ESTA_FACT, H.TRANSA, H.USUARIO, H.FECHAHORA\nFROM H_FACTURA H INNER JOIN CLIENTE C\nON H.ID_CLIENTE = C.ID_CLIENTE\nINNER JOIN EMPLEADO E\nON H.ID_EMPLEADO = E.ID_EMPLEADO
client_cs_name=utf8
connection_cl_name=utf8_general_ci
view_body_utf8=select `h`.`ID_FACTURA` AS `ID_FACTURA`,`h`.`FECH_FACT` AS `FECH_FACT`,`h`.`ID_CLIENTE` AS `ID_CLIENTE`,`c`.`NOMB_CLIE` AS `NOMB_CLIE`,`h`.`ID_EMPLEADO` AS `ID_EMPLEADO`,`e`.`NOMB_EMPL` AS `NOMB_EMPL`,`e`.`APAT_EMPL` AS `APAT_EMPL`,`h`.`STOT_FACT` AS `STOT_FACT`,`h`.`IGV_FACT` AS `IGV_FACT`,`h`.`TOTA_FACT` AS `TOTA_FACT`,`h`.`OBSV_FACT` AS `OBSV_FACT`,`h`.`ESTA_FACT` AS `ESTA_FACT`,`h`.`TRANSA` AS `TRANSA`,`h`.`USUARIO` AS `USUARIO`,`h`.`FECHAHORA` AS `FECHAHORA` from ((`ventasjhoel`.`h_factura` `h` join `ventasjhoel`.`cliente` `c` on(`h`.`ID_CLIENTE` = `c`.`ID_CLIENTE`)) join `ventasjhoel`.`empleado` `e` on(`h`.`ID_EMPLEADO` = `e`.`ID_EMPLEADO`))
mariadb-version=100432
