package com.google.android.music.innerjam.actions;

import android.content.Context;
import com.google.android.music.adaptivepages.LocalNavigationController;
import com.google.android.music.innerjam.actions.ActionContext;

/* loaded from: classes2.dex */
final class AutoValue_ActionContext extends ActionContext {
    private final Context context;
    private final LocalNavigationController localNavigationController;

    private AutoValue_ActionContext(Context context, LocalNavigationController localNavigationController) {
        this.context = context;
        this.localNavigationController = localNavigationController;
    }

    @Override // com.google.android.music.innerjam.actions.ActionContext
    public Context getContext() {
        return this.context;
    }

    @Override // com.google.android.music.innerjam.actions.ActionContext
    public LocalNavigationController getLocalNavigationController() {
        return this.localNavigationController;
    }

    public String toString() {
        String valueOf = String.valueOf(this.context);
        String valueOf2 = String.valueOf(this.localNavigationController);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 51 + String.valueOf(valueOf2).length());
        sb.append("ActionContext{context=");
        sb.append(valueOf);
        sb.append(", localNavigationController=");
        sb.append(valueOf2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof ActionContext) {
            ActionContext actionContext = (ActionContext) o;
            if (this.context.equals(actionContext.getContext())) {
                LocalNavigationController localNavigationController = this.localNavigationController;
                if (localNavigationController == null) {
                    if (actionContext.getLocalNavigationController() == null) {
                        return true;
                    }
                } else if (localNavigationController.equals(actionContext.getLocalNavigationController())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.context.hashCode() ^ 1000003) * 1000003;
        LocalNavigationController localNavigationController = this.localNavigationController;
        return hashCode ^ (localNavigationController == null ? 0 : localNavigationController.hashCode());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Builder extends ActionContext.Builder {
        private Context context;
        private LocalNavigationController localNavigationController;

        @Override // com.google.android.music.innerjam.actions.ActionContext.Builder
        public ActionContext.Builder setContext(Context context) {
            if (context == null) {
                throw new NullPointerException("Null context");
            }
            this.context = context;
            return this;
        }

        @Override // com.google.android.music.innerjam.actions.ActionContext.Builder
        public ActionContext.Builder setLocalNavigationController(LocalNavigationController localNavigationController) {
            this.localNavigationController = localNavigationController;
            return this;
        }

        @Override // com.google.android.music.innerjam.actions.ActionContext.Builder
        public ActionContext build() {
            String concat = this.context == null ? String.valueOf("").concat(" context") : "";
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_ActionContext(this.context, this.localNavigationController);
        }
    }
}
