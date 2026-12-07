package com.google.android.libraries.places.widget.internal.placedetails;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.libraries.places.internal.zzpi;
import com.google.android.libraries.places.internal.zzpk;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzch extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzf = 0;
    int zza;
    final /* synthetic */ zzci zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzcf zzd;
    final /* synthetic */ Drawable zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzch(zzci zzciVar, String str, zzcf zzcfVar, Drawable drawable, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzciVar;
        this.zzc = str;
        this.zzd = zzcfVar;
        this.zze = drawable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzch(this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzch) create((r0) obj, (Continuation) obj2)).invokeSuspend(Unit.f107790a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzpi zzpiVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.zza;
        ResultKt.n(obj);
        if (i10 == 0 && (zzpiVar = this.zzb.zzg) != null) {
            String str = this.zzc;
            final zzcf zzcfVar = this.zzd;
            final Drawable drawable = this.zze;
            Uri uri = Uri.parse(str);
            zzpk zzpkVar = new zzpk(zzcfVar.zzb(), new Function1() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzcg
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj2) {
                    zzcfVar.zzb().setImageDrawable(drawable);
                    return Unit.f107790a;
                }
            });
            this.zza = 1;
            if (zzpiVar.zza(uri, zzpkVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f107790a;
    }
}