package com.example.Student.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity 
public class Laundrymodel {

    @Id 
     
    private   int orderId;
     private    String CustomerName;
     private    String Phone;
      private   String serviceType;
     private    int ClothingQuantity;
      private   Double totalAmount;
      private   String orderStatus;
      private   int orderDate;
        
         public int getId() {
        return orderId;
    }
    public void setId(int orderId) {
        this.orderId = orderId;
    }
    public String getCustomerName(){
        return CustomerName;
    }
public void setCustomerName(String CustomerName){
    this.CustomerName = CustomerName;
}
public String getPhone(){
return Phone;
}
public void setPhone(String Phone){
    this.Phone = Phone;
}
public String getserviceType(){
    return serviceType;
}
public void setServiceType(String serviceType){
    this.serviceType = serviceType;
}
public int getClothingQuantity(){
    return ClothingQuantity;
}
public void setClothingQuantity(int ClothingQuantity){
    this.ClothingQuantity = ClothingQuantity;
}
public Double gettotalAmount(){
    return totalAmount;
}
public void settotalAmount(Double totalAmount){
    this.totalAmount = totalAmount;
}
public String getorderStatus(){
    return orderStatus;
}
public void setorderStatus(String orderStatus){
    this.orderStatus=orderStatus;
}
public int getorderDate(){
    return orderDate;
}
public void setorderDate(int orderDate){
    this.orderDate=orderDate;
}
}


