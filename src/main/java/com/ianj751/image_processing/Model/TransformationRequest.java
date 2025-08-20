package com.ianj751.image_processing.Model;

import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;

record Resize(Integer width, Integer height) {
}

record Crop(Integer width, Integer height, Integer x, Integer y) {
}

record Filters(Boolean grayscale, Boolean sepia) {
}

record Transformation(Resize resize, Crop crop, Integer rotate, String format, Filters filters) {
}

@RequiredArgsConstructor
public class TransformationRequest {
    @NotNull(message = "transformations can not be null")
    public final Transformation transformations;

    public String toString() {
        return String.format(
                "{\n" +
                        "  \"transformations\": {\n" +
                        "    \"resize\": {\n" +
                        "      \"width\": %s,\n" +
                        "      \"height\": %s\n" +
                        "    },\n" +
                        "    \"crop\": {\n" +
                        "      \"width\": %s,\n" +
                        "      \"height\": %s,\n" +
                        "      \"x\": %s,\n" +
                        "      \"y\": %s\n" +
                        "    },\n" +
                        "    \"rotate\": %s,\n" +
                        "    \"format\": \"%s\",\n" +
                        "    \"filters\": {\n" +
                        "      \"grayscale\": %s,\n" +
                        "      \"sepia\": %s\n" +
                        "    }\n" +
                        "  }\n" +
                        "}",
                transformations.resize() != null ? transformations.resize().width() : null,
                transformations.resize() != null ? transformations.resize().height() : null,
                transformations.crop() != null ? transformations.crop().width() : null,
                transformations.crop() != null ? transformations.crop().height() : null,
                transformations.crop() != null ? transformations.crop().x() : null,
                transformations.crop() != null ? transformations.crop().y() : null,
                transformations.rotate(),
                transformations.format(),
                transformations.filters() != null ? transformations.filters().grayscale() : null,
                transformations.filters() != null ? transformations.filters().sepia() : null);
    }
}