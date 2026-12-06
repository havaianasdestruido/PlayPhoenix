package com.google.android.exoplayer.extractor.ts;

import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.text.eia608.Eia608Parser;
import com.google.android.exoplayer.util.ParsableByteArray;

/* loaded from: classes.dex */
final class SeiReader {
    private final TrackOutput output;

    public SeiReader(TrackOutput output) {
        this.output = output;
        output.format(MediaFormat.createTextFormat(null, "application/eia-608", -1, -1L, null));
    }

    public void consume(long pesTimeUs, ParsableByteArray seiBuffer) {
        int readUnsignedByte;
        int i;
        while (seiBuffer.bytesLeft() > 1) {
            int i2 = 0;
            int i3 = 0;
            do {
                readUnsignedByte = seiBuffer.readUnsignedByte();
                i3 += readUnsignedByte;
            } while (readUnsignedByte == 255);
            while (true) {
                int readUnsignedByte2 = seiBuffer.readUnsignedByte();
                i = i2 + readUnsignedByte2;
                if (readUnsignedByte2 != 255) {
                    break;
                }
                i2 = i;
            }
            if (Eia608Parser.isSeiMessageEia608(i3, i, seiBuffer)) {
                this.output.sampleData(seiBuffer, i);
                this.output.sampleMetadata(pesTimeUs, 1, i, 0, null);
            } else {
                seiBuffer.skipBytes(i);
            }
        }
    }
}
