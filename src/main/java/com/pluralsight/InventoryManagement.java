package com.pluralsight;

import java.util.*;
import java.io.*;

public class InventoryManagement
{
    public static HashMap<String, Product> createProductTable()
    {

        try
        {
            FileReader fileReader = new FileReader("products.csv");
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            //Skip the first line
            String line = bufferedReader.readLine();
            line = bufferedReader.readLine();

            HashMap<String, Product> completeProductTable = new HashMap<>();
            int count = 0;

            while(line != null)
            {
                //I want to give products ID numbers (to string) as keys, skus are too long
                ++count;

                //line = bufferedReader.readLine();

                String[] splitLine = line.split("\\|");

                String currentId = Integer.toString(count);
                String currentSku = splitLine[0];
                String currentProductName = splitLine[1];
                double currentPrice = Double.parseDouble(splitLine[2]);
                String currentDepartment = splitLine[3];

                Product currentProduct = new Product(currentId, currentSku, currentProductName, currentPrice, currentDepartment);

                completeProductTable.put(currentId, currentProduct);
                //this line = bufferedReader.readLine(); NEEDS to be at the bottom
                line = bufferedReader.readLine();

            }
            fileReader.close();
            bufferedReader.close();
            return completeProductTable;

        }

        catch (Exception e)
        {
            System.out.println("Oops, products file not found. Ending program.");
        }

        return null;

    }

}