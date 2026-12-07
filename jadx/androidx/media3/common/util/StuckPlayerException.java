package androidx.media3.common.util;

import androidx.camera.camera2.internal.y4;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@h1
public final class StuckPlayerException extends IllegalStateException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f48798c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f48799d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f48800e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f48801f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f48802g = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f48803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f48804b;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public StuckPlayerException(int i10, int i11) {
        super(a(i10, i11));
        this.f48803a = i10;
        this.f48804b = i11;
    }

    private static String a(int i10, int i11) {
        if (i10 == 0) {
            return y4.a("Player stuck buffering and not loading for ", i11, " ms");
        }
        if (i10 == 1) {
            return y4.a("Player stuck buffering with no progress for ", i11, " ms");
        }
        if (i10 == 2) {
            return y4.a("Player stuck playing with no progress for ", i11, " ms");
        }
        if (i10 == 3) {
            return y4.a("Player stuck playing without ending for ", i11, " ms");
        }
        if (i10 == 4) {
            return y4.a("Player stuck suppressed for ", i11, " ms");
        }
        throw new IllegalStateException();
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && StuckPlayerException.class == obj.getClass()) {
            StuckPlayerException stuckPlayerException = (StuckPlayerException) obj;
            if (this.f48803a == stuckPlayerException.f48803a && this.f48804b == stuckPlayerException.f48804b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f48803a) * 31) + this.f48804b;
    }
}