package com.google.android.libraries.places.widget.internal.placedetails;

import androidx.fragment.app.v0;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzh extends zzi {

    @l
    private final String zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzh(@l String title) {
        super(null);
        Intrinsics.p(title, "title");
        this.zza = title;
    }

    public final boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzh) && Intrinsics.g(this.zza, ((zzh) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    @l
    public final String toString() {
        String str = this.zza;
        return v0.a(new StringBuilder(String.valueOf(str).length() + 20), "SectionTitle(title=", str, ")");
    }

    @l
    public final String zza() {
        return this.zza;
    }
}