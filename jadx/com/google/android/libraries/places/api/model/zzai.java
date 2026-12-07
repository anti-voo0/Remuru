package com.google.android.libraries.places.api.model;

import android.net.Uri;
import androidx.annotation.q0;
import androidx.constraintlayout.core.dsl.p;
import androidx.fragment.app.v0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzai extends GenerativeSummary {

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

    zzai(@q0 String str, @q0 String str2, @q0 Uri uri, @q0 String str3, @q0 String str4) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = uri;
        this.zzd = str3;
        this.zze = str4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof GenerativeSummary) {
            GenerativeSummary generativeSummary = (GenerativeSummary) obj;
            String str = this.zza;
            if (str != null ? str.equals(generativeSummary.getOverview()) : generativeSummary.getOverview() == null) {
                String str2 = this.zzb;
                if (str2 != null ? str2.equals(generativeSummary.getOverviewLanguageCode()) : generativeSummary.getOverviewLanguageCode() == null) {
                    Uri uri = this.zzc;
                    if (uri != null ? uri.equals(generativeSummary.getFlagContentUri()) : generativeSummary.getFlagContentUri() == null) {
                        String str3 = this.zzd;
                        if (str3 != null ? str3.equals(generativeSummary.getDisclosureText()) : generativeSummary.getDisclosureText() == null) {
                            String str4 = this.zze;
                            if (str4 != null ? str4.equals(generativeSummary.getDisclosureTextLanguageCode()) : generativeSummary.getDisclosureTextLanguageCode() == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.GenerativeSummary, com.google.android.libraries.places.api.model.zzcb
    @q0
    public final String getDisclosureText() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.model.GenerativeSummary, com.google.android.libraries.places.api.model.zzcb
    @q0
    public final String getDisclosureTextLanguageCode() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.api.model.GenerativeSummary, com.google.android.libraries.places.api.model.zzcb
    @q0
    public final Uri getFlagContentUri() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.model.GenerativeSummary
    @q0
    public final String getOverview() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.GenerativeSummary
    @q0
    public final String getOverviewLanguageCode() {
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
        return iHashCode4 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzc);
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        int length2 = String.valueOf(str2).length();
        int length3 = strValueOf.length();
        String str3 = this.zzd;
        int length4 = String.valueOf(str3).length();
        String str4 = this.zze;
        StringBuilder sb2 = new StringBuilder(length + 50 + length2 + 17 + length3 + 17 + length4 + 29 + String.valueOf(str4).length() + 1);
        p.a(sb2, "GenerativeSummary{overview=", str, ", overviewLanguageCode=", str2);
        p.a(sb2, ", flagContentUri=", strValueOf, ", disclosureText=", str3);
        return v0.a(sb2, ", disclosureTextLanguageCode=", str4, "}");
    }
}