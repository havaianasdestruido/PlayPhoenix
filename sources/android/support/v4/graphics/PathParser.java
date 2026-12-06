package android.support.v4.graphics;

import android.graphics.Path;
import android.util.Log;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class PathParser {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class ExtractFloatResult {
        int mEndPosition;
        boolean mEndWithNegOrDot;

        ExtractFloatResult() {
        }
    }

    /* loaded from: classes.dex */
    public class PathDataNode {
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

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private static void addCommand(Path path, float[] fArr, char c, char c2, float[] fArr2) {
            int i;
            int i2;
            float f;
            float f2;
            float f3;
            float f4;
            float f5;
            float f6;
            float f7;
            float f8;
            float f9;
            float f10;
            float f11;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[2];
            float f15 = fArr[3];
            float f16 = fArr[4];
            float f17 = fArr[5];
            switch (c2) {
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
                default:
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
                    path.moveTo(f16, f17);
                    f12 = f16;
                    f14 = f12;
                    f13 = f17;
                    f15 = f13;
                    i = 2;
                    break;
            }
            float f18 = f12;
            float f19 = f13;
            float f20 = f16;
            float f21 = f17;
            int i3 = 0;
            char c3 = c;
            while (i3 < fArr2.length) {
                float f22 = 0.0f;
                switch (c2) {
                    case 'A':
                        i2 = i3;
                        int i4 = i2 + 5;
                        int i5 = i2 + 6;
                        drawArc(path, f18, f19, fArr2[i4], fArr2[i5], fArr2[i2], fArr2[i2 + 1], fArr2[i2 + 2], fArr2[i2 + 3] != 0.0f, fArr2[i2 + 4] != 0.0f);
                        f18 = fArr2[i4];
                        f19 = fArr2[i5];
                        f15 = f19;
                        f14 = f18;
                        break;
                    case 'C':
                        i2 = i3;
                        int i6 = i2 + 2;
                        int i7 = i2 + 3;
                        int i8 = i2 + 4;
                        int i9 = i2 + 5;
                        path.cubicTo(fArr2[i2], fArr2[i2 + 1], fArr2[i6], fArr2[i7], fArr2[i8], fArr2[i9]);
                        f18 = fArr2[i8];
                        float f23 = fArr2[i9];
                        float f24 = fArr2[i6];
                        float f25 = fArr2[i7];
                        f19 = f23;
                        f15 = f25;
                        f14 = f24;
                        break;
                    case 'H':
                        i2 = i3;
                        path.lineTo(fArr2[i2], f19);
                        f18 = fArr2[i2];
                        break;
                    case 'L':
                        i2 = i3;
                        int i10 = i2 + 1;
                        path.lineTo(fArr2[i2], fArr2[i10]);
                        f18 = fArr2[i2];
                        f19 = fArr2[i10];
                        break;
                    case 'M':
                        i2 = i3;
                        f18 = fArr2[i2];
                        int i11 = i2 + 1;
                        f19 = fArr2[i11];
                        if (i2 <= 0) {
                            path.moveTo(fArr2[i2], fArr2[i11]);
                            f21 = f19;
                            f20 = f18;
                            break;
                        } else {
                            path.lineTo(fArr2[i2], fArr2[i11]);
                            break;
                        }
                    case 'Q':
                        i2 = i3;
                        int i12 = i2 + 1;
                        int i13 = i2 + 2;
                        int i14 = i2 + 3;
                        path.quadTo(fArr2[i2], fArr2[i12], fArr2[i13], fArr2[i14]);
                        float f26 = fArr2[i2];
                        float f27 = fArr2[i12];
                        f18 = fArr2[i13];
                        f19 = fArr2[i14];
                        f14 = f26;
                        f15 = f27;
                        break;
                    case 'S':
                        i2 = i3;
                        float f28 = f19;
                        float f29 = f18;
                        if (c3 == 'c' || c3 == 's' || c3 == 'C' || c3 == 'S') {
                            float f30 = (f29 + f29) - f14;
                            f = (f28 + f28) - f15;
                            f2 = f30;
                        } else {
                            f = f28;
                            f2 = f29;
                        }
                        int i15 = i2 + 1;
                        int i16 = i2 + 2;
                        int i17 = i2 + 3;
                        path.cubicTo(f2, f, fArr2[i2], fArr2[i15], fArr2[i16], fArr2[i17]);
                        float f31 = fArr2[i2];
                        float f32 = fArr2[i15];
                        float f33 = fArr2[i16];
                        f19 = fArr2[i17];
                        f15 = f32;
                        f18 = f33;
                        f14 = f31;
                        break;
                    case 'T':
                        i2 = i3;
                        float f34 = f19;
                        float f35 = f18;
                        if (c3 == 'q' || c3 == 't' || c3 == 'Q' || c3 == 'T') {
                            f3 = (f35 + f35) - f14;
                            f4 = (f34 + f34) - f15;
                        } else {
                            f3 = f35;
                            f4 = f34;
                        }
                        int i18 = i2 + 1;
                        path.quadTo(f3, f4, fArr2[i2], fArr2[i18]);
                        f15 = f4;
                        f14 = f3;
                        f18 = fArr2[i2];
                        f19 = fArr2[i18];
                        break;
                    case 'V':
                        i2 = i3;
                        path.lineTo(f18, fArr2[i2]);
                        f19 = fArr2[i2];
                        break;
                    case 'a':
                        int i19 = i3 + 5;
                        int i20 = i3 + 6;
                        i2 = i3;
                        drawArc(path, f18, f19, fArr2[i19] + f18, fArr2[i20] + f19, fArr2[i3], fArr2[i3 + 1], fArr2[i3 + 2], fArr2[i3 + 3] != 0.0f, fArr2[i3 + 4] != 0.0f);
                        f18 += fArr2[i19];
                        f19 += fArr2[i20];
                        f15 = f19;
                        f14 = f18;
                        break;
                    case 'c':
                        int i21 = i3 + 2;
                        int i22 = i3 + 3;
                        int i23 = i3 + 4;
                        int i24 = i3 + 5;
                        path.rCubicTo(fArr2[i3], fArr2[i3 + 1], fArr2[i21], fArr2[i22], fArr2[i23], fArr2[i24]);
                        f5 = fArr2[i21] + f18;
                        f6 = fArr2[i22] + f19;
                        f18 += fArr2[i23];
                        f7 = fArr2[i24];
                        f19 += f7;
                        f14 = f5;
                        f15 = f6;
                        i2 = i3;
                        break;
                    case 'h':
                        path.rLineTo(fArr2[i3], 0.0f);
                        f18 += fArr2[i3];
                        i2 = i3;
                        break;
                    case 'l':
                        int i25 = i3 + 1;
                        path.rLineTo(fArr2[i3], fArr2[i25]);
                        f18 += fArr2[i3];
                        f8 = fArr2[i25];
                        f19 += f8;
                        i2 = i3;
                        break;
                    case 'm':
                        f18 += fArr2[i3];
                        int i26 = i3 + 1;
                        f19 += fArr2[i26];
                        if (i3 <= 0) {
                            path.rMoveTo(fArr2[i3], fArr2[i26]);
                            i2 = i3;
                            f21 = f19;
                            f20 = f18;
                            break;
                        } else {
                            path.rLineTo(fArr2[i3], fArr2[i26]);
                            i2 = i3;
                            break;
                        }
                    case 'q':
                        int i27 = i3 + 1;
                        int i28 = i3 + 2;
                        int i29 = i3 + 3;
                        path.rQuadTo(fArr2[i3], fArr2[i27], fArr2[i28], fArr2[i29]);
                        f5 = fArr2[i3] + f18;
                        f6 = fArr2[i27] + f19;
                        f18 += fArr2[i28];
                        f7 = fArr2[i29];
                        f19 += f7;
                        f14 = f5;
                        f15 = f6;
                        i2 = i3;
                        break;
                    case 's':
                        if (c3 == 'c' || c3 == 's' || c3 == 'C' || c3 == 'S') {
                            float f36 = f18 - f14;
                            f9 = f19 - f15;
                            f10 = f36;
                        } else {
                            f10 = 0.0f;
                            f9 = 0.0f;
                        }
                        int i30 = i3 + 1;
                        int i31 = i3 + 2;
                        int i32 = i3 + 3;
                        path.rCubicTo(f10, f9, fArr2[i3], fArr2[i30], fArr2[i31], fArr2[i32]);
                        f5 = fArr2[i3] + f18;
                        f6 = fArr2[i30] + f19;
                        f18 += fArr2[i31];
                        f7 = fArr2[i32];
                        f19 += f7;
                        f14 = f5;
                        f15 = f6;
                        i2 = i3;
                        break;
                    case 't':
                        if (c3 == 'q' || c3 == 't' || c3 == 'Q' || c3 == 'T') {
                            f22 = f18 - f14;
                            f11 = f19 - f15;
                        } else {
                            f11 = 0.0f;
                        }
                        int i33 = i3 + 1;
                        path.rQuadTo(f22, f11, fArr2[i3], fArr2[i33]);
                        float f37 = f22 + f18;
                        float f38 = f11 + f19;
                        f18 += fArr2[i3];
                        f19 += fArr2[i33];
                        f15 = f38;
                        f14 = f37;
                        i2 = i3;
                        break;
                    case 'v':
                        path.rLineTo(0.0f, fArr2[i3]);
                        f8 = fArr2[i3];
                        f19 += f8;
                        i2 = i3;
                        break;
                    default:
                        i2 = i3;
                        break;
                }
                i3 = i2 + i;
                c3 = c2;
            }
            fArr[0] = f18;
            fArr[1] = f19;
            fArr[2] = f14;
            fArr[3] = f15;
            fArr[4] = f20;
            fArr[5] = f21;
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
            double d20 = d8;
            double d21 = d17;
            double d22 = d14;
            int i = 0;
            double d23 = d5;
            double d24 = d6;
            while (i < ceil) {
                double d25 = d20 + d19;
                double sin3 = Math.sin(d25);
                double cos3 = Math.cos(d25);
                double d26 = (d + ((d10 * cos) * cos3)) - (d13 * sin3);
                double d27 = d2 + (d10 * sin * cos3) + (d16 * sin3);
                double d28 = (d12 * sin3) - (d13 * cos3);
                double d29 = (sin3 * d15) + (cos3 * d16);
                double d30 = d25 - d20;
                double tan = Math.tan(d30 / 2.0d);
                double sin4 = (Math.sin(d30) * (Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d)) / 3.0d;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) (d23 + (d22 * sin4)), (float) (d24 + (d21 * sin4)), (float) (d26 - (sin4 * d28)), (float) (d27 - (sin4 * d29)), (float) d26, (float) d27);
                i++;
                d24 = d27;
                d23 = d26;
                sin = sin;
                d20 = d25;
                d21 = d29;
                cos = cos;
                d22 = d28;
                ceil = ceil;
                d10 = d3;
            }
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
                atan22 += atan22 > 0.0d ? -6.283185307179586d : 6.283185307179586d;
            }
            Double.isNaN(d6);
            double d24 = d * d6;
            Double.isNaN(d9);
            double d25 = d2 * d9;
            arcToBezier(path, (d24 * cos) - (d25 * sin), (d24 * sin) + (d25 * cos), d6, d9, d3, d5, radians, atan2, atan22);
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
                if (i >= fArr.length) {
                    return;
                }
                this.mParams[i] = (fArr[i] * (1.0f - f)) + (pathDataNode2.mParams[i] * f);
                i++;
            }
        }
    }

    private static void addNode(ArrayList<PathDataNode> arrayList, char c, float[] fArr) {
        arrayList.add(new PathDataNode(c, fArr));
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

    static float[] copyOfRange(float[] fArr, int i, int i2) {
        if (i <= i2) {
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
        throw new IllegalArgumentException();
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
        if (r3 == false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void extract(java.lang.String r7, int r8, android.support.v4.graphics.PathParser.ExtractFloatResult r9) {
        /*
            r0 = 0
            r9.mEndWithNegOrDot = r0
            r1 = r8
            r2 = 0
            r3 = 0
            r4 = 0
        L7:
            int r5 = r7.length()
            if (r1 >= r5) goto L2d
            char r5 = r7.charAt(r1)
            r6 = 1
            switch(r5) {
                case 32: goto L25;
                case 44: goto L25;
                case 45: goto L20;
                case 46: goto L19;
                case 69: goto L17;
                case 101: goto L17;
                default: goto L15;
            }
        L15:
            r3 = 0
            goto L27
        L17:
            r3 = 1
            goto L27
        L19:
            if (r2 != 0) goto L1d
            r2 = 1
            goto L15
        L1d:
            r9.mEndWithNegOrDot = r6
            goto L25
        L20:
            if (r1 == r8) goto L15
            if (r3 != 0) goto L15
            goto L1d
        L25:
            r3 = 0
            r4 = 1
        L27:
            if (r4 == 0) goto L2a
            goto L2d
        L2a:
            int r1 = r1 + 1
            goto L7
        L2d:
            r9.mEndPosition = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.graphics.PathParser.extract(java.lang.String, int, android.support.v4.graphics.PathParser$ExtractFloatResult):void");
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
                i = extractFloatResult.mEndWithNegOrDot ? i3 : i3 + 1;
            }
            return copyOfRange(fArr, 0, i2);
        } catch (NumberFormatException e) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e);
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

    public static void updateNodes(PathDataNode[] pathDataNodeArr, PathDataNode[] pathDataNodeArr2) {
        for (int i = 0; i < pathDataNodeArr2.length; i++) {
            pathDataNodeArr[i].mType = pathDataNodeArr2[i].mType;
            for (int i2 = 0; i2 < pathDataNodeArr2[i].mParams.length; i2++) {
                pathDataNodeArr[i].mParams[i2] = pathDataNodeArr2[i].mParams[i2];
            }
        }
    }
}
