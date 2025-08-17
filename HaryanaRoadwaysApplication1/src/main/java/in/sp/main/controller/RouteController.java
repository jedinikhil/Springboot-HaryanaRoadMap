package in.sp.main.controller;

import in.sp.main.model.Route;
import in.sp.main.service.RouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RouteController {

    @Autowired
    private RouteService routeService;

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @PostMapping("/findPath")
    public String findPath(@RequestParam String start,
                           @RequestParam String end,
                           @RequestParam String type,
                           Model model) {
        Route shortestRoute = routeService.findShortestRoute(start, end, type);

        if (shortestRoute == null) {
            model.addAttribute("message", "No route found!");
        } else {
            int result = type.equals("distance") ? shortestRoute.getDistance() :
                         type.equals("time") ? shortestRoute.getTime() :
                         shortestRoute.getCost();
            model.addAttribute("result", result);
            model.addAttribute("type", type);
        }
        
        return "result";
    }
}
