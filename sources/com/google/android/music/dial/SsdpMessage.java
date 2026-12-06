package com.google.android.music.dial;

import android.text.TextUtils;
import android.util.Log;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public class SsdpMessage {
    private final LinkedHashMap<String, List<String>> mHeaders;
    private final MessageType mType;

    /* loaded from: classes.dex */
    public enum MessageType {
        REPLY("HTTP/1.1 200 OK"),
        MSEARCH("M-SEARCH * HTTP/1.1"),
        NOTIFY("NOTIFY * HTTP/1.1");
        
        private final String mStartLine;

        MessageType(String startLine) {
            this.mStartLine = startLine;
        }

        public String getStartLine() {
            return this.mStartLine;
        }

        public static MessageType fromString(String startLine) {
            MessageType[] values;
            for (MessageType messageType : values()) {
                if (messageType.mStartLine.equals(startLine)) {
                    return messageType;
                }
            }
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static class Builder {
        private final LinkedHashMap<String, List<String>> mHeaders = Maps.newLinkedHashMap();
        private final MessageType mMessageType;

        public Builder(MessageType messageType) {
            this.mMessageType = messageType;
        }

        public SsdpMessage build() {
            return new SsdpMessage(this.mMessageType, this.mHeaders);
        }

        public Builder withHeader(String name, String value) {
            String lowerCase = name.trim().toLowerCase();
            String trim = value.trim();
            if (this.mHeaders.containsKey(lowerCase)) {
                this.mHeaders.get(lowerCase).add(trim);
            } else {
                this.mHeaders.put(lowerCase, Lists.newArrayList(trim));
            }
            return this;
        }
    }

    private SsdpMessage(MessageType type, LinkedHashMap<String, List<String>> headers) {
        this.mType = type;
        this.mHeaders = headers;
    }

    public MessageType getMessageType() {
        return this.mType;
    }

    public List<String> getHeaderValues(String name) {
        return this.mHeaders.get(name.trim().toLowerCase());
    }

    public String getFirstHeaderValue(String name) {
        List<String> headerValues = getHeaderValues(name);
        if (headerValues != null && headerValues.size() > 0) {
            return headerValues.get(0);
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.mType.getStartLine());
        sb.append("\r\n");
        for (String str : this.mHeaders.keySet()) {
            List<String> list = this.mHeaders.get(str);
            if (list != null && list.size() != 0) {
                for (String str2 : list) {
                    sb.append(str);
                    sb.append(": ");
                    sb.append(str2);
                    sb.append("\r\n");
                }
            }
        }
        sb.append("\r\n");
        return sb.toString();
    }

    public String getSearchTarget() {
        return getFirstHeaderValue("ST");
    }

    public boolean matchesSearchTarget(String searchTarget) {
        String searchTarget2 = getSearchTarget();
        return !TextUtils.isEmpty(searchTarget2) && searchTarget2.equals(searchTarget);
    }

    public String getNotificationType() {
        return getFirstHeaderValue("NT");
    }

    public boolean matchesNotificationType(String searchTarget) {
        String notificationType = getNotificationType();
        return !TextUtils.isEmpty(notificationType) && notificationType.equals(searchTarget);
    }

    public static SsdpMessage fromString(String rawMessage) {
        BufferedReader bufferedReader = new BufferedReader(new StringReader(rawMessage));
        try {
            String readLine = bufferedReader.readLine();
            if (TextUtils.isEmpty(readLine)) {
                return null;
            }
            MessageType fromString = MessageType.fromString(readLine.trim());
            if (fromString == null) {
                StringBuilder sb = new StringBuilder(String.valueOf(readLine).length() + 40);
                sb.append("MessageType is invalid in rawMessage: [");
                sb.append(readLine);
                sb.append("]");
                Log.e("DIAL:SsdpReader", sb.toString());
                return null;
            }
            Builder builder = new Builder(fromString);
            while (true) {
                try {
                    String readLine2 = bufferedReader.readLine();
                    if (readLine2 != null) {
                        String[] split = readLine2.trim().split(":", 2);
                        if (split.length == 2) {
                            builder.withHeader(split[0], split[1]);
                        }
                    } else {
                        return builder.build();
                    }
                } catch (IOException e) {
                    Log.e("DIAL:SsdpReader", "Error reading line", e);
                    return null;
                }
            }
        } catch (IOException e2) {
            Log.e("DIAL:SsdpReader", "Error reading line", e2);
            return null;
        }
    }
}
