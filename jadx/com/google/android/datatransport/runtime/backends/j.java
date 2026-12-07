package com.google.android.datatransport.runtime.backends;

import android.content.Context;

/* JADX INFO: compiled from: CreationContextFactory.java */
/* JADX INFO: loaded from: classes3.dex */
class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f77439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.time.a f77440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.time.a f77441c;

    @wb.a
    j(Context context, @com.google.android.datatransport.runtime.time.h com.google.android.datatransport.runtime.time.a aVar, @com.google.android.datatransport.runtime.time.b com.google.android.datatransport.runtime.time.a aVar2) {
        this.f77439a = context;
        this.f77440b = aVar;
        this.f77441c = aVar2;
    }

    i a(String str) {
        return new c(this.f77439a, this.f77440b, this.f77441c, str);
    }
}