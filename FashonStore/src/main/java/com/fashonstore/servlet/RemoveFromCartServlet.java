package com.fashonstore.servlet;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.fashonstore.model.CartItem;

// This URL tells Tomcat to listen for the "Remove" button clicks
@WebServlet("/RemoveFromCartServlet")
public class RemoveFromCartServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        HttpSession session = request.getSession();

        List<CartItem> cart =
            (List<CartItem>) session.getAttribute("cart");

        if(cart != null){

            Iterator<CartItem> iterator = cart.iterator();

            while(iterator.hasNext()){

                CartItem item = iterator.next();

                if(item.getProduct().getId() == id){

                    iterator.remove();
                    break;
                }
            }
        }

        response.sendRedirect("cart.jsp");
    }
}