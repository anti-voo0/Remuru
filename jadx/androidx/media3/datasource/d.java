package androidx.media3.datasource;

import androidx.media3.common.util.r1;
import java.util.ArrayList;

/* JADX INFO: compiled from: BaseDataSource.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public abstract class d implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f50052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<m1> f50053c = new ArrayList<>(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f50054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    private v f50055e;

    protected d(boolean z10) {
        this.f50052b = z10;
    }

    @Override // androidx.media3.datasource.o
    @androidx.media3.common.util.h1
    public final void k(m1 m1Var) {
        m1Var.getClass();
        if (this.f50053c.contains(m1Var)) {
            return;
        }
        this.f50053c.add(m1Var);
        this.f50054d++;
    }

    protected final void u(int i10) {
        v vVar = this.f50055e;
        r1.o(vVar);
        for (int i11 = 0; i11 < this.f50054d; i11++) {
            this.f50053c.get(i11).f(this, vVar, this.f50052b, i10);
        }
    }

    protected final void v() {
        v vVar = this.f50055e;
        r1.o(vVar);
        for (int i10 = 0; i10 < this.f50054d; i10++) {
            this.f50053c.get(i10).h(this, vVar, this.f50052b);
        }
        this.f50055e = null;
    }

    protected final void w(v vVar) {
        for (int i10 = 0; i10 < this.f50054d; i10++) {
            this.f50053c.get(i10).i(this, vVar, this.f50052b);
        }
    }

    protected final void x(v vVar) {
        this.f50055e = vVar;
        for (int i10 = 0; i10 < this.f50054d; i10++) {
            this.f50053c.get(i10).e(this, vVar, this.f50052b);
        }
    }
}