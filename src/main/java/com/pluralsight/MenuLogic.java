package com.pluralsight;

import java.util.*;
import java.io.*;

import static com.pluralsight.InventoryManagement.*;

public class MenuLogic
{


    public static void main()
    {
        //test
        //i was freaking out because the ID didn't match the .csv line number
        //i remembered that i will need to subtract 1 because we skipped line 1
        //line 1 is a header
        HashMap<String, Product> list = createProductTable();
        for (int i = 1; i < 151; i++)
        {
            String count = Integer.toString(i);
            System.out.println(list.get(count).getProductName() + list.get(count).getId());
        }

        System.out.println(list.get("67").getId() + list.get("67").getProductName());

    }
}