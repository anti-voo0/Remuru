package com.google.android.libraries.places.api.model;

import androidx.constraintlayout.core.dsl.p;
import com.google.android.libraries.places.api.model.Place;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzax extends PaymentOptions {
    private final Place.BooleanPlaceAttributeValue zza;
    private final Place.BooleanPlaceAttributeValue zzb;
    private final Place.BooleanPlaceAttributeValue zzc;
    private final Place.BooleanPlaceAttributeValue zzd;

    zzax(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue2, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue3, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue4) {
        if (booleanPlaceAttributeValue == null) {
            throw new NullPointerException("Null acceptsCreditCards");
        }
        this.zza = booleanPlaceAttributeValue;
        if (booleanPlaceAttributeValue2 == null) {
            throw new NullPointerException("Null acceptsDebitCards");
        }
        this.zzb = booleanPlaceAttributeValue2;
        if (booleanPlaceAttributeValue3 == null) {
            throw new NullPointerException("Null acceptsCashOnly");
        }
        this.zzc = booleanPlaceAttributeValue3;
        if (booleanPlaceAttributeValue4 == null) {
            throw new NullPointerException("Null acceptsNfc");
        }
        this.zzd = booleanPlaceAttributeValue4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof PaymentOptions) {
            PaymentOptions paymentOptions = (PaymentOptions) obj;
            if (this.zza.equals(paymentOptions.getAcceptsCreditCards()) && this.zzb.equals(paymentOptions.getAcceptsDebitCards()) && this.zzc.equals(paymentOptions.getAcceptsCashOnly()) && this.zzd.equals(paymentOptions.getAcceptsNfc())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.PaymentOptions
    public final Place.BooleanPlaceAttributeValue getAcceptsCashOnly() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.model.PaymentOptions
    public final Place.BooleanPlaceAttributeValue getAcceptsCreditCards() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.PaymentOptions
    public final Place.BooleanPlaceAttributeValue getAcceptsDebitCards() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.PaymentOptions
    public final Place.BooleanPlaceAttributeValue getAcceptsNfc() {
        return this.zzd;
    }

    public final int hashCode() {
        return ((((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode()) * 1000003) ^ this.zzc.hashCode()) * 1000003) ^ this.zzd.hashCode();
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        String string2 = this.zzb.toString();
        int length2 = string2.length();
        String string3 = this.zzc.toString();
        int length3 = string3.length();
        String string4 = this.zzd.toString();
        StringBuilder sb2 = new StringBuilder(length + 54 + length2 + 18 + length3 + 13 + string4.length() + 1);
        p.a(sb2, "PaymentOptions{acceptsCreditCards=", string, ", acceptsDebitCards=", string2);
        p.a(sb2, ", acceptsCashOnly=", string3, ", acceptsNfc=", string4);
        sb2.append("}");
        return sb2.toString();
    }
}