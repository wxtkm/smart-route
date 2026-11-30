package io.github.wxtkm.smartroute.route.dto;

public record RouteResponse(
        double distanceKm,
        double durationMinutes,
        RouteGeometry geometry,
        String provider
) {}