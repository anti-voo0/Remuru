package com.google.android.libraries.places.api.model;

import android.net.Uri;
import androidx.annotation.q0;
import androidx.constraintlayout.core.dsl.p;
import androidx.fragment.app.v0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzac extends EvChargeAmenitySummary {
    private final ContentBlock zza;

    @q0
    private final ContentBlock zzb;

    @q0
    private final ContentBlock zzc;

    @q0
    private final ContentBlock zzd;

    @q0
    private final Uri zze;

    @q0
    private final String zzf;

    @q0
    private final String zzg;

    zzac(ContentBlock contentBlock, @q0 ContentBlock contentBlock2, @q0 ContentBlock contentBlock3, @q0 ContentBlock contentBlock4, @q0 Uri uri, @q0 String str, @q0 String str2) {
        if (contentBlock == null) {
            throw new NullPointerException("Null overview");
        }
        this.zza = contentBlock;
        this.zzb = contentBlock2;
        this.zzc = contentBlock3;
        this.zzd = contentBlock4;
        this.zze = uri;
        this.zzf = str;
        this.zzg = str2;
    }

    public final boolean equals(Object obj) {
        ContentBlock contentBlock;
        ContentBlock contentBlock2;
        ContentBlock contentBlock3;
        Uri uri;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof EvChargeAmenitySummary) {
            EvChargeAmenitySummary evChargeAmenitySummary = (EvChargeAmenitySummary) obj;
            if (this.zza.equals(evChargeAmenitySummary.getOverview()) && ((contentBlock = this.zzb) != null ? contentBlock.equals(evChargeAmenitySummary.getCoffee()) : evChargeAmenitySummary.getCoffee() == null) && ((contentBlock2 = this.zzc) != null ? contentBlock2.equals(evChargeAmenitySummary.getRestaurant()) : evChargeAmenitySummary.getRestaurant() == null) && ((contentBlock3 = this.zzd) != null ? contentBlock3.equals(evChargeAmenitySummary.getStore()) : evChargeAmenitySummary.getStore() == null) && ((uri = this.zze) != null ? uri.equals(evChargeAmenitySummary.getFlagContentUri()) : evChargeAmenitySummary.getFlagContentUri() == null) && ((str = this.zzf) != null ? str.equals(evChargeAmenitySummary.getDisclosureText()) : evChargeAmenitySummary.getDisclosureText() == null) && ((str2 = this.zzg) != null ? str2.equals(evChargeAmenitySummary.getDisclosureTextLanguageCode()) : evChargeAmenitySummary.getDisclosureTextLanguageCode() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.EvChargeAmenitySummary
    @q0
    public final ContentBlock getCoffee() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.EvChargeAmenitySummary, com.google.android.libraries.places.api.model.zzcb
    @q0
    public final String getDisclosureText() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.api.model.EvChargeAmenitySummary, com.google.android.libraries.places.api.model.zzcb
    @q0
    public final String getDisclosureTextLanguageCode() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.places.api.model.EvChargeAmenitySummary, com.google.android.libraries.places.api.model.zzcb
    @q0
    public final Uri getFlagContentUri() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.api.model.EvChargeAmenitySummary
    public final ContentBlock getOverview() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.EvChargeAmenitySummary
    @q0
    public final ContentBlock getRestaurant() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.model.EvChargeAmenitySummary
    @q0
    public final ContentBlock getStore() {
        return this.zzd;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        ContentBlock contentBlock = this.zzb;
        int iHashCode2 = ((iHashCode * 1000003) ^ (contentBlock == null ? 0 : contentBlock.hashCode())) * 1000003;
        ContentBlock contentBlock2 = this.zzc;
        int iHashCode3 = (iHashCode2 ^ (contentBlock2 == null ? 0 : contentBlock2.hashCode())) * 1000003;
        ContentBlock contentBlock3 = this.zzd;
        int iHashCode4 = (iHashCode3 ^ (contentBlock3 == null ? 0 : contentBlock3.hashCode())) * 1000003;
        Uri uri = this.zze;
        int iHashCode5 = (iHashCode4 ^ (uri == null ? 0 : uri.hashCode())) * 1000003;
        String str = this.zzf;
        int iHashCode6 = (iHashCode5 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.zzg;
        return iHashCode6 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        Uri uri = this.zze;
        ContentBlock contentBlock = this.zzd;
        ContentBlock contentBlock2 = this.zzc;
        String strValueOf = String.valueOf(this.zzb);
        String strValueOf2 = String.valueOf(contentBlock2);
        String strValueOf3 = String.valueOf(contentBlock);
        String strValueOf4 = String.valueOf(uri);
        int length2 = strValueOf.length();
        int length3 = strValueOf2.length();
        int length4 = strValueOf3.length();
        int length5 = strValueOf4.length();
        String str = this.zzf;
        int length6 = String.valueOf(str).length();
        String str2 = this.zzg;
        StringBuilder sb2 = new StringBuilder(length + 41 + length2 + 13 + length3 + 8 + length4 + 17 + length5 + 17 + length6 + 29 + String.valueOf(str2).length() + 1);
        p.a(sb2, "EvChargeAmenitySummary{overview=", string, ", coffee=", strValueOf);
        p.a(sb2, ", restaurant=", strValueOf2, ", store=", strValueOf3);
        p.a(sb2, ", flagContentUri=", strValueOf4, ", disclosureText=", str);
        return v0.a(sb2, ", disclosureTextLanguageCode=", str2, "}");
    }
}