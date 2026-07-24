TYPE=VIEW
query=select `f`.`ID_FACTURA` AS `ID_FACTURA`,`f`.`FECH_FACT` AS `FECH_FACT`,`c`.`RUC_CLIE` AS `RUC_CLIE`,`c`.`NOMB_CLIE` AS `NOMB_CLIE`,`c`.`DIRE_CLIE` AS `DIRE_CLIE`,`c`.`CELU_CLIE` AS `CELU_CLIE`,`e`.`NOMB_EMPL` AS `NOMB_EMPL`,`e`.`APAT_EMPL` AS `APAT_EMPL`,`e`.`AMAT_EMPL` AS `AMAT_EMPL`,`f`.`IGV_FACT` AS `IGV_FACT`,`f`.`STOT_FACT` AS `STOT_FACT`,`f`.`TOTA_FACT` AS `TOTA_FACT`,`p`.`NOMB_PROD` AS `NOMB_PROD`,`d`.`PREC_PROD` AS `PREC_PROD`,`d`.`CANTIDAD` AS `CANTIDAD`,`d`.`IMPORTE` AS `IMPORTE` from ((((`ventasjhoel`.`factura` `f` join `ventasjhoel`.`detalle_factura` `d` on(`f`.`ID_FACTURA` = `d`.`ID_FACTURA`)) join `ventasjhoel`.`cliente` `c` on(`c`.`ID_CLIENTE` = `f`.`ID_CLIENTE`)) join `ventasjhoel`.`empleado` `e` on(`e`.`ID_EMPLEADO` = `f`.`ID_EMPLEADO`)) join `ventasjhoel`.`producto` `p` on(`d`.`ID_PRODUCTO` = `p`.`ID_PRODUCTO`))
md5=bdbcf2aa7fe7de1e98d52d2374433f4f
updatable=1
algorithm=0
definer_user=
definer_host=
suid=2
with_check_option=0
timestamp=0001766583465794183
create-version=2
source=SELECT F.ID_FACTURA, F.FECH_FACT, C.RUC_CLIE, C.NOMB_CLIE, C.DIRE_CLIE, C.CELU_CLIE, E.NOMB_EMPL, E.APAT_EMPL, E.AMAT_EMPL, F.IGV_FACT,\nF.STOT_FACT, F.TOTA_FACT, P.NOMB_PROD, D.PREC_PROD, D.CANTIDAD, D.IMPORTE\nFROM FACTURA F INNER JOIN DETALLE_FACTURA D\nON F.ID_FACTURA = D.ID_FACTURA\nINNER JOIN CLIENTE C\nON C.ID_CLIENTE = F.ID_CLIENTE\nINNER JOIN EMPLEADO E\nON E.ID_EMPLEADO = F.ID_EMPLEADO\nINNER JOIN PRODUCTO P\nON D.ID_PRODUCTO = P.ID_PRODUCTO
client_cs_name=utf8
connection_cl_name=utf8_general_ci
view_body_utf8=select `f`.`ID_FACTURA` AS `ID_FACTURA`,`f`.`FECH_FACT` AS `FECH_FACT`,`c`.`RUC_CLIE` AS `RUC_CLIE`,`c`.`NOMB_CLIE` AS `NOMB_CLIE`,`c`.`DIRE_CLIE` AS `DIRE_CLIE`,`c`.`CELU_CLIE` AS `CELU_CLIE`,`e`.`NOMB_EMPL` AS `NOMB_EMPL`,`e`.`APAT_EMPL` AS `APAT_EMPL`,`e`.`AMAT_EMPL` AS `AMAT_EMPL`,`f`.`IGV_FACT` AS `IGV_FACT`,`f`.`STOT_FACT` AS `STOT_FACT`,`f`.`TOTA_FACT` AS `TOTA_FACT`,`p`.`NOMB_PROD` AS `NOMB_PROD`,`d`.`PREC_PROD` AS `PREC_PROD`,`d`.`CANTIDAD` AS `CANTIDAD`,`d`.`IMPORTE` AS `IMPORTE` from ((((`ventasjhoel`.`factura` `f` join `ventasjhoel`.`detalle_factura` `d` on(`f`.`ID_FACTURA` = `d`.`ID_FACTURA`)) join `ventasjhoel`.`cliente` `c` on(`c`.`ID_CLIENTE` = `f`.`ID_CLIENTE`)) join `ventasjhoel`.`empleado` `e` on(`e`.`ID_EMPLEADO` = `f`.`ID_EMPLEADO`)) join `ventasjhoel`.`producto` `p` on(`d`.`ID_PRODUCTO` = `p`.`ID_PRODUCTO`))
mariadb-version=100432
