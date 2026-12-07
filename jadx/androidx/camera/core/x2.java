package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.j;
import r5.c;

/* JADX INFO: compiled from: ResolutionInfo.java */
/* JADX INFO: loaded from: classes.dex */
public class x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f5770a;

    /* JADX INFO: compiled from: ResolutionInfo.java */
    @r5.c
    static abstract class a {

        /* JADX INFO: renamed from: androidx.camera.core.x2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ResolutionInfo.java */
        @c.a
        static abstract class AbstractC0023a {
            AbstractC0023a() {
            }

            @androidx.annotation.o0
            abstract a a();

            @androidx.annotation.o0
            abstract AbstractC0023a b(@androidx.annotation.o0 Rect rect);

            @androidx.annotation.o0
            abstract AbstractC0023a c(@androidx.annotation.o0 Size size);

            @androidx.annotation.o0
            abstract AbstractC0023a d(int i10);
        }

        a() {
        }

        @androidx.annotation.o0
        abstract Rect a();

        @androidx.annotation.o0
        abstract Size b();

        abstract int c();
    }

    public x2(@androidx.annotation.o0 Size size, @androidx.annotation.o0 Rect rect, int i10) {
        j.b bVar = new j.b();
        bVar.c(size);
        bVar.b(rect);
        bVar.d(i10);
        this.f5770a = bVar.a();
    }

    @androidx.annotation.o0
    public Rect a() {
        return this.f5770a.a();
    }

    @androidx.annotation.o0
    public Size b() {
        return this.f5770a.b();
    }

    public int c() {
        return this.f5770a.c();
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        return this.f5770a.equals(obj);
    }

    public int hashCode() {
        return this.f5770a.hashCode();
    }

    @androidx.annotation.o0
    public String toString() {
        return this.f5770a.toString();
    }
}