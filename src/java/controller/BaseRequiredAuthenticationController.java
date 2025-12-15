/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import model.User;

/**
 *
 * @author vulea
 */
public abstract class BaseRequiredAuthenticationController extends HttpServlet {

    private User getAuthenticated(HttpServletRequest req) {
        HttpSession session = req.getSession();
        User account = (User) session.getAttribute("account");
        return account;
    }

    protected abstract void
            doPost(HttpServletRequest req, HttpServletResponse resp, User account) throws ServletException, IOException;

    protected abstract void
            doGet(HttpServletRequest req, HttpServletResponse resp, User account) throws ServletException, IOException;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User account = getAuthenticated(req);
        if (account == null) {
            req.setAttribute("message", "You have not yet authenticated");
            req.getRequestDispatcher("/views/error/ErrorNotify.jsp").forward(req, resp);
        } else {
            doPost(req, resp, account);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User account = getAuthenticated(req);
        if (account == null) {
            req.setAttribute("message", "You have not yet authenticated");
            req.getRequestDispatcher("/views/error/ErrorNotify.jsp").forward(req, resp);
        } else {
            doGet(req, resp, account);
        }
    }

}
