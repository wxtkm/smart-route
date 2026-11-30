
package io.github.wxtkm.smartroute.route.provider;

import io.github.wxtkm.smartroute.route.dto.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@Component
public class OpenRouteServiceProvider implements RoutingProvider {

    private final RestClient restClient;

    public OpenRouteServiceProvider(
            @Value("${ors.api-key}") String apiKey,
            @Value("${ors.base-url}") String baseUrl
    ) {
        var factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(5000);
        factory.setReadTimeout(15000);

        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .requestFactory(factory)
                .defaultHeader("Authorization", apiKey)
                .build();
    }

    @Override
    public RouteResponse calculateRoute(RouteRequest request) {

        var body = Map.of(
                "coordinates", List.of(
                        List.of(
                                request.start().longitude(),
                                request.start().latitude()
                        ),
                        List.of(
                                request.destination().longitude(),
                                request.destination().latitude()
                        )
                ),
                "instructions", false
        );

        try {
            OrsResponse response = restClient.post()
                    .uri("/directions/driving-car/geojson")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(body)
                    .retrieve()
                    .body(OrsResponse.class);

            if (response == null ||
                    response.features() == null ||
                    response.features().isEmpty()) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_GATEWAY,
                        "Routing provider returned no route"
                );
            }

            Feature feature = response.features().getFirst();

            if (feature.properties() == null ||
                    feature.properties().summary() == null ||
                    feature.geometry() == null ||
                    feature.geometry().coordinates() == null ||
                    feature.geometry().coordinates().isEmpty()) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_GATEWAY,
                        "Invalid routing provider response"
                );
            }

            Summary summary = feature.properties().summary();

            return new RouteResponse(
                    summary.distance() / 1000.0,
                    summary.duration() / 60.0,
                    feature.geometry(),
                    "OpenRouteService"
            );

        } catch (HttpClientErrorException e) {

            if (e.getStatusCode().value() == 429) {
                throw new ResponseStatusException(
                        HttpStatus.SERVICE_UNAVAILABLE,
                        "Routing API limit exceeded"
                );
            }

            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "Routing provider rejected the request"
            );

        } catch (RestClientException e) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "Routing provider is unavailable"
            );
        }
    }

    public record OrsResponse(List<Feature> features) {}

    public record Feature(
            RouteGeometry geometry,
            Properties properties
    ) {}

    public record Properties(Summary summary) {}

    public record Summary(
            double distance,
            double duration
    ) {}
}
