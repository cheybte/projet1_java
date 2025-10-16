<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>To-Do List</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        h1 { color: #333; }
        ul { list-style: none; padding: 0; }
        li { margin: 8px 0; }
        button { margin-left: 6px; }
        form { display: inline; }
    </style>
</head>
<body>
    <h1>📝 Ma To-Do List</h1>

    <form action="${pageContext.request.contextPath}/tasks/add" method="post">
        <input type="text" name="title" placeholder="Nouvelle tâche" required />
        <button type="submit">Ajouter</button>
    </form>

    <ul>
        <c:forEach var="t" items="${tasks}">
            <li>
                <form action="${pageContext.request.contextPath}/tasks/toggle" method="post">
                    <input type="hidden" name="id" value="${t.id}" />
                    <button type="submit">${t.done ? "✅" : "⬜"}</button>
                </form>

                <span style="text-decoration:${t.done ? 'line-through' : 'none'};">
                    ${t.title}
                </span>

                <form action="${pageContext.request.contextPath}/tasks/delete" method="post">
                    <input type="hidden" name="id" value="${t.id}" />
                    <button type="submit">❌</button>
                </form>
            </li>
        </c:forEach>
    </ul>
</body>
</html>
