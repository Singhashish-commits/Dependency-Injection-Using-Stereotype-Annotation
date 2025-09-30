package com.telusko.config;

import com.telusko.Alien;
import com.telusko.Computer;
import com.telusko.Desktop;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.*;
import org.springframework.stereotype.Component;

@Configuration
@ComponentScan("com.telusko")


public class AppConfig {

//    @Bean
//    //Autowired wire the object between them in here the autowire in the alien will bind the alien
//    // and the desktop   public Alien alien(@Autowired Computer comp)
//// public Alien alien(@Qualifier("desk") Computer comp) will select the one which name is written under qualifier
//    public Alien alien( Computer comp){
//        Alien obj = new Alien();
//        obj.setAge(25);
//        obj.setComp(comp);
//        return obj;
//    }
//
//    @Bean
////    @Scope("prototype")
//    public Desktop desktop(){
//        System.out.println("Default desktop object created");
//        return new Desktop();
//    }
//    @Bean
////    @Scope("prototype")
//    @Lazy
//    public Desktop desk(){
//        System.out.println("inside desk bean name can be specified  during dotBean");
//        return new Desktop();
//    }
//    @Bean
//    @Primary
//    @Scope("prototype")
//    @Lazy
//    public Desktop desk2(){
//        System.out.println("desk 2 is created");
//        return new Desktop();
//    }
}
