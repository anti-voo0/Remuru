package com.google.android.libraries.places.internal;

import com.google.common.util.concurrent.e1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfb implements e1 {
    final /* synthetic */ zzfc zza;

    zzfb(zzfc zzfcVar) {
        this.zza = zzfcVar;
    }

    @Override // com.google.common.util.concurrent.e1
    public final void onFailure(Throwable throwable) {
        Intrinsics.p(throwable, "throwable");
    }

    @Override // com.google.common.util.concurrent.e1
    public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        zzbhc response = (zzbhc) obj;
        Intrinsics.p(response, "response");
        String strZzc = response.zzc();
        Intrinsics.o(strZzc, "getValidatedNidCookie(...)");
        if (strZzc.length() > 0) {
            zzev zzevVar = this.zza.zzc;
            String strZzc2 = response.zzc();
            Intrinsics.o(strZzc2, "getValidatedNidCookie(...)");
            zzevVar.zzb(strZzc2);
        }
    }
}