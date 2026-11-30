package io.github.wxtkm.smartroute.route.service;

import io.github.wxtkm.smartroute.route.dto.*;
import io.github.wxtkm.smartroute.route.provider.RoutingProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RouteServiceImpl implements RouteService {

    private final RoutingProvider routingProvider;

    @Override
    public RouteResponse calculateRoute(RouteRequest request) {
        return routingProvider.calculateRoute(request);
    }
}