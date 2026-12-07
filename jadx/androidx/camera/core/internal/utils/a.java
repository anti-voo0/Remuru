package androidx.camera.core.internal.utils;

import androidx.annotation.b0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.internal.utils.b;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: ArrayRingBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public class a<T> implements b<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f5065e = "ZslRingBuffer";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @b0("mLock")
    private final ArrayDeque<T> f5067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f5068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    final b.a<T> f5069d;

    public a(int i10) {
        this(i10, null);
    }

    @Override // androidx.camera.core.internal.utils.b
    public int a() {
        return this.f5066a;
    }

    @Override // androidx.camera.core.internal.utils.b
    @o0
    public T b() {
        T tRemoveLast;
        synchronized (this.f5068c) {
            tRemoveLast = this.f5067b.removeLast();
        }
        return tRemoveLast;
    }

    @Override // androidx.camera.core.internal.utils.b
    public void c(@o0 T t10) {
        T tB;
        synchronized (this.f5068c) {
            try {
                tB = this.f5067b.size() >= this.f5066a ? b() : null;
                this.f5067b.addFirst(t10);
            } catch (Throwable th) {
                throw th;
            }
        }
        b.a<T> aVar = this.f5069d;
        if (aVar == null || tB == null) {
            return;
        }
        aVar.a(tB);
    }

    @Override // androidx.camera.core.internal.utils.b
    public boolean isEmpty() {
        boolean zIsEmpty;
        synchronized (this.f5068c) {
            zIsEmpty = this.f5067b.isEmpty();
        }
        return zIsEmpty;
    }

    public a(int i10, @q0 b.a<T> aVar) {
        this.f5068c = new Object();
        this.f5066a = i10;
        this.f5067b = new ArrayDeque<>(i10);
        this.f5069d = aVar;
    }
}