package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import com.google.common.collect.k6;
import java.util.UUID;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@r5.c
public abstract class zzrv {
    zzrv() {
    }

    public final String toString() {
        return TextUtils.join(" -> ", zza());
    }

    public abstract k6 zza();

    public abstract k6 zzb();

    public abstract UUID zzc();

    public abstract long zzd();
}