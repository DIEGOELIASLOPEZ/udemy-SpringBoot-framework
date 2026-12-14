package com.elias;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;

@Configuration
// @PropertySources({
// @PropertySource("classpath:values.properties"),
// @PropertySource("classpath:values2.properties")
// })

@PropertySource(value = "classpath:values.properties", encoding = "UTF-8")
public class ValuesConfig {

}
