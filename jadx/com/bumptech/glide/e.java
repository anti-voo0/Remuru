package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import android.widget.AbsListView;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.bumptech.glide.request.target.o;
import com.bumptech.glide.request.target.p;
import com.bumptech.glide.util.m;
import java.util.List;
import java.util.Queue;

/* JADX INFO: compiled from: ListPreloader.java */
/* JADX INFO: loaded from: classes3.dex */
public class e<T> implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f74766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f74767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f74768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a<T> f74769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b<T> f74770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f74771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f74772g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f74774i;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f74773h = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f74775j = true;

    /* JADX INFO: compiled from: ListPreloader.java */
    public interface a<U> {
        @o0
        List<U> a(int i10);

        @q0
        j<?> b(@o0 U u10);
    }

    /* JADX INFO: compiled from: ListPreloader.java */
    public interface b<T> {
        @q0
        int[] a(@o0 T t10, int i10, int i11);
    }

    /* JADX INFO: compiled from: ListPreloader.java */
    private static final class c implements p<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f74776a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f74777b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        private com.bumptech.glide.request.d f74778c;

        c() {
        }

        @Override // com.bumptech.glide.request.target.p
        @q0
        public com.bumptech.glide.request.d getRequest() {
            return this.f74778c;
        }

        @Override // com.bumptech.glide.request.target.p
        public void getSize(@o0 o oVar) {
            oVar.e(this.f74777b, this.f74776a);
        }

        @Override // com.bumptech.glide.manager.i
        public void onDestroy() {
        }

        @Override // com.bumptech.glide.request.target.p
        public void onLoadCleared(@q0 Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.target.p
        public void onLoadFailed(@q0 Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.target.p
        public void onLoadStarted(@q0 Drawable drawable) {
        }

        @Override // com.bumptech.glide.request.target.p
        public void onResourceReady(@o0 Object obj, @q0 com.bumptech.glide.request.transition.f<? super Object> fVar) {
        }

        @Override // com.bumptech.glide.manager.i
        public void onStart() {
        }

        @Override // com.bumptech.glide.manager.i
        public void onStop() {
        }

        @Override // com.bumptech.glide.request.target.p
        public void removeCallback(@o0 o oVar) {
        }

        @Override // com.bumptech.glide.request.target.p
        public void setRequest(@q0 com.bumptech.glide.request.d dVar) {
            this.f74778c = dVar;
        }
    }

    /* JADX INFO: compiled from: ListPreloader.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Queue<c> f74779a;

        d(int i10) {
            this.f74779a = m.f(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                this.f74779a.offer(new c());
            }
        }

        public c a(int i10, int i11) {
            c cVarPoll = this.f74779a.poll();
            this.f74779a.offer(cVarPoll);
            cVarPoll.f74777b = i10;
            cVarPoll.f74776a = i11;
            return cVarPoll;
        }
    }

    public e(@o0 k kVar, @o0 a<T> aVar, @o0 b<T> bVar, int i10) {
        this.f74768c = kVar;
        this.f74769d = aVar;
        this.f74770e = bVar;
        this.f74766a = i10;
        this.f74767b = new d(i10 + 1);
    }

    private void a() {
        for (int i10 = 0; i10 < this.f74767b.f74779a.size(); i10++) {
            this.f74768c.q(this.f74767b.a(0, 0));
        }
    }

    private void b(int i10, int i11) {
        int iMin;
        int iMax;
        if (i10 < i11) {
            iMax = Math.max(this.f74771f, i10);
            iMin = i11;
        } else {
            iMin = Math.min(this.f74772g, i10);
            iMax = i11;
        }
        int iMin2 = Math.min(this.f74774i, iMin);
        int iMin3 = Math.min(this.f74774i, Math.max(0, iMax));
        if (i10 < i11) {
            for (int i12 = iMin3; i12 < iMin2; i12++) {
                d(this.f74769d.a(i12), i12, true);
            }
        } else {
            for (int i13 = iMin2 - 1; i13 >= iMin3; i13--) {
                d(this.f74769d.a(i13), i13, false);
            }
        }
        this.f74772g = iMin3;
        this.f74771f = iMin2;
    }

    private void c(int i10, boolean z10) {
        if (this.f74775j != z10) {
            this.f74775j = z10;
            a();
        }
        b(i10, (z10 ? this.f74766a : -this.f74766a) + i10);
    }

    private void d(List<T> list, int i10, boolean z10) {
        int size = list.size();
        if (z10) {
            for (int i11 = 0; i11 < size; i11++) {
                e(list.get(i11), i10, i11);
            }
            return;
        }
        for (int i12 = size - 1; i12 >= 0; i12--) {
            e(list.get(i12), i10, i12);
        }
    }

    private void e(@q0 T t10, int i10, int i11) {
        int[] iArrA;
        j<?> jVarB;
        if (t10 == null || (iArrA = this.f74770e.a(t10, i10, i11)) == null || (jVarB = this.f74769d.b(t10)) == null) {
            return;
        }
        jVarB.k1(this.f74767b.a(iArrA[0], iArrA[1]));
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        this.f74774i = i12;
        int i13 = this.f74773h;
        if (i10 > i13) {
            c(i11 + i10, true);
        } else if (i10 < i13) {
            c(i10, false);
        }
        this.f74773h = i10;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i10) {
    }
}