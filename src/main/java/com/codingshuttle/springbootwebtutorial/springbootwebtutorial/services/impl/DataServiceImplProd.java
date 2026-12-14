package com.codingshuttle.springbootwebtutorial.springbootwebtutorial.services.impl;

import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.services.DataService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("prod")
public class DataServiceImplProd implements DataService {

    @Override
    public String getData() {
        return "Prod Data";
    }
}
