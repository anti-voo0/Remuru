package com.google.android.datatransport;

import androidx.annotation.q0;

/* JADX INFO: compiled from: AutoValue_Event.java */
/* JADX INFO: loaded from: classes3.dex */
final class a<T> extends f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f77214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f77215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f77216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f77217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g f77218e;

    a(@q0 Integer num, T t10, h hVar, @q0 i iVar, @q0 g gVar) {
        this.f77214a = num;
        if (t10 == null) {
            throw new NullPointerException("Null payload");
        }
        this.f77215b = t10;
        if (hVar == null) {
            throw new NullPointerException("Null priority");
        }
        this.f77216c = hVar;
        this.f77217d = iVar;
        this.f77218e = gVar;
    }

    @Override // com.google.android.datatransport.f
    @q0
    public Integer a() {
        return this.f77214a;
    }

    @Override // com.google.android.datatransport.f
    @q0
    public g b() {
        return this.f77218e;
    }

    @Override // com.google.android.datatransport.f
    public T c() {
        return this.f77215b;
    }

    @Override // com.google.android.datatransport.f
    public h d() {
        return this.f77216c;
    }

    @Override // com.google.android.datatransport.f
    @q0
    public i e() {
        return this.f77217d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        Integer num = this.f77214a;
        if (num == null) {
            if (fVar.a() != null) {
                return false;
            }
        } else if (!num.equals(fVar.a())) {
            return false;
        }
        if (!this.f77215b.equals(fVar.c()) || !this.f77216c.equals(fVar.d())) {
            return false;
        }
        i iVar = this.f77217d;
        if (iVar == null) {
            if (fVar.e() != null) {
                return false;
            }
        } else if (!iVar.equals(fVar.e())) {
            return false;
        }
        g gVar = this.f77218e;
        return gVar == null ? fVar.b() == null : gVar.equals(fVar.b());
    }

    public int hashCode() {
        Integer num = this.f77214a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f77215b.hashCode()) * 1000003) ^ this.f77216c.hashCode()) * 1000003;
        i iVar = this.f77217d;
        int iHashCode2 = (iHashCode ^ (iVar == null ? 0 : iVar.hashCode())) * 1000003;
        g gVar = this.f77218e;
        return iHashCode2 ^ (gVar != null ? gVar.hashCode() : 0);
    }

    public String toString() {
        return "Event{code=" + this.f77214a + ", payload=" + this.f77215b + ", priority=" + this.f77216c + ", productData=" + this.f77217d + ", eventContext=" + this.f77218e + "}";
    }
}