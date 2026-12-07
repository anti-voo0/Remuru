package com.google.android.gms.common.internal;

import android.util.Log;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.gms.common.annotation.KeepForSdk;
import y5.h;
import y5.i;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public final class GmsLogger {
    private final String zza;

    @q0
    private final String zzb;

    @KeepForSdk
    public GmsLogger(@o0 String str) {
        this(str, null);
    }

    private final String zza(String str) {
        String str2 = this.zzb;
        return str2 == null ? str : str2.concat(str);
    }

    @h
    private final String zzb(String str, Object... objArr) {
        String str2 = this.zzb;
        String str3 = String.format(str, objArr);
        return str2 == null ? str3 : str2.concat(str3);
    }

    @KeepForSdk
    public boolean canLog(int i10) {
        return Log.isLoggable(this.zza, i10);
    }

    @KeepForSdk
    public boolean canLogPii() {
        return false;
    }

    @KeepForSdk
    public void d(@o0 String str, @o0 String str2) {
        if (canLog(3)) {
            zza(str2);
        }
    }

    @KeepForSdk
    public void e(@o0 String str, @o0 String str2) {
        if (canLog(6)) {
            zza(str2);
        }
    }

    @h
    @KeepForSdk
    public void efmt(@o0 String str, @o0 @i String str2, @o0 Object... objArr) {
        if (canLog(6)) {
            zzb(str2, objArr);
        }
    }

    @KeepForSdk
    public void i(@o0 String str, @o0 String str2) {
        if (canLog(4)) {
            zza(str2);
        }
    }

    @KeepForSdk
    public void pii(@o0 String str, @o0 String str2) {
    }

    @KeepForSdk
    public void v(@o0 String str, @o0 String str2) {
        if (canLog(2)) {
            zza(str2);
        }
    }

    @KeepForSdk
    public void w(@o0 String str, @o0 String str2) {
        if (canLog(5)) {
            zza(str2);
        }
    }

    @h
    @KeepForSdk
    public void wfmt(@o0 String str, @o0 @i String str2, @o0 Object... objArr) {
        if (canLog(5)) {
            zzb(str2, objArr);
        }
    }

    @KeepForSdk
    public void wtf(@o0 String str, @o0 String str2, @o0 Throwable th) {
        if (canLog(7)) {
            zza(str2);
            Log.wtf(str, zza(str2), th);
        }
    }

    @KeepForSdk
    public GmsLogger(@o0 String str, @q0 String str2) {
        Preconditions.checkNotNull(str, "log tag cannot be null");
        Preconditions.checkArgument(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.zza = str;
        this.zzb = (str2 == null || str2.length() <= 0) ? null : str2;
    }

    @KeepForSdk
    public void pii(@o0 String str, @o0 String str2, @o0 Throwable th) {
    }

    @KeepForSdk
    public void d(@o0 String str, @o0 String str2, @o0 Throwable th) {
        if (canLog(3)) {
            zza(str2);
        }
    }

    @KeepForSdk
    public void e(@o0 String str, @o0 String str2, @o0 Throwable th) {
        if (canLog(6)) {
            zza(str2);
        }
    }

    @KeepForSdk
    public void i(@o0 String str, @o0 String str2, @o0 Throwable th) {
        if (canLog(4)) {
            zza(str2);
        }
    }

    @KeepForSdk
    public void v(@o0 String str, @o0 String str2, @o0 Throwable th) {
        if (canLog(2)) {
            zza(str2);
        }
    }

    @KeepForSdk
    public void w(@o0 String str, @o0 String str2, @o0 Throwable th) {
        if (canLog(5)) {
            zza(str2);
        }
    }
}