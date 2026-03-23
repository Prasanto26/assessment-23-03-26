package com.hospital.servlet;

import com.hospital.dao.DoctorDAO;
import com.hospital.model.Doctor;
import com.hospital.model.User;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class DoctorServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        if (!checkAdmin(req, resp)) return;

        String action = req.getParameter("action");
        DoctorDAO dao = new DoctorDAO();

        if ("edit".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            req.setAttribute("doctor", dao.getDoctorById(id));
            req.getRequestDispatcher("/WEB-INF/jsp/admin/doctorForm.jsp").forward(req, resp);
        } else if ("delete".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            dao.deleteDoctor(id);
            resp.sendRedirect(req.getContextPath() + "/admin/doctors?msg=deleted");
        } else if ("add".equals(action)) {
            req.getRequestDispatcher("/WEB-INF/jsp/admin/doctorForm.jsp").forward(req, resp);
        } else {
            req.setAttribute("doctors", dao.getAllDoctors());
            req.getRequestDispatcher("/WEB-INF/jsp/admin/doctors.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        if (!checkAdmin(req, resp)) return;

        Doctor d = new Doctor();
        String idStr = req.getParameter("id");
        d.setName(req.getParameter("name"));
        d.setSpecialization(req.getParameter("specialization"));
        d.setPhone(req.getParameter("phone"));
        d.setEmail(req.getParameter("email"));
        d.setExperienceYears(Integer.parseInt(req.getParameter("experienceYears")));
        d.setAvailable("on".equals(req.getParameter("available")) || "true".equals(req.getParameter("available")));

        DoctorDAO dao = new DoctorDAO();
        if (idStr != null && !idStr.isEmpty()) {
            d.setId(Integer.parseInt(idStr));
            dao.updateDoctor(d);
        } else {
            dao.addDoctor(d);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/doctors?msg=saved");
    }

    private boolean checkAdmin(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return false;
        }
        User user = (User) session.getAttribute("user");
        if (!"ADMIN".equals(user.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/dashboard");
            return false;
        }
        return true;
    }
}
