package dev.godxritik.servlet;

import dev.godxritik.model.User;
import dev.godxritik.service.UserService;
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
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

         Integer id = Integer.parseInt(request.getParameter("id"));
         String name = request.getParameter("name");
         String email = request.getParameter("email");
         String mobile = request.getParameter("mobile");

         if(name == null || email == null || mobile == null){
                response.setStatus(400);
                response.setContentType("application/json");
                response.getWriter().write("{\n" +
                        "\t\"message\" : \"Some fields are missing\"\n" +
                        "}\n");
         }

         User user  = new User(id, name, email, mobile);

         User createdUser = userService.createUser(user);
        response.setContentType("application/json");
        response.getWriter().write("{\n" +
                "\t\"message\" : \"User Added Successfully\"\n" +
                "}\n");
    }

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

        String idParam = request.getParameter("id");

        if(idParam == null){
            List<User> users = userService.getAllUsers();
            //return the list
        }

        Integer id = Integer.parseInt(request.getParameter("id"));
        User user = userService.getUserById(id);
        if(user == null){
            response.setStatus(404);
            response.setContentType("application/json");
        }
//        return user
        response.setStatus(200);
        response.setContentType("application/json");
        response.getWriter().write("{\n" +
                "    \"id\" : " + user.getId() + "," +
                "    \"name\" : " +  user.getName() + ",\n" +
                "    \"email\" : " + user.getEmail() + ",\n" +
                "    \"mobile\" : " + user.getMobile() + "\n" +
                "}");
    }

    @Override
    public void doPut(HttpServletRequest request, HttpServletResponse response){

    }

    @Override
    public void doDelete(HttpServletRequest request, HttpServletResponse response){

    }


}
