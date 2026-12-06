package junit.framework;

/* loaded from: classes2.dex */
public class ComparisonCompactor {
    private static final String DELTA_END = "]";
    private static final String DELTA_START = "[";
    private static final String ELLIPSIS = "...";
    private String fActual;
    private int fContextLength;
    private String fExpected;
    private int fPrefix;
    private int fSuffix;

    public ComparisonCompactor(int contextLength, String expected, String actual) {
        this.fContextLength = contextLength;
        this.fExpected = expected;
        this.fActual = actual;
    }

    public String compact(String message) {
        if (this.fExpected == null || this.fActual == null || areStringsEqual()) {
            return Assert.format(message, this.fExpected, this.fActual);
        }
        findCommonPrefix();
        findCommonSuffix();
        return Assert.format(message, compactString(this.fExpected), compactString(this.fActual));
    }

    private String compactString(String source) {
        String substring = source.substring(this.fPrefix, (source.length() - this.fSuffix) + 1);
        StringBuilder sb = new StringBuilder(String.valueOf(substring).length() + 2);
        sb.append(DELTA_START);
        sb.append(substring);
        sb.append(DELTA_END);
        String sb2 = sb.toString();
        if (this.fPrefix > 0) {
            String valueOf = String.valueOf(computeCommonPrefix());
            String valueOf2 = String.valueOf(sb2);
            sb2 = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
        }
        if (this.fSuffix > 0) {
            String valueOf3 = String.valueOf(sb2);
            String valueOf4 = String.valueOf(computeCommonSuffix());
            return valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3);
        }
        return sb2;
    }

    private void findCommonPrefix() {
        this.fPrefix = 0;
        int min = Math.min(this.fExpected.length(), this.fActual.length());
        while (true) {
            int i = this.fPrefix;
            if (i < min && this.fExpected.charAt(i) == this.fActual.charAt(this.fPrefix)) {
                this.fPrefix++;
            } else {
                return;
            }
        }
    }

    private void findCommonSuffix() {
        int length = this.fExpected.length() - 1;
        int length2 = this.fActual.length() - 1;
        while (true) {
            int i = this.fPrefix;
            if (length2 < i || length < i || this.fExpected.charAt(length) != this.fActual.charAt(length2)) {
                break;
            }
            length2--;
            length--;
        }
        this.fSuffix = this.fExpected.length() - length;
    }

    private String computeCommonPrefix() {
        String valueOf = String.valueOf(this.fPrefix > this.fContextLength ? ELLIPSIS : "");
        String valueOf2 = String.valueOf(this.fExpected.substring(Math.max(0, this.fPrefix - this.fContextLength), this.fPrefix));
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    private String computeCommonSuffix() {
        int min = Math.min((this.fExpected.length() - this.fSuffix) + 1 + this.fContextLength, this.fExpected.length());
        String str = this.fExpected;
        String valueOf = String.valueOf(str.substring((str.length() - this.fSuffix) + 1, min));
        String valueOf2 = String.valueOf((this.fExpected.length() - this.fSuffix) + 1 < this.fExpected.length() - this.fContextLength ? ELLIPSIS : "");
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    private boolean areStringsEqual() {
        return this.fExpected.equals(this.fActual);
    }
}
