package com.inspirecamp7.myspringboot4labproject.runner;

import com.inspirecamp7.myspringboot4labproject.properties.MyPropProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class MyPropRunner implements ApplicationRunner {
    @Value("${myprop.username}")
    String myPropName;

    @Value("${myprop.port}")
    int myPropPort;

    @Autowired
    MyPropProperties properties;

    Logger logger = LoggerFactory.getLogger(MyPropRunner.class);

    @Override
    public void run(ApplicationArguments arg) throws Exception {
        logger.info("환경변수(info) myprop.name = {}", myPropName);
        logger.info("환경변수(info) myprop.port = {}", myPropPort);

        logger.debug("환경변수(debug) myprop.fullname = {}", properties.getFullName());
        logger.debug("환경변수(debug) myprop.port = {}", properties.getPort());





    }

}
