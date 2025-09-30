package com.telusko;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Primary
@Scope("prototype")
public class Desktop implements Computer {
     @Override
    public void compile(){
         System.out.println("Compiling using the Desktop");
     }

}
