package io.github.wxtkm.smartroute.route.provider;

import io.github.wxtkm.smartroute.route.dto.*;

public interface RoutingProvider {

    RouteResponse calculateRoute(RouteRequest request);

}