package androidx.media3.extractor.mkv;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.h1;
import androidx.media3.extractor.t;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: EbmlProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f55769a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f55770b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f55771c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f55772d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f55773e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f55774f = 5;

    /* JADX INFO: compiled from: EbmlProcessor.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    void a(int i10) throws ParserException;

    void b(int i10, double d10) throws ParserException;

    void c(int i10, int i11, t tVar) throws IOException;

    void d(int i10, long j10) throws ParserException;

    void e(int i10, String str) throws ParserException;

    void f(int i10, long j10, long j11) throws ParserException;

    int g(int i10);

    boolean h(int i10);
}