package org.hamcrest;

/* loaded from: classes2.dex */
public interface Description {
    public static final Description NONE = new NullDescription();

    Description appendDescriptionOf(SelfDescribing selfDescribing);

    Description appendText(String str);

    Description appendValue(Object obj);

    /* loaded from: classes2.dex */
    public static final class NullDescription implements Description {
        @Override // org.hamcrest.Description
        public Description appendDescriptionOf(SelfDescribing selfDescribing) {
            return this;
        }

        @Override // org.hamcrest.Description
        public Description appendText(String str) {
            return this;
        }

        @Override // org.hamcrest.Description
        public Description appendValue(Object obj) {
            return this;
        }

        public String toString() {
            return "";
        }
    }
}
