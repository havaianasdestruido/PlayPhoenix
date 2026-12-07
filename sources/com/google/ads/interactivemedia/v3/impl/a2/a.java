package com.google.ads.interactivemedia.v3.impl.a2;

/* renamed from: com.google.ads.interactivemedia.v3.impl.a.a reason: Phase01 Java package rename for package/type collision */

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.Shape;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class a extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private d f118a;
    private TextView b;
    private TextView c;
    private List<InterfaceC0007a> d;

    /* compiled from: IMASDK */
    /* renamed from: com.google.ads.interactivemedia.v3.impl.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0007a {
        void c();
    }

    public a(Context context, d dVar) {
        this(context, dVar, new TextView(context), new TextView(context));
    }

    a(Context context, d dVar, TextView textView, TextView textView2) {
        super(context);
        this.d = new ArrayList();
        this.f118a = dVar;
        this.b = textView;
        this.c = textView2;
        textView.setTextColor(dVar.i);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        int a2 = c.a(dVar.l, getResources().getDisplayMetrics().density);
        textView.setPadding(a2, a2, a2, a2);
        addView(textView, new LinearLayout.LayoutParams(-2, -2, 1.0f));
        if (dVar.m) {
            textView2.setTextColor(dVar.p);
            textView2.setTextSize(dVar.q);
            textView2.setText(dVar.o);
            textView2.setIncludeFontPadding(false);
            textView2.setPadding(10, 10, 10, 10);
            textView2.setGravity(16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setSingleLine();
            ShapeDrawable shapeDrawable = new ShapeDrawable(new Shape() { // from class: com.google.ads.interactivemedia.v3.impl.a2.a.1
                @Override // android.graphics.drawable.shapes.Shape
                public void draw(Canvas canvas, Paint paint) {
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getHeight(), paint);
                }
            });
            shapeDrawable.getPaint().setColor(dVar.f);
            shapeDrawable.getPaint().setStrokeWidth(dVar.g);
            shapeDrawable.getPaint().setStyle(Paint.Style.STROKE);
            textView2.setBackgroundDrawable(shapeDrawable);
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.google.ads.interactivemedia.v3.impl.a2.a.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    a.this.a();
                }
            });
            ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            textView2.setLayoutParams(layoutParams);
            addView(textView2, layoutParams);
        }
    }

    public void a(String str) {
        this.b.setText(str);
    }

    public void b(String str) {
        this.c.setText(str);
    }

    public void a(InterfaceC0007a interfaceC0007a) {
        this.d.add(interfaceC0007a);
    }

    protected void a() {
        for (InterfaceC0007a interfaceC0007a : this.d) {
            interfaceC0007a.c();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, this.f118a.c);
        gradientDrawable.setBounds(0, 0, i, i2);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new Shape() { // from class: com.google.ads.interactivemedia.v3.impl.a2.a.3
            @Override // android.graphics.drawable.shapes.Shape
            public void draw(Canvas canvas, Paint paint) {
                canvas.drawLine(0.0f, getHeight(), getWidth(), getHeight(), paint);
            }
        });
        shapeDrawable.getPaint().setColor(this.f118a.d);
        shapeDrawable.getPaint().setStrokeWidth(this.f118a.e);
        shapeDrawable.getPaint().setStyle(Paint.Style.STROKE);
        shapeDrawable.setBounds(0, 0, i, i2);
        setBackgroundDrawable(new LayerDrawable(new Drawable[]{gradientDrawable, shapeDrawable}));
    }
}
