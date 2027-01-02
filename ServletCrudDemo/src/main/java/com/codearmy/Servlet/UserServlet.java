package com.codearmy.Servlet;

import com.codearmy.model.User;
import com.codearmy.service.UserService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/users")
public class UserServlet extends HttpServlet {

    private UserService userService = new UserService();


    @Override
    public void doPost(HttpServletRequest request,
                       HttpServletResponse response) throws IOException {
        String idParam = request.getParameter("id"); // CHANGED: read as String first to avoid crash if null
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String mobile = request.getParameter("mobile");

        if (idParam == null || name == null || email == null || mobile == null) { // CHANGED: check idParam instead of id
            // return 400
            response.setStatus(400);
            response.setContentType("application/json");
            response.getWriter().write("{\n" +
                    "    \"Message\" : \"Fields are missing\"\n" +
                    "}");
            return; // CHANGED: added return so it stops here
        }

        Integer id = Integer.parseInt(idParam); // CHANGED: moved parseInt safely below the null check
        User user = new User(id, name, email, mobile);

        User createdUser = userService.createUser(user);

        // return json user
        response.setStatus(201);
        response.setContentType("application/json");
        response.getWriter().write("{\n" +
                "    \"message\" : \"created\"\n" +
                "}");

    }

    @Override
    public void doGet(HttpServletRequest request,
                      HttpServletResponse response) throws IOException {
        String idParam = request.getParameter("id");

        if (idParam == null) {
            // get all
            List<User> users = userService.getAllUsers();
            response.setStatus(200); // CHANGED: 201 -> 200
            response.setContentType("application/json");
            response.getWriter().write(usersToJson(users));
            return; // CHANGED: added return so it doesn't run parseInt(null) below
        }

        Integer id = Integer.parseInt(idParam);

        User userResp = userService.getUserById(id);

        if (userResp == null) {
            // status = 404
            response.setStatus(404);
            response.setContentType("application/json");
            response.getWriter().write("{\n" +
                    "    \"Message\" : \"user not found\"\n" +
                    "}");
            return; // CHANGED: added return so it doesn't crash on userResp below
        }

        // return user(200);
        response.setStatus(200); // CHANGED: 201 -> 200
        response.setContentType("application/json");
        response.getWriter().write(userTOJson(userResp));

    }


    // by your own
    @Override
    public void doPut(HttpServletRequest request,
                      HttpServletResponse response) {

    }

    //by your own
    @Override
    public void doDelete(HttpServletRequest httpServletRequest,
                         HttpServletResponse httpServletResponse) {

    }


    private String userTOJson(User userResp) {
        return "{\n" +
                "    \"id\" : " + userResp.getId() + ",\n" +
                "    \"name\" : \"" + userResp.getName() + "\",\n" +
                "    \"email\" : \"" + userResp.getEmail() + "\",\n" +
                "    \"mobile\" : \"" + userResp.getMobile() + "\"\n" +   
                "}";
    }


    private String usersToJson(List<User> users) {
        StringBuilder sb = new StringBuilder();
        sb.append("["); // CHANGED: { -> [ for JSON array

        for (int i = 0; i < users.size(); i++) {
            sb.append(userTOJson(users.get(i)));

            if (i != users.size() - 1) {
                sb.append(",");
            }
        }
        sb.append("]"); // CHANGED: } -> ] for JSON array
        return sb.toString();
    }

}
