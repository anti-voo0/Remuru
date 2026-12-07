package androidx.camera.core;

import androidx.annotation.c1;
import java.util.List;

/* JADX INFO: compiled from: ConcurrentCamera.java */
/* JADX INFO: loaded from: classes.dex */
public class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private List<p> f4223a;

    /* JADX INFO: compiled from: ConcurrentCamera.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.o0
        private x f4224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.o0
        private androidx.lifecycle.o0 f4225b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.o0
        private u3 f4226c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.o0
        private i2 f4227d;

        public a(@androidx.annotation.o0 x xVar, @androidx.annotation.o0 u3 u3Var, @androidx.annotation.o0 androidx.lifecycle.o0 o0Var) {
            this(xVar, u3Var, i2.f4235f, o0Var);
        }

        @androidx.annotation.o0
        public x a() {
            return this.f4224a;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public i2 b() {
            return this.f4227d;
        }

        @androidx.annotation.o0
        public androidx.lifecycle.o0 c() {
            return this.f4225b;
        }

        @androidx.annotation.o0
        public u3 d() {
            return this.f4226c;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public a(@androidx.annotation.o0 x xVar, @androidx.annotation.o0 u3 u3Var, @androidx.annotation.o0 i2 i2Var, @androidx.annotation.o0 androidx.lifecycle.o0 o0Var) {
            this.f4224a = xVar;
            this.f4226c = u3Var;
            this.f4227d = i2Var;
            this.f4225b = o0Var;
        }
    }

    public i0(@androidx.annotation.o0 List<p> list) {
        this.f4223a = list;
    }

    @androidx.annotation.o0
    public List<p> a() {
        return this.f4223a;
    }
}