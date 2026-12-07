package androidx.core.view;

import android.annotation.SuppressLint;
import android.view.WindowInsetsAnimationController;
import androidx.compose.foundation.layout.ab;
import androidx.compose.foundation.layout.fb;
import androidx.compose.foundation.layout.gb;
import androidx.compose.foundation.layout.hb;
import androidx.compose.foundation.layout.za;

/* JADX INFO: compiled from: WindowInsetsAnimationControllerCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f44122a;

    /* JADX INFO: compiled from: WindowInsetsAnimationControllerCompat.java */
    @androidx.annotation.x0(30)
    private static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WindowInsetsAnimationController f44123a;

        a(WindowInsetsAnimationController windowInsetsAnimationController) {
            this.f44123a = windowInsetsAnimationController;
        }

        @Override // androidx.core.view.n3.b
        void a(boolean z10) {
            hb.a(this.f44123a, z10);
        }

        @Override // androidx.core.view.n3.b
        public float b() {
            return this.f44123a.getCurrentAlpha();
        }

        @Override // androidx.core.view.n3.b
        public float c() {
            return this.f44123a.getCurrentFraction();
        }

        @Override // androidx.core.view.n3.b
        public androidx.core.graphics.m d() {
            return androidx.core.graphics.m.g(za.a(this.f44123a));
        }

        @Override // androidx.core.view.n3.b
        public androidx.core.graphics.m e() {
            return androidx.core.graphics.m.g(fb.a(this.f44123a));
        }

        @Override // androidx.core.view.n3.b
        public androidx.core.graphics.m f() {
            return androidx.core.graphics.m.g(gb.a(this.f44123a));
        }

        @Override // androidx.core.view.n3.b
        @SuppressLint({"WrongConstant"})
        public int g() {
            return this.f44123a.getTypes();
        }

        @Override // androidx.core.view.n3.b
        boolean h() {
            return this.f44123a.isCancelled();
        }

        @Override // androidx.core.view.n3.b
        boolean i() {
            return this.f44123a.isFinished();
        }

        @Override // androidx.core.view.n3.b
        public void j(androidx.core.graphics.m mVar, float f10, float f11) {
            ab.a(this.f44123a, mVar == null ? null : mVar.h(), f10, f11);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsAnimationControllerCompat.java */
    private static class b {
        b() {
        }

        void a(boolean z10) {
        }

        public float b() {
            return 0.0f;
        }

        @androidx.annotation.x(from = 0.0d, to = 1.0d)
        public float c() {
            return 0.0f;
        }

        public androidx.core.graphics.m d() {
            return androidx.core.graphics.m.f43019e;
        }

        public androidx.core.graphics.m e() {
            return androidx.core.graphics.m.f43019e;
        }

        public androidx.core.graphics.m f() {
            return androidx.core.graphics.m.f43019e;
        }

        public int g() {
            return 0;
        }

        boolean h() {
            return true;
        }

        boolean i() {
            return false;
        }

        public void j(androidx.core.graphics.m mVar, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f11) {
        }
    }

    @androidx.annotation.x0(30)
    n3(WindowInsetsAnimationController windowInsetsAnimationController) {
        this.f44122a = new a(windowInsetsAnimationController);
    }

    public void a(boolean z10) {
        this.f44122a.a(z10);
    }

    public float b() {
        return this.f44122a.b();
    }

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    public float c() {
        return this.f44122a.c();
    }

    public androidx.core.graphics.m d() {
        return this.f44122a.d();
    }

    public androidx.core.graphics.m e() {
        return this.f44122a.e();
    }

    public androidx.core.graphics.m f() {
        return this.f44122a.f();
    }

    public int g() {
        return this.f44122a.g();
    }

    public boolean h() {
        return this.f44122a.h();
    }

    public boolean i() {
        return this.f44122a.i();
    }

    public boolean j() {
        return (this.f44122a.i() || this.f44122a.h()) ? false : true;
    }

    public void k(androidx.core.graphics.m mVar, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f11) {
        this.f44122a.j(mVar, f10, f11);
    }
}