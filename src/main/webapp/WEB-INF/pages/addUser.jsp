<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="u" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplate pageTitle="Add Users">
    <h1>
        Users
    </h1>

    <form class="needs-validation" novalidate method="POST"
          action="${pageContext.request.contextPath}/AddUser">

        <div class="row">

            <div class="col-md-6 mb-3">
                <label for="username">Username</label>
                <input type="text" class="form-control"
                       id="username" name="username"
                       placeholder="" value="" required>

                <div class="invalid-feedback">
                    Username is required.
                </div>
            </div>

            <div class="col-md-6 mb-3">
                <label for="email">Email</label>
                <input type="text" class="form-control"
                       id="email" name="email"
                       placeholder="" value="" required>

                <div class="invalid-feedback">
                    Email is required.
                </div>
            </div>

            <div class="col-md-6 mb-3">
                <label for="password">Password</label>
                <input type="text" class="form-control"
                       id="password" name="password"
                       placeholder="" value="" required>

                <div class="invalid-feedback">
                    Password is required.
                </div>
            </div>

            <div class="col-md-5 mb-3">
                <label for="user_groups">Groups</label>
                <select class="form-select" id="user_groups"
                        name="user_groups" multiple>
                    <u:forEach var="user_group" items="${userGroups}" varStatus="status">
                        <option value="${user_group}">
                                ${user_group}
                        </option>
                    </u:forEach>
                </select>
            </div>

        </div>

        <hr class="my-4">

        <button class="btn btn-primary btn-lg btn-block" type="submit">
            Save
        </button>

    </form>

</t:pageTemplate>