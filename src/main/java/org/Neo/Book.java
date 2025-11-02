package org.Neo;

public class Book
{
    String name;
    int year;
    int sheets;
    Book(String name, int year, int sheets){
        this.name = name;
        this.year = year;
        this.sheets = sheets;
    }
    public String getName(){
        return name;
    }
    public int getYear(){
        return year;
    }
    public int getSheets(){
        return sheets;
    }
    public String toString(){
        return "Название: {" + name+ "} Год выхода: {"+year+"} Листы: {"+ sheets +"}";
    }
}
