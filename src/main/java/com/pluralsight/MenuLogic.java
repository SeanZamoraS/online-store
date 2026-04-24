package com.pluralsight;

import java.util.*;
import java.io.*;

import static com.pluralsight.InventoryManagement.*;

public class MenuLogic //will handle printing + menu navigation + user input
{
    static HashMap<String, Product> list;


    public static void main()
    {
        //test
        //i was freaking out because the ID didn't match the .csv line number
        //i remembered that i will need to subtract 1 because we skipped line 1
        //line 1 is a header
        list = createProductTable();
        //for (int i = 1; i < 151; i++)
        //{
            //String count = Integer.toString(i);
            //System.out.println(list.get(count).getProductName() + list.get(count).getId());
        //}

        //System.out.println(list.get("67").getId() + list.get("67").getProductName());
        testSearch();

    }

    public static void testSearch()
    {
        ArrayList<Product> searchedItems = searchProduct("Smart", list);

        for(int i = 0; searchedItems.size() > i; i++)
        {
            System.out.println(searchedItems.get(i).getProductName());
        }


    }
}