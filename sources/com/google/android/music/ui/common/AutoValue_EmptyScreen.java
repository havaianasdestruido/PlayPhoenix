package com.google.android.music.ui.common;

import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.android.music.ui.common.EmptyScreen;

/* loaded from: classes2.dex */
final class AutoValue_EmptyScreen extends EmptyScreen {
    private final Button button;
    private final ViewGroup content;
    private final ImageView image;
    private final Button learnMore;
    private final ViewGroup root;
    private final ProgressBar spinner;
    private final TextView subText;
    private final TextView text;

    private AutoValue_EmptyScreen(ViewGroup root, TextView text, TextView subText, ImageView image, ProgressBar spinner, Button button, Button learnMore, ViewGroup content) {
        this.root = root;
        this.text = text;
        this.subText = subText;
        this.image = image;
        this.spinner = spinner;
        this.button = button;
        this.learnMore = learnMore;
        this.content = content;
    }

    @Override // com.google.android.music.ui.common.EmptyScreen
    public ViewGroup root() {
        return this.root;
    }

    @Override // com.google.android.music.ui.common.EmptyScreen
    public TextView text() {
        return this.text;
    }

    @Override // com.google.android.music.ui.common.EmptyScreen
    public TextView subText() {
        return this.subText;
    }

    @Override // com.google.android.music.ui.common.EmptyScreen
    public ImageView image() {
        return this.image;
    }

    @Override // com.google.android.music.ui.common.EmptyScreen
    public ProgressBar spinner() {
        return this.spinner;
    }

    @Override // com.google.android.music.ui.common.EmptyScreen
    public Button button() {
        return this.button;
    }

    @Override // com.google.android.music.ui.common.EmptyScreen
    public Button learnMore() {
        return this.learnMore;
    }

    @Override // com.google.android.music.ui.common.EmptyScreen
    public ViewGroup content() {
        return this.content;
    }

    public String toString() {
        String valueOf = String.valueOf(this.root);
        String valueOf2 = String.valueOf(this.text);
        String valueOf3 = String.valueOf(this.subText);
        String valueOf4 = String.valueOf(this.image);
        String valueOf5 = String.valueOf(this.spinner);
        String valueOf6 = String.valueOf(this.button);
        String valueOf7 = String.valueOf(this.learnMore);
        String valueOf8 = String.valueOf(this.content);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 84 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length() + String.valueOf(valueOf4).length() + String.valueOf(valueOf5).length() + String.valueOf(valueOf6).length() + String.valueOf(valueOf7).length() + String.valueOf(valueOf8).length());
        sb.append("EmptyScreen{root=");
        sb.append(valueOf);
        sb.append(", text=");
        sb.append(valueOf2);
        sb.append(", subText=");
        sb.append(valueOf3);
        sb.append(", image=");
        sb.append(valueOf4);
        sb.append(", spinner=");
        sb.append(valueOf5);
        sb.append(", button=");
        sb.append(valueOf6);
        sb.append(", learnMore=");
        sb.append(valueOf7);
        sb.append(", content=");
        sb.append(valueOf8);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof EmptyScreen) {
            EmptyScreen emptyScreen = (EmptyScreen) o;
            return this.root.equals(emptyScreen.root()) && this.text.equals(emptyScreen.text()) && this.subText.equals(emptyScreen.subText()) && this.image.equals(emptyScreen.image()) && this.spinner.equals(emptyScreen.spinner()) && this.button.equals(emptyScreen.button()) && this.learnMore.equals(emptyScreen.learnMore()) && this.content.equals(emptyScreen.content());
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((this.root.hashCode() ^ 1000003) * 1000003) ^ this.text.hashCode()) * 1000003) ^ this.subText.hashCode()) * 1000003) ^ this.image.hashCode()) * 1000003) ^ this.spinner.hashCode()) * 1000003) ^ this.button.hashCode()) * 1000003) ^ this.learnMore.hashCode()) * 1000003) ^ this.content.hashCode();
    }

    /* loaded from: classes2.dex */
    static final class Builder extends EmptyScreen.Builder {
        private Button button;
        private ViewGroup content;
        private ImageView image;
        private Button learnMore;
        private ViewGroup root;
        private ProgressBar spinner;
        private TextView subText;
        private TextView text;

        @Override // com.google.android.music.ui.common.EmptyScreen.Builder
        EmptyScreen.Builder setRoot(ViewGroup root) {
            if (root == null) {
                throw new NullPointerException("Null root");
            }
            this.root = root;
            return this;
        }

        @Override // com.google.android.music.ui.common.EmptyScreen.Builder
        EmptyScreen.Builder setText(TextView text) {
            if (text == null) {
                throw new NullPointerException("Null text");
            }
            this.text = text;
            return this;
        }

        @Override // com.google.android.music.ui.common.EmptyScreen.Builder
        EmptyScreen.Builder setSubText(TextView subText) {
            if (subText == null) {
                throw new NullPointerException("Null subText");
            }
            this.subText = subText;
            return this;
        }

        @Override // com.google.android.music.ui.common.EmptyScreen.Builder
        EmptyScreen.Builder setImage(ImageView image) {
            if (image == null) {
                throw new NullPointerException("Null image");
            }
            this.image = image;
            return this;
        }

        @Override // com.google.android.music.ui.common.EmptyScreen.Builder
        EmptyScreen.Builder setSpinner(ProgressBar spinner) {
            if (spinner == null) {
                throw new NullPointerException("Null spinner");
            }
            this.spinner = spinner;
            return this;
        }

        @Override // com.google.android.music.ui.common.EmptyScreen.Builder
        EmptyScreen.Builder setButton(Button button) {
            if (button == null) {
                throw new NullPointerException("Null button");
            }
            this.button = button;
            return this;
        }

        @Override // com.google.android.music.ui.common.EmptyScreen.Builder
        EmptyScreen.Builder setLearnMore(Button learnMore) {
            if (learnMore == null) {
                throw new NullPointerException("Null learnMore");
            }
            this.learnMore = learnMore;
            return this;
        }

        @Override // com.google.android.music.ui.common.EmptyScreen.Builder
        EmptyScreen.Builder setContent(ViewGroup content) {
            if (content == null) {
                throw new NullPointerException("Null content");
            }
            this.content = content;
            return this;
        }

        @Override // com.google.android.music.ui.common.EmptyScreen.Builder
        EmptyScreen build() {
            String concat = this.root == null ? String.valueOf("").concat(" root") : "";
            if (this.text == null) {
                concat = String.valueOf(concat).concat(" text");
            }
            if (this.subText == null) {
                concat = String.valueOf(concat).concat(" subText");
            }
            if (this.image == null) {
                concat = String.valueOf(concat).concat(" image");
            }
            if (this.spinner == null) {
                concat = String.valueOf(concat).concat(" spinner");
            }
            if (this.button == null) {
                concat = String.valueOf(concat).concat(" button");
            }
            if (this.learnMore == null) {
                concat = String.valueOf(concat).concat(" learnMore");
            }
            if (this.content == null) {
                concat = String.valueOf(concat).concat(" content");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_EmptyScreen(this.root, this.text, this.subText, this.image, this.spinner, this.button, this.learnMore, this.content);
        }
    }
}
