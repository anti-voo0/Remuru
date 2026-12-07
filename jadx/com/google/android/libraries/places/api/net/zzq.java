package com.google.android.libraries.places.api.net;

import android.support.v4.media.c;
import androidx.annotation.q0;
import androidx.constraintlayout.core.dsl.p;
import androidx.media3.exoplayer.audio.t0;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.libraries.places.api.model.Place;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzq extends IsOpenRequest {

    @q0
    private final Place zza;

    @q0
    private final String zzb;
    private final long zzc;

    @q0
    private final CancellationToken zzd;

    /* synthetic */ zzq(Place place, String str, long j10, CancellationToken cancellationToken, byte[] bArr) {
        this.zza = place;
        this.zzb = str;
        this.zzc = j10;
        this.zzd = cancellationToken;
    }

    public final boolean equals(Object obj) {
        CancellationToken cancellationToken;
        if (obj == this) {
            return true;
        }
        if (obj instanceof IsOpenRequest) {
            IsOpenRequest isOpenRequest = (IsOpenRequest) obj;
            Place place = this.zza;
            if (place != null ? place.equals(isOpenRequest.getPlace()) : isOpenRequest.getPlace() == null) {
                String str = this.zzb;
                if (str != null ? str.equals(isOpenRequest.getPlaceId()) : isOpenRequest.getPlaceId() == null) {
                    if (this.zzc == isOpenRequest.getUtcTimeMillis() && ((cancellationToken = this.zzd) != null ? cancellationToken.equals(isOpenRequest.getCancellationToken()) : isOpenRequest.getCancellationToken() == null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.net.IsOpenRequest, com.google.android.libraries.places.internal.zzmm
    @q0
    public final CancellationToken getCancellationToken() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.net.IsOpenRequest
    @q0
    public final Place getPlace() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.net.IsOpenRequest
    @q0
    public final String getPlaceId() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.net.IsOpenRequest
    public final long getUtcTimeMillis() {
        return this.zzc;
    }

    public final int hashCode() {
        Place place = this.zza;
        int iHashCode = place == null ? 0 : place.hashCode();
        String str = this.zzb;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        int i10 = iHashCode ^ 1000003;
        long j10 = this.zzc;
        CancellationToken cancellationToken = this.zzd;
        return (((((i10 * 1000003) ^ iHashCode2) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ (cancellationToken != null ? cancellationToken.hashCode() : 0);
    }

    public final String toString() {
        CancellationToken cancellationToken = this.zzd;
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(cancellationToken);
        int length = strValueOf.length();
        String str = this.zzb;
        int length2 = String.valueOf(str).length();
        long j10 = this.zzc;
        StringBuilder sb2 = new StringBuilder(length + 30 + length2 + 16 + String.valueOf(j10).length() + 20 + strValueOf2.length() + 1);
        p.a(sb2, "IsOpenRequest{place=", strValueOf, ", placeId=", str);
        t0.a(sb2, ", utcTimeMillis=", j10, ", cancellationToken=");
        return c.a(sb2, strValueOf2, "}");
    }
}