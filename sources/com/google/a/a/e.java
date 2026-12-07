package com.google.a.a;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import com.google.a.a.k;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public abstract class e extends d {
    private static Method e;
    private static Method f;
    private static Method g;
    private static Method h;
    private static Method i;
    private static Method j;
    private static Method k;
    private static Method l;
    private static Method m;
    private static Method n;
    private static Method o;
    private static Method p;
    private static Method q;
    private static String r;
    private static String s;
    private static String t;
    private static k v;
    private static long u = 0;
    static boolean d = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public static class a extends Exception {
        public a() {
        }

        public a(Throwable th) {
            super(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static synchronized void a(String str, Context context, i iVar) {
        synchronized (e.class) {
            if (!d) {
                try {
                    v = new k(iVar, null);
                    r = str;
                    k(context);
                    u = b().longValue();
                    d = true;
                } catch (a e2) {
                } catch (UnsupportedOperationException e3) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public e(Context context, i iVar, j jVar) {
        super(context, iVar, jVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.a.a.d
    public void b(Context context) {
        try {
            try {
                a(1, c());
            } catch (a e2) {
            }
            try {
                a(2, a());
            } catch (a e3) {
            }
            try {
                long longValue = b().longValue();
                a(25, longValue);
                if (u != 0) {
                    a(17, longValue - u);
                    a(23, u);
                }
            } catch (a e4) {
            }
            try {
                ArrayList<Long> g2 = g(context);
                a(31, g2.get(0).longValue());
                a(32, g2.get(1).longValue());
            } catch (a e5) {
            }
            try {
                a(33, d().longValue());
            } catch (a e6) {
            }
            try {
                a(27, a(context, this.c));
            } catch (a e7) {
            }
            try {
                a(29, b(context, this.c));
            } catch (a e8) {
            }
            try {
                int[] h2 = h(context);
                a(5, h2[0]);
                a(6, h2[1]);
            } catch (a e9) {
            }
            try {
                a(12, i(context));
            } catch (a e10) {
            }
            try {
                a(3, j(context));
            } catch (a e11) {
            }
            try {
                a(34, e(context));
            } catch (a e12) {
            }
            try {
                a(35, f(context).longValue());
            } catch (a e13) {
            }
        } catch (IOException e14) {
        }
    }

    @Override // com.google.a.a.d
    protected void c(Context context) {
        try {
            try {
                a(2, a());
            } catch (a e2) {
            }
            try {
                a(1, c());
            } catch (a e3) {
            }
            try {
                a(25, b().longValue());
            } catch (a e4) {
            }
            try {
                ArrayList<Long> a2 = a(this.f22a, this.b);
                a(14, a2.get(0).longValue());
                a(15, a2.get(1).longValue());
                if (a2.size() >= 3) {
                    a(16, a2.get(2).longValue());
                }
            } catch (a e5) {
            }
            try {
                a(34, e(context));
            } catch (a e6) {
            }
            try {
                a(35, f(context).longValue());
            } catch (a e7) {
            }
        } catch (IOException e8) {
        }
    }

    static String a() throws a {
        String str = r;
        if (str == null) {
            throw new a();
        }
        return str;
    }

    static Long b() throws a {
        Method method = e;
        if (method == null) {
            throw new a();
        }
        try {
            return (Long) method.invoke(null, new Object[0]);
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String d(Context context) throws a {
        Method method = j;
        if (method == null) {
            throw new a();
        }
        try {
            String str = (String) method.invoke(null, context);
            if (str == null) {
                throw new a();
            }
            return str;
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static String c() throws a {
        Method method = g;
        if (method == null) {
            throw new a();
        }
        try {
            return (String) method.invoke(null, new Object[0]);
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static ArrayList<Long> a(MotionEvent motionEvent, DisplayMetrics displayMetrics) throws a {
        Method method = i;
        if (method == null || motionEvent == null) {
            throw new a();
        }
        try {
            return (ArrayList) method.invoke(null, motionEvent, displayMetrics);
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static String e(Context context) throws a {
        Method method = n;
        if (method == null) {
            throw new a();
        }
        try {
            return (String) method.invoke(null, context);
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static Long f(Context context) throws a {
        Method method = o;
        if (method == null) {
            throw new a();
        }
        try {
            return (Long) method.invoke(null, context);
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static String a(Context context, i iVar) throws a {
        String str = s;
        if (str != null) {
            return str;
        }
        Method method = h;
        if (method == null) {
            throw new a();
        }
        try {
            ByteBuffer byteBuffer = (ByteBuffer) method.invoke(null, context);
            if (byteBuffer == null) {
                throw new a();
            }
            String a2 = iVar.a(byteBuffer.array(), true);
            s = a2;
            return a2;
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static ArrayList<Long> g(Context context) throws a {
        Method method = l;
        if (method == null) {
            throw new a();
        }
        try {
            ArrayList<Long> arrayList = (ArrayList) method.invoke(null, context);
            if (arrayList == null || arrayList.size() != 2) {
                throw new a();
            }
            return arrayList;
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static String b(Context context, i iVar) throws a {
        String str = t;
        if (str != null) {
            return str;
        }
        Method method = k;
        if (method == null) {
            throw new a();
        }
        try {
            ByteBuffer byteBuffer = (ByteBuffer) method.invoke(null, context);
            if (byteBuffer == null) {
                throw new a();
            }
            String a2 = iVar.a(byteBuffer.array(), true);
            t = a2;
            return a2;
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static Long d() throws a {
        Method method = f;
        if (method == null) {
            throw new a();
        }
        try {
            return (Long) method.invoke(null, new Object[0]);
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static int[] h(Context context) throws a {
        Method method = m;
        if (method == null) {
            throw new a();
        }
        try {
            return (int[]) method.invoke(null, context);
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static int i(Context context) throws a {
        Method method = p;
        if (method == null) {
            throw new a();
        }
        try {
            return ((Integer) method.invoke(null, context)).intValue();
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    static int j(Context context) throws a {
        Method method = q;
        if (method == null) {
            throw new a();
        }
        try {
            return ((Integer) method.invoke(null, context)).intValue();
        } catch (IllegalAccessException e2) {
            throw new a(e2);
        } catch (InvocationTargetException e3) {
            throw new a(e3);
        }
    }

    private static String b(byte[] bArr, String str) throws a {
        try {
            return new String(v.a(bArr, str), "UTF-8");
        } catch (k.a e2) {
            throw new a(e2);
        } catch (UnsupportedEncodingException e3) {
            throw new a(e3);
        }
    }

    private static void k(Context context) throws a {
        CharSequence charSequence;
        File file;
        String str = ".jar";
        try {
            byte[] a2 = v.a(com.google.a.a.m.a());
            byte[] a3 = v.a(a2, com.google.a.a.m.b());
            File cacheDir = context.getCacheDir();
            if (cacheDir == null && (cacheDir = context.getDir("dex", 0)) == null) {
                throw new a();
            }
            File createTempFile = File.createTempFile("ads", ".jar", cacheDir);
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(a3, 0, a3.length);
            fileOutputStream.close();
            try {
                DexClassLoader dexClassLoader = new DexClassLoader(createTempFile.getAbsolutePath(), cacheDir.getAbsolutePath(), null, context.getClassLoader());
                Class loadClass = dexClassLoader.loadClass(b(a2, com.google.a.a.m.k()));
                Class loadClass2 = dexClassLoader.loadClass(b(a2, com.google.a.a.m.y()));
                Class loadClass3 = dexClassLoader.loadClass(b(a2, com.google.a.a.m.s()));
                Class loadClass4 = dexClassLoader.loadClass(b(a2, com.google.a.a.m.o()));
                Class loadClass5 = dexClassLoader.loadClass(b(a2, com.google.a.a.m.A()));
                Class loadClass6 = dexClassLoader.loadClass(b(a2, com.google.a.a.m.m()));
                Class loadClass7 = dexClassLoader.loadClass(b(a2, com.google.a.a.m.w()));
                Class loadClass8 = dexClassLoader.loadClass(b(a2, com.google.a.a.m.u()));
                Class loadClass9 = dexClassLoader.loadClass(b(a2, com.google.a.a.m.i()));
                Class loadClass10 = dexClassLoader.loadClass(b(a2, com.google.a.a.m.g()));
                File file2 = cacheDir;
                try {
                    Class loadClass11 = dexClassLoader.loadClass(b(a2, com.google.a.a.m.e()));
                    try {
                        Class loadClass12 = dexClassLoader.loadClass(b(a2, com.google.a.a.m.q()));
                        try {
                            Class loadClass13 = dexClassLoader.loadClass(b(a2, com.google.a.a.m.c()));
                            file = createTempFile;
                            try {
                                e = loadClass.getMethod(b(a2, com.google.a.a.m.l()), new Class[0]);
                                f = loadClass2.getMethod(b(a2, com.google.a.a.m.z()), new Class[0]);
                                g = loadClass3.getMethod(b(a2, com.google.a.a.m.t()), new Class[0]);
                                h = loadClass4.getMethod(b(a2, com.google.a.a.m.p()), Context.class);
                                i = loadClass5.getMethod(b(a2, com.google.a.a.m.B()), MotionEvent.class, DisplayMetrics.class);
                                j = loadClass6.getMethod(b(a2, com.google.a.a.m.n()), Context.class);
                                k = loadClass7.getMethod(b(a2, com.google.a.a.m.x()), Context.class);
                                l = loadClass8.getMethod(b(a2, com.google.a.a.m.v()), Context.class);
                                m = loadClass9.getMethod(b(a2, com.google.a.a.m.j()), Context.class);
                                n = loadClass10.getMethod(b(a2, com.google.a.a.m.h()), Context.class);
                                o = loadClass11.getMethod(b(a2, com.google.a.a.m.f()), Context.class);
                                p = loadClass12.getMethod(b(a2, com.google.a.a.m.r()), Context.class);
                                q = loadClass13.getMethod(b(a2, com.google.a.a.m.d()), Context.class);
                                String name = file.getName();
                                file.delete();
                                new File(file2, name.replace(".jar", ".dex")).delete();
                            } catch (Throwable th) {
                                th = th;
                                cacheDir = file2;
                                charSequence = ".dex";
                                str = ".jar";
                                String name2 = file.getName();
                                file.delete();
                                new File(cacheDir, name2.replace(str, charSequence)).delete();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            /* JADX unused: th = th2; */
                            file = createTempFile;
                        }
                    } catch (Throwable th3) {
                        /* JADX unused: th = th3; */
                        file = createTempFile;
                        cacheDir = file2;
                        charSequence = ".dex";
                    }
                } catch (Throwable th4) {
                    /* JADX unused: th = th4; */
                    charSequence = ".dex";
                    file = createTempFile;
                    cacheDir = file2;
                }
            } catch (Throwable th5) {
                /* JADX unused: th = th5; */
                charSequence = ".dex";
                file = createTempFile;
            }
        } catch (k.a e2) {
            throw new a(e2);
        } catch (FileNotFoundException e3) {
            throw new a(e3);
        } catch (IOException e4) {
            throw new a(e4);
        } catch (ClassNotFoundException e5) {
            throw new a(e5);
        } catch (NoSuchMethodException e6) {
            throw new a(e6);
        } catch (NullPointerException e7) {
            throw new a(e7);
        }
    }
}
