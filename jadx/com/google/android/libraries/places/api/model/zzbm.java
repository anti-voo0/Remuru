package com.google.android.libraries.places.api.model;

import android.net.Uri;
import androidx.annotation.q0;
import androidx.constraintlayout.core.dsl.p;
import androidx.fragment.app.v0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzbm extends Review {

    @q0
    private final String zza;

    @q0
    private final String zzb;

    @q0
    private final String zzc;

    @q0
    private final String zzd;

    @q0
    private final String zze;
    private final Double zzf;
    private final AuthorAttribution zzg;
    private final String zzh;

    @q0
    private final String zzi;

    @q0
    private final Uri zzj;

    @q0
    private final LocalDate zzk;

    zzbm(@q0 String str, @q0 String str2, @q0 String str3, @q0 String str4, @q0 String str5, Double d10, AuthorAttribution authorAttribution, String str6, @q0 String str7, @q0 Uri uri, @q0 LocalDate localDate) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = str4;
        this.zze = str5;
        this.zzf = d10;
        if (authorAttribution == null) {
            throw new NullPointerException("Null authorAttribution");
        }
        this.zzg = authorAttribution;
        if (str6 == null) {
            throw new NullPointerException("Null attribution");
        }
        this.zzh = str6;
        this.zzi = str7;
        this.zzj = uri;
        this.zzk = localDate;
    }

    public final boolean equals(Object obj) {
        String str;
        Uri uri;
        LocalDate localDate;
        if (obj == this) {
            return true;
        }
        if (obj instanceof Review) {
            Review review = (Review) obj;
            String str2 = this.zza;
            if (str2 != null ? str2.equals(review.getRelativePublishTimeDescription()) : review.getRelativePublishTimeDescription() == null) {
                String str3 = this.zzb;
                if (str3 != null ? str3.equals(review.getText()) : review.getText() == null) {
                    String str4 = this.zzc;
                    if (str4 != null ? str4.equals(review.getTextLanguageCode()) : review.getTextLanguageCode() == null) {
                        String str5 = this.zzd;
                        if (str5 != null ? str5.equals(review.getOriginalText()) : review.getOriginalText() == null) {
                            String str6 = this.zze;
                            if (str6 != null ? str6.equals(review.getOriginalTextLanguageCode()) : review.getOriginalTextLanguageCode() == null) {
                                if (this.zzf.equals(review.getRating()) && this.zzg.equals(review.getAuthorAttribution()) && this.zzh.equals(review.getAttribution()) && ((str = this.zzi) != null ? str.equals(review.getPublishTime()) : review.getPublishTime() == null) && ((uri = this.zzj) != null ? uri.equals(review.getFlagContentUri()) : review.getFlagContentUri() == null) && ((localDate = this.zzk) != null ? localDate.equals(review.getVisitDate()) : review.getVisitDate() == null)) {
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

    @Override // com.google.android.libraries.places.api.model.Review
    public final String getAttribution() {
        return this.zzh;
    }

    @Override // com.google.android.libraries.places.api.model.Review
    public final AuthorAttribution getAuthorAttribution() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.places.api.model.Review
    @q0
    public final Uri getFlagContentUri() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.places.api.model.Review
    @q0
    public final String getOriginalText() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.model.Review
    @q0
    public final String getOriginalTextLanguageCode() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.api.model.Review
    @q0
    public final String getPublishTime() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.places.api.model.Review
    public final Double getRating() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.api.model.Review
    @q0
    public final String getRelativePublishTimeDescription() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.Review
    @q0
    public final String getText() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.Review
    @q0
    public final String getTextLanguageCode() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.model.Review
    @q0
    public final LocalDate getVisitDate() {
        return this.zzk;
    }

    public final int hashCode() {
        String str = this.zza;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.zzb;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        int i10 = iHashCode ^ 1000003;
        String str3 = this.zzc;
        int iHashCode3 = ((((i10 * 1000003) ^ iHashCode2) * 1000003) ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.zzd;
        int iHashCode4 = (iHashCode3 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.zze;
        int iHashCode5 = (((((((iHashCode4 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003) ^ this.zzf.hashCode()) * 1000003) ^ this.zzg.hashCode()) * 1000003) ^ this.zzh.hashCode()) * 1000003;
        String str6 = this.zzi;
        int iHashCode6 = (iHashCode5 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        Uri uri = this.zzj;
        int iHashCode7 = (iHashCode6 ^ (uri == null ? 0 : uri.hashCode())) * 1000003;
        LocalDate localDate = this.zzk;
        return iHashCode7 ^ (localDate != null ? localDate.hashCode() : 0);
    }

    public final String toString() {
        LocalDate localDate = this.zzk;
        Uri uri = this.zzj;
        String string = this.zzg.toString();
        String strValueOf = String.valueOf(uri);
        String strValueOf2 = String.valueOf(localDate);
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        int length2 = String.valueOf(str2).length();
        String str3 = this.zzc;
        int length3 = String.valueOf(str3).length();
        String str4 = this.zzd;
        int length4 = String.valueOf(str4).length();
        String str5 = this.zze;
        int length5 = String.valueOf(str5).length();
        Double d10 = this.zzf;
        int length6 = d10.toString().length();
        int length7 = string.length();
        String str6 = this.zzi;
        int length8 = String.valueOf(str6).length();
        int length9 = strValueOf.length();
        int length10 = strValueOf2.length();
        int i10 = length + 45 + length2 + 19 + length3 + 15 + length4 + 27 + length5 + 9 + length6 + 20 + length7;
        String str7 = this.zzh;
        StringBuilder sb2 = new StringBuilder(str7.length() + i10 + 14 + 14 + length8 + 17 + length9 + 12 + length10 + 1);
        p.a(sb2, "Review{relativePublishTimeDescription=", str, ", text=", str2);
        p.a(sb2, ", textLanguageCode=", str3, ", originalText=", str4);
        sb2.append(", originalTextLanguageCode=");
        sb2.append(str5);
        sb2.append(", rating=");
        sb2.append(d10);
        p.a(sb2, ", authorAttribution=", string, ", attribution=", str7);
        p.a(sb2, ", publishTime=", str6, ", flagContentUri=", strValueOf);
        return v0.a(sb2, ", visitDate=", strValueOf2, "}");
    }
}