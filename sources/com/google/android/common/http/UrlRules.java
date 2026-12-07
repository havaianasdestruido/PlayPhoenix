package com.google.android.common.http;

import android.content.ContentResolver;
import android.util.Log;
import com.google.android.gsf.Gservices;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class UrlRules {
    private static final Pattern PATTERN_SPACE_PLUS = Pattern.compile(" +");
    private static final Pattern RULE_PATTERN = Pattern.compile("\\W");
    private static UrlRules sCachedRules = new UrlRules(new Rule[0]);
    private static Object sCachedVersionToken;
    private final Pattern mPattern;
    private final Rule[] mRules;

    /* loaded from: classes.dex */
    public static class RuleFormatException extends Exception {
        public RuleFormatException(String str) {
            super(str);
        }
    }

    /* loaded from: classes.dex */
    public static class Rule implements Comparable {
        public static final Rule DEFAULT = new Rule();
        public final boolean mBlock;
        public final String mName;
        public final String mPrefix;
        public final String mRewrite;

        public Rule(String str, String str2) throws RuleFormatException {
            int i;
            this.mName = str;
            String[] split = UrlRules.PATTERN_SPACE_PLUS.split(str2);
            if (split.length == 0) {
                throw new RuleFormatException("Empty rule");
            }
            this.mPrefix = split[0];
            String str3 = null;
            int i2 = 1;
            boolean z = false;
            while (i2 < split.length) {
                String lowerCase = split[i2].toLowerCase();
                if (lowerCase.equals("rewrite") && (i = i2 + 1) < split.length) {
                    str3 = split[i];
                    i2 += 2;
                } else if (lowerCase.equals("block")) {
                    i2++;
                    z = true;
                } else {
                    throw new RuleFormatException("Illegal rule: " + str2);
                }
            }
            this.mRewrite = str3;
            this.mBlock = z;
        }

        private Rule() {
            this.mName = "DEFAULT";
            this.mPrefix = "";
            this.mRewrite = null;
            this.mBlock = false;
        }

        public String apply(String str) {
            if (this.mBlock) {
                return null;
            }
            if (this.mRewrite != null) {
                return this.mRewrite + str.substring(this.mPrefix.length());
            }
            return str;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return ((Rule) obj).mPrefix.compareTo(this.mPrefix);
        }
    }

    public UrlRules(Rule[] ruleArr) {
        Arrays.sort(ruleArr);
        StringBuilder sb = new StringBuilder("(");
        for (int i = 0; i < ruleArr.length; i++) {
            if (i > 0) {
                sb.append(")|(");
            }
            sb.append(RULE_PATTERN.matcher(ruleArr[i].mPrefix).replaceAll("\\\\$0"));
        }
        sb.append(")");
        this.mPattern = Pattern.compile(sb.toString());
        this.mRules = ruleArr;
    }

    public Rule matchRule(String str) {
        Matcher matcher = this.mPattern.matcher(str);
        if (matcher.lookingAt()) {
            int i = 0;
            while (i < this.mRules.length) {
                int i2 = i + 1;
                if (matcher.group(i2) == null) {
                    i = i2;
                } else {
                    return this.mRules[i];
                }
            }
        }
        return Rule.DEFAULT;
    }

    public static synchronized UrlRules getRules(ContentResolver contentResolver) {
        String substring = null;
        String value = null;
        synchronized (UrlRules.class) {
            Object versionToken = Gservices.getVersionToken(contentResolver);
            if (versionToken == sCachedVersionToken) {
                if (Log.isLoggable("UrlRules", 2)) {
                    Log.v("UrlRules", "Using cached rules, versionToken: " + versionToken);
                }
                return sCachedRules;
            }
            if (Log.isLoggable("UrlRules", 2)) {
                Log.v("UrlRules", "Scanning for Gservices \"url:*\" rules");
            }
            Map<String, String> stringsByPrefix = Gservices.getStringsByPrefix(contentResolver, "url:");
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, String> entry : stringsByPrefix.entrySet()) {
                {
                    substring = entry.getKey().substring(4);
                    value = entry.getValue();
                }
                    // Log.e("UrlRules", "Invalid rule from Gservices", e);
                // }
                if (value != null && value.length() != 0) {
                    if (Log.isLoggable("UrlRules", 2)) {
                        Log.v("UrlRules", "  Rule " + substring + ": " + value);
                    }
                    try {
                        arrayList.add(new Rule(substring, value));
                    } catch (UrlRules.RuleFormatException e2) {
                    }
                }
            }
            sCachedRules = new UrlRules((Rule[]) arrayList.toArray(new Rule[arrayList.size()]));
            sCachedVersionToken = versionToken;
            if (Log.isLoggable("UrlRules", 2)) {
                Log.v("UrlRules", "New rules stored, versionToken: " + versionToken);
            }
            return sCachedRules;
        }
    }
}
