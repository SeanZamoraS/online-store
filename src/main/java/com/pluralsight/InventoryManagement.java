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

    public static ArrayList<Product> searchProduct(String userInput, HashMap<String, Product> completeTable)
    {
        //search by name only for now, may add more with a switch + option parameter
        //1 = by name 2 = by sku 3 = by department etc.

        //i think doing it this way might be a little ugly there is probably a better solution

        ArrayList<Product> searchedProducts = new ArrayList<>();
        int count = 0;

        while(!completeTable.isEmpty())
        {
            ++count;
            String sCount = Integer.toString(count);

            Product currentProduct = completeTable.get(sCount);
            String currentName = currentProduct.getProductName();

            //char firstCharacter = currentName.charAt(0); String sFC = String.valueOf(firstCharacter);
            //char secondCharacter = currentName.charAt(1); String sSC = String.valueOf(secondCharacter);
            //char thirdCharacter = currentName.charAt(2); String sTC = String.valueOf(thirdCharacter);
            //String firstThreeCharacters = sFC + sSC + sTC;

            //I totally forgot substring existed
            String firstThreeChracters = currentName.substring(0,2);

            if (userInput.toLowerCase().contains(currentName.toLowerCase()) ||
                    userInput.contains(firstThreeChracters))
            {
                searchedProducts.add(currentProduct);
            }

            completeTable.remove(sCount);

        }

        return searchedProducts;
    }

}