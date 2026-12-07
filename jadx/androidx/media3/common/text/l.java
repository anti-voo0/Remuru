package androidx.media3.common.text;

import android.os.Bundle;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: TextEmphasisSpan.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class l implements h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f48756d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f48757e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f48758f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f48759g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f48760h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f48761i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f48762j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f48763k = r1.k1(0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f48764l = Integer.toString(1, 36);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f48765m = Integer.toString(2, 36);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f48767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f48768c;

    /* JADX INFO: compiled from: TextEmphasisSpan.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: TextEmphasisSpan.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public l(int i10, int i11, int i12) {
        this.f48766a = i10;
        this.f48767b = i11;
        this.f48768c = i12;
    }

    public static l a(Bundle bundle) {
        return new l(bundle.getInt(f48763k), bundle.getInt(f48764l), bundle.getInt(f48765m));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f48763k, this.f48766a);
        bundle.putInt(f48764l, this.f48767b);
        bundle.putInt(f48765m, this.f48768c);
        return bundle;
    }
}