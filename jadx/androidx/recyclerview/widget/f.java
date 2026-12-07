package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.annotation.o0;

/* JADX INFO: compiled from: BatchingListUpdateCallback.java */
/* JADX INFO: loaded from: classes3.dex */
public class f implements v {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f61609f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f61610g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f61611h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f61612i = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final v f61613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f61614b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f61615c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f61616d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Object f61617e = null;

    public f(@o0 v vVar) {
        this.f61613a = vVar;
    }

    @Override // androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public void a(int i10, int i11, Object obj) {
        int i12;
        if (this.f61614b == 3) {
            int i13 = this.f61615c;
            int i14 = this.f61616d;
            if (i10 <= i13 + i14 && (i12 = i10 + i11) >= i13 && this.f61617e == obj) {
                this.f61615c = Math.min(i10, i13);
                this.f61616d = Math.max(i14 + i13, i12) - this.f61615c;
                return;
            }
        }
        b();
        this.f61615c = i10;
        this.f61616d = i11;
        this.f61617e = obj;
        this.f61614b = 3;
    }

    public void b() {
        int i10 = this.f61614b;
        if (i10 == 0) {
            return;
        }
        if (i10 == 1) {
            this.f61613a.d(this.f61615c, this.f61616d);
        } else if (i10 == 2) {
            this.f61613a.g(this.f61615c, this.f61616d);
        } else if (i10 == 3) {
            this.f61613a.a(this.f61615c, this.f61616d, this.f61617e);
        }
        this.f61617e = null;
        this.f61614b = 0;
    }

    @Override // androidx.recyclerview.widget.v
    public void d(int i10, int i11) {
        int i12;
        if (this.f61614b == 1 && i10 >= (i12 = this.f61615c)) {
            int i13 = this.f61616d;
            if (i10 <= i12 + i13) {
                this.f61616d = i13 + i11;
                this.f61615c = Math.min(i10, i12);
                return;
            }
        }
        b();
        this.f61615c = i10;
        this.f61616d = i11;
        this.f61614b = 1;
    }

    @Override // androidx.recyclerview.widget.v
    public void g(int i10, int i11) {
        int i12;
        if (this.f61614b == 2 && (i12 = this.f61615c) >= i10 && i12 <= i10 + i11) {
            this.f61616d += i11;
            this.f61615c = i10;
        } else {
            b();
            this.f61615c = i10;
            this.f61616d = i11;
            this.f61614b = 2;
        }
    }

    @Override // androidx.recyclerview.widget.v
    public void h(int i10, int i11) {
        b();
        this.f61613a.h(i10, i11);
    }
}