package io.github.wxtkm.smartroute.route.service;

import io.github.wxtkm.smartroute.route.dto.*;

public interface RouteService {

    RouteResponse calculateRoute(RouteRequest request);

}