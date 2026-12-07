package androidx.core.util;

import java.util.Objects;

/* JADX INFO: compiled from: Pair.java */
/* JADX INFO: loaded from: classes2.dex */
public class p<F, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f43661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f43662b;

    public p(F f10, S s10) {
        this.f43661a = f10;
        this.f43662b = s10;
    }

    public static <A, B> p<A, B> a(A a10, B b10) {
        return new p<>(a10, b10);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Objects.equals(pVar.f43661a, this.f43661a) && Objects.equals(pVar.f43662b, this.f43662b);
    }

    public int hashCode() {
        F f10 = this.f43661a;
        int iHashCode = f10 == null ? 0 : f10.hashCode();
        S s10 = this.f43662b;
        return iHashCode ^ (s10 != null ? s10.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Pair{");
        sb2.append(this.f43661a);
        sb2.append(" ");
        return androidx.camera.core.impl.d.a(sb2, this.f43662b, "}");
    }
}