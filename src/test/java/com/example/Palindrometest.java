package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class Palindrometest

{  @Test
    public void checktest(){
    Palindrome obj=new Palindrome();
    assertEquals("abccba",obj.check("abccba"));
 }
}