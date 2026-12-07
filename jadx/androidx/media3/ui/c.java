package androidx.media3.ui;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: CaptionStyleCompat.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f58082g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f58083h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f58084i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f58085j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f58086k = 4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f58087l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c f58088m = new c(-1, -16777216, 0, 0, -1, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f58089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f58090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f58091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f58092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f58093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    public final Typeface f58094f;

    /* JADX INFO: compiled from: CaptionStyleCompat.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public c(int i10, int i11, int i12, int i13, int i14, @androidx.annotation.q0 Typeface typeface) {
        this.f58089a = i10;
        this.f58090b = i11;
        this.f58091c = i12;
        this.f58092d = i13;
        this.f58093e = i14;
        this.f58094f = typeface;
    }

    public static c a(CaptioningManager.CaptionStyle captionStyle) {
        return new c(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f58088m.f58089a, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f58088m.f58090b, captionStyle.hasWindowColor() ? captionStyle.windowColor : f58088m.f58091c, captionStyle.hasEdgeType() ? captionStyle.edgeType : f58088m.f58092d, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f58088m.f58093e, captionStyle.getTypeface());
    }
}