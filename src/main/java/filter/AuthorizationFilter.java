package filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter({"/*"})
public class AuthorizationFilter implements Filter {

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req =
                (HttpServletRequest) request;

        HttpServletResponse resp =
                (HttpServletResponse) response;

        String uri = req.getRequestURI();
        String contextPath =
                req.getContextPath();

        // Public pages
        // Public URLs
        if (uri.equals(contextPath + "/")
                || uri.contains("login")
                || uri.contains("register")
                || uri.contains(".css")
                || uri.contains(".js")
                || uri.contains("index.jsp")) {

            chain.doFilter(request, response);
            return;
        }
        HttpSession session =
                req.getSession(false);

        if (session == null) {

            resp.sendRedirect(
                    req.getContextPath()
                            + "/login.jsp");

            return;
        }

        String role =
                (String) session.getAttribute("role");

        if (role == null) {

            resp.sendRedirect(
                    req.getContextPath()
                            + "/login.jsp");

            return;
        }
        // ADMIN URLs
        if (uri.contains("/admin/")) {

            if (!role.equalsIgnoreCase("ADMIN")) {

                resp.sendError(
                        HttpServletResponse.SC_FORBIDDEN,
                        "Access Denied");

                return;
            }
        }
        // RECEPTIONIST URLs
        if (uri.contains("/receptionist/")) {

            if (!role.equalsIgnoreCase("RECEPTIONIST")) {

                resp.sendError(
                        HttpServletResponse.SC_FORBIDDEN,
                        "Access Denied");

                return;
            }
        }
        // CUSTOMER URLs
        if (uri.contains("/customer/")) {

            if (!role.equalsIgnoreCase("CUSTOMER")) {

                resp.sendError(
                        HttpServletResponse.SC_FORBIDDEN,
                        "Access Denied");

                return;
            }
        }

        chain.doFilter(request, response);
    }
    }
