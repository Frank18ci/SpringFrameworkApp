package org.carpio.com.demoappv1;

import org.carpio.com.demoappv1.domain.Seller;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DemoAppv1Application {

    public static void main(String[] args)
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        Seller seller = (Seller) context.getBean("exampleOnlySeller");
        seller.setName("John Doe");
        seller.setStore("John's Store");
        seller.showSellerInfo();
    }

}
