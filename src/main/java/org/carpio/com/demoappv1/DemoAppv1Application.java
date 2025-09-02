package org.carpio.com.demoappv1;

import org.carpio.com.demoappv1.domain.Product;
import org.carpio.com.demoappv1.domain.Seller;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DemoAppv1Application {

    public static void main(String[] args)
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        Seller seller1 = (Seller) context.getBean("exampleSeller");
        seller1.showSellerInfo();
        Seller seller = (Seller) context.getBean("exampleOnlySeller");
        seller.showSellerInfo2();
        Seller seller2 = (Seller) context.getBean("exampleProduct2");
        seller2.showSellerInfo2();
    }

}
