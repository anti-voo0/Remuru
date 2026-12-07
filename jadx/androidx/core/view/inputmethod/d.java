package androidx.core.view.inputmethod;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;
import androidx.annotation.x0;

/* JADX INFO: compiled from: InputContentInfoCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f44037a;

    /* JADX INFO: compiled from: InputContentInfoCompat.java */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f44039a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ClipDescription f44040b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Uri f44041c;

        b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f44039a = uri;
            this.f44040b = clipDescription;
            this.f44041c = uri2;
        }

        @Override // androidx.core.view.inputmethod.d.c
        public Object a() {
            return null;
        }

        @Override // androidx.core.view.inputmethod.d.c
        public Uri b() {
            return this.f44041c;
        }

        @Override // androidx.core.view.inputmethod.d.c
        public Uri c() {
            return this.f44039a;
        }

        @Override // androidx.core.view.inputmethod.d.c
        public void d() {
        }

        @Override // androidx.core.view.inputmethod.d.c
        public ClipDescription e() {
            return this.f44040b;
        }

        @Override // androidx.core.view.inputmethod.d.c
        public void f() {
        }
    }

    /* JADX INFO: compiled from: InputContentInfoCompat.java */
    private interface c {
        Object a();

        Uri b();

        Uri c();

        void d();

        ClipDescription e();

        void f();
    }

    public d(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f44037a = new a(uri, clipDescription, uri2);
    }

    public static d g(Object obj) {
        if (obj == null) {
            return null;
        }
        return new d(new a(obj));
    }

    public Uri a() {
        return this.f44037a.c();
    }

    public ClipDescription b() {
        return this.f44037a.e();
    }

    public Uri c() {
        return this.f44037a.b();
    }

    public void d() {
        this.f44037a.f();
    }

    public void e() {
        this.f44037a.d();
    }

    public Object f() {
        return this.f44037a.a();
    }

    /* JADX INFO: compiled from: InputContentInfoCompat.java */
    @x0(25)
    private static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final InputContentInfo f44038a;

        a(Object obj) {
            this.f44038a = (InputContentInfo) obj;
        }

        @Override // androidx.core.view.inputmethod.d.c
        public Object a() {
            return this.f44038a;
        }

        @Override // androidx.core.view.inputmethod.d.c
        public Uri b() {
            return this.f44038a.getLinkUri();
        }

        @Override // androidx.core.view.inputmethod.d.c
        public Uri c() {
            return this.f44038a.getContentUri();
        }

        @Override // androidx.core.view.inputmethod.d.c
        public void d() {
            this.f44038a.requestPermission();
        }

        @Override // androidx.core.view.inputmethod.d.c
        public ClipDescription e() {
            return this.f44038a.getDescription();
        }

        @Override // androidx.core.view.inputmethod.d.c
        public void f() {
            this.f44038a.releasePermission();
        }

        a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f44038a = new InputContentInfo(uri, clipDescription, uri2);
        }
    }

    private d(c cVar) {
        this.f44037a = cVar;
    }
}