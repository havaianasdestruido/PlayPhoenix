package com.google.android.libraries.performance.primes.metriccapture;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.android.libraries.performance.primes.PrimesLog;
import com.google.android.libraries.stitch.util.ThreadUtil;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import logs.proto.wireless.performance.mobile.SystemHealthProto;

/* loaded from: classes.dex */
public final class DirStatsCapture {
    /* JADX INFO: Access modifiers changed from: private */
    public static long subtreeSize(File[] dirContent) {
        long j;
        try {
            j = 0;
            for (File file : dirContent) {
                try {
                    if (!isSymlink(file)) {
                        if (file.isFile()) {
                            j += file.length();
                        } else if (!file.isDirectory()) {
                            PrimesLog.w("DirStatsCapture", "not a link / dir / regular file: %s", file);
                        } else {
                            j += subtreeSize(file.listFiles());
                        }
                    }
                } catch (IOException e) {
                    e = e;
                    PrimesLog.w("DirStatsCapture", "failure computing subtree size", e, new Object[0]);
                    return j;
                } catch (SecurityException e2) {
                    PrimesLog.w("DirStatsCapture", "failure computing subtree size", e2, new Object[0]);
                    return j;
                }
            }
        } catch (IOException | SecurityException e3) {
            /* JADX unused: e = e3; */
            j = 0;
        }
        return j;
    }

    static boolean matchesFile(List<Pattern> listFilesPatterns, String relativeFilePath) {
        for (Pattern pattern : listFilesPatterns) {
            if (pattern.matcher(relativeFilePath).matches()) {
                return true;
            }
        }
        return false;
    }

    static boolean isSymlink(File file) throws IOException {
        if (Build.VERSION.SDK_INT >= 26) {
            return Files.isSymbolicLink(file.toPath());
        }
        try {
            File file2 = new File(file.getParentFile().getCanonicalFile(), file.getName());
            return !file2.getCanonicalFile().equals(file2.getAbsoluteFile());
        } catch (IOException e) {
            PrimesLog.w("DirStatsCapture", "Could not check symlink for file: %s, assuming symlink.", file);
            return true;
        }
    }

    static long collectDirStats(File baseDir, List<SystemHealthProto.PackageMetric.DirStats> dirStats, int maxDepth, Pattern... listFilesPatterns) throws IOException {
        return new Traversal(baseDir, dirStats, maxDepth, listFilesPatterns).scan();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class Traversal {
        private final File baseDir;
        private final List<SystemHealthProto.PackageMetric.DirStats> dirStats;
        private final List<Pattern> listFilesPatterns;
        private final int maxDepth;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public final class Dir {
            private final int depth;
            private final String relativeDir;

            private Dir() {
                this.relativeDir = "";
                this.depth = 0;
            }

            private Dir(Dir parent, String dir) {
                if (parent.depth != 0) {
                    String str = parent.relativeDir;
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(dir).length());
                    sb.append(str);
                    sb.append('/');
                    sb.append(dir);
                    dir = sb.toString();
                }
                this.relativeDir = dir;
                this.depth = parent.depth + 1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public File getFile() {
                return new File(Traversal.this.baseDir, this.relativeDir);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public String relativePathToChild(String childName) {
                if (this.depth == 0) {
                    return childName;
                }
                String str = this.relativeDir;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(childName).length());
                sb.append(str);
                sb.append('/');
                sb.append(childName);
                return sb.toString();
            }
        }

        private Traversal(File baseDir, List<SystemHealthProto.PackageMetric.DirStats> dirStats, int maxDepth, Pattern... listFilesPatterns) {
            List<Pattern> asList;
            this.baseDir = baseDir;
            this.maxDepth = maxDepth;
            this.dirStats = dirStats;
            if (listFilesPatterns.length == 0) {
                asList = Collections.emptyList();
            } else {
                asList = Arrays.asList(listFilesPatterns);
            }
            this.listFilesPatterns = asList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long scan() throws IOException {
            return scanDir(new Dir());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v10 */
        /* JADX WARN: Type inference failed for: r2v11 */
        /* JADX WARN: Type inference failed for: r2v4 */
        /* JADX WARN: Type inference failed for: r2v5 */
        /* JADX WARN: Type inference failed for: r2v6, types: [int] */
        private long scanDir(Dir dir) throws IOException {
            long j;
            Throwable e;
            File[] listFiles = null;
            SystemHealthProto.PackageMetric.DirStats.Builder dirPath = SystemHealthProto.PackageMetric.DirStats.newBuilder().setDirPath(dir.relativeDir);
            long j2 = 0;
            j2 = 0;
            try {
                listFiles = dir.getFile().listFiles();
            } catch (IOException | SecurityException e2) {
                j = j2;
                e = e2;
            }
            if (dir.depth < this.maxDepth && this.dirStats.size() < 512) {
                int length = listFiles.length;
                j = 0;
                j2 = 0;
                while (j2 < length) {
                    try {
                        File file = listFiles[(int) j2];
                        if (!DirStatsCapture.isSymlink(file)) {
                            if (file.isFile()) {
                                String relativePathToChild = dir.relativePathToChild(file.getName());
                                if (DirStatsCapture.matchesFile(this.listFilesPatterns, relativePathToChild) && this.dirStats.size() < 512) {
                                    this.dirStats.add(SystemHealthProto.PackageMetric.DirStats.newBuilder().setDirPath(relativePathToChild).setSizeBytes(file.length()).build());
                                }
                                j += file.length();
                            } else if (file.isDirectory()) {
                                j += scanDir(new Dir(dir, file.getName()));
                            }
                        }
                        j2++;
                    } catch (IOException e3) {
                        e = e3;
                        PrimesLog.d("DirStatsCapture", "exception while collecting DirStats for dir %s", e, dir.relativeDir);
                        dirPath.setSizeBytes(j);
                        this.dirStats.add(dirPath.build());
                        return j;
                    } catch (SecurityException e4) {
                        e = e4;
                        PrimesLog.d("DirStatsCapture", "exception while collecting DirStats for dir %s", e, dir.relativeDir);
                        dirPath.setSizeBytes(j);
                        this.dirStats.add(dirPath.build());
                        return j;
                    }
                }
                dirPath.setSizeBytes(j);
                this.dirStats.add(dirPath.build());
                return j;
            }
            j = DirStatsCapture.subtreeSize(listFiles);
            dirPath.setSizeBytes(j);
            this.dirStats.add(dirPath.build());
            return j;
        }
    }

    public static ImmutableList<SystemHealthProto.PackageMetric.DirStats> getDirStats(Context context, int maxDirDepthForDirStats, Pattern... listFilesPatterns) {
        File file;
        ThreadUtil.ensureBackgroundThread();
        ArrayList arrayList = new ArrayList();
        try {
            try {
                file = new File(context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).dataDir);
            } catch (PackageManager.NameNotFoundException e) {
                PrimesLog.w("DirStatsCapture", "Failed to use package manager getting data directory from context instead.", new Object[0]);
                File filesDir = context.getFilesDir();
                if (filesDir == null) {
                    file = null;
                } else {
                    file = filesDir.getParentFile();
                }
            }
            if (file == null) {
                return ImmutableList.of();
            }
            collectDirStats(file, arrayList, maxDirDepthForDirStats, listFilesPatterns);
            return ImmutableList.copyOf((Collection) arrayList);
        } catch (Exception e2) {
            String valueOf = String.valueOf(e2);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 29);
            sb.append("Failed to retrieve DirStats: ");
            sb.append(valueOf);
            PrimesLog.w("DirStatsCapture", sb.toString(), new Object[0]);
            return ImmutableList.of();
        }
    }
}
