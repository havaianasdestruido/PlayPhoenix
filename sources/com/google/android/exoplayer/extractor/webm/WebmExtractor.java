package com.google.android.exoplayer.extractor.webm;

import android.support.v4.app.FragmentTransaction;
import android.util.Pair;
import android.util.SparseArray;
import com.google.android.exoplayer.ColorInfo;
import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.drm.DrmInitData;
import com.google.android.exoplayer.extractor.ChunkIndex;
import com.google.android.exoplayer.extractor.Extractor;
import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.extractor.ExtractorOutput;
import com.google.android.exoplayer.extractor.PositionHolder;
import com.google.android.exoplayer.extractor.SeekMap;
import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.LongArray;
import com.google.android.exoplayer.util.MimeTypes;
import com.google.android.exoplayer.util.NalUnitUtil;
import com.google.android.exoplayer.util.ParsableByteArray;
import com.google.android.exoplayer.util.Util;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* loaded from: classes.dex */
public class WebmExtractor implements Extractor {
    private static final byte[] SUBRIP_PREFIX = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] SUBRIP_TIMECODE_EMPTY = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
    private static final UUID WAVE_SUBFORMAT_PCM = new UUID(72057594037932032L, -9223371306706625679L);
    private long blockDurationUs;
    private int blockFlags;
    private int blockLacingSampleCount;
    private int blockLacingSampleIndex;
    private int[] blockLacingSampleSizes;
    private int blockState;
    private long blockTimeUs;
    private int blockTrackNumber;
    private int blockTrackNumberLength;
    private long clusterTimecodeUs;
    private LongArray cueClusterPositions;
    private LongArray cueTimesUs;
    private long cuesContentPosition;
    private Track currentTrack;
    private long durationTimecode;
    private long durationUs;
    private final ParsableByteArray encryptionInitializationVector;
    private final ParsableByteArray encryptionSubsampleData;
    private ByteBuffer encryptionSubsampleDataBuffer;
    private ExtractorOutput extractorOutput;
    private final ParsableByteArray nalLength;
    private final ParsableByteArray nalStartCode;
    private final EbmlReader reader;
    private int sampleBytesRead;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private boolean sampleEncodingHandled;
    private boolean sampleInitializationVectorRead;
    private int samplePartitionCount;
    private boolean samplePartitionCountRead;
    private boolean sampleRead;
    private boolean sampleSeenReferenceBlock;
    private byte sampleSignalByte;
    private boolean sampleSignalByteRead;
    private final ParsableByteArray sampleStrippedBytes;
    private final ParsableByteArray scratch;
    private int seekEntryId;
    private final ParsableByteArray seekEntryIdBytes;
    private long seekEntryPosition;
    private boolean seekForCues;
    private final boolean seekForCuesEnabled;
    private long seekPositionAfterBuildingCues;
    private boolean seenClusterPositionForCurrentCuePoint;
    private long segmentContentPosition;
    private long segmentContentSize;
    private boolean sentDrmInitData;
    private boolean sentSeekMap;
    private final ParsableByteArray subripSample;
    private long timecodeScale;
    private final SparseArray<Track> tracks;
    private final VarintReader varintReader;
    private final ParsableByteArray vorbisNumPageSamples;

    public WebmExtractor() {
        this(new DefaultEbmlReader(), 0);
    }

    WebmExtractor(EbmlReader reader, int flags) {
        this.segmentContentPosition = -1L;
        this.segmentContentSize = -1L;
        this.timecodeScale = -1L;
        this.durationTimecode = -1L;
        this.durationUs = -1L;
        this.cuesContentPosition = -1L;
        this.seekPositionAfterBuildingCues = -1L;
        this.clusterTimecodeUs = -1L;
        this.reader = reader;
        reader.init(new InnerEbmlReaderOutput());
        this.seekForCuesEnabled = (flags & 1) == 0;
        this.varintReader = new VarintReader();
        this.tracks = new SparseArray<>();
        this.scratch = new ParsableByteArray(4);
        this.vorbisNumPageSamples = new ParsableByteArray(ByteBuffer.allocate(4).putInt(-1).array());
        this.seekEntryIdBytes = new ParsableByteArray(4);
        this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
        this.nalLength = new ParsableByteArray(4);
        this.sampleStrippedBytes = new ParsableByteArray();
        this.subripSample = new ParsableByteArray();
        this.encryptionInitializationVector = new ParsableByteArray(8);
        this.encryptionSubsampleData = new ParsableByteArray();
    }

    @Override // com.google.android.exoplayer.extractor.Extractor
    public boolean sniff(ExtractorInput input) throws IOException, InterruptedException {
        return new Sniffer().sniff(input);
    }

    @Override // com.google.android.exoplayer.extractor.Extractor
    public void init(ExtractorOutput output) {
        this.extractorOutput = output;
    }

    @Override // com.google.android.exoplayer.extractor.Extractor
    public void seek() {
        this.clusterTimecodeUs = -1L;
        this.blockState = 0;
        this.reader.reset();
        this.varintReader.reset();
        resetSample();
    }

    @Override // com.google.android.exoplayer.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer.extractor.Extractor
    public int read(ExtractorInput input, PositionHolder seekPosition) throws IOException, InterruptedException {
        this.sampleRead = false;
        boolean z = true;
        while (z && !this.sampleRead) {
            z = this.reader.read(input);
            if (z && maybeSeekForCues(seekPosition, input.getPosition())) {
                return 1;
            }
        }
        return z ? 0 : -1;
    }

    protected int getElementType(int id) {
        switch (id) {
            case 131:
            case 155:
            case 159:
            case 176:
            case 179:
            case 186:
            case 215:
            case 231:
            case 241:
            case 251:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 22186:
            case 22203:
            case 25188:
            case 2352003:
            case 2807729:
                return 2;
            case 134:
            case 17026:
            case 2274716:
                return 3;
            case 160:
            case 174:
            case 183:
            case 187:
            case 224:
            case 225:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case 161:
            case 163:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case 181:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
                return 5;
            default:
                return 0;
        }
    }

    boolean isLevel1Element(int id) {
        return id == 357149030 || id == 524531317 || id == 475249515 || id == 374648427;
    }

    protected void startMasterElement(int id, long contentPosition, long contentSize) throws ParserException {
        if (id == 160) {
            this.sampleSeenReferenceBlock = false;
        } else if (id == 174) {
            this.currentTrack = new Track();
        } else if (id == 187) {
            this.seenClusterPositionForCurrentCuePoint = false;
        } else if (id == 19899) {
            this.seekEntryId = -1;
            this.seekEntryPosition = -1L;
        } else if (id == 20533) {
            this.currentTrack.hasContentEncryption = true;
        } else if (id == 21968) {
            this.currentTrack.hasColorInfo = true;
        } else if (id == 408125543) {
            long j = this.segmentContentPosition;
            if (j != -1 && j != contentPosition) {
                throw new ParserException("Multiple Segment elements not supported");
            }
            this.segmentContentPosition = contentPosition;
            this.segmentContentSize = contentSize;
        } else if (id == 475249515) {
            this.cueTimesUs = new LongArray();
            this.cueClusterPositions = new LongArray();
        } else if (id == 524531317 && !this.sentSeekMap) {
            if (this.seekForCuesEnabled && this.cuesContentPosition != -1) {
                this.seekForCues = true;
                return;
            }
            this.extractorOutput.seekMap(SeekMap.UNSEEKABLE);
            this.sentSeekMap = true;
        }
    }

    void endMasterElement(int id) throws ParserException {
        if (id == 160) {
            if (this.blockState != 2) {
                return;
            }
            if (!this.sampleSeenReferenceBlock) {
                this.blockFlags |= 1;
            }
            commitSampleToOutput(this.tracks.get(this.blockTrackNumber), this.blockTimeUs);
            this.blockState = 0;
        } else if (id == 174) {
            if (isCodecSupported(this.currentTrack.codecId)) {
                Track track = this.currentTrack;
                track.initializeOutput(this.extractorOutput, track.number, this.durationUs);
                this.tracks.put(this.currentTrack.number, this.currentTrack);
            }
            this.currentTrack = null;
        } else if (id == 19899) {
            int i = this.seekEntryId;
            if (i != -1) {
                long j = this.seekEntryPosition;
                if (j != -1) {
                    if (i == 475249515) {
                        this.cuesContentPosition = j;
                        return;
                    }
                    return;
                }
            }
            throw new ParserException("Mandatory element SeekID or SeekPosition not found");
        } else if (id == 25152) {
            if (this.currentTrack.hasContentEncryption) {
                if (this.currentTrack.encryptionKeyId == null) {
                    throw new ParserException("Encrypted Track found but ContentEncKeyID was not found");
                }
                if (!this.sentDrmInitData) {
                    this.extractorOutput.drmInitData(new DrmInitData.Universal(new DrmInitData.SchemeInitData("video/webm", this.currentTrack.encryptionKeyId)));
                    this.sentDrmInitData = true;
                }
            }
        } else if (id == 28032) {
            if (this.currentTrack.hasContentEncryption && this.currentTrack.sampleStrippedBytes != null) {
                throw new ParserException("Combining encryption and compression is not supported");
            }
        } else if (id == 357149030) {
            if (this.timecodeScale == -1) {
                this.timecodeScale = 1000000L;
            }
            long j2 = this.durationTimecode;
            if (j2 != -1) {
                this.durationUs = scaleTimecodeToUs(j2);
            }
        } else if (id != 374648427) {
            if (id == 475249515 && !this.sentSeekMap) {
                this.extractorOutput.seekMap(buildSeekMap());
                this.sentSeekMap = true;
            }
        } else if (this.tracks.size() == 0) {
            throw new ParserException("No valid tracks were found");
        } else {
            this.extractorOutput.endTracks();
        }
    }

    protected void integerElement(int id, long value) throws ParserException {
        if (id == 20529) {
            if (value != 0) {
                StringBuilder sb = new StringBuilder(55);
                sb.append("ContentEncodingOrder ");
                sb.append(value);
                sb.append(" not supported");
                throw new ParserException(sb.toString());
            }
        } else if (id != 20530) {
            switch (id) {
                case 131:
                    this.currentTrack.type = (int) value;
                    return;
                case 155:
                    this.blockDurationUs = scaleTimecodeToUs(value);
                    return;
                case 159:
                    this.currentTrack.channelCount = (int) value;
                    return;
                case 176:
                    this.currentTrack.width = (int) value;
                    return;
                case 179:
                    this.cueTimesUs.add(scaleTimecodeToUs(value));
                    return;
                case 186:
                    this.currentTrack.height = (int) value;
                    return;
                case 215:
                    this.currentTrack.number = (int) value;
                    return;
                case 231:
                    this.clusterTimecodeUs = scaleTimecodeToUs(value);
                    return;
                case 241:
                    if (!this.seenClusterPositionForCurrentCuePoint) {
                        this.cueClusterPositions.add(value);
                        this.seenClusterPositionForCurrentCuePoint = true;
                        return;
                    }
                    return;
                case 251:
                    this.sampleSeenReferenceBlock = true;
                    return;
                case 16980:
                    if (value != 3) {
                        StringBuilder sb2 = new StringBuilder(50);
                        sb2.append("ContentCompAlgo ");
                        sb2.append(value);
                        sb2.append(" not supported");
                        throw new ParserException(sb2.toString());
                    }
                    return;
                case 17029:
                    if (value < 1 || value > 2) {
                        StringBuilder sb3 = new StringBuilder(53);
                        sb3.append("DocTypeReadVersion ");
                        sb3.append(value);
                        sb3.append(" not supported");
                        throw new ParserException(sb3.toString());
                    }
                    return;
                case 17143:
                    if (value != 1) {
                        StringBuilder sb4 = new StringBuilder(50);
                        sb4.append("EBMLReadVersion ");
                        sb4.append(value);
                        sb4.append(" not supported");
                        throw new ParserException(sb4.toString());
                    }
                    return;
                case 18401:
                    if (value != 5) {
                        StringBuilder sb5 = new StringBuilder(49);
                        sb5.append("ContentEncAlgo ");
                        sb5.append(value);
                        sb5.append(" not supported");
                        throw new ParserException(sb5.toString());
                    }
                    return;
                case 18408:
                    if (value != 1) {
                        StringBuilder sb6 = new StringBuilder(56);
                        sb6.append("AESSettingsCipherMode ");
                        sb6.append(value);
                        sb6.append(" not supported");
                        throw new ParserException(sb6.toString());
                    }
                    return;
                case 21420:
                    this.seekEntryPosition = value + this.segmentContentPosition;
                    return;
                case 21432:
                    int i = (int) value;
                    if (i == 0) {
                        this.currentTrack.stereoMode = 0;
                        return;
                    } else if (i == 1) {
                        this.currentTrack.stereoMode = 2;
                        return;
                    } else if (i == 3) {
                        this.currentTrack.stereoMode = 1;
                        return;
                    } else if (i == 15) {
                        this.currentTrack.stereoMode = 3;
                        return;
                    } else {
                        return;
                    }
                case 21680:
                    this.currentTrack.displayWidth = (int) value;
                    return;
                case 21682:
                    this.currentTrack.displayUnit = (int) value;
                    return;
                case 21690:
                    this.currentTrack.displayHeight = (int) value;
                    return;
                case 22186:
                    this.currentTrack.codecDelayNs = value;
                    return;
                case 22203:
                    this.currentTrack.seekPreRollNs = value;
                    return;
                case 25188:
                    this.currentTrack.audioBitDepth = (int) value;
                    return;
                case 2352003:
                    this.currentTrack.defaultSampleDurationNs = (int) value;
                    return;
                case 2807729:
                    this.timecodeScale = value;
                    return;
                default:
                    switch (id) {
                        case 21945:
                            int i2 = (int) value;
                            if (i2 == 1) {
                                this.currentTrack.colorRange = 2;
                                return;
                            } else if (i2 == 2) {
                                this.currentTrack.colorRange = 1;
                                return;
                            } else {
                                return;
                            }
                        case 21946:
                            int i3 = (int) value;
                            if (i3 != 1) {
                                if (i3 == 16) {
                                    this.currentTrack.colorTransfer = 6;
                                    return;
                                } else if (i3 == 18) {
                                    this.currentTrack.colorTransfer = 7;
                                    return;
                                } else if (i3 != 6 && i3 != 7) {
                                    return;
                                }
                            }
                            this.currentTrack.colorTransfer = 3;
                            return;
                        case 21947:
                            this.currentTrack.hasColorInfo = true;
                            int i4 = (int) value;
                            if (i4 == 1) {
                                this.currentTrack.colorSpace = 1;
                                return;
                            } else if (i4 == 9) {
                                this.currentTrack.colorSpace = 6;
                                return;
                            } else if (i4 == 4 || i4 == 5 || i4 == 6 || i4 == 7) {
                                this.currentTrack.colorSpace = 2;
                                return;
                            } else {
                                return;
                            }
                        case 21948:
                            this.currentTrack.maxContentLuminance = (int) value;
                            return;
                        case 21949:
                            this.currentTrack.maxFrameAverageLuminance = (int) value;
                            return;
                        default:
                            return;
                    }
            }
        } else if (value != 1) {
            StringBuilder sb7 = new StringBuilder(55);
            sb7.append("ContentEncodingScope ");
            sb7.append(value);
            sb7.append(" not supported");
            throw new ParserException(sb7.toString());
        }
    }

    void floatElement(int id, double value) {
        if (id == 181) {
            this.currentTrack.sampleRate = (int) value;
        } else if (id == 17545) {
            this.durationTimecode = (long) value;
        } else {
            switch (id) {
                case 21969:
                    this.currentTrack.primaryRChromaticityX = (float) value;
                    return;
                case 21970:
                    this.currentTrack.primaryRChromaticityY = (float) value;
                    return;
                case 21971:
                    this.currentTrack.primaryGChromaticityX = (float) value;
                    return;
                case 21972:
                    this.currentTrack.primaryGChromaticityY = (float) value;
                    return;
                case 21973:
                    this.currentTrack.primaryBChromaticityX = (float) value;
                    return;
                case 21974:
                    this.currentTrack.primaryBChromaticityY = (float) value;
                    return;
                case 21975:
                    this.currentTrack.whitePointChromaticityX = (float) value;
                    return;
                case 21976:
                    this.currentTrack.whitePointChromaticityY = (float) value;
                    return;
                case 21977:
                    this.currentTrack.maxMasteringLuminance = (float) value;
                    return;
                case 21978:
                    this.currentTrack.minMasteringLuminance = (float) value;
                    return;
                default:
                    return;
            }
        }
    }

    void stringElement(int id, String value) throws ParserException {
        if (id == 134) {
            this.currentTrack.codecId = value;
        } else if (id != 17026) {
            if (id != 2274716) {
                return;
            }
            this.currentTrack.language = value;
        } else if (!"webm".equals(value) && !"matroska".equals(value)) {
            StringBuilder sb = new StringBuilder(String.valueOf(value).length() + 22);
            sb.append("DocType ");
            sb.append(value);
            sb.append(" not supported");
            throw new ParserException(sb.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x020a, code lost:
        throw new com.google.android.exoplayer.ParserException("EBML lacing sample size out of range.");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void binaryElement(int r20, int r21, com.google.android.exoplayer.extractor.ExtractorInput r22) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 712
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer.extractor.webm.WebmExtractor.binaryElement(int, int, com.google.android.exoplayer.extractor.ExtractorInput):void");
    }

    private void commitSampleToOutput(Track track, long timeUs) {
        if ("S_TEXT/UTF8".equals(track.codecId)) {
            writeSubripSample(track);
        }
        track.output.sampleMetadata(timeUs, this.blockFlags, this.sampleBytesWritten, 0, track.encryptionKeyId);
        this.sampleRead = true;
        resetSample();
    }

    private void resetSample() {
        this.sampleBytesRead = 0;
        this.sampleBytesWritten = 0;
        this.sampleCurrentNalBytesRemaining = 0;
        this.sampleEncodingHandled = false;
        this.sampleSignalByteRead = false;
        this.samplePartitionCountRead = false;
        this.samplePartitionCount = 0;
        this.sampleSignalByte = (byte) 0;
        this.sampleInitializationVectorRead = false;
        this.sampleStrippedBytes.reset();
    }

    private void readScratch(ExtractorInput input, int requiredLength) throws IOException, InterruptedException {
        if (this.scratch.limit() >= requiredLength) {
            return;
        }
        if (this.scratch.capacity() < requiredLength) {
            ParsableByteArray parsableByteArray = this.scratch;
            parsableByteArray.reset(Arrays.copyOf(parsableByteArray.data, Math.max(this.scratch.data.length * 2, requiredLength)), this.scratch.limit());
        }
        input.readFully(this.scratch.data, this.scratch.limit(), requiredLength - this.scratch.limit());
        this.scratch.setLimit(requiredLength);
    }

    private void writeSampleData(ExtractorInput input, Track track, int size) throws IOException, InterruptedException {
        int i;
        if ("S_TEXT/UTF8".equals(track.codecId)) {
            int length = SUBRIP_PREFIX.length + size;
            if (this.subripSample.capacity() < length) {
                this.subripSample.data = Arrays.copyOf(SUBRIP_PREFIX, length + size);
            }
            input.readFully(this.subripSample.data, SUBRIP_PREFIX.length, size);
            this.subripSample.setPosition(0);
            this.subripSample.setLimit(length);
            return;
        }
        TrackOutput trackOutput = track.output;
        if (!this.sampleEncodingHandled) {
            if (track.hasContentEncryption) {
                this.blockFlags &= -3;
                if (!this.sampleSignalByteRead) {
                    input.readFully(this.scratch.data, 0, 1);
                    this.sampleBytesRead++;
                    if ((this.scratch.data[0] & 128) == 128) {
                        throw new ParserException("Extension bit is set in signal byte");
                    }
                    this.sampleSignalByte = this.scratch.data[0];
                    this.sampleSignalByteRead = true;
                }
                if ((this.sampleSignalByte & 1) == 1) {
                    boolean z = (this.sampleSignalByte & 2) == 2;
                    this.blockFlags |= 2;
                    if (!this.sampleInitializationVectorRead) {
                        input.readFully(this.encryptionInitializationVector.data, 0, 8);
                        this.sampleBytesRead += 8;
                        this.sampleInitializationVectorRead = true;
                        this.scratch.data[0] = (byte) ((z ? 128 : 0) | 8);
                        this.scratch.setPosition(0);
                        trackOutput.sampleData(this.scratch, 1);
                        this.sampleBytesWritten++;
                        this.encryptionInitializationVector.setPosition(0);
                        trackOutput.sampleData(this.encryptionInitializationVector, 8);
                        this.sampleBytesWritten += 8;
                    }
                    if (z) {
                        if (!this.samplePartitionCountRead) {
                            input.readFully(this.scratch.data, 0, 1);
                            this.sampleBytesRead++;
                            this.scratch.setPosition(0);
                            this.samplePartitionCount = this.scratch.readUnsignedByte();
                            this.samplePartitionCountRead = true;
                        }
                        int i2 = this.samplePartitionCount * 4;
                        if (this.scratch.limit() < i2) {
                            this.scratch.reset(new byte[i2], i2);
                        }
                        input.readFully(this.scratch.data, 0, i2);
                        this.sampleBytesRead += i2;
                        this.scratch.setPosition(0);
                        this.scratch.setLimit(i2);
                        short s = (short) ((this.samplePartitionCount / 2) + 1);
                        int i3 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.encryptionSubsampleDataBuffer;
                        if (byteBuffer == null || byteBuffer.capacity() < i3) {
                            this.encryptionSubsampleDataBuffer = ByteBuffer.allocate(i3);
                        }
                        this.encryptionSubsampleDataBuffer.position(0);
                        this.encryptionSubsampleDataBuffer.putShort(s);
                        int i4 = 0;
                        int i5 = 0;
                        while (true) {
                            i = this.samplePartitionCount;
                            if (i4 >= i) {
                                break;
                            }
                            int readUnsignedIntToInt = this.scratch.readUnsignedIntToInt();
                            if (i4 % 2 == 0) {
                                this.encryptionSubsampleDataBuffer.putShort((short) (readUnsignedIntToInt - i5));
                            } else {
                                this.encryptionSubsampleDataBuffer.putInt(readUnsignedIntToInt - i5);
                            }
                            i4++;
                            i5 = readUnsignedIntToInt;
                        }
                        int i6 = (size - this.sampleBytesRead) - i5;
                        if (i % 2 == 1) {
                            this.encryptionSubsampleDataBuffer.putInt(i6);
                        } else {
                            this.encryptionSubsampleDataBuffer.putShort((short) i6);
                            this.encryptionSubsampleDataBuffer.putInt(0);
                        }
                        this.encryptionSubsampleData.reset(this.encryptionSubsampleDataBuffer.array(), i3);
                        trackOutput.sampleData(this.encryptionSubsampleData, i3);
                        this.sampleBytesWritten += i3;
                    }
                }
            } else if (track.sampleStrippedBytes != null) {
                this.sampleStrippedBytes.reset(track.sampleStrippedBytes, track.sampleStrippedBytes.length);
            }
            this.sampleEncodingHandled = true;
        }
        int limit = size + this.sampleStrippedBytes.limit();
        if (!"V_MPEG4/ISO/AVC".equals(track.codecId) && !"V_MPEGH/ISO/HEVC".equals(track.codecId)) {
            while (true) {
                int i7 = this.sampleBytesRead;
                if (i7 >= limit) {
                    break;
                }
                readToOutput(input, trackOutput, limit - i7);
            }
        } else {
            byte[] bArr = this.nalLength.data;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i8 = track.nalUnitLengthFieldLength;
            int i9 = 4 - track.nalUnitLengthFieldLength;
            while (this.sampleBytesRead < limit) {
                int i10 = this.sampleCurrentNalBytesRemaining;
                if (i10 == 0) {
                    readToTarget(input, bArr, i9, i8);
                    this.nalLength.setPosition(0);
                    this.sampleCurrentNalBytesRemaining = this.nalLength.readUnsignedIntToInt();
                    this.nalStartCode.setPosition(0);
                    trackOutput.sampleData(this.nalStartCode, 4);
                    this.sampleBytesWritten += 4;
                } else {
                    this.sampleCurrentNalBytesRemaining = i10 - readToOutput(input, trackOutput, i10);
                }
            }
        }
        if ("A_VORBIS".equals(track.codecId)) {
            this.vorbisNumPageSamples.setPosition(0);
            trackOutput.sampleData(this.vorbisNumPageSamples, 4);
            this.sampleBytesWritten += 4;
        }
    }

    private void writeSubripSample(Track track) {
        setSubripSampleEndTimecode(this.subripSample.data, this.blockDurationUs);
        TrackOutput trackOutput = track.output;
        ParsableByteArray parsableByteArray = this.subripSample;
        trackOutput.sampleData(parsableByteArray, parsableByteArray.limit());
        this.sampleBytesWritten += this.subripSample.limit();
    }

    private static void setSubripSampleEndTimecode(byte[] subripSampleData, long timeUs) {
        byte[] bytes;
        if (timeUs == -1) {
            bytes = SUBRIP_TIMECODE_EMPTY;
        } else {
            int i = (int) (timeUs / 3600000000L);
            long j = timeUs - (i * 3600000000L);
            int i2 = (int) (j / 60000000);
            long j2 = j - (60000000 * i2);
            int i3 = (int) (j2 / 1000000);
            bytes = String.format(Locale.US, "%02d:%02d:%02d,%03d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j2 - (1000000 * i3)) / 1000))).getBytes();
        }
        System.arraycopy(bytes, 0, subripSampleData, 19, 12);
    }

    private void readToTarget(ExtractorInput input, byte[] target, int offset, int length) throws IOException, InterruptedException {
        int min = Math.min(length, this.sampleStrippedBytes.bytesLeft());
        input.readFully(target, offset + min, length - min);
        if (min > 0) {
            this.sampleStrippedBytes.readBytes(target, offset, min);
        }
        this.sampleBytesRead += length;
    }

    private int readToOutput(ExtractorInput input, TrackOutput output, int length) throws IOException, InterruptedException {
        int sampleData;
        int bytesLeft = this.sampleStrippedBytes.bytesLeft();
        if (bytesLeft > 0) {
            sampleData = Math.min(length, bytesLeft);
            output.sampleData(this.sampleStrippedBytes, sampleData);
        } else {
            sampleData = output.sampleData(input, length, false);
        }
        this.sampleBytesRead += sampleData;
        this.sampleBytesWritten += sampleData;
        return sampleData;
    }

    private SeekMap buildSeekMap() {
        LongArray longArray;
        LongArray longArray2;
        if (this.segmentContentPosition == -1 || this.durationUs == -1 || (longArray = this.cueTimesUs) == null || longArray.size() == 0 || (longArray2 = this.cueClusterPositions) == null || longArray2.size() != this.cueTimesUs.size()) {
            this.cueTimesUs = null;
            this.cueClusterPositions = null;
            return SeekMap.UNSEEKABLE;
        }
        int size = this.cueTimesUs.size();
        int[] iArr = new int[size];
        long[] jArr = new long[size];
        long[] jArr2 = new long[size];
        long[] jArr3 = new long[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            jArr3[i2] = this.cueTimesUs.get(i2);
            jArr[i2] = this.segmentContentPosition + this.cueClusterPositions.get(i2);
        }
        while (true) {
            int i3 = size - 1;
            if (i < i3) {
                int i4 = i + 1;
                iArr[i] = (int) (jArr[i4] - jArr[i]);
                jArr2[i] = jArr3[i4] - jArr3[i];
                i = i4;
            } else {
                iArr[i3] = (int) ((this.segmentContentPosition + this.segmentContentSize) - jArr[i3]);
                jArr2[i3] = this.durationUs - jArr3[i3];
                this.cueTimesUs = null;
                this.cueClusterPositions = null;
                return new ChunkIndex(iArr, jArr, jArr2, jArr3);
            }
        }
    }

    private boolean maybeSeekForCues(PositionHolder seekPosition, long currentPosition) {
        if (this.seekForCues) {
            this.seekPositionAfterBuildingCues = currentPosition;
            seekPosition.position = this.cuesContentPosition;
            this.seekForCues = false;
            return true;
        }
        if (this.sentSeekMap) {
            long j = this.seekPositionAfterBuildingCues;
            if (j != -1) {
                seekPosition.position = j;
                this.seekPositionAfterBuildingCues = -1L;
                return true;
            }
        }
        return false;
    }

    private long scaleTimecodeToUs(long unscaledTimecode) throws ParserException {
        long j = this.timecodeScale;
        if (j == -1) {
            throw new ParserException("Can't scale timecode prior to timecodeScale being set.");
        }
        return Util.scaleLargeTimestamp(unscaledTimecode, j, 1000L);
    }

    private static boolean isCodecSupported(String codecId) {
        return "V_VP8".equals(codecId) || "V_VP9".equals(codecId) || "V_MPEG2".equals(codecId) || "V_MPEG4/ISO/SP".equals(codecId) || "V_MPEG4/ISO/ASP".equals(codecId) || "V_MPEG4/ISO/AP".equals(codecId) || "V_MPEG4/ISO/AVC".equals(codecId) || "V_MPEGH/ISO/HEVC".equals(codecId) || "V_MS/VFW/FOURCC".equals(codecId) || "A_OPUS".equals(codecId) || "A_VORBIS".equals(codecId) || "A_AAC".equals(codecId) || "A_MPEG/L3".equals(codecId) || "A_AC3".equals(codecId) || "A_EAC3".equals(codecId) || "A_TRUEHD".equals(codecId) || "A_DTS".equals(codecId) || "A_DTS/EXPRESS".equals(codecId) || "A_DTS/LOSSLESS".equals(codecId) || "A_FLAC".equals(codecId) || "A_MS/ACM".equals(codecId) || "A_PCM/INT/LIT".equals(codecId) || "S_TEXT/UTF8".equals(codecId) || "S_VOBSUB".equals(codecId) || "S_HDMV/PGS".equals(codecId);
    }

    private static int[] ensureArrayCapacity(int[] array, int length) {
        if (array == null) {
            return new int[length];
        }
        if (array.length >= length) {
            return array;
        }
        return new int[Math.max(array.length * 2, length)];
    }

    /* loaded from: classes.dex */
    private final class InnerEbmlReaderOutput implements EbmlReaderOutput {
        private InnerEbmlReaderOutput() {
        }

        @Override // com.google.android.exoplayer.extractor.webm.EbmlReaderOutput
        public int getElementType(int id) {
            return WebmExtractor.this.getElementType(id);
        }

        @Override // com.google.android.exoplayer.extractor.webm.EbmlReaderOutput
        public boolean isLevel1Element(int id) {
            return WebmExtractor.this.isLevel1Element(id);
        }

        @Override // com.google.android.exoplayer.extractor.webm.EbmlReaderOutput
        public void startMasterElement(int id, long contentPosition, long contentSize) throws ParserException {
            WebmExtractor.this.startMasterElement(id, contentPosition, contentSize);
        }

        @Override // com.google.android.exoplayer.extractor.webm.EbmlReaderOutput
        public void endMasterElement(int id) throws ParserException {
            WebmExtractor.this.endMasterElement(id);
        }

        @Override // com.google.android.exoplayer.extractor.webm.EbmlReaderOutput
        public void integerElement(int id, long value) throws ParserException {
            WebmExtractor.this.integerElement(id, value);
        }

        @Override // com.google.android.exoplayer.extractor.webm.EbmlReaderOutput
        public void floatElement(int id, double value) throws ParserException {
            WebmExtractor.this.floatElement(id, value);
        }

        @Override // com.google.android.exoplayer.extractor.webm.EbmlReaderOutput
        public void stringElement(int id, String value) throws ParserException {
            WebmExtractor.this.stringElement(id, value);
        }

        @Override // com.google.android.exoplayer.extractor.webm.EbmlReaderOutput
        public void binaryElement(int id, int contentsSize, ExtractorInput input) throws IOException, InterruptedException {
            WebmExtractor.this.binaryElement(id, contentsSize, input);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class Track {
        public int audioBitDepth;
        public int channelCount;
        public long codecDelayNs;
        public String codecId;
        public byte[] codecPrivate;
        public int colorRange;
        public int colorSpace;
        public int colorTransfer;
        public int defaultSampleDurationNs;
        public int displayHeight;
        public int displayUnit;
        public int displayWidth;
        public byte[] encryptionKeyId;
        public boolean hasColorInfo;
        public boolean hasContentEncryption;
        public int height;
        private String language;
        public int maxContentLuminance;
        public int maxFrameAverageLuminance;
        public float maxMasteringLuminance;
        public float minMasteringLuminance;
        public int nalUnitLengthFieldLength;
        public int number;
        public TrackOutput output;
        public float primaryBChromaticityX;
        public float primaryBChromaticityY;
        public float primaryGChromaticityX;
        public float primaryGChromaticityY;
        public float primaryRChromaticityX;
        public float primaryRChromaticityY;
        public byte[] projectionData;
        public int sampleRate;
        public byte[] sampleStrippedBytes;
        public long seekPreRollNs;
        public int stereoMode;
        public int type;
        public float whitePointChromaticityX;
        public float whitePointChromaticityY;
        public int width;

        private Track() {
            this.width = -1;
            this.height = -1;
            this.displayWidth = -1;
            this.displayHeight = -1;
            this.displayUnit = 0;
            this.projectionData = null;
            this.stereoMode = -1;
            this.hasColorInfo = false;
            this.colorSpace = -1;
            this.colorTransfer = -1;
            this.colorRange = -1;
            this.maxContentLuminance = 1000;
            this.maxFrameAverageLuminance = 200;
            this.primaryRChromaticityX = -1.0f;
            this.primaryRChromaticityY = -1.0f;
            this.primaryGChromaticityX = -1.0f;
            this.primaryGChromaticityY = -1.0f;
            this.primaryBChromaticityX = -1.0f;
            this.primaryBChromaticityY = -1.0f;
            this.whitePointChromaticityX = -1.0f;
            this.whitePointChromaticityY = -1.0f;
            this.maxMasteringLuminance = -1.0f;
            this.minMasteringLuminance = -1.0f;
            this.channelCount = 1;
            this.audioBitDepth = -1;
            this.sampleRate = 8000;
            this.codecDelayNs = 0L;
            this.seekPreRollNs = 0L;
            this.language = "eng";
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public void initializeOutput(ExtractorOutput output, int trackId, long durationUs) throws ParserException {
            char c;
            String str;
            List<byte[]> list;
            int i;
            int i2;
            MediaFormat createImageFormat;
            int i3;
            float f;
            ColorInfo colorInfo;
            int i4;
            String str2 = this.codecId;
            switch (str2.hashCode()) {
                case -2095576542:
                    if (str2.equals("V_MPEG4/ISO/AP")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case -2095575984:
                    if (str2.equals("V_MPEG4/ISO/SP")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -1985379776:
                    if (str2.equals("A_MS/ACM")) {
                        c = 20;
                        break;
                    }
                    c = 65535;
                    break;
                case -1784763192:
                    if (str2.equals("A_TRUEHD")) {
                        c = 15;
                        break;
                    }
                    c = 65535;
                    break;
                case -1730367663:
                    if (str2.equals("A_VORBIS")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case -1482641357:
                    if (str2.equals("A_MPEG/L3")) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                case -1373388978:
                    if (str2.equals("V_MS/VFW/FOURCC")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case -538363189:
                    if (str2.equals("V_MPEG4/ISO/ASP")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case -538363109:
                    if (str2.equals("V_MPEG4/ISO/AVC")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case -425012669:
                    if (str2.equals("S_VOBSUB")) {
                        c = 23;
                        break;
                    }
                    c = 65535;
                    break;
                case -356037306:
                    if (str2.equals("A_DTS/LOSSLESS")) {
                        c = 18;
                        break;
                    }
                    c = 65535;
                    break;
                case 62923557:
                    if (str2.equals("A_AAC")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                case 62923603:
                    if (str2.equals("A_AC3")) {
                        c = '\r';
                        break;
                    }
                    c = 65535;
                    break;
                case 62927045:
                    if (str2.equals("A_DTS")) {
                        c = 16;
                        break;
                    }
                    c = 65535;
                    break;
                case 82338133:
                    if (str2.equals("V_VP8")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 82338134:
                    if (str2.equals("V_VP9")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 99146302:
                    if (str2.equals("S_HDMV/PGS")) {
                        c = 24;
                        break;
                    }
                    c = 65535;
                    break;
                case 542569478:
                    if (str2.equals("A_DTS/EXPRESS")) {
                        c = 17;
                        break;
                    }
                    c = 65535;
                    break;
                case 725957860:
                    if (str2.equals("A_PCM/INT/LIT")) {
                        c = 21;
                        break;
                    }
                    c = 65535;
                    break;
                case 855502857:
                    if (str2.equals("V_MPEGH/ISO/HEVC")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 1422270023:
                    if (str2.equals("S_TEXT/UTF8")) {
                        c = 22;
                        break;
                    }
                    c = 65535;
                    break;
                case 1809237540:
                    if (str2.equals("V_MPEG2")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 1950749482:
                    if (str2.equals("A_EAC3")) {
                        c = 14;
                        break;
                    }
                    c = 65535;
                    break;
                case 1950789798:
                    if (str2.equals("A_FLAC")) {
                        c = 19;
                        break;
                    }
                    c = 65535;
                    break;
                case 1951062397:
                    if (str2.equals("A_OPUS")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    str = "video/x-vnd.on2.vp8";
                    list = null;
                    i = -1;
                    i2 = -1;
                    break;
                case 1:
                    str = "video/x-vnd.on2.vp9";
                    list = null;
                    i = -1;
                    i2 = -1;
                    break;
                case 2:
                    str = "video/mpeg2";
                    list = null;
                    i = -1;
                    i2 = -1;
                    break;
                case 3:
                case 4:
                case 5:
                    byte[] bArr = this.codecPrivate;
                    list = bArr == null ? null : Collections.singletonList(bArr);
                    str = "video/mp4v-es";
                    i = -1;
                    i2 = -1;
                    break;
                case 6:
                    Pair<List<byte[]>, Integer> parseAvcCodecPrivate = parseAvcCodecPrivate(new ParsableByteArray(this.codecPrivate));
                    this.nalUnitLengthFieldLength = ((Integer) parseAvcCodecPrivate.second).intValue();
                    str = "video/avc";
                    list = (List) parseAvcCodecPrivate.first;
                    i = -1;
                    i2 = -1;
                    break;
                case 7:
                    Pair<List<byte[]>, Integer> parseHevcCodecPrivate = parseHevcCodecPrivate(new ParsableByteArray(this.codecPrivate));
                    this.nalUnitLengthFieldLength = ((Integer) parseHevcCodecPrivate.second).intValue();
                    str = "video/hevc";
                    list = (List) parseHevcCodecPrivate.first;
                    i = -1;
                    i2 = -1;
                    break;
                case '\b':
                    list = parseFourCcVc1Private(new ParsableByteArray(this.codecPrivate));
                    str = "video/wvc1";
                    i = -1;
                    i2 = -1;
                    break;
                case '\t':
                    list = parseVorbisCodecPrivate(this.codecPrivate);
                    str = "audio/vorbis";
                    i = FragmentTransaction.TRANSIT_EXIT_MASK;
                    i2 = -1;
                    break;
                case '\n':
                    ArrayList arrayList = new ArrayList(3);
                    arrayList.add(this.codecPrivate);
                    arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(this.codecDelayNs).array());
                    arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(this.seekPreRollNs).array());
                    list = arrayList;
                    str = "audio/opus";
                    i = 5760;
                    i2 = -1;
                    break;
                case 11:
                    list = Collections.singletonList(this.codecPrivate);
                    str = "audio/mp4a-latm";
                    i = -1;
                    i2 = -1;
                    break;
                case '\f':
                    str = "audio/mpeg";
                    list = null;
                    i = 4096;
                    i2 = -1;
                    break;
                case '\r':
                    str = "audio/ac3";
                    list = null;
                    i = -1;
                    i2 = -1;
                    break;
                case 14:
                    str = "audio/eac3";
                    list = null;
                    i = -1;
                    i2 = -1;
                    break;
                case 15:
                    str = "audio/true-hd";
                    list = null;
                    i = -1;
                    i2 = -1;
                    break;
                case 16:
                case 17:
                    str = "audio/vnd.dts";
                    list = null;
                    i = -1;
                    i2 = -1;
                    break;
                case 18:
                    str = "audio/vnd.dts.hd";
                    list = null;
                    i = -1;
                    i2 = -1;
                    break;
                case 19:
                    list = Collections.singletonList(this.codecPrivate);
                    str = "audio/x-flac";
                    i = -1;
                    i2 = -1;
                    break;
                case 20:
                    if (!parseMsAcmCodecPrivate(new ParsableByteArray(this.codecPrivate))) {
                        throw new ParserException("Non-PCM MS/ACM is unsupported");
                    }
                    int pcmEncoding = Util.getPcmEncoding(this.audioBitDepth);
                    if (pcmEncoding == 0) {
                        int i5 = this.audioBitDepth;
                        StringBuilder sb = new StringBuilder(38);
                        sb.append("Unsupported PCM bit depth: ");
                        sb.append(i5);
                        throw new ParserException(sb.toString());
                    }
                    i2 = pcmEncoding;
                    str = "audio/raw";
                    list = null;
                    i = -1;
                    break;
                case 21:
                    int pcmEncoding2 = Util.getPcmEncoding(this.audioBitDepth);
                    if (pcmEncoding2 == 0) {
                        int i6 = this.audioBitDepth;
                        StringBuilder sb2 = new StringBuilder(38);
                        sb2.append("Unsupported PCM bit depth: ");
                        sb2.append(i6);
                        throw new ParserException(sb2.toString());
                    }
                    i2 = pcmEncoding2;
                    str = "audio/raw";
                    list = null;
                    i = -1;
                    break;
                case 22:
                    str = "application/x-subrip";
                    list = null;
                    i = -1;
                    i2 = -1;
                    break;
                case 23:
                    list = Collections.singletonList(this.codecPrivate);
                    str = "application/vobsub";
                    i = -1;
                    i2 = -1;
                    break;
                case 24:
                    str = "application/pgs";
                    list = null;
                    i = -1;
                    i2 = -1;
                    break;
                default:
                    throw new ParserException("Unrecognized codec identifier.");
            }
            if (MimeTypes.isAudio(str)) {
                createImageFormat = MediaFormat.createAudioFormat(Integer.toString(trackId), str, -1, i, durationUs, this.channelCount, this.sampleRate, list, this.language, i2);
            } else if (MimeTypes.isVideo(str)) {
                if (this.displayUnit == 0) {
                    int i7 = this.displayWidth;
                    if (i7 == -1) {
                        i7 = this.width;
                    }
                    this.displayWidth = i7;
                    int i8 = this.displayHeight;
                    if (i8 == -1) {
                        i8 = this.height;
                    }
                    this.displayHeight = i8;
                }
                if ((i3 = this.displayWidth) != -1 && (i4 = this.displayHeight) != -1) {
                    f = (this.height * i3) / (this.width * i4);
                } else {
                    f = -1.0f;
                }
                if (!this.hasColorInfo) {
                    colorInfo = null;
                } else {
                    colorInfo = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, getHdrStaticInfo());
                }
                createImageFormat = MediaFormat.createVideoFormat(Integer.toString(trackId), str, -1, i, durationUs, this.width, this.height, list, -1, f, this.projectionData, this.stereoMode, colorInfo);
            } else if ("application/x-subrip".equals(str)) {
                createImageFormat = MediaFormat.createTextFormat(Integer.toString(trackId), str, -1, durationUs, this.language);
            } else if ("application/vobsub".equals(str) || "application/pgs".equals(str)) {
                createImageFormat = MediaFormat.createImageFormat(Integer.toString(trackId), str, -1, durationUs, list, this.language);
            } else {
                throw new ParserException("Unexpected MIME type.");
            }
            TrackOutput track = output.track(this.number);
            this.output = track;
            track.format(createImageFormat);
        }

        private byte[] getHdrStaticInfo() {
            if (this.primaryRChromaticityX == -1.0f || this.primaryRChromaticityY == -1.0f || this.primaryGChromaticityX == -1.0f || this.primaryGChromaticityY == -1.0f || this.primaryBChromaticityX == -1.0f || this.primaryBChromaticityY == -1.0f || this.whitePointChromaticityX == -1.0f || this.whitePointChromaticityY == -1.0f || this.maxMasteringLuminance == -1.0f || this.minMasteringLuminance == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer wrap = ByteBuffer.wrap(bArr);
            wrap.put((byte) 0);
            wrap.putShort((short) ((this.primaryRChromaticityX * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.primaryRChromaticityY * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.primaryGChromaticityX * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.primaryGChromaticityY * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.primaryBChromaticityX * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.primaryBChromaticityY * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.whitePointChromaticityX * 50000.0f) + 0.5f));
            wrap.putShort((short) ((this.whitePointChromaticityY * 50000.0f) + 0.5f));
            wrap.putShort((short) (this.maxMasteringLuminance + 0.5f));
            wrap.putShort((short) (this.minMasteringLuminance + 0.5f));
            wrap.putShort((short) this.maxContentLuminance);
            wrap.putShort((short) this.maxFrameAverageLuminance);
            return bArr;
        }

        private static List<byte[]> parseFourCcVc1Private(ParsableByteArray buffer) throws ParserException {
            try {
                buffer.skipBytes(16);
                long readLittleEndianUnsignedInt = buffer.readLittleEndianUnsignedInt();
                if (readLittleEndianUnsignedInt != 826496599) {
                    StringBuilder sb = new StringBuilder(57);
                    sb.append("Unsupported FourCC compression type: ");
                    sb.append(readLittleEndianUnsignedInt);
                    throw new ParserException(sb.toString());
                }
                byte[] bArr = buffer.data;
                for (int position = buffer.getPosition() + 20; position < bArr.length - 4; position++) {
                    if (bArr[position] == 0 && bArr[position + 1] == 0 && bArr[position + 2] == 1 && bArr[position + 3] == 15) {
                        return Collections.singletonList(Arrays.copyOfRange(bArr, position, bArr.length));
                    }
                }
                throw new ParserException("Failed to find FourCC VC1 initialization data");
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new ParserException("Error parsing FourCC VC1 codec private");
            }
        }

        private static Pair<List<byte[]>, Integer> parseAvcCodecPrivate(ParsableByteArray buffer) throws ParserException {
            try {
                buffer.setPosition(4);
                int readUnsignedByte = (buffer.readUnsignedByte() & 3) + 1;
                if (readUnsignedByte == 3) {
                    throw new ParserException();
                }
                ArrayList arrayList = new ArrayList();
                int readUnsignedByte2 = buffer.readUnsignedByte() & 31;
                for (int i = 0; i < readUnsignedByte2; i++) {
                    arrayList.add(NalUnitUtil.parseChildNalUnit(buffer));
                }
                int readUnsignedByte3 = buffer.readUnsignedByte();
                for (int i2 = 0; i2 < readUnsignedByte3; i2++) {
                    arrayList.add(NalUnitUtil.parseChildNalUnit(buffer));
                }
                return Pair.create(arrayList, Integer.valueOf(readUnsignedByte));
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new ParserException("Error parsing AVC codec private");
            }
        }

        private static Pair<List<byte[]>, Integer> parseHevcCodecPrivate(ParsableByteArray parent) throws ParserException {
            try {
                parent.setPosition(21);
                int readUnsignedByte = parent.readUnsignedByte() & 3;
                int readUnsignedByte2 = parent.readUnsignedByte();
                int position = parent.getPosition();
                int i = 0;
                int i2 = 0;
                while (i < readUnsignedByte2) {
                    parent.skipBytes(1);
                    int readUnsignedShort = parent.readUnsignedShort();
                    int i3 = i2;
                    for (int i4 = 0; i4 < readUnsignedShort; i4++) {
                        int readUnsignedShort2 = parent.readUnsignedShort();
                        i3 += readUnsignedShort2 + 4;
                        parent.skipBytes(readUnsignedShort2);
                    }
                    i++;
                    i2 = i3;
                }
                parent.setPosition(position);
                byte[] bArr = new byte[i2];
                int i5 = 0;
                int i6 = 0;
                while (i5 < readUnsignedByte2) {
                    parent.skipBytes(1);
                    int readUnsignedShort3 = parent.readUnsignedShort();
                    int i7 = i6;
                    for (int i8 = 0; i8 < readUnsignedShort3; i8++) {
                        int readUnsignedShort4 = parent.readUnsignedShort();
                        System.arraycopy(NalUnitUtil.NAL_START_CODE, 0, bArr, i7, NalUnitUtil.NAL_START_CODE.length);
                        int length = i7 + NalUnitUtil.NAL_START_CODE.length;
                        System.arraycopy(parent.data, parent.getPosition(), bArr, length, readUnsignedShort4);
                        i7 = length + readUnsignedShort4;
                        parent.skipBytes(readUnsignedShort4);
                    }
                    i5++;
                    i6 = i7;
                }
                return Pair.create(i2 == 0 ? null : Collections.singletonList(bArr), Integer.valueOf(readUnsignedByte + 1));
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new ParserException("Error parsing HEVC codec private");
            }
        }

        private static List<byte[]> parseVorbisCodecPrivate(byte[] codecPrivate) throws ParserException {
            try {
                if (codecPrivate[0] != 2) {
                    throw new ParserException("Error parsing vorbis codec private");
                }
                int i = 1;
                int i2 = 0;
                while (codecPrivate[i] == -1) {
                    i2 += 255;
                    i++;
                }
                int i3 = i + 1;
                int i4 = i2 + codecPrivate[i];
                int i5 = 0;
                while (codecPrivate[i3] == -1) {
                    i5 += 255;
                    i3++;
                }
                int i6 = i3 + 1;
                int i7 = i5 + codecPrivate[i3];
                if (codecPrivate[i6] != 1) {
                    throw new ParserException("Error parsing vorbis codec private");
                }
                byte[] bArr = new byte[i4];
                System.arraycopy(codecPrivate, i6, bArr, 0, i4);
                int i8 = i6 + i4;
                if (codecPrivate[i8] != 3) {
                    throw new ParserException("Error parsing vorbis codec private");
                }
                int i9 = i8 + i7;
                if (codecPrivate[i9] != 5) {
                    throw new ParserException("Error parsing vorbis codec private");
                }
                byte[] bArr2 = new byte[codecPrivate.length - i9];
                System.arraycopy(codecPrivate, i9, bArr2, 0, codecPrivate.length - i9);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr);
                arrayList.add(bArr2);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new ParserException("Error parsing vorbis codec private");
            }
        }

        private static boolean parseMsAcmCodecPrivate(ParsableByteArray buffer) throws ParserException {
            try {
                int readLittleEndianUnsignedShort = buffer.readLittleEndianUnsignedShort();
                if (readLittleEndianUnsignedShort == 1) {
                    return true;
                }
                if (readLittleEndianUnsignedShort == 65534) {
                    buffer.setPosition(24);
                    if (buffer.readLong() == WebmExtractor.WAVE_SUBFORMAT_PCM.getMostSignificantBits()) {
                        if (buffer.readLong() == WebmExtractor.WAVE_SUBFORMAT_PCM.getLeastSignificantBits()) {
                            return true;
                        }
                    }
                    return false;
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new ParserException("Error parsing MS/ACM codec private");
            }
        }
    }
}
