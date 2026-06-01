<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.Map, java.util.UUID, com.algonquin.loggy.beans.Log" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Loggy — Your Daily Journal</title>
    <style>
        /* ── Reset & Base ───────────────────────────────────────── */
        *, *::before, *::after { box-sizing: border-box; margin: 0; padding: 0; }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: #f0f2f5;
            color: #333;
            min-height: 100vh;
        }

        /* ── Header / Form Section ──────────────────────────────── */
        header {
            background: linear-gradient(135deg, #1a1a2e 0%, #16213e 50%, #0f3460 100%);
            padding: 2rem 1rem;
            text-align: center;
            box-shadow: 0 4px 12px rgba(0,0,0,0.3);
        }

        header h1 {
            color: #e94560;
            font-size: 2.2rem;
            letter-spacing: 2px;
            margin-bottom: 0.3rem;
        }

        header p.subtitle {
            color: #a0aec0;
            font-size: 0.9rem;
            margin-bottom: 1.5rem;
        }

        /* ── Form ───────────────────────────────────────────────── */
        form {
            background: rgba(255,255,255,0.05);
            border: 1px solid rgba(233,69,96,0.3);
            border-radius: 12px;
            padding: 1.5rem 2rem;
            max-width: 600px;
            margin: 0 auto;
            display: flex;
            flex-direction: column;
            gap: 0.8rem;
        }

        form label {
            color: #e2e8f0;
            font-size: 0.85rem;
            font-weight: 600;
            text-transform: uppercase;
            letter-spacing: 1px;
        }

        form input[type="text"] {
            width: 100%;
            padding: 0.6rem 0.9rem;
            border: 1px solid rgba(255,255,255,0.2);
            border-radius: 8px;
            background: rgba(255,255,255,0.1);
            color: #fff;
            font-size: 0.95rem;
            outline: none;
            transition: border-color 0.2s;
        }

        form input[type="text"]:focus {
            border-color: #e94560;
        }

        .form-actions {
            display: flex;
            gap: 0.8rem;
            margin-top: 0.4rem;
        }

        .btn {
            padding: 0.55rem 1.4rem;
            border: none;
            border-radius: 8px;
            font-size: 0.9rem;
            font-weight: 600;
            cursor: pointer;
            transition: all 0.2s;
        }

        .btn-primary {
            background: #e94560;
            color: white;
        }

        .btn-primary:hover { background: #c73652; transform: translateY(-1px); }

        .btn-secondary {
            background: rgba(255,255,255,0.1);
            color: #e2e8f0;
            border: 1px solid rgba(255,255,255,0.2);
        }

        .btn-secondary:hover { background: rgba(255,255,255,0.2); }

        /* ── Main Content ───────────────────────────────────────── */
        main {
            max-width: 900px;
            margin: 2rem auto;
            padding: 0 1rem;
        }

        main h2 {
            color: #1a1a2e;
            font-size: 1.2rem;
            margin-bottom: 1rem;
            padding-bottom: 0.5rem;
            border-bottom: 2px solid #e94560;
        }

        /* ── Table ──────────────────────────────────────────────── */
        .logs-table {
            width: 100%;
            border-collapse: collapse;
            background: #fff;
            border-radius: 12px;
            overflow: hidden;
            box-shadow: 0 2px 12px rgba(0,0,0,0.08);
        }

        .logs-table thead {
            background: #1a1a2e;
            color: #e2e8f0;
        }

        .logs-table thead th {
            padding: 0.9rem 1rem;
            text-align: left;
            font-size: 0.85rem;
            text-transform: uppercase;
            letter-spacing: 1px;
        }

        .logs-table tbody tr {
            border-bottom: 1px solid #f0f2f5;
            transition: background 0.15s;
        }

        .logs-table tbody tr:hover { background: #f7f8fc; }

        .logs-table tbody tr:last-child { border-bottom: none; }

        .logs-table td {
            padding: 0.85rem 1rem;
            font-size: 0.92rem;
            color: #4a5568;
            vertical-align: middle;
        }

        .log-id {
            font-family: monospace;
            font-size: 0.8rem;
            color: #a0aec0;
        }

        .log-title { font-weight: 600; color: #2d3748; }

        /* ── Action Links ───────────────────────────────────────── */
        .actions { display: flex; gap: 0.5rem; }

        .action-link {
            padding: 0.3rem 0.8rem;
            border-radius: 6px;
            font-size: 0.8rem;
            font-weight: 600;
            text-decoration: none;
            transition: all 0.15s;
        }

        .action-edit {
            background: #ebf8ff;
            color: #2b6cb0;
            border: 1px solid #bee3f8;
        }

        .action-edit:hover { background: #bee3f8; }

        .action-delete {
            background: #fff5f5;
            color: #c53030;
            border: 1px solid #fed7d7;
        }

        .action-delete:hover { background: #fed7d7; }

        /* ── Empty State ─────────────────────────────────────────── */
        .empty-state {
            text-align: center;
            padding: 3rem;
            color: #a0aec0;
        }

        .empty-state p { font-size: 1rem; }
    </style>
</head>
<body>

<%-- Retrieve attributes set by the Controller (LogsServlet) --%>
<%
    String id      = (String) request.getAttribute("id");
    String title   = (String) request.getAttribute("title");
    String content = (String) request.getAttribute("content");
    @SuppressWarnings("unchecked")
    Map<UUID, Log> logs = (Map<UUID, Log>) request.getAttribute("logs");
%>

<!-- ── HEADER / FORM (View) ────────────────────────────────────── -->
<header>
    <h1>📓 Loggy</h1>
    <p class="subtitle">Your personal daily journal</p>

    <form action="<%= request.getContextPath() %>/logs" method="post">
        <input type="hidden" name="id" value="<%= id %>">

        <label for="title">Title <span style="color:#a0aec0;font-weight:400">(max 60 chars)</span></label>
        <input type="text" id="title" name="title" maxlength="60"
               value="<%= title %>" placeholder="What happened today?" required>

        <label for="content">Description <span style="color:#a0aec0;font-weight:400">(max 120 chars)</span></label>
        <input type="text" id="content" name="content" maxlength="120"
               value="<%= content %>" placeholder="Tell us more..." required>

        <div class="form-actions">
            <input type="submit" class="btn btn-primary"
                   value="<%= (id == null || id.isEmpty()) ? "Add Log" : "Update Log" %>">
            <input type="button" class="btn btn-secondary" value="Cancel"
                   onclick="window.location='<%= request.getContextPath() %>/logs'">
        </div>
    </form>
</header>

<!-- ── MAIN CONTENT / LOG LIST (View) ──────────────────────────── -->
<main>
    <h2>Recent Logs (<%= logs != null ? logs.size() : 0 %> entries)</h2>

    <% if (logs == null || logs.isEmpty()) { %>
        <div class="empty-state">
            <p>No logs yet. Add your first entry above! ✨</p>
        </div>
    <% } else { %>
        <table class="logs-table">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Title</th>
                    <th>Description</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <% for (Map.Entry<UUID, Log> entry : logs.entrySet()) {
                    Log log = entry.getValue(); %>
                <tr>
                    <td class="log-id"><%= log.getId().toString().substring(0, 8) %>...</td>
                    <td class="log-title"><%= log.getTitle() %></td>
                    <td><%= log.getContent() %></td>
                    <td>
                        <div class="actions">
                            <a class="action-link action-edit"
                               href="<%= request.getContextPath() %>/logs?id=<%= log.getId() %>">Edit</a>
                            <a class="action-link action-delete"
                               href="<%= request.getContextPath() %>/logs?id=<%= log.getId() %>&action=delete"
                               onclick="return confirm('Delete this log?')">Delete</a>
                        </div>
                    </td>
                </tr>
                <% } %>
            </tbody>
        </table>
    <% } %>
</main>

</body>
</html>
