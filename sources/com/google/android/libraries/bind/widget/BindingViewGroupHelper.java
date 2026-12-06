package com.google.android.libraries.bind.widget;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.libraries.bind.card.EditableCardGroup;
import com.google.android.libraries.bind.data.BindingViewGroup;
import com.google.android.libraries.bind.data.Bound;
import com.google.android.libraries.bind.data.Data;
import com.google.android.libraries.bind.data.DataList;
import com.google.android.libraries.bind.data.DataView;
import com.google.android.libraries.bind.data.DataViewHelper;
import com.google.android.libraries.bind.util.Util;

/* loaded from: classes.dex */
public class BindingViewGroupHelper extends DataViewHelper {
    private Data boundData;
    private EditableCardGroup editableCardGroup;
    private boolean isOwnedByParent;
    private final ViewGroup viewGroup;

    public BindingViewGroupHelper(DataView view) {
        super(view);
        Util.checkPrecondition(view instanceof BindingViewGroup);
        Util.checkPrecondition(view instanceof ViewGroup);
        this.viewGroup = (ViewGroup) view;
    }

    public void setOwnedByParent(boolean isOwnedByParent) {
        this.isOwnedByParent = isOwnedByParent;
    }

    public boolean isOwnedByParent() {
        return this.isOwnedByParent;
    }

    public void setCardGroup(EditableCardGroup cardGroup) {
        this.editableCardGroup = cardGroup;
    }

    @Override // com.google.android.libraries.bind.data.DataViewHelper
    public void setDataRow(DataList dataRow) {
        this.boundData = null;
        super.setDataRow(dataRow);
    }

    @Override // com.google.android.libraries.bind.data.DataViewHelper
    public Data getData() {
        return getDataRow() != null ? getDataRow().getData(0) : this.boundData;
    }

    public void onFinishInflate() {
        markDescendantsAsOwned(this.viewGroup);
    }

    public void onDataUpdated(Data data) {
        setData(data);
        ViewGroup viewGroup = this.viewGroup;
        if (viewGroup instanceof Bound) {
            ((Bound) viewGroup).updateBoundData(data);
        }
        sendDataToChildrenWhoWantIt(this.viewGroup, data);
    }

    public void setData(Data data) {
        this.boundData = data;
    }

    public static void sendDataToChildrenWhoWantIt(ViewGroup viewGroup, Data data) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            boolean z = childAt instanceof BindingViewGroup;
            if (z) {
                BindingViewGroup bindingViewGroup = (BindingViewGroup) childAt;
                if (bindingViewGroup.isOwnedByParent()) {
                    bindingViewGroup.onDataUpdated(getDataForChild(childAt, data));
                }
            } else if (childAt instanceof Bound) {
                ((Bound) childAt).updateBoundData(getDataForChild(childAt, data));
            }
            if ((childAt instanceof ViewGroup) && !z) {
                sendDataToChildrenWhoWantIt((ViewGroup) childAt, getDataForChild(childAt, data));
            }
        }
    }

    private static Data getDataForChild(View child, Data data) {
        if (data == null) {
            return data;
        }
        Data scope = data.getScope(child.getId());
        if (scope != null) {
            return scope;
        }
        return data;
    }

    public void draw(Canvas canvas) {
        ViewGroup viewGroup = this.viewGroup;
        if (viewGroup instanceof BindingViewGroup) {
            ((BindingViewGroup) viewGroup).superDrawProxy(canvas);
        }
    }

    public static void markDescendantsAsOwned(ViewGroup viewGroup) {
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt instanceof ViewGroup) {
                if (childAt instanceof BindingViewGroup) {
                    ((BindingViewGroup) childAt).setOwnedByParent(true);
                }
                markDescendantsAsOwned((ViewGroup) childAt);
            }
        }
    }
}
