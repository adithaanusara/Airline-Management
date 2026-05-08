package lk.ijse.cmjd112.AirTicketPoint.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestHeader;



@RestController
@RequestMapping("/api/v1/playground")
public class Playground {

    @PostMapping("/{path}")
    public void getPathVariable(@PathVariable String path) {
        System.out.println("Path is : " + path);
    }

    @PostMapping
    public void getQueryParam(@RequestParam String name , @RequestParam String age) {
        System.out.println("Name is : " + name);
        System.out.println("Age is : " + age);
    }

    @PostMapping("/headers")
      public void getHeaders(@RequestHeader("X-province") String province , @RequestHeader("X-mainCity") String mainCity) {
        System.out.println("Province is : " + province);
        System.out.println("Main City is : " + mainCity);
   
    }
}