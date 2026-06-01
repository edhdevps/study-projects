package com.algonquin.loggy.servlets;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.algonquin.loggy.beans.Log;
import com.algonquin.loggy.beans.TextLog;
import com.algonquin.loggy.dao.ApplicationDao;
import com.algonquin.loggy.services.ApplicationService;

/**
 * LogsServlet — MVC Controller
 *
 * MVC PATTERN CHANGE:
 * Previously, this servlet rendered HTML directly using printOut* methods.
 * Now it acts ONLY as a Controller:
 *   1. Receives the HTTP request.
 *   2. Reads/writes data via the Model (ApplicationService).
 *   3. Sets request attributes with the data the View needs.
 *   4. Forwards the request to the JSP View (logs.jsp).
 *
 * All HTML is now in logs.jsp — the servlet has zero HTML output.
 */
public class LogsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Model — data access layer.
    ApplicationService logs;

    public LogsServlet() {
        super();
        // Using the database implementation.
        // To switch to in-memory (no MySQL needed), replace with:
        // this.logs = new ApplicationInMemory();
        this.logs = new ApplicationDao();
    }

    /**
     * GET — show the form (empty or pre-filled for edit) and the list of logs.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Handle delete action before rendering.
        String action = request.getParameter("action");
        if ("delete".equals(action)) {
            delete(request);
        }

        // Determine if we are editing an existing log.
        String id      = request.getParameter("id");
        String title   = "";
        String content = "";

        if (id != null && !id.isEmpty()) {
            Log log = this.logs.readLog(id);
            if (log != null) {
                title   = log.getTitle();
                content = log.getContent();
            } else {
                id = "";
            }
        } else {
            id = "";
        }

        // Set data as request attributes — the View (JSP) will read these.
        request.setAttribute("id",      id);
        request.setAttribute("title",   title);
        request.setAttribute("content", content);
        request.setAttribute("logs",    this.logs.readLogs());

        // Forward to the View — logs.jsp takes over from here.
        request.getRequestDispatcher("/logs.jsp").forward(request, response);
    }

    /**
     * POST — create or update a log entry, then redirect to GET.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id      = request.getParameter("id");
        String title   = request.getParameter("title");
        String content = request.getParameter("content");

        Log log;
        if (id == null || id.isEmpty()) {
            // New entry.
            log = new TextLog(title, content);
        } else {
            // Update existing entry.
            log = this.logs.readLog(id);
            log.setTitle(title);
            log.setContent(content);
        }

        this.logs.createOrUpdateLog(log);

        // Redirect to GET to avoid form re-submission on browser refresh (PRG pattern).
        response.sendRedirect(request.getContextPath() + "/logs");
    }

    private void delete(HttpServletRequest request) {
        String id = request.getParameter("id");
        if (id != null && !id.equals("null") && !id.isEmpty()) {
            this.logs.deleteLog(id);
        }
    }
}
