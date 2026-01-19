package com.moaaowu.shopping;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.moaaowu.shopping.common.IdGenerator;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@AutoConfigureMockMvc
public abstract class ShoppingApplicationTestBase {
    @Autowired
    protected MockMvc mockMvc;
    @Autowired
    protected ObjectMapper objectMapper;
    @Autowired
    protected IdGenerator mockIdGenerator;

    @SneakyThrows
    protected <T> T parseResponse(ResultActions resultActions, Class<T> responseType) {
        String jsonResponse = resultActions.andReturn().getResponse().getContentAsString();
        return objectMapper.readValue(jsonResponse, responseType);
    }

    @SneakyThrows
    protected void then_status_should_be(ResultActions resultActions, HttpStatus httpStatus) {
        int actualStatus = resultActions.andReturn().getResponse().getStatus();
        assertThat(actualStatus).isEqualTo(httpStatus.value());
    }
}
