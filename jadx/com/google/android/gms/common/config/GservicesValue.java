package com.google.android.gms.common.config;

import android.os.Binder;
import android.os.StrictMode;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import y5.l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public abstract class GservicesValue<T> {
    private static final Object zzc = new Object();

    @o0
    protected final String zza;

    @o0
    protected final Object zzb;

    @q0
    private Object zzd = null;

    protected GservicesValue(@o0 String str, @o0 Object obj) {
        this.zza = str;
        this.zzb = obj;
    }

    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public static boolean isInitialized() {
        synchronized (zzc) {
        }
        return false;
    }

    @o0
    @KeepForSdk
    public static GservicesValue<Float> value(@o0 String str, @o0 Float f10) {
        return new zzd(str, f10);
    }

    @ResultIgnorabilityUnspecified
    @o0
    @KeepForSdk
    public final T get() {
        T t10;
        T t11 = (T) this.zzd;
        if (t11 != null) {
            return t11;
        }
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        Object obj = zzc;
        synchronized (obj) {
        }
        synchronized (obj) {
            try {
            } finally {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            }
        }
        try {
            t10 = (T) zza(this.zza);
        } catch (SecurityException unused) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                t10 = (T) zza(this.zza);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
        return t10;
    }

    @Deprecated
    @l(replacement = "this.get()")
    @o0
    @KeepForSdk
    public final T getBinderSafe() {
        return get();
    }

    @KeepForSdk
    @m1
    public void override(@o0 T t10) {
        this.zzd = t10;
        Object obj = zzc;
        synchronized (obj) {
            synchronized (obj) {
            }
        }
    }

    @KeepForSdk
    @m1
    public void resetOverride() {
        this.zzd = null;
    }

    @o0
    protected abstract Object zza(@o0 String str);

    @o0
    @KeepForSdk
    public static GservicesValue<Integer> value(@o0 String str, @o0 Integer num) {
        return new zzc(str, num);
    }

    @o0
    @KeepForSdk
    public static GservicesValue<Long> value(@o0 String str, @o0 Long l10) {
        return new zzb(str, l10);
    }

    @o0
    @KeepForSdk
    public static GservicesValue<String> value(@o0 String str, @o0 String str2) {
        return new zze(str, str2);
    }

    @o0
    @KeepForSdk
    public static GservicesValue<Boolean> value(@o0 String str, boolean z10) {
        return new zza(str, Boolean.valueOf(z10));
    }
}