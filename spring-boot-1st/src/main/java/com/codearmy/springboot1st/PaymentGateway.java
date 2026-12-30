package com.codearmy.springboot1st;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PaymentGateway {

    private PaymentProperties paymentProperties;

    private PaymentGateway(PaymentProperties paymentProperties) {
        this.paymentProperties = paymentProperties;
    }

    public int getAge() {
        return paymentProperties.getAge();
    }

    public String getFirstName() {
        return paymentProperties.getFirstName();
    }

    public String getLastName() {
        return paymentProperties.getLastName();
    }

    public void print() {
        System.out.println(getAge());
        System.out.println(getFirstName());
        System.out.println(getLastName());
    }



}

//    // @Value
//
//    ("${payment-properties.firstName:sdvjnbksb}")
//    private String firstName;
//
//    @Value("${payment-properties.lastName:vs}")
//    private String lastName;
//
//    @Value("${payment-properties.age:1111}")
//    private int age;
//
//    public String getFirstName() {
//        return firstName;
//    }
//
//
//    public String getLastName() {
//        return lastName;
//    }
//
//
//    public int getAge() {
//        return age;
//    }


