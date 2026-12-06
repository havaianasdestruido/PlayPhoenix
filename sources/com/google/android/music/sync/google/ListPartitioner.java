package com.google.android.music.sync.google;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class ListPartitioner<T> {
    HashSet<Class<? extends T>> mPartitioningClasses = Sets.newHashSet();

    public void addPartitioningClass(Class<? extends T> clazz) {
        this.mPartitioningClasses.add(clazz);
    }

    private int findFirstIndexOfUnlikeElement(Class<? extends T> clazz, List<T> inputList) {
        int size = inputList.size();
        int i = 0;
        while (i < size && clazz.isInstance(inputList.get(i))) {
            i++;
        }
        return i;
    }

    public List<List<? extends T>> partition(List<T> inputList) {
        ArrayList newArrayList = Lists.newArrayList();
        if (inputList == null || inputList.isEmpty()) {
            return newArrayList;
        }
        while (!inputList.isEmpty()) {
            Class<? extends T> cls = null;
            Iterator<Class<? extends T>> it = this.mPartitioningClasses.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Class<? extends T> next = it.next();
                if (next.isInstance(inputList.get(0))) {
                    cls = next;
                    break;
                }
            }
            if (cls == null) {
                String valueOf = String.valueOf(inputList.get(0).getClass().toString());
                throw new IllegalArgumentException(valueOf.length() != 0 ? "Trying to partition a list with an unknown element type:".concat(valueOf) : new String("Trying to partition a list with an unknown element type:"));
            }
            int findFirstIndexOfUnlikeElement = findFirstIndexOfUnlikeElement(cls, inputList);
            newArrayList.add(inputList.subList(0, findFirstIndexOfUnlikeElement));
            inputList = inputList.subList(findFirstIndexOfUnlikeElement, inputList.size());
        }
        return newArrayList;
    }
}
