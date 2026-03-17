<%-- 
    Document   : calcjsp
    Created on : 16/03/2026, 7:11:18 p. m.
    Author     : Lenovo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h2>Calculadora</h2>
        <form action="calcservlet" method="GET">
            Numero A: <input type="number" name="t1"><br><br>
            Numero B: <input type="number" name="t2"><br><br>
            <input type="submit" name="operation" value="add">      Sumar<br><br>
            <input type="submit" name="operation" value="subtract">  Restar<br><br>
            <input type="submit" name="operation" value="multiply">  Multiplicar<br><br>
            <input type="submit" name="operation" value="divide">    Dividir<br><br>
            <input type="submit" name="operation" value="modulo">    Modulo<br><br>
            <input type="submit" name="operation" value="square">    Cuadrado<br><br>
        </form>
    </body>
</html>
