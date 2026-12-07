package com.google.android.libraries.places.widget.internal.placedetails;

import androidx.lifecycle.c1;
import kotlin.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zzam implements c1, FunctionAdapter {
    private final /* synthetic */ Function1 zza;

    zzam(Function1 function) {
        Intrinsics.p(function, "function");
        this.zza = function;
    }

    public final boolean equals(@m Object obj) {
        if ((obj instanceof c1) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.g(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    @l
    public final Function getFunctionDelegate() {
        return this.zza;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // androidx.lifecycle.c1
    public final /* synthetic */ void onChanged(Object obj) {
        this.zza.invoke(obj);
    }
}