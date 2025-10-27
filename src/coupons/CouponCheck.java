package coupons; 
public class CouponCheck 
{ 
 
public static double applyCoupon(String platform, String couponCode, 
double price)  
 
{ 
                switch (couponCode.toLowerCase())  
 
 
{ 
             
 
case "leet10": 
                 
if (platform.equalsIgnoreCase("Leetcode") && price > 2000)  
 
 
 
{ 
                      
return price * 0.90; 
                 
}