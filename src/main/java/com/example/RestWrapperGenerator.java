package com.example;

import dev.pumpo5.robot.Marvin;
import dev.sixpack.api.data.Visibility;
import dev.sixpack.generator.Generator;
import dev.sixpack.generator.annotation.InputField;
import dev.sixpack.generator.annotation.ItemMetadata;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

@ItemMetadata(
        name = RestWrapperGenerator.NAME,
        description = "OAuth2 client-credentials sample",
        maintainer = "Sixpack Samples Team",
        reportIssueUrl = "https://www.sixpack.dev/supplier",
        reportIssueEmail = "support@sixpack.dev",
        alertEmails = {"support@sixpack.dev"},
        visibility = Visibility.VISIBLE
)
public class RestWrapperGenerator extends Generator {

    public static final String NAME = "Rest Wrapper";

    public record Input(
            @InputField(description = "Sent as the name query parameter", required = true)
            String name
    ) {
    }

    public record Output(String responseBody) {

    }

    public Output generate(Input input) throws IOException {
        var http = Marvin.bootstrapHttpApplication(DefaultHttpApplication.class, null);
        http.startSession();
        var response = http
                .prepareRestRequest(http.getConfig().get("api.url"), "GET")
                .withBearerAuthResolved(
                        http.getConfig().get("token.url"),
                        http.getConfig().get("client.id"),
                        http.getConfig().get("client.secret"),
                        "default")
                .sendAndGetResponse();
        http.closeSession();
        return new Output(response.payload);
    }
}
