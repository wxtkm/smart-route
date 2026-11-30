package io.github.wxtkm.smartroute.route.controller;

import io.github.wxtkm.smartroute.route.dto.*;
import io.github.wxtkm.smartroute.route.service.RouteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/routes")
@RequiredArgsConstructor
public class RouteController {

    private final RouteService routeService;

    @PostMapping("/calculate")
    public ResponseEntity<RouteResponse> calculateRoute(
            @Valid @RequestBody RouteRequest request
    ) {
        return ResponseEntity.ok(
                routeService.calculateRoute(request)
        );
    }
}