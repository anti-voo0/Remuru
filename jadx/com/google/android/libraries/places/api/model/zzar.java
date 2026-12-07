package com.google.android.libraries.places.api.model;

import android.net.Uri;
import androidx.annotation.q0;
import androidx.constraintlayout.core.dsl.p;
import androidx.fragment.app.v0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzar extends NeighborhoodSummary {

    @q0
    private final ContentBlock zza;

    @q0
    private final ContentBlock zzb;

    @q0
    private final Uri zzc;

    @q0
    private final String zzd;

    @q0
    private final String zze;

    zzar(@q0 ContentBlock contentBlock, @q0 ContentBlock contentBlock2, @q0 Uri uri, @q0 String str, @q0 String str2) {
        this.zza = contentBlock;
        this.zzb = contentBlock2;
        this.zzc = uri;
        this.zzd = str;
        this.zze = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof NeighborhoodSummary) {
            NeighborhoodSummary neighborhoodSummary = (NeighborhoodSummary) obj;
            ContentBlock contentBlock = this.zza;
            if (contentBlock != null ? contentBlock.equals(neighborhoodSummary.getOverview()) : neighborhoodSummary.getOverview() == null) {
                ContentBlock contentBlock2 = this.zzb;
                if (contentBlock2 != null ? contentBlock2.equals(neighborhoodSummary.getDescription()) : neighborhoodSummary.getDescription() == null) {
                    Uri uri = this.zzc;
                    if (uri != null ? uri.equals(neighborhoodSummary.getFlagContentUri()) : neighborhoodSummary.getFlagContentUri() == null) {
                        String str = this.zzd;
                        if (str != null ? str.equals(neighborhoodSummary.getDisclosureText()) : neighborhoodSummary.getDisclosureText() == null) {
                            String str2 = this.zze;
                            if (str2 != null ? str2.equals(neighborhoodSummary.getDisclosureTextLanguageCode()) : neighborhoodSummary.getDisclosureTextLanguageCode() == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.NeighborhoodSummary
    @q0
    public final ContentBlock getDescription() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.NeighborhoodSummary, com.google.android.libraries.places.api.model.zzcb
    @q0
    public final String getDisclosureText() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.model.NeighborhoodSummary, com.google.android.libraries.places.api.model.zzcb
    @q0
    public final String getDisclosureTextLanguageCode() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.api.model.NeighborhoodSummary, com.google.android.libraries.places.api.model.zzcb
    @q0
    public final Uri getFlagContentUri() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.model.NeighborhoodSummary
    @q0
    public final ContentBlock getOverview() {
        return this.zza;
    }

    public final int hashCode() {
        ContentBlock contentBlock = this.zza;
        int iHashCode = contentBlock == null ? 0 : contentBlock.hashCode();
        ContentBlock contentBlock2 = this.zzb;
        int iHashCode2 = contentBlock2 == null ? 0 : contentBlock2.hashCode();
        int i10 = iHashCode ^ 1000003;
        Uri uri = this.zzc;
        int iHashCode3 = ((((i10 * 1000003) ^ iHashCode2) * 1000003) ^ (uri == null ? 0 : uri.hashCode())) * 1000003;
        String str = this.zzd;
        int iHashCode4 = (iHashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.zze;
        return iHashCode4 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        Uri uri = this.zzc;
        ContentBlock contentBlock = this.zzb;
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(contentBlock);
        String strValueOf3 = String.valueOf(uri);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        int length3 = strValueOf3.length();
        String str = this.zzd;
        int length4 = String.valueOf(str).length();
        String str2 = this.zze;
        StringBuilder sb2 = new StringBuilder(length + 43 + length2 + 17 + length3 + 17 + length4 + 29 + String.valueOf(str2).length() + 1);
        p.a(sb2, "NeighborhoodSummary{overview=", strValueOf, ", description=", strValueOf2);
        p.a(sb2, ", flagContentUri=", strValueOf3, ", disclosureText=", str);
        return v0.a(sb2, ", disclosureTextLanguageCode=", str2, "}");
    }
}