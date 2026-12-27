package com.cgt.testng;

import org.testng.annotations.Test;

public class Task5PriorityTest {
    @Test(priority = 1)
    public void login() {
        System.out.println("Priority 1: login");
    }

    @Test(priority = 2)
    public void searchProduct() {
        System.out.println("Priority 2: searchProduct");
    }

    @Test(priority = 3)
    public void logout() {
        System.out.println("Priority 3: logout");
    }
}
