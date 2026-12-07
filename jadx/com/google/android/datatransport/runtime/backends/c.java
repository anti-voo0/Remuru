package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import androidx.annotation.o0;

/* JADX INFO: compiled from: AutoValue_CreationContext.java */
/* JADX INFO: loaded from: classes3.dex */
final class c extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f77434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.time.a f77435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.time.a f77436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f77437e;

    c(Context context, com.google.android.datatransport.runtime.time.a aVar, com.google.android.datatransport.runtime.time.a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f77434b = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f77435c = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f77436d = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f77437e = str;
    }

    @Override // com.google.android.datatransport.runtime.backends.i
    public Context c() {
        return this.f77434b;
    }

    @Override // com.google.android.datatransport.runtime.backends.i
    @o0
    public String d() {
        return this.f77437e;
    }

    @Override // com.google.android.datatransport.runtime.backends.i
    public com.google.android.datatransport.runtime.time.a e() {
        return this.f77436d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f77434b.equals(iVar.c()) && this.f77435c.equals(iVar.f()) && this.f77436d.equals(iVar.e()) && this.f77437e.equals(iVar.d());
    }

    @Override // com.google.android.datatransport.runtime.backends.i
    public com.google.android.datatransport.runtime.time.a f() {
        return this.f77435c;
    }

    public int hashCode() {
        return ((((((this.f77434b.hashCode() ^ 1000003) * 1000003) ^ this.f77435c.hashCode()) * 1000003) ^ this.f77436d.hashCode()) * 1000003) ^ this.f77437e.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("CreationContext{applicationContext=");
        sb2.append(this.f77434b);
        sb2.append(", wallClock=");
        sb2.append(this.f77435c);
        sb2.append(", monotonicClock=");
        sb2.append(this.f77436d);
        sb2.append(", backendName=");
        return android.support.v4.media.c.a(sb2, this.f77437e, "}");
    }
}