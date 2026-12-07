package com.google.android.libraries.places.internal;

import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public enum zzbnd {
    OK(0),
    CANCELLED(1),
    UNKNOWN(2),
    INVALID_ARGUMENT(3),
    DEADLINE_EXCEEDED(4),
    NOT_FOUND(5),
    ALREADY_EXISTS(6),
    PERMISSION_DENIED(7),
    RESOURCE_EXHAUSTED(8),
    FAILED_PRECONDITION(9),
    ABORTED(10),
    OUT_OF_RANGE(11),
    UNIMPLEMENTED(12),
    INTERNAL(13),
    UNAVAILABLE(14),
    DATA_LOSS(15),
    UNAUTHENTICATED(16);

    private final int zzr;
    private final byte[] zzs;

    zzbnd(int i10) {
        this.zzr = i10;
        this.zzs = Integer.toString(i10).getBytes(StandardCharsets.US_ASCII);
    }

    public final int zza() {
        return this.zzr;
    }

    public final zzbng zzb() {
        return (zzbng) zzbng.zzl.get(this.zzr);
    }

    final /* synthetic */ byte[] zzc() {
        return this.zzs;
    }
}