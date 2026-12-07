package androidx.media3.decoder;

import androidx.annotation.q0;
import androidx.media3.common.e1;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@h1
public class DecoderInputBuffer extends androidx.media3.decoder.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f50207j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f50208k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f50209l = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    public m0 f50210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f50211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    public ByteBuffer f50212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f50213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f50214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    public ByteBuffer f50215g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f50216h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f50217i;

    public static final class InsufficientCapacityException extends IllegalStateException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f50218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f50219b;

        public InsufficientCapacityException(int i10, int i11) {
            super(androidx.compose.runtime.collection.e.a("Buffer too small (", i10, " < ", i11, ")"));
            this.f50218a = i10;
            this.f50219b = i11;
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    static {
        e1.a("media3.decoder");
    }

    public DecoderInputBuffer(int i10, int i11) {
        this.f50211c = new c();
        this.f50216h = i10;
        this.f50217i = i11;
    }

    private ByteBuffer p(int i10) {
        int i11 = this.f50216h;
        if (i11 == 1) {
            return ByteBuffer.allocate(i10);
        }
        if (i11 == 2) {
            return ByteBuffer.allocateDirect(i10);
        }
        ByteBuffer byteBuffer = this.f50212d;
        throw new InsufficientCapacityException(byteBuffer == null ? 0 : byteBuffer.capacity(), i10);
    }

    public static DecoderInputBuffer t() {
        return new DecoderInputBuffer(0, 0);
    }

    @Override // androidx.media3.decoder.a
    public void f() {
        super.f();
        ByteBuffer byteBuffer = this.f50212d;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f50215g;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f50213e = false;
    }

    @xc.d({"data"})
    public void q(int i10) {
        int i11 = i10 + this.f50217i;
        ByteBuffer byteBuffer = this.f50212d;
        if (byteBuffer == null) {
            this.f50212d = p(i11);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i12 = i11 + iPosition;
        if (iCapacity >= i12) {
            this.f50212d = byteBuffer;
            return;
        }
        ByteBuffer byteBufferP = p(i12);
        byteBufferP.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferP.put(byteBuffer);
        }
        this.f50212d = byteBufferP;
    }

    public final void r() {
        ByteBuffer byteBuffer = this.f50212d;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f50215g;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public final boolean s() {
        return h(1073741824);
    }

    @xc.d({"supplementalData"})
    public void u(int i10) {
        ByteBuffer byteBuffer = this.f50215g;
        if (byteBuffer == null || byteBuffer.capacity() < i10) {
            this.f50215g = ByteBuffer.allocate(i10);
        } else {
            this.f50215g.clear();
        }
    }

    public DecoderInputBuffer(int i10) {
        this(i10, 0);
    }
}