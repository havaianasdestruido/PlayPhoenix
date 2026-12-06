package com.google.android.music.innerjam.parser;

import android.database.MatrixCursor;
import com.google.android.music.utils.ColorUtils;
import com.google.android.music.utils.GetHomeResponses;
import com.google.common.base.Preconditions;
import com.google.internal.play.music.innerjam.v1.visuals.ImageReferenceV1Proto;

/* loaded from: classes2.dex */
final class InnerjamImageReferenceProtoParser {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setImageReferenceForItem(MatrixCursor cursor, Object[] row, ImageReferenceV1Proto.ImageReference imageReference) {
        Preconditions.checkNotNull(cursor);
        Preconditions.checkNotNull(row);
        Preconditions.checkNotNull(imageReference);
        InnerjamParserUtils.setFieldInRow(cursor, row, imageReference.getUrl(), "innerjam_imageUrl");
        InnerjamParserUtils.setFieldInRow(cursor, row, Float.valueOf(GetHomeResponses.translateAspectRatio(imageReference.getAspectRatio())), "innerjam_image_aspect_ratio");
        InnerjamParserUtils.setFieldInRow(cursor, row, imageReference.getSource().name(), "innerjam_image_source");
        if (imageReference.hasRepresentativeColor()) {
            InnerjamParserUtils.setFieldInRow(cursor, row, Integer.valueOf(ColorUtils.getArgbColor(imageReference.getRepresentativeColor())), "innerjam_image_representative_color");
        }
    }
}
