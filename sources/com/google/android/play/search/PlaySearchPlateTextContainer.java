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
import com.google.android.play.R;

/* loaded from: classes2.dex */
public class PlaySearchPlateTextContainer extends FrameLayout implements TextWatcher, TextView.OnEditorActionListener, PlaySearchListener {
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

    public PlaySearchPlateTextContainer(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public PlaySearchPlateTextContainer(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mInputManager = (InputMethodManager) context.getSystemService("input_method");
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mSearchBoxIdleText = (ImageView) findViewById(R.id.search_box_idle_text);
        this.mSearchBoxActiveTextView = (TextView) findViewById(R.id.search_box_active_text_view);
        this.mSearchBoxTextInput = (EditText) findViewById(R.id.search_box_text_input);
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

    public void setPlaySearchController(PlaySearchController playSearchController, PlaySearchVoiceController playSearchVoiceController) {
        PlaySearchController playSearchController2 = this.mController;
        if (playSearchController2 != null) {
            playSearchController2.removePlaySearchListener(this);
        }
        this.mController = playSearchController;
        playSearchController.addPlaySearchListener(this);
        this.mVoiceController = playSearchVoiceController;
    }

    public void setHint(CharSequence hint) {
        if (hint != null) {
            this.mSearchBoxActiveTextView.setHint(hint);
            this.mSearchBoxTextInput.setHint(hint);
            return;
        }
        this.mSearchBoxActiveTextView.setHint(R.string.play_search_box_hint);
        this.mSearchBoxTextInput.setHint(R.string.play_search_box_hint);
    }

    public void configureFocus(View.OnFocusChangeListener listener, int nextFocusDownId) {
        this.mSearchBoxTextInput.setOnFocusChangeListener(listener);
        this.mSearchBoxTextInput.setNextFocusDownId(nextFocusDownId);
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onModeChanged(int searchMode) {
        handleMode(searchMode);
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onQueryChanged(String query, boolean canUpdateSuggestions) {
        this.mSearchBoxActiveTextView.setText(query);
        setText(query);
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onSuggestionClicked(PlaySearchSuggestionModel model) {
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public boolean onSuggestionLongClicked(PlaySearchSuggestionModel model) {
        return false;
    }

    @Override // com.google.android.play.search.PlaySearchListener
    public void onSearch(String query) {
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
        if (actionId == 3) {
            triggerSearch();
            return true;
        }
        if (event != null) {
            int keyCode = event.getKeyCode();
            if (keyCode == 66 || keyCode == 160 || keyCode == 84) {
                if (event.getAction() == 1) {
                    triggerSearch();
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence text, int start, int before, int count) {
        PlaySearchController playSearchController = this.mController;
        if (playSearchController != null && !this.mSuspendTextChangeCallback) {
            playSearchController.setQuery(text.toString());
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean hasWindowFocus) {
        PlaySearchController playSearchController;
        super.onWindowFocusChanged(hasWindowFocus);
        if (hasWindowFocus && (playSearchController = this.mController) != null && playSearchController.getMode() == 4) {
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

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        PlaySearchVoiceController playSearchVoiceController = this.mVoiceController;
        if (playSearchVoiceController != null) {
            playSearchVoiceController.cancelPendingVoiceSearch(getContext());
        }
    }

    private void triggerSearch() {
        if (TextUtils.getTrimmedLength(this.mController.getQuery()) > 0) {
            this.mController.onSearch();
        }
    }

    private void requestVoice() {
        PlaySearchVoiceController playSearchVoiceController;
        if (this.mController != null && (playSearchVoiceController = this.mVoiceController) != null) {
            playSearchVoiceController.requestVoiceSearch(getContext());
        }
    }

    private void focusInputBoxAndShowKeyboard() {
        this.mSearchBoxTextInput.requestFocus();
        this.mInputManager.showSoftInput(this.mSearchBoxTextInput, 0);
    }

    private void unfocusInputBoxAndHideKeyboard() {
        this.mInputManager.hideSoftInputFromWindow(this.mSearchBoxTextInput.getWindowToken(), 0);
    }

    private void setText(String text) {
        if (this.mController.getMode() != 3 || this.mSearchBoxTextInput.getText().toString().equals(text)) {
            return;
        }
        this.mSuspendTextChangeCallback = true;
        this.mSearchBoxTextInput.setText(text);
        this.mSearchBoxTextInput.setSelection(text.length());
        this.mSuspendTextChangeCallback = false;
    }

    private void handleMode(int searchMode) {
        if (searchMode == 1) {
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
        } else if (searchMode == 2) {
            this.mSearchBoxIdleText.setVisibility(8);
            this.mSearchBoxActiveTextView.setVisibility(0);
            this.mSearchBoxTextInput.setVisibility(8);
            this.mSearchBoxTextInput.setOnEditorActionListener(null);
            unfocusInputBoxAndHideKeyboard();
            this.mSearchBoxTextInput.removeTextChangedListener(this);
        } else if (searchMode != 3) {
            if (searchMode == 4) {
                PlaySearchController playSearchController = this.mController;
                if (playSearchController != null) {
                    playSearchController.setQuery("");
                }
                requestVoice();
                unfocusInputBoxAndHideKeyboard();
                this.mSearchBoxTextInput.removeTextChangedListener(this);
            }
        } else {
            this.mSearchBoxIdleText.setVisibility(8);
            this.mSearchBoxActiveTextView.setVisibility(8);
            this.mSearchBoxTextInput.setVisibility(0);
            this.mSearchBoxTextInput.addTextChangedListener(this);
            this.mSearchBoxTextInput.setOnEditorActionListener(this);
            this.mSearchBoxTextInput.setOnClickListener(null);
            focusInputBoxAndShowKeyboard();
            PlaySearchController playSearchController2 = this.mController;
            if (playSearchController2 != null) {
                playSearchController2.notifyQueryChange();
            }
            setText(this.mController.getQuery());
        }
    }

    public void setIdleBackgroundDrawable(Drawable idleBackground) {
        this.mSearchBoxIdleText.setImageDrawable(idleBackground);
    }

    public void setIdleContentDescription(CharSequence idleContentDescription) {
        this.mSearchBoxIdleText.setContentDescription(idleContentDescription);
    }

    public void setUseHintOnIdle(boolean useHintOnIdle) {
        this.mUseHintOnIdle = useHintOnIdle;
    }
}
