package androidx.media3.extractor;

import androidx.media3.common.util.h1;
import com.google.common.collect.k6;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;

/* JADX INFO: compiled from: Extractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f56483a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f56484b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f56485c = -1;

    /* JADX INFO: compiled from: Extractor.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    void a(long j10, long j11);

    @md.e
    default s b() {
        return this;
    }

    default List<w0> c() {
        return k6.I();
    }

    int d(t tVar, q0 q0Var) throws IOException;

    boolean e(t tVar) throws IOException;

    void f(u uVar);

    void release();
}