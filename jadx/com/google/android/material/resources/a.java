package com.google.android.material.resources;

import android.graphics.Typeface;
import androidx.annotation.c1;

/* JADX INFO: compiled from: CancelableFontCallback.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Typeface f80246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0841a f80247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f80248c;

    /* JADX INFO: renamed from: com.google.android.material.resources.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CancelableFontCallback.java */
    public interface InterfaceC0841a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0841a interfaceC0841a, Typeface typeface) {
        this.f80246a = typeface;
        this.f80247b = interfaceC0841a;
    }

    private void d(Typeface typeface) {
        if (this.f80248c) {
            return;
        }
        this.f80247b.a(typeface);
    }

    @Override // com.google.android.material.resources.f
    public void a(int i10) {
        d(this.f80246a);
    }

    @Override // com.google.android.material.resources.f
    public void b(Typeface typeface, boolean z10) {
        d(typeface);
    }

    public void c() {
        this.f80248c = true;
    }
}