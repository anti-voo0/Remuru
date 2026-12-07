package com.google.android.libraries.places.internal;

import java.util.Arrays;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcex {
    @JvmStatic
    @l
    public static final zzcey zza(@l String str) {
        Intrinsics.p(str, "<this>");
        zzcey zzceyVar = new zzcey(zzcfn.zzb(str));
        zzceyVar.zzd(str);
        return zzceyVar;
    }

    @JvmStatic
    @l
    public static final zzcey zzb(@l byte... data) {
        Intrinsics.p(data, "data");
        byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
        Intrinsics.o(bArrCopyOf, "copyOf(...)");
        return new zzcey(bArrCopyOf);
    }
}