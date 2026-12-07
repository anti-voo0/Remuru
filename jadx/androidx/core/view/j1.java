package androidx.core.view;

import android.os.Build;
import android.view.ScrollFeedbackProvider;
import android.view.View;

/* JADX INFO: compiled from: ScrollFeedbackProviderCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f44107a;

    /* JADX INFO: compiled from: ScrollFeedbackProviderCompat.java */
    @androidx.annotation.x0(35)
    private static class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ScrollFeedbackProvider f44108a;

        b(View view) {
            this.f44108a = ScrollFeedbackProvider.createProvider(view);
        }

        @Override // androidx.core.view.j1.d
        public void a(int i10, int i11, int i12, boolean z10) {
            this.f44108a.onScrollLimit(i10, i11, i12, z10);
        }

        @Override // androidx.core.view.j1.d
        public void b(int i10, int i11, int i12, int i13) {
            this.f44108a.onScrollProgress(i10, i11, i12, i13);
        }

        @Override // androidx.core.view.j1.d
        public void c(int i10, int i11, int i12) {
            this.f44108a.onSnapToItem(i10, i11, i12);
        }
    }

    /* JADX INFO: compiled from: ScrollFeedbackProviderCompat.java */
    private static class c implements d {
        private c() {
        }

        @Override // androidx.core.view.j1.d
        public void a(int i10, int i11, int i12, boolean z10) {
        }

        @Override // androidx.core.view.j1.d
        public void b(int i10, int i11, int i12, int i13) {
        }

        @Override // androidx.core.view.j1.d
        public void c(int i10, int i11, int i12) {
        }

        c(a aVar) {
        }
    }

    /* JADX INFO: compiled from: ScrollFeedbackProviderCompat.java */
    private interface d {
        void a(int i10, int i11, int i12, boolean z10);

        void b(int i10, int i11, int i12, int i13);

        void c(int i10, int i11, int i12);
    }

    private j1(View view) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f44107a = new b(view);
        } else {
            this.f44107a = new c();
        }
    }

    public static j1 a(View view) {
        return new j1(view);
    }

    public void b(int i10, int i11, int i12, boolean z10) {
        this.f44107a.a(i10, i11, i12, z10);
    }

    public void c(int i10, int i11, int i12, int i13) {
        this.f44107a.b(i10, i11, i12, i13);
    }

    public void d(int i10, int i11, int i12) {
        this.f44107a.c(i10, i11, i12);
    }
}