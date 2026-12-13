package com.tableflow.tableflow_api.ping;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.Instant;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.jayway.jsonpath.JsonPath;

// Loads only the web layer (PingController + MVC config), not the whole app.
@WebMvcTest(PingController.class)
class PingControllerTest {

    private final MockMvc mockMvc;

    // Constructor injection, per CLAUDE.md. JUnit needs @Autowired on a test constructor
    // to know Spring should supply the arguments.
    @Autowired
    PingControllerTest(MockMvc mockMvc) {
        this.mockMvc = mockMvc;
    }

    @Test
    void pingReturnsOkStatusServiceNameAndTimestamp() throws Exception {
        Instant before = Instant.now();

        MvcResult result = mockMvc.perform(get("/api/v1/ping"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.status").value("ok"))
                .andExpect(jsonPath("$.service").value("tableflow-api"))
                .andReturn();

        Instant after = Instant.now();

        // Instant.parse throws if the value is not ISO-8601, so this also checks the format.
        String timestamp = JsonPath.read(result.getResponse().getContentAsString(), "$.timestamp");
        Instant parsed = Instant.parse(timestamp);
        assertThat(parsed).isBetween(before, after);
    }
}
