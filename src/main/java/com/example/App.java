package com.example;

import org.apache.commons.lang3.StringUtils;
import com.google.common.collect.ImmutableList;

public class App {
    public static void main(String[] args) {

        // Using Apache Commons Lang
        String text = "jenkins and maven";
        String result = StringUtils.capitalize(text);
        System.out.println("Capitalized: " + result);

        // Using Google Guava
        ImmutableList<String> list = ImmutableList.of("Java", "Maven", "Docker");

        System.out.println("Tools List:");
        for (String item : list) {
            System.out.println(item);
        }
    }
}

