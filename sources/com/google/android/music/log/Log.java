package com.google.android.music.log;

import android.os.Message;
import com.google.android.music.log.LogFile;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.LoggableHandler;
import com.google.common.base.Preconditions;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;

/* loaded from: classes.dex */
public class Log {
    private static Clock sClock;
    private static volatile LogFile sLogFile;
    private static LoggableHandler sLoggableHandler;
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.LOG_FILE);
    private static boolean sInitialized = false;
    private static Map<String, LogFile> sLogFilesMap = new HashMap();

    public static boolean isLoggable(String tag, int level) {
        return android.util.Log.isLoggable(tag, level);
    }

    public static void v(String tag, String msg) {
        android.util.Log.v(tag, msg);
        log(Level.FINEST, tag, msg);
    }

    public static void v(String tag, String msg, Throwable t) {
        android.util.Log.v(tag, msg, t);
        log(Level.FINEST, tag, msg, t);
    }

    public static void d(String tag, String msg) {
        android.util.Log.d(tag, msg);
        log(Level.FINE, tag, msg);
    }

    public static void d(String tag, String msg, Throwable t) {
        android.util.Log.d(tag, msg, t);
        log(Level.FINE, tag, msg, t);
    }

    public static void i(String tag, String msg) {
        android.util.Log.i(tag, msg);
        log(Level.INFO, tag, msg);
    }

    public static void i(String tag, String msg, Throwable t) {
        android.util.Log.i(tag, msg, t);
        log(Level.INFO, tag, msg, t);
    }

    public static void w(String tag, String msg) {
        android.util.Log.w(tag, msg);
        log(Level.WARNING, tag, msg);
    }

    public static void w(String tag, String msg, Throwable t) {
        android.util.Log.w(tag, msg, t);
        log(Level.WARNING, tag, msg, t);
    }

    public static void e(String tag, String msg) {
        android.util.Log.e(tag, msg);
        log(Level.SEVERE, tag, msg);
    }

    public static void e(String tag, String msg, Throwable t) {
        android.util.Log.e(tag, msg, t);
        log(Level.SEVERE, tag, msg, t);
    }

    public static void wtf(String tag, String msg) {
        android.util.Log.wtf(tag, msg);
        log(Level.SEVERE, tag, msg);
    }

    public static void wtf(String tag, Throwable t) {
        android.util.Log.wtf(tag, t);
        log(Level.SEVERE, tag, t);
    }

    public static void wtf(String tag, String msg, Throwable t) {
        android.util.Log.wtf(tag, msg, t);
        log(Level.SEVERE, tag, msg, t);
    }

    public static void f(String tag, String msg) {
        log(Level.INFO, tag, msg);
    }

    public static void f(String tag, String msg, Throwable t) {
        log(Level.INFO, tag, msg, t);
    }

    private static void log(Level level, String tag, Throwable t) {
        if (sLogFile != null && sLoggableHandler != null) {
            LogFile.LogData create = LogFile.LogData.create(level, String.format("%s: %s", tag, t.getMessage()), sClock.nowAsDate().getTime(), t);
            LoggableHandler loggableHandler = sLoggableHandler;
            loggableHandler.sendMessage(loggableHandler.obtainMessage(1, create));
        }
    }

    private static void log(Level level, String tag, String msg, Throwable t) {
        if (sLogFile != null && sLoggableHandler != null) {
            LogFile.LogData create = LogFile.LogData.create(level, String.format("%s: %s", tag, msg), sClock.nowAsDate().getTime(), t);
            LoggableHandler loggableHandler = sLoggableHandler;
            loggableHandler.sendMessage(loggableHandler.obtainMessage(1, create));
        }
    }

    private static void log(Level level, String tag, String msg) {
        if (sLogFile != null && sLoggableHandler != null) {
            LogFile.LogData create = LogFile.LogData.create(level, String.format("%s: %s", tag, msg), sClock.nowAsDate().getTime(), null);
            LoggableHandler loggableHandler = sLoggableHandler;
            loggableHandler.sendMessage(loggableHandler.obtainMessage(1, create));
        }
    }

    public static synchronized void configure(File dir, String fileName) {
        synchronized (Log.class) {
            Preconditions.checkState(sInitialized, "initialize must be called before configure");
            if (dir == null || fileName == null) {
                android.util.Log.w("Log", "Invalid configuration provided");
                return;
            }
            try {
                sLogFile = new LogFile("com.google.android.music", dir, fileName);
            } catch (IllegalArgumentException e) {
                android.util.Log.w("Log", "Failed to create log file.");
            }
        }
    }

    public static synchronized void configureLogFile(String name, File dir, String fileName) {
        synchronized (Log.class) {
            Preconditions.checkState(sInitialized, "initialize must be called before configureLogFile");
            if (dir == null || fileName == null) {
                android.util.Log.w("Log", "Invalid configuration provided");
                return;
            }
            try {
                sLogFilesMap.put(name, new LogFile(name, dir, fileName));
            } catch (IllegalArgumentException e) {
                android.util.Log.w("Log", "Failed to create log file.");
            }
        }
    }

    public static synchronized void initialize(Clock clock) {
        synchronized (Log.class) {
            if (!sInitialized) {
                sClock = clock;
                sLoggableHandler = new LoggableHandler("Log") { // from class: com.google.android.music.log.Log.1
                    @Override // android.os.Handler
                    public void handleMessage(Message msg) {
                        if (msg.what == 1 && Log.sLogFile != null) {
                            Log.sLogFile.log((LogFile.LogData) msg.obj);
                        }
                    }
                };
                sInitialized = true;
            }
        }
    }

    public static synchronized LogFile getLogFile(String name) {
        LogFile logFile;
        synchronized (Log.class) {
            logFile = sLogFilesMap.get(name);
        }
        return logFile;
    }
}
