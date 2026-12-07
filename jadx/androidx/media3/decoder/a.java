package androidx.media3.decoder;

import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: Buffer.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f50220a;

    public final void e(int i10) {
        this.f50220a = i10 | this.f50220a;
    }

    @androidx.annotation.i
    public void f() {
        this.f50220a = 0;
    }

    public final void g(int i10) {
        this.f50220a = (~i10) & this.f50220a;
    }

    protected final boolean h(int i10) {
        return (this.f50220a & i10) == i10;
    }

    public final boolean i() {
        return h(268435456);
    }

    public final boolean j() {
        return h(4);
    }

    public final boolean k() {
        return h(134217728);
    }

    public final boolean l() {
        return h(1);
    }

    public final boolean m() {
        return h(536870912);
    }

    public final boolean n() {
        return h(67108864);
    }

    public final void o(int i10) {
        this.f50220a = i10;
    }
}