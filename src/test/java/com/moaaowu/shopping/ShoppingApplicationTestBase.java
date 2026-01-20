package com.moaaowu.shopping;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.moaaowu.shopping.common.ApiResponse;
import com.moaaowu.shopping.common.domain.idgenerator.IdGenerator;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@AutoConfigureMockMvc
@Transactional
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
        JavaType type = objectMapper.getTypeFactory().constructParametricType(ApiResponse.class, responseType);
        ApiResponse<T> result = objectMapper.readValue(jsonResponse, type);
        return result.getData();
    }

    @SneakyThrows
    protected void then_status_should_be(ResultActions resultActions, HttpStatus httpStatus) {
        int actualStatus = resultActions.andReturn().getResponse().getStatus();
        assertThat(actualStatus).isEqualTo(httpStatus.value());
    }
}
