package com.product.encrypt;

import com.product.util.CryptoUtil;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.RequestBodyAdviceAdapter;
import tools.jackson.databind.ObjectMapper;

import java.lang.reflect.Type;

@ControllerAdvice
public class DecryptRequestAdvice extends RequestBodyAdviceAdapter {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public boolean supports(MethodParameter methodParameter, Type targetType,
                            Class<? extends HttpMessageConverter<?>> converterType) {

        return methodParameter.getContainingClass()
                .isAnnotationPresent(DecryptRequest.class);
    }

    @Override
    public Object afterBodyRead(Object body, HttpInputMessage inputMessage,
                               MethodParameter parameter, Type targetType,
                               Class<? extends HttpMessageConverter<?>> converterType) {

        try {
            String encrypted = body.toString();
            String decryptedJson = CryptoUtil.decrypt(encrypted);

            return objectMapper.readValue(
                    decryptedJson,
                    objectMapper.constructType(targetType)
            );

        } catch (Exception e) {
            throw new RuntimeException("Request decryption failed", e);
        }
    }
}