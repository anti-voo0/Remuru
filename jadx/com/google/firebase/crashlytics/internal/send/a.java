package com.google.firebase.crashlytics.internal.send;

import com.google.android.datatransport.k;
import com.google.firebase.crashlytics.internal.model.g0;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements k {
    @Override // com.google.android.datatransport.k
    public final Object apply(Object obj) {
        return b.f89218c.O((g0) obj).getBytes(Charset.forName("UTF-8"));
    }
}