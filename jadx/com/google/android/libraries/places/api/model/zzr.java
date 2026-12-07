package com.google.android.libraries.places.api.model;

import androidx.annotation.q0;
import androidx.constraintlayout.core.dsl.p;
import androidx.fragment.app.v0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzr extends ConsumerAlert {

    @q0
    private final String zza;

    @q0
    private final ConsumerAlertDetails zzb;

    @q0
    private final String zzc;

    zzr(@q0 String str, @q0 ConsumerAlertDetails consumerAlertDetails, @q0 String str2) {
        this.zza = str;
        this.zzb = consumerAlertDetails;
        this.zzc = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ConsumerAlert) {
            ConsumerAlert consumerAlert = (ConsumerAlert) obj;
            String str = this.zza;
            if (str != null ? str.equals(consumerAlert.getOverview()) : consumerAlert.getOverview() == null) {
                ConsumerAlertDetails consumerAlertDetails = this.zzb;
                if (consumerAlertDetails != null ? consumerAlertDetails.equals(consumerAlert.getDetails()) : consumerAlert.getDetails() == null) {
                    String str2 = this.zzc;
                    if (str2 != null ? str2.equals(consumerAlert.getLanguageCode()) : consumerAlert.getLanguageCode() == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlert
    @q0
    public ConsumerAlertDetails getDetails() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlert
    @q0
    public String getLanguageCode() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlert
    @q0
    public String getOverview() {
        return this.zza;
    }

    public final int hashCode() {
        String str = this.zza;
        int iHashCode = str == null ? 0 : str.hashCode();
        ConsumerAlertDetails consumerAlertDetails = this.zzb;
        int iHashCode2 = consumerAlertDetails == null ? 0 : consumerAlertDetails.hashCode();
        int i10 = iHashCode ^ 1000003;
        String str2 = this.zzc;
        return (((i10 * 1000003) ^ iHashCode2) * 1000003) ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzb);
        String str = this.zza;
        int length = String.valueOf(str).length();
        int length2 = strValueOf.length();
        String str2 = this.zzc;
        StringBuilder sb2 = new StringBuilder(length + 33 + length2 + 15 + String.valueOf(str2).length() + 1);
        p.a(sb2, "ConsumerAlert{overview=", str, ", details=", strValueOf);
        return v0.a(sb2, ", languageCode=", str2, "}");
    }
}