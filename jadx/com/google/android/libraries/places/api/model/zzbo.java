package com.google.android.libraries.places.api.model;

import android.net.Uri;
import androidx.annotation.q0;
import androidx.constraintlayout.core.dsl.p;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzbo extends ReviewSummary {

    @q0
    private final String zza;

    @q0
    private final String zzb;

    @q0
    private final Uri zzc;

    @q0
    private final String zzd;

    @q0
    private final String zze;

    @q0
    private final Uri zzf;

    zzbo(@q0 String str, @q0 String str2, @q0 Uri uri, @q0 String str3, @q0 String str4, @q0 Uri uri2) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = uri;
        this.zzd = str3;
        this.zze = str4;
        this.zzf = uri2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReviewSummary) {
            ReviewSummary reviewSummary = (ReviewSummary) obj;
            String str = this.zza;
            if (str != null ? str.equals(reviewSummary.getText()) : reviewSummary.getText() == null) {
                String str2 = this.zzb;
                if (str2 != null ? str2.equals(reviewSummary.getTextLanguageCode()) : reviewSummary.getTextLanguageCode() == null) {
                    Uri uri = this.zzc;
                    if (uri != null ? uri.equals(reviewSummary.getFlagContentUri()) : reviewSummary.getFlagContentUri() == null) {
                        String str3 = this.zzd;
                        if (str3 != null ? str3.equals(reviewSummary.getDisclosureText()) : reviewSummary.getDisclosureText() == null) {
                            String str4 = this.zze;
                            if (str4 != null ? str4.equals(reviewSummary.getDisclosureTextLanguageCode()) : reviewSummary.getDisclosureTextLanguageCode() == null) {
                                Uri uri2 = this.zzf;
                                if (uri2 != null ? uri2.equals(reviewSummary.getReviewsUri()) : reviewSummary.getReviewsUri() == null) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.ReviewSummary, com.google.android.libraries.places.api.model.zzcb
    @q0
    public final String getDisclosureText() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.model.ReviewSummary, com.google.android.libraries.places.api.model.zzcb
    @q0
    public final String getDisclosureTextLanguageCode() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.api.model.ReviewSummary, com.google.android.libraries.places.api.model.zzcb
    @q0
    public final Uri getFlagContentUri() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.model.ReviewSummary
    @q0
    public final Uri getReviewsUri() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.api.model.ReviewSummary
    @q0
    public final String getText() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.ReviewSummary
    @q0
    public final String getTextLanguageCode() {
        return this.zzb;
    }

    public final int hashCode() {
        String str = this.zza;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.zzb;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        int i10 = iHashCode ^ 1000003;
        Uri uri = this.zzc;
        int iHashCode3 = ((((i10 * 1000003) ^ iHashCode2) * 1000003) ^ (uri == null ? 0 : uri.hashCode())) * 1000003;
        String str3 = this.zzd;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.zze;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        Uri uri2 = this.zzf;
        return iHashCode5 ^ (uri2 != null ? uri2.hashCode() : 0);
    }

    public final String toString() {
        Uri uri = this.zzf;
        String strValueOf = String.valueOf(this.zzc);
        String strValueOf2 = String.valueOf(uri);
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        int length2 = String.valueOf(str2).length();
        int length3 = strValueOf.length();
        String str3 = this.zzd;
        int length4 = String.valueOf(str3).length();
        String str4 = this.zze;
        StringBuilder sb2 = new StringBuilder(length + 38 + length2 + 17 + length3 + 17 + length4 + 29 + String.valueOf(str4).length() + 13 + strValueOf2.length() + 1);
        p.a(sb2, "ReviewSummary{text=", str, ", textLanguageCode=", str2);
        p.a(sb2, ", flagContentUri=", strValueOf, ", disclosureText=", str3);
        p.a(sb2, ", disclosureTextLanguageCode=", str4, ", reviewsUri=", strValueOf2);
        sb2.append("}");
        return sb2.toString();
    }
}