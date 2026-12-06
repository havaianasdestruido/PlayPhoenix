package repackaged.com.google.api.client.json;

import repackaged.com.google.api.client.util.GenericData;

@Deprecated
/* loaded from: classes2.dex */
public class GenericJson extends GenericData implements Cloneable {
    @Override // java.util.AbstractMap
    public String toString() {
        return Json.toString(this);
    }

    @Override // repackaged.com.google.api.client.util.GenericData, java.util.AbstractMap
    public GenericJson clone() {
        return (GenericJson) super.clone();
    }
}
