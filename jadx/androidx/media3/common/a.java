package androidx.media3.common;

import android.view.View;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: AdOverlayInfo.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f47568d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f47569e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f47570f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f47571g = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f47572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    public final String f47574c;

    /* JADX INFO: renamed from: androidx.media3.common.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdOverlayInfo.java */
    public static final class C0426a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f47575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f47576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        private String f47577c;

        public C0426a(View view, int i10) {
            this.f47575a = view;
            this.f47576b = i10;
        }

        public a a() {
            return new a(this.f47575a, this.f47576b, this.f47577c);
        }

        @y5.a
        public C0426a b(@androidx.annotation.q0 String str) {
            this.f47577c = str;
            return this;
        }
    }

    /* JADX INFO: compiled from: AdOverlayInfo.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    @androidx.media3.common.util.h1
    @Deprecated
    public a(View view, int i10) {
        this(view, i10, null);
    }

    @androidx.media3.common.util.h1
    @Deprecated
    public a(View view, int i10, @androidx.annotation.q0 String str) {
        this.f47572a = view;
        this.f47573b = i10;
        this.f47574c = str;
    }
}