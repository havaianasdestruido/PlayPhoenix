package com.google.android.play.onboard;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes2.dex */
public class OnboardUtils {

    /* loaded from: classes2.dex */
    public interface Predicate<T> {
        boolean apply(T object);
    }

    public static Collection<View> getAllDescendants(ViewGroup root, Predicate<View> optPredicate) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(root);
        while (!arrayList2.isEmpty()) {
            View view = (View) arrayList2.remove(0);
            if (optPredicate == null || optPredicate.apply(view)) {
                arrayList.add(view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    arrayList2.add(viewGroup.getChildAt(i));
                }
            }
        }
        return arrayList;
    }
}
