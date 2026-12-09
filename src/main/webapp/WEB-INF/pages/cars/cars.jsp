<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<t:pageTemplate pageTitle="Cars">
    <h1>Cars</h1>

    <c:if test="${freeParkingSpots == 0}">
        <div class="alert alert-warning mt-3" role="alert">
            The parking lot is full!
        </div>
    </c:if>

    <form method="POST" action="${pageContext.request.contextPath}/Cars">

        <c:if test="${pageContext.request.isUserInRole('WRITE_CARS')}">
            <div class="mb-3">

                <c:choose>

                    <c:when test="${freeParkingSpots > 0}">
                        <a href="${pageContext.request.contextPath}/AddCar"
                           class="btn btn-primary">
                            Add Car
                        </a>
                    </c:when>

                    <c:otherwise>
                        <button type="button" class="btn btn-primary" disabled>
                            Add Car
                        </button>
                    </c:otherwise>

                </c:choose>

                <button class="btn btn-danger" type="submit">
                    Delete Cars
                </button>
            </div>
        </c:if>

        <div class="container text-center">

            <c:forEach var="car" items="${cars}">

                <div class="row align-items-center py-2 border-bottom">

                    <div class="col">
                        <input type="checkbox" name="car_ids"
                               value="${car.id}" />
                    </div>

                    <div class="col">
                            ${car.licensePlate}
                    </div>

                    <div class="col">
                            ${car.parkingSpot}
                    </div>

                    <div class="col">
                            ${car.ownerName}
                    </div>

                    <div class="col">
                        <img src="${pageContext.request.contextPath}/CarPictures?id=${car.id}"
                             width="64"
                             class="rounded"
                             alt="Car picture"/>
                    </div>

                    <c:if test="${pageContext.request.isUserInRole('WRITE_CARS')}">

                        <div class="col">
                            <a class="btn btn-secondary"
                               href="${pageContext.request.contextPath}/AddCarPicture?id=${car.id}">
                                Add Picture
                            </a>
                        </div>

                        <div class="col">
                            <a class="btn btn-secondary"
                               href="${pageContext.request.contextPath}/EditCar?id=${car.id}">
                                Edit Car
                            </a>
                        </div>

                    </c:if>

                </div>

            </c:forEach>

        </div>

    </form>

    <h5 class="mt-4">
        Free parking spots: ${freeParkingSpots}
    </h5>

</t:pageTemplate>