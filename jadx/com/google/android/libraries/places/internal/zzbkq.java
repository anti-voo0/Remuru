package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.concurrent.atomic.AtomicLong;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbkq {
    private static final AtomicLong zza = new AtomicLong();
    private final String zzb;

    @h
    private final String zzc;
    private final long zzd;

    zzbkq(String str, String str2, long j10) {
        j0.F(str, "typeName");
        j0.e(!str.isEmpty(), "empty type");
        this.zzb = str;
        this.zzc = str2;
        this.zzd = j10;
    }

    public static zzbkq zza(Class cls, @h String str) {
        j0.F(cls, "type");
        String simpleName = cls.getSimpleName();
        if (simpleName.isEmpty()) {
            simpleName = cls.getName().substring(cls.getPackage().getName().length() + 1);
        }
        return zzb(simpleName, str);
    }

    public static zzbkq zzb(String str, @h String str2) {
        return new zzbkq(str, str2, zza.incrementAndGet());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        String str = this.zzb;
        int length = String.valueOf(str).length();
        long j10 = this.zzd;
        StringBuilder sb3 = new StringBuilder(length + 1 + String.valueOf(j10).length() + 1);
        sb3.append(str);
        sb3.append("<");
        sb3.append(j10);
        sb3.append(">");
        sb2.append(sb3.toString());
        String str2 = this.zzc;
        if (str2 != null) {
            sb2.append(": (");
            sb2.append(str2);
            sb2.append(')');
        }
        return sb2.toString();
    }

    public final long zzc() {
        return this.zzd;
    }
}