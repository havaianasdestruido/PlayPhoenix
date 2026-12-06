package com.google.android.exoplayer.extractor.flv;

import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes.dex */
final class ScriptTagPayloadReader extends TagPayloadReader {
    public ScriptTagPayloadReader(TrackOutput output) {
        super(output);
    }

    @Override // com.google.android.exoplayer.extractor.flv.TagPayloadReader
    protected boolean parseHeader(ParsableByteArray data) {
        return true;
    }

    @Override // com.google.android.exoplayer.extractor.flv.TagPayloadReader
    protected void parsePayload(ParsableByteArray data, long timeUs) throws ParserException {
        if (readAmfType(data) != 2) {
            throw new ParserException();
        }
        if (!"onMetaData".equals(readAmfString(data))) {
            return;
        }
        if (readAmfType(data) != 8) {
            throw new ParserException();
        }
        HashMap<String, Object> readAmfEcmaArray = readAmfEcmaArray(data);
        if (readAmfEcmaArray.containsKey("duration")) {
            double doubleValue = ((Double) readAmfEcmaArray.get("duration")).doubleValue();
            if (doubleValue > 0.0d) {
                setDurationUs((long) (doubleValue * 1000000.0d));
            }
        }
    }

    private static int readAmfType(ParsableByteArray data) {
        return data.readUnsignedByte();
    }

    private static Boolean readAmfBoolean(ParsableByteArray data) {
        return Boolean.valueOf(data.readUnsignedByte() == 1);
    }

    private static Double readAmfDouble(ParsableByteArray data) {
        return Double.valueOf(Double.longBitsToDouble(data.readLong()));
    }

    private static String readAmfString(ParsableByteArray data) {
        int readUnsignedShort = data.readUnsignedShort();
        int position = data.getPosition();
        data.skipBytes(readUnsignedShort);
        return new String(data.data, position, readUnsignedShort);
    }

    private static ArrayList<Object> readAmfStrictArray(ParsableByteArray data) {
        int readUnsignedIntToInt = data.readUnsignedIntToInt();
        ArrayList<Object> arrayList = new ArrayList<>(readUnsignedIntToInt);
        for (int i = 0; i < readUnsignedIntToInt; i++) {
            arrayList.add(readAmfData(data, readAmfType(data)));
        }
        return arrayList;
    }

    private static HashMap<String, Object> readAmfObject(ParsableByteArray data) {
        HashMap<String, Object> hashMap = new HashMap<>();
        while (true) {
            String readAmfString = readAmfString(data);
            int readAmfType = readAmfType(data);
            if (readAmfType != 9) {
                hashMap.put(readAmfString, readAmfData(data, readAmfType));
            } else {
                return hashMap;
            }
        }
    }

    private static HashMap<String, Object> readAmfEcmaArray(ParsableByteArray data) {
        int readUnsignedIntToInt = data.readUnsignedIntToInt();
        HashMap<String, Object> hashMap = new HashMap<>(readUnsignedIntToInt);
        for (int i = 0; i < readUnsignedIntToInt; i++) {
            hashMap.put(readAmfString(data), readAmfData(data, readAmfType(data)));
        }
        return hashMap;
    }

    private static Date readAmfDate(ParsableByteArray data) {
        Date date = new Date((long) readAmfDouble(data).doubleValue());
        data.skipBytes(2);
        return date;
    }

    private static Object readAmfData(ParsableByteArray data, int type) {
        if (type != 0) {
            if (type != 1) {
                if (type != 2) {
                    if (type != 3) {
                        if (type != 8) {
                            if (type != 10) {
                                if (type == 11) {
                                    return readAmfDate(data);
                                }
                                return null;
                            }
                            return readAmfStrictArray(data);
                        }
                        return readAmfEcmaArray(data);
                    }
                    return readAmfObject(data);
                }
                return readAmfString(data);
            }
            return readAmfBoolean(data);
        }
        return readAmfDouble(data);
    }
}
