package com.open.backend.baseline.support.security;

import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.core.annotation.AliasFor;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.PARAMETER)
@Retention(RetentionPolicy.RUNTIME)
@Parameter(hidden = true)
public @interface CurrentUser {

    @AliasFor(
            annotation = Parameter.class,
            attribute = "required"
    )
    boolean required() default true;

    String[] roles() default {};

}
