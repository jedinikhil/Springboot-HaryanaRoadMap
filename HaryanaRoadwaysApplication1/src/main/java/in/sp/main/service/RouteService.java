package in.sp.main.service;

import in.sp.main.dao.RouteRepository;
import in.sp.main.model.Route;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RouteService {

    @Autowired
    private RouteRepository routeRepository;

    public Route findShortestRoute(String startCity, String endCity, String criteria) {
        List<Route> allRoutes = routeRepository.findAll();

        // Create a graph (city -> list of routes)
        Map<String, List<Route>> graph = new HashMap<>();
//        for (Route route : allRoutes) {
//            graph.computeIfAbsent(route.getStartCity(), k -> new ArrayList<>()).add(route);
//        }
        for (Route route : allRoutes) {
            String start = route.getStartCity();
            if (!graph.containsKey(start)) {
                graph.put(start, new ArrayList<>());
            }
            graph.get(start).add(route);
        }

        // Priority queue for shortest path search
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.weight));
        pq.add(new Node(startCity, 0));

        // Store minimum weights to reach each city
        Map<String, Integer> minWeights = new HashMap<>();
        minWeights.put(startCity, 0);

        while (!pq.isEmpty()) {
            Node current = pq.poll();

            // If we reached destination, no need to continue
            if (current.city.equals(endCity)) break;

            if (!graph.containsKey(current.city)) continue;

            for (Route neighbor : graph.get(current.city)) {
                int weight = getWeightByCriteria(neighbor, criteria);
                int newWeight = current.weight + weight;

                if (!minWeights.containsKey(neighbor.getEndCity()) || newWeight < minWeights.get(neighbor.getEndCity())) {
                    minWeights.put(neighbor.getEndCity(), newWeight);
                    pq.add(new Node(neighbor.getEndCity(), newWeight));
                }
            }
        }

        // If no path found
        if (!minWeights.containsKey(endCity)) {
            return null;
        }

        // Return result
        int totalWeight = minWeights.get(endCity);
        return new Route(startCity, endCity,
                criteria.equals("distance") ? totalWeight : 0,
                criteria.equals("time") ? totalWeight : 0,
                criteria.equals("cost") ? totalWeight : 0);
    }

    // Helper method to get weight based on selected criteria
    private int getWeightByCriteria(Route route, String criteria) {
        switch (criteria) {
            case "distance": return route.getDistance();
            case "time": return route.getTime();
            case "cost": return route.getCost();
            default: return Integer.MAX_VALUE;
        }
    }

    // Simple Node class for priority queue
    private static class Node {
        String city;
        int weight;

        Node(String city, int weight) {
            this.city = city;
            this.weight = weight;
        }
    }
}
