package androidx.camera.core.impl;

import android.util.Pair;
import android.util.Size;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: SessionProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public interface b3 {

    /* JADX INFO: compiled from: SessionProcessor.java */
    public interface a {
        default void a(int i10) {
        }

        default void b(int i10) {
        }

        default void c(int i10) {
        }

        default void d(long j10, int i10, @androidx.annotation.o0 v vVar) {
        }

        default void e(int i10) {
        }

        default void f(int i10, long j10) {
        }

        default void g(int i10) {
        }
    }

    void a(@androidx.annotation.o0 v2 v2Var);

    int b(@androidx.annotation.o0 j3 j3Var, @androidx.annotation.o0 a aVar);

    void c(int i10);

    void d();

    void e();

    void f();

    @androidx.annotation.o0
    default Map<Integer, List<Size>> g(@androidx.annotation.o0 Size size) {
        return Collections.EMPTY_MAP;
    }

    void h(@androidx.annotation.o0 w0 w0Var);

    default int i(@androidx.annotation.o0 w0 w0Var, @androidx.annotation.o0 j3 j3Var, @androidx.annotation.o0 a aVar) {
        return -1;
    }

    @androidx.annotation.o0
    default Set<Integer> j() {
        return Collections.EMPTY_SET;
    }

    int k(boolean z10, @androidx.annotation.o0 j3 j3Var, @androidx.annotation.o0 a aVar);

    @androidx.annotation.q0
    default Pair<Long, Long> l() {
        return null;
    }

    @androidx.annotation.o0
    z2 m(@androidx.annotation.o0 androidx.camera.core.v vVar, @androidx.annotation.o0 o2 o2Var);
}