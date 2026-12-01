package io.casehub.iot.testing;

import com.fasterxml.jackson.databind.JsonNode;

public record DeviceTypeContext(JsonNode node, DeviceFixtureDefaults defaults) {
}
