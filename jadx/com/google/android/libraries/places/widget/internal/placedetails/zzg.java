package com.google.android.libraries.places.widget.internal.placedetails;

import androidx.fragment.app.v0;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzg extends zzi {

    @l
    private final String zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzg(@l String name) {
        super(null);
        Intrinsics.p(name, "name");
        this.zza = name;
    }

    public final boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzg) && Intrinsics.g(this.zza, ((zzg) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    @l
    public final String toString() {
        String str = this.zza;
        return v0.a(new StringBuilder(String.valueOf(str).length() + 14), "Feature(name=", str, ")");
    }

    @l
    public final String zza() {
        return this.zza;
    }
}