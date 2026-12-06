package com.google.android.exoplayer.extractor.ogg;

import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.extractor.PositionHolder;
import com.google.android.exoplayer.extractor.SeekMap;
import com.google.android.exoplayer.util.FlacSeekTable;
import com.google.android.exoplayer.util.FlacStreamInfo;
import com.google.android.exoplayer.util.FlacUtil;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes.dex */
final class FlacReader extends StreamReader {
    private boolean firstAudioPacketProcessed;
    private FlacSeekTable seekTable;
    private FlacStreamInfo streamInfo;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean verifyBitstreamType(ParsableByteArray data) {
        return data.readUnsignedByte() == 127 && data.readUnsignedInt() == 1179402563;
    }

    @Override // com.google.android.exoplayer.extractor.ogg.StreamReader
    public int read(ExtractorInput input, PositionHolder seekPosition) throws IOException, InterruptedException {
        long position = input.getPosition();
        if (this.oggParser.readPacket(input, this.scratch)) {
            byte[] bArr = this.scratch.data;
            if (this.streamInfo == null) {
                this.streamInfo = new FlacStreamInfo(bArr, 17);
                byte[] copyOfRange = Arrays.copyOfRange(bArr, 9, this.scratch.limit());
                copyOfRange[4] = Byte.MIN_VALUE;
                this.trackOutput.format(MediaFormat.createAudioFormat(null, "audio/x-flac", this.streamInfo.bitRate(), -1, this.streamInfo.durationUs(), this.streamInfo.channels, this.streamInfo.sampleRate, Collections.singletonList(copyOfRange), null));
            } else if (bArr[0] == -1) {
                if (!this.firstAudioPacketProcessed) {
                    if (this.seekTable != null) {
                        this.extractorOutput.seekMap(this.seekTable.createSeekMap(position, this.streamInfo.sampleRate));
                        this.seekTable = null;
                    } else {
                        this.extractorOutput.seekMap(SeekMap.UNSEEKABLE);
                    }
                    this.firstAudioPacketProcessed = true;
                }
                this.trackOutput.sampleData(this.scratch, this.scratch.limit());
                this.scratch.setPosition(0);
                this.trackOutput.sampleMetadata(FlacUtil.extractSampleTimestamp(this.streamInfo, this.scratch), 1, this.scratch.limit(), 0, null);
            } else if ((bArr[0] & Byte.MAX_VALUE) == 3 && this.seekTable == null) {
                this.seekTable = FlacSeekTable.parseSeekTable(this.scratch);
            }
            this.scratch.reset();
            return 0;
        }
        return -1;
    }
}
