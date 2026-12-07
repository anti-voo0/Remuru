package com.google.android.libraries.places.api.model;

import android.net.Uri;
import androidx.annotation.g0;
import androidx.annotation.q0;
import androidx.constraintlayout.core.dsl.p;
import androidx.fragment.app.v0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzbb extends PhotoMetadata {
    private final String zza;
    private final int zzb;
    private final int zzc;
    private final String zzd;

    @q0
    private final String zze;

    @q0
    private final AuthorAttributions zzf;

    @q0
    private final Uri zzg;

    zzbb(String str, int i10, int i11, String str2, @q0 String str3, @q0 AuthorAttributions authorAttributions, @q0 Uri uri) {
        if (str == null) {
            throw new NullPointerException("Null attributions");
        }
        this.zza = str;
        this.zzb = i10;
        this.zzc = i11;
        if (str2 == null) {
            throw new NullPointerException("Null photoReference");
        }
        this.zzd = str2;
        this.zze = str3;
        this.zzf = authorAttributions;
        this.zzg = uri;
    }

    public final boolean equals(Object obj) {
        String str;
        AuthorAttributions authorAttributions;
        Uri uri;
        if (obj == this) {
            return true;
        }
        if (obj instanceof PhotoMetadata) {
            PhotoMetadata photoMetadata = (PhotoMetadata) obj;
            if (this.zza.equals(photoMetadata.getAttributions()) && this.zzb == photoMetadata.getHeight() && this.zzc == photoMetadata.getWidth() && this.zzd.equals(photoMetadata.zza()) && ((str = this.zze) != null ? str.equals(photoMetadata.zzb()) : photoMetadata.zzb() == null) && ((authorAttributions = this.zzf) != null ? authorAttributions.equals(photoMetadata.getAuthorAttributions()) : photoMetadata.getAuthorAttributions() == null) && ((uri = this.zzg) != null ? uri.equals(photoMetadata.zzc()) : photoMetadata.zzc() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    public String getAttributions() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    @q0
    public AuthorAttributions getAuthorAttributions() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    @g0(from = 0)
    public int getHeight() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    @g0(from = 0)
    public int getWidth() {
        return this.zzc;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb) * 1000003) ^ this.zzc) * 1000003) ^ this.zzd.hashCode();
        String str = this.zze;
        int iHashCode2 = ((iHashCode * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003;
        AuthorAttributions authorAttributions = this.zzf;
        int iHashCode3 = (iHashCode2 ^ (authorAttributions == null ? 0 : authorAttributions.hashCode())) * 1000003;
        Uri uri = this.zzg;
        return iHashCode3 ^ (uri != null ? uri.hashCode() : 0);
    }

    public final String toString() {
        Uri uri = this.zzg;
        String strValueOf = String.valueOf(this.zzf);
        String strValueOf2 = String.valueOf(uri);
        int i10 = this.zzb;
        int length = String.valueOf(i10).length();
        int i11 = this.zzc;
        int length2 = String.valueOf(i11).length();
        String str = this.zze;
        int length3 = String.valueOf(str).length();
        int length4 = strValueOf.length();
        int length5 = strValueOf2.length();
        String str2 = this.zza;
        int length6 = str2.length() + 36 + length + 8 + length2;
        String str3 = this.zzd;
        StringBuilder sb2 = new StringBuilder(str3.length() + length6 + 17 + 7 + length3 + 21 + length4 + 17 + length5 + 1);
        sb2.append("PhotoMetadata{attributions=");
        sb2.append(str2);
        sb2.append(", height=");
        sb2.append(i10);
        sb2.append(", width=");
        sb2.append(i11);
        sb2.append(", photoReference=");
        sb2.append(str3);
        p.a(sb2, ", name=", str, ", authorAttributions=", strValueOf);
        return v0.a(sb2, ", flagContentUri=", strValueOf2, "}");
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    public final String zza() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    @q0
    public final String zzb() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.api.model.PhotoMetadata
    @q0
    public final Uri zzc() {
        return this.zzg;
    }
}