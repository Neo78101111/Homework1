package org.Neo;

public class MyHashSet {
    private int capacity; // внутренняя емкость массива
    public int size; // количество элементов в массиве

    private Object[] data; // элементы, содержащиеся в HashSet
    private boolean [] isItOccupied; // проверка наличия элементов в массиве

    MyHashSet()
    {
        capacity = 16;
        size = 0;
        data = new Object[16];
        isItOccupied = new boolean[16];
    }

    public boolean add(Object value)
    {
        if(size < capacity) // проверка на превышение емкости массива элементов
        {
            int index = Math.abs(value.hashCode()) % capacity; // преобразуем хеш-код элемента в индекс массива элементов
            while(data[index] != null) // проверяем заполненность ячейки массива. Может быть так, что у разных по содержанию объектов будет одинаковый хешкод
            {
                if(data[index].equals(value)) // такой элемент уже существует в массиве
                    return false;
                else
                    index = (index+1) % capacity; // сдвигаем индекс ячейки
            }
            data[index] = value; //добавляем новый элемент в пустую ячейку массива
            size++;
            return true;
        }
        else
        {
            // rehash();
            return false;
        }
    }


    public boolean remove(Object value)
    {
        int index = Math.abs(value.hashCode()) % capacity;

        if(data[index] == null) // если значение с таким хешкодом никогда не добавлялось в массив
            return false;
        else if(data[index].equals(value)) // если значение ячейки соответствует значению
        {
            data[index] = null;
            size--;
            return true;
        }

        for(int i = 0; i < capacity; i++) // если ячейка, соответствующая хеш-коду не пуста, но не соответствует значению - ищем элемент по значению
        {
            //перебираем значения циклом по всему массиву
            if(data[i] == value)
            {
                data[i] = null;
                size--;
                return true;
            }
        }
        return false;
    }

    public Object[] getData() {
        return data;
    }
}
