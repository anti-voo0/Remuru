package androidx.camera.core.impl;

import java.util.List;

/* JADX INFO: compiled from: RequestProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public interface v2 {

    /* JADX INFO: compiled from: RequestProcessor.java */
    public interface a {
        default void b(int i10) {
        }

        default void c(int i10, long j10) {
        }

        default void d(@androidx.annotation.o0 b bVar, long j10, int i10) {
        }

        default void e(@androidx.annotation.o0 b bVar, @androidx.annotation.o0 v vVar) {
        }

        default void f(@androidx.annotation.o0 b bVar, @androidx.annotation.o0 v vVar) {
        }

        default void g(@androidx.annotation.o0 b bVar, long j10, long j11) {
        }

        default void h(@androidx.annotation.o0 b bVar, @androidx.annotation.o0 t tVar) {
        }
    }

    /* JADX INFO: compiled from: RequestProcessor.java */
    public interface b {
        int a();

        @androidx.annotation.o0
        List<Integer> b();

        @androidx.annotation.o0
        w0 getParameters();
    }

    int a(@androidx.annotation.o0 b bVar, @androidx.annotation.o0 a aVar);

    int b(@androidx.annotation.o0 List<b> list, @androidx.annotation.o0 a aVar);

    int c(@androidx.annotation.o0 b bVar, @androidx.annotation.o0 a aVar);

    void d();

    void e();
}