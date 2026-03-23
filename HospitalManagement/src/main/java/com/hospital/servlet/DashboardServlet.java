package com.hospital.servlet;

import com.hospital.dao.*;
import com.hospital.model.User;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("user");
        DoctorDAO doctorDAO = new DoctorDAO();
        PatientDAO patientDAO = new PatientDAO();
        AppointmentDAO apptDAO = new AppointmentDAO();

        req.setAttribute("totalDoctors", doctorDAO.countDoctors());
        req.setAttribute("totalPatients", patientDAO.countPatients());
        req.setAttribute("totalAppointments", apptDAO.countAppointments());
        req.setAttribute("todayAppointments", apptDAO.countTodayAppointments());

        if ("ADMIN".equals(user.getRole())) {
            req.setAttribute("recentDoctors", doctorDAO.getAllDoctors());
            req.setAttribute("recentPatients", patientDAO.getAllPatients());
            req.getRequestDispatcher("/WEB-INF/jsp/admin/dashboard.jsp").forward(req, resp);
        } else {
            req.setAttribute("appointments", apptDAO.getAllAppointments());
            req.getRequestDispatcher("/WEB-INF/jsp/receptionist/dashboard.jsp").forward(req, resp);
        }
    }
}
