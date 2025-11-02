package org.Neo;

import java.lang.reflect.Array;
import java.util.Arrays;

public class MyArrayList {
    private int capacity; // внутренняя емкость массива
    int size; // количество элементов в массиве
    // если size > capacity происходит вызов метода grow();
    private Object[] array;

    MyArrayList()
    {
        capacity = 10;
        size = 0;
        array = new Object[capacity];
    }
    //Алгоритм расширения внутреннего массива:
    //Создается новый массив по формуле (capacity * 3) / 2 + 1
    //Все элементы старого массива котируются в новый методом System.arraycopy()
    //Новый массив присваивается внутренней переменной elementData
    //Старый массив объявляется мусором – на него больше нет ссылки

    //Автоматически внутренний массив не уменьшается.
    //Чтобы обрезать емкость списка до реального количества элементов в нем – используем метод trimToSize()
    //Вставка элемента в середину, когда ArrayList полон:
    //Создается новый массив размером по формуле (capacity * 3) / 2 + 1
    //Все элементы из старого массива копируются в новый массив
    //Новый массив сохраняется во внутренней переменной объекта ArrayList, старый массив объявляется мусором.



    public void addAll(Object[] objArray)
    {
        array = Arrays.copyOf(objArray, objArray.length);
    }
    public void add(Object obj)
    {
        if (size < capacity)
        {
            array[size] = obj;
            size++;
        }
        else
        {
            //grow();
        }
    }
    public Object get(int index)
    {
        return array[index];
    }

    public void remove(int index)
    {
        for(int i = index; i < capacity; i++)
        {
            if(i !=capacity-1)
            {
                array[i] = array[i+1];
            }
            else
                array[i] = null;
        }
    }


}
