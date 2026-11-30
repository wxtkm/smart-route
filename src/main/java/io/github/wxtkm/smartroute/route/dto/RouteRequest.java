package io.github.wxtkm.smartroute.route.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record RouteRequest(

        @Valid
        @NotNull
        Coordinates start,

        @Valid
        @NotNull
        Coordinates destination

) {}