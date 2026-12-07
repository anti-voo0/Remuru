package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CameraCaptureCallbacks.java */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: compiled from: CameraCaptureCallbacks.java */
    public static final class a extends r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<r> f4651a = new ArrayList();

        a(@androidx.annotation.o0 List<r> list) {
            for (r rVar : list) {
                if (!(rVar instanceof b)) {
                    this.f4651a.add(rVar);
                }
            }
        }

        @Override // androidx.camera.core.impl.r
        public void a(int i10) {
            Iterator<r> it = this.f4651a.iterator();
            while (it.hasNext()) {
                it.next().a(i10);
            }
        }

        @Override // androidx.camera.core.impl.r
        public void b(int i10, @androidx.annotation.o0 v vVar) {
            Iterator<r> it = this.f4651a.iterator();
            while (it.hasNext()) {
                it.next().b(i10, vVar);
            }
        }

        @Override // androidx.camera.core.impl.r
        public void c(int i10, @androidx.annotation.o0 t tVar) {
            Iterator<r> it = this.f4651a.iterator();
            while (it.hasNext()) {
                it.next().c(i10, tVar);
            }
        }

        @Override // androidx.camera.core.impl.r
        public void d(int i10, int i11) {
            Iterator<r> it = this.f4651a.iterator();
            while (it.hasNext()) {
                it.next().d(i10, i11);
            }
        }

        @Override // androidx.camera.core.impl.r
        public void e(int i10) {
            Iterator<r> it = this.f4651a.iterator();
            while (it.hasNext()) {
                it.next().e(i10);
            }
        }

        @androidx.annotation.o0
        public List<r> f() {
            return this.f4651a;
        }
    }

    /* JADX INFO: compiled from: CameraCaptureCallbacks.java */
    static final class b extends r {
        b() {
        }

        @Override // androidx.camera.core.impl.r
        public void b(int i10, @androidx.annotation.o0 v vVar) {
        }

        @Override // androidx.camera.core.impl.r
        public void c(int i10, @androidx.annotation.o0 t tVar) {
        }

        @Override // androidx.camera.core.impl.r
        public void e(int i10) {
        }
    }

    private s() {
    }

    @androidx.annotation.o0
    static r a(@androidx.annotation.o0 List<r> list) {
        return list.isEmpty() ? new b() : list.size() == 1 ? list.get(0) : new a(list);
    }

    @androidx.annotation.o0
    public static r b(@androidx.annotation.o0 r... rVarArr) {
        return a(Arrays.asList(rVarArr));
    }

    @androidx.annotation.o0
    public static r c() {
        return new b();
    }
}