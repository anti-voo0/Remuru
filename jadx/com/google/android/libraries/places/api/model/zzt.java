package com.google.android.libraries.places.api.model;

import android.net.Uri;
import androidx.annotation.q0;
import androidx.constraintlayout.core.dsl.p;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzt extends ConsumerAlertDetails {

    @q0
    private final String zza;

    @q0
    private final String zzb;

    @q0
    private final String zzc;

    @q0
    private final Uri zzd;

    zzt(@q0 String str, @q0 String str2, @q0 String str3, @q0 Uri uri) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = uri;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ConsumerAlertDetails) {
            ConsumerAlertDetails consumerAlertDetails = (ConsumerAlertDetails) obj;
            String str = this.zza;
            if (str != null ? str.equals(consumerAlertDetails.getTitle()) : consumerAlertDetails.getTitle() == null) {
                String str2 = this.zzb;
                if (str2 != null ? str2.equals(consumerAlertDetails.getDescription()) : consumerAlertDetails.getDescription() == null) {
                    String str3 = this.zzc;
                    if (str3 != null ? str3.equals(consumerAlertDetails.getAboutLinkTitle()) : consumerAlertDetails.getAboutLinkTitle() == null) {
                        Uri uri = this.zzd;
                        if (uri != null ? uri.equals(consumerAlertDetails.getAboutLinkUri()) : consumerAlertDetails.getAboutLinkUri() == null) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlertDetails
    @q0
    public String getAboutLinkTitle() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlertDetails
    @q0
    public Uri getAboutLinkUri() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlertDetails
    @q0
    public String getDescription() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlertDetails
    @q0
    public String getTitle() {
        return this.zza;
    }

    public final int hashCode() {
        String str = this.zza;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.zzb;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        int i10 = iHashCode ^ 1000003;
        String str3 = this.zzc;
        int iHashCode3 = ((((i10 * 1000003) ^ iHashCode2) * 1000003) ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        Uri uri = this.zzd;
        return iHashCode3 ^ (uri != null ? uri.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzd);
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        int length2 = String.valueOf(str2).length();
        String str3 = this.zzc;
        StringBuilder sb2 = new StringBuilder(length + 41 + length2 + 17 + String.valueOf(str3).length() + 15 + strValueOf.length() + 1);
        p.a(sb2, "ConsumerAlertDetails{title=", str, ", description=", str2);
        p.a(sb2, ", aboutLinkTitle=", str3, ", aboutLinkUri=", strValueOf);
        sb2.append("}");
        return sb2.toString();
    }
}