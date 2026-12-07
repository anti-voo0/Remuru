package com.tencent.mmkv;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.widget.o1;
import androidx.camera.core.k;
import dalvik.annotation.optimization.FastNative;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class MMKV implements SharedPreferences, SharedPreferences.Editor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final EnumMap<f, Integer> f95323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final EnumMap<d, Integer> f95324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d[] f95325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set<Long> f95326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f95327e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f95328f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f95329g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f95330h = 4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f95331i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f95332j = 16;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static boolean f95333k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final HashMap<String, Parcelable.Creator<?>> f95334l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f95335m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f95336n = 60;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f95337o = 3600;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f95338p = 86400;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f95339q = 2592000;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f95340r = 946080000;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static c f95341s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static boolean f95342t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static com.tencent.mmkv.b f95343u;
    private final long nativeHandle;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f95344a;

        static {
            int[] iArr = new int[d.values().length];
            f95344a = iArr;
            try {
                iArr[d.LevelDebug.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f95344a[d.LevelWarning.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f95344a[d.LevelError.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f95344a[d.LevelNone.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f95344a[d.LevelInfo.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public interface b {
        void a(String libName);
    }

    static {
        EnumMap<f, Integer> enumMap = new EnumMap<>(f.class);
        f95323a = enumMap;
        enumMap.put(f.OnErrorDiscard, 0);
        enumMap.put(f.OnErrorRecover, 1);
        EnumMap<d, Integer> enumMap2 = new EnumMap<>(d.class);
        f95324b = enumMap2;
        d dVar = d.LevelDebug;
        enumMap2.put(dVar, 0);
        d dVar2 = d.LevelInfo;
        enumMap2.put(dVar2, 1);
        d dVar3 = d.LevelWarning;
        enumMap2.put(dVar3, 2);
        d dVar4 = d.LevelError;
        enumMap2.put(dVar4, 3);
        d dVar5 = d.LevelNone;
        enumMap2.put(dVar5, 4);
        f95325c = new d[]{dVar, dVar2, dVar3, dVar4, dVar5};
        f95326d = new HashSet();
        f95327e = null;
        f95333k = true;
        f95334l = new HashMap<>();
        f95342t = false;
    }

    private MMKV(long handle) {
        this.nativeHandle = handle;
    }

    @o0
    public static MMKV A0(String mmapID, int mode) throws RuntimeException {
        if (f95327e != null) {
            return f(getMMKVWithID(mmapID, mode, null, null, 0L), mmapID, mode);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    @o0
    public static MMKV B0(String mmapID, int mode, long expectedCapacity) throws RuntimeException {
        if (f95327e != null) {
            return f(getMMKVWithID(mmapID, mode, null, null, expectedCapacity), mmapID, mode);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    @o0
    public static MMKV C0(String mmapID, int mode, @q0 String cryptKey) throws RuntimeException {
        if (f95327e != null) {
            return f(getMMKVWithID(mmapID, mode, cryptKey, null, 0L), mmapID, mode);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    @o0
    public static MMKV D() throws RuntimeException {
        if (f95327e != null) {
            return f(getDefaultMMKV(1, null), "DefaultMMKV", 1);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    @o0
    public static MMKV D0(String mmapID, int mode, @q0 String cryptKey, String rootPath) throws RuntimeException {
        if (f95327e != null) {
            return f(getMMKVWithID(mmapID, mode, cryptKey, rootPath, 0L), mmapID, mode);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    @o0
    public static MMKV E(int mode, @q0 String cryptKey) throws RuntimeException {
        if (f95327e != null) {
            return f(getDefaultMMKV(mode, cryptKey), "DefaultMMKV", mode);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    @o0
    public static MMKV E0(String mmapID, int mode, @q0 String cryptKey, String rootPath, long expectedCapacity) throws RuntimeException {
        if (f95327e != null) {
            return f(getMMKVWithID(mmapID, mode, cryptKey, rootPath, expectedCapacity), mmapID, mode);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public static void F(@o0 g buffer) {
        destroyNB(buffer.f95360a, buffer.f95361b);
    }

    @o0
    public static MMKV F0(String mmapID, String rootPath) throws RuntimeException {
        if (f95327e != null) {
            return f(getMMKVWithID(mmapID, 1, null, rootPath, 0L), mmapID, 1);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public static void G() {
        synchronized (f95326d) {
            f95333k = false;
        }
    }

    @o0
    public static MMKV G0(String mmapID, String rootPath, long expectedCapacity) throws RuntimeException {
        if (f95327e != null) {
            return f(getMMKVWithID(mmapID, 1, null, rootPath, expectedCapacity), mmapID, 1);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    private static String H(String rootDir, String cacheDir, b loader, d logLevel, boolean wantLogReDirecting) {
        if (loader != null) {
            loader.a("mmkv");
        } else {
            System.loadLibrary("mmkv");
        }
        jniInitialize(rootDir, cacheDir, w0(logLevel), wantLogReDirecting);
        f95327e = rootDir;
        return rootDir;
    }

    public static void J() {
        synchronized (f95326d) {
            f95333k = true;
        }
    }

    public static void P0(com.tencent.mmkv.b notify) {
        f95343u = notify;
        setWantsContentChangeNotify(notify != null);
    }

    public static void Q0(c handler) {
        f95341s = handler;
        handler.getClass();
        f95342t = true;
        setCallbackHandler(true, true);
    }

    public static boolean R0(String mmapID) {
        return removeStorage(mmapID, null);
    }

    public static void T0(d level) {
        setLogLevel(w0(level));
    }

    private static void U0(d level, String message) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[r0.length - 1];
        Integer num = f95324b.get(level);
        mmkvLogImp(num == null ? 0 : num.intValue(), stackTraceElement.getFileName(), stackTraceElement.getLineNumber(), stackTraceElement.getMethodName(), message);
    }

    public static void X0() {
        f95343u = null;
        setWantsContentChangeNotify(false);
    }

    public static void Y0() {
        f95341s = null;
        setCallbackHandler(false, false);
        f95342t = false;
    }

    private native long actualSize(long handle);

    private native String[] allKeys(long handle, boolean filterExpire);

    public static native long backupAllToDirectory(String dstDir);

    public static native boolean backupOneToDirectory(String mmapID, String dstDir, @q0 String rootPath);

    private static native boolean checkProcessMode(long handle);

    private native boolean containsKey(long handle, String key);

    private native long count(long handle, boolean filterExpire);

    private static native long createNB(int size);

    private byte[] d0(@o0 Parcelable value) {
        Parcel parcelObtain = Parcel.obtain();
        value.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }

    private native boolean decodeBool(long handle, String key, boolean defaultValue);

    @q0
    private native byte[] decodeBytes(long handle, String key);

    private native double decodeDouble(long handle, String key, double defaultValue);

    private native float decodeFloat(long handle, String key, float defaultValue);

    private native int decodeInt(long handle, String key, int defaultValue);

    private native long decodeLong(long handle, String key, long defaultValue);

    @q0
    private native String decodeString(long handle, String key, @q0 String defaultValue);

    @q0
    private native String[] decodeStringSet(long handle, String key);

    private static native void destroyNB(long pointer, int size);

    @o0
    public static MMKV e(String mmapID, int mode, @q0 String cryptKey, String rootPath) throws RuntimeException {
        if (f95327e == null) {
            throw new IllegalStateException("You should Call MMKV.initialize() first.");
        }
        int i10 = mode | 16;
        return f(getMMKVWithID(mmapID, i10, cryptKey, rootPath, 0L), mmapID, i10);
    }

    public static String e0() {
        return f95327e;
    }

    private native boolean encodeBool(long handle, String key, boolean value);

    private native boolean encodeBool_2(long handle, String key, boolean value, int expireDurationInSecond);

    private native boolean encodeBytes(long handle, String key, @q0 byte[] value);

    private native boolean encodeBytes_2(long handle, String key, @q0 byte[] value, int expireDurationInSecond);

    private native boolean encodeDouble(long handle, String key, double value);

    private native boolean encodeDouble_2(long handle, String key, double value, int expireDurationInSecond);

    private native boolean encodeFloat(long handle, String key, float value);

    private native boolean encodeFloat_2(long handle, String key, float value, int expireDurationInSecond);

    private native boolean encodeInt(long handle, String key, int value);

    private native boolean encodeInt_2(long handle, String key, int value, int expireDurationInSecond);

    private native boolean encodeLong(long handle, String key, long value);

    private native boolean encodeLong_2(long handle, String key, long value, int expireDurationInSecond);

    private native boolean encodeSet(long handle, String key, @q0 String[] value);

    private native boolean encodeSet_2(long handle, String key, @q0 String[] value, int expireDurationInSecond);

    private native boolean encodeString(long handle, String key, @q0 String value);

    private native boolean encodeString_2(long handle, String key, @q0 String value, int expireDurationInSecond);

    @qd.e("_, _, _ -> new")
    @o0
    private static MMKV f(long handle, String mmapID, int mode) throws RuntimeException {
        String str;
        if (handle == 0) {
            throw new RuntimeException(android.support.v4.media.d.a("Fail to create an MMKV instance [", mmapID, "] in JNI"));
        }
        if (!f95333k) {
            return new MMKV(handle);
        }
        Set<Long> set = f95326d;
        synchronized (set) {
            try {
                if (!set.contains(Long.valueOf(handle))) {
                    if (!checkProcessMode(handle)) {
                        if (mode == 1) {
                            str = "Opening a multi-process MMKV instance [" + mmapID + "] with SINGLE_PROCESS_MODE!";
                        } else {
                            str = ("Opening an MMKV instance [" + mmapID + "] with MULTI_PROCESS_MODE, ") + "while it's already been opened with SINGLE_PROCESS_MODE by someone somewhere else!";
                        }
                        throw new IllegalArgumentException(str);
                    }
                    set.add(Long.valueOf(handle));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new MMKV(handle);
    }

    private static native long getDefaultMMKV(int mode, @q0 String cryptKey);

    private static native long getMMKVWithAshmemFD(String mmapID, int fd2, int metaFD, @q0 String cryptKey);

    private static native long getMMKVWithID(String mmapID, int mode, @q0 String cryptKey, @q0 String rootPath, long expectedCapacity);

    private static native long getMMKVWithIDAndSize(String mmapID, int size, int mode, @q0 String cryptKey);

    public static String i0(@o0 Context context) {
        String str = context.getFilesDir().getAbsolutePath() + "/mmkv";
        p0(context, str, null, d.LevelInfo, null);
        return str;
    }

    private native boolean isCompareBeforeSetEnabled();

    @FastNative
    private native boolean isEncryptionEnabled();

    @FastNative
    private native boolean isExpirationEnabled();

    public static native boolean isFileValid(String mmapID, @q0 String rootPath);

    @q0
    public static g j(int size) {
        long jCreateNB = createNB(size);
        if (jCreateNB <= 0) {
            return null;
        }
        return new g(jCreateNB, size);
    }

    public static String j0(@o0 Context context, b loader) {
        String str = context.getFilesDir().getAbsolutePath() + "/mmkv";
        p0(context, str, loader, d.LevelInfo, null);
        return str;
    }

    private static native void jniInitialize(String rootDir, String cacheDir, int level, boolean wantLogReDirecting);

    public static String k0(@o0 Context context, b loader, d logLevel) {
        String str = context.getFilesDir().getAbsolutePath() + "/mmkv";
        p0(context, str, loader, logLevel, null);
        return str;
    }

    public static String l0(@o0 Context context, d logLevel) {
        String str = context.getFilesDir().getAbsolutePath() + "/mmkv";
        p0(context, str, null, logLevel, null);
        return str;
    }

    public static String m0(Context context, String rootDir) {
        p0(context, rootDir, null, d.LevelInfo, null);
        return rootDir;
    }

    private static void mmkvLogImp(int level, String file, int line, String function, String message) {
        c cVar = f95341s;
        if (cVar == null || !f95342t) {
            int i10 = a.f95344a[f95325c[level].ordinal()];
        } else {
            cVar.a(f95325c[level], file, line, function, message);
        }
    }

    public static String n0(Context context, String rootDir, b loader) {
        p0(context, rootDir, loader, d.LevelInfo, null);
        return rootDir;
    }

    @FastNative
    private native void nativeEnableCompareBeforeSet();

    public static String o0(Context context, String rootDir, b loader, d logLevel) {
        p0(context, rootDir, loader, logLevel, null);
        return rootDir;
    }

    private static void onContentChangedByOuterProcess(String mmapID) {
        com.tencent.mmkv.b bVar = f95343u;
        if (bVar != null) {
            bVar.a(mmapID);
        }
    }

    public static native void onExit();

    private static int onMMKVCRCCheckFail(String mmapID) {
        f fVarB = f.OnErrorDiscard;
        c cVar = f95341s;
        if (cVar != null) {
            fVarB = cVar.b(mmapID);
        }
        U0(d.LevelInfo, "Recover strategic for " + mmapID + " is " + fVarB);
        Integer num = f95323a.get(fVarB);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    private static int onMMKVFileLengthError(String mmapID) {
        f fVarC = f.OnErrorDiscard;
        c cVar = f95341s;
        if (cVar != null) {
            fVarC = cVar.c(mmapID);
        }
        U0(d.LevelInfo, "Recover strategic for " + mmapID + " is " + fVarC);
        Integer num = f95323a.get(fVarC);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static String p0(@o0 Context context, String rootDir, b loader, d logLevel, c handler) {
        if ((context.getApplicationInfo().flags & 2) == 0) {
            G();
        } else {
            J();
        }
        String absolutePath = context.getCacheDir().getAbsolutePath();
        f95341s = handler;
        if (handler != null) {
            f95342t = true;
        }
        H(rootDir, absolutePath, loader, logLevel, f95342t);
        if (f95341s != null) {
            setCallbackHandler(f95342t, true);
        }
        return rootDir;
    }

    public static native int pageSize();

    public static String q0(Context context, String rootDir, d logLevel) {
        p0(context, rootDir, null, logLevel, null);
        return rootDir;
    }

    @Deprecated
    public static String r0(String rootDir) {
        H(rootDir, k.a(rootDir, "/.tmp"), null, d.LevelInfo, false);
        return rootDir;
    }

    public static native boolean removeStorage(String mmapID, @q0 String rootPath);

    private native void removeValueForKey(long handle, String key);

    public static native long restoreAllFromDirectory(String srcDir);

    public static native boolean restoreOneMMKVFromDirectory(String mmapID, String srcDir, @q0 String rootPath);

    @Deprecated
    public static String s0(String rootDir, b loader) {
        H(rootDir, k.a(rootDir, "/.tmp"), loader, d.LevelInfo, false);
        return rootDir;
    }

    private static native void setCallbackHandler(boolean logReDirecting, boolean hasCallback);

    private static native void setLogLevel(int level);

    private static native void setWantsContentChangeNotify(boolean needsNotify);

    private native void sync(boolean sync);

    @Deprecated
    public static String t0(String rootDir, b loader, d logLevel) {
        H(rootDir, k.a(rootDir, "/.tmp"), loader, logLevel, false);
        return rootDir;
    }

    private native long totalSize(long handle);

    @Deprecated
    public static String u0(String rootDir, d logLevel) {
        H(rootDir, k.a(rootDir, "/.tmp"), null, logLevel, false);
        return rootDir;
    }

    public static boolean v0(String mmapID) {
        return isFileValid(mmapID, null);
    }

    private native int valueSize(long handle, String key, boolean actualSize);

    public static native String version();

    @qd.e(pure = true)
    private static int w0(@o0 d level) {
        int i10 = a.f95344a[level.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        int i11 = 2;
        if (i10 != 2) {
            i11 = 3;
            if (i10 != 3) {
                i11 = 4;
                if (i10 != 4) {
                    return 1;
                }
            }
        }
        return i11;
    }

    private native int writeValueToNB(long handle, String key, long pointer, int size);

    @qd.e("_, _, _, _ -> new")
    @o0
    public static MMKV x0(String mmapID, int fd2, int metaFD, String cryptKey) throws RuntimeException {
        long mMKVWithAshmemFD = getMMKVWithAshmemFD(mmapID, fd2, metaFD, cryptKey);
        if (mMKVWithAshmemFD != 0) {
            return new MMKV(mMKVWithAshmemFD);
        }
        throw new RuntimeException(android.support.v4.media.d.a("Fail to create an ashmem MMKV instance [", mmapID, "] in JNI"));
    }

    @o0
    public static MMKV y0(Context context, String mmapID, int size, int mode, @q0 String cryptKey) throws RuntimeException {
        MMKV mmkvA;
        if (f95327e == null) {
            throw new IllegalStateException("You should Call MMKV.initialize() first.");
        }
        String strB = MMKVContentProvider.b(context, Process.myPid());
        if (strB == null || strB.length() == 0) {
            U0(d.LevelError, "process name detect fail, try again later");
            throw new IllegalStateException("process name detect fail, try again later");
        }
        if (strB.contains(":")) {
            Uri uriA = MMKVContentProvider.a(context);
            if (uriA == null) {
                U0(d.LevelError, "MMKVContentProvider has invalid authority");
                throw new IllegalStateException("MMKVContentProvider has invalid authority");
            }
            d dVar = d.LevelInfo;
            U0(dVar, o1.a("getting parcelable mmkv in process, Uri = ", uriA));
            Bundle bundle = new Bundle();
            bundle.putInt("KEY_SIZE", size);
            bundle.putInt("KEY_MODE", mode);
            if (cryptKey != null) {
                bundle.putString("KEY_CRYPT", cryptKey);
            }
            Bundle bundleCall = context.getContentResolver().call(uriA, "mmkvFromAshmemID", mmapID, bundle);
            if (bundleCall != null) {
                bundleCall.setClassLoader(ParcelableMMKV.class.getClassLoader());
                ParcelableMMKV parcelableMMKV = (ParcelableMMKV) bundleCall.getParcelable("KEY");
                if (parcelableMMKV != null && (mmkvA = parcelableMMKV.a()) != null) {
                    U0(dVar, mmkvA.mmapID() + " fd = " + mmkvA.ashmemFD() + ", meta fd = " + mmkvA.ashmemMetaFD());
                    return mmkvA;
                }
            }
        }
        U0(d.LevelInfo, "getting mmkv in main process");
        long mMKVWithIDAndSize = getMMKVWithIDAndSize(mmapID, size, mode | 8, cryptKey);
        if (mMKVWithIDAndSize != 0) {
            return new MMKV(mMKVWithIDAndSize);
        }
        throw new IllegalStateException(android.support.v4.media.d.a("Fail to create an Ashmem MMKV instance [", mmapID, "]"));
    }

    @o0
    public static MMKV z0(String mmapID) throws RuntimeException {
        if (f95327e != null) {
            return f(getMMKVWithID(mmapID, 1, null, null, 0L), mmapID, 1);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    @q0
    public Set<String> A(String key) {
        return B(key, null);
    }

    @q0
    public Set<String> B(String key, @q0 Set<String> defaultValue) {
        return C(key, defaultValue, HashSet.class);
    }

    @q0
    public Set<String> C(String key, @q0 Set<String> defaultValue, Class<? extends Set> cls) {
        String[] strArrDecodeStringSet = decodeStringSet(this.nativeHandle, key);
        if (strArrDecodeStringSet != null) {
            try {
                Set<String> setNewInstance = cls.newInstance();
                setNewInstance.addAll(Arrays.asList(strArrDecodeStringSet));
                return setNewInstance;
            } catch (IllegalAccessException | InstantiationException unused) {
            }
        }
        return defaultValue;
    }

    public SharedPreferences.Editor H0(String key, boolean value, int expireDurationInSecond) {
        encodeBool_2(this.nativeHandle, key, value, expireDurationInSecond);
        return this;
    }

    public void I() {
        isExpirationEnabled();
        isEncryptionEnabled();
        nativeEnableCompareBeforeSet();
    }

    public SharedPreferences.Editor I0(String key, @q0 byte[] bytes) {
        a0(key, bytes);
        return this;
    }

    public SharedPreferences.Editor J0(String key, @q0 byte[] bytes, int expireDurationInSecond) {
        b0(key, bytes, expireDurationInSecond);
        return this;
    }

    public boolean K(String key, double value) {
        return encodeDouble(this.nativeHandle, key, value);
    }

    public SharedPreferences.Editor K0(String key, float value, int expireDurationInSecond) {
        encodeFloat_2(this.nativeHandle, key, value, expireDurationInSecond);
        return this;
    }

    public boolean L(String key, double value, int expireDurationInSecond) {
        return encodeDouble_2(this.nativeHandle, key, value, expireDurationInSecond);
    }

    public SharedPreferences.Editor L0(String key, int value, int expireDurationInSecond) {
        encodeInt_2(this.nativeHandle, key, value, expireDurationInSecond);
        return this;
    }

    public boolean M(String key, float value) {
        return encodeFloat(this.nativeHandle, key, value);
    }

    public SharedPreferences.Editor M0(String key, long value, int expireDurationInSecond) {
        encodeLong_2(this.nativeHandle, key, value, expireDurationInSecond);
        return this;
    }

    public boolean N(String key, float value, int expireDurationInSecond) {
        return encodeFloat_2(this.nativeHandle, key, value, expireDurationInSecond);
    }

    public SharedPreferences.Editor N0(String key, @q0 String value, int expireDurationInSecond) {
        encodeString_2(this.nativeHandle, key, value, expireDurationInSecond);
        return this;
    }

    public boolean O(String key, int value) {
        return encodeInt(this.nativeHandle, key, value);
    }

    public SharedPreferences.Editor O0(String key, @q0 Set<String> values, int expireDurationInSecond) {
        X(key, values, expireDurationInSecond);
        return this;
    }

    public boolean P(String key, int value, int expireDurationInSecond) {
        return encodeInt_2(this.nativeHandle, key, value, expireDurationInSecond);
    }

    public boolean Q(String key, long value) {
        return encodeLong(this.nativeHandle, key, value);
    }

    public boolean R(String key, long value, int expireDurationInSecond) {
        return encodeLong_2(this.nativeHandle, key, value, expireDurationInSecond);
    }

    public boolean S(String key, @q0 Parcelable value) {
        if (value == null) {
            return encodeBytes(this.nativeHandle, key, null);
        }
        return encodeBytes(this.nativeHandle, key, d0(value));
    }

    public void S0(String key) {
        removeValueForKey(this.nativeHandle, key);
    }

    public boolean T(String key, @q0 Parcelable value, int expireDurationInSecond) {
        if (value == null) {
            return encodeBytes_2(this.nativeHandle, key, null, expireDurationInSecond);
        }
        return encodeBytes_2(this.nativeHandle, key, d0(value), expireDurationInSecond);
    }

    public boolean U(String key, @q0 String value) {
        return encodeString(this.nativeHandle, key, value);
    }

    public boolean V(String key, @q0 String value, int expireDurationInSecond) {
        return encodeString_2(this.nativeHandle, key, value, expireDurationInSecond);
    }

    public void V0() {
        sync(true);
    }

    public boolean W(String key, @q0 Set<String> value) {
        return encodeSet(this.nativeHandle, key, value == null ? null : (String[]) value.toArray(new String[0]));
    }

    public long W0() {
        return totalSize(this.nativeHandle);
    }

    public boolean X(String key, @q0 Set<String> value, int expireDurationInSecond) {
        return encodeSet_2(this.nativeHandle, key, value == null ? null : (String[]) value.toArray(new String[0]), expireDurationInSecond);
    }

    public boolean Y(String key, boolean value) {
        return encodeBool(this.nativeHandle, key, value);
    }

    public boolean Z(String key, boolean value, int expireDurationInSecond) {
        return encodeBool_2(this.nativeHandle, key, value, expireDurationInSecond);
    }

    public int Z0(String key, @o0 g buffer) {
        return writeValueToNB(this.nativeHandle, key, buffer.f95360a, buffer.f95361b);
    }

    public long a() {
        return actualSize(this.nativeHandle);
    }

    public boolean a0(String key, @q0 byte[] value) {
        return encodeBytes(this.nativeHandle, key, value);
    }

    @Override // android.content.SharedPreferences.Editor
    @Deprecated
    public void apply() {
        sync(false);
    }

    public native int ashmemFD();

    public native int ashmemMetaFD();

    @q0
    public String[] b() {
        return allKeys(this.nativeHandle, false);
    }

    public boolean b0(String key, @q0 byte[] value, int expireDurationInSecond) {
        return encodeBytes_2(this.nativeHandle, key, value, expireDurationInSecond);
    }

    @q0
    public String[] c() {
        return allKeys(this.nativeHandle, true);
    }

    public byte[] c0(String key, @q0 byte[] defValue) {
        return n(key, defValue);
    }

    public native void checkContentChangedByOuterProcess();

    public native void checkReSetCryptKey(@q0 String cryptKey);

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        clearAll();
        return this;
    }

    public native void clearAll();

    public native void clearAllWithKeepingSpace();

    public native void clearMemoryCache();

    public native void close();

    @Override // android.content.SharedPreferences.Editor
    @Deprecated
    public boolean commit() {
        sync(true);
        return true;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String key) {
        return g(key);
    }

    @q0
    public native String cryptKey();

    public void d() {
        sync(false);
    }

    public native boolean disableAutoKeyExpire();

    public native void disableCompareBeforeSet();

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return this;
    }

    public native boolean enableAutoKeyExpire(int expireDurationInSecond);

    public int f0(String key) {
        return valueSize(this.nativeHandle, key, true);
    }

    public boolean g(String key) {
        return containsKey(this.nativeHandle, key);
    }

    public int g0(String key) {
        return valueSize(this.nativeHandle, key, false);
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        throw new UnsupportedOperationException("Intentionally Not Supported. Use allKeys() instead, getAll() not implement because type-erasure inside mmkv");
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String key, boolean defValue) {
        return decodeBool(this.nativeHandle, key, defValue);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String key, float defValue) {
        return decodeFloat(this.nativeHandle, key, defValue);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String key, int defValue) {
        return decodeInt(this.nativeHandle, key, defValue);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String key, long defValue) {
        return decodeLong(this.nativeHandle, key, defValue);
    }

    @Override // android.content.SharedPreferences
    @q0
    public String getString(String key, @q0 String defValue) {
        return decodeString(this.nativeHandle, key, defValue);
    }

    @Override // android.content.SharedPreferences
    @q0
    public Set<String> getStringSet(String key, @q0 Set<String> defValues) {
        return B(key, defValues);
    }

    public long h() {
        return count(this.nativeHandle, false);
    }

    public int h0(@o0 SharedPreferences preferences) {
        Map<String, ?> all = preferences.getAll();
        if (all == null || all.size() <= 0) {
            return 0;
        }
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (key != null) {
                if (value != null) {
                    if (value instanceof Boolean) {
                        encodeBool(this.nativeHandle, key, ((Boolean) value).booleanValue());
                    } else if (value instanceof Integer) {
                        encodeInt(this.nativeHandle, key, ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        encodeLong(this.nativeHandle, key, ((Long) value).longValue());
                    } else if (value instanceof Float) {
                        encodeFloat(this.nativeHandle, key, ((Float) value).floatValue());
                    } else if (value instanceof Double) {
                        encodeDouble(this.nativeHandle, key, ((Double) value).doubleValue());
                    } else if (value instanceof String) {
                        encodeString(this.nativeHandle, key, (String) value);
                    } else if (value instanceof Set) {
                        W(key, (Set) value);
                    } else {
                        U0(d.LevelError, "unknown type: " + value.getClass());
                    }
                }
            }
        }
        return all.size();
    }

    public long i() {
        return count(this.nativeHandle, true);
    }

    public boolean k(String key) {
        return decodeBool(this.nativeHandle, key, false);
    }

    public boolean l(String key, boolean defaultValue) {
        return decodeBool(this.nativeHandle, key, defaultValue);
    }

    public native void lock();

    @q0
    public byte[] m(String key) {
        return n(key, null);
    }

    public native String mmapID();

    @q0
    public byte[] n(String key, @q0 byte[] defaultValue) {
        byte[] bArrDecodeBytes = decodeBytes(this.nativeHandle, key);
        return bArrDecodeBytes != null ? bArrDecodeBytes : defaultValue;
    }

    public double o(String key) {
        return decodeDouble(this.nativeHandle, key, 0.0d);
    }

    public double p(String key, double defaultValue) {
        return decodeDouble(this.nativeHandle, key, defaultValue);
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String key, boolean value) {
        encodeBool(this.nativeHandle, key, value);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String key, float value) {
        encodeFloat(this.nativeHandle, key, value);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String key, int value) {
        encodeInt(this.nativeHandle, key, value);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String key, long value) {
        encodeLong(this.nativeHandle, key, value);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String key, @q0 String value) {
        encodeString(this.nativeHandle, key, value);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String key, @q0 Set<String> values) {
        W(key, values);
        return this;
    }

    public float q(String key) {
        return decodeFloat(this.nativeHandle, key, 0.0f);
    }

    public float r(String key, float defaultValue) {
        return decodeFloat(this.nativeHandle, key, defaultValue);
    }

    public native boolean reKey(@q0 String cryptKey);

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String key) {
        S0(key);
        return this;
    }

    public native void removeValuesForKeys(String[] arrKeys);

    public int s(String key) {
        return decodeInt(this.nativeHandle, key, 0);
    }

    public int t(String key, int defaultValue) {
        return decodeInt(this.nativeHandle, key, defaultValue);
    }

    public native void trim();

    public native boolean tryLock();

    public long u(String key) {
        return decodeLong(this.nativeHandle, key, 0L);
    }

    public native void unlock();

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }

    public long v(String key, long defaultValue) {
        return decodeLong(this.nativeHandle, key, defaultValue);
    }

    @q0
    public <T extends Parcelable> T w(String str, Class<T> cls) {
        return (T) x(str, cls, null);
    }

    @q0
    public <T extends Parcelable> T x(String key, Class<T> tClass, @q0 T defaultValue) {
        byte[] bArrDecodeBytes;
        Parcelable.Creator<?> creator;
        if (tClass != null && (bArrDecodeBytes = decodeBytes(this.nativeHandle, key)) != null) {
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.unmarshall(bArrDecodeBytes, 0, bArrDecodeBytes.length);
            parcelObtain.setDataPosition(0);
            try {
                String string = tClass.toString();
                HashMap<String, Parcelable.Creator<?>> map = f95334l;
                synchronized (map) {
                    try {
                        creator = map.get(string);
                        if (creator == null && (creator = (Parcelable.Creator) tClass.getField("CREATOR").get(null)) != null) {
                            map.put(string, creator);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (creator != null) {
                    return (T) creator.createFromParcel(parcelObtain);
                }
                throw new Exception("Parcelable protocol requires a non-null static Parcelable.Creator object called CREATOR on class " + string);
            } catch (Exception e10) {
                U0(d.LevelError, e10.toString());
            } finally {
                parcelObtain.recycle();
            }
        }
        return defaultValue;
    }

    @q0
    public String y(String key) {
        return decodeString(this.nativeHandle, key, null);
    }

    @q0
    public String z(String key, @q0 String defaultValue) {
        return decodeString(this.nativeHandle, key, defaultValue);
    }
}