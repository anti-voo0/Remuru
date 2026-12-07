package androidx.media3.exoplayer.source;

import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.s3;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: SampleStream.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public interface q1 {

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public static final int f53715a1 = 1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public static final int f53716b1 = 2;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public static final int f53717c1 = 4;

    /* JADX INFO: compiled from: SampleStream.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: SampleStream.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    void b() throws IOException;

    boolean isReady();

    int o(s3 s3Var, DecoderInputBuffer decoderInputBuffer, int i10);

    int r(long j10);
}