package com.google.android.play.image;

import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public class FifeUrlUtilsHelper {
    private static final Splitter SPLIT_ON_EQUALS = Splitter.on("=").omitEmptyStrings();
    private static final Splitter SPLIT_ON_SLASH = Splitter.on("/").omitEmptyStrings();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String makeUriString(Uri uri) {
        StringBuilder sb = new StringBuilder();
        String scheme = uri.getScheme();
        if (scheme != null) {
            sb.append(scheme);
            sb.append(':');
        }
        String encodedAuthority = uri.getEncodedAuthority();
        if (encodedAuthority != null) {
            sb.append("//");
            sb.append(encodedAuthority);
        }
        String encode = Uri.encode(uri.getPath(), "/=");
        if (encode != null) {
            sb.append(encode);
        }
        String encodedQuery = uri.getEncodedQuery();
        if (!TextUtils.isEmpty(encodedQuery)) {
            sb.append('?');
            sb.append(encodedQuery);
        }
        String encodedFragment = uri.getEncodedFragment();
        if (!TextUtils.isEmpty(encodedFragment)) {
            sb.append('#');
            sb.append(encodedFragment);
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Uri setImageUriOptions(String options, Uri uri) {
        ArrayList newArrayList = newArrayList(SPLIT_ON_SLASH.split(uri.getPath()));
        int size = newArrayList.size();
        if (newArrayList.size() > 1 && ((String) newArrayList.get(0)).equals("image")) {
            size--;
        }
        if (size >= 4 && size <= 6) {
            return setLegacyImageUrlOptions(options, uri);
        }
        if (size == 1) {
            return setContentImageUrlOptions(options, uri);
        }
        return uri;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getImageUriOptions(Uri uri) {
        ArrayList newArrayList = newArrayList(SPLIT_ON_SLASH.split(uri.getPath()));
        int size = newArrayList.size();
        if (newArrayList.size() > 1 && ((String) newArrayList.get(0)).equals("image")) {
            size--;
        }
        if (size >= 4 && size <= 6) {
            return getLegacyImageUriOptions(uri);
        }
        if (size == 1) {
            return getContentImageUriOptions(uri);
        }
        return "";
    }

    private static Uri setLegacyImageUrlOptions(String options, Uri url) {
        boolean z;
        String path = url.getPath();
        ArrayList newArrayList = newArrayList(SPLIT_ON_SLASH.split(path));
        if (newArrayList.size() > 0 && ((String) newArrayList.get(0)).equals("image")) {
            newArrayList.remove(0);
            z = true;
        } else {
            z = false;
        }
        int size = newArrayList.size();
        boolean endsWith = path.endsWith("/");
        boolean z2 = !endsWith && size == 5;
        boolean z3 = size == 4;
        if (z2) {
            newArrayList.add((String) newArrayList.get(4));
        }
        if (z3) {
            newArrayList.add(options);
        } else {
            newArrayList.set(4, options);
        }
        if (z) {
            newArrayList.add(0, "image");
        }
        if (endsWith) {
            newArrayList.add("");
        }
        Uri.Builder buildUpon = url.buildUpon();
        String valueOf = String.valueOf(TextUtils.join("/", newArrayList));
        return buildUpon.path(valueOf.length() != 0 ? "/".concat(valueOf) : new String("/")).build();
    }

    private static Uri setContentImageUrlOptions(String options, Uri url) {
        String str = (String) newArrayList(SPLIT_ON_EQUALS.split(url.getPath())).get(0);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(options).length());
        sb.append(str);
        sb.append("=");
        sb.append(options);
        return url.buildUpon().path(sb.toString()).build();
    }

    private static String getLegacyImageUriOptions(Uri uri) {
        String path = uri.getPath();
        ArrayList newArrayList = newArrayList(SPLIT_ON_SLASH.split(path));
        if (newArrayList.size() > 0 && ((String) newArrayList.get(0)).equals("image")) {
            newArrayList.remove(0);
        }
        int size = newArrayList.size();
        boolean z = !path.endsWith("/") && size == 5;
        boolean z2 = size == 4;
        if (z || z2) {
            return "";
        }
        return (String) newArrayList.get(4);
    }

    private static String getContentImageUriOptions(Uri uri) {
        ArrayList newArrayList = newArrayList(SPLIT_ON_EQUALS.split(uri.getPath()));
        return newArrayList.size() > 1 ? (String) newArrayList.get(1) : "";
    }

    private static <E> ArrayList<E> newArrayList(Iterable<? extends E> elements) {
        ArrayList<E> arrayList = new ArrayList<>();
        for (E e : elements) {
            arrayList.add(e);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class Splitter {
        private final boolean omitEmptyStrings;
        private final Strategy strategy;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes2.dex */
        public interface Strategy {
            Iterator<String> iterator(Splitter splitter, CharSequence toSplit);
        }

        private Splitter(Strategy strategy) {
            this(strategy, false);
        }

        private Splitter(Strategy strategy, boolean omitEmptyStrings) {
            this.strategy = strategy;
            this.omitEmptyStrings = omitEmptyStrings;
        }

        public static Splitter on(final String separator) {
            if (separator == null || separator.length() == 0) {
                throw new IllegalArgumentException("separator may not be empty or null");
            }
            return new Splitter(new Strategy() { // from class: com.google.android.play.image.FifeUrlUtilsHelper.Splitter.1
                @Override // com.google.android.play.image.FifeUrlUtilsHelper.Splitter.Strategy
                public SplittingIterator iterator(Splitter splitter, CharSequence toSplit) {
                    return new SplittingIterator(splitter, toSplit) { // from class: com.google.android.play.image.FifeUrlUtilsHelper.Splitter.1.1
                        /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
                            r6 = r6 + 1;
                         */
                        @Override // com.google.android.play.image.FifeUrlUtilsHelper.Splitter.SplittingIterator
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        public int separatorStart(int r6) {
                            /*
                                r5 = this;
                                com.google.android.play.image.FifeUrlUtilsHelper$Splitter$1 r0 = com.google.android.play.image.FifeUrlUtilsHelper.Splitter.AnonymousClass1.this
                                java.lang.String r0 = r1
                                int r0 = r0.length()
                                java.lang.CharSequence r1 = r5.toSplit
                                int r1 = r1.length()
                                int r1 = r1 - r0
                            Lf:
                                if (r6 > r1) goto L2e
                                r2 = 0
                            L12:
                                if (r2 >= r0) goto L2d
                                java.lang.CharSequence r3 = r5.toSplit
                                int r4 = r2 + r6
                                char r3 = r3.charAt(r4)
                                com.google.android.play.image.FifeUrlUtilsHelper$Splitter$1 r4 = com.google.android.play.image.FifeUrlUtilsHelper.Splitter.AnonymousClass1.this
                                java.lang.String r4 = r1
                                char r4 = r4.charAt(r2)
                                if (r3 == r4) goto L2a
                            L27:
                                int r6 = r6 + 1
                                goto Lf
                            L2a:
                                int r2 = r2 + 1
                                goto L12
                            L2d:
                                return r6
                            L2e:
                                r6 = -1
                                return r6
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.image.FifeUrlUtilsHelper.Splitter.AnonymousClass1.C01831.separatorStart(int):int");
                        }

                        @Override // com.google.android.play.image.FifeUrlUtilsHelper.Splitter.SplittingIterator
                        public int separatorEnd(int separatorPosition) {
                            return separatorPosition + separator.length();
                        }
                    };
                }
            });
        }

        public Splitter omitEmptyStrings() {
            return new Splitter(this.strategy, true);
        }

        public Iterable<String> split(final CharSequence sequence) {
            return new Iterable<String>() { // from class: com.google.android.play.image.FifeUrlUtilsHelper.Splitter.2
                @Override // java.lang.Iterable
                public Iterator<String> iterator() {
                    return Splitter.this.strategy.iterator(Splitter.this, sequence);
                }
            };
        }

        /* loaded from: classes2.dex */
        private static abstract class SplittingIterator extends AbstractIterator<String> {
            int offset;
            final boolean omitEmptyStrings;
            final CharSequence toSplit;

            abstract int separatorEnd(int separatorPosition);

            abstract int separatorStart(int start);

            protected SplittingIterator(Splitter splitter, CharSequence toSplit) {
                super(null);
                this.offset = 0;
                this.omitEmptyStrings = splitter.omitEmptyStrings;
                this.toSplit = toSplit;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.play.image.FifeUrlUtilsHelper.Splitter.AbstractIterator
            public String computeNext() {
                int i;
                int separatorStart;
                do {
                    i = this.offset;
                    if (i != -1) {
                        separatorStart = separatorStart(i);
                        if (separatorStart == -1) {
                            separatorStart = this.toSplit.length();
                            this.offset = -1;
                        } else {
                            this.offset = separatorEnd(separatorStart);
                        }
                        if (!this.omitEmptyStrings) {
                            break;
                        }
                    } else {
                        return endOfData();
                    }
                } while (i == separatorStart);
                return this.toSplit.subSequence(i, separatorStart).toString();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes2.dex */
        public static abstract class AbstractIterator<T> implements Iterator<T> {
            T next;
            State state;

            /* JADX INFO: Access modifiers changed from: package-private */
            /* loaded from: classes2.dex */
            public enum State {
                READY,
                NOT_READY,
                DONE,
                FAILED
            }

            protected abstract T computeNext();

            private AbstractIterator() {
                this.state = State.NOT_READY;
            }

            /* synthetic */ AbstractIterator(AnonymousClass1 anonymousClass1) {
                this();
            }

            protected final T endOfData() {
                this.state = State.DONE;
                return null;
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                if (this.state == State.FAILED) {
                    throw new IllegalStateException();
                }
                int i = AnonymousClass1.$SwitchMap$com$google$android$play$image$FifeUrlUtilsHelper$Splitter$AbstractIterator$State[this.state.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        return tryToComputeNext();
                    }
                    return true;
                }
                return false;
            }

            boolean tryToComputeNext() {
                this.state = State.FAILED;
                this.next = computeNext();
                if (this.state != State.DONE) {
                    this.state = State.READY;
                    return true;
                }
                return false;
            }

            @Override // java.util.Iterator
            public final T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.state = State.NOT_READY;
                return this.next;
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.play.image.FifeUrlUtilsHelper$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$play$image$FifeUrlUtilsHelper$Splitter$AbstractIterator$State;

        static {
            int[] iArr = new int[Splitter.AbstractIterator.State.values().length];
            $SwitchMap$com$google$android$play$image$FifeUrlUtilsHelper$Splitter$AbstractIterator$State = iArr;
            try {
                iArr[Splitter.AbstractIterator.State.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$play$image$FifeUrlUtilsHelper$Splitter$AbstractIterator$State[Splitter.AbstractIterator.State.READY.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }
}
