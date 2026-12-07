package com.google.android.libraries.places.internal;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.j;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpi {

    @l
    private final Context zza;

    public zzpi(@l Context context) {
        Intrinsics.p(context, "context");
        this.zza = context;
    }

    @m
    public final Object zza(@l Uri uri, @l zzpk zzpkVar, @l Continuation continuation) {
        p pVar = new p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        com.bumptech.glide.request.target.p pVarK1 = ((j) com.bumptech.glide.b.D(this.zza).l().e(uri).r()).k1(zzpkVar);
        Intrinsics.o(pVarK1, "into(...)");
        Object objX = pVar.x();
        return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
    }
}