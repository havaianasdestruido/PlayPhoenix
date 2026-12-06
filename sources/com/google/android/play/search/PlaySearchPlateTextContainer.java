package com.google.android.play.search;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.play.R$id;
import com.google.android.play.R$string;

/* loaded from: classes.dex */
public class PlaySearchPlateTextContainer extends FrameLayout implements TextWatcher, PlaySearchListener, TextView.OnEditorActionListener {
    private PlaySearchController mController;
    private final InputMethodManager mInputManager;
    private TextView mSearchBoxActiveTextView;
    private ImageView mSearchBoxIdleText;
    private EditText mSearchBoxTextInput;
    private boolean mSuspendTextChangeCallback;
    private boolean mUseHintOnIdle;
    private PlaySearchVoiceController mVoiceController;

    public PlaySearchPlateTextContainer(Context context) {
        this(context, null);
    }

    public PlaySearchPlateTextContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PlaySearchPlateTextContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mInputManager = (InputMethodManager) context.getSystemService("input_method");
    }

    private void focusInputBoxAndShowKeyboard() {
        this.mSearchBoxTextInput.requestFocus();
        this.mInputManager.showSoftInput(this.mSearchBoxTextInput, 0);
    }

    private void handleMode(int i) {
        switch (i) {
            case 1:
                if (this.mUseHintOnIdle) {
                    this.mSearchBoxIdleText.setVisibility(8);
                    this.mSearchBoxActiveTextView.setText("");
                    this.mSearchBoxActiveTextView.setVisibility(0);
                } else {
                    this.mSearchBoxIdleText.setVisibility(0);
                    this.mSearchBoxActiveTextView.setVisibility(8);
                }
                this.mSearchBoxTextInput.setVisibility(8);
                this.mSearchBoxTextInput.setOnEditorActionListener(null);
                this.mSearchBoxTextInput.setOnClickListener(null);
                unfocusInputBoxAndHideKeyboard();
                this.mSearchBoxTextInput.removeTextChangedListener(this);
                return;
            case 2:
                this.mSearchBoxIdleText.setVisibility(8);
                this.mSearchBoxActiveTextView.setVisibility(0);
                this.mSearchBoxTextInput.setVisibility(8);
                this.mSearchBoxTextInput.setOnEditorActionListener(null);
                unfocusInputBoxAndHideKeyboard();
                this.mSearchBoxTextInput.removeTextChangedListener(this);
                return;
            case 3:
                this.mSearchBoxIdleText.setVisibility(8);
                this.mSearchBoxActiveTextView.setVisibility(8);
                this.mSearchBoxTextInput.setVisibility(0);
                this.mSearchBoxTextInput.addTextChangedListener(this);
                this.mSearchBoxTextInput.setOnEditorActionListener(this);
                this.mSearchBoxTextInput.setOnClickListener(null);
                focusInputBoxAndShowKeyboard();
                PlaySearchController playSearchController = this.mController;
                if (playSearchController != null) {
                    playSearchController.notifyQueryChange();
                }
                setText(this.mController.getQuery());
                return;
            case 4:
                PlaySearchController playSearchController2 = this.mController;
                if (playSearchController2 != null) {
                    playSearchController2.setQuery("");
                }
                requestVoice();
                unfocusInputBoxAndHideKeyboard();
                this.mSearchBoxTextInput.removeTextChangedListener(this);
                return;
            default:
                return;
        }
    }

    private void requestVoice() {
        PlaySearchVoiceController playSearchVoiceController;
        if (this.mController == null || (playSearchVoiceController = this.mVoiceController) == null) {
            return;
        }
        playSearchVoiceController.requestVoiceSearch(getContext());
    }

    private void setText(String str) {
        if (this.mController.getMode() != 3 || this.mSearchBoxTextInput.getText().toString().equals(str)) {
            return;
        }
        this.mSuspendTextChangeCallback = true;
        this.mSearchBoxTextInput.setText(str);
        this.mSearchBoxTextInput.setSelection(str.length());
        this.mSuspendTextChangeCallback = false;
    }

    private void triggerSearch() {
        if (TextUtils.getTrimmedLength(this.mController.getQuery()) > 0) {
            this.mController.onSearch();
        }
    }

    private void unfocusInputBoxAndHideKeyboard() {
        this.mInputManager.hideSoftInputFromWindow(this.mSearchBoxTextInput.getWindowToken(), 0);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public void configureFocus(View.OnFocusChangeListener onFocusChangeListener, int i) {
        this.mSearchBoxTextInput.setOnFocusChangeListener(onFocusChangeListener);
        this.mSearchBoxTextInput.setNextFocusDownId(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        PlaySearchVoiceController playSearchVoiceController = this.mVoiceController;
        if (playSearchVoiceController != null) {
            playSearchVoiceController.cancelPendingVoiceSearch(getContext());
        }
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i == 3) {
            triggerSearch();
            return true;
        }
        if (keyEvent != null) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 66 || keyCode == 160 || keyCode == 84) {
                if (keyEvent.getAction() == 1) {
                    triggerSearch();
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mSearchBoxIdleText = (ImageView) findViewById(R$id.search_box_idle_text);
        this.mSearchBoxActiveTextView = (TextView) findViewById(R$id.search_box_active_text_view);
        this.mSearchBoxTextInput = (EditText) findViewById(R$id.search_box_text_input);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.google.android.play.search.PlaySearchPlateTextContainer.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (PlaySearchPlateTextContainer.this.mController != null) {
                    PlaySearchPlateTextContainer.this.mController.setMode(3);
                }
            }
        };
        this.mSearchBoxIdleText.setOnClickListener(onClickListener);
        this.mSearchBoxActiveTextView.setOnClickListener(onClickListener);
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onModeChanged(int i) {
        handleMode(i);
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onQueryChanged(String str, boolean z) {
        this.mSearchBoxActiveTextView.setText(str);
        setText(str);
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onSearch(String str) {
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onSuggestionClicked(PlaySearchSuggestionModel playSearchSuggestionModel) {
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public boolean onSuggestionLongClicked(PlaySearchSuggestionModel playSearchSuggestionModel) {
        return false;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        PlaySearchController playSearchController = this.mController;
        if (playSearchController == null || this.mSuspendTextChangeCallback) {
            return;
        }
        playSearchController.setQuery(charSequence.toString());
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        PlaySearchController playSearchController;
        super.onWindowFocusChanged(z);
        if (z && (playSearchController = this.mController) != null && playSearchController.getMode() == 4) {
            PlaySearchVoiceController playSearchVoiceController = this.mVoiceController;
            if (playSearchVoiceController != null) {
                playSearchVoiceController.cancelPendingVoiceSearch(getContext());
            }
            if (!TextUtils.isEmpty(this.mController.getQuery())) {
                this.mController.onSearch();
            } else if (hasFocus()) {
                this.mController.setMode(3);
            } else {
                this.mController.switchToSteadyStateMode();
            }
        }
    }

    public void setHint(CharSequence charSequence) {
        if (charSequence != null) {
            this.mSearchBoxActiveTextView.setHint(charSequence);
            this.mSearchBoxTextInput.setHint(charSequence);
            return;
        }
        this.mSearchBoxActiveTextView.setHint(R$string.play_search_box_hint);
        this.mSearchBoxTextInput.setHint(R$string.play_search_box_hint);
    }

    public void setIdleBackgroundDrawable(Drawable drawable) {
        this.mSearchBoxIdleText.setImageDrawable(drawable);
    }

    public void setIdleContentDescription(CharSequence charSequence) {
        this.mSearchBoxIdleText.setContentDescription(charSequence);
    }

    public void setPlaySearchController(PlaySearchController playSearchController, PlaySearchVoiceController playSearchVoiceController) {
        PlaySearchController playSearchController2 = this.mController;
        if (playSearchController2 != null) {
            playSearchController2.removePlaySearchListener(this);
        }
        this.mController = playSearchController;
        playSearchController.addPlaySearchListener(this);
        this.mVoiceController = playSearchVoiceController;
    }

    public void setUseHintOnIdle(boolean z) {
        this.mUseHintOnIdle = z;
    }
}
