package androidx.media3.common;

import android.os.Bundle;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Objects;

/* JADX INFO: compiled from: DeviceInfo.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f47854e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f47855f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e0 f47856g = new b(0).e();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f47857h = androidx.media3.common.util.r1.k1(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f47858i = Integer.toString(1, 36);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f47859j = Integer.toString(2, 36);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f47860k = Integer.toString(3, 36);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.g0(from = 0)
    public final int f47862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.g0(from = 0)
    public final int f47863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    public final String f47864d;

    /* JADX INFO: compiled from: DeviceInfo.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f47865a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f47866b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f47867c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        private String f47868d;

        public b(int i10) {
            this.f47865a = i10;
        }

        public e0 e() {
            com.google.common.base.j0.d(this.f47866b <= this.f47867c);
            return new e0(this);
        }

        @y5.a
        public b f(@androidx.annotation.g0(from = 0) int i10) {
            this.f47867c = i10;
            return this;
        }

        @y5.a
        public b g(@androidx.annotation.g0(from = 0) int i10) {
            this.f47866b = i10;
            return this;
        }

        @y5.a
        public b h(@androidx.annotation.q0 String str) {
            com.google.common.base.j0.d(this.f47865a != 0 || str == null);
            this.f47868d = str;
            return this;
        }
    }

    /* JADX INFO: compiled from: DeviceInfo.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    @androidx.media3.common.util.h1
    public static e0 a(Bundle bundle) {
        int i10 = bundle.getInt(f47857h, 0);
        int i11 = bundle.getInt(f47858i, 0);
        int i12 = bundle.getInt(f47859j, 0);
        String string = bundle.getString(f47860k);
        b bVar = new b(i10);
        bVar.g(i11);
        bVar.f(i12);
        bVar.h(string);
        return bVar.e();
    }

    @androidx.media3.common.util.h1
    public Bundle b() {
        Bundle bundle = new Bundle();
        int i10 = this.f47861a;
        if (i10 != 0) {
            bundle.putInt(f47857h, i10);
        }
        int i11 = this.f47862b;
        if (i11 != 0) {
            bundle.putInt(f47858i, i11);
        }
        int i12 = this.f47863c;
        if (i12 != 0) {
            bundle.putInt(f47859j, i12);
        }
        String str = this.f47864d;
        if (str != null) {
            bundle.putString(f47860k, str);
        }
        return bundle;
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f47861a == e0Var.f47861a && this.f47862b == e0Var.f47862b && this.f47863c == e0Var.f47863c && Objects.equals(this.f47864d, e0Var.f47864d);
    }

    public int hashCode() {
        int i10 = (((((527 + this.f47861a) * 31) + this.f47862b) * 31) + this.f47863c) * 31;
        String str = this.f47864d;
        return i10 + (str == null ? 0 : str.hashCode());
    }

    @androidx.media3.common.util.h1
    @Deprecated
    public e0(int i10, @androidx.annotation.g0(from = 0) int i11, @androidx.annotation.g0(from = 0) int i12) {
        b bVar = new b(i10);
        bVar.g(i11);
        bVar.f(i12);
        this(bVar);
    }

    private e0(b bVar) {
        this.f47861a = bVar.f47865a;
        this.f47862b = bVar.f47866b;
        this.f47863c = bVar.f47867c;
        this.f47864d = bVar.f47868d;
    }
}