package androidx.camera.core.impl.utils;

import android.os.Build;
import android.util.CloseGuard;
import androidx.annotation.o0;
import androidx.annotation.x0;

/* JADX INFO: compiled from: CloseGuardHelper.java */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f4761a;

    /* JADX INFO: compiled from: CloseGuardHelper.java */
    @x0(30)
    static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CloseGuard f4762a = new CloseGuard();

        a() {
        }

        @Override // androidx.camera.core.impl.utils.f.b
        public void a(@o0 String str) {
            this.f4762a.open(str);
        }

        @Override // androidx.camera.core.impl.utils.f.b
        public void b() {
            this.f4762a.warnIfOpen();
        }

        @Override // androidx.camera.core.impl.utils.f.b
        public void close() {
            this.f4762a.close();
        }
    }

    /* JADX INFO: compiled from: CloseGuardHelper.java */
    private interface b {
        void a(@o0 String str);

        void b();

        void close();
    }

    /* JADX INFO: compiled from: CloseGuardHelper.java */
    static final class c implements b {
        c() {
        }

        @Override // androidx.camera.core.impl.utils.f.b
        public void a(@o0 String str) {
            androidx.core.util.t.m(str, "CloseMethodName must not be null.");
        }

        @Override // androidx.camera.core.impl.utils.f.b
        public void b() {
        }

        @Override // androidx.camera.core.impl.utils.f.b
        public void close() {
        }
    }

    private f(b bVar) {
        this.f4761a = bVar;
    }

    @o0
    public static f b() {
        return Build.VERSION.SDK_INT >= 30 ? new f(new a()) : new f(new c());
    }

    public void a() {
        this.f4761a.close();
    }

    public void c(@o0 String str) {
        this.f4761a.a(str);
    }

    public void d() {
        this.f4761a.b();
    }
}