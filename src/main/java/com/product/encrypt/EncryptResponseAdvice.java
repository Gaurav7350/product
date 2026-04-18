package com.product.encrypt;

import com.product.util.CryptoUtil;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;
import tools.jackson.databind.ObjectMapper;

@ControllerAdvice
public class EncryptResponseAdvice implements ResponseBodyAdvice<Object> {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public boolean supports(MethodParameter returnType,
                            Class<? extends HttpMessageConverter<?>> converterType) {

        return returnType.getContainingClass()
                .isAnnotationPresent(EncryptResponse.class);
    }

    @Override
    public Object beforeBodyWrite(Object body, MethodParameter returnType,
                                 MediaType contentType,
                                 Class<? extends HttpMessageConverter<?>> converterType,
                                 ServerHttpRequest request,
                                 ServerHttpResponse response) {

        try {
            String json = objectMapper.writeValueAsString(body);
            return CryptoUtil.encrypt(json);
        } catch (Exception e) {
            throw new RuntimeException("Response encryption failed", e);
        }
    }
}