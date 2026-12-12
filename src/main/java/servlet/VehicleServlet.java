
package servlet;

import dao.VehicleDAO;
import dao.SearchDAO;
import model.Vehicle;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/vehicles")
public class VehicleServlet extends HttpServlet {

    private VehicleDAO vehicleDAO;
    private SearchDAO searchDAO;

    @Override
    public void init() {
        vehicleDAO = new VehicleDAO();
        searchDAO = new SearchDAO();
    }

    // DISPLAY AND SEARCH VEHICLES
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = request.getParameter("keyword");
        String vehicleType = request.getParameter("vehicleType");
        String maxPriceText = request.getParameter("maxPrice");
        String minEngineText = request.getParameter("minEngineCC");
        String maxEngineText = request.getParameter("maxEngineCC");

        try {

            Double maxPrice = (maxPriceText == null ||
                    maxPriceText.isBlank())
                    ? null : Double.parseDouble(maxPriceText);

            Integer minEngineCC = (minEngineText == null ||
                    minEngineText.isBlank())
                    ? null : Integer.parseInt(minEngineText);

            Integer maxEngineCC = (maxEngineText == null ||
                    maxEngineText.isBlank())
                    ? null : Integer.parseInt(maxEngineText);

            if ((maxPrice != null && maxPrice < 0) ||
                (minEngineCC != null && minEngineCC < 0) ||
                (maxEngineCC != null && maxEngineCC < 0) ||
                (minEngineCC != null && maxEngineCC != null
                        && minEngineCC > maxEngineCC)) {

                throw new IllegalArgumentException();
            }

            boolean searchRequested =
                    (keyword != null && !keyword.isBlank()) ||
                    (vehicleType != null &&
                            !vehicleType.isBlank() &&
                            !vehicleType.equalsIgnoreCase("All")) ||
                    maxPrice != null ||
                    minEngineCC != null ||
                    maxEngineCC != null;

            List<Vehicle> vehicles;

            if (searchRequested) {
                vehicles = searchDAO.searchVehicles(
                        keyword,
                        vehicleType,
                        maxPrice,
                        minEngineCC,
                        maxEngineCC
                );
            } else {
                vehicles = vehicleDAO.getAllVehicles();
            }

            request.setAttribute("vehicles", vehicles);

        } catch (IllegalArgumentException e) {

            request.getSession().setAttribute(
                    "message",
                    "Please enter valid search filter values."
            );

            request.setAttribute(
                    "vehicles",
                    vehicleDAO.getAllVehicles()
            );
        }

        request.getRequestDispatcher("/vehicles.jsp")
               .forward(request, response);
    }

    // ADD, UPDATE AND DELETE VEHICLES
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        try {

            if ("add".equals(action)) {

                String type = request.getParameter("vehicleType");
                String brand = request.getParameter("brand");
                String model = request.getParameter("model");

                double price = Double.parseDouble(
                        request.getParameter("price"));

                int engineCC = Integer.parseInt(
                        request.getParameter("engineCC"));

                int stock = Integer.parseInt(
                        request.getParameter("stockQuantity"));

                if (!"Car".equals(type) &&
                    !"Bike".equals(type) &&
                    !"Truck".equals(type)) {
                    throw new IllegalArgumentException();
                }

                if (brand == null || brand.isBlank() ||
                    model == null || model.isBlank() ||
                    price <= 0 || engineCC < 0 || stock < 0) {

                    throw new IllegalArgumentException();
                }

                Vehicle vehicle = new Vehicle(
                        0, brand, model, price, engineCC, stock);

                boolean success = vehicleDAO.addVehicle(vehicle, type);

                request.getSession().setAttribute(
                        "message",
                        success ? "Vehicle added successfully!"
                                : "Could not add vehicle."
                );

            } else if ("update".equals(action)) {

                int id = Integer.parseInt(
                        request.getParameter("vehicleId"));

                double price = Double.parseDouble(
                        request.getParameter("price"));

                int stock = Integer.parseInt(
                        request.getParameter("stockQuantity"));

                if (id <= 0 || price <= 0 || stock < 0) {
                    throw new IllegalArgumentException();
                }

                boolean success =
                        vehicleDAO.updateVehicle(id, price, stock);

                request.getSession().setAttribute(
                        "message",
                        success ? "Vehicle updated successfully!"
                                : "Vehicle update failed."
                );

            } else if ("delete".equals(action)) {

                int id = Integer.parseInt(
                        request.getParameter("vehicleId"));

                if (id <= 0) {
                    throw new IllegalArgumentException();
                }

                boolean success = vehicleDAO.deleteVehicle(id);

                request.getSession().setAttribute(
                        "message",
                        success ? "Vehicle deleted successfully!"
                                : "Vehicle deletion failed."
                );

            } else {
                throw new IllegalArgumentException();
            }

        } catch (IllegalArgumentException e) {

            request.getSession().setAttribute(
                    "message",
                    "Please enter valid vehicle details."
            );
        }

        response.sendRedirect(
                request.getContextPath() + "/vehicles");
    }
}
