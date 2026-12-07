package com.loc;

import android.content.Context;
import android.text.TextUtils;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* JADX INFO: compiled from: FileStorageModel.java */
/* JADX INFO: loaded from: classes5.dex */
public final class al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f91550a = y.c("SYmFja3Vwcw");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f91551b = y.c("SLmFkaXU");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f91552c = y.c("JIw");

    private static String a(Context context) {
        try {
            File externalCacheDir = context.getExternalCacheDir();
            if (externalCacheDir == null) {
                externalCacheDir = context.getCacheDir();
            }
            if (externalCacheDir != null) {
                return externalCacheDir.getAbsolutePath();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static synchronized void a(Context context, String str, String str2) {
        FileChannel channel;
        RandomAccessFile randomAccessFile;
        String strA = a(context);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        String str3 = str + f91552c + str2;
        File file = new File(strA + File.separator + f91550a);
        File file2 = new File(file, f91551b);
        FileLock fileLockTryLock = null;
        try {
            if (!file.exists() || file.isDirectory()) {
                file.mkdirs();
            }
            file2.createNewFile();
            randomAccessFile = new RandomAccessFile(file2, "rws");
            try {
                channel = randomAccessFile.getChannel();
            } catch (Throwable unused) {
                channel = null;
            }
        } catch (Throwable unused2) {
            channel = null;
            randomAccessFile = null;
        }
        try {
            fileLockTryLock = channel.tryLock();
            if (fileLockTryLock != null) {
                channel.write(ByteBuffer.wrap(str3.getBytes("UTF-8")));
            }
            if (fileLockTryLock != null) {
                try {
                    fileLockTryLock.release();
                } catch (IOException unused3) {
                }
            }
            try {
                channel.close();
            } catch (IOException unused4) {
            }
            a(randomAccessFile);
        } catch (Throwable unused5) {
            if (fileLockTryLock != null) {
                try {
                    fileLockTryLock.release();
                } catch (IOException unused6) {
                }
            }
            if (channel != null) {
                try {
                    channel.close();
                } catch (IOException unused7) {
                }
            }
            a(randomAccessFile);
        }
    }

    private static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }
}