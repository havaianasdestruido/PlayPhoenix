package com.android.ex.editstyledtext;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.text.Editable;
import android.text.Html;
import android.text.Layout;
import android.text.NoCopySpan;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.CharacterStyle;
import android.text.style.DynamicDrawableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.ParagraphStyle;
import android.text.style.QuoteSpan;
import android.util.Log;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public class EditStyledText extends EditText {
    public EditStyledText(android.content.Context context) { super(context); }
    public EditStyledText(android.content.Context context, android.util.AttributeSet attrs) { super(context, attrs); }
    private static final NoCopySpan.Concrete SELECTING = new NoCopySpan.Concrete();
    private static CharSequence STR_CLEARSTYLES;
    private static CharSequence STR_HORIZONTALLINE;
    private static CharSequence STR_PASTE;
    private StyledTextConverter mConverter;
    private Drawable mDefaultBackground;
    private StyledTextDialog mDialog;
    private ArrayList<EditStyledTextNotifier> mESTNotifiers;
    private InputConnection mInputConnection;
    private EditorManager mManager;
    private float mPaddingScale;

    /* loaded from: classes.dex */
    public interface EditStyledTextNotifier {
        boolean isButtonsFocused();

        void onStateChanged(int mode, int state);

        boolean sendOnTouchEvent(MotionEvent event);
    }

    /* loaded from: classes.dex */
    public interface StyledTextHtmlConverter {
        Spanned fromHtml(String source, Html.ImageGetter imageGetter, Html.TagHandler tagHandler);

        String toHtml(Spanned text, boolean escapeNonAsciiChar);

        String toHtml(Spanned text, boolean escapeNonAsciiChar, int width, float scale);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        boolean onTouchEvent;
        if (event.getAction() == 1) {
            cancelLongPress();
            boolean isEditting = isEditting();
            if (!isEditting) {
                onStartEdit();
            }
            int selectionStart = Selection.getSelectionStart(getText());
            int selectionEnd = Selection.getSelectionEnd(getText());
            onTouchEvent = super.onTouchEvent(event);
            if (isFocused() && getSelectState() == 0) {
                if (isEditting) {
                    this.mManager.showSoftKey(Selection.getSelectionStart(getText()), Selection.getSelectionEnd(getText()));
                } else {
                    this.mManager.showSoftKey(selectionStart, selectionEnd);
                }
            }
            this.mManager.onCursorMoved();
            this.mManager.unsetTextComposingMask();
        } else {
            onTouchEvent = super.onTouchEvent(event);
        }
        sendOnTouchEvent(event);
        return onTouchEvent;
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedStyledTextState savedStyledTextState = new SavedStyledTextState(super.onSaveInstanceState());
        savedStyledTextState.mBackgroundColor = this.mManager.getBackgroundColor();
        return savedStyledTextState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        if (!(state instanceof SavedStyledTextState)) {
            super.onRestoreInstanceState(state);
            return;
        }
        SavedStyledTextState savedStyledTextState = (SavedStyledTextState) state;
        super.onRestoreInstanceState(savedStyledTextState.getSuperState());
        setBackgroundColor(savedStyledTextState.mBackgroundColor);
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        EditorManager editorManager = this.mManager;
        if (editorManager != null) {
            editorManager.onRefreshStyles();
        }
    }

    @Override // android.widget.TextView
    public boolean onTextContextMenuItem(int id) {
        boolean z = getSelectionStart() != getSelectionEnd();
        switch (id) {
            case 16776961:
                onInsertHorizontalLine();
                return true;
            case 16776962:
                onClearStyles();
                return true;
            case 16776963:
                onStartEdit();
                return true;
            case 16776964:
                onEndEdit();
                return true;
            default:
                switch (id) {
                    case 16908319:
                        onStartSelectAll();
                        return true;
                    case 16908320:
                        if (z) {
                            onStartCut();
                        } else {
                            this.mManager.onStartSelectAll(false);
                            onStartCut();
                        }
                        return true;
                    case 16908321:
                        if (z) {
                            onStartCopy();
                        } else {
                            this.mManager.onStartSelectAll(false);
                            onStartCopy();
                        }
                        return true;
                    case 16908322:
                        onStartPaste();
                        return true;
                    default:
                        switch (id) {
                            case 16908328:
                                onStartSelect();
                                this.mManager.blockSoftKey();
                                break;
                            case 16908329:
                                onFixSelectedItem();
                                break;
                        }
                        return super.onTextContextMenuItem(id);
                }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onCreateContextMenu(ContextMenu menu) {
        CharSequence charSequence;
        super.onCreateContextMenu(menu);
        MenuHandler menuHandler = new MenuHandler();
        CharSequence charSequence2 = STR_HORIZONTALLINE;
        if (charSequence2 != null) {
            menu.add(0, 16776961, 0, charSequence2).setOnMenuItemClickListener(menuHandler);
        }
        if (isStyledText() && (charSequence = STR_CLEARSTYLES) != null) {
            menu.add(0, 16776962, 0, charSequence).setOnMenuItemClickListener(menuHandler);
        }
        if (this.mManager.canPaste()) {
            menu.add(0, 16908322, 0, STR_PASTE).setOnMenuItemClickListener(menuHandler).setAlphabeticShortcut('v');
        }
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence text, int start, int before, int after) {
        EditorManager editorManager = this.mManager;
        if (editorManager != null) {
            editorManager.updateSpanNextToCursor(getText(), start, before, after);
            this.mManager.updateSpanPreviousFromCursor(getText(), start, before, after);
            if (after > before) {
                this.mManager.setTextComposingMask(start, start + after);
            } else if (before < after) {
                this.mManager.unsetTextComposingMask();
            }
            if (this.mManager.isWaitInput()) {
                if (after > before) {
                    this.mManager.onCursorMoved();
                    onFixSelectedItem();
                } else if (after < before) {
                    this.mManager.onAction(22);
                }
            }
        }
        super.onTextChanged(text, start, before, after);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo outAttrs) {
        StyledTextInputConnection styledTextInputConnection = new StyledTextInputConnection(super.onCreateInputConnection(outAttrs), this);
        this.mInputConnection = styledTextInputConnection;
        return styledTextInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean focused, int direction, Rect previouslyFocusedRect) {
        super.onFocusChanged(focused, direction, previouslyFocusedRect);
        if (focused) {
            onStartEdit();
        } else if (!isButtonsFocused()) {
            onEndEdit();
        }
    }

    public void setStyledTextHtmlConverter(StyledTextHtmlConverter html) {
        this.mConverter.setStyledTextHtmlConverter(html);
    }

    private void sendOnTouchEvent(MotionEvent event) {
        ArrayList<EditStyledTextNotifier> arrayList = this.mESTNotifiers;
        if (arrayList != null) {
            Iterator<EditStyledTextNotifier> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().sendOnTouchEvent(event);
            }
        }
    }

    public boolean isButtonsFocused() {
        ArrayList<EditStyledTextNotifier> arrayList = this.mESTNotifiers;
        boolean z = false;
        if (arrayList != null) {
            Iterator<EditStyledTextNotifier> it = arrayList.iterator();
            while (it.hasNext()) {
                z |= it.next().isButtonsFocused();
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyStateChanged(int mode, int state) {
        ArrayList<EditStyledTextNotifier> arrayList = this.mESTNotifiers;
        if (arrayList != null) {
            Iterator<EditStyledTextNotifier> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onStateChanged(mode, state);
            }
        }
    }

    public void onStartEdit() {
        this.mManager.onAction(20);
    }

    public void onEndEdit() {
        this.mManager.onAction(21);
    }

    public void onStartCopy() {
        this.mManager.onAction(1);
    }

    public void onStartCut() {
        this.mManager.onAction(7);
    }

    public void onStartPaste() {
        this.mManager.onAction(2);
    }

    public void onStartSelect() {
        this.mManager.onStartSelect(true);
    }

    public void onStartSelectAll() {
        this.mManager.onStartSelectAll(true);
    }

    public void onFixSelectedItem() {
        this.mManager.onFixSelectedItem();
    }

    public void onInsertHorizontalLine() {
        this.mManager.onAction(12);
    }

    public void onClearStyles() {
        this.mManager.onClearStyles();
    }

    private void onRefreshStyles() {
        this.mManager.onRefreshStyles();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRefreshZeoWidthChar() {
        this.mManager.onRefreshZeoWidthChar();
    }

    public void setItemSize(int size) {
        this.mManager.setItemSize(size, true);
    }

    public void setItemColor(int color) {
        this.mManager.setItemColor(color, true);
    }

    public void setAlignment(Layout.Alignment align) {
        this.mManager.setAlignment(align);
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        if (color != 16777215) {
            super.setBackgroundColor(color);
        } else {
            setBackgroundDrawable(this.mDefaultBackground);
        }
        this.mManager.setBackgroundColor(color);
        onRefreshStyles();
    }

    public void setMarquee(int marquee) {
        this.mManager.setMarquee(marquee);
    }

    public void setHtml(String html) {
        this.mConverter.SetHtml(html);
    }

    public void setBuilder(AlertDialog.Builder builder) {
        this.mDialog.setBuilder(builder);
    }

    public boolean isEditting() {
        return this.mManager.isEditting();
    }

    public boolean isStyledText() {
        return this.mManager.isStyledText();
    }

    public boolean isSoftKeyBlocked() {
        return this.mManager.isSoftKeyBlocked();
    }

    public int getEditMode() {
        return this.mManager.getEditMode();
    }

    public int getSelectState() {
        return this.mManager.getSelectState();
    }

    public String getHtml() {
        return this.mConverter.getHtml(true);
    }

    public String getPreviewHtml() {
        return this.mConverter.getPreviewHtml();
    }

    public int getBackgroundColor() {
        return this.mManager.getBackgroundColor();
    }

    public EditorManager getEditStyledTextManager() {
        return this.mManager;
    }

    public int getForegroundColor(int pos) {
        if (pos < 0 || pos > getText().length()) {
            return -16777216;
        }
        ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) getText().getSpans(pos, pos, ForegroundColorSpan.class);
        if (foregroundColorSpanArr.length <= 0) {
            return -16777216;
        }
        return foregroundColorSpanArr[0].getForegroundColor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getPaddingScale() {
        if (this.mPaddingScale <= 0.0f) {
            this.mPaddingScale = getContext().getResources().getDisplayMetrics().density;
        }
        return this.mPaddingScale;
    }

    private int dipToPx(int dip) {
        if (this.mPaddingScale <= 0.0f) {
            this.mPaddingScale = getContext().getResources().getDisplayMetrics().density;
        }
        double paddingScale = dip * getPaddingScale();
        Double.isNaN(paddingScale);
        return (int) (paddingScale + 0.5d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getMaxImageWidthDip() {
        return 300;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getMaxImageWidthPx() {
        return dipToPx(300);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void startSelecting(View view, Spannable content) {
        content.setSpan(SELECTING, 0, 0, 16777233);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void stopSelecting(View view, Spannable content) {
        content.removeSpan(SELECTING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class EditorManager {
        private EditModeActions mActions;
        private int mBackgroundColor;
        private int mColorWaitInput;
        private BackgroundColorSpan mComposingTextMask;
        private SpannableStringBuilder mCopyBuffer;
        private int mCurEnd;
        private int mCurStart;
        private EditStyledText mEST;
        private boolean mEditFlag;
        private boolean mKeepNonLineSpan;
        private int mMode;
        private int mSizeWaitInput;
        private SoftKeyReceiver mSkr;
        private boolean mSoftKeyBlockFlag;
        private int mState;
        private boolean mTextIsFinishedFlag;
        private boolean mWaitInputFlag;
        final /* synthetic */ EditStyledText this$0;

        public void onAction(int mode) {
            onAction(mode, true);
        }

        public void onAction(int mode, boolean notifyStateChanged) {
            this.mActions.onAction(mode);
            if (notifyStateChanged) {
                this.mEST.notifyStateChanged(this.mMode, this.mState);
            }
        }

        public void onStartSelect(boolean notifyStateChanged) {
            Log.d("EditStyledText.EditorManager", "--- onClickSelect");
            this.mMode = 5;
            if (this.mState == 0) {
                this.mActions.onSelectAction();
            } else {
                unsetSelect();
                this.mActions.onSelectAction();
            }
            if (notifyStateChanged) {
                this.mEST.notifyStateChanged(this.mMode, this.mState);
            }
        }

        public void onCursorMoved() {
            Log.d("EditStyledText.EditorManager", "--- onClickView");
            int i = this.mState;
            if (i == 1 || i == 2) {
                this.mActions.onSelectAction();
                this.mEST.notifyStateChanged(this.mMode, this.mState);
            }
        }

        public void onStartSelectAll(boolean notifyStateChanged) {
            Log.d("EditStyledText.EditorManager", "--- onClickSelectAll");
            handleSelectAll();
            if (notifyStateChanged) {
                this.mEST.notifyStateChanged(this.mMode, this.mState);
            }
        }

        public void onFixSelectedItem() {
            Log.d("EditStyledText.EditorManager", "--- onFixSelectedItem");
            fixSelectionAndDoNextAction();
            this.mEST.notifyStateChanged(this.mMode, this.mState);
        }

        public void onClearStyles() {
            this.mActions.onAction(14);
        }

        public void onRefreshZeoWidthChar() {
            Editable text = this.mEST.getText();
            int i = 0;
            while (i < text.length()) {
                if (text.charAt(i) == 8288) {
                    text.replace(i, i + 1, "");
                    i--;
                }
                i++;
            }
        }

        public void onRefreshStyles() {
            Log.d("EditStyledText.EditorManager", "--- onRefreshStyles");
            Editable text = this.mEST.getText();
            int length = text.length();
            int width = this.mEST.getWidth();
            EditStyledTextSpans.HorizontalLineSpan[] horizontalLineSpanArr = (EditStyledTextSpans.HorizontalLineSpan[]) text.getSpans(0, length, EditStyledTextSpans.HorizontalLineSpan.class);
            for (EditStyledTextSpans.HorizontalLineSpan horizontalLineSpan : horizontalLineSpanArr) {
                horizontalLineSpan.resetWidth(width);
            }
            for (EditStyledTextSpans.MarqueeSpan marqueeSpan : (EditStyledTextSpans.MarqueeSpan[]) text.getSpans(0, length, EditStyledTextSpans.MarqueeSpan.class)) {
                marqueeSpan.resetColor(this.mEST.getBackgroundColor());
            }
            if (horizontalLineSpanArr.length > 0) {
                char charAt = text.charAt(0);
                StringBuilder sb = new StringBuilder(1);
                sb.append(charAt);
                text.replace(0, 1, sb.toString());
            }
        }

        public void setBackgroundColor(int color) {
            this.mBackgroundColor = color;
        }

        public void setItemSize(int size, boolean reset) {
            Log.d("EditStyledText.EditorManager", "--- setItemSize");
            if (isWaitingNextAction()) {
                this.mSizeWaitInput = size;
                return;
            }
            int i = this.mState;
            if (i == 2 || i == 3) {
                if (size > 0) {
                    changeSizeSelectedText(size);
                }
                if (reset) {
                    resetEdit();
                }
            }
        }

        public void setItemColor(int color, boolean reset) {
            Log.d("EditStyledText.EditorManager", "--- setItemColor");
            if (isWaitingNextAction()) {
                this.mColorWaitInput = color;
                return;
            }
            int i = this.mState;
            if (i == 2 || i == 3) {
                if (color != 16777215) {
                    changeColorSelectedText(color);
                }
                if (reset) {
                    resetEdit();
                }
            }
        }

        public void setAlignment(Layout.Alignment align) {
            int i = this.mState;
            if (i == 2 || i == 3) {
                changeAlign(align);
                resetEdit();
            }
        }

        public void setMarquee(int marquee) {
            int i = this.mState;
            if (i == 2 || i == 3) {
                addMarquee(marquee);
                resetEdit();
            }
        }

        public void setTextComposingMask(int start, int end) {
            int foregroundColor;
            StringBuilder sb = new StringBuilder(48);
            sb.append("--- setTextComposingMask:");
            sb.append(start);
            sb.append(",");
            sb.append(end);
            Log.d("EditStyledText", sb.toString());
            int min = Math.min(start, end);
            int max = Math.max(start, end);
            if (!isWaitInput() || (foregroundColor = this.mColorWaitInput) == 16777215) {
                foregroundColor = this.mEST.getForegroundColor(min);
            }
            int backgroundColor = this.mEST.getBackgroundColor();
            String hexString = Integer.toHexString(foregroundColor);
            String hexString2 = Integer.toHexString(backgroundColor);
            boolean isWaitInput = isWaitInput();
            int i = this.mMode;
            StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + 30 + String.valueOf(hexString2).length());
            sb2.append("--- fg:");
            sb2.append(hexString);
            sb2.append(",bg:");
            sb2.append(hexString2);
            sb2.append(",");
            sb2.append(isWaitInput);
            sb2.append(",,");
            sb2.append(i);
            Log.d("EditStyledText", sb2.toString());
            if (foregroundColor == backgroundColor) {
                int i2 = Integer.MIN_VALUE | (((-16777216) | backgroundColor) ^ (-1));
                BackgroundColorSpan backgroundColorSpan = this.mComposingTextMask;
                if (backgroundColorSpan == null || backgroundColorSpan.getBackgroundColor() != i2) {
                    this.mComposingTextMask = new BackgroundColorSpan(i2);
                }
                this.mEST.getText().setSpan(this.mComposingTextMask, min, max, 33);
            }
        }

        public void unsetTextComposingMask() {
            Log.d("EditStyledText", "--- unsetTextComposingMask");
            if (this.mComposingTextMask != null) {
                this.mEST.getText().removeSpan(this.mComposingTextMask);
                this.mComposingTextMask = null;
            }
        }

        public boolean isEditting() {
            return this.mEditFlag;
        }

        public boolean isStyledText() {
            Editable text = this.mEST.getText();
            int length = text.length();
            return ((ParagraphStyle[]) text.getSpans(0, length, ParagraphStyle.class)).length > 0 || ((QuoteSpan[]) text.getSpans(0, length, QuoteSpan.class)).length > 0 || ((CharacterStyle[]) text.getSpans(0, length, CharacterStyle.class)).length > 0 || this.mBackgroundColor != 16777215;
        }

        public boolean isSoftKeyBlocked() {
            return this.mSoftKeyBlockFlag;
        }

        public boolean isWaitInput() {
            return this.mWaitInputFlag;
        }

        public int getBackgroundColor() {
            return this.mBackgroundColor;
        }

        public int getEditMode() {
            return this.mMode;
        }

        public int getSelectState() {
            return this.mState;
        }

        public void updateSpanPreviousFromCursor(Editable txt, int start, int before, int after) {
            int findLineEnd;
            int i = before;
            StringBuilder sb = new StringBuilder(54);
            sb.append("updateSpanPrevious:");
            sb.append(start);
            sb.append(",");
            sb.append(i);
            sb.append(",");
            sb.append(after);
            Log.d("EditStyledText.EditorManager", sb.toString());
            int i2 = start + after;
            int min = Math.min(start, i2);
            int max = Math.max(start, i2);
            Object[] spans = txt.getSpans(min, min, Object.class);
            int length = spans.length;
            int i3 = 0;
            while (i3 < length) {
                Object obj = spans[i3];
                if ((obj instanceof ForegroundColorSpan) || (obj instanceof AbsoluteSizeSpan) || (obj instanceof EditStyledTextSpans.MarqueeSpan) || (obj instanceof AlignmentSpan)) {
                    int spanStart = txt.getSpanStart(obj);
                    int spanEnd = txt.getSpanEnd(obj);
                    String valueOf = String.valueOf(obj.getClass());
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 21);
                    sb2.append("spantype:");
                    sb2.append(valueOf);
                    sb2.append(",");
                    sb2.append(spanStart);
                    Log.d("EditStyledText.EditorManager", sb2.toString());
                    if ((obj instanceof EditStyledTextSpans.MarqueeSpan) || (obj instanceof AlignmentSpan)) {
                        findLineEnd = findLineEnd(this.mEST.getText(), max);
                    } else if (!this.mKeepNonLineSpan) {
                        findLineEnd = max;
                    } else {
                        findLineEnd = spanEnd;
                    }
                    if (spanEnd < findLineEnd) {
                        Log.d("EditStyledText.EditorManager", "updateSpanPrevious: extend span");
                        txt.setSpan(obj, spanStart, findLineEnd, 33);
                    }
                } else if (obj instanceof EditStyledTextSpans.HorizontalLineSpan) {
                    int spanStart2 = txt.getSpanStart(obj);
                    int spanEnd2 = txt.getSpanEnd(obj);
                    if (i > after) {
                        txt.replace(spanStart2, spanEnd2, "");
                        txt.removeSpan(obj);
                    } else if (spanEnd2 == i2 && i2 < txt.length() && this.mEST.getText().charAt(i2) != '\n') {
                        this.mEST.getText().insert(i2, "\n");
                    }
                }
                i3++;
                i = before;
            }
        }

        public void updateSpanNextToCursor(Editable txt, int start, int before, int after) {
            Object[] objArr;
            int i;
            StringBuilder sb = new StringBuilder(50);
            sb.append("updateSpanNext:");
            sb.append(start);
            sb.append(",");
            sb.append(before);
            sb.append(",");
            sb.append(after);
            Log.d("EditStyledText.EditorManager", sb.toString());
            int i2 = start + after;
            int min = Math.min(start, i2);
            int max = Math.max(start, i2);
            Object[] spans = txt.getSpans(max, max, Object.class);
            int length = spans.length;
            int i3 = 0;
            while (i3 < length) {
                Object obj = spans[i3];
                boolean z = obj instanceof EditStyledTextSpans.MarqueeSpan;
                if (z || (obj instanceof AlignmentSpan)) {
                    int spanStart = txt.getSpanStart(obj);
                    int spanEnd = txt.getSpanEnd(obj);
                    String valueOf = String.valueOf(obj.getClass());
                    objArr = spans;
                    i = i2;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 21);
                    sb2.append("spantype:");
                    sb2.append(valueOf);
                    sb2.append(",");
                    sb2.append(spanEnd);
                    Log.d("EditStyledText.EditorManager", sb2.toString());
                    if (((z || (obj instanceof AlignmentSpan)) ? findLineStart(this.mEST.getText(), min) : min) < spanStart && before > after) {
                        txt.removeSpan(obj);
                    } else if (spanStart > min) {
                        txt.setSpan(obj, min, spanEnd, 33);
                    }
                } else if (!(obj instanceof EditStyledTextSpans.HorizontalLineSpan)) {
                    objArr = spans;
                    i = i2;
                } else if (txt.getSpanStart(obj) != i2 || i2 <= 0 || this.mEST.getText().charAt(i2 - 1) == '\n') {
                    objArr = spans;
                    i = i2;
                } else {
                    this.mEST.getText().insert(i2, "\n");
                    this.mEST.setSelection(i2);
                    objArr = spans;
                    i = i2;
                }
                i3++;
                spans = objArr;
                i2 = i;
            }
        }

        public boolean canPaste() {
            SpannableStringBuilder spannableStringBuilder = this.mCopyBuffer;
            return spannableStringBuilder != null && spannableStringBuilder.length() > 0 && removeImageChar(this.mCopyBuffer).length() == 0;
        }

        private void endEdit() {
            Log.d("EditStyledText.EditorManager", "--- handleCancel");
            this.mMode = 0;
            this.mState = 0;
            this.mEditFlag = false;
            this.mColorWaitInput = 16777215;
            this.mSizeWaitInput = 0;
            this.mWaitInputFlag = false;
            this.mSoftKeyBlockFlag = false;
            this.mKeepNonLineSpan = false;
            this.mTextIsFinishedFlag = false;
            unsetSelect();
            this.mEST.setOnClickListener(null);
            unblockSoftKey();
        }

        private void fixSelectionAndDoNextAction() {
            int i = this.mCurStart;
            int i2 = this.mCurEnd;
            StringBuilder sb = new StringBuilder(42);
            sb.append("--- handleComplete:");
            sb.append(i);
            sb.append(",");
            sb.append(i2);
            Log.d("EditStyledText.EditorManager", sb.toString());
            if (!this.mEditFlag) {
                return;
            }
            int i3 = this.mCurStart;
            if (i3 == this.mCurEnd) {
                StringBuilder sb2 = new StringBuilder(38);
                sb2.append("--- cancel handle complete:");
                sb2.append(i3);
                Log.d("EditStyledText.EditorManager", sb2.toString());
                resetEdit();
                return;
            }
            if (this.mState == 2) {
                this.mState = 3;
            }
            this.mActions.doNext(this.mMode);
            EditStyledText editStyledText = this.mEST;
            EditStyledText.stopSelecting(editStyledText, editStyledText.getText());
        }

        private SpannableStringBuilder removeImageChar(SpannableStringBuilder text) {
            DynamicDrawableSpan[] dynamicDrawableSpanArr;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
            for (DynamicDrawableSpan dynamicDrawableSpan : (DynamicDrawableSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), DynamicDrawableSpan.class)) {
                if ((dynamicDrawableSpan instanceof EditStyledTextSpans.HorizontalLineSpan) || (dynamicDrawableSpan instanceof EditStyledTextSpans.RescalableImageSpan)) {
                    spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(dynamicDrawableSpan), spannableStringBuilder.getSpanEnd(dynamicDrawableSpan), (CharSequence) "");
                }
            }
            return spannableStringBuilder;
        }

        private void handleSelectAll() {
            if (!this.mEditFlag) {
                return;
            }
            this.mActions.onAction(11);
        }

        private void resetEdit() {
            endEdit();
            this.mEditFlag = true;
            this.mEST.notifyStateChanged(this.mMode, this.mState);
        }

        private void unsetSelect() {
            Log.d("EditStyledText.EditorManager", "--- offSelect");
            EditStyledText editStyledText = this.mEST;
            EditStyledText.stopSelecting(editStyledText, editStyledText.getText());
            int selectionStart = this.mEST.getSelectionStart();
            this.mEST.setSelection(selectionStart, selectionStart);
            this.mState = 0;
        }

        private boolean isWaitingNextAction() {
            int i = this.mCurStart;
            int i2 = this.mCurEnd;
            int i3 = this.mState;
            StringBuilder sb = new StringBuilder(51);
            sb.append("--- waitingNext:");
            sb.append(i);
            sb.append(",");
            sb.append(i2);
            sb.append(",");
            sb.append(i3);
            Log.d("EditStyledText.EditorManager", sb.toString());
            if (this.mCurStart == this.mCurEnd && this.mState == 3) {
                waitSelection();
                return true;
            }
            resumeSelection();
            return false;
        }

        private void waitSelection() {
            Log.d("EditStyledText.EditorManager", "--- waitSelection");
            this.mWaitInputFlag = true;
            if (this.mCurStart == this.mCurEnd) {
                this.mState = 1;
            } else {
                this.mState = 2;
            }
            EditStyledText editStyledText = this.mEST;
            EditStyledText.startSelecting(editStyledText, editStyledText.getText());
        }

        private void resumeSelection() {
            Log.d("EditStyledText.EditorManager", "--- resumeSelection");
            this.mWaitInputFlag = false;
            this.mState = 3;
            EditStyledText editStyledText = this.mEST;
            EditStyledText.stopSelecting(editStyledText, editStyledText.getText());
        }

        private void setStyledTextSpan(Object span, int start, int end) {
            int i = this.mMode;
            StringBuilder sb = new StringBuilder(57);
            sb.append("--- setStyledTextSpan:");
            sb.append(i);
            sb.append(",");
            sb.append(start);
            sb.append(",");
            sb.append(end);
            Log.d("EditStyledText.EditorManager", sb.toString());
            int min = Math.min(start, end);
            int max = Math.max(start, end);
            this.mEST.getText().setSpan(span, min, max, 33);
            Selection.setSelection(this.mEST.getText(), max);
        }

        private void setLineStyledTextSpan(Object span) {
            int min = Math.min(this.mCurStart, this.mCurEnd);
            int max = Math.max(this.mCurStart, this.mCurEnd);
            int selectionStart = this.mEST.getSelectionStart();
            int findLineStart = findLineStart(this.mEST.getText(), min);
            int findLineEnd = findLineEnd(this.mEST.getText(), max);
            if (findLineStart == findLineEnd) {
                this.mEST.getText().insert(findLineEnd, "\n");
                setStyledTextSpan(span, findLineStart, findLineEnd + 1);
            } else {
                setStyledTextSpan(span, findLineStart, findLineEnd);
            }
            Selection.setSelection(this.mEST.getText(), selectionStart);
        }

        private void changeSizeSelectedText(int size) {
            if (this.mCurStart != this.mCurEnd) {
                setStyledTextSpan(new AbsoluteSizeSpan(size), this.mCurStart, this.mCurEnd);
            } else {
                Log.e("EditStyledText.EditorManager", "---changeSize: Size of the span is zero");
            }
        }

        private void changeColorSelectedText(int color) {
            if (this.mCurStart != this.mCurEnd) {
                setStyledTextSpan(new ForegroundColorSpan(color), this.mCurStart, this.mCurEnd);
            } else {
                Log.e("EditStyledText.EditorManager", "---changeColor: Size of the span is zero");
            }
        }

        private void changeAlign(Layout.Alignment align) {
            setLineStyledTextSpan(new AlignmentSpan.Standard(align));
        }

        private void addMarquee(int marquee) {
            StringBuilder sb = new StringBuilder(26);
            sb.append("--- addMarquee:");
            sb.append(marquee);
            Log.d("EditStyledText.EditorManager", sb.toString());
            setLineStyledTextSpan(new EditStyledTextSpans.MarqueeSpan(marquee, this.mEST.getBackgroundColor()));
        }

        private int findLineStart(Editable text, int current) {
            int i = current;
            while (i > 0 && text.charAt(i - 1) != '\n') {
                i--;
            }
            int length = text.length();
            StringBuilder sb = new StringBuilder(53);
            sb.append("--- findLineStart:");
            sb.append(current);
            sb.append(",");
            sb.append(length);
            sb.append(",");
            sb.append(i);
            Log.d("EditStyledText.EditorManager", sb.toString());
            return i;
        }

        private int findLineEnd(Editable text, int current) {
            int i = current;
            while (true) {
                if (i >= text.length()) {
                    break;
                } else if (text.charAt(i) != '\n') {
                    i++;
                } else {
                    i++;
                    break;
                }
            }
            int length = text.length();
            StringBuilder sb = new StringBuilder(51);
            sb.append("--- findLineEnd:");
            sb.append(current);
            sb.append(",");
            sb.append(length);
            sb.append(",");
            sb.append(i);
            Log.d("EditStyledText.EditorManager", sb.toString());
            return i;
        }

        public void showSoftKey(int oldSelStart, int oldSelEnd) {
            Log.d("EditStyledText.EditorManager", "--- showsoftkey");
            if (!this.mEST.isFocused() || isSoftKeyBlocked()) {
                return;
            }
            this.mSkr.mNewStart = Selection.getSelectionStart(this.mEST.getText());
            this.mSkr.mNewEnd = Selection.getSelectionEnd(this.mEST.getText());
            if (((InputMethodManager) this.this$0.getContext().getSystemService("input_method")).showSoftInput(this.mEST, 0, this.mSkr) && this.mSkr != null) {
                Selection.setSelection(this.this$0.getText(), oldSelStart, oldSelEnd);
            }
        }

        public void hideSoftKey() {
            Log.d("EditStyledText.EditorManager", "--- hidesoftkey");
            if (!this.mEST.isFocused()) {
                return;
            }
            this.mSkr.mNewStart = Selection.getSelectionStart(this.mEST.getText());
            this.mSkr.mNewEnd = Selection.getSelectionEnd(this.mEST.getText());
            ((InputMethodManager) this.mEST.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.mEST.getWindowToken(), 0, this.mSkr);
        }

        public void blockSoftKey() {
            Log.d("EditStyledText.EditorManager", "--- blockSoftKey:");
            hideSoftKey();
            this.mSoftKeyBlockFlag = true;
        }

        public void unblockSoftKey() {
            Log.d("EditStyledText.EditorManager", "--- unblockSoftKey:");
            this.mSoftKeyBlockFlag = false;
        }
    }

    /* loaded from: classes.dex */
    private class StyledTextConverter {
        private EditStyledText mEST;
        private StyledTextHtmlConverter mHtml;
        final /* synthetic */ EditStyledText this$0;

        public void setStyledTextHtmlConverter(StyledTextHtmlConverter html) {
            this.mHtml = html;
        }

        public String getHtml(boolean escapeFlag) {
            this.mEST.clearComposingText();
            this.mEST.onRefreshZeoWidthChar();
            String html = this.mHtml.toHtml(this.mEST.getText(), escapeFlag);
            String valueOf = String.valueOf(html);
            Log.d("EditStyledText", valueOf.length() != 0 ? "--- getHtml:".concat(valueOf) : new String("--- getHtml:"));
            return html;
        }

        public String getPreviewHtml() {
            this.mEST.clearComposingText();
            this.mEST.onRefreshZeoWidthChar();
            String html = this.mHtml.toHtml(this.mEST.getText(), true, this.this$0.getMaxImageWidthDip(), this.this$0.getPaddingScale());
            int backgroundColor = this.mEST.getBackgroundColor();
            String format = String.format("<body bgcolor=\"#%02X%02X%02X\">%s</body>", Integer.valueOf(Color.red(backgroundColor)), Integer.valueOf(Color.green(backgroundColor)), Integer.valueOf(Color.blue(backgroundColor)), html);
            int width = this.mEST.getWidth();
            StringBuilder sb = new StringBuilder(String.valueOf(format).length() + 31);
            sb.append("--- getPreviewHtml:");
            sb.append(format);
            sb.append(",");
            sb.append(width);
            Log.d("EditStyledText", sb.toString());
            return format;
        }

        public void SetHtml(String html) {
            this.mEST.setText(this.mHtml.fromHtml(html, new Html.ImageGetter() { // from class: com.android.ex.editstyledtext.EditStyledText.StyledTextConverter.1
                @Override // android.text.Html.ImageGetter
                public Drawable getDrawable(String src) {
                    Bitmap decodeStream;
                    String valueOf = String.valueOf(src);
                    Log.d("EditStyledText", valueOf.length() != 0 ? "--- sethtml: src=".concat(valueOf) : new String("--- sethtml: src="));
                    if (src.startsWith("content://")) {
                        Uri parse = Uri.parse(src);
                        try {
                            System.gc();
                            InputStream openInputStream = StyledTextConverter.this.mEST.getContext().getContentResolver().openInputStream(parse);
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeStream(openInputStream, null, options);
                            openInputStream.close();
                            InputStream openInputStream2 = StyledTextConverter.this.mEST.getContext().getContentResolver().openInputStream(parse);
                            int i = options.outWidth;
                            int i2 = options.outHeight;
                            if (options.outWidth > StyledTextConverter.this.this$0.getMaxImageWidthPx()) {
                                i = StyledTextConverter.this.this$0.getMaxImageWidthPx();
                                i2 = (i2 * StyledTextConverter.this.this$0.getMaxImageWidthPx()) / options.outWidth;
                                decodeStream = BitmapFactory.decodeStream(openInputStream2, new Rect(0, 0, i, i2), null);
                            } else {
                                decodeStream = BitmapFactory.decodeStream(openInputStream2);
                            }
                            BitmapDrawable bitmapDrawable = new BitmapDrawable(StyledTextConverter.this.mEST.getContext().getResources(), decodeStream);
                            bitmapDrawable.setBounds(0, 0, i, i2);
                            openInputStream2.close();
                            return bitmapDrawable;
                        } catch (Exception e) {
                            String valueOf2 = String.valueOf(parse);
                            StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 39);
                            sb.append("--- set html: Failed to loaded content ");
                            sb.append(valueOf2);
                            Log.e("EditStyledText", sb.toString(), e);
                            return null;
                        } catch (OutOfMemoryError e2) {
                            Log.e("EditStyledText", "OutOfMemoryError");
                            StyledTextConverter.this.mEST.setHint(5);
                            return null;
                        }
                    }
                    return null;
                }
            }, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class SoftKeyReceiver extends ResultReceiver {
        public SoftKeyReceiver(android.os.Handler handler) { super(handler); }
        EditStyledText mEST;
        int mNewEnd;
        int mNewStart;

        @Override // android.os.ResultReceiver
        protected void onReceiveResult(int resultCode, Bundle resultData) {
            if (resultCode != 2) {
                Selection.setSelection(this.mEST.getText(), this.mNewStart, this.mNewEnd);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class SavedStyledTextState extends View.BaseSavedState {
        public int mBackgroundColor;

        SavedStyledTextState(Parcelable superState) {
            super(superState);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            super.writeToParcel(out, flags);
            out.writeInt(this.mBackgroundColor);
        }

        public String toString() {
            String hexString = Integer.toHexString(System.identityHashCode(this));
            int i = this.mBackgroundColor;
            StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 47);
            sb.append("EditStyledText.SavedState{");
            sb.append(hexString);
            sb.append(" bgcolor=");
            sb.append(i);
            sb.append("}");
            return sb.toString();
        }
    }

    /* loaded from: classes.dex */
    private static class StyledTextDialog {
        private AlertDialog.Builder mBuilder;

        public void setBuilder(AlertDialog.Builder builder) {
            this.mBuilder = builder;
        }
    }

    /* loaded from: classes.dex */
    private class MenuHandler implements MenuItem.OnMenuItemClickListener {
        private MenuHandler() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem item) {
            return EditStyledText.this.onTextContextMenuItem(item.getItemId());
        }
    }

    /* loaded from: classes.dex */
    public static class StyledTextInputConnection extends InputConnectionWrapper {
        EditStyledText mEST;

        public StyledTextInputConnection(InputConnection target, EditStyledText est) {
            super(target, true);
            this.mEST = est;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean commitText(CharSequence text, int newCursorPosition) {
            Log.d("EditStyledText", "--- commitText:");
            this.mEST.mManager.unsetTextComposingMask();
            return super.commitText(text, newCursorPosition);
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean finishComposingText() {
            Log.d("EditStyledText", "--- finishcomposing:");
            if (!this.mEST.isSoftKeyBlocked() && !this.mEST.isButtonsFocused() && !this.mEST.isEditting()) {
                this.mEST.onEndEdit();
            }
            return super.finishComposingText();
        }
    }

    /* loaded from: classes.dex */
    public static class EditStyledTextSpans {

        /* loaded from: classes.dex */
        public static class HorizontalLineSpan extends DynamicDrawableSpan {
            HorizontalLineDrawable mDrawable;

            @Override // android.text.style.DynamicDrawableSpan
            public Drawable getDrawable() {
                return this.mDrawable;
            }

            public void resetWidth(int width) {
                this.mDrawable.renewBounds(width);
            }
        }

        /* loaded from: classes.dex */
        public static class MarqueeSpan extends CharacterStyle {
            private int mMarqueeColor;
            private int mType;

            public MarqueeSpan(int type, int bgc) {
                this.mType = type;
                checkType(type);
                this.mMarqueeColor = getMarqueeColor(type, bgc);
            }

            public void resetColor(int bgc) {
                this.mMarqueeColor = getMarqueeColor(this.mType, bgc);
            }

            private int getMarqueeColor(int type, int bgc) {
                int alpha = Color.alpha(bgc);
                int red = Color.red(bgc);
                int green = Color.green(bgc);
                int blue = Color.blue(bgc);
                if (alpha == 0) {
                    alpha = 128;
                }
                if (type == 0) {
                    red = red > 128 ? red / 2 : (255 - red) / 2;
                } else if (type != 1) {
                    if (type != 2) {
                        Log.e("EditStyledText", "--- getMarqueeColor: got illigal marquee ID.");
                        return 16777215;
                    }
                    return 16777215;
                } else {
                    green = green > 128 ? green / 2 : (255 - green) / 2;
                }
                return Color.argb(alpha, red, green, blue);
            }

            private boolean checkType(int type) {
                if (type == 0 || type == 1) {
                    return true;
                }
                Log.e("EditStyledTextSpan", "--- Invalid type of MarqueeSpan");
                return false;
            }

            @Override // android.text.style.CharacterStyle
            public void updateDrawState(TextPaint tp) {
                tp.bgColor = this.mMarqueeColor;
            }
        }

        /* loaded from: classes.dex */
        public static class RescalableImageSpan extends ImageSpan {
        public RescalableImageSpan(android.graphics.drawable.Drawable d) { super(d); }
            private final int MAXWIDTH;
            Uri mContentUri;
            private Context mContext;
            private Drawable mDrawable;
            public int mIntrinsicHeight;
            public int mIntrinsicWidth;

            @Override // android.text.style.ImageSpan, android.text.style.DynamicDrawableSpan
            public Drawable getDrawable() {
                Bitmap decodeStream;
                Drawable drawable = this.mDrawable;
                if (drawable != null) {
                    return drawable;
                }
                if (this.mContentUri != null) {
                    System.gc();
                    try {
                        InputStream openInputStream = this.mContext.getContentResolver().openInputStream(this.mContentUri);
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeStream(openInputStream, null, options);
                        openInputStream.close();
                        InputStream openInputStream2 = this.mContext.getContentResolver().openInputStream(this.mContentUri);
                        int i = options.outWidth;
                        int i2 = options.outHeight;
                        this.mIntrinsicWidth = i;
                        this.mIntrinsicHeight = i2;
                        if (options.outWidth > this.MAXWIDTH) {
                            i = this.MAXWIDTH;
                            i2 = (i2 * this.MAXWIDTH) / options.outWidth;
                            decodeStream = BitmapFactory.decodeStream(openInputStream2, new Rect(0, 0, i, i2), null);
                        } else {
                            decodeStream = BitmapFactory.decodeStream(openInputStream2);
                        }
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(this.mContext.getResources(), decodeStream);
                        this.mDrawable = bitmapDrawable;
                        bitmapDrawable.setBounds(0, 0, i, i2);
                        openInputStream2.close();
                    } catch (Exception e) {
                        String valueOf = String.valueOf(this.mContentUri);
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 25);
                        sb.append("Failed to loaded content ");
                        sb.append(valueOf);
                        Log.e("EditStyledTextSpan", sb.toString(), e);
                        return null;
                    } catch (OutOfMemoryError e2) {
                        Log.e("EditStyledTextSpan", "OutOfMemoryError");
                        return null;
                    }
                } else {
                    Drawable drawable2 = super.getDrawable();
                    this.mDrawable = drawable2;
                    rescaleBigImage(drawable2);
                    this.mIntrinsicWidth = this.mDrawable.getIntrinsicWidth();
                    this.mIntrinsicHeight = this.mDrawable.getIntrinsicHeight();
                }
                return this.mDrawable;
            }

            private void rescaleBigImage(Drawable image) {
                Log.d("EditStyledTextSpan", "--- rescaleBigImage:");
                if (this.MAXWIDTH < 0) {
                    return;
                }
                int intrinsicWidth = image.getIntrinsicWidth();
                int intrinsicHeight = image.getIntrinsicHeight();
                int i = this.MAXWIDTH;
                StringBuilder sb = new StringBuilder(55);
                sb.append("--- rescaleBigImage:");
                sb.append(intrinsicWidth);
                sb.append(",");
                sb.append(intrinsicHeight);
                sb.append(",");
                sb.append(i);
                Log.d("EditStyledTextSpan", sb.toString());
                int i2 = this.MAXWIDTH;
                if (intrinsicWidth <= i2) {
                    i2 = intrinsicWidth;
                } else {
                    intrinsicHeight = (intrinsicHeight * i2) / i2;
                }
                image.setBounds(0, 0, i2, intrinsicHeight);
            }
        }

        /* loaded from: classes.dex */
        public static class HorizontalLineDrawable extends ShapeDrawable {
            private static boolean DBG_HL = false;
            private Spannable mSpannable;
            private int mWidth;

            @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
            public void draw(Canvas canvas) {
                renewColor();
                canvas.drawRect(new Rect(0, 9, this.mWidth, 11), getPaint());
            }

            public void renewBounds(int width) {
                if (DBG_HL) {
                    StringBuilder sb = new StringBuilder(27);
                    sb.append("--- renewBounds:");
                    sb.append(width);
                    Log.d("EditStyledTextSpan", sb.toString());
                }
                if (width > 20) {
                    width -= 20;
                }
                this.mWidth = width;
                setBounds(0, 0, width, 20);
            }

            private void renewColor(int color) {
                if (DBG_HL) {
                    StringBuilder sb = new StringBuilder(26);
                    sb.append("--- renewColor:");
                    sb.append(color);
                    Log.d("EditStyledTextSpan", sb.toString());
                }
                getPaint().setColor(color);
            }

            private void renewColor() {
                HorizontalLineSpan parentSpan = getParentSpan();
                Spannable spannable = this.mSpannable;
                ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannable.getSpans(spannable.getSpanStart(parentSpan), spannable.getSpanEnd(parentSpan), ForegroundColorSpan.class);
                if (DBG_HL) {
                    int length = foregroundColorSpanArr.length;
                    StringBuilder sb = new StringBuilder(26);
                    sb.append("--- renewColor:");
                    sb.append(length);
                    Log.d("EditStyledTextSpan", sb.toString());
                }
                if (foregroundColorSpanArr.length > 0) {
                    renewColor(foregroundColorSpanArr[foregroundColorSpanArr.length - 1].getForegroundColor());
                }
            }

            private HorizontalLineSpan getParentSpan() {
                Spannable spannable = this.mSpannable;
                HorizontalLineSpan[] horizontalLineSpanArr = (HorizontalLineSpan[]) spannable.getSpans(0, spannable.length(), HorizontalLineSpan.class);
                if (horizontalLineSpanArr.length > 0) {
                    for (HorizontalLineSpan horizontalLineSpan : horizontalLineSpanArr) {
                        if (horizontalLineSpan.getDrawable() == this) {
                            return horizontalLineSpan;
                        }
                    }
                }
                Log.e("EditStyledTextSpan", "---renewBounds: Couldn't find");
                return null;
            }
        }
    }

    /* loaded from: classes.dex */
    public class EditModeActions {
        private HashMap<Integer, EditModeActionBase> mActionMap;
        private EditorManager mManager;
        private int mMode;

        public void onAction(int newMode, Object[] params) {
            getAction(newMode).addParams(params);
            this.mMode = newMode;
            doNext(newMode);
        }

        public void onAction(int newMode) {
            onAction(newMode, null);
        }

        public void onSelectAction() {
            doNext(5);
        }

        private EditModeActionBase getAction(int mode) {
            if (this.mActionMap.containsKey(Integer.valueOf(mode))) {
                return this.mActionMap.get(Integer.valueOf(mode));
            }
            return null;
        }

        public boolean doNext(int mode) {
            int selectState = this.mManager.getSelectState();
            StringBuilder sb = new StringBuilder(47);
            sb.append("--- do the next action: ");
            sb.append(mode);
            sb.append(",");
            sb.append(selectState);
            Log.d("EditModeActions", sb.toString());
            EditModeActionBase action = getAction(mode);
            if (action == null) {
                Log.e("EditModeActions", "--- invalid action error.");
                return false;
            }
            int selectState2 = this.mManager.getSelectState();
            if (selectState2 != 0) {
                if (selectState2 != 1) {
                    if (selectState2 != 2) {
                        if (selectState2 != 3) {
                            return false;
                        }
                        if (this.mManager.isWaitInput()) {
                            return action.doSelectionIsFixedAndWaitingInput();
                        }
                        return action.doSelectionIsFixed();
                    }
                    return action.doEndPosIsSelected();
                }
                return action.doStartPosIsSelected();
            }
            return action.doNotSelected();
        }

        /* loaded from: classes.dex */
        public class EditModeActionBase {
            private Object[] mParams;

            protected boolean doNotSelected() {
                return false;
            }

            protected boolean doStartPosIsSelected() {
                return doNotSelected();
            }

            protected boolean doEndPosIsSelected() {
                return doStartPosIsSelected();
            }

            protected boolean doSelectionIsFixed() {
                return doEndPosIsSelected();
            }

            protected boolean doSelectionIsFixedAndWaitingInput() {
                return doEndPosIsSelected();
            }

            protected void addParams(Object[] o) {
                this.mParams = o;
            }
        }
    }
}
