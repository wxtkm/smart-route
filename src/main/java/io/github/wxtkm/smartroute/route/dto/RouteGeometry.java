package io.github.wxtkm.smartroute.route.dto;

import java.util.List;

public record RouteGeometry(
        String type,
        List<List<Double>> coordinates
) {}