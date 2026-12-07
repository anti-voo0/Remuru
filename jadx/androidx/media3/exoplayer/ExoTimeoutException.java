package androidx.media3.exoplayer;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class ExoTimeoutException extends RuntimeException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f50303b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f50304c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f50305d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f50306e = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f50307a;

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public ExoTimeoutException(int i10) {
        super(a(i10));
        this.f50307a = i10;
    }

    private static String a(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? "Undefined timeout." : "Detaching surface timed out." : "Setting foreground mode timed out." : "Player release timed out.";
    }
}