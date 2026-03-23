package com.hospital.servlet;

import com.hospital.dao.*;
import com.hospital.model.Appointment;
import com.hospital.model.User;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class AppointmentServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        if (!checkAuth(req, resp)) return;

        String action = req.getParameter("action");
        AppointmentDAO dao = new AppointmentDAO();
        DoctorDAO doctorDAO = new DoctorDAO();
        PatientDAO patientDAO = new PatientDAO();

        if ("edit".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            req.setAttribute("appointment", dao.getAppointmentById(id));
            req.setAttribute("doctors", doctorDAO.getAllDoctors());
            req.setAttribute("patients", patientDAO.getAllPatients());
            req.getRequestDispatcher("/WEB-INF/jsp/receptionist/appointmentForm.jsp").forward(req, resp);
        } else if ("delete".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            dao.deleteAppointment(id);
            resp.sendRedirect(req.getContextPath() + "/receptionist/appointments?msg=deleted");
        } else if ("add".equals(action)) {
            req.setAttribute("doctors", doctorDAO.getAllDoctors());
            req.setAttribute("patients", patientDAO.getAllPatients());
            req.getRequestDispatcher("/WEB-INF/jsp/receptionist/appointmentForm.jsp").forward(req, resp);
        } else {
            req.setAttribute("appointments", dao.getAllAppointments());
            req.getRequestDispatcher("/WEB-INF/jsp/receptionist/appointments.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        if (!checkAuth(req, resp)) return;

        Appointment a = new Appointment();
        String idStr = req.getParameter("id");
        a.setPatientId(Integer.parseInt(req.getParameter("patientId")));
        a.setDoctorId(Integer.parseInt(req.getParameter("doctorId")));
        a.setAppointmentDate(req.getParameter("appointmentDate"));
        a.setAppointmentTime(req.getParameter("appointmentTime"));
        a.setStatus(req.getParameter("status"));
        a.setNotes(req.getParameter("notes"));

        AppointmentDAO dao = new AppointmentDAO();
        if (idStr != null && !idStr.isEmpty()) {
            a.setId(Integer.parseInt(idStr));
            dao.updateAppointment(a);
        } else {
            dao.addAppointment(a);
        }
        resp.sendRedirect(req.getContextPath() + "/receptionist/appointments?msg=saved");
    }

    private boolean checkAuth(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return false;
        }
        return true;
    }
}
