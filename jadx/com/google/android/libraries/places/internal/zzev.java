package com.google.android.libraries.places.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.common.base.t;
import com.google.common.util.concurrent.h1;
import com.google.common.util.concurrent.t1;
import com.google.common.util.concurrent.x1;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzev {

    @l
    private final Context zza;

    @l
    private final x1 zzb;

    @l
    private final t1 zzc;

    public zzev(@l Context context, @l x1 backgroundExecutorService) {
        Intrinsics.p(context, "context");
        Intrinsics.p(backgroundExecutorService, "backgroundExecutorService");
        this.zza = context;
        this.zzb = backgroundExecutorService;
        t1 t1VarSubmit = backgroundExecutorService.submit(new Callable() { // from class: com.google.android.libraries.places.internal.zzeu
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zza.getSharedPreferences("com.google.geo_sdk.PREFERENCES_FILE", 0);
            }
        });
        Intrinsics.o(t1VarSubmit, "submit(...)");
        this.zzc = t1VarSubmit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String zzf(SharedPreferences sharedPreferences) {
        Intrinsics.p(sharedPreferences, "sharedPreferences");
        String string = sharedPreferences.getString("zb", "");
        return string == null ? "" : string;
    }

    @l
    public final t1 zza() {
        final zzeq zzeqVar = zzeq.zza;
        return h1.z(this.zzc, new t() { // from class: com.google.android.libraries.places.internal.zzer
            @Override // com.google.common.base.t
            public final /* synthetic */ Object apply(Object obj) {
                Function1 function1 = zzeqVar;
                return zzev.zzf((SharedPreferences) obj);
            }
        }, this.zzb);
    }

    public final void zzb(@l final String zwiebackCookie) {
        Intrinsics.p(zwiebackCookie, "zwiebackCookie");
        final Function1 function1 = new Function1() { // from class: com.google.android.libraries.places.internal.zzes
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SharedPreferences.Editor editorPutString;
                SharedPreferences sharedPreferences = (SharedPreferences) obj;
                Intrinsics.p(sharedPreferences, "sharedPreferences");
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                if (editorEdit == null || (editorPutString = editorEdit.putString("zb", zwiebackCookie)) == null) {
                    return null;
                }
                editorPutString.apply();
                return Unit.f107790a;
            }
        };
        h1.z(this.zzc, new t() { // from class: com.google.android.libraries.places.internal.zzet
            @Override // com.google.common.base.t
            public final /* synthetic */ Object apply(Object obj) {
                return (Unit) function1.invoke(obj);
            }
        }, this.zzb);
    }
}