package com.tableflow.tableflow_api.ping;

import java.time.Instant;

/**
 * Response body for GET /api/v1/ping.
 * Jackson serializes the Instant as an ISO-8601 string, e.g. "2026-12-12T10:15:30.123Z".
 */
public record PingResponse(String status, String service, Instant timestamp) {
}
