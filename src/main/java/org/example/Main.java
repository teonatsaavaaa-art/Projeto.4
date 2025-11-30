package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        String text = "ტესტირების ავტომატიზაცია";
        String vowels = "აეიოუ";
        int count = 0;

        for (char c : text.toCharArray()) {
            if (vowels.indexOf(c) != -1) {
                count++;
            }
        }

        System.out.println(count);
        }

    }