package androidx.vectordrawable.graphics.drawable;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import androidx.annotation.o0;
import androidx.annotation.x0;

/* JADX INFO: compiled from: Animatable2Compat.java */
/* JADX INFO: loaded from: classes3.dex */
public interface b extends Animatable {

    /* JADX INFO: compiled from: Animatable2Compat.java */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Animatable2.AnimationCallback f63773a;

        /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Animatable2Compat.java */
        class C0617a extends Animatable2.AnimationCallback {
            C0617a() {
            }

            @Override // android.graphics.drawable.Animatable2.AnimationCallback
            public void onAnimationEnd(Drawable drawable) {
                a.this.b(drawable);
            }

            @Override // android.graphics.drawable.Animatable2.AnimationCallback
            public void onAnimationStart(Drawable drawable) {
                a.this.c(drawable);
            }
        }

        @x0(23)
        Animatable2.AnimationCallback a() {
            if (this.f63773a == null) {
                this.f63773a = new C0617a();
            }
            return this.f63773a;
        }

        public void b(@o0 Drawable drawable) {
        }

        public void c(@o0 Drawable drawable) {
        }
    }

    boolean b(@o0 a aVar);

    void c(@o0 a aVar);

    void d();
}