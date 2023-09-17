package com.emseph.cradlemonitor;

public class Functions {
    double tempConvertK(double a){
        double param = 273.00;
        double result = a + param;
        return result;
    }
    double tempConvertF(double a){
        double result;
        result = (((a/5)*9)+32);
        return result;
    }

}

