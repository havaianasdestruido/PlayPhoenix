package com.google.android.music.browse.config;

import android.util.AttributeSet;
import android.util.Xml;
import com.google.android.music.api.MediaSessionConstants;
import com.google.android.music.browse.config.ClientConfiguration;
import com.google.android.music.log.Log;
import com.google.common.base.Optional;
import com.google.common.base.Predicate;
import com.google.common.collect.FluentIterable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class ClientConfigurationManager {
    private static final String TAG = ClientConfigurationManager.class.getSimpleName();
    private static final String ns = null;
    private Map<String, ClientConfiguration> mClients = new HashMap();

    public ClientConfigurationManager(XmlPullParser parser) {
        try {
            beginDocument(parser, "clients");
            readConfigurations(parser);
        } catch (IOException | XmlPullParserException e) {
            Log.e(TAG, "Error getting client configuration!");
        }
    }

    public ClientConfiguration getConfiguration(String packageName, int applicableStatus) {
        String valueOf = String.valueOf(applicableStatus);
        StringBuilder sb = new StringBuilder(String.valueOf(packageName).length() + 1 + String.valueOf(valueOf).length());
        sb.append(packageName);
        sb.append("/");
        sb.append(valueOf);
        String sb2 = sb.toString();
        if (this.mClients.containsKey(sb2)) {
            return this.mClients.get(sb2);
        }
        if (this.mClients.containsKey(packageName)) {
            return this.mClients.get(packageName);
        }
        return getConfigurationByPackageWithWildcard(packageName);
    }

    private ClientConfiguration getConfigurationByPackageWithWildcard(final String packageName) {
        Optional firstMatch = FluentIterable.from(this.mClients.keySet()).filter(ClientConfigurationManager$$Lambda$0.$instance).firstMatch(new Predicate(packageName) { // from class: com.google.android.music.browse.config.ClientConfigurationManager$$Lambda$1
            private final String arg$1;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = packageName;
            }

            @Override // com.google.common.base.Predicate
            public boolean apply(Object obj) {
                boolean startsWith;
                String str = (String) obj;
                startsWith = this.arg$1.startsWith(str.substring(0, str.length() - 1));
                return startsWith;
            }
        });
        if (firstMatch.isPresent()) {
            return this.mClients.get(firstMatch.get());
        }
        return null;
    }

    private void readConfigurations(XmlPullParser parser) throws XmlPullParserException, IOException {
        parser.require(2, ns, "clients");
        while (true) {
            if (parser.next() != 3 || !parser.getName().equals("clients")) {
                if (parser.getEventType() == 2) {
                    if (parser.getName().equals("client")) {
                        ClientConfiguration readClientConfiguration = readClientConfiguration(parser);
                        int applicableStatusFlags = readClientConfiguration.getApplicableStatusFlags();
                        if (applicableStatusFlags == 0) {
                            this.mClients.put(readClientConfiguration.getPackage(), readClientConfiguration);
                        } else {
                            Map<String, ClientConfiguration> map = this.mClients;
                            String str = readClientConfiguration.getPackage();
                            String valueOf = String.valueOf(applicableStatusFlags);
                            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(valueOf).length());
                            sb.append(str);
                            sb.append("/");
                            sb.append(valueOf);
                            map.put(sb.toString(), readClientConfiguration);
                        }
                    } else {
                        skip(parser);
                    }
                }
            } else {
                return;
            }
        }
    }

    private ClientConfiguration readClientConfiguration(XmlPullParser parser) throws XmlPullParserException, IOException {
        parser.require(2, ns, "client");
        ClientConfiguration clientConfiguration = new ClientConfiguration(parser.getAttributeValue(null, "pkg"), parser.getAttributeValue(null, "applicable"), parser.getAttributeValue(null, "includeTracks"), parser.getAttributeValue(null, "includeArt"), parser.getAttributeValue(null, "hideEmptyFolders"), parser.getAttributeValue(null, "canPlayFolders"));
        while (true) {
            if (parser.next() != 3 || !parser.getName().equals("client")) {
                if (parser.getEventType() == 2) {
                    if (parser.getName().equals("item")) {
                        clientConfiguration.setRoot(readItem(parser, clientConfiguration.getPackage()));
                    } else {
                        skip(parser);
                    }
                }
            } else {
                return clientConfiguration;
            }
        }
    }

    private ClientConfiguration.BrowseItem readItem(XmlPullParser parser, String parentId) throws XmlPullParserException, IOException {
        parser.require(2, ns, "item");
        String attributeValue = parser.getAttributeValue(null, "id");
        StringBuilder sb = new StringBuilder(String.valueOf(parentId).length() + 1 + String.valueOf(attributeValue).length());
        sb.append(parentId);
        sb.append("/");
        sb.append(attributeValue);
        String sb2 = sb.toString();
        int mapContentStyle = mapContentStyle(parser.getAttributeValue(null, "contentStyle"));
        AttributeSet asAttributeSet = Xml.asAttributeSet(parser);
        if (Boolean.TRUE.toString().equals(asAttributeSet.getAttributeValue(null, "remote"))) {
            String valueOf = String.valueOf("com.google.android.music.entitybrowse/");
            String valueOf2 = String.valueOf(attributeValue);
            sb2 = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
        }
        ClientConfiguration.BrowseItem browseItem = new ClientConfiguration.BrowseItem(attributeValue, sb2, mapContentStyle);
        browseItem.setDisplay(asAttributeSet.getAttributeResourceValue(null, "display", 0));
        while (true) {
            if (parser.next() != 3 || !parser.getName().equals("item")) {
                if (parser.getEventType() == 2) {
                    String name = parser.getName();
                    if (name.equals(MediaSessionConstants.AUDIO_PREVIEW_CONTENT)) {
                        String attributeValue2 = parser.getAttributeValue(null, "type");
                        String attributeValue3 = parser.getAttributeValue(null, "max");
                        if (attributeValue3 != null) {
                            browseItem.addContent(attributeValue2, Integer.parseInt(attributeValue3));
                        } else {
                            browseItem.addContent(attributeValue2, Integer.MAX_VALUE);
                        }
                    } else if (name.equals("item")) {
                        browseItem.addItem(readItem(parser, browseItem.getFullId()));
                    } else {
                        skip(parser);
                    }
                }
            } else {
                return browseItem;
            }
        }
    }

    private int mapContentStyle(String contentStyle) {
        return (contentStyle == null || !"GRID".equals(contentStyle)) ? 1 : 2;
    }

    private static final void beginDocument(XmlPullParser parser, String firstElementName) throws XmlPullParserException, IOException {
        int next;
        do {
            next = parser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        if (!parser.getName().equals(firstElementName)) {
            String name = parser.getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 39 + String.valueOf(firstElementName).length());
            sb.append("Unexpected start tag: found ");
            sb.append(name);
            sb.append(", expected ");
            sb.append(firstElementName);
            throw new XmlPullParserException(sb.toString());
        }
    }

    private void skip(XmlPullParser parser) throws XmlPullParserException, IOException {
        if (parser.getEventType() != 2) {
            throw new IllegalStateException();
        }
        int i = 1;
        while (i != 0) {
            int next = parser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }
}
