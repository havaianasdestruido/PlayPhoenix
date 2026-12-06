package com.google.android.exoplayer.extractor.ts;

import android.util.Pair;
import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.NalUnitUtil;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes.dex */
final class H262Reader extends ElementaryStreamReader {
    private static final double[] FRAME_RATE_VALUES = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private final CsdBuffer csdBuffer;
    private boolean foundFirstFrameInGroup;
    private long frameDurationUs;
    private long framePosition;
    private long frameTimeUs;
    private boolean hasOutputFormat;
    private boolean isKeyframe;
    private boolean pesPtsUsAvailable;
    private long pesTimeUs;
    private final boolean[] prefixFlags;
    private long totalBytesWritten;

    public H262Reader(TrackOutput output) {
        super(output);
        this.prefixFlags = new boolean[4];
        this.csdBuffer = new CsdBuffer(128);
    }

    @Override // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void seek() {
        NalUnitUtil.clearPrefixFlags(this.prefixFlags);
        this.csdBuffer.reset();
        this.pesPtsUsAvailable = false;
        this.foundFirstFrameInGroup = false;
        this.totalBytesWritten = 0L;
    }

    @Override // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void packetStarted(long pesTimeUs, boolean dataAlignmentIndicator) {
        boolean z = pesTimeUs != -1;
        this.pesPtsUsAvailable = z;
        if (z) {
            this.pesTimeUs = pesTimeUs;
        }
    }

    @Override // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void consume(ParsableByteArray data) {
        int i;
        if (data.bytesLeft() > 0) {
            int position = data.getPosition();
            int limit = data.limit();
            byte[] bArr = data.data;
            this.totalBytesWritten += data.bytesLeft();
            this.output.sampleData(data, data.bytesLeft());
            int i2 = position;
            while (true) {
                int findNalUnit = NalUnitUtil.findNalUnit(bArr, position, limit, this.prefixFlags);
                if (findNalUnit == limit) {
                    break;
                }
                int i3 = findNalUnit + 3;
                int i4 = data.data[i3] & 255;
                if (!this.hasOutputFormat) {
                    int i5 = findNalUnit - i2;
                    if (i5 > 0) {
                        this.csdBuffer.onData(bArr, i2, findNalUnit);
                    }
                    if (this.csdBuffer.onStartCode(i4, i5 < 0 ? -i5 : 0)) {
                        Pair<MediaFormat, Long> parseCsdBuffer = parseCsdBuffer(this.csdBuffer);
                        this.output.format((MediaFormat) parseCsdBuffer.first);
                        this.frameDurationUs = ((Long) parseCsdBuffer.second).longValue();
                        this.hasOutputFormat = true;
                    }
                }
                if (this.hasOutputFormat && (i4 == 184 || i4 == 0)) {
                    int i6 = limit - findNalUnit;
                    if (!this.foundFirstFrameInGroup) {
                        i = i4;
                    } else {
                        i = i4;
                        this.output.sampleMetadata(this.frameTimeUs, this.isKeyframe ? 1 : 0, ((int) (this.totalBytesWritten - this.framePosition)) - i6, i6, null);
                        this.isKeyframe = false;
                    }
                    if (i != 184) {
                        this.frameTimeUs = this.pesPtsUsAvailable ? this.pesTimeUs : this.frameTimeUs + this.frameDurationUs;
                        this.framePosition = this.totalBytesWritten - i6;
                        this.pesPtsUsAvailable = false;
                        this.foundFirstFrameInGroup = true;
                    } else {
                        this.foundFirstFrameInGroup = false;
                        this.isKeyframe = true;
                    }
                }
                i2 = findNalUnit;
                position = i3;
            }
            if (!this.hasOutputFormat) {
                this.csdBuffer.onData(bArr, i2, limit);
            }
        }
    }

    @Override // com.google.android.exoplayer.extractor.ts.ElementaryStreamReader
    public void packetFinished() {
    }

    private static Pair<MediaFormat, Long> parseCsdBuffer(CsdBuffer csdBuffer) {
        float f;
        byte[] copyOf = Arrays.copyOf(csdBuffer.data, csdBuffer.length);
        int i = copyOf[5] & 255;
        int i2 = ((copyOf[4] & 255) << 4) | (i >> 4);
        int i3 = ((i & 15) << 8) | (copyOf[6] & 255);
        int i4 = (copyOf[7] & 240) >> 4;
        if (i4 == 2) {
            f = (i3 * 4) / (i2 * 3);
        } else if (i4 == 3) {
            f = (i3 * 16) / (i2 * 9);
        } else {
            f = i4 != 4 ? 1.0f : (i3 * 121) / (i2 * 100);
        }
        MediaFormat createVideoFormat = MediaFormat.createVideoFormat(null, "video/mpeg2", -1, -1, -1L, i2, i3, Collections.singletonList(copyOf), -1, f);
        long j = 0;
        int i5 = (copyOf[7] & 15) - 1;
        if (i5 >= 0) {
            double[] dArr = FRAME_RATE_VALUES;
            if (i5 < dArr.length) {
                double d = dArr[i5];
                int i6 = csdBuffer.sequenceExtensionPosition + 9;
                int i7 = (copyOf[i6] & 96) >> 5;
                int i8 = copyOf[i6] & 31;
                if (i7 != i8) {
                    double d2 = i7;
                    Double.isNaN(d2);
                    double d3 = i8 + 1;
                    Double.isNaN(d3);
                    d *= (d2 + 1.0d) / d3;
                }
                j = (long) (1000000.0d / d);
            }
        }
        return Pair.create(createVideoFormat, Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class CsdBuffer {
        public byte[] data;
        private boolean isFilling;
        public int length;
        public int sequenceExtensionPosition;

        public CsdBuffer(int initialCapacity) {
            this.data = new byte[initialCapacity];
        }

        public void reset() {
            this.isFilling = false;
            this.length = 0;
            this.sequenceExtensionPosition = 0;
        }

        public boolean onStartCode(int startCodeValue, int bytesAlreadyPassed) {
            if (this.isFilling) {
                if (this.sequenceExtensionPosition == 0 && startCodeValue == 181) {
                    this.sequenceExtensionPosition = this.length;
                } else {
                    this.length -= bytesAlreadyPassed;
                    this.isFilling = false;
                    return true;
                }
            } else if (startCodeValue == 179) {
                this.isFilling = true;
            }
            return false;
        }

        public void onData(byte[] newData, int offset, int limit) {
            if (!this.isFilling) {
                return;
            }
            int i = limit - offset;
            byte[] bArr = this.data;
            int length = bArr.length;
            int i2 = this.length;
            if (length < i2 + i) {
                this.data = Arrays.copyOf(bArr, (i2 + i) * 2);
            }
            System.arraycopy(newData, offset, this.data, this.length, i);
            this.length += i;
        }
    }
}
