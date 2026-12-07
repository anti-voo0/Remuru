package androidx.media;

import androidx.annotation.c1;
import androidx.media.s;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: VolumeProviderCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f47496f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f47497g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f47498h = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f47499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f47500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f47501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f47502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f47503e;

    /* JADX INFO: compiled from: VolumeProviderCompat.java */
    class a implements s.b {
        a() {
        }

        @Override // androidx.media.s.b
        public void a(int i10) {
            r.this.getClass();
        }

        @Override // androidx.media.s.b
        public void b(int i10) {
            r.this.getClass();
        }
    }

    /* JADX INFO: compiled from: VolumeProviderCompat.java */
    public static abstract class b {
        public abstract void onVolumeChanged(r rVar);
    }

    /* JADX INFO: compiled from: VolumeProviderCompat.java */
    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    public r(int i10, int i11, int i12) {
        this.f47499a = i10;
        this.f47500b = i11;
        this.f47501c = i12;
    }

    public final int a() {
        return this.f47501c;
    }

    public final int b() {
        return this.f47500b;
    }

    public final int c() {
        return this.f47499a;
    }

    public Object d() {
        if (this.f47503e == null) {
            this.f47503e = new s.a(this.f47499a, this.f47500b, this.f47501c, new a());
        }
        return this.f47503e;
    }

    public void e(int i10) {
    }

    public void f(int i10) {
    }

    public void g(b bVar) {
        this.f47502d = bVar;
    }

    public final void h(int i10) {
        this.f47501c = i10;
        Object objD = d();
        if (objD != null) {
            s.b(objD, i10);
        }
        b bVar = this.f47502d;
        if (bVar != null) {
            bVar.onVolumeChanged(this);
        }
    }
}