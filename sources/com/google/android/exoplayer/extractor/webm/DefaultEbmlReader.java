package com.google.android.exoplayer.extractor.webm;

import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.util.Assertions;
import java.io.EOFException;
import java.io.IOException;
import java.util.Stack;

/* loaded from: classes.dex */
final class DefaultEbmlReader implements EbmlReader {
    private long elementContentSize;
    private int elementId;
    private int elementState;
    private EbmlReaderOutput output;
    private final byte[] scratch = new byte[8];
    private final Stack<MasterElement> masterElementsStack = new Stack<>();
    private final VarintReader varintReader = new VarintReader();

    @Override // com.google.android.exoplayer.extractor.webm.EbmlReader
    public void init(EbmlReaderOutput eventHandler) {
        this.output = eventHandler;
    }

    @Override // com.google.android.exoplayer.extractor.webm.EbmlReader
    public void reset() {
        this.elementState = 0;
        this.masterElementsStack.clear();
        this.varintReader.reset();
    }

    @Override // com.google.android.exoplayer.extractor.webm.EbmlReader
    public boolean read(ExtractorInput input) throws IOException, InterruptedException {
        Assertions.checkState(this.output != null);
        while (true) {
            if (this.masterElementsStack.isEmpty() || input.getPosition() < this.masterElementsStack.peek().elementEndPosition) {
                if (this.elementState == 0) {
                    long readUnsignedVarint = this.varintReader.readUnsignedVarint(input, true, false, 4);
                    if (readUnsignedVarint == -2) {
                        readUnsignedVarint = maybeResyncToNextLevel1Element(input);
                    }
                    if (readUnsignedVarint == -1) {
                        return false;
                    }
                    this.elementId = (int) readUnsignedVarint;
                    this.elementState = 1;
                }
                if (this.elementState == 1) {
                    this.elementContentSize = this.varintReader.readUnsignedVarint(input, false, true, 8);
                    this.elementState = 2;
                }
                int elementType = this.output.getElementType(this.elementId);
                if (elementType != 0) {
                    if (elementType == 1) {
                        long position = input.getPosition();
                        this.masterElementsStack.add(new MasterElement(this.elementId, this.elementContentSize + position));
                        this.output.startMasterElement(this.elementId, position, this.elementContentSize);
                        this.elementState = 0;
                        return true;
                    } else if (elementType == 2) {
                        long j = this.elementContentSize;
                        if (j > 8) {
                            long j2 = this.elementContentSize;
                            StringBuilder sb = new StringBuilder(42);
                            sb.append("Invalid integer size: ");
                            sb.append(j2);
                            throw new ParserException(sb.toString());
                        }
                        this.output.integerElement(this.elementId, readInteger(input, (int) j));
                        this.elementState = 0;
                        return true;
                    } else if (elementType == 3) {
                        long j3 = this.elementContentSize;
                        if (j3 > 2147483647L) {
                            long j4 = this.elementContentSize;
                            StringBuilder sb2 = new StringBuilder(41);
                            sb2.append("String element size: ");
                            sb2.append(j4);
                            throw new ParserException(sb2.toString());
                        }
                        this.output.stringElement(this.elementId, readString(input, (int) j3));
                        this.elementState = 0;
                        return true;
                    } else if (elementType == 4) {
                        this.output.binaryElement(this.elementId, (int) this.elementContentSize, input);
                        this.elementState = 0;
                        return true;
                    } else if (elementType == 5) {
                        long j5 = this.elementContentSize;
                        if (j5 != 4 && j5 != 8) {
                            long j6 = this.elementContentSize;
                            StringBuilder sb3 = new StringBuilder(40);
                            sb3.append("Invalid float size: ");
                            sb3.append(j6);
                            throw new ParserException(sb3.toString());
                        }
                        this.output.floatElement(this.elementId, readFloat(input, (int) this.elementContentSize));
                        this.elementState = 0;
                        return true;
                    } else {
                        StringBuilder sb4 = new StringBuilder(32);
                        sb4.append("Invalid element type ");
                        sb4.append(elementType);
                        throw new ParserException(sb4.toString());
                    }
                }
                input.skipFully((int) this.elementContentSize);
                this.elementState = 0;
            } else {
                this.output.endMasterElement(this.masterElementsStack.pop().elementId);
                return true;
            }
        }
    }

    private long maybeResyncToNextLevel1Element(ExtractorInput input) throws EOFException, IOException, InterruptedException {
        input.resetPeekPosition();
        while (true) {
            input.peekFully(this.scratch, 0, 4);
            int parseUnsignedVarintLength = VarintReader.parseUnsignedVarintLength(this.scratch[0]);
            if (parseUnsignedVarintLength != -1 && parseUnsignedVarintLength <= 4) {
                int assembleVarint = (int) VarintReader.assembleVarint(this.scratch, parseUnsignedVarintLength, false);
                if (this.output.isLevel1Element(assembleVarint)) {
                    input.skipFully(parseUnsignedVarintLength);
                    return assembleVarint;
                }
            }
            input.skipFully(1);
        }
    }

    private long readInteger(ExtractorInput input, int byteLength) throws IOException, InterruptedException {
        input.readFully(this.scratch, 0, byteLength);
        long j = 0;
        for (int i = 0; i < byteLength; i++) {
            j = (j << 8) | (this.scratch[i] & 255);
        }
        return j;
    }

    private double readFloat(ExtractorInput input, int byteLength) throws IOException, InterruptedException {
        long readInteger = readInteger(input, byteLength);
        if (byteLength == 4) {
            return Float.intBitsToFloat((int) readInteger);
        }
        return Double.longBitsToDouble(readInteger);
    }

    private String readString(ExtractorInput input, int byteLength) throws IOException, InterruptedException {
        if (byteLength == 0) {
            return "";
        }
        byte[] bArr = new byte[byteLength];
        input.readFully(bArr, 0, byteLength);
        return new String(bArr);
    }

    /* loaded from: classes.dex */
    private static final class MasterElement {
        private final long elementEndPosition;
        private final int elementId;

        private MasterElement(int elementId, long elementEndPosition) {
            this.elementId = elementId;
            this.elementEndPosition = elementEndPosition;
        }
    }
}
