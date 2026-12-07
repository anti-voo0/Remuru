package com.google.android.libraries.places.api.model;

import androidx.annotation.q0;
import androidx.constraintlayout.core.dsl.p;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzbi extends zzga {

    @q0
    private final Money zza;

    @q0
    private final Money zzb;

    zzbi(@q0 Money money, @q0 Money money2) {
        this.zza = money;
        this.zzb = money2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzga) {
            zzga zzgaVar = (zzga) obj;
            Money money = this.zza;
            if (money != null ? money.equals(zzgaVar.zza()) : zzgaVar.zza() == null) {
                Money money2 = this.zzb;
                if (money2 != null ? money2.equals(zzgaVar.zzb()) : zzgaVar.zzb() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Money money = this.zza;
        int iHashCode = money == null ? 0 : money.hashCode();
        Money money2 = this.zzb;
        return ((iHashCode ^ 1000003) * 1000003) ^ (money2 != null ? money2.hashCode() : 0);
    }

    public final String toString() {
        Money money = this.zzb;
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(money);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 33 + strValueOf2.length() + 1);
        p.a(sb2, "PriceRange{startPrice=", strValueOf, ", endPrice=", strValueOf2);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // com.google.android.libraries.places.api.model.zzga
    @q0
    public final Money zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.zzga
    @q0
    public final Money zzb() {
        return this.zzb;
    }
}