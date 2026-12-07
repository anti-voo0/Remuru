package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.recyclerview.widget.j0;

/* JADX INFO: compiled from: ThreadUtil.java */
/* JADX INFO: loaded from: classes3.dex */
interface i0<T> {

    /* JADX INFO: compiled from: ThreadUtil.java */
    public interface a<T> {
        void a(int i10, int i11, int i12, int i13, int i14);

        void b(int i10, int i11);

        void c(int i10);

        @SuppressLint({"UnknownNullness"})
        void d(j0.a<T> aVar);
    }

    /* JADX INFO: compiled from: ThreadUtil.java */
    public interface b<T> {
        void a(int i10, int i11);

        void b(int i10, int i11);

        @SuppressLint({"UnknownNullness"})
        void c(int i10, j0.a<T> aVar);
    }

    b<T> a(b<T> bVar);

    a<T> b(a<T> aVar);
}