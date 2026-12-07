package com.google.android.material.motion;

import android.os.Build;
import android.view.View;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u;
import androidx.annotation.x0;
import androidx.appcompat.app.m;
import java.util.Objects;

/* JADX INFO: compiled from: MaterialBackOrchestrator.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final d f79825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final com.google.android.material.motion.b f79826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private final View f79827c;

    /* JADX INFO: compiled from: MaterialBackOrchestrator.java */
    @x0(33)
    private static class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        private OnBackInvokedCallback f79828a;

        private b() {
        }

        @Override // com.google.android.material.motion.c.d
        @u
        public void a(@o0 View view) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (this.f79828a == null || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) == null) {
                return;
            }
            androidx.appcompat.app.k.a(onBackInvokedDispatcherFindOnBackInvokedDispatcher, this.f79828a);
            this.f79828a = null;
        }

        @Override // com.google.android.material.motion.c.d
        @u
        public void b(@o0 com.google.android.material.motion.b bVar, @o0 View view, boolean z10) {
            OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
            if (this.f79828a == null && (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) != null) {
                OnBackInvokedCallback onBackInvokedCallbackC = c(bVar);
                this.f79828a = onBackInvokedCallbackC;
                m.a(onBackInvokedDispatcherFindOnBackInvokedDispatcher, z10 ? 1000000 : 0, onBackInvokedCallbackC);
            }
        }

        OnBackInvokedCallback c(@o0 final com.google.android.material.motion.b bVar) {
            Objects.requireNonNull(bVar);
            return new OnBackInvokedCallback() { // from class: com.google.android.material.motion.e
                public final void onBackInvoked() {
                    bVar.e();
                }
            };
        }

        boolean d() {
            return this.f79828a != null;
        }

        b(a aVar) {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.motion.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaterialBackOrchestrator.java */
    @x0(34)
    private static class C0840c extends b {

        /* JADX INFO: renamed from: com.google.android.material.motion.c$c$a */
        /* JADX INFO: compiled from: MaterialBackOrchestrator.java */
        class a implements OnBackAnimationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.google.android.material.motion.b f79829a;

            a(com.google.android.material.motion.b bVar) {
                this.f79829a = bVar;
            }

            public void onBackCancelled() {
                if (C0840c.this.d()) {
                    this.f79829a.g();
                }
            }

            public void onBackInvoked() {
                this.f79829a.e();
            }

            public void onBackProgressed(@o0 BackEvent backEvent) {
                if (C0840c.this.d()) {
                    this.f79829a.c(new androidx.activity.m(backEvent));
                }
            }

            public void onBackStarted(@o0 BackEvent backEvent) {
                if (C0840c.this.d()) {
                    this.f79829a.b(new androidx.activity.m(backEvent));
                }
            }
        }

        private C0840c() {
        }

        @Override // com.google.android.material.motion.c.b
        OnBackInvokedCallback c(@o0 com.google.android.material.motion.b bVar) {
            return new a(bVar);
        }

        C0840c(a aVar) {
        }
    }

    /* JADX INFO: compiled from: MaterialBackOrchestrator.java */
    private interface d {
        void a(@o0 View view);

        void b(@o0 com.google.android.material.motion.b bVar, @o0 View view, boolean z10);
    }

    public <T extends View & com.google.android.material.motion.b> c(@o0 T t10) {
        this(t10, t10);
    }

    @q0
    private static d a() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            return new C0840c();
        }
        if (i10 >= 33) {
            return new b();
        }
        return null;
    }

    private void d(boolean z10) {
        d dVar = this.f79825a;
        if (dVar != null) {
            dVar.b(this.f79826b, this.f79827c, z10);
        }
    }

    public boolean b() {
        return this.f79825a != null;
    }

    public void c() {
        d(false);
    }

    public void e() {
        d(true);
    }

    public void f() {
        d dVar = this.f79825a;
        if (dVar != null) {
            dVar.a(this.f79827c);
        }
    }

    public c(@o0 com.google.android.material.motion.b bVar, @o0 View view) {
        this.f79825a = a();
        this.f79826b = bVar;
        this.f79827c = view;
    }
}