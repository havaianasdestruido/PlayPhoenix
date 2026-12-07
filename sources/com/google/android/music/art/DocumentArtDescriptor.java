package com.google.android.music.art;

import android.graphics.Bitmap;
import com.google.android.music.art.ArtDescriptor;
import com.google.android.music.document.Document;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class DocumentArtDescriptor extends ArtDescriptor<Document> {
    public DocumentArtDescriptor(ArtType artType, ArtDescriptor.SizeHandling sizeHandling, int width, float aspectRatio, Document document, boolean useDefaultIfMissing, Bitmap.Config config) {
        super(artType, sizeHandling, width, aspectRatio, document, useDefaultIfMissing, config);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.art.ArtDescriptor
    public String getShortIdentifierString() {
        if (this.identifier == null) {
            return "null";
        }
        String title = ((Document) this.identifier).getTitle();
        StringBuilder sb = new StringBuilder(String.valueOf(title).length() + 2);
        sb.append("\"");
        sb.append(title);
        sb.append("\"");
        return sb.toString();
    }
}
