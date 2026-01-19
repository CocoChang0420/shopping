package com.moaaowu.shopping.order.adpater;

import com.moaaowu.shopping.ShoppingApplicationTestBase;
import com.moaaowu.shopping.product.Product;
import com.moaaowu.shopping.product.adapter.ProductRepository;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.ResultActions;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

class EstimateOrderControllerTest extends ShoppingApplicationTestBase {

    @Autowired
    private ProductRepository productRepository;

    @Test
    @SneakyThrows
    void ok() {
        Product product = Product.create(1L, "Apple", 10_00L);
        productRepository.save(product);

        EstimateOrderController.Item item = new EstimateOrderController.Item(1L, 10);
        EstimateOrderController.Request request = new EstimateOrderController.Request(List.of(item));

        EstimateOrderController.Response response = when_execute(request);

        EstimateOrderController.Response expected = new EstimateOrderController.Response(100);
        assertThat(response).isEqualTo(expected);
    }


    @SneakyThrows
    private EstimateOrderController.Response when_execute(EstimateOrderController.Request request) {
        ResultActions resultActions = mockMvc.perform(
                post("/orders/estimate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request))
        );

        return parseResponse(resultActions, EstimateOrderController.Response.class);
    }

}