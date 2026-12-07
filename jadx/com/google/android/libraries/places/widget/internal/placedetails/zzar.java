package com.google.android.libraries.places.widget.internal.placedetails;

import android.net.Uri;
import android.widget.ImageView;
import com.google.android.libraries.places.internal.zzpi;
import com.google.android.libraries.places.internal.zzpk;
import com.google.android.libraries.places.internal.zzpp;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzar extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zzas zzb;
    final /* synthetic */ zzbq zzc;
    final /* synthetic */ ImageView zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzar(zzas zzasVar, zzbq zzbqVar, ImageView imageView, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzasVar;
        this.zzc = zzbqVar;
        this.zzd = imageView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzar(this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzar) create((r0) obj, (Continuation) obj2)).invokeSuspend(Unit.f107790a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.zza;
        ResultKt.n(obj);
        if (i10 == 0) {
            final zzas zzasVar = this.zzb;
            zzpp zzppVar = zzasVar.zzb;
            if (zzppVar != null) {
                zzbq zzbqVar = this.zzc;
                zzpi zzpiVarZze = zzppVar.zze();
                Uri uriZza = ((zzbm) zzbqVar).zza();
                final ImageView imageView = this.zzd;
                Intrinsics.m(imageView);
                zzpk zzpkVar = new zzpk(imageView, new Function1() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzaq
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Object invoke(Object obj2) {
                        zzas zzasVar2 = zzasVar;
                        ImageView imageView2 = imageView;
                        Intrinsics.m(imageView2);
                        zzasVar2.zzg(imageView2);
                        return Unit.f107790a;
                    }
                });
                this.zza = 1;
                if (zzpiVarZze.zza(uriZza, zzpkVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        }
        return Unit.f107790a;
    }
}