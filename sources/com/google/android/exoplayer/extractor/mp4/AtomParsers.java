package com.google.android.exoplayer.extractor.mp4;

import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.extractor.GaplessInfo;
import com.google.android.exoplayer.extractor.mp4.Atom;
import com.google.android.exoplayer.extractor.mp4.FixedSampleSizeRechunker;
import com.google.android.exoplayer.util.Ac3Util;
import com.google.android.exoplayer.util.Assertions;
import com.google.android.exoplayer.util.CodecSpecificDataUtil;
import com.google.android.exoplayer.util.NalUnitUtil;
import com.google.android.exoplayer.util.ParsableBitArray;
import com.google.android.exoplayer.util.ParsableByteArray;
import com.google.android.exoplayer.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
final class AtomParsers {
    private static final int TYPE_cenc = Util.getIntegerCodeForString("cenc");

    /* loaded from: classes.dex */
    private interface SampleSizeBox {
        int getSampleCount();

        boolean isFixedSampleSize();

        int readNextSampleSize();
    }

    public static Track parseTrak(Atom.ContainerAtom trak, Atom.LeafAtom mvhd, long duration, boolean isQuickTime) {
        long j;
        long scaleLargeTimestamp;
        Atom.ContainerAtom containerAtomOfType = trak.getContainerAtomOfType(Atom.TYPE_mdia);
        int parseHdlr = parseHdlr(containerAtomOfType.getLeafAtomOfType(Atom.TYPE_hdlr).data);
        if (parseHdlr == Track.TYPE_soun || parseHdlr == Track.TYPE_vide || parseHdlr == Track.TYPE_text || parseHdlr == Track.TYPE_sbtl || parseHdlr == Track.TYPE_subt || parseHdlr == Track.TYPE_meta) {
            TkhdData parseTkhd = parseTkhd(trak.getLeafAtomOfType(Atom.TYPE_tkhd).data);
            if (duration != -1) {
                j = duration;
            } else {
                j = parseTkhd.duration;
            }
            long parseMvhd = parseMvhd(mvhd.data);
            if (j == -1) {
                scaleLargeTimestamp = -1;
            } else {
                scaleLargeTimestamp = Util.scaleLargeTimestamp(j, 1000000L, parseMvhd);
            }
            Atom.ContainerAtom containerAtomOfType2 = containerAtomOfType.getContainerAtomOfType(Atom.TYPE_minf).getContainerAtomOfType(Atom.TYPE_stbl);
            Pair<Long, String> parseMdhd = parseMdhd(containerAtomOfType.getLeafAtomOfType(Atom.TYPE_mdhd).data);
            StsdData parseStsd = parseStsd(containerAtomOfType2.getLeafAtomOfType(Atom.TYPE_stsd).data, parseTkhd.id, scaleLargeTimestamp, parseTkhd.rotationDegrees, (String) parseMdhd.second, isQuickTime);
            Pair<long[], long[]> parseEdts = parseEdts(trak.getContainerAtomOfType(Atom.TYPE_edts));
            if (parseStsd.mediaFormat == null) {
                return null;
            }
            return new Track(parseTkhd.id, parseHdlr, ((Long) parseMdhd.first).longValue(), parseMvhd, scaleLargeTimestamp, parseStsd.mediaFormat, parseStsd.trackEncryptionBoxes, parseStsd.nalUnitLengthFieldLength, (long[]) parseEdts.first, (long[]) parseEdts.second);
        }
        return null;
    }

    public static TrackSampleTable parseStbl(Track track, Atom.ContainerAtom stblAtom) throws ParserException {
        SampleSizeBox stz2SampleSizeBox;
        boolean z;
        int i;
        int i2;
        int i3 = 0;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int[] iArr2;
        int i4 = 0;
        long[] jArr3;
        int[] iArr3;
        long[] jArr4;
        int[] iArr4;
        int i5;
        int[] iArr5;
        int i6;
        Track track2 = track;
        Atom.LeafAtom leafAtomOfType = stblAtom.getLeafAtomOfType(Atom.TYPE_stsz);
        if (leafAtomOfType != null) {
            stz2SampleSizeBox = new StszSampleSizeBox(leafAtomOfType);
        } else {
            Atom.LeafAtom leafAtomOfType2 = stblAtom.getLeafAtomOfType(Atom.TYPE_stz2);
            if (leafAtomOfType2 == null) {
                throw new ParserException("Track has no sample table size information");
            }
            stz2SampleSizeBox = new Stz2SampleSizeBox(leafAtomOfType2);
        }
        int sampleCount = stz2SampleSizeBox.getSampleCount();
        if (sampleCount == 0) {
            return new TrackSampleTable(new long[0], new int[0], 0, new long[0], new int[0]);
        }
        Atom.LeafAtom leafAtomOfType3 = stblAtom.getLeafAtomOfType(Atom.TYPE_stco);
        if (leafAtomOfType3 != null) {
            z = false;
        } else {
            leafAtomOfType3 = stblAtom.getLeafAtomOfType(Atom.TYPE_co64);
            z = true;
        }
        ParsableByteArray parsableByteArray = leafAtomOfType3.data;
        ParsableByteArray parsableByteArray2 = stblAtom.getLeafAtomOfType(Atom.TYPE_stsc).data;
        ParsableByteArray parsableByteArray3 = stblAtom.getLeafAtomOfType(Atom.TYPE_stts).data;
        Atom.LeafAtom leafAtomOfType4 = stblAtom.getLeafAtomOfType(Atom.TYPE_stss);
        ParsableByteArray parsableByteArray4 = leafAtomOfType4 != null ? leafAtomOfType4.data : null;
        Atom.LeafAtom leafAtomOfType5 = stblAtom.getLeafAtomOfType(Atom.TYPE_ctts);
        ParsableByteArray parsableByteArray5 = leafAtomOfType5 != null ? leafAtomOfType5.data : null;
        ChunkIterator chunkIterator = new ChunkIterator(parsableByteArray2, parsableByteArray, z);
        parsableByteArray3.setPosition(12);
        int readUnsignedIntToInt = parsableByteArray3.readUnsignedIntToInt() - 1;
        int readUnsignedIntToInt2 = parsableByteArray3.readUnsignedIntToInt();
        int readUnsignedIntToInt3 = parsableByteArray3.readUnsignedIntToInt();
        if (parsableByteArray5 == null) {
            i = 0;
        } else {
            parsableByteArray5.setPosition(12);
            i = parsableByteArray5.readUnsignedIntToInt();
        }
        int i7 = -1;
        if (parsableByteArray4 == null) {
            i2 = 0;
        } else {
            parsableByteArray4.setPosition(12);
            i2 = parsableByteArray4.readUnsignedIntToInt();
            if (i2 > 0) {
                i7 = parsableByteArray4.readUnsignedIntToInt() - 1;
            } else {
                parsableByteArray4 = null;
            }
        }
        long j = 0;
        if (!(stz2SampleSizeBox.isFixedSampleSize() && "audio/raw".equals(track2.mediaFormat.mimeType) && readUnsignedIntToInt == 0 && i == 0 && i2 == 0)) {
            long[] jArr5 = new long[sampleCount];
            iArr = new int[sampleCount];
            jArr2 = new long[sampleCount];
            int i8 = i2;
            iArr2 = new int[sampleCount];
            int i9 = i8;
            int i10 = i;
            long j2 = 0;
            long j3 = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            int i15 = readUnsignedIntToInt;
            int i16 = 0;
            int i17 = readUnsignedIntToInt2;
            int i18 = readUnsignedIntToInt3;
            while (i16 < sampleCount) {
                while (i13 == 0) {
                    Assertions.checkState(chunkIterator.moveNext());
                    j2 = chunkIterator.offset;
                    i13 = chunkIterator.numSamples;
                    i18 = i18;
                    i15 = i15;
                }
                int i19 = i18;
                int i20 = i15;
                int i21 = i11;
                if (parsableByteArray5 != null) {
                    while (i14 == 0 && i10 > 0) {
                        i14 = parsableByteArray5.readUnsignedIntToInt();
                        i21 = parsableByteArray5.readInt();
                        i10--;
                    }
                    i14--;
                }
                jArr5[i16] = j2;
                iArr[i16] = stz2SampleSizeBox.readNextSampleSize();
                if (iArr[i16] > i12) {
                    i12 = iArr[i16];
                }
                int i22 = sampleCount;
                SampleSizeBox sampleSizeBox = stz2SampleSizeBox;
                jArr2[i16] = j3 + i21;
                iArr2[i16] = parsableByteArray4 == null ? 1 : 0;
                if (i16 == i7) {
                    iArr2[i16] = 1;
                    i9--;
                    if (i9 > 0) {
                        i7 = parsableByteArray4.readUnsignedIntToInt() - 1;
                    }
                }
                int i23 = i19;
                long[] jArr6 = jArr5;
                j3 += i23;
                i17--;
                if (i17 == 0 && i20 > 0) {
                    i6 = i20 - 1;
                    i17 = parsableByteArray3.readUnsignedIntToInt();
                    i23 = parsableByteArray3.readUnsignedIntToInt();
                } else {
                    i6 = i20;
                }
                int i24 = i23;
                j2 += iArr[i16];
                i13--;
                i16++;
                stz2SampleSizeBox = sampleSizeBox;
                sampleCount = i22;
                i15 = i6;
                jArr5 = jArr6;
                int i25 = i21;
                i18 = i24;
                i11 = i25;
            }
            i3 = sampleCount;
            long[] jArr7 = jArr5;
            int i26 = i15;
            Assertions.checkArgument(i14 == 0);
            while (i10 > 0) {
                Assertions.checkArgument(parsableByteArray5.readUnsignedIntToInt() == 0);
                parsableByteArray5.readInt();
                i10--;
            }
            if (i9 == 0 && i17 == 0 && i13 == 0 && i26 == 0) {
                track2 = track;
            } else {
                int i27 = i9;
                track2 = track;
                int i28 = track2.id;
                StringBuilder sb = new StringBuilder(215);
                sb.append("Inconsistent stbl box for track ");
                sb.append(i28);
                sb.append(": remainingSynchronizationSamples ");
                sb.append(i27);
                sb.append(", remainingSamplesAtTimestampDelta ");
                sb.append(i17);
                sb.append(", remainingSamplesInChunk ");
                sb.append(i13);
                sb.append(", remainingTimestampDeltaChanges ");
                sb.append(i26);
                Log.w("AtomParsers", sb.toString());
            }
            i4 = i12;
            jArr = jArr7;
        } else {
            i3 = sampleCount;
            SampleSizeBox sampleSizeBox2 = stz2SampleSizeBox;
            long[] jArr8 = new long[chunkIterator.length];
            int[] iArr6 = new int[chunkIterator.length];
            while (chunkIterator.moveNext()) {
                jArr8[chunkIterator.index] = chunkIterator.offset;
                iArr6[chunkIterator.index] = chunkIterator.numSamples;
            }
            FixedSampleSizeRechunker.Results rechunk = FixedSampleSizeRechunker.rechunk(sampleSizeBox2.readNextSampleSize(), jArr8, iArr6, readUnsignedIntToInt3);
            jArr = rechunk.offsets;
            iArr = rechunk.sizes;
            int i29 = rechunk.maximumSize;
            jArr2 = rechunk.timestamps;
            iArr2 = rechunk.flags;
            i4 = i29;
        }
        if (track2.editListDurations == null) {
            Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track2.timescale);
            return new TrackSampleTable(jArr, iArr, i4, jArr2, iArr2);
        }
        if (track2.editListDurations.length == 1) {
            char c = 0;
            if (track2.editListDurations[0] == 0) {
                int i30 = 0;
                while (i30 < jArr2.length) {
                    jArr2[i30] = Util.scaleLargeTimestamp(jArr2[i30] - track2.editListMediaTimes[c], 1000000L, track2.timescale);
                    i30++;
                    c = 0;
                }
                return new TrackSampleTable(jArr, iArr, i4, jArr2, iArr2);
            }
        }
        boolean z2 = false;
        int i31 = 0;
        int i32 = 0;
        for (int i33 = 0; i33 < track2.editListDurations.length; i33++) {
            long j4 = track2.editListMediaTimes[i33];
            if (j4 != -1) {
                long scaleLargeTimestamp = Util.scaleLargeTimestamp(track2.editListDurations[i33], track2.timescale, track2.movieTimescale);
                int binarySearchCeil = Util.binarySearchCeil(jArr2, j4, true, true);
                int binarySearchCeil2 = Util.binarySearchCeil(jArr2, j4 + scaleLargeTimestamp, true, false);
                i31 += binarySearchCeil2 - binarySearchCeil;
                z2 |= i32 != binarySearchCeil;
                i32 = binarySearchCeil2;
            }
        }
        boolean z3 = (i31 != i3) | z2;
        long[] jArr9 = z3 ? new long[i31] : jArr;
        int[] iArr7 = z3 ? new int[i31] : iArr;
        if (z3) {
            i4 = 0;
        }
        int[] iArr8 = z3 ? new int[i31] : iArr2;
        long[] jArr10 = new long[i31];
        int i34 = i4;
        int i35 = 0;
        int i36 = 0;
        while (i35 < track2.editListDurations.length) {
            long j5 = track2.editListMediaTimes[i35];
            long j6 = track2.editListDurations[i35];
            if (j5 == -1) {
                jArr3 = jArr;
                iArr3 = iArr2;
                jArr4 = jArr2;
                iArr4 = iArr7;
                i5 = i35;
                iArr5 = iArr8;
            } else {
                int[] iArr9 = iArr7;
                int[] iArr10 = iArr8;
                int binarySearchCeil3 = Util.binarySearchCeil(jArr2, j5, true, true);
                i5 = i35;
                int binarySearchCeil4 = Util.binarySearchCeil(jArr2, Util.scaleLargeTimestamp(j6, track2.timescale, track2.movieTimescale) + j5, true, false);
                if (!z3) {
                    iArr5 = iArr10;
                    iArr4 = iArr9;
                } else {
                    int i37 = binarySearchCeil4 - binarySearchCeil3;
                    System.arraycopy(jArr, binarySearchCeil3, jArr9, i36, i37);
                    iArr4 = iArr9;
                    System.arraycopy(iArr, binarySearchCeil3, iArr4, i36, i37);
                    iArr5 = iArr10;
                    System.arraycopy(iArr2, binarySearchCeil3, iArr5, i36, i37);
                }
                int i38 = i34;
                while (binarySearchCeil3 < binarySearchCeil4) {
                    long[] jArr11 = jArr;
                    int[] iArr11 = iArr2;
                    long[] jArr12 = jArr2;
                    int i39 = binarySearchCeil4;
                    jArr10[i36] = Util.scaleLargeTimestamp(j, 1000000L, track2.movieTimescale) + Util.scaleLargeTimestamp(jArr2[binarySearchCeil3] - j5, 1000000L, track2.timescale);
                    if (z3 && iArr4[i36] > i38) {
                        i38 = iArr[binarySearchCeil3];
                    }
                    i36++;
                    binarySearchCeil3++;
                    jArr = jArr11;
                    jArr2 = jArr12;
                    binarySearchCeil4 = i39;
                    iArr2 = iArr11;
                }
                jArr3 = jArr;
                iArr3 = iArr2;
                jArr4 = jArr2;
                i34 = i38;
            }
            j += j6;
            iArr8 = iArr5;
            iArr7 = iArr4;
            jArr2 = jArr4;
            iArr2 = iArr3;
            i35 = i5 + 1;
            jArr = jArr3;
        }
        int[] iArr12 = iArr7;
        int[] iArr13 = iArr8;
        boolean z4 = false;
        for (int i40 = 0; i40 < iArr13.length && !z4; i40++) {
            z4 |= (iArr13[i40] & 1) != 0;
        }
        if (!z4) {
            throw new ParserException("The edited sample sequence does not contain a sync sample.");
        }
        return new TrackSampleTable(jArr9, iArr12, i34, jArr10, iArr13);
    }

    public static GaplessInfo parseUdta(Atom.LeafAtom udtaAtom, boolean isQuickTime) {
        if (isQuickTime) {
            return null;
        }
        ParsableByteArray parsableByteArray = udtaAtom.data;
        parsableByteArray.setPosition(8);
        while (parsableByteArray.bytesLeft() >= 8) {
            int readInt = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == Atom.TYPE_meta) {
                parsableByteArray.setPosition(parsableByteArray.getPosition() - 8);
                parsableByteArray.setLimit(parsableByteArray.getPosition() + readInt);
                return parseMetaAtom(parsableByteArray);
            }
            parsableByteArray.skipBytes(readInt - 8);
        }
        return null;
    }

    private static GaplessInfo parseMetaAtom(ParsableByteArray data) {
        data.skipBytes(12);
        ParsableByteArray parsableByteArray = new ParsableByteArray();
        while (data.bytesLeft() >= 8) {
            int readInt = data.readInt() - 8;
            if (data.readInt() == Atom.TYPE_ilst) {
                parsableByteArray.reset(data.data, data.getPosition() + readInt);
                parsableByteArray.setPosition(data.getPosition());
                GaplessInfo parseIlst = parseIlst(parsableByteArray);
                if (parseIlst != null) {
                    return parseIlst;
                }
            }
            data.skipBytes(readInt);
        }
        return null;
    }

    private static GaplessInfo parseIlst(ParsableByteArray ilst) {
        while (true) {
            String str = null;
            if (ilst.bytesLeft() <= 0) {
                return null;
            }
            int position = ilst.getPosition() + ilst.readInt();
            if (ilst.readInt() == Atom.TYPE_DASHES) {
                String str2 = null;
                String str3 = null;
                while (ilst.getPosition() < position) {
                    int readInt = ilst.readInt() - 12;
                    int readInt2 = ilst.readInt();
                    ilst.skipBytes(4);
                    if (readInt2 == Atom.TYPE_mean) {
                        str3 = ilst.readString(readInt);
                    } else if (readInt2 == Atom.TYPE_name) {
                        str = ilst.readString(readInt);
                    } else if (readInt2 == Atom.TYPE_data) {
                        ilst.skipBytes(4);
                        str2 = ilst.readString(readInt - 4);
                    } else {
                        ilst.skipBytes(readInt);
                    }
                }
                if (str != null && str2 != null && "com.apple.iTunes".equals(str3)) {
                    return GaplessInfo.createFromComment(str, str2);
                }
            } else {
                ilst.setPosition(position);
            }
        }
    }

    private static long parseMvhd(ParsableByteArray mvhd) {
        mvhd.setPosition(8);
        mvhd.skipBytes(Atom.parseFullAtomVersion(mvhd.readInt()) != 0 ? 16 : 8);
        return mvhd.readUnsignedInt();
    }

    private static TkhdData parseTkhd(ParsableByteArray tkhd) {
        boolean z;
        tkhd.setPosition(8);
        int parseFullAtomVersion = Atom.parseFullAtomVersion(tkhd.readInt());
        tkhd.skipBytes(parseFullAtomVersion == 0 ? 8 : 16);
        int readInt = tkhd.readInt();
        tkhd.skipBytes(4);
        int position = tkhd.getPosition();
        int i = parseFullAtomVersion == 0 ? 4 : 8;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= i) {
                z = true;
                break;
            } else if (tkhd.data[position + i3] == -1) {
                i3++;
            } else {
                z = false;
                break;
            }
        }
        long j = -1;
        if (z) {
            tkhd.skipBytes(i);
        } else {
            long readUnsignedInt = parseFullAtomVersion == 0 ? tkhd.readUnsignedInt() : tkhd.readUnsignedLongToLong();
            if (readUnsignedInt != 0) {
                j = readUnsignedInt;
            }
        }
        tkhd.skipBytes(16);
        int readInt2 = tkhd.readInt();
        int readInt3 = tkhd.readInt();
        tkhd.skipBytes(4);
        int readInt4 = tkhd.readInt();
        int readInt5 = tkhd.readInt();
        if (readInt2 == 0 && readInt3 == 65536 && readInt4 == -65536 && readInt5 == 0) {
            i2 = 90;
        } else if (readInt2 == 0 && readInt3 == -65536 && readInt4 == 65536 && readInt5 == 0) {
            i2 = 270;
        } else if (readInt2 == -65536 && readInt3 == 0 && readInt4 == 0 && readInt5 == -65536) {
            i2 = 180;
        }
        return new TkhdData(readInt, j, i2);
    }

    private static int parseHdlr(ParsableByteArray hdlr) {
        hdlr.setPosition(16);
        return hdlr.readInt();
    }

    private static Pair<Long, String> parseMdhd(ParsableByteArray mdhd) {
        mdhd.setPosition(8);
        int parseFullAtomVersion = Atom.parseFullAtomVersion(mdhd.readInt());
        mdhd.skipBytes(parseFullAtomVersion == 0 ? 8 : 16);
        long readUnsignedInt = mdhd.readUnsignedInt();
        mdhd.skipBytes(parseFullAtomVersion == 0 ? 4 : 8);
        int readUnsignedShort = mdhd.readUnsignedShort();
        StringBuilder sb = new StringBuilder(3);
        sb.append((char) (((readUnsignedShort >> 10) & 31) + 96));
        sb.append((char) (((readUnsignedShort >> 5) & 31) + 96));
        sb.append((char) ((readUnsignedShort & 31) + 96));
        return Pair.create(Long.valueOf(readUnsignedInt), sb.toString());
    }

    private static StsdData parseStsd(ParsableByteArray stsd, int trackId, long durationUs, int rotationDegrees, String language, boolean isQuickTime) {
        stsd.setPosition(12);
        int readInt = stsd.readInt();
        StsdData stsdData = new StsdData(readInt);
        for (int i = 0; i < readInt; i++) {
            int position = stsd.getPosition();
            int readInt2 = stsd.readInt();
            Assertions.checkArgument(readInt2 > 0, "childAtomSize should be positive");
            int readInt3 = stsd.readInt();
            if (readInt3 == Atom.TYPE_avc1 || readInt3 == Atom.TYPE_avc3 || readInt3 == Atom.TYPE_encv || readInt3 == Atom.TYPE_mp4v || readInt3 == Atom.TYPE_hvc1 || readInt3 == Atom.TYPE_hev1 || readInt3 == Atom.TYPE_s263 || readInt3 == Atom.TYPE_vp08 || readInt3 == Atom.TYPE_vp09) {
                parseVideoSampleEntry(stsd, readInt3, position, readInt2, trackId, durationUs, rotationDegrees, stsdData, i);
            } else {
                if (readInt3 != Atom.TYPE_mp4a && readInt3 != Atom.TYPE_enca && readInt3 != Atom.TYPE_ac_3 && readInt3 != Atom.TYPE_ec_3 && readInt3 != Atom.TYPE_dtsc && readInt3 != Atom.TYPE_dtse && readInt3 != Atom.TYPE_dtsh && readInt3 != Atom.TYPE_dtsl && readInt3 != Atom.TYPE_samr && readInt3 != Atom.TYPE_sawb && readInt3 != Atom.TYPE_lpcm && readInt3 != Atom.TYPE_sowt) {
                    if (readInt3 != Atom.TYPE__mp3) {
                        if (readInt3 == Atom.TYPE_TTML) {
                            stsdData.mediaFormat = MediaFormat.createTextFormat(Integer.toString(trackId), "application/ttml+xml", -1, durationUs, language);
                        } else if (readInt3 == Atom.TYPE_tx3g) {
                            stsdData.mediaFormat = MediaFormat.createTextFormat(Integer.toString(trackId), "application/x-quicktime-tx3g", -1, durationUs, language);
                        } else if (readInt3 == Atom.TYPE_wvtt) {
                            stsdData.mediaFormat = MediaFormat.createTextFormat(Integer.toString(trackId), "application/x-mp4vtt", -1, durationUs, language);
                        } else if (readInt3 == Atom.TYPE_stpp) {
                            stsdData.mediaFormat = MediaFormat.createTextFormat(Integer.toString(trackId), "application/ttml+xml", -1, durationUs, language, 0L);
                        } else if (readInt3 == Atom.TYPE_camm) {
                            stsdData.mediaFormat = MediaFormat.createFormatForMimeType(Integer.toString(trackId), "application/x-camera-motion", -1, durationUs);
                        }
                    }
                }
                parseAudioSampleEntry(stsd, readInt3, position, readInt2, trackId, durationUs, language, isQuickTime, stsdData, i);
            }
            stsd.setPosition(position + readInt2);
        }
        return stsdData;
    }

    private static void parseVideoSampleEntry(ParsableByteArray parent, int atomType, int position, int size, int trackId, long durationUs, int rotationDegrees, StsdData out, int entryIndex) {
        parent.setPosition(position + 8);
        parent.skipBytes(24);
        int readUnsignedShort = parent.readUnsignedShort();
        int readUnsignedShort2 = parent.readUnsignedShort();
        parent.skipBytes(50);
        int position2 = parent.getPosition();
        if (atomType == Atom.TYPE_encv) {
            parseSampleEntryEncryptionData(parent, position, size, out, entryIndex);
            parent.setPosition(position2);
        }
        String str = null;
        List<byte[]> list = null;
        byte[] bArr = null;
        boolean z = false;
        float f = 1.0f;
        int i = -1;
        while (position2 - position < size) {
            parent.setPosition(position2);
            int position3 = parent.getPosition();
            int readInt = parent.readInt();
            if (readInt == 0 && parent.getPosition() - position == size) {
                break;
            }
            Assertions.checkArgument(readInt > 0, "childAtomSize should be positive");
            int readInt2 = parent.readInt();
            if (readInt2 == Atom.TYPE_avcC) {
                Assertions.checkState(str == null);
                AvcCData parseAvcCFromParent = parseAvcCFromParent(parent, position3);
                list = parseAvcCFromParent.initializationData;
                out.nalUnitLengthFieldLength = parseAvcCFromParent.nalUnitLengthFieldLength;
                if (!z) {
                    f = parseAvcCFromParent.pixelWidthAspectRatio;
                }
                str = "video/avc";
            } else if (readInt2 == Atom.TYPE_hvcC) {
                Assertions.checkState(str == null);
                Pair<List<byte[]>, Integer> parseHvcCFromParent = parseHvcCFromParent(parent, position3);
                list = (List) parseHvcCFromParent.first;
                out.nalUnitLengthFieldLength = ((Integer) parseHvcCFromParent.second).intValue();
                str = "video/hevc";
            } else if (readInt2 == Atom.TYPE_d263) {
                Assertions.checkState(str == null);
                str = "video/3gpp";
            } else if (readInt2 == Atom.TYPE_esds) {
                Assertions.checkState(str == null);
                Pair<String, byte[]> parseEsdsFromParent = parseEsdsFromParent(parent, position3);
                list = Collections.singletonList((byte[]) parseEsdsFromParent.second);
                str = (String) parseEsdsFromParent.first;
            } else if (readInt2 == Atom.TYPE_pasp) {
                f = parsePaspFromParent(parent, position3);
                z = true;
            } else if (readInt2 == Atom.TYPE_vpcC) {
                Assertions.checkState(str == null);
                str = atomType == Atom.TYPE_vp08 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
            } else if (readInt2 == Atom.TYPE_sv3d) {
                bArr = parseProjFromParent(parent, position3, readInt);
            } else if (readInt2 == Atom.TYPE_st3d) {
                int readUnsignedByte = parent.readUnsignedByte();
                parent.skipBytes(3);
                if (readUnsignedByte == 0) {
                    int readUnsignedByte2 = parent.readUnsignedByte();
                    if (readUnsignedByte2 == 0) {
                        i = 0;
                    } else if (readUnsignedByte2 == 1) {
                        i = 1;
                    } else if (readUnsignedByte2 == 2) {
                        i = 2;
                    } else if (readUnsignedByte2 == 3) {
                        i = 3;
                    }
                }
            }
            position2 += readInt;
        }
        if (str == null) {
            return;
        }
        out.mediaFormat = MediaFormat.createVideoFormat(Integer.toString(trackId), str, -1, -1, durationUs, readUnsignedShort, readUnsignedShort2, list, rotationDegrees, f, bArr, i, null);
    }

    private static AvcCData parseAvcCFromParent(ParsableByteArray parent, int position) {
        parent.setPosition(position + 8 + 4);
        int readUnsignedByte = (parent.readUnsignedByte() & 3) + 1;
        if (readUnsignedByte == 3) {
            throw new IllegalStateException();
        }
        ArrayList arrayList = new ArrayList();
        float f = 1.0f;
        int readUnsignedByte2 = parent.readUnsignedByte() & 31;
        for (int i = 0; i < readUnsignedByte2; i++) {
            arrayList.add(NalUnitUtil.parseChildNalUnit(parent));
        }
        int readUnsignedByte3 = parent.readUnsignedByte();
        for (int i2 = 0; i2 < readUnsignedByte3; i2++) {
            arrayList.add(NalUnitUtil.parseChildNalUnit(parent));
        }
        if (readUnsignedByte2 > 0) {
            ParsableBitArray parsableBitArray = new ParsableBitArray((byte[]) arrayList.get(0));
            parsableBitArray.setPosition((readUnsignedByte + 1) * 8);
            f = NalUnitUtil.parseSpsNalUnit(parsableBitArray).pixelWidthAspectRatio;
        }
        return new AvcCData(arrayList, readUnsignedByte, f);
    }

    private static Pair<List<byte[]>, Integer> parseHvcCFromParent(ParsableByteArray parent, int position) {
        parent.setPosition(position + 8 + 21);
        int readUnsignedByte = parent.readUnsignedByte() & 3;
        int readUnsignedByte2 = parent.readUnsignedByte();
        int position2 = parent.getPosition();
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
        parent.setPosition(position2);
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
    }

    private static Pair<long[], long[]> parseEdts(Atom.ContainerAtom edtsAtom) {
        Atom.LeafAtom leafAtomOfType;
        if (edtsAtom == null || (leafAtomOfType = edtsAtom.getLeafAtomOfType(Atom.TYPE_elst)) == null) {
            return Pair.create(null, null);
        }
        ParsableByteArray parsableByteArray = leafAtomOfType.data;
        parsableByteArray.setPosition(8);
        int parseFullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        int readUnsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        long[] jArr = new long[readUnsignedIntToInt];
        long[] jArr2 = new long[readUnsignedIntToInt];
        for (int i = 0; i < readUnsignedIntToInt; i++) {
            jArr[i] = parseFullAtomVersion == 1 ? parsableByteArray.readUnsignedLongToLong() : parsableByteArray.readUnsignedInt();
            jArr2[i] = parseFullAtomVersion == 1 ? parsableByteArray.readLong() : parsableByteArray.readInt();
            if (parsableByteArray.readShort() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            parsableByteArray.skipBytes(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static float parsePaspFromParent(ParsableByteArray parent, int position) {
        parent.setPosition(position + 8);
        return parent.readUnsignedIntToInt() / parent.readUnsignedIntToInt();
    }

    private static void parseAudioSampleEntry(ParsableByteArray parent, int atomType, int position, int size, int trackId, long durationUs, String language, boolean isQuickTime, StsdData out, int entryIndex) {
        int i;
        int readUnsignedShort;
        int readUnsignedFixedPoint1616;
        int i2;
        String str;
        int i3;
        int i4;
        String str2 = null;
        String str3;
        StsdData stsdData;
        int i5;
        int i6;
        int findEsdsPosition;
        int i7;
        int i8;
        String str4;
        int i9 = size;
        StsdData stsdData2 = out;
        parent.setPosition(position + 8);
        if (isQuickTime) {
            parent.skipBytes(8);
            i = parent.readUnsignedShort();
            parent.skipBytes(6);
        } else {
            parent.skipBytes(16);
            i = 0;
        }
        if (i == 0 || i == 1) {
            readUnsignedShort = parent.readUnsignedShort();
            parent.skipBytes(6);
            readUnsignedFixedPoint1616 = parent.readUnsignedFixedPoint1616();
            if (i == 1) {
                parent.skipBytes(16);
            }
        } else if (i == 2) {
            parent.skipBytes(16);
            int round = (int) Math.round(parent.readDouble());
            int readUnsignedIntToInt = parent.readUnsignedIntToInt();
            parent.skipBytes(20);
            readUnsignedShort = readUnsignedIntToInt;
            readUnsignedFixedPoint1616 = round;
        } else {
            return;
        }
        int position2 = parent.getPosition();
        if (atomType == Atom.TYPE_enca) {
            i2 = parseSampleEntryEncryptionData(parent, position, i9, stsdData2, entryIndex);
            parent.setPosition(position2);
        } else {
            i2 = atomType;
        }
        String str5 = "audio/raw";
        if (i2 == Atom.TYPE_ac_3) {
            str = "audio/ac3";
        } else if (i2 == Atom.TYPE_ec_3) {
            str = "audio/eac3";
        } else if (i2 == Atom.TYPE_dtsc) {
            str = "audio/vnd.dts";
        } else if (i2 == Atom.TYPE_dtsh || i2 == Atom.TYPE_dtsl) {
            str = "audio/vnd.dts.hd";
        } else if (i2 == Atom.TYPE_dtse) {
            str = "audio/vnd.dts.hd;profile=lbr";
        } else if (i2 == Atom.TYPE_samr) {
            str = "audio/3gpp";
        } else if (i2 == Atom.TYPE_sawb) {
            str = "audio/amr-wb";
        } else if (i2 == Atom.TYPE_lpcm || i2 == Atom.TYPE_sowt) {
            str = "audio/raw";
        } else if (i2 != Atom.TYPE__mp3) {
            str = null;
        } else {
            str = "audio/mpeg";
        }
        int i10 = readUnsignedFixedPoint1616;
        int i11 = position2;
        String str6 = str;
        int i12 = readUnsignedShort;
        byte[] bArr = null;
        while (i11 - position < i9) {
            parent.setPosition(i11);
            int readInt = parent.readInt();
            Assertions.checkArgument(readInt > 0, "childAtomSize should be positive");
            int readInt2 = parent.readInt();
            if (readInt2 == Atom.TYPE_esds) {
                i3 = readInt;
                i4 = i11;
                str2 = str6;
                str3 = str5;
                stsdData = stsdData2;
            } else if (isQuickTime && readInt2 == Atom.TYPE_wave) {
                i3 = readInt;
                i4 = i11;
                str2 = str6;
                str3 = str5;
                stsdData = stsdData2;
            } else {
                if (readInt2 == Atom.TYPE_dac3) {
                    parent.setPosition(i11 + 8);
                    stsdData2.mediaFormat = Ac3Util.parseAc3AnnexFFormat(parent, Integer.toString(trackId), durationUs, language);
                    i7 = readInt;
                    i8 = i11;
                    str4 = str6;
                    str3 = str5;
                    stsdData = stsdData2;
                } else if (readInt2 == Atom.TYPE_dec3) {
                    parent.setPosition(i11 + 8);
                    stsdData2.mediaFormat = Ac3Util.parseEAc3AnnexFFormat(parent, Integer.toString(trackId), durationUs, language);
                    i7 = readInt;
                    i8 = i11;
                    str4 = str6;
                    str3 = str5;
                    stsdData = stsdData2;
                } else if (readInt2 != Atom.TYPE_ddts) {
                    i7 = readInt;
                    i8 = i11;
                    str4 = str6;
                    str3 = str5;
                    stsdData = stsdData2;
                } else {
                    i7 = readInt;
                    i8 = i11;
                    str4 = str6;
                    str3 = str5;
                    stsdData = stsdData2;
                    stsdData.mediaFormat = MediaFormat.createAudioFormat(Integer.toString(trackId), str6, -1, -1, durationUs, i12, i10, null, language);
                }
                i5 = i7;
                i6 = i8;
                str6 = str4;
                i11 = i6 + i5;
                stsdData2 = stsdData;
                str5 = str3;
                i9 = size;
            }
            if (readInt2 == Atom.TYPE_esds) {
                i5 = i3;
                i6 = i4;
                findEsdsPosition = i6;
            } else {
                i5 = i3;
                i6 = i4;
                findEsdsPosition = findEsdsPosition(parent, i6, i5);
            }
            if (findEsdsPosition == -1) {
                str6 = str2;
            } else {
                Pair<String, byte[]> parseEsdsFromParent = parseEsdsFromParent(parent, findEsdsPosition);
                str6 = (String) parseEsdsFromParent.first;
                bArr = (byte[]) parseEsdsFromParent.second;
                if ("audio/mp4a-latm".equals(str6)) {
                    Pair<Integer, Integer> parseAacAudioSpecificConfig = CodecSpecificDataUtil.parseAacAudioSpecificConfig(bArr);
                    i10 = ((Integer) parseAacAudioSpecificConfig.first).intValue();
                    i12 = ((Integer) parseAacAudioSpecificConfig.second).intValue();
                }
            }
            i11 = i6 + i5;
            stsdData2 = stsdData;
            str5 = str3;
            i9 = size;
        }
        String str7 = str6;
        String str8 = str5;
        StsdData stsdData3 = stsdData2;
        if (stsdData3.mediaFormat == null && str7 != null) {
            stsdData3.mediaFormat = MediaFormat.createAudioFormat(Integer.toString(trackId), str7, -1, -1, durationUs, i12, i10, bArr == null ? null : Collections.singletonList(bArr), language, str8.equals(str7) ? 2 : -1);
        }
    }

    private static int findEsdsPosition(ParsableByteArray parent, int position, int size) {
        int position2 = parent.getPosition();
        while (position2 - position < size) {
            parent.setPosition(position2);
            int readInt = parent.readInt();
            Assertions.checkArgument(readInt > 0, "childAtomSize should be positive");
            if (parent.readInt() == Atom.TYPE_esds) {
                return position2;
            }
            position2 += readInt;
        }
        return -1;
    }

    private static Pair<String, byte[]> parseEsdsFromParent(ParsableByteArray parent, int position) {
        parent.setPosition(position + 8 + 4);
        parent.skipBytes(1);
        parseExpandableClassSize(parent);
        parent.skipBytes(2);
        int readUnsignedByte = parent.readUnsignedByte();
        if ((readUnsignedByte & 128) != 0) {
            parent.skipBytes(2);
        }
        if ((readUnsignedByte & 64) != 0) {
            parent.skipBytes(parent.readUnsignedShort());
        }
        if ((readUnsignedByte & 32) != 0) {
            parent.skipBytes(2);
        }
        parent.skipBytes(1);
        parseExpandableClassSize(parent);
        int readUnsignedByte2 = parent.readUnsignedByte();
        String str = null;
        if (readUnsignedByte2 == 32) {
            str = "video/mp4v-es";
        } else if (readUnsignedByte2 == 33) {
            str = "video/avc";
        } else if (readUnsignedByte2 == 35) {
            str = "video/hevc";
        } else {
            if (readUnsignedByte2 != 64) {
                if (readUnsignedByte2 == 107) {
                    return Pair.create("audio/mpeg", null);
                }
                if (readUnsignedByte2 == 165) {
                    str = "audio/ac3";
                } else if (readUnsignedByte2 != 166) {
                    switch (readUnsignedByte2) {
                        case 102:
                        case 103:
                        case 104:
                            break;
                        default:
                            switch (readUnsignedByte2) {
                                case 169:
                                case 172:
                                    return Pair.create("audio/vnd.dts", null);
                                case 170:
                                case 171:
                                    return Pair.create("audio/vnd.dts.hd", null);
                            }
                    }
                } else {
                    str = "audio/eac3";
                }
            }
            str = "audio/mp4a-latm";
        }
        parent.skipBytes(12);
        parent.skipBytes(1);
        int parseExpandableClassSize = parseExpandableClassSize(parent);
        byte[] bArr = new byte[parseExpandableClassSize];
        parent.readBytes(bArr, 0, parseExpandableClassSize);
        return Pair.create(str, bArr);
    }

    private static int parseSampleEntryEncryptionData(ParsableByteArray parent, int position, int size, StsdData out, int entryIndex) {
        Pair<Integer, TrackEncryptionBox> parseSinfFromParent;
        int position2 = parent.getPosition();
        while (true) {
            if (position2 - position >= size) {
                return 0;
            }
            parent.setPosition(position2);
            int readInt = parent.readInt();
            Assertions.checkArgument(readInt > 0, "childAtomSize should be positive");
            if (parent.readInt() == Atom.TYPE_sinf && (parseSinfFromParent = parseSinfFromParent(parent, position2, readInt)) != null) {
                out.trackEncryptionBoxes[entryIndex] = (TrackEncryptionBox) parseSinfFromParent.second;
                return ((Integer) parseSinfFromParent.first).intValue();
            }
            position2 += readInt;
        }
    }

    private static Pair<Integer, TrackEncryptionBox> parseSinfFromParent(ParsableByteArray parent, int position, int size) {
        int i = position + 8;
        Integer num = null;
        TrackEncryptionBox trackEncryptionBox = null;
        boolean z = false;
        while (true) {
            if (i - position >= size) {
                break;
            }
            parent.setPosition(i);
            int readInt = parent.readInt();
            int readInt2 = parent.readInt();
            if (readInt2 == Atom.TYPE_frma) {
                num = Integer.valueOf(parent.readInt());
            } else if (readInt2 == Atom.TYPE_schm) {
                parent.skipBytes(4);
                z = parent.readInt() == TYPE_cenc;
            } else if (readInt2 == Atom.TYPE_schi) {
                trackEncryptionBox = parseSchiFromParent(parent, i, readInt);
            }
            i += readInt;
        }
        if (!z) {
            return null;
        }
        Assertions.checkArgument(num != null, "frma atom is mandatory");
        Assertions.checkArgument(trackEncryptionBox != null, "schi->tenc atom is mandatory");
        return Pair.create(num, trackEncryptionBox);
    }

    private static TrackEncryptionBox parseSchiFromParent(ParsableByteArray parent, int position, int size) {
        int i = position + 8;
        while (i - position < size) {
            parent.setPosition(i);
            int readInt = parent.readInt();
            if (parent.readInt() == Atom.TYPE_tenc) {
                parent.skipBytes(6);
                boolean z = parent.readUnsignedByte() == 1;
                int readUnsignedByte = parent.readUnsignedByte();
                byte[] bArr = new byte[16];
                parent.readBytes(bArr, 0, 16);
                return new TrackEncryptionBox(z, readUnsignedByte, bArr);
            }
            i += readInt;
        }
        return null;
    }

    private static byte[] parseProjFromParent(ParsableByteArray parent, int position, int size) {
        int i = position + 8;
        while (i - position < size) {
            parent.setPosition(i);
            int readInt = parent.readInt();
            if (parent.readInt() == Atom.TYPE_proj) {
                return Arrays.copyOfRange(parent.data, i, readInt + i);
            }
            i += readInt;
        }
        return null;
    }

    private static int parseExpandableClassSize(ParsableByteArray data) {
        int readUnsignedByte = data.readUnsignedByte();
        int i = readUnsignedByte & 127;
        while ((readUnsignedByte & 128) == 128) {
            readUnsignedByte = data.readUnsignedByte();
            i = (i << 7) | (readUnsignedByte & 127);
        }
        return i;
    }

    /* loaded from: classes.dex */
    private static final class ChunkIterator {
        private final ParsableByteArray chunkOffsets;
        private final boolean chunkOffsetsAreLongs;
        public int index;
        public final int length;
        private int nextSamplesPerChunkChangeIndex;
        public int numSamples;
        public long offset;
        private int remainingSamplesPerChunkChanges;
        private final ParsableByteArray stsc;

        public ChunkIterator(ParsableByteArray stsc, ParsableByteArray chunkOffsets, boolean chunkOffsetsAreLongs) {
            this.stsc = stsc;
            this.chunkOffsets = chunkOffsets;
            this.chunkOffsetsAreLongs = chunkOffsetsAreLongs;
            chunkOffsets.setPosition(12);
            this.length = chunkOffsets.readUnsignedIntToInt();
            stsc.setPosition(12);
            this.remainingSamplesPerChunkChanges = stsc.readUnsignedIntToInt();
            Assertions.checkState(stsc.readInt() == 1, "first_chunk must be 1");
            this.index = -1;
        }

        public boolean moveNext() {
            int i = this.index + 1;
            this.index = i;
            if (i == this.length) {
                return false;
            }
            this.offset = this.chunkOffsetsAreLongs ? this.chunkOffsets.readUnsignedLongToLong() : this.chunkOffsets.readUnsignedInt();
            if (this.index == this.nextSamplesPerChunkChangeIndex) {
                this.numSamples = this.stsc.readUnsignedIntToInt();
                this.stsc.skipBytes(4);
                int i2 = this.remainingSamplesPerChunkChanges - 1;
                this.remainingSamplesPerChunkChanges = i2;
                this.nextSamplesPerChunkChangeIndex = i2 > 0 ? this.stsc.readUnsignedIntToInt() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class TkhdData {
        private final long duration;
        private final int id;
        private final int rotationDegrees;

        public TkhdData(int id, long duration, int rotationDegrees) {
            this.id = id;
            this.duration = duration;
            this.rotationDegrees = rotationDegrees;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class StsdData {
        public MediaFormat mediaFormat;
        public int nalUnitLengthFieldLength = -1;
        public final TrackEncryptionBox[] trackEncryptionBoxes;

        public StsdData(int numberOfEntries) {
            this.trackEncryptionBoxes = new TrackEncryptionBox[numberOfEntries];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class AvcCData {
        public final List<byte[]> initializationData;
        public final int nalUnitLengthFieldLength;
        public final float pixelWidthAspectRatio;

        public AvcCData(List<byte[]> initializationData, int nalUnitLengthFieldLength, float pixelWidthAspectRatio) {
            this.initializationData = initializationData;
            this.nalUnitLengthFieldLength = nalUnitLengthFieldLength;
            this.pixelWidthAspectRatio = pixelWidthAspectRatio;
        }
    }

    /* loaded from: classes.dex */
    static final class StszSampleSizeBox implements SampleSizeBox {
        private final ParsableByteArray data;
        private final int fixedSampleSize;
        private final int sampleCount;

        public StszSampleSizeBox(Atom.LeafAtom stszAtom) {
            ParsableByteArray parsableByteArray = stszAtom.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.fixedSampleSize = this.data.readUnsignedIntToInt();
            this.sampleCount = this.data.readUnsignedIntToInt();
        }

        @Override // com.google.android.exoplayer.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // com.google.android.exoplayer.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i = this.fixedSampleSize;
            return i == 0 ? this.data.readUnsignedIntToInt() : i;
        }

        @Override // com.google.android.exoplayer.extractor.mp4.AtomParsers.SampleSizeBox
        public boolean isFixedSampleSize() {
            return this.fixedSampleSize != 0;
        }
    }

    /* loaded from: classes.dex */
    static final class Stz2SampleSizeBox implements SampleSizeBox {
        private int currentByte;
        private final ParsableByteArray data;
        private final int fieldSize;
        private final int sampleCount;
        private int sampleIndex;

        public Stz2SampleSizeBox(Atom.LeafAtom stz2Atom) {
            ParsableByteArray parsableByteArray = stz2Atom.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.fieldSize = this.data.readUnsignedIntToInt() & 255;
            this.sampleCount = this.data.readUnsignedIntToInt();
        }

        @Override // com.google.android.exoplayer.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // com.google.android.exoplayer.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i = this.fieldSize;
            if (i == 8) {
                return this.data.readUnsignedByte();
            }
            if (i == 16) {
                return this.data.readUnsignedShort();
            }
            int i2 = this.sampleIndex;
            this.sampleIndex = i2 + 1;
            if (i2 % 2 == 0) {
                int readUnsignedByte = this.data.readUnsignedByte();
                this.currentByte = readUnsignedByte;
                return (readUnsignedByte & 240) >> 4;
            }
            return this.currentByte & 15;
        }

        @Override // com.google.android.exoplayer.extractor.mp4.AtomParsers.SampleSizeBox
        public boolean isFixedSampleSize() {
            return false;
        }
    }
}
