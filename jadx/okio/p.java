package okio;

import java.io.IOException;
import javax.crypto.Cipher;
import javax.crypto.ShortBufferException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CipherSink.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0014\u0010 \u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lokio/p;", "Lokio/a1;", "Lokio/m;", "sink", "Ljavax/crypto/Cipher;", "cipher", "<init>", "(Lokio/m;Ljavax/crypto/Cipher;)V", "Lokio/l;", "source", "", "remaining", "", "c", "(Lokio/l;J)I", "", "a", "()Ljava/lang/Throwable;", "byteCount", "", "m3", "(Lokio/l;J)V", "flush", "()V", "Lokio/f1;", "I", "()Lokio/f1;", "close", "Lokio/m;", "b", "Ljavax/crypto/Cipher;", "()Ljavax/crypto/Cipher;", "blockSize", "", "d", "Z", "closed", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCipherSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CipherSink.kt\nokio/CipherSink\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,148:1\n1#2:149\n86#3:150\n*S KotlinDebug\n*F\n+ 1 CipherSink.kt\nokio/CipherSink\n*L\n47#1:150\n*E\n"})
public final class p implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final m f115910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Cipher f115911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f115912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f115913d;

    public p(@qd.l m sink, @qd.l Cipher cipher) {
        Intrinsics.p(sink, "sink");
        Intrinsics.p(cipher, "cipher");
        this.f115910a = sink;
        this.f115911b = cipher;
        int blockSize = cipher.getBlockSize();
        this.f115912c = blockSize;
        if (blockSize > 0) {
            return;
        }
        throw new IllegalArgumentException(("Block cipher required " + cipher).toString());
    }

    private final Throwable a() {
        int outputSize = this.f115911b.getOutputSize(0);
        Throwable th = null;
        if (outputSize == 0) {
            return null;
        }
        if (outputSize > 8192) {
            try {
                m mVar = this.f115910a;
                byte[] bArrDoFinal = this.f115911b.doFinal();
                Intrinsics.o(bArrDoFinal, "doFinal(...)");
                mVar.write(bArrDoFinal);
                return null;
            } catch (Throwable th2) {
                return th2;
            }
        }
        l buffer = this.f115910a.getBuffer();
        x0 x0VarG0 = buffer.g0(outputSize);
        try {
            int iDoFinal = this.f115911b.doFinal(x0VarG0.f115987a, x0VarG0.f115989c);
            x0VarG0.f115989c += iDoFinal;
            buffer.a0(buffer.size() + ((long) iDoFinal));
        } catch (Throwable th3) {
            th = th3;
        }
        if (x0VarG0.f115988b == x0VarG0.f115989c) {
            buffer.f115892a = x0VarG0.b();
            y0.d(x0VarG0);
        }
        return th;
    }

    private final int c(l lVar, long j10) throws IOException, ShortBufferException {
        x0 x0Var = lVar.f115892a;
        Intrinsics.m(x0Var);
        int iMin = (int) Math.min(j10, x0Var.f115989c - x0Var.f115988b);
        l buffer = this.f115910a.getBuffer();
        int outputSize = this.f115911b.getOutputSize(iMin);
        int i10 = iMin;
        while (outputSize > 8192) {
            int i11 = this.f115912c;
            if (i10 <= i11) {
                m mVar = this.f115910a;
                byte[] bArrUpdate = this.f115911b.update(lVar.y3(j10));
                Intrinsics.o(bArrUpdate, "update(...)");
                mVar.write(bArrUpdate);
                return (int) j10;
            }
            i10 -= i11;
            outputSize = this.f115911b.getOutputSize(i10);
        }
        x0 x0VarG0 = buffer.g0(outputSize);
        int iUpdate = this.f115911b.update(x0Var.f115987a, x0Var.f115988b, i10, x0VarG0.f115987a, x0VarG0.f115989c);
        x0VarG0.f115989c += iUpdate;
        buffer.a0(buffer.size() + ((long) iUpdate));
        if (x0VarG0.f115988b == x0VarG0.f115989c) {
            buffer.f115892a = x0VarG0.b();
            y0.d(x0VarG0);
        }
        this.f115910a.W2();
        lVar.a0(lVar.size() - ((long) i10));
        int i12 = x0Var.f115988b + i10;
        x0Var.f115988b = i12;
        if (i12 == x0Var.f115989c) {
            lVar.f115892a = x0Var.b();
            y0.d(x0Var);
        }
        return i10;
    }

    @Override // okio.a1
    @qd.l
    public f1 I() {
        return this.f115910a.I();
    }

    @qd.l
    public final Cipher b() {
        return this.f115911b;
    }

    @Override // okio.a1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f115913d) {
            return;
        }
        this.f115913d = true;
        Throwable thA = a();
        try {
            this.f115910a.close();
        } catch (Throwable th) {
            if (thA == null) {
                thA = th;
            }
        }
        if (thA != null) {
            throw thA;
        }
    }

    @Override // okio.a1, java.io.Flushable
    public void flush() throws IOException {
        this.f115910a.flush();
    }

    @Override // okio.a1
    public void m3(@qd.l l source, long j10) throws IOException {
        Intrinsics.p(source, "source");
        i.e(source.size(), 0L, j10);
        if (this.f115913d) {
            throw new IllegalStateException("closed");
        }
        long jC = j10;
        while (jC > 0) {
            jC -= (long) c(source, jC);
        }
    }
}