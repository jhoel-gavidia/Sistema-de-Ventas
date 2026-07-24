TYPE=VIEW
query=select `e`.`ID_EMPLEADO` AS `ID_EMPLEADO`,`e`.`NOMB_EMPL` AS `NOMB_EMPL`,`e`.`APAT_EMPL` AS `APAT_EMPL`,`e`.`AMAT_EMPL` AS `AMAT_EMPL`,`e`.`SEXO_EMPL` AS `SEXO_EMPL`,`e`.`DIRE_EMPL` AS `DIRE_EMPL`,`d`.`NOMB_DIST` AS `NOMB_DIST`,`e`.`TELF_EMPL` AS `TELF_EMPL`,`e`.`CELU_EMPL` AS `CELU_EMPL`,`e`.`EMAI_EMPL` AS `EMAI_EMPL`,`e`.`OBSV_EMPL` AS `OBSV_EMPL`,`e`.`FOTO_EMPL` AS `FOTO_EMPL` from (`ventasjhoel`.`empleado` `e` join `ventasjhoel`.`distrito` `d` on(`e`.`ID_DISTRITO` = `d`.`ID_DISTRITO`)) where `e`.`ESTA_EMPL` = 1 order by 1
md5=1d0c3110c997c01c273efce6fdbc079f
updatable=1
algorithm=0
definer_user=
definer_host=
suid=2
with_check_option=0
timestamp=0001761693070248922
create-version=2
source=SELECT\n    e.ID_EMPLEADO,\n    e.NOMB_EMPL,\n    e.APAT_EMPL,\n    e.AMAT_EMPL,\n    e.SEXO_EMPL,\n    e.DIRE_EMPL,\n    d.NOMB_DIST,\n    e.TELF_EMPL,\n    e.CELU_EMPL,\n    e.EMAI_EMPL,\n    e.OBSV_EMPL,\n    e.FOTO_EMPL\nFROM EMPLEADO e INNER JOIN DISTRITO d\nON e.ID_DISTRITO = d.ID_DISTRITO\nWHERE ESTA_EMPL = 1\nORDER BY 1
client_cs_name=utf8
connection_cl_name=utf8_general_ci
view_body_utf8=select `e`.`ID_EMPLEADO` AS `ID_EMPLEADO`,`e`.`NOMB_EMPL` AS `NOMB_EMPL`,`e`.`APAT_EMPL` AS `APAT_EMPL`,`e`.`AMAT_EMPL` AS `AMAT_EMPL`,`e`.`SEXO_EMPL` AS `SEXO_EMPL`,`e`.`DIRE_EMPL` AS `DIRE_EMPL`,`d`.`NOMB_DIST` AS `NOMB_DIST`,`e`.`TELF_EMPL` AS `TELF_EMPL`,`e`.`CELU_EMPL` AS `CELU_EMPL`,`e`.`EMAI_EMPL` AS `EMAI_EMPL`,`e`.`OBSV_EMPL` AS `OBSV_EMPL`,`e`.`FOTO_EMPL` AS `FOTO_EMPL` from (`ventasjhoel`.`empleado` `e` join `ventasjhoel`.`distrito` `d` on(`e`.`ID_DISTRITO` = `d`.`ID_DISTRITO`)) where `e`.`ESTA_EMPL` = 1 order by 1
mariadb-version=100432
