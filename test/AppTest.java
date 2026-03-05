package com.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class AppTest {
 @Test
 public void testDiv() {
 Division div = new Division();
 assertEquals(3, div.divide(24,8));
 }
}