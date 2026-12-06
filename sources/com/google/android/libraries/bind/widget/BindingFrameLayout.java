package com.google.android.libraries.bind.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import com.google.android.libraries.bind.R;
import com.google.android.libraries.bind.card.EditableCardGroup;
import com.google.android.libraries.bind.data.BindingViewGroup;
import com.google.android.libraries.bind.data.Data;
import com.google.android.libraries.bind.data.DataList;

/* loaded from: classes.dex */
public class BindingFrameLayout extends BoundFrameLayout implements BindingViewGroup {
    protected final BindingViewGroupHelper bindingViewGroupHelper;

    public BindingFrameLayout(Context context) {
        this(context, null, 0);
    }

    public BindingFrameLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public BindingFrameLayout(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.bindingViewGroupHelper = new BindingViewGroupHelper(this);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.BindingFrameLayout);
        this.bindingViewGroupHelper.setOwnedByParent(obtainStyledAttributes.getBoolean(R.styleable.BindingFrameLayout_bind__isOwnedByParent, false));
        obtainStyledAttributes.recycle();
    }

    public BindingViewGroupHelper getBindingViewGroupHelper() {
        return this.bindingViewGroupHelper;
    }

    public void setDataRow(DataList dataRow) {
        this.bindingViewGroupHelper.setDataRow(dataRow);
    }

    public DataList getDataRow() {
        return this.bindingViewGroupHelper.getDataRow();
    }

    @Override // com.google.android.libraries.bind.data.DataView
    public Data getData() {
        return this.bindingViewGroupHelper.getData();
    }

    @Override // com.google.android.libraries.bind.data.BindingViewGroup
    public void setCardGroup(EditableCardGroup cardGroup) {
        this.bindingViewGroupHelper.setCardGroup(cardGroup);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.bindingViewGroupHelper.onFinishInflate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.bindingViewGroupHelper.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.bindingViewGroupHelper.onAttachedToWindow();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        this.bindingViewGroupHelper.onStartTemporaryDetach();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        this.bindingViewGroupHelper.onFinishTemporaryDetach();
    }

    @Override // com.google.android.libraries.bind.data.DataView
    public void onDataUpdated(Data data) {
        this.bindingViewGroupHelper.onDataUpdated(data);
    }

    @Override // com.google.android.libraries.bind.data.DataView
    public void setData(Data data) {
        this.bindingViewGroupHelper.setData(data);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        this.bindingViewGroupHelper.draw(canvas);
    }

    @Override // com.google.android.libraries.bind.data.BindingViewGroup
    public void setOwnedByParent(boolean value) {
        this.bindingViewGroupHelper.setOwnedByParent(value);
    }

    @Override // com.google.android.libraries.bind.data.BindingViewGroup
    public boolean isOwnedByParent() {
        return this.bindingViewGroupHelper.isOwnedByParent();
    }

    @Override // com.google.android.libraries.bind.data.BindingViewGroup
    public final void superDrawProxy(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.bindingViewGroupHelper.onMeasure(widthMeasureSpec, heightMeasureSpec);
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }
}
