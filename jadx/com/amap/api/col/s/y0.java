package com.amap.api.col.s;

import android.content.Context;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.text.TextUtils;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* JADX INFO: compiled from: FileStorageModel.java */
/* JADX INFO: loaded from: classes3.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f71564a = u0.u("SYmFja3Vwcw");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f71565b = u0.u("SLmFkaXU");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f71566c = u0.u("JIw");

    private static String a(Context context) {
        StorageManager storageManager = (StorageManager) context.getSystemService("storage");
        try {
            Class<?> cls = Class.forName(u0.u("SYW5kcm9pZC5vcy5zdG9yYWdlLlN0b3JhZ2VWb2x1bWU"));
            Method method = storageManager.getClass().getMethod(u0.u("FZ2V0Vm9sdW1lTGlzdA"), null);
            Method method2 = cls.getMethod(u0.u("ZZ2V0UGF0aA"), null);
            Method method3 = cls.getMethod(u0.u("AaXNSZW1vdmFibGUK"), null);
            Object objInvoke = method.invoke(storageManager, null);
            int length = Array.getLength(objInvoke);
            for (int i10 = 0; i10 < length; i10++) {
                Object obj = Array.get(objInvoke, i10);
                String str = (String) method2.invoke(obj, null);
                if (!((Boolean) method3.invoke(obj, null)).booleanValue()) {
                    return str;
                }
            }
            return null;
        } catch (Throwable unused) {
            return Environment.getExternalStorageDirectory().getAbsolutePath();
        }
    }

    public static synchronized void b(Context context, String str, String str2) {
        FileChannel channel;
        RandomAccessFile randomAccessFile;
        String strA = a(context);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        String str3 = str + f71566c + str2;
        File file = new File(strA + File.separator + f71564a);
        File file2 = new File(file, f71565b);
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
            c(randomAccessFile);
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
            c(randomAccessFile);
        }
    }

    private static void c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }
}