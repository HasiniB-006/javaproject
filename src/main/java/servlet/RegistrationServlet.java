
package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import service.RegistrationService;


@WebServlet("/calculateRegistration")
public class RegistrationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String vehicleName = request.getParameter("vehicleName");
        double price = Double.parseDouble(request.getParameter("price"));

        if (price <= 0) {
    response.sendError(HttpServletResponse.SC_BAD_REQUEST,
            "Vehicle price must be greater than zero.");
    return;
}
        String region = request.getParameter("region");

        double rate = 0;

        switch (region) {
            case "Karnataka":
                rate = 15;
                break;
            case "Tamil Nadu":
                rate = 10;
                break;
            case "Maharashtra":
                rate = 12;
                break;
            case "Delhi":
                rate = 8;
                break;
            default:
                throw new ServletException("Invalid region selected");
        }

        RegistrationService service = new RegistrationService();

        double registrationCharge =
                service.calculateRegistrationCharge(price, rate);

        double finalCost =
                service.calculateFinalCost(price, rate);
       

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>AUTOZEN | Cost Estimate</title>");

        out.println("<style>");
        out.println("*{box-sizing:border-box;font-family:'Segoe UI',sans-serif;}");
        out.println("body{margin:0;min-height:100vh;display:flex;justify-content:center;align-items:center;padding:25px;background:radial-gradient(circle at 15% 15%,rgba(0,229,255,.13),transparent 35%),radial-gradient(circle at 85% 85%,rgba(155,89,255,.15),transparent 35%),#08090e;color:#f5f7ff;}");
        out.println(".card{width:100%;max-width:550px;padding:38px;background:#121520;border:1px solid rgba(0,229,255,.3);border-radius:20px;box-shadow:0 0 40px rgba(0,229,255,.08);}");
        out.println(".brand{color:#00e5ff;font-size:15px;font-weight:800;letter-spacing:4px;margin-bottom:25px;}");
        out.println("h1{font-size:28px;margin:0 0 10px;}");
        out.println(".sub{color:#9ba5b8;font-size:14px;margin-bottom:28px;}");
        out.println(".row{display:flex;justify-content:space-between;gap:15px;padding:17px 0;border-bottom:1px solid #30394b;color:#b9c3d5;font-size:14px;}");
        out.println(".value{color:#fff;text-align:right;font-weight:600;}");
        out.println(".total{margin-top:25px;padding:22px;border-radius:13px;background:linear-gradient(110deg,rgba(0,229,255,.12),rgba(155,89,255,.15));border:1px solid rgba(0,229,255,.3);}");
        out.println(".total p{color:#aebbd0;margin:0 0 10px;font-size:14px;}");
        out.println(".amount{font-size:30px;font-weight:800;color:#00e5ff;}");
        out.println("a{display:block;text-align:center;margin-top:25px;padding:14px;border-radius:9px;background:linear-gradient(100deg,#00d9f5,#8c5bff);color:#08090e;text-decoration:none;font-weight:800;}");
        out.println("a:hover{box-shadow:0 0 22px rgba(0,229,255,.25);}");
        out.println(".note{text-align:center;color:#737f94;font-size:12px;margin-top:22px;}");
        out.println("</style></head><body>");

        out.println("<div class='card'>");
        out.println("<div class='brand'>AUTOZEN.</div>");
        out.println("<h1>Your Cost Estimate</h1>");
        out.println("<p class='sub'>Here is the estimated registration breakdown for your vehicle.</p>");

        out.println("<div class='row'><span>Vehicle Name</span><span class='value'>" + vehicleName + "</span></div>");
        out.println("<div class='row'><span>Vehicle Price</span><span class='value'>₹ " + String.format("%.2f", price) + "</span></div>");
        out.println("<div class='row'><span>Registration Region</span><span class='value'>" + region + "</span></div>");
        out.println("<div class='row'><span>Registration Rate</span><span class='value'>" + rate + "%</span></div>");
        out.println("<div class='row'><span>Registration Charge</span><span class='value'>₹ " + String.format("%.2f", registrationCharge) + "</span></div>");

        out.println("<div class='total'>");
        out.println("<p>FINAL ESTIMATED VEHICLE COST</p>");
        out.println("<div class='amount'>₹ " + String.format("%.2f", finalCost) + "</div>");
        out.println("</div>");

        out.println("<a href='registration.jsp'>Calculate Another Vehicle →</a>");
        out.println("<a href='index.jsp' style='background:transparent;color:#00e5ff;border:1px solid #00e5ff;margin-top:12px;'>Back to Home</a>");

        out.println("<div class='note'>AUTOZEN · Smarter Vehicle Cost Estimation</div>");
        out.println("</div></body></html>");
    }
}
