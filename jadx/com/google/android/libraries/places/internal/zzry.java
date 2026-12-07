package com.google.android.libraries.places.internal;

import android.annotation.SuppressLint;
import java.util.HashMap;
import java.util.Random;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"TikTok.UnpropagatedTraceOnStartActivity"})
public final class zzry {
    public static final /* synthetic */ int zza = 0;

    static {
        Math.abs(new Random().nextInt());
        new HashMap();
    }

    @JvmStatic
    @l
    public static final Runnable zza(@l Runnable runnable) {
        Intrinsics.p(runnable, "runnable");
        return new zzrx(new Ref.ObjectRef(), zzrd.zzb(false), runnable);
    }
}