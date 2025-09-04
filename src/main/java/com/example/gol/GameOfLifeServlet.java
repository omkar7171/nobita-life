
package com.example.gol;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "GameOfLifeServlet", urlPatterns = "/simulate")
public class GameOfLifeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int rows = parseInt(req.getParameter("rows"), 20, 5, 200);
        int cols = parseInt(req.getParameter("cols"), 30, 5, 200);
        int steps = parseInt(req.getParameter("steps"), 0, 0, 500);
        Long seed = parseLong(req.getParameter("seed"));

        GameOfLife gol = new GameOfLife(rows, cols, seed);
        for (int i = 0; i < steps; i++) {
            gol.step();
        }

        resp.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Game of Life</title>");
            out.println("<link rel='stylesheet' href='styles.css'></head><body><div class='container'>");
            out.println("<h1>Game of Life</h1>");
            out.printf("<p>rows=%d cols=%d steps=%d seed=%s</p>%n", rows, cols, steps, String.valueOf(seed));
            renderTable(out, gol.getGrid());
            out.println("<p><a href='index.jsp'>&larr; Back</a></p>");
            out.println("</div></body></html>");
        }
    }

    private static void renderTable(PrintWriter out, boolean[][] grid) {
        out.println("<table class='gol'>");
        for (boolean[] row : grid) {
            out.println("<tr>");
            for (boolean cell : row) {
                out.printf("<td class='%s'></td>%n", cell ? "alive" : "dead");
            }
            out.println("</tr>");
        }
        out.println("</table>");
    }

    private static int parseInt(String s, int def, int min, int max) {
        try {
            int v = Integer.parseInt(s);
            if (v < min) return min;
            if (v > max) return max;
            return v;
        } catch (Exception e) {
            return def;
        }
    }

    private static Long parseLong(String s) {
        try { return Long.parseLong(s); } catch (Exception e) { return null; }
    }
}
