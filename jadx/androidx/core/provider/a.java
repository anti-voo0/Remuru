package androidx.core.provider;

import android.graphics.Typeface;
import androidx.core.provider.g;
import androidx.core.provider.h;
import androidx.core.provider.i;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CallbackWrapper.java */
/* JADX INFO: loaded from: classes2.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h.d f43276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f43277b;

    /* JADX INFO: renamed from: androidx.core.provider.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CallbackWrapper.java */
    class RunnableC0350a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h.d f43278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f43279b;

        RunnableC0350a(h.d dVar, Typeface typeface) {
            this.f43278a = dVar;
            this.f43279b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f43278a.b(this.f43279b);
        }
    }

    /* JADX INFO: compiled from: CallbackWrapper.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h.d f43281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f43282b;

        b(h.d dVar, int i10) {
            this.f43281a = dVar;
            this.f43282b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f43281a.a(this.f43282b);
        }
    }

    a(h.d dVar, Executor executor) {
        this.f43276a = dVar;
        this.f43277b = executor;
    }

    private void a(int i10) {
        this.f43277b.execute(new b(this.f43276a, i10));
    }

    private void c(Typeface typeface) {
        this.f43277b.execute(new RunnableC0350a(this.f43276a, typeface));
    }

    void b(g.e eVar) {
        if (eVar.a()) {
            c(eVar.f43313a);
        } else {
            a(eVar.f43314b);
        }
    }

    a(h.d dVar) {
        this(dVar, new i.b(androidx.core.provider.b.a()));
    }
}