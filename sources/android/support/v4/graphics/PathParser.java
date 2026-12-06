package android.support.v4.graphics;

import android.graphics.Path;
import android.util.Log;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class PathParser {
    static float[] copyOfRange(float[] fArr, int i, int i2) {
        if (i > i2) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (i < 0 || i > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i3 = i2 - i;
        int min = Math.min(i3, length - i);
        float[] fArr2 = new float[i3];
        System.arraycopy(fArr, i, fArr2, 0, min);
        return fArr2;
    }

    public static Path createPathFromPathData(String str) {
        Path path = new Path();
        PathDataNode[] createNodesFromPathData = createNodesFromPathData(str);
        if (createNodesFromPathData != null) {
            try {
                PathDataNode.nodesToPath(createNodesFromPathData, path);
                return path;
            } catch (RuntimeException e) {
                throw new RuntimeException("Error in parsing " + str, e);
            }
        }
        return null;
    }

    public static PathDataNode[] createNodesFromPathData(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = 1;
        int i2 = 0;
        while (i < str.length()) {
            int nextStart = nextStart(str, i);
            String trim = str.substring(i2, nextStart).trim();
            if (trim.length() > 0) {
                addNode(arrayList, trim.charAt(0), getFloats(trim));
            }
            i2 = nextStart;
            i = nextStart + 1;
        }
        if (i - i2 == 1 && i2 < str.length()) {
            addNode(arrayList, str.charAt(i2), new float[0]);
        }
        return (PathDataNode[]) arrayList.toArray(new PathDataNode[arrayList.size()]);
    }

    public static PathDataNode[] deepCopyNodes(PathDataNode[] pathDataNodeArr) {
        if (pathDataNodeArr == null) {
            return null;
        }
        PathDataNode[] pathDataNodeArr2 = new PathDataNode[pathDataNodeArr.length];
        for (int i = 0; i < pathDataNodeArr.length; i++) {
            pathDataNodeArr2[i] = new PathDataNode(pathDataNodeArr[i]);
        }
        return pathDataNodeArr2;
    }

    public static boolean canMorph(PathDataNode[] pathDataNodeArr, PathDataNode[] pathDataNodeArr2) {
        if (pathDataNodeArr == null || pathDataNodeArr2 == null || pathDataNodeArr.length != pathDataNodeArr2.length) {
            return false;
        }
        for (int i = 0; i < pathDataNodeArr.length; i++) {
            if (pathDataNodeArr[i].mType != pathDataNodeArr2[i].mType || pathDataNodeArr[i].mParams.length != pathDataNodeArr2[i].mParams.length) {
                return false;
            }
        }
        return true;
    }

    public static void updateNodes(PathDataNode[] pathDataNodeArr, PathDataNode[] pathDataNodeArr2) {
        for (int i = 0; i < pathDataNodeArr2.length; i++) {
            pathDataNodeArr[i].mType = pathDataNodeArr2[i].mType;
            for (int i2 = 0; i2 < pathDataNodeArr2[i].mParams.length; i2++) {
                pathDataNodeArr[i].mParams[i2] = pathDataNodeArr2[i].mParams[i2];
            }
        }
    }

    private static int nextStart(String str, int i) {
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (((charAt - 'A') * (charAt - 'Z') <= 0 || (charAt - 'a') * (charAt - 'z') <= 0) && charAt != 'e' && charAt != 'E') {
                return i;
            }
            i++;
        }
        return i;
    }

    private static void addNode(ArrayList<PathDataNode> arrayList, char c, float[] fArr) {
        arrayList.add(new PathDataNode(c, fArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ExtractFloatResult {
        int mEndPosition;
        boolean mEndWithNegOrDot;

        ExtractFloatResult() {
        }
    }

    private static float[] getFloats(String str) {
        if (str.charAt(0) == 'z' || str.charAt(0) == 'Z') {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            ExtractFloatResult extractFloatResult = new ExtractFloatResult();
            int length = str.length();
            int i = 1;
            int i2 = 0;
            while (i < length) {
                extract(str, i, extractFloatResult);
                int i3 = extractFloatResult.mEndPosition;
                if (i < i3) {
                    fArr[i2] = Float.parseFloat(str.substring(i, i3));
                    i2++;
                }
                if (extractFloatResult.mEndWithNegOrDot) {
                    i = i3;
                } else {
                    i = i3 + 1;
                }
            }
            return copyOfRange(fArr, 0, i2);
        } catch (NumberFormatException e) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0046 A[LOOP:0: B:3:0x000a->B:24:0x0046, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0049 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void extract(java.lang.String r8, int r9, android.support.v4.graphics.PathParser.ExtractFloatResult r10) {
        /*
            r0 = 0
            r10.mEndWithNegOrDot = r0
            r1 = r9
            r2 = 0
            r3 = 0
            r4 = 0
        La:
            int r5 = r8.length()
            if (r1 >= r5) goto L49
        L12:
            char r5 = r8.charAt(r1)
            r6 = 32
            r7 = 1
            if (r5 == r6) goto L40
            r6 = 69
            if (r5 == r6) goto L3e
            r6 = 101(0x65, float:1.42E-43)
            if (r5 == r6) goto L3e
            switch(r5) {
                case 44: goto L40;
                case 45: goto L32;
                case 46: goto L27;
                default: goto L26;
            }
        L26:
            goto L3c
        L27:
            if (r3 != 0) goto L2c
            r2 = 0
            r3 = 1
            goto L43
        L2c:
            r10.mEndWithNegOrDot = r7
            r2 = 0
            r4 = 1
            goto L43
        L32:
            if (r1 == r9) goto L3c
            if (r2 != 0) goto L3c
        L37:
            r10.mEndWithNegOrDot = r7
            r2 = 0
            r4 = 1
            goto L43
        L3c:
            r2 = 0
            goto L43
        L3e:
            r2 = 1
            goto L43
        L40:
            r2 = 0
            r4 = 1
        L43:
            if (r4 == 0) goto L46
            goto L49
        L46:
            int r1 = r1 + 1
            goto La
        L49:
            r10.mEndPosition = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.graphics.PathParser.extract(java.lang.String, int, android.support.v4.graphics.PathParser$ExtractFloatResult):void");
    }

    /* loaded from: classes.dex */
    public static class PathDataNode {
        public float[] mParams;
        public char mType;

        PathDataNode(char c, float[] fArr) {
            this.mType = c;
            this.mParams = fArr;
        }

        PathDataNode(PathDataNode pathDataNode) {
            this.mType = pathDataNode.mType;
            float[] fArr = pathDataNode.mParams;
            this.mParams = PathParser.copyOfRange(fArr, 0, fArr.length);
        }

        public static void nodesToPath(PathDataNode[] pathDataNodeArr, Path path) {
            float[] fArr = new float[6];
            char c = 'm';
            for (int i = 0; i < pathDataNodeArr.length; i++) {
                addCommand(path, fArr, c, pathDataNodeArr[i].mType, pathDataNodeArr[i].mParams);
                c = pathDataNodeArr[i].mType;
            }
        }

        public void interpolatePathDataNode(PathDataNode pathDataNode, PathDataNode pathDataNode2, float f) {
            this.mType = pathDataNode.mType;
            int i = 0;
            while (true) {
                float[] fArr = pathDataNode.mParams;
                if (i < fArr.length) {
                    this.mParams[i] = (fArr[i] * (1.0f - f)) + (pathDataNode2.mParams[i] * f);
                    i++;
                } else {
                    return;
                }
            }
        }

        private static void addCommand(Path path, float[] fArr, char c, char c2, float[] fArr2) {
            int i;
            int i2;
            float f;
            float f2;
            float f3;
            float f4;
            float f5;
            float f6;
            char c3 = c2;
            float f7 = fArr[0];
            float f8 = fArr[1];
            float f9 = fArr[2];
            float f10 = fArr[3];
            float f11 = fArr[4];
            float f12 = fArr[5];
            switch (c3) {
                case 'A':
                case 'a':
                    i = 7;
                    break;
                case 'C':
                case 'c':
                    i = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i = 1;
                    break;
                case 'L':
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case 't':
                    i = 2;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f11, f12);
                    f7 = f11;
                    f9 = f7;
                    f8 = f12;
                    f10 = f8;
                    i = 2;
                    break;
                default:
                    i = 2;
                    break;
            }
            float f13 = f7;
            float f14 = f8;
            float f15 = f11;
            float f16 = f12;
            int i3 = 0;
            char c4 = c;
            while (i3 < fArr2.length) {
                if (c3 == 'A') {
                    i2 = i3;
                    int i4 = i2 + 5;
                    int i5 = i2 + 6;
                    drawArc(path, f13, f14, fArr2[i4], fArr2[i5], fArr2[i2 + 0], fArr2[i2 + 1], fArr2[i2 + 2], fArr2[i2 + 3] != 0.0f, fArr2[i2 + 4] != 0.0f);
                    f13 = fArr2[i4];
                    f14 = fArr2[i5];
                    f10 = f14;
                    f9 = f13;
                } else if (c3 == 'C') {
                    i2 = i3;
                    int i6 = i2 + 2;
                    int i7 = i2 + 3;
                    int i8 = i2 + 4;
                    int i9 = i2 + 5;
                    path.cubicTo(fArr2[i2 + 0], fArr2[i2 + 1], fArr2[i6], fArr2[i7], fArr2[i8], fArr2[i9]);
                    f13 = fArr2[i8];
                    float f17 = fArr2[i9];
                    float f18 = fArr2[i6];
                    float f19 = fArr2[i7];
                    f14 = f17;
                    f10 = f19;
                    f9 = f18;
                } else if (c3 == 'H') {
                    i2 = i3;
                    int i10 = i2 + 0;
                    path.lineTo(fArr2[i10], f14);
                    f13 = fArr2[i10];
                } else if (c3 == 'Q') {
                    i2 = i3;
                    int i11 = i2 + 0;
                    int i12 = i2 + 1;
                    int i13 = i2 + 2;
                    int i14 = i2 + 3;
                    path.quadTo(fArr2[i11], fArr2[i12], fArr2[i13], fArr2[i14]);
                    float f20 = fArr2[i11];
                    float f21 = fArr2[i12];
                    f13 = fArr2[i13];
                    f14 = fArr2[i14];
                    f9 = f20;
                    f10 = f21;
                } else if (c3 == 'V') {
                    i2 = i3;
                    int i15 = i2 + 0;
                    path.lineTo(f13, fArr2[i15]);
                    f14 = fArr2[i15];
                } else if (c3 == 'a') {
                    int i16 = i3 + 5;
                    float f22 = fArr2[i16] + f13;
                    int i17 = i3 + 6;
                    float f23 = fArr2[i17] + f14;
                    float f24 = fArr2[i3 + 0];
                    float f25 = fArr2[i3 + 1];
                    float f26 = fArr2[i3 + 2];
                    float f27 = f13;
                    boolean z = fArr2[i3 + 3] != 0.0f;
                    i2 = i3;
                    drawArc(path, f13, f14, f22, f23, f24, f25, f26, z, fArr2[i3 + 4] != 0.0f);
                    f13 = f27 + fArr2[i16];
                    f14 += fArr2[i17];
                    f10 = f14;
                    f9 = f13;
                } else if (c3 == 'c') {
                    int i18 = i3 + 2;
                    int i19 = i3 + 3;
                    int i20 = i3 + 4;
                    int i21 = i3 + 5;
                    path.rCubicTo(fArr2[i3 + 0], fArr2[i3 + 1], fArr2[i18], fArr2[i19], fArr2[i20], fArr2[i21]);
                    float f28 = fArr2[i18] + f13;
                    float f29 = fArr2[i19] + f14;
                    f13 += fArr2[i20];
                    f14 += fArr2[i21];
                    f9 = f28;
                    f10 = f29;
                    i2 = i3;
                } else if (c3 == 'h') {
                    int i22 = i3 + 0;
                    path.rLineTo(fArr2[i22], 0.0f);
                    f13 += fArr2[i22];
                    i2 = i3;
                } else if (c3 == 'q') {
                    int i23 = i3 + 0;
                    int i24 = i3 + 1;
                    int i25 = i3 + 2;
                    int i26 = i3 + 3;
                    path.rQuadTo(fArr2[i23], fArr2[i24], fArr2[i25], fArr2[i26]);
                    float f30 = fArr2[i23] + f13;
                    float f31 = fArr2[i24] + f14;
                    f13 += fArr2[i25];
                    f14 += fArr2[i26];
                    f9 = f30;
                    f10 = f31;
                    i2 = i3;
                } else if (c3 == 'v') {
                    int i27 = i3 + 0;
                    path.rLineTo(0.0f, fArr2[i27]);
                    f14 += fArr2[i27];
                    i2 = i3;
                } else if (c3 == 'L') {
                    int i28 = i3 + 0;
                    int i29 = i3 + 1;
                    path.lineTo(fArr2[i28], fArr2[i29]);
                    f13 = fArr2[i28];
                    f14 = fArr2[i29];
                    i2 = i3;
                } else if (c3 == 'M') {
                    int i30 = i3 + 0;
                    f13 = fArr2[i30];
                    int i31 = i3 + 1;
                    f14 = fArr2[i31];
                    if (i3 > 0) {
                        path.lineTo(fArr2[i30], fArr2[i31]);
                        i2 = i3;
                    } else {
                        path.moveTo(fArr2[i30], fArr2[i31]);
                        f16 = f14;
                        f15 = f13;
                        i2 = i3;
                    }
                } else if (c3 == 'S') {
                    if (c4 == 'c' || c4 == 's' || c4 == 'C' || c4 == 'S') {
                        float f32 = (f13 * 2.0f) - f9;
                        f = (f14 * 2.0f) - f10;
                        f2 = f32;
                    } else {
                        f = f14;
                        f2 = f13;
                    }
                    int i32 = i3 + 0;
                    int i33 = i3 + 1;
                    int i34 = i3 + 2;
                    int i35 = i3 + 3;
                    path.cubicTo(f2, f, fArr2[i32], fArr2[i33], fArr2[i34], fArr2[i35]);
                    float f33 = fArr2[i32];
                    float f34 = fArr2[i33];
                    f13 = fArr2[i34];
                    f14 = fArr2[i35];
                    f9 = f33;
                    f10 = f34;
                    i2 = i3;
                } else if (c3 == 'T') {
                    if (c4 == 'q' || c4 == 't' || c4 == 'Q' || c4 == 'T') {
                        f13 = (f13 * 2.0f) - f9;
                        f14 = (f14 * 2.0f) - f10;
                    }
                    int i36 = i3 + 0;
                    int i37 = i3 + 1;
                    path.quadTo(f13, f14, fArr2[i36], fArr2[i37]);
                    float f35 = fArr2[i36];
                    float f36 = fArr2[i37];
                    f10 = f14;
                    f9 = f13;
                    i2 = i3;
                    f13 = f35;
                    f14 = f36;
                } else if (c3 == 'l') {
                    int i38 = i3 + 0;
                    int i39 = i3 + 1;
                    path.rLineTo(fArr2[i38], fArr2[i39]);
                    f13 += fArr2[i38];
                    f14 += fArr2[i39];
                    i2 = i3;
                } else if (c3 == 'm') {
                    int i40 = i3 + 0;
                    f13 += fArr2[i40];
                    int i41 = i3 + 1;
                    f14 += fArr2[i41];
                    if (i3 > 0) {
                        path.rLineTo(fArr2[i40], fArr2[i41]);
                        i2 = i3;
                    } else {
                        path.rMoveTo(fArr2[i40], fArr2[i41]);
                        f16 = f14;
                        f15 = f13;
                        i2 = i3;
                    }
                } else if (c3 == 's') {
                    if (c4 == 'c' || c4 == 's' || c4 == 'C' || c4 == 'S') {
                        float f37 = f13 - f9;
                        f3 = f14 - f10;
                        f4 = f37;
                    } else {
                        f4 = 0.0f;
                        f3 = 0.0f;
                    }
                    int i42 = i3 + 0;
                    int i43 = i3 + 1;
                    int i44 = i3 + 2;
                    int i45 = i3 + 3;
                    path.rCubicTo(f4, f3, fArr2[i42], fArr2[i43], fArr2[i44], fArr2[i45]);
                    float f38 = fArr2[i42] + f13;
                    float f39 = fArr2[i43] + f14;
                    f13 += fArr2[i44];
                    f14 += fArr2[i45];
                    f9 = f38;
                    f10 = f39;
                    i2 = i3;
                } else if (c3 != 't') {
                    i2 = i3;
                } else {
                    if (c4 == 'q' || c4 == 't' || c4 == 'Q' || c4 == 'T') {
                        f5 = f13 - f9;
                        f6 = f14 - f10;
                    } else {
                        f6 = 0.0f;
                        f5 = 0.0f;
                    }
                    int i46 = i3 + 0;
                    int i47 = i3 + 1;
                    path.rQuadTo(f5, f6, fArr2[i46], fArr2[i47]);
                    float f40 = f5 + f13;
                    float f41 = f6 + f14;
                    f13 += fArr2[i46];
                    f14 += fArr2[i47];
                    f10 = f41;
                    f9 = f40;
                    i2 = i3;
                }
                i3 = i2 + i;
                c4 = c2;
                c3 = c4;
            }
            fArr[0] = f13;
            fArr[1] = f14;
            fArr[2] = f9;
            fArr[3] = f10;
            fArr[4] = f15;
            fArr[5] = f16;
        }

        private static void drawArc(Path path, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, boolean z2) {
            double d;
            double d2;
            double radians = Math.toRadians(f7);
            double cos = Math.cos(radians);
            double sin = Math.sin(radians);
            double d3 = f;
            Double.isNaN(d3);
            double d4 = d3 * cos;
            double d5 = f2;
            Double.isNaN(d5);
            double d6 = f5;
            Double.isNaN(d6);
            double d7 = (d4 + (d5 * sin)) / d6;
            double d8 = -f;
            Double.isNaN(d8);
            Double.isNaN(d5);
            double d9 = f6;
            Double.isNaN(d9);
            double d10 = ((d8 * sin) + (d5 * cos)) / d9;
            double d11 = f3;
            Double.isNaN(d11);
            double d12 = f4;
            Double.isNaN(d12);
            Double.isNaN(d6);
            double d13 = ((d11 * cos) + (d12 * sin)) / d6;
            double d14 = -f3;
            Double.isNaN(d14);
            Double.isNaN(d12);
            Double.isNaN(d9);
            double d15 = ((d14 * sin) + (d12 * cos)) / d9;
            double d16 = d7 - d13;
            double d17 = d10 - d15;
            double d18 = (d7 + d13) / 2.0d;
            double d19 = (d10 + d15) / 2.0d;
            double d20 = (d16 * d16) + (d17 * d17);
            if (d20 == 0.0d) {
                Log.w("PathParser", " Points are coincident");
                return;
            }
            double d21 = (1.0d / d20) - 0.25d;
            if (d21 < 0.0d) {
                Log.w("PathParser", "Points are too far apart " + d20);
                float sqrt = (float) (Math.sqrt(d20) / 1.99999d);
                drawArc(path, f, f2, f3, f4, f5 * sqrt, f6 * sqrt, f7, z, z2);
                return;
            }
            double sqrt2 = Math.sqrt(d21);
            double d22 = d16 * sqrt2;
            double d23 = sqrt2 * d17;
            if (z == z2) {
                d = d18 - d23;
                d2 = d19 + d22;
            } else {
                d = d18 + d23;
                d2 = d19 - d22;
            }
            double atan2 = Math.atan2(d10 - d2, d7 - d);
            double atan22 = Math.atan2(d15 - d2, d13 - d) - atan2;
            if (z2 != (atan22 >= 0.0d)) {
                if (atan22 > 0.0d) {
                    atan22 -= 6.283185307179586d;
                } else {
                    atan22 += 6.283185307179586d;
                }
            }
            Double.isNaN(d6);
            double d24 = d * d6;
            Double.isNaN(d9);
            double d25 = d2 * d9;
            arcToBezier(path, (d24 * cos) - (d25 * sin), (d24 * sin) + (d25 * cos), d6, d9, d3, d5, radians, atan2, atan22);
        }

        private static void arcToBezier(Path path, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
            double d10 = d3;
            int ceil = (int) Math.ceil(Math.abs((d9 * 4.0d) / 3.141592653589793d));
            double cos = Math.cos(d7);
            double sin = Math.sin(d7);
            double cos2 = Math.cos(d8);
            double sin2 = Math.sin(d8);
            double d11 = -d10;
            double d12 = d11 * cos;
            double d13 = d4 * sin;
            double d14 = (d12 * sin2) - (d13 * cos2);
            double d15 = d11 * sin;
            double d16 = d4 * cos;
            double d17 = (sin2 * d15) + (cos2 * d16);
            double d18 = ceil;
            Double.isNaN(d18);
            double d19 = d9 / d18;
            double d20 = d5;
            double d21 = d6;
            double d22 = d17;
            double d23 = d14;
            int i = 0;
            double d24 = d8;
            while (i < ceil) {
                double d25 = d24 + d19;
                double sin3 = Math.sin(d25);
                double cos3 = Math.cos(d25);
                double d26 = (d + ((d10 * cos) * cos3)) - (d13 * sin3);
                double d27 = d2 + (d10 * sin * cos3) + (d16 * sin3);
                double d28 = (d12 * sin3) - (d13 * cos3);
                double d29 = (sin3 * d15) + (cos3 * d16);
                double d30 = d25 - d24;
                double tan = Math.tan(d30 / 2.0d);
                double sin4 = (Math.sin(d30) * (Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d)) / 3.0d;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) (d20 + (d23 * sin4)), (float) (d21 + (d22 * sin4)), (float) (d26 - (sin4 * d28)), (float) (d27 - (sin4 * d29)), (float) d26, (float) d27);
                i++;
                d19 = d19;
                ceil = ceil;
                sin = sin;
                d21 = d27;
                d15 = d15;
                d24 = d25;
                d22 = d29;
                d23 = d28;
                cos = cos;
                d10 = d3;
                d20 = d26;
            }
        }
    }
}
