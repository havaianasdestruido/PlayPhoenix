package com.google.ads.interactivemedia.v3.impl.a2;

/* renamed from: com.google.ads.interactivemedia.v3.impl.a.b reason: Phase01 Java package rename for package/type collision */

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.Shape;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class b extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final float f122a;
    private final TextView b;

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    private static class a extends ShapeDrawable {

        /* renamed from: a  reason: collision with root package name */
        private Paint f123a;
        private Paint b;

        public a() {
            super(new Shape() { // from class: com.google.ads.interactivemedia.v3.impl.a2.b.a.1

                /* renamed from: a  reason: collision with root package name */
                private Path f124a;

                @Override // android.graphics.drawable.shapes.Shape
                public void onResize(float f, float f2) {
                    Path path = new Path();
                    this.f124a = path;
                    path.moveTo(getWidth(), getHeight());
                    float f3 = 6;
                    this.f124a.lineTo(f3, getHeight());
                    float f4 = 12;
                    this.f124a.arcTo(new RectF(0.0f, getHeight() - f4, f4, getHeight()), 90.0f, 90.0f);
                    this.f124a.lineTo(0.0f, f3);
                    this.f124a.arcTo(new RectF(0.0f, 0.0f, f4, f4), 180.0f, 90.0f);
                    this.f124a.lineTo(getWidth(), 0.0f);
                }

                @Override // android.graphics.drawable.shapes.Shape
                public void draw(Canvas canvas, Paint paint) {
                    canvas.drawPath(this.f124a, paint);
                }
            });
            Paint paint = new Paint();
            this.f123a = paint;
            paint.setAntiAlias(true);
            this.f123a.setStyle(Paint.Style.STROKE);
            this.f123a.setStrokeWidth(1.0f);
            this.f123a.setARGB(150, 255, 255, 255);
            Paint paint2 = new Paint();
            this.b = paint2;
            paint2.setStyle(Paint.Style.FILL);
            this.b.setColor(-16777216);
            this.b.setAlpha(140);
        }

        @Override // android.graphics.drawable.ShapeDrawable
        protected void onDraw(Shape shape, Canvas canvas, Paint paint) {
            shape.draw(canvas, this.b);
            shape.draw(canvas, this.f123a);
        }
    }

    public b(Context context, d dVar) {
        super(context);
        this.f122a = getResources().getDisplayMetrics().density;
        setBackgroundDrawable(new a());
        int a2 = a(dVar.t, this.f122a);
        setPadding(a2, a2, a2, a2);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-3355444);
        this.b.setIncludeFontPadding(false);
        this.b.setGravity(17);
        addView(this.b);
    }

    private int a(int i, float f) {
        return (int) ((i * f) + 0.5f);
    }

    public void a(String str) {
        this.b.setText(str);
    }
}
