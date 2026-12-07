package com.google.android.libraries.places.internal;

import android.os.Bundle;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpv extends androidx.core.view.a {
    final /* synthetic */ View zza;

    zzpv(View view) {
        this.zza = view;
    }

    @Override // androidx.core.view.a
    public final boolean performAccessibilityAction(View host, int i10, Bundle bundle) {
        Intrinsics.p(host, "host");
        if (i10 != 16) {
            return super.performAccessibilityAction(host, i10, bundle);
        }
        this.zza.performClick();
        return true;
    }
}