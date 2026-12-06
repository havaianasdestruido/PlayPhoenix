package repackaged.com.google.api.client.http;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import repackaged.com.google.api.client.escape.CharEscapers;
import repackaged.com.google.api.client.escape.Escaper;
import repackaged.com.google.api.client.escape.PercentEscaper;
import repackaged.com.google.api.client.util.GenericData;

/* loaded from: classes2.dex */
public class GenericUrl extends GenericData {
    private static final Escaper URI_FRAGMENT_ESCAPER = new PercentEscaper("=&-_.!~*'()@:$,;/?:", false);
    public String fragment;
    public String host;
    public List<String> pathParts;
    public int port;
    public String scheme;

    public GenericUrl() {
        this.port = -1;
    }

    public GenericUrl(final String encodedUrl) {
        this.port = -1;
        try {
            URI uri = new URI(encodedUrl);
            this.scheme = uri.getScheme().toLowerCase();
            this.host = uri.getHost();
            this.port = uri.getPort();
            this.pathParts = toPathParts(uri.getRawPath());
            this.fragment = uri.getFragment();
            String rawQuery = uri.getRawQuery();
            if (rawQuery != null) {
                UrlEncodedParser.parse(rawQuery, this);
            }
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return build().hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || !(obj instanceof GenericUrl)) {
            return false;
        }
        return build().equals(((GenericUrl) obj).build());
    }

    @Override // java.util.AbstractMap
    public String toString() {
        return build();
    }

    @Override // repackaged.com.google.api.client.util.GenericData, java.util.AbstractMap
    public GenericUrl clone() {
        GenericUrl genericUrl = (GenericUrl) super.clone();
        genericUrl.pathParts = new ArrayList(this.pathParts);
        return genericUrl;
    }

    public final String build() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.scheme);
        sb.append("://");
        sb.append(this.host);
        int i = this.port;
        if (i != -1) {
            sb.append(':');
            sb.append(i);
        }
        if (this.pathParts != null) {
            appendRawPathFromParts(sb);
        }
        boolean z = true;
        for (Map.Entry<String, Object> entry : entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                String escapeUriQuery = CharEscapers.escapeUriQuery(entry.getKey());
                if (value instanceof Collection) {
                    for (Object obj : (Collection) value) {
                        z = appendParam(z, sb, escapeUriQuery, obj);
                    }
                } else {
                    z = appendParam(z, sb, escapeUriQuery, value);
                }
            }
        }
        String str = this.fragment;
        if (str != null) {
            sb.append('#');
            sb.append(URI_FRAGMENT_ESCAPER.escape(str));
        }
        return sb.toString();
    }

    public static List<String> toPathParts(final String encodedPath) {
        String substring;
        if (encodedPath == null || encodedPath.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        int i = 0;
        while (z) {
            int indexOf = encodedPath.indexOf(47, i);
            boolean z2 = indexOf != -1;
            if (z2) {
                substring = encodedPath.substring(i, indexOf);
            } else {
                substring = encodedPath.substring(i);
            }
            arrayList.add(CharEscapers.decodeUri(substring));
            i = indexOf + 1;
            z = z2;
        }
        return arrayList;
    }

    private void appendRawPathFromParts(final StringBuilder buf) {
        List<String> list = this.pathParts;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            if (i != 0) {
                buf.append('/');
            }
            if (str.length() != 0) {
                buf.append(CharEscapers.escapeUriPath(str));
            }
        }
    }

    private static boolean appendParam(boolean first, final StringBuilder buf, final String name, final Object value) {
        if (first) {
            first = false;
            buf.append('?');
        } else {
            buf.append('&');
        }
        buf.append(name);
        String escapeUriQuery = CharEscapers.escapeUriQuery(value.toString());
        if (escapeUriQuery.length() != 0) {
            buf.append('=');
            buf.append(escapeUriQuery);
        }
        return first;
    }
}
