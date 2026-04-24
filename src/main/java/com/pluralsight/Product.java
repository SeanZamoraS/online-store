package com.pluralsight;

import java.util.*;
import java.io.*;

public class Product
{
    private String id;
    private String sku;
    private String productName;
    private double price;
    private String department;

    public Product(String id, String sku, String productName, double price, String department)
    {
        this.id = id;
        this.sku = sku;
        this.productName = productName;
        this.price = price;
        this.department = department;
    }
    //getters
    public String getId() {return this.id;}
    public String getSku() {return this.sku;}
    public String getProductName() {return this.productName;}
    public double getPrice() {return this.price;}
    public String getDepartment() {return this.department;}

    //setters
    public void setId(String id) {this.id = id;}
    public void setSku(String sku) {this.sku = sku;}
    public void setProductName(String productName) {this.productName = productName;}
    public void setPrice(double price) {this.price = price;}
    public void setDepartment(String department) {this.department = department;}

}