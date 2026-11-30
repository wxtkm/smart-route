package io.github.wxtkm.smartroute.route.dto;

import jakarta.validation.constraints.*;

public record Coordinates(

        @NotNull
        @DecimalMin("-90.0")
        @DecimalMax("90.0")
        Double latitude,

        @NotNull
        @DecimalMin("-180.0")
        @DecimalMax("180.0")
        Double longitude

) {}