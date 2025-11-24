package com.example.mp_s27030.util;

import com.example.mp_s27030.Model.Item;

import java.io.*;
import java.util.*;

/**
 * ObjectPlus is a utility class that allows for dynamic extension of objects.
 */
public class ObjectPlus implements Serializable {
    public static Map<Class, List> extensions = new HashMap<>();

    public ObjectPlus() {
        addObjectFromExtension();
    }

    public static <T> List<T> getExtensions(Class<T> type) {
        return Collections.unmodifiableList(extensions.computeIfAbsent(type, k -> new ArrayList<>()));
    }

    protected void addObjectFromExtension() {
        List list = extensions.computeIfAbsent(this.getClass(), k -> new ArrayList<>());
        list.add(this);
    }

    public void removeObjectFromExtension() {
        List list = extensions.get(this.getClass());
        if (list != null) {
            list.remove(this);
        }
    }

    public static void saveExtensions() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("extensions.ser"))) {
            oos.writeObject(extensions);
            oos.writeObject(Item.getAllItemsInStock());
        }
        System.out.println("Extensions saved");
    }

    public static void loadExtensions() throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("extensions.ser"))) {
            extensions = (Map<Class, List>) ois.readObject();
            Item.setAllItemsInStock((List<Item>) ois.readObject());
        }
        System.out.println("Extensions loaded");
    }
}
