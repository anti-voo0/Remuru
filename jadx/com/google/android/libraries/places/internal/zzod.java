package com.google.android.libraries.places.internal;

import androidx.lifecycle.g2;
import androidx.lifecycle.k2;
import com.google.common.base.j0;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzod implements k2.c {
    private final zznt zza;
    private final zzoi zzb;
    private final zzpq zzc;

    public zzod(zznt zzntVar, zzoi zzoiVar, zzpq zzpqVar) {
        this.zza = zzntVar;
        this.zzb = zzoiVar;
        this.zzc = zzpqVar;
    }

    @Override // androidx.lifecycle.k2.c
    public final g2 create(Class cls) {
        j0.e(cls == zzoe.class, "This factory can only be used to instantiate its enclosing class.");
        return new zzoe(this.zza, this.zzb, this.zzc, null);
    }

    @Override // androidx.lifecycle.k2.c
    public final g2 create(Class cls, x2.a aVar) {
        return create(cls);
    }

    @Override // androidx.lifecycle.k2.c
    public final g2 create(KClass kClass, x2.a aVar) {
        return create(JvmClassMappingKt.e(kClass));
    }
}