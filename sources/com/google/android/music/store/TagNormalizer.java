package com.google.android.music.store;

import java.io.CharArrayReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Locale;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes2.dex */
public class TagNormalizer {
    private final Lock mLock;
    private StringBuilder mResult;
    private int yychar;
    private int yycolumn;
    private int yyline;
    private boolean zzAtBOL;
    private boolean zzAtEOF;
    private char[] zzBuffer;
    private int zzCurrentPos;
    private boolean zzEOFDone;
    private int zzEndRead;
    private int zzFinalHighSurrogate;
    private int zzLexicalState;
    private int zzMarkedPos;
    private Reader zzReader;
    private int zzStartRead;
    private int zzState;
    private static final int[] ZZ_LEXSTATE = {0, 1};
    private static final char[] ZZ_CMAP = zzUnpackCMap("\t\u0000\u0001\u0002\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0012\u0000\u0001\u0016\u0001\u001b\u0001\u0006\u0001\u0018\u0002\u0006\u0001\u0013\u0005\u0006\u0001\u0015\u0001\u0006\u0001\u0004\u0001\u0006\n\u0019\u0002\u0001\u0005\u0006\u001a\u0003\u0006\u0006\u0001\n\u0002\u0003\u0001\u000f\u0001\t\u0002\u0003\u0001\b\u0001\u0011\u0001\u0003\u0001\u001c\u0001\f\u0001\u0010\u0001\u000b\u0001\u0012\u0001\u001a\u0001\u0003\u0001\u0010\u0001\r\u0001\u0007\u0001\u000e\u0003\u0003\u0001\u0014\u0001\u0003\u0004\u0006\u0006\u0000\u0001\u0017$\u0000\u0001\u0003\n\u0000\u0001\u0003\u0004\u0000\u0001\u0003\u0005\u0000\u0017\u0003\u0001\u0000\u001f\u0003\u0001\u0000Ǌ\u0003\u0004\u0000\f\u0003\u000e\u0000\u0005\u0003\u0007\u0000\u0001\u0003\u0001\u0000\u0001\u0003\u0081\u0000\u0005\u0003\u0001\u0000\u0002\u0003\u0002\u0000\u0004\u0003\u0001\u0000\u0001\u0003\u0006\u0000\u0001\u0003\u0001\u0000\u0003\u0003\u0001\u0000\u0001\u0003\u0001\u0000\u0014\u0003\u0001\u0000S\u0003\u0001\u0000\u008b\u0003\b\u0000¦\u0003\u0001\u0000&\u0003\u0002\u0000\u0001\u0003\u0007\u0000'\u0003H\u0000\u001b\u0003\u0005\u0000\u0003\u0003-\u0000+\u0003\u0015\u0000\n\u0005\u0004\u0000\u0002\u0003\u0001\u0000c\u0003\u0001\u0000\u0001\u0003\u000f\u0000\u0002\u0003\u0007\u0000\u0002\u0003\n\u0005\u0003\u0003\u0002\u0000\u0001\u0003\u0010\u0000\u0001\u0003\u0001\u0000\u001e\u0003\u001d\u0000Y\u0003\u000b\u0000\u0001\u0003\u000e\u0000\n\u0005!\u0003\t\u0000\u0002\u0003\u0004\u0000\u0001\u0003\u0005\u0000\u0016\u0003\u0004\u0000\u0001\u0003\t\u0000\u0001\u0003\u0003\u0000\u0001\u0003\u0017\u0000\u0019\u0003G\u0000\u0015\u0003\u0001\u0000\b\u0003F\u00006\u0003\u0003\u0000\u0001\u0003\u0012\u0000\u0001\u0003\u0007\u0000\n\u0003\u0004\u0000\n\u0005\u0001\u0000\u0010\u0003\u0004\u0000\b\u0003\u0002\u0000\u0002\u0003\u0002\u0000\u0016\u0003\u0001\u0000\u0007\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0004\u0003\u0003\u0000\u0001\u0003\u0010\u0000\u0001\u0003\r\u0000\u0002\u0003\u0001\u0000\u0003\u0003\u0004\u0000\n\u0005\u0002\u0003\u0013\u0000\u0006\u0003\u0004\u0000\u0002\u0003\u0002\u0000\u0016\u0003\u0001\u0000\u0007\u0003\u0001\u0000\u0002\u0003\u0001\u0000\u0002\u0003\u0001\u0000\u0002\u0003\u001f\u0000\u0004\u0003\u0001\u0000\u0001\u0003\u0007\u0000\n\u0005\u0002\u0000\u0003\u0003\u0010\u0000\t\u0003\u0001\u0000\u0003\u0003\u0001\u0000\u0016\u0003\u0001\u0000\u0007\u0003\u0001\u0000\u0002\u0003\u0001\u0000\u0005\u0003\u0003\u0000\u0001\u0003\u0012\u0000\u0001\u0003\u000f\u0000\u0002\u0003\u0004\u0000\n\u0005\t\u0000\u0001\u0003\u000b\u0000\b\u0003\u0002\u0000\u0002\u0003\u0002\u0000\u0016\u0003\u0001\u0000\u0007\u0003\u0001\u0000\u0002\u0003\u0001\u0000\u0005\u0003\u0003\u0000\u0001\u0003\u001e\u0000\u0002\u0003\u0001\u0000\u0003\u0003\u0004\u0000\n\u0005\u0001\u0000\u0001\u0003\u0011\u0000\u0001\u0003\u0001\u0000\u0006\u0003\u0003\u0000\u0003\u0003\u0001\u0000\u0004\u0003\u0003\u0000\u0002\u0003\u0001\u0000\u0001\u0003\u0001\u0000\u0002\u0003\u0003\u0000\u0002\u0003\u0003\u0000\u0003\u0003\u0003\u0000\f\u0003\u0016\u0000\u0001\u0003\u0015\u0000\n\u0005\u0015\u0000\b\u0003\u0001\u0000\u0003\u0003\u0001\u0000\u0017\u0003\u0001\u0000\u0010\u0003\u0003\u0000\u0001\u0003\u001a\u0000\u0003\u0003\u0005\u0000\u0002\u0003\u0004\u0000\n\u0005\u0010\u0000\u0001\u0003\u0004\u0000\b\u0003\u0001\u0000\u0003\u0003\u0001\u0000\u0017\u0003\u0001\u0000\n\u0003\u0001\u0000\u0005\u0003\u0003\u0000\u0001\u0003 \u0000\u0001\u0003\u0001\u0000\u0002\u0003\u0004\u0000\n\u0005\u0001\u0000\u0002\u0003\u0012\u0000\b\u0003\u0001\u0000\u0003\u0003\u0001\u0000)\u0003\u0002\u0000\u0001\u0003\u0010\u0000\u0001\u0003\u0005\u0000\u0003\u0003\b\u0000\u0003\u0003\u0004\u0000\n\u0005\n\u0000\u0006\u0003\u0005\u0000\u0012\u0003\u0003\u0000\u0018\u0003\u0001\u0000\t\u0003\u0001\u0000\u0001\u0003\u0002\u0000\u0007\u0003\u001f\u0000\n\u0005\u0011\u00000\u0003\u0001\u0000\u0002\u0003\f\u0000\u0007\u0003\t\u0000\n\u0005'\u0000\u0002\u0003\u0001\u0000\u0001\u0003\u0002\u0000\u0002\u0003\u0001\u0000\u0001\u0003\u0002\u0000\u0001\u0003\u0006\u0000\u0004\u0003\u0001\u0000\u0007\u0003\u0001\u0000\u0003\u0003\u0001\u0000\u0001\u0003\u0001\u0000\u0001\u0003\u0002\u0000\u0002\u0003\u0001\u0000\u0004\u0003\u0001\u0000\u0002\u0003\t\u0000\u0001\u0003\u0002\u0000\u0005\u0003\u0001\u0000\u0001\u0003\t\u0000\n\u0005\u0002\u0000\u0004\u0003 \u0000\u0001\u0003\u001f\u0000\n\u0005\u0016\u0000\b\u0003\u0001\u0000$\u0003\u001b\u0000\u0005\u0003s\u0000+\u0003\u0014\u0000\u0001\u0003\n\u0005\u0006\u0000\u0006\u0003\u0004\u0000\u0004\u0003\u0003\u0000\u0001\u0003\u0003\u0000\u0002\u0003\u0007\u0000\u0003\u0003\u0004\u0000\r\u0003\f\u0000\u0001\u0003\u0001\u0000\n\u0005\u0006\u0000&\u0003\u0001\u0000\u0001\u0003\u0005\u0000\u0001\u0003\u0002\u0000+\u0003\u0001\u0000ō\u0003\u0001\u0000\u0004\u0003\u0002\u0000\u0007\u0003\u0001\u0000\u0001\u0003\u0001\u0000\u0004\u0003\u0002\u0000)\u0003\u0001\u0000\u0004\u0003\u0002\u0000!\u0003\u0001\u0000\u0004\u0003\u0002\u0000\u0007\u0003\u0001\u0000\u0001\u0003\u0001\u0000\u0004\u0003\u0002\u0000\u000f\u0003\u0001\u00009\u0003\u0001\u0000\u0004\u0003\u0002\u0000C\u0003%\u0000\u0010\u0003\u0010\u0000V\u0003\u0002\u0000\u0006\u0003\u0003\u0000ɬ\u0003\u0002\u0000\u0011\u0003\u0001\u0000\u001a\u0003\u0005\u0000K\u0003\u0006\u0000\b\u0003\u0007\u0000\r\u0003\u0001\u0000\u0004\u0003\u000e\u0000\u0012\u0003\u000e\u0000\u0012\u0003\u000e\u0000\r\u0003\u0001\u0000\u0003\u0003\u000f\u00004\u0003#\u0000\u0001\u0003\u0004\u0000\u0001\u0003\u0003\u0000\n\u0005&\u0000\n\u0005\u0006\u0000X\u0003\b\u0000\u0005\u0003\u0002\u0000\"\u0003\u0001\u0000\u0001\u0003\u0005\u0000F\u0003\n\u0000\u001f\u0003'\u0000\n\u0005\u001e\u0003\u0002\u0000\u0005\u0003\u000b\u0000,\u0003\u0004\u0000\u001a\u0003\u0006\u0000\n\u0005&\u0000\u0017\u0003\t\u00005\u0003+\u0000\n\u0005\u0006\u0000\n\u0005\r\u0000\u0001\u0003]\u0000/\u0003\u0011\u0000\u0007\u0003\u0004\u0000\n\u0005)\u0000\u001e\u0003\r\u0000\u0002\u0003\n\u0005,\u0003\u001a\u0000$\u0003\u001c\u0000\n\u0005\u0003\u0000\u0003\u0003\n\u0005$\u0003\u0002\u0000\t\u0003`\u0000\u0004\u0003\u0001\u0000\u0004\u0003\u0003\u0000\u0002\u0003\t\u0000À\u0003@\u0000Ė\u0003\u0002\u0000\u0006\u0003\u0002\u0000&\u0003\u0002\u0000\u0006\u0003\u0002\u0000\b\u0003\u0001\u0000\u0001\u0003\u0001\u0000\u0001\u0003\u0001\u0000\u0001\u0003\u0001\u0000\u001f\u0003\u0002\u00005\u0003\u0001\u0000\u0007\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0003\u0003\u0001\u0000\u0007\u0003\u0003\u0000\u0004\u0003\u0002\u0000\u0006\u0003\u0004\u0000\r\u0003\u0005\u0000\u0003\u0003\u0001\u0000\u0007\u0003+\u0000\u0001\u0017\u0001\u0017G\u0000\u0001\u0003\r\u0000\u0001\u0003\u0010\u0000\r\u0003e\u0000\u0001\u0003\u0004\u0000\u0001\u0003\u0002\u0000\n\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0005\u0003\u0006\u0000\u0001\u0003\u0001\u0000\u0001\u0003\u0001\u0000\u0001\u0003\u0001\u0000\u0004\u0003\u0001\u0000\u000b\u0003\u0002\u0000\u0004\u0003\u0005\u0000\u0005\u0003\u0004\u0000\u0001\u00034\u0000\u0002\u0003\u0a7b\u0000/\u0003\u0001\u0000/\u0003\u0001\u0000\u0085\u0003\u0006\u0000\u0004\u0003\u0003\u0000\u0002\u0003\f\u0000&\u0003\u0001\u0000\u0001\u0003\u0005\u0000\u0001\u0003\u0002\u00008\u0003\u0007\u0000\u0001\u0003\u0010\u0000\u0017\u0003\t\u0000\u0007\u0003\u0001\u0000\u0007\u0003\u0001\u0000\u0007\u0003\u0001\u0000\u0007\u0003\u0001\u0000\u0007\u0003\u0001\u0000\u0007\u0003\u0001\u0000\u0007\u0003\u0001\u0000\u0007\u0003P\u0000\u0001\u0003Ǖ\u0000\u0002\u0003*\u0000\u0005\u0003\u0005\u0000\u0002\u0003\u0004\u0000V\u0003\u0006\u0000\u0003\u0003\u0001\u0000Z\u0003\u0001\u0000\u0004\u0003\u0005\u0000)\u0003\u0003\u0000^\u0003\u0011\u0000\u001b\u00035\u0000\u0010\u0003Ȁ\u0000ᦶ\u0003J\u0000凖\u0003*\u0000ҍ\u0003C\u0000.\u0003\u0002\u0000č\u0003\u0003\u0000\u0010\u0003\n\u0005\u0002\u0003\u0014\u0000/\u0003\u0010\u0000\u001f\u0003\u0002\u0000F\u00031\u0000\t\u0003\u0002\u0000g\u0003\u0002\u0000$\u0003\u0001\u0000\b\u0003?\u0000\u000b\u0003\u0001\u0000\u0003\u0003\u0001\u0000\u0004\u0003\u0001\u0000\u0017\u0003\u001d\u00004\u0003\u000e\u00002\u0003\u001c\u0000\n\u0005\u0018\u0000\u0006\u0003\u0003\u0000\u0001\u0003\u0001\u0000\u0001\u0003\u0002\u0000\n\u0005\u001c\u0003\n\u0000\u0017\u0003\u0019\u0000\u001d\u0003\u0007\u0000/\u0003\u001c\u0000\u0001\u0003\n\u0005\u0006\u0000\u0005\u0003\u0001\u0000\n\u0003\n\u0005\u0005\u0003\u0001\u0000)\u0003\u0017\u0000\u0003\u0003\u0001\u0000\b\u0003\u0004\u0000\n\u0005\u0006\u0000\u0017\u0003\u0003\u0000\u0001\u0003\u0003\u00002\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0002\u0003\u0002\u0000\u0005\u0003\u0002\u0000\u0001\u0003\u0001\u0000\u0001\u0003\u0018\u0000\u0003\u0003\u0002\u0000\u000b\u0003\u0007\u0000\u0003\u0003\f\u0000\u0006\u0003\u0002\u0000\u0006\u0003\u0002\u0000\u0006\u0003\t\u0000\u0007\u0003\u0001\u0000\u0007\u0003\u0001\u0000+\u0003\u0001\u0000\n\u0003\n\u0000s\u0003\r\u0000\n\u0005\u0006\u0000⮤\u0003\f\u0000\u0017\u0003\u0004\u00001\u0003℄\u0000Ů\u0003\u0002\u0000j\u0003&\u0000\u0007\u0003\f\u0000\u0005\u0003\u0005\u0000\u0001\u0003\u0001\u0000\n\u0003\u0001\u0000\r\u0003\u0001\u0000\u0005\u0003\u0001\u0000\u0001\u0003\u0001\u0000\u0002\u0003\u0001\u0000\u0002\u0003\u0001\u0000l\u0003!\u0000ū\u0003\u0012\u0000@\u0003\u0002\u00006\u0003(\u0000\f\u0003t\u0000\u0005\u0003\u0001\u0000\u0087\u0003\u0013\u0000\n\u0005\u0007\u0000\u001a\u0003\u0006\u0000\u001a\u0003\u000b\u0000Y\u0003\u0003\u0000\u0006\u0003\u0002\u0000\u0006\u0003\u0002\u0000\u0006\u0003\u0002\u0000\u0003\u0003#\u0000\f\u0003\u0001\u0000\u001a\u0003\u0001\u0000\u0013\u0003\u0001\u0000\u0002\u0003\u0001\u0000\u000f\u0003\u0002\u0000\u000e\u0003\"\u0000{\u0003ƅ\u0000\u001d\u0003\u0003\u00001\u0003/\u0000 \u0003\u0010\u0000\u0011\u0003\u0001\u0000\b\u0003\u0006\u0000&\u0003\n\u0000\u001e\u0003\u0002\u0000$\u0003\u0004\u0000\b\u00030\u0000\u009e\u0003\u0002\u0000\n\u0005\u0006\u0000$\u0003\u0004\u0000$\u0003\u0004\u0000(\u0003\b\u00004\u0003\u009c\u0000ķ\u0003\t\u0000\u0016\u0003\n\u0000\b\u0003\u0098\u0000\u0006\u0003\u0002\u0000\u0001\u0003\u0001\u0000,\u0003\u0001\u0000\u0002\u0003\u0003\u0000\u0001\u0003\u0002\u0000\u0017\u0003\n\u0000\u0017\u0003\t\u0000\u001f\u0003A\u0000\u0013\u0003\u0001\u0000\u0002\u0003\n\u0000\u0016\u0003\n\u0000\u001a\u0003F\u00008\u0003\u0006\u0000\u0002\u0003@\u0000\u0001\u0003\u000f\u0000\u0004\u0003\u0001\u0000\u0003\u0003\u0001\u0000\u001b\u0003,\u0000\u001d\u0003\u0003\u0000\u001d\u0003#\u0000\b\u0003\u0001\u0000\u001c\u0003\u001b\u00006\u0003\n\u0000\u0016\u0003\n\u0000\u0013\u0003\r\u0000\u0012\u0003n\u0000I\u00037\u00003\u0003\r\u00003\u0003̐\u00005\u0003.\u0000\n\u0005\u0013\u0000-\u0003 \u0000\u0019\u0003\u0007\u0000\n\u0005\t\u0000$\u0003\u000f\u0000\n\u0005\u0010\u0000#\u0003\u0003\u0000\u0001\u0003\f\u00000\u0003\u000e\u0000\u0004\u0003\u000b\u0000\n\u0005\u0001\u0003\u0001\u0000\u0001\u0003#\u0000\u0012\u0003\u0001\u0000\u0019\u0003T\u0000\u0007\u0003\u0001\u0000\u0001\u0003\u0001\u0000\u0004\u0003\u0001\u0000\u000f\u0003\u0001\u0000\n\u0003\u0007\u0000/\u0003\u0011\u0000\n\u0005\u000b\u0000\b\u0003\u0002\u0000\u0002\u0003\u0002\u0000\u0016\u0003\u0001\u0000\u0007\u0003\u0001\u0000\u0002\u0003\u0001\u0000\u0005\u0003\u0003\u0000\u0001\u0003\u0012\u0000\u0001\u0003\f\u0000\u0005\u0003\u009e\u00005\u0003\u0012\u0000\u0004\u0003\u0005\u0000\n\u0005&\u00000\u0003\u0014\u0000\u0002\u0003\u0001\u0000\u0001\u0003\b\u0000\n\u0005¦\u0000/\u0003)\u0000\u0004\u0003$\u00000\u0003\u0014\u0000\u0001\u0003\u000b\u0000\n\u0005&\u0000+\u0003\u0015\u0000\n\u00056\u0000\u001a\u0003\u0016\u0000\n\u0005Ŧ\u0000@\u0003\n\u0005\u0015\u0000\u0001\u0003ǀ\u00009\u0003ć\u0000\t\u0003\u0001\u0000%\u0003\u0011\u0000\u0001\u0003\u000f\u0000\n\u0005\u0018\u0000\u001e\u0003Ͱ\u0000Κ\u0003æ\u0000Ä\u0003઼\u0000Я\u0003࿑\u0000ɇ\u0003↹\u0000ȹ\u0003\u0007\u0000\u001f\u0003\u0001\u0000\n\u0005f\u0000\u001e\u0003\u0012\u00000\u0003\u0010\u0000\u0004\u0003\f\u0000\n\u0005\t\u0000\u0015\u0003\u0005\u0000\u0013\u0003Ͱ\u0000E\u0003\u000b\u0000\u0001\u0003B\u0000\r\u0003@\u0000\u0001\u0003\u001f\u0000\u17ed\u0003\u0013\u0000˳\u0003┍\u0000\u0002\u0003\u0bfe\u0000k\u0003\u0005\u0000\r\u0003\u0003\u0000\t\u0003\u0007\u0000\n\u0003ᝦ\u0000U\u0003\u0001\u0000G\u0003\u0001\u0000\u0002\u0003\u0002\u0000\u0001\u0003\u0002\u0000\u0002\u0003\u0002\u0000\u0004\u0003\u0001\u0000\f\u0003\u0001\u0000\u0001\u0003\u0001\u0000\u0007\u0003\u0001\u0000A\u0003\u0001\u0000\u0004\u0003\u0002\u0000\b\u0003\u0001\u0000\u0007\u0003\u0001\u0000\u001c\u0003\u0001\u0000\u0004\u0003\u0001\u0000\u0005\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0007\u0003\u0001\u0000Ŕ\u0003\u0002\u0000\u0019\u0003\u0001\u0000\u0019\u0003\u0001\u0000\u001f\u0003\u0001\u0000\u0019\u0003\u0001\u0000\u001f\u0003\u0001\u0000\u0019\u0003\u0001\u0000\u001f\u0003\u0001\u0000\u0019\u0003\u0001\u0000\u001f\u0003\u0001\u0000\u0019\u0003\u0001\u0000\b\u0003\u0002\u00002\u0005က\u0000Å\u0003;\u0000D\u0003\f\u0000\n\u0005Ҧ\u0000\u0004\u0003\u0001\u0000\u001b\u0003\u0001\u0000\u0002\u0003\u0001\u0000\u0001\u0003\u0002\u0000\u0001\u0003\u0001\u0000\n\u0003\u0001\u0000\u0004\u0003\u0001\u0000\u0001\u0003\u0001\u0000\u0001\u0003\u0006\u0000\u0001\u0003\u0004\u0000\u0001\u0003\u0001\u0000\u0001\u0003\u0001\u0000\u0001\u0003\u0001\u0000\u0003\u0003\u0001\u0000\u0002\u0003\u0001\u0000\u0001\u0003\u0002\u0000\u0001\u0003\u0001\u0000\u0001\u0003\u0001\u0000\u0001\u0003\u0001\u0000\u0001\u0003\u0001\u0000\u0001\u0003\u0001\u0000\u0002\u0003\u0001\u0000\u0001\u0003\u0002\u0000\u0004\u0003\u0001\u0000\u0007\u0003\u0001\u0000\u0004\u0003\u0001\u0000\u0004\u0003\u0001\u0000\u0001\u0003\u0001\u0000\n\u0003\u0001\u0000\u0011\u0003\u0005\u0000\u0003\u0003\u0001\u0000\u0005\u0003\u0001\u0000\u0011\u0003ᅄ\u0000ꛗ\u0003)\u0000ဵ\u0003\u000b\u0000Þ\u0003\u0002\u0000ᚂ\u0003⥞\u0000Ȟ\u0003\uffff\u0000\uffff\u0000\uffff\u0000\uffff\u0000\uffff\u0000\uffff\u0000\uffff\u0000\uffff\u0000\uffff\u0000\uffff\u0000\uffff\u0000\uffff\u0000\uffff\u0000\uffff\u0000װ\u0000");
    private static final int[] ZZ_ACTION = zzUnpackAction();
    private static final int[] ZZ_ROWMAP = zzUnpackRowMap();
    private static final int[] ZZ_TRANS = zzUnpackTrans();
    private static final String[] ZZ_ERROR_MSG = {"Unknown internal scanner error", "Error: could not match input", "Error: pushback value was too large"};
    private static final int[] ZZ_ATTRIBUTE = zzUnpackAttribute();
    private static char[] TO_LOWER_LATIN = {0, ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '!', '\"', '#', '$', '%', '&', '\'', '(', ')', '*', '+', ',', '-', '.', '/', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', ':', ';', '<', '=', '>', '?', '@', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '[', '/', ']', '^', '_', '\'', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '{', '|', '}', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'c', 'e', 'e', 'e', 'e', 'i', 'i', 'i', 'i', 'd', 'n', 'o', 'o', 'o', 'o', 'o', ' ', 'o', 'u', 'u', 'u', 'u', 'y', 't', 's', 'a', 'a', 'a', 'a', 'a', 'a', 'a', 'c', 'e', 'e', 'e', 'e', 'i', 'i', 'i', 'i', 'd', 'n', 'o', 'o', 'o', 'o', 'o', ' ', 'o', 'u', 'u', 'u', 'u', 'y', 't', 'y'};
    private static final TagNormalizer INSTANCE = new TagNormalizer();

    private static int[] zzUnpackAction() {
        int[] iArr = new int[85];
        zzUnpackAction("\u0002\u0000\u0002\u0001\u0002\u0002\u0001\u0003\u0001\u0001\u0001\u0004\u0001\u0002\u0001\u0001\u0007\u0002\u0001\u0003\u0001\u0001\u0001\u0002\u0007\u0000\u0001\u0005\u000b\u0000\u0002\u0002\u0004\u0006\u0004\u0002\u0001\u0000\u0001\u0003\u0001\u0000\u0001\u0007\u0002\u0000\u0002\b\u0003\u0000\u0001\t\u0001\u0002\u0004\u0000\u0001\u0003\u0006\u0000\u0001\n\u0001\u0007\u0001\u0000\u0003\b\u0002\u0000\u0001\u000b\u0001\u0000\u0001\n", 0, iArr);
        return iArr;
    }

    private static int zzUnpackAction(String packed, int offset, int[] result) {
        int i;
        int length = packed.length();
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            int charAt = packed.charAt(i2);
            int i4 = i3 + 1;
            char charAt2 = packed.charAt(i3);
            while (true) {
                i = offset + 1;
                result[offset] = charAt2;
                charAt--;
                if (charAt <= 0) {
                    break;
                }
                offset = i;
            }
            i2 = i4;
            offset = i;
        }
        return offset;
    }

    private static int[] zzUnpackRowMap() {
        int[] iArr = new int[85];
        zzUnpackRowMap("\u0000\u0000\u0000\u001d\u0000:\u0000W\u0000t\u0000\u0091\u0000W\u0000®\u0000Ë\u0000è\u0000ą\u0000Ģ\u0000Ŀ\u0000Ŝ\u0000Ź\u0000Ɩ\u0000Ƴ\u0000ǐ\u0000ą\u0000ǭ\u0000Ȋ\u0000ȧ\u0000Ʉ\u0000ɡ\u0000ɾ\u0000ʛ\u0000ʸ\u0000˕\u0000˲\u0000̏\u0000̬\u0000͉\u0000ͦ\u0000\u0383\u0000Π\u0000ν\u0000Ϛ\u0000Ϸ\u0000Д\u0000б\u0000ю\u0000ѫ\u0000:\u0000б\u0000ʛ\u0000ʸ\u0000҈\u0000ҥ\u0000ӂ\u0000ӟ\u0000Ӽ\u0000:\u0000ԙ\u0000Զ\u0000Փ\u0000հ\u0000֍\u0000֪\u0000ׇ\u0000פ\u0000\u0601\u0000˕\u0000؞\u0000ػ\u0000٘\u0000ٵ\u0000ڒ\u0000б\u0000گ\u0000ی\u0000۩\u0000܆\u0000ܣ\u0000݀\u0000ݝ\u0000ɾ\u0000ݺ\u0000:\u0000ޗ\u0000ݺ\u0000\u07b4\u0000ޗ\u0000\u0091\u0000ߑ\u0000б", 0, iArr);
        return iArr;
    }

    private static int zzUnpackRowMap(String packed, int offset, int[] result) {
        int length = packed.length();
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            result[offset] = (packed.charAt(i) << 16) | packed.charAt(i2);
            offset++;
            i = i2 + 1;
        }
        return offset;
    }

    private static int[] zzUnpackTrans() {
        int[] iArr = new int[2030];
        zzUnpackTrans("\u0001\u0003\u0002\u0004\u0001\u0005\u0001\u0004\u0001\u0006\u0001\u0004\f\u0005\u0001\u0007\u0001\u0005\u0002\u0004\u0001\u0000\u0001\b\u0001\t\u0001\n\u0001\u0004\u0001\u0005\u0001\u0003\u0002\u000b\u0001\f\u0001\u000b\u0001\u0006\u0001\u000b\u0001\r\u0001\f\u0001\u000e\u0001\u000f\u0001\f\u0001\u0010\u0001\f\u0001\u0011\u0001\u0012\u0003\f\u0001\u0013\u0001\f\u0002\u000b\u0001\u0000\u0001\u0014\u0001\t\u0001\u0015\u0001\u000b\u0001\f&\u0000\u0001\u0016\u0001\u0017\u0003\u0000\u0001\u0017\u0005\u0000\u0001\u0018\u000b\u0000\u0001\u0006\u0001\u0019\u0001\u0006\u0001\u001a\f\u0006\u0001\u0000\u0001\u0006\u0001\u001b\u0002\u0000\u0001\u001a\u0002\u0006\u0001\u001a\u0001\u0006\u0003\u0000\u0001\u0006\u0001\u0000\u0001\u0006\u0001\u001a\f\u0006\u0001\u0000\u0001\u0006\u0001\u001b\u0002\u0000\u0001\u001a\u0002\u0006\u0001\u001a\u0001\u0006\u0002\u0000\u0001\u001c\u0006\u0000\u0001\u0016\u0001\u0017\u0003\u0000\u0001\u0017\u0005\u0000\u0001\u0018\u0001\u0000\u0001\u001c\u0002\u0000\u0001\u001d\u0006\u0000\u0001\u0006\u0001\u0000\u0001\u0006\u0001\u001a\f\u0006\u0001\u0000\u0001\u0006\u0001\u001b\u0002\u0000\u0001\u001a\u0001\t\u0001\u0006\u0001\u001a\u0001\u0006\u0003\u0000\u0001\u0006\u0001\u0019\u0001\u0006\u0001\u001a\f\u0006\u0001\u0000\u0001\u0006\u0001\u001b\u0002\u0000\u0001\u001a\u0002\u0006\u0001\u001e\u0001\u0006\u0001\u0000\u0002\u001f\u0001 \u0001\u001f\u0001\u0000\u0001\u001f\u0001!\u0001 \u0001\"\u0001#\u0001 \u0001$\u0001 \u0001%\u0001&\u0003 \u0001\u001f\u0001'\u0002\u001f\u0001\u0000\u0001\u001f\u0001\u0000\u0001 \u0001\u001f\u0001 \u0003\u0000\u0001\u0006\u0001(\u0001\u0006\u0001\u001a\f\u0006\u0001\u0000\u0001\u0006\u0001\u001b\u0002\u0000\u0001\u001a\u0002\u0006\u0001\u001a\u0001\u0006\u0003\u0000\u0001\u0006\u0001(\u0001\u0006\u0001\u001a\u0001\u0006\u0001)\n\u0006\u0001\u0000\u0001\u0006\u0001\u001b\u0002\u0000\u0001\u001a\u0002\u0006\u0001\u001a\u0001\u0006\u0003\u0000\u0001\u0006\u0001(\u0001\u0006\u0001\u001a\u0005\u0006\u0001*\u0006\u0006\u0001\u0000\u0001\u0006\u0001\u001b\u0002\u0000\u0001\u001a\u0002\u0006\u0001\u001a\u0001\u0006\u0001\u0000\u0002+\u0001\u0006\u0001,\u0001\u0006\u0001-\u0004\u0006\u0001*\u0007\u0006\u0001+\u0001\u0006\u0001.\u0001+\u0001\u0000\u0001-\u0002\u0006\u0001-\u0001\u0006\u0001\u0000\u0002+\u0001\u0006\u0001,\u0001\u0006\u0001-\u0002\u0006\u0002/\u0006\u0006\u0001*\u0001/\u0001+\u0001\u0006\u0001.\u0001+\u0001\u0000\u0001-\u0002\u0006\u0001-\u0001\u0006\u0003\u0000\u0001\u0006\u0001(\u0001\u0006\u0001\u001a\u0004\u0006\u00010\u0007\u0006\u0001\u0000\u0001\u0006\u0001\u001b\u0002\u0000\u0001\u001a\u0002\u0006\u0001\u001a\u0001\u0006\u0003\u0000\u0001\u0006\u0001(\u0001\u0006\u0001\u001a\u0002\u0006\u00011\u00012\u0006\u0006\u0001)\u0001\u0006\u0001\u0000\u0001\u0006\u0001\u001b\u0002\u0000\u0001\u001a\u0002\u0006\u0001\u001a\u0001\u0006\u0001\u0000\u0001\u001f\u00013\u0001 \u0001\u001f\u0001\u0000\u0001\u001f\u0001!\u0001 \u0001\"\u0001#\u0001 \u0001$\u0001 \u0001%\u0001&\u0003 \u0001\u001f\u0001'\u0001\u001f\u00013\u0001\u0000\u0001\u001f\u0001\u001d\u0001 \u0001\u001f\u0001 \u0003\u0000\u0001\u0006\u0001(\u0001\u0006\u0001\u001a\f\u0006\u0001\u0000\u0001\u0006\u0001\u001b\u0002\u0000\u0001\u001a\u0002\u0006\u0001\u001e\u0001\u0006\u0001\u0000\u00024\u0001\u0000\u00014\u0001\u0000\u00014\u0001\u0018\u000b\u0000\u00014\u0001\u0000\u00024\u0001\u0000\u00014\u0002\u0000\u00014\f\u0000\u00015\u0012\u0000\u00024\u0001\u0000\u00014\u0001\u0000\u00014\f\u0000\u00014\u0001\u0000\u00024\u0001\u0000\u00014\u0002\u0000\u00014\u0004\u0000\u00016\u0003\u0000\f6\u0001\u0000\u00016\u0005\u0000\u00016\u0001\u0000\u00016\u0003\u0000\u0001\u0006\u0001\u0000\u0001\u0006\u0001\u001a\f\u0006\u0001\u0000\u0001\u0006\u0003\u0000\u0001\u001a\u0002\u0006\u0001\u001a\u0001\u0006\u0007\u0000\u00017\u0001\u0000\u00018\u00019\u0001\u0000\u0001:\u0001\u0000\u0001;\u0001<\u0006\u0000\u0001=\u001f\u0000\u0001>\u001c\u0000\u0001\u001d\u0006\u0000\u0001\u0006\u0001\u0000\u0001\u0006\u0001\u001a\u0004\u0006\u0001?\u0007\u0006\u0001\u0000\u0001\u0006\u0003\u0000\u0001\u001a\u0002\u0006\u0001\u001a\u0001\u0006\u0001\u0000\u0002\u001f\u0001 \u0001\u001f\u0001\u0000\u0001\u001f\u0001!\u0001 \u0001@\u0001A\u0001 \u0001$\u0001 \u0001B\u0001&\u0003 \u0001\u001f\u0001 \u0002\u001f\u0001\u0000\u0001\u001f\u0001\u0000\u0001 \u0001\u001f\u0001 \u0004\u0000\u0001(\u001c\u0000\u0001(\u0003\u0000\u0001C\u0015\u0000\u00024\u0001\u0000\u0001D\u0001\u0000\u00014\u0001\u0018\u0004\u0000\u0001E\u0006\u0000\u00014\u0001\u0000\u00024\u0001\u0000\u00014\u0002\u0000\u00014\u0002\u0000\u0002+\u0001\u0000\u0001,\u0001\u0000\u0001+\u0004\u0000\u0001F\u0007\u0000\u0001+\u0001\u0000\u0002+\u0001\u0000\u0001+\u0002\u0000\u0001+\u0002\u0000\u0002+\u0001\u0000\u0001,\u0001\u0000\u0001+\u0002\u0000\u0002G\u0006\u0000\u0001E\u0001G\u0001+\u0001\u0000\u0002+\u0001\u0000\u0001+\u0002\u0000\u0001+\u0005\u0000\u0001(\u0006\u0000\u0001H\u0015\u0000\u0001(\u0004\u0000\u0001I\u0001J\u0006\u0000\u0001C\f\u0000\u00024\u0001\u0000\u0001D\u0001\u0000\u00014\f\u0000\u00014\u0001\u0000\u00024\u0001\u0000\u00014\u0002\u0000\u00014\u0004\u0000\u0001K\u0003\u0000\fK\u0001\u0000\u0001K\u0005\u0000\u0001K\u0001\u0000\u0001K\u0003\u0000\u0001\u0006\u0001\u0000\u0001\u0006\u0001\u001a\u0002\u0006\u0001*\t\u0006\u0001\u0000\u0001\u0006\u0001\u001b\u0002\u0000\u0001\u001a\u0002\u0006\u0001\u001a\u0001\u0006\u0001\u0000\u0002+\u0001\u0006\u0001+\u0001\u0006\u0001-\f\u0006\u0001+\u0001\u0006\u0001.\u0001+\u0001\u0000\u0001-\u0002\u0006\u0001-\u0001\u0006\u0001\u0000\u0002+\u0001\u0006\u0001+\u0001\u0006\u0001-\u0006\u0006\u0001*\u0005\u0006\u0001+\u0001\u0006\u0001.\u0001+\u0001\u0000\u0001-\u0002\u0006\u0001-\u0001\u0006\u0001\u0000\u0002+\u0001\u0006\u0001+\u0001\u0006\u0001-\u0002\u0006\u0001*\t\u0006\u0001+\u0001\u0006\u0001.\u0001+\u0001\u0000\u0001-\u0002\u0006\u0001-\u0001\u0006\u0003\u0000\u0001\u0006\u0001\u0000\u0001\u0006\u0001\u001a\u0004\u0006\u0001*\u0001\u0006\u0001*\u0002\u0006\u0001*\u0002\u0006\u0001\u0000\u0001\u0006\u0001\u001b\u0002\u0000\u0001\u001a\u0002\u0006\u0001\u001a\u0001\u0006\u0003\u0000\u0001\u0006\u0001\u0000\u0001\u0006\u0001\u001a\u0006\u0006\u0001*\u0005\u0006\u0001\u0000\u0001\u0006\u0001\u001b\u0002\u0000\u0001\u001a\u0002\u0006\u0001\u001a\u0001\u0006\u0001\u0000\u0002\u001f\u0001 \u0001\u001f\u0001\u0000\u0001\u001f\u0001!\u0001 \u0001@\u0001A\u0001 \u0001$\u0001 \u0001B\u0001&\u0003 \u0001\u001f\u0001 \u0002\u001f\u0001\u0000\u0001\u001f\u0001>\u0001 \u0001\u001f\u0001 \u000f\u0000\u0001\u0018\u0011\u0000\u0001L \u0000\u0001M \u0000\u0001N\u001b\u0000\u0001N\u001a\u0000\u0002O\u0006\u0000\u0001N\u0001O\u0015\u0000\u0001P\u001a\u0000\u0001Q\u0001R\u0006\u0000\u0001M\u0012\u0000\u00017\u0001\u0000\u00018\u00019\u0001\u0000\u0001:\u0001\u0000\u0001;\u0001<\u0010\u0000\u0001\u0006\u0001\u0000\u0001\u0006\u0001\u001a\f\u0006\u0001\u0000\u0001\u0006\u0001\u001b\u0002\u0000\u0001\u001a\u0002\u0006\u0001\u001a\u0001S\u0004\u0000\u0001(\u0007\u0000\u0001E\u0011\u0000\u0002+\u0001\u0000\u0001,\u0001\u0000\u0001+\u0004\u0000\u0001E\u0007\u0000\u0001+\u0001\u0000\u0002+\u0001\u0000\u0001+\u0002\u0000\u0001+\u0005\u0000\u0001(\u0006\u0000\u0001T\u001a\u0000\u0001E\u0014\u0000\u0002+\u0001\u0000\u0001+\u0001\u0000\u0001+\f\u0000\u0001+\u0001\u0000\u0002+\u0001\u0000\u0001+\u0002\u0000\u0001+\u0002\u0000\u0002+\u0001\u0000\u0001+\u0001\u0000\u0001+\b\u0000\u0001\u0018\u0003\u0000\u0001+\u0001\u0000\u0002+\u0001\u0000\u0001+\u0002\u0000\u0001+\u0002\u0000\u0002+\u0001\u0000\u0001+\u0001\u0000\u0001+\u0006\u0000\u0001E\u0005\u0000\u0001+\u0001\u0000\u0002+\u0001\u0000\u0001+\u0002\u0000\u0001+\u0002\u0000\u0002+\u0001\u0000\u0001+\u0001\u0000\u0001+\u0002\u0000\u0001E\u0005\u0000\u0001\u0018\u0003\u0000\u0001+\u0001\u0000\u0002+\u0001\u0000\u0001+\u0002\u0000\u0001+\f\u0000\u0001E\u0001\u0000\u0001E\u0002\u0000\u0001E\u0019\u0000\u0001E\u0013\u0000\u0001U!\u0000\u0001N \u0000\u0001N\u001a\u0000\u0001N\u0001\u0000\u0001N\u0002\u0000\u0001N\r\u0000\u0002+\u0001\u0000\u0001+\u0001\u0000\u0001+\u0002\u0000\u0001E\t\u0000\u0001+\u0001\u0000\u0002+\u0001\u0000\u0001+\u0002\u0000\u0001+\u0001\u0000", 0, iArr);
        return iArr;
    }

    private static int zzUnpackTrans(String packed, int offset, int[] result) {
        int i;
        int length = packed.length();
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            int charAt = packed.charAt(i2);
            int i4 = i3 + 1;
            int charAt2 = packed.charAt(i3) - 1;
            while (true) {
                i = offset + 1;
                result[offset] = charAt2;
                charAt--;
                if (charAt <= 0) {
                    break;
                }
                offset = i;
            }
            i2 = i4;
            offset = i;
        }
        return offset;
    }

    private static int[] zzUnpackAttribute() {
        int[] iArr = new int[85];
        zzUnpackAttribute("\u0002\u0000\u0001\t\u0012\u0001\u0007\u0000\u0001\u0001\u000b\u0000\u0002\u0001\u0001\t\u0007\u0001\u0001\u0000\u0001\t\u0001\u0000\u0001\u0001\u0002\u0000\u0002\u0001\u0003\u0000\u0002\u0001\u0004\u0000\u0001\u0001\u0006\u0000\u0002\u0001\u0001\u0000\u0001\t\u0002\u0001\u0002\u0000\u0001\u0001\u0001\u0000\u0001\u0001", 0, iArr);
        return iArr;
    }

    private static int zzUnpackAttribute(String packed, int offset, int[] result) {
        int i;
        int length = packed.length();
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            int charAt = packed.charAt(i2);
            int i4 = i3 + 1;
            char charAt2 = packed.charAt(i3);
            while (true) {
                i = offset + 1;
                result[offset] = charAt2;
                charAt--;
                if (charAt <= 0) {
                    break;
                }
                offset = i;
            }
            i2 = i4;
            offset = i;
        }
        return offset;
    }

    private TagNormalizer() {
        this(new StringReader(""));
    }

    public static TagNormalizer getDefaultInstance() {
        return INSTANCE;
    }

    public String normalize(String source) {
        String str = "";
        if (source == null || source.length() == 0) {
            return "";
        }
        char[] charArray = source.replaceAll("\u2028", " ").toLowerCase(Locale.ENGLISH).toCharArray();
        int length = charArray.length;
        for (int i = 0; i < length; i++) {
            int i2 = charArray[i] & 65535;
            if (i2 < 256) {
                charArray[i] = TO_LOWER_LATIN[i2];
            }
        }
        this.mLock.lock();
        try {
            try {
                try {
                    yyclose();
                    this.mResult.setLength(0);
                    yyreset(new CharArrayReader(charArray));
                    while (!this.zzAtEOF) {
                        yylex();
                    }
                    int length2 = this.mResult.length();
                    if (length2 >= 2) {
                        this.mResult.setLength(length2 - 1);
                        str = this.mResult.toString();
                    }
                    if (length2 >= 100) {
                        this.mResult.setLength(0);
                        this.mResult.trimToSize();
                    }
                    return str;
                } catch (Error e) {
                    String valueOf = String.valueOf(source);
                    throw new RuntimeException(valueOf.length() != 0 ? "Cannot normalize value = ".concat(valueOf) : new String("Cannot normalize value = "));
                }
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        } finally {
            this.mLock.unlock();
        }
    }

    private void appendSortableNumberFromOffset(int offset) {
        char[] cArr = this.zzBuffer;
        int i = this.zzStartRead;
        String str = new String(cArr, i + offset, (this.zzMarkedPos - i) - offset);
        try {
            String valueOf = String.valueOf(Integer.parseInt(str));
            int length = "0000000000".length() - valueOf.length();
            if (length > 0) {
                this.mResult.append((CharSequence) "0000000000", 0, length);
            }
            this.mResult.append(valueOf);
        } catch (NumberFormatException e) {
            this.mResult.append(str);
        }
        this.mResult.append(' ');
    }

    private void appendToken() {
        StringBuilder sb = this.mResult;
        char[] cArr = this.zzBuffer;
        int i = this.zzStartRead;
        sb.append(cArr, i, this.zzMarkedPos - i);
        sb.append(' ');
    }

    private void appendLetters() {
        for (int i = this.zzStartRead; i < this.zzMarkedPos; i++) {
            if (Character.isLetter(this.zzBuffer[i])) {
                this.mResult.append(this.zzBuffer[i]);
            }
        }
        this.mResult.append(' ');
    }

    private void appendAcronym() {
        for (int i = this.zzStartRead; i < this.zzMarkedPos; i++) {
            char[] cArr = this.zzBuffer;
            if (cArr[i] != '.') {
                this.mResult.append(cArr[i]);
            }
        }
        this.mResult.append(' ');
    }

    private void appendNameArticle() {
        for (int i = this.zzStartRead; i < this.zzMarkedPos; i++) {
            char[] cArr = this.zzBuffer;
            if (cArr[i] == ',') {
                break;
            }
            this.mResult.append(cArr[i]);
        }
        this.mResult.append(' ');
    }

    public TagNormalizer(Reader in) {
        this.zzLexicalState = 0;
        this.zzBuffer = new char[16384];
        this.zzAtBOL = true;
        this.zzFinalHighSurrogate = 0;
        this.mResult = new StringBuilder();
        this.mLock = new ReentrantLock();
        this.zzReader = in;
    }

    private static char[] zzUnpackCMap(String packed) {
        int i;
        char[] cArr = new char[1114112];
        int i2 = 0;
        int i3 = 0;
        while (i2 < 2584) {
            int i4 = i2 + 1;
            int charAt = packed.charAt(i2);
            int i5 = i4 + 1;
            char charAt2 = packed.charAt(i4);
            while (true) {
                i = i3 + 1;
                cArr[i3] = charAt2;
                charAt--;
                if (charAt <= 0) {
                    break;
                }
                i3 = i;
            }
            i2 = i5;
            i3 = i;
        }
        return cArr;
    }

    private boolean zzRefill() throws IOException {
        int i = this.zzStartRead;
        if (i > 0) {
            int i2 = this.zzEndRead + this.zzFinalHighSurrogate;
            this.zzEndRead = i2;
            this.zzFinalHighSurrogate = 0;
            char[] cArr = this.zzBuffer;
            System.arraycopy(cArr, i, cArr, 0, i2 - i);
            int i3 = this.zzEndRead;
            int i4 = this.zzStartRead;
            this.zzEndRead = i3 - i4;
            this.zzCurrentPos -= i4;
            this.zzMarkedPos -= i4;
            this.zzStartRead = 0;
        }
        int i5 = this.zzCurrentPos;
        char[] cArr2 = this.zzBuffer;
        if (i5 >= cArr2.length - this.zzFinalHighSurrogate) {
            char[] cArr3 = new char[cArr2.length * 2];
            System.arraycopy(cArr2, 0, cArr3, 0, cArr2.length);
            this.zzBuffer = cArr3;
            this.zzEndRead += this.zzFinalHighSurrogate;
            this.zzFinalHighSurrogate = 0;
        }
        char[] cArr4 = this.zzBuffer;
        int length = cArr4.length;
        int i6 = this.zzEndRead;
        int i7 = length - i6;
        int read = this.zzReader.read(cArr4, i6, i7);
        if (read != 0) {
            if (read <= 0) {
                return true;
            }
            int i8 = this.zzEndRead + read;
            this.zzEndRead = i8;
            if (read == i7 && Character.isHighSurrogate(this.zzBuffer[i8 - 1])) {
                this.zzEndRead--;
                this.zzFinalHighSurrogate = 1;
            }
            return false;
        }
        throw new IOException("Reader returned 0 characters. See JFlex examples for workaround.");
    }

    private final void yyclose() throws IOException {
        this.zzAtEOF = true;
        this.zzEndRead = this.zzStartRead;
        Reader reader = this.zzReader;
        if (reader != null) {
            reader.close();
        }
    }

    private final void yyreset(Reader reader) {
        this.zzReader = reader;
        this.zzAtBOL = true;
        this.zzAtEOF = false;
        this.zzEOFDone = false;
        this.zzStartRead = 0;
        this.zzEndRead = 0;
        this.zzMarkedPos = 0;
        this.zzCurrentPos = 0;
        this.zzFinalHighSurrogate = 0;
        this.yycolumn = 0;
        this.yychar = 0;
        this.yyline = 0;
        this.zzLexicalState = 0;
        if (this.zzBuffer.length > 16384) {
            this.zzBuffer = new char[16384];
        }
    }

    private void zzScanError(int errorCode) {
        String str;
        try {
            str = ZZ_ERROR_MSG[errorCode];
        } catch (ArrayIndexOutOfBoundsException e) {
            str = ZZ_ERROR_MSG[0];
        }
        throw new Error(str);
    }

    private int yylex() throws IOException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = this.zzEndRead;
        char[] cArr = this.zzBuffer;
        char[] cArr2 = ZZ_CMAP;
        int[] iArr = ZZ_TRANS;
        int[] iArr2 = ZZ_ROWMAP;
        int[] iArr3 = ZZ_ATTRIBUTE;
        while (true) {
            int i6 = this.zzMarkedPos;
            if (i6 > this.zzStartRead) {
                char c = cArr[i6 - 1];
                if (c != 133 && c != 8232 && c != 8233) {
                    switch (c) {
                        case '\n':
                        case 11:
                        case '\f':
                            break;
                        case '\r':
                            if (i6 < i5) {
                                this.zzAtBOL = cArr[i6] != '\n';
                                break;
                            } else if (this.zzAtEOF) {
                                this.zzAtBOL = false;
                                break;
                            } else {
                                boolean zzRefill = zzRefill();
                                i6 = this.zzMarkedPos;
                                int i7 = this.zzEndRead;
                                char[] cArr3 = this.zzBuffer;
                                if (!zzRefill) {
                                    this.zzAtBOL = cArr3[i6] != '\n';
                                } else {
                                    this.zzAtBOL = false;
                                }
                                i5 = i7;
                                cArr = cArr3;
                                break;
                            }
                        default:
                            this.zzAtBOL = false;
                            break;
                    }
                }
                this.zzAtBOL = true;
            }
            this.zzStartRead = i6;
            this.zzCurrentPos = i6;
            if (this.zzAtBOL) {
                this.zzState = ZZ_LEXSTATE[this.zzLexicalState + 1];
            } else {
                this.zzState = ZZ_LEXSTATE[this.zzLexicalState];
            }
            int i8 = this.zzState;
            if ((iArr3[i8] & 1) != 1) {
                i = i6;
                i2 = -1;
            } else {
                i2 = i8;
                i = i6;
            }
            while (true) {
                if (i6 < i5) {
                    int codePointAt = Character.codePointAt(cArr, i6, i5);
                    i6 += Character.charCount(codePointAt);
                    i3 = i5;
                    i4 = codePointAt;
                } else if (this.zzAtEOF) {
                    i3 = i5;
                    i4 = -1;
                } else {
                    this.zzCurrentPos = i6;
                    this.zzMarkedPos = i;
                    boolean zzRefill2 = zzRefill();
                    int i9 = this.zzCurrentPos;
                    i = this.zzMarkedPos;
                    char[] cArr4 = this.zzBuffer;
                    i3 = this.zzEndRead;
                    if (zzRefill2) {
                        cArr = cArr4;
                        i4 = -1;
                    } else {
                        i4 = Character.codePointAt(cArr4, i9, i3);
                        i6 = i9 + Character.charCount(i4);
                        cArr = cArr4;
                    }
                }
                int i10 = iArr[iArr2[this.zzState] + cArr2[i4]];
                if (i10 != -1) {
                    this.zzState = i10;
                    int i11 = iArr3[i10];
                    if ((i11 & 1) == 1) {
                        if ((i11 & 8) == 8) {
                            i = i6;
                            i2 = i10;
                        } else {
                            i = i6;
                            i2 = i10;
                        }
                    }
                    i5 = i3;
                }
            }
            // unreachable (Phase01): this.zzMarkedPos = i;
            // if (i4 == -1 && this.zzStartRead == this.zzCurrentPos) {
                // this.zzAtEOF = true;
                // return -1;
            // }
            // if (i2 >= 0) {
                // i2 = ZZ_ACTION[i2];
            // }
            // switch (i2) {
                // case 1:
                // case 6:
                // case 12:
                // case 13:
                // case 14:
                // case 15:
                // case 16:
                // case 17:
                // case 18:
                // case 19:
                // case 20:
                // case 21:
                // case 22:
                    // break;
                // case 2:
                    // appendToken();
                    // break;
                // case 3:
                    // this.mResult.append("& ");
                    // break;
                // case 4:
                    // appendSortableNumberFromOffset(0);
                    // break;
                // case 5:
                    // appendSortableNumberFromOffset(1);
                    // break;
                // case 7:
                    // appendAcronym();
                    // break;
                // case 8:
                    // appendNameArticle();
                    // break;
                // case 9:
                    // appendSortableNumberFromOffset(2);
                    // break;
                // case 10:
                    // appendLetters();
                    // break;
                // case 11:
                    // this.mResult.append("pink ");
                    // break;
                // default:
                    // zzScanError(1);
                    // break;
            // }
            // i5 = i3;
        }
    }
}
