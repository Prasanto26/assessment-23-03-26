package com.hospital.servlet;

import com.hospital.dao.PatientDAO;
import com.hospital.model.Patient;
import com.hospital.model.User;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class PatientServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        if (!checkAdmin(req, resp)) return;

        String action = req.getParameter("action");
        PatientDAO dao = new PatientDAO();

        if ("edit".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            req.setAttribute("patient", dao.getPatientById(id));
            req.getRequestDispatcher("/WEB-INF/jsp/admin/patientForm.jsp").forward(req, resp);
        } else if ("delete".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            dao.deletePatient(id);
            resp.sendRedirect(req.getContextPath() + "/admin/patients?msg=deleted");
        } else if ("add".equals(action)) {
            req.getRequestDispatcher("/WEB-INF/jsp/admin/patientForm.jsp").forward(req, resp);
        } else {
            req.setAttribute("patients", dao.getAllPatients());
            req.getRequestDispatcher("/WEB-INF/jsp/admin/patients.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        if (!checkAdmin(req, resp)) return;

        Patient p = new Patient();
        String idStr = req.getParameter("id");
        p.setName(req.getParameter("name"));
        p.setAge(Integer.parseInt(req.getParameter("age")));
        p.setGender(req.getParameter("gender"));
        p.setPhone(req.getParameter("phone"));
        p.setEmail(req.getParameter("email"));
        p.setAddress(req.getParameter("address"));
        p.setBloodGroup(req.getParameter("bloodGroup"));

        PatientDAO dao = new PatientDAO();
        if (idStr != null && !idStr.isEmpty()) {
            p.setId(Integer.parseInt(idStr));
            dao.updatePatient(p);
        } else {
            dao.addPatient(p);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/patients?msg=saved");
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
