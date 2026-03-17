/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package SessionBean;

import java.io.IOException;
import java.io.PrintWriter;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author Lenovo
 */
public class calcservlet extends HttpServlet {

    @EJB
    private calcbeanLocal calcbean;
    

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        String operation = request.getParameter("operation");
        String t1 = request.getParameter("t1");
        String t2 = request.getParameter("t2");
        String result = "";

        if (operation != null && t1 != null && !t1.isEmpty()) {
            try {
                int a = Integer.parseInt(t1);
                int b = (t2 != null && !t2.isEmpty()) ? Integer.parseInt(t2) : 0;

                switch (operation) {
                    case "add":
                        result = "Suma: " + calcbean.addition(a, b);
                        break;
                    case "subtract":
                        result = "Resta: " + calcbean.subtract(a, b);
                        break;
                    case "multiply":
                        result = "Multiplicar: " + calcbean.multiply(a, b);
                        break;
                    case "divide":
                        result = "Division: " + calcbean.divide(a, b);
                        break;
                    case "module":
                        result = "Module: " + calcbean.module(a, b);
                        break;
                    case "square":
                        result = "Cuadrado: " + calcbean.square(a);
                        break;
                }
            } catch (ArithmeticException e) {
                result = "Error: " + e.getMessage();
            } catch (NumberFormatException e) {
                result = "Error: ingresa numeros validos.";
            }
        }

        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head><title>Calculadora</title></head>");
            out.println("<body>");
            out.println("<h2>Calculadora</h2>");
            out.println("<form method='GET'>");
            out.println("  Numero A: <input type='number' name='t1' value='" + (t1 != null ? t1 : "") + "'><br><br>");
            out.println("  Numero B: <input type='number' name='t2' value='" + (t2 != null ? t2 : "") + "'><br><br>");
            out.println("  <input type='submit' name='operation' value='add'      onclick=\"this.value='add'\"><br><br>");
            out.println("  <input type='submit' name='operation' value='subtract'><br><br>");
            out.println("  <input type='submit' name='operation' value='multiply'><br><br>");
            out.println("  <input type='submit' name='operation' value='divide'><br><br>");
            out.println("  <input type='submit' name='operation' value='module'><br><br>");
            out.println("  <input type='submit' name='operation' value='square'><br><br>");
            out.println("</form>");
            if (!result.isEmpty()) {
                out.println("<h3>Resultado: " + result + "</h3>");
            }
            out.println("</body></html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
