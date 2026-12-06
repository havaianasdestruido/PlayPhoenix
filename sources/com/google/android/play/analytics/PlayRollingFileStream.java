package com.google.android.play.analytics;

import com.google.android.play.utils.Assertions;
import com.google.android.play.utils.FileModifiedDateComparator;
import com.google.android.play.utils.PlayCommonLog;
import com.google.wireless.android.play.logging.proto.Metalog;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes2.dex */
public class PlayRollingFileStream<T> {
    private final boolean mAllowNonExistingLogDirs;
    private final WriteCallbacks<T> mCallbacks;
    private final boolean mCreateDirsOnWrite;
    private File mCurrentOutputFile;
    private final File mDirectory;
    private final String mFileNamePrefix;
    private final String mFileNameSuffix;
    private FileOutputStream mFileOutputStream;
    private final long mMaxStorageSize;
    private final MetalogHelper mMetalogHelper;
    private final ArrayList<File> mReadFiles;
    private final long mRecommendedFileSize;
    private final int mRecommendedTempFilesCountThreshold;
    private final ArrayList<File> mWrittenFiles;

    /* loaded from: classes2.dex */
    public interface WriteCallbacks<T> {
        void onNewOutputFile();

        void onWrite(T data, OutputStream out) throws IOException;
    }

    public PlayRollingFileStream(File directory, String fileNamePrefix, String fileNameSuffix, long recommendedFileSize, long maxStorageSize, int recommendedTempFilesCountThreshold, WriteCallbacks<T> callbacks, MetalogHelper helper, boolean createDirsOnWrite, boolean allowNonExistingLogDirs) {
        Assertions.checkArgument(recommendedFileSize > 0, "recommendedFileSize must be positive");
        Assertions.checkArgument(maxStorageSize > 0, "maxStorageSize must be positive");
        Assertions.checkArgument(callbacks != null, "callbacks cannot be null");
        Assertions.checkArgument(helper != null, "helper cannot be null");
        this.mDirectory = directory;
        this.mFileNamePrefix = fileNamePrefix;
        this.mFileNameSuffix = fileNameSuffix;
        this.mRecommendedFileSize = recommendedFileSize;
        this.mMaxStorageSize = maxStorageSize;
        this.mRecommendedTempFilesCountThreshold = recommendedTempFilesCountThreshold;
        this.mCallbacks = callbacks;
        this.mMetalogHelper = helper;
        this.mCreateDirsOnWrite = createDirsOnWrite;
        this.mAllowNonExistingLogDirs = allowNonExistingLogDirs;
        this.mWrittenFiles = new ArrayList<>();
        this.mReadFiles = new ArrayList<>();
        createNewOutputFile();
        if (this.mCurrentOutputFile == null) {
            PlayCommonLog.e("Could not create a temp file with prefix %s and suffix %s in dir %s", this.mFileNamePrefix, this.mFileNameSuffix, this.mDirectory.getAbsolutePath());
        }
        loadWrittenFiles();
        ensureMaxStorageSizeLimit();
    }

    private void createDirectories() {
        try {
            if (this.mFileOutputStream != null) {
                this.mFileOutputStream.close();
            }
        } catch (IOException e) {
            PlayCommonLog.e("Failed to close mFileOutputStream", new Object[0]);
        }
        this.mFileOutputStream = null;
        this.mCurrentOutputFile = null;
        this.mReadFiles.clear();
        this.mWrittenFiles.clear();
        this.mDirectory.mkdirs();
    }

    private void createNewOutputFile() {
        if (!this.mDirectory.exists()) {
            createDirectories();
        }
        this.mCurrentOutputFile = null;
        try {
            this.mCurrentOutputFile = File.createTempFile(this.mFileNamePrefix, this.mFileNameSuffix, this.mDirectory);
            this.mFileOutputStream = new FileOutputStream(this.mCurrentOutputFile);
            this.mCallbacks.onNewOutputFile();
        } catch (FileNotFoundException e) {
            File file = this.mCurrentOutputFile;
            if (file != null) {
                file.delete();
            }
            this.mCurrentOutputFile = null;
            this.mMetalogHelper.addException(Metalog.PlayMetalog.Exception.FAILED_CREATE_FILE_FILE_NOT_FOUND_EXCEPTION);
        } catch (IOException e2) {
            this.mMetalogHelper.addException(Metalog.PlayMetalog.Exception.FAILED_CREATE_FILE_IO_EXCEPTION);
        }
    }

    private void ensureMaxStorageSizeLimit() {
        Iterator<File> it = this.mReadFiles.iterator();
        long j = 0;
        while (it.hasNext()) {
            j += it.next().length();
        }
        Iterator<File> it2 = this.mWrittenFiles.iterator();
        while (it2.hasNext()) {
            j += it2.next().length();
        }
        File file = this.mCurrentOutputFile;
        if (file != null) {
            j += file.length();
        }
        long j2 = j;
        int i = 0;
        while (j2 > this.mMaxStorageSize) {
            i++;
            if (this.mReadFiles.size() > 0) {
                File remove = this.mReadFiles.remove(0);
                j2 -= remove.length();
                remove.delete();
            } else if (this.mWrittenFiles.size() > 0) {
                File remove2 = this.mWrittenFiles.remove(0);
                j2 -= remove2.length();
                remove2.delete();
            } else {
                File file2 = this.mCurrentOutputFile;
                if (file2 != null) {
                    j2 -= file2.length();
                    this.mCurrentOutputFile.delete();
                    this.mCurrentOutputFile = null;
                }
            }
        }
        if (i > 0) {
            PlayCommonLog.i("%d files were purged due to exceeding total storage size of %d", Integer.valueOf(i), Long.valueOf(this.mMaxStorageSize));
            this.mMetalogHelper.incrementLogDeletedFileCount(i);
            this.mMetalogHelper.incrementLogDeletedSize((int) (j - j2));
        }
    }

    private void loadWrittenFiles() {
        if (!this.mDirectory.exists()) {
            createDirectories();
        }
        if (!this.mAllowNonExistingLogDirs) {
            boolean isDirectory = this.mDirectory.isDirectory();
            String valueOf = String.valueOf(this.mDirectory.getAbsolutePath());
            Assertions.checkState(isDirectory, valueOf.length() != 0 ? "Expected a directory for path: ".concat(valueOf) : new String("Expected a directory for path: "));
        }
        this.mWrittenFiles.clear();
        readFilesFromDir(this.mDirectory);
        Collections.sort(this.mWrittenFiles, FileModifiedDateComparator.INSTANCE);
    }

    private void readFilesFromDir(File directory) {
        File[] listFiles;
        if (directory != null && directory.exists() && (listFiles = directory.listFiles()) != null) {
            for (File file : listFiles) {
                if (file.isFile() && !file.equals(this.mCurrentOutputFile)) {
                    if (file.length() == 0) {
                        file.delete();
                    } else {
                        this.mWrittenFiles.add(file);
                    }
                }
            }
        }
    }

    public boolean hasUnreadFiles() {
        return !this.mWrittenFiles.isEmpty();
    }

    public int unreadFileCount() {
        return this.mWrittenFiles.size();
    }

    public long totalUnreadFileLength() {
        long j = 0;
        for (int i = 0; i < this.mWrittenFiles.size(); i++) {
            j += this.mWrittenFiles.get(i).length();
        }
        return j;
    }

    public long tempBufferSize() {
        File file = this.mCurrentOutputFile;
        if (file != null) {
            return file.length();
        }
        return 0L;
    }

    public boolean write(T data) throws IOException {
        if (!this.mDirectory.exists()) {
            if (this.mCreateDirsOnWrite) {
                PlayCommonLog.e("Logs directories were deleted unexpectedly, recreating...", new Object[0]);
                createDirectories();
            }
            this.mMetalogHelper.incrementLogDirectoryDeletedCountByOne();
        }
        if (this.mCurrentOutputFile == null) {
            createNewOutputFile();
            if (this.mCurrentOutputFile == null) {
                return false;
            }
        }
        this.mCallbacks.onWrite(data, this.mFileOutputStream);
        this.mFileOutputStream.flush();
        if (shouldStartNewOutputFile()) {
            this.mFileOutputStream.close();
            this.mWrittenFiles.add(this.mCurrentOutputFile);
            createNewOutputFile();
            ensureMaxStorageSizeLimit();
            return true;
        }
        File file = this.mCurrentOutputFile;
        if (file != null) {
            this.mMetalogHelper.updateCurrentTempBufferMaxSize((int) file.length());
        }
        return false;
    }

    private boolean shouldStartNewOutputFile() {
        File file = this.mCurrentOutputFile;
        return file != null && file.length() >= this.mRecommendedFileSize;
    }

    public boolean flushCurrentFile() {
        File file = this.mCurrentOutputFile;
        if (file == null || file.length() == 0) {
            return false;
        }
        int size = this.mWrittenFiles.size() + this.mReadFiles.size() + 1;
        int i = this.mRecommendedTempFilesCountThreshold;
        if (i <= 0 || size < i) {
            try {
                this.mFileOutputStream.close();
                this.mWrittenFiles.add(this.mCurrentOutputFile);
                ensureMaxStorageSizeLimit();
                this.mCurrentOutputFile = null;
                this.mFileOutputStream = null;
                return true;
            } catch (IOException e) {
                this.mMetalogHelper.addFlushException(Metalog.LogsUploadAttempt.Exception.FAILED_CLOSE_FILE_IO_EXCEPTION);
                return false;
            }
        }
        return false;
    }

    public long peekNextReadLength() {
        if (this.mWrittenFiles.isEmpty()) {
            return -1L;
        }
        return this.mWrittenFiles.get(0).length();
    }

    public byte[] read() throws IOException {
        if (this.mWrittenFiles.isEmpty()) {
            PlayCommonLog.e("This method should never be called when there are no written files.", new Object[0]);
            return null;
        }
        File remove = this.mWrittenFiles.remove(0);
        byte[] byteArray = toByteArray(remove);
        this.mReadFiles.add(remove);
        return byteArray;
    }

    public void deleteAllReadFiles() {
        Iterator<File> it = this.mReadFiles.iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
        this.mReadFiles.clear();
    }

    public void markAllFilesAsUnread() {
        this.mWrittenFiles.addAll(this.mReadFiles);
        Collections.sort(this.mWrittenFiles, FileModifiedDateComparator.INSTANCE);
        this.mReadFiles.clear();
    }

    private byte[] toByteArray(File f) throws IOException {
        long length = f.length();
        if (length > 2147483647L) {
            StringBuilder sb = new StringBuilder(54);
            sb.append("Too large to fit in a byte array: ");
            sb.append(length);
            throw new OutOfMemoryError(sb.toString());
        }
        int i = 0;
        if (length == 0) {
            return new byte[0];
        }
        FileInputStream fileInputStream = new FileInputStream(f);
        int i2 = (int) length;
        try {
            byte[] bArr = new byte[i2];
            while (i < i2) {
                int read = fileInputStream.read(bArr, i, i2 - i);
                if (read == -1) {
                    StringBuilder sb2 = new StringBuilder(40);
                    sb2.append("Unexpected EOS: ");
                    sb2.append(i2);
                    sb2.append(", ");
                    sb2.append(i);
                    throw new IOException(sb2.toString());
                }
                i += read;
            }
            return bArr;
        } finally {
            fileInputStream.close();
        }
    }
}
