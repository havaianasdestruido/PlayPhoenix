package com.google.android.material.slider;
import com.google.android.music.R;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;

/* loaded from: classes.dex */
public class Slider extends View {
    private ColorStateList activeTrackColor;
        public Slider(android.content.Context context) {
            super(context);
        this.activeTrackPaint = null;
        this.haloPaint = null;
        this.inactiveTrackPaint = null;
        this.label = null;
        this.labelTextBounds = null;
        this.labelTextPaint = null;
        this.thumbDrawable = null;
        this.thumbPaint = null;
        this.ticksPaint = null;
        }
    private final Paint activeTrackPaint;
    private LabelFormatter formatter;
    private final Paint haloPaint;
    private int haloRadius;
    private ColorStateList inactiveTrackColor;
    private final Paint inactiveTrackPaint;
    private final Drawable label;
    private int labelHeight;
    private String labelText;
    private final Rect labelTextBounds;
    private final Paint labelTextPaint;
    private int labelTextTopOffset;
    private int labelTopOffset;
    private int labelWidth;
    private OnChangeListener listener;
    private float stepSize;
    private ColorStateList textColor;
    private ColorStateList thumbColor;
    private final MaterialShapeDrawable thumbDrawable;
    private boolean thumbIsPressed;
    private final Paint thumbPaint;
    private float thumbPosition;
    private int thumbRadius;
    private ColorStateList tickColor;
    private float[] ticksCoordinates;
    private final Paint ticksPaint;
    private int trackSidePadding;
    private int trackTop;
    private int trackTopDiscrete;
    private int trackWidth;
    private float valueFrom;
    private float valueTo;
    private int widgetHeight;
    private int widgetHeightDiscrete;
    private static final String TAG = Slider.class.getSimpleName();
    private static final int DEF_STYLE_RES = R.style.Widget_MaterialComponents_Slider;

    /* loaded from: classes.dex */
    public interface LabelFormatter {
        String getFormattedValue(float value);
    }

    /* loaded from: classes.dex */
    public interface OnChangeListener {
        void onValueChange(Slider slider, float value);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.slider.Slider$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements View.OnFocusChangeListener {
        /* synthetic */ Slider this$0 = null;

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View v, boolean hasFocus) {
            this.this$0.invalidate();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        setLayerType(enabled ? 0 : 2, null);
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener listener) {
    }

    private void validateValueFrom() {
        if (this.valueFrom >= this.valueTo) {
            Log.e(TAG, "valueFrom must be smaller than valueTo");
            throw new IllegalArgumentException("valueFrom must be smaller than valueTo");
        }
    }

    private void validateValueTo() {
        if (this.valueTo <= this.valueFrom) {
            Log.e(TAG, "valueTo must be greater than valueFrom");
            throw new IllegalArgumentException("valueTo must be greater than valueFrom");
        }
    }

    private void validateStepSize() {
        float f = this.stepSize;
        if (f < 0.0f) {
            Log.e(TAG, "The stepSize must be 0, or a factor of the valueFrom-valueTo range");
            throw new IllegalArgumentException("The stepSize must be 0, or a factor of the valueFrom-valueTo range");
        } else if (f > 0.0f && (this.valueTo - this.valueFrom) % f != 0.0f) {
            Log.e(TAG, "The stepSize must be 0, or a factor of the valueFrom-valueTo range");
            throw new IllegalArgumentException("The stepSize must be 0, or a factor of the valueFrom-valueTo range");
        }
    }

    public float getValueFrom() {
        return this.valueFrom;
    }

    public void setValueFrom(float valueFrom) {
        this.valueFrom = valueFrom;
        validateValueFrom();
    }

    public float getValueTo() {
        return this.valueTo;
    }

    public void setValueTo(float valueTo) {
        this.valueTo = valueTo;
        validateValueTo();
    }

    public float getValue() {
        float f = this.thumbPosition;
        float f2 = this.valueTo;
        float f3 = this.valueFrom;
        return (f * (f2 - f3)) + f3;
    }

    public void setValue(float value) {
        if (isValueValid(value)) {
            float f = this.valueFrom;
            this.thumbPosition = (value - f) / (this.valueTo - f);
            if (hasOnChangeListener()) {
                this.listener.onValueChange(this, getValue());
            }
        }
    }

    private boolean isValueValid(float value) {
        float f = this.valueFrom;
        if (value < f || value > this.valueTo) {
            Log.e(TAG, "Slider value must be greater or equal to valueFrom, and lower or equal to valueTo");
            return false;
        }
        float f2 = this.stepSize;
        if (f2 > 0.0f && (f - value) % f2 != 0.0f) {
            Log.e(TAG, "Value must be equal to valueFrom plus a multiple of stepSize when using stepSize");
            return false;
        }
        return true;
    }

    public float getStepSize() {
        return this.stepSize;
    }

    public void setStepSize(float stepSize) {
        this.stepSize = stepSize;
        validateStepSize();
        requestLayout();
    }

    public boolean hasOnChangeListener() {
        return this.listener != null;
    }

    public void setOnChangeListener(OnChangeListener listener) {
        this.listener = listener;
    }

    public boolean hasLabelFormatter() {
        return this.formatter != null;
    }

    public void setLabelFormatter(LabelFormatter formatter) {
        this.formatter = formatter;
    }

    public void setThumbElevation(float elevation) {
        this.thumbDrawable.setElevation(elevation);
        postInvalidate();
    }

    public void setThumbElevationResource(int elevation) {
        setThumbElevation(getResources().getDimension(elevation));
    }

    public float getThumbElevation() {
        return this.thumbDrawable.getElevation();
    }

    public void setThumbRadius(int radius) {
        this.thumbRadius = radius;
        this.thumbDrawable.setShapeAppearanceModel(ShapeAppearanceModel.builder().setAllCorners(0, this.thumbRadius).build());
        MaterialShapeDrawable materialShapeDrawable = this.thumbDrawable;
        int i = this.thumbRadius;
        materialShapeDrawable.setBounds(0, 0, i * 2, i * 2);
        postInvalidate();
    }

    public void setThumbRadiusResource(int radius) {
        setThumbRadius(getResources().getDimensionPixelSize(radius));
    }

    public int getThumbRadius() {
        return this.thumbRadius;
    }

    public void setHaloRadius(int radius) {
        this.haloRadius = radius;
        postInvalidate();
    }

    public void setHaloRadiusResource(int radius) {
        setHaloRadius(getResources().getDimensionPixelSize(radius));
    }

    public int getHaloRadius() {
        return this.haloRadius;
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(this.stepSize > 0.0f ? this.widgetHeightDiscrete : this.widgetHeight, 1073741824));
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        updateTrackWidthAndTicksCoordinates(w);
    }

    private void updateTrackWidthAndTicksCoordinates(int viewWidth) {
        this.trackWidth = viewWidth - (this.trackSidePadding * 2);
        float f = this.stepSize;
        if (f > 0.0f) {
            int i = (int) (((this.valueTo - this.valueFrom) / f) + 1.0f);
            float[] fArr = this.ticksCoordinates;
            if (fArr == null || fArr.length != i * 2) {
                this.ticksCoordinates = new float[i * 2];
            }
            float f2 = this.trackWidth / (i - 1);
            for (int i2 = 0; i2 < i * 2; i2 += 2) {
                float[] fArr2 = this.ticksCoordinates;
                fArr2[i2] = this.trackSidePadding + ((i2 / 2) * f2);
                fArr2[i2 + 1] = this.trackTopDiscrete;
            }
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.stepSize > 0.0f ? this.trackTopDiscrete : this.trackTop;
        drawTrack(canvas, this.trackWidth, i);
        if (this.thumbPosition > 0.0f) {
            drawMarker(canvas, this.trackWidth, i);
        }
        if (this.stepSize > 0.0f) {
            if (hasFocus() && isEnabled()) {
                drawLabel(canvas, this.trackWidth, i);
                drawLabelText(canvas, this.trackWidth, i);
            } else {
                drawThumb(canvas, this.trackWidth, i);
            }
            if (this.thumbIsPressed) {
                drawTicks(canvas);
                return;
            }
            return;
        }
        if (!this.thumbIsPressed && hasFocus() && isEnabled()) {
            drawHalo(canvas, this.trackWidth, i);
        }
        drawThumb(canvas, this.trackWidth, i);
    }

    private void drawTrack(Canvas canvas, int width, int top) {
        int i = 0;
        float f = this.trackSidePadding + (this.thumbPosition * width);
        if (f < i + width) {
            float f2 = top;
            canvas.drawLine(f, f2, i + width, f2, this.inactiveTrackPaint);
        }
    }

    private void drawMarker(Canvas canvas, int width, int top) {
        int i = this.trackSidePadding;
        float f = top;
        canvas.drawLine(i, f, i + (this.thumbPosition * width), f, this.activeTrackPaint);
    }

    private void drawTicks(Canvas canvas) {
        canvas.drawPoints(this.ticksCoordinates, this.ticksPaint);
    }

    private void drawLabel(Canvas canvas, int width, int top) {
        int i = this.trackSidePadding + ((int) (this.thumbPosition * width));
        int i2 = this.labelWidth;
        int i3 = i - (i2 / 2);
        int i4 = top - this.labelTopOffset;
        this.label.setBounds(i3, i4, i2 + i3, this.labelHeight + i4);
        this.label.draw(canvas);
    }

    private void drawLabelText(Canvas canvas, int width, int top) {
        Paint paint = this.labelTextPaint;
        String str = this.labelText;
        paint.getTextBounds(str, 0, str.length(), this.labelTextBounds);
        canvas.drawText(this.labelText, (this.trackSidePadding + ((int) (this.thumbPosition * width))) - (this.labelTextBounds.width() / 2), top - this.labelTextTopOffset, this.labelTextPaint);
    }

    private void drawThumb(Canvas canvas, int width, int top) {
        if (!isEnabled()) {
            canvas.drawCircle(this.trackSidePadding + (this.thumbPosition * width), top, this.thumbRadius, this.thumbPaint);
        }
        canvas.save();
        int i = this.trackSidePadding + ((int) (this.thumbPosition * width));
        int i2 = this.thumbRadius;
        canvas.translate(i - i2, top - i2);
        this.thumbDrawable.draw(canvas);
        canvas.restore();
    }

    private void drawHalo(Canvas canvas, int width, int top) {
        canvas.drawCircle(this.trackSidePadding + (this.thumbPosition * width), top, this.haloRadius, this.haloPaint);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (isEnabled()) {
            float min = Math.min(1.0f, Math.max(0.0f, (event.getX() - this.trackSidePadding) / this.trackWidth));
            int actionMasked = event.getActionMasked();
            if (actionMasked == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
                requestFocus();
                this.thumbIsPressed = true;
                this.thumbPosition = min;
                snapThumbPosition();
                invalidate();
                if (hasOnChangeListener()) {
                    this.listener.onValueChange(this, getValue());
                }
            } else if (actionMasked == 1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                this.thumbIsPressed = false;
                this.thumbPosition = min;
                snapThumbPosition();
                invalidate();
            } else if (actionMasked == 2) {
                this.thumbPosition = min;
                snapThumbPosition();
                invalidate();
                if (hasOnChangeListener()) {
                    this.listener.onValueChange(this, getValue());
                }
            }
            float value = getValue();
            if (hasLabelFormatter()) {
                this.labelText = this.formatter.getFormattedValue(value);
            } else {
                this.labelText = String.format(((float) ((int) value)) == value ? "%.0f" : "%.2f", Float.valueOf(value));
            }
            return true;
        }
        return false;
    }

    private void snapThumbPosition() {
        if (this.stepSize > 0.0f) {
            this.thumbPosition = Math.round(this.thumbPosition * ((this.ticksCoordinates.length / 2) - 1)) / ((this.ticksCoordinates.length / 2) - 1);
        }
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.inactiveTrackPaint.setColor(getColorForState(this.inactiveTrackColor));
        this.activeTrackPaint.setColor(getColorForState(this.activeTrackColor));
        this.ticksPaint.setColor(getColorForState(this.tickColor));
        this.labelTextPaint.setColor(getColorForState(this.textColor));
        if (this.thumbDrawable.isStateful()) {
            this.thumbDrawable.setState(getDrawableState());
        }
        this.haloPaint.setColor(getColorForState(this.thumbColor));
        this.haloPaint.setAlpha(63);
    }

    private int getColorForState(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SliderState sliderState = new SliderState(super.onSaveInstanceState());
        sliderState.valueFrom = this.valueFrom;
        sliderState.valueTo = this.valueTo;
        sliderState.thumbPosition = this.thumbPosition;
        sliderState.stepSize = this.stepSize;
        sliderState.hasFocus = hasFocus();
        return sliderState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable state) {
        SliderState sliderState = (SliderState) state;
        super.onRestoreInstanceState(sliderState.getSuperState());
        this.valueFrom = sliderState.valueFrom;
        this.valueTo = sliderState.valueTo;
        this.thumbPosition = sliderState.thumbPosition;
        this.stepSize = sliderState.stepSize;
        if (sliderState.hasFocus) {
            requestFocus();
        }
        if (hasOnChangeListener()) {
            this.listener.onValueChange(this, getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SliderState extends View.BaseSavedState {
        public static final Parcelable.Creator<SliderState> CREATOR = new Parcelable.Creator<SliderState>() { // from class: com.google.android.material.slider.Slider.SliderState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SliderState createFromParcel(Parcel source) {
                return new SliderState(source, null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SliderState[] newArray(int size) {
                return new SliderState[size];
            }
        };
        boolean hasFocus;
        float stepSize;
        float thumbPosition;
        float[] ticksCoordinates;
        float valueFrom;
        float valueTo;

        /* synthetic */ SliderState(Parcel parcel, AnonymousClass1 anonymousClass1) {
            this(parcel);
        }

        SliderState(Parcelable superState) {
            super(superState);
        }

        private SliderState(Parcel source) {
            super(source);
            this.valueFrom = source.readFloat();
            this.valueTo = source.readFloat();
            this.thumbPosition = source.readFloat();
            this.stepSize = source.readFloat();
            source.readFloatArray(this.ticksCoordinates);
            this.hasFocus = source.createBooleanArray()[0];
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            super.writeToParcel(dest, flags);
            dest.writeFloat(this.valueFrom);
            dest.writeFloat(this.valueTo);
            dest.writeFloat(this.thumbPosition);
            dest.writeFloat(this.stepSize);
            dest.writeFloatArray(this.ticksCoordinates);
            dest.writeBooleanArray(new boolean[]{this.hasFocus});
        }
    }
}
