package okio;

import java.io.IOException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CipherSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0014\u0010\u001e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!¨\u0006%"}, d2 = {"Lokio/q;", "Lokio/c1;", "Lokio/n;", "source", "Ljavax/crypto/Cipher;", "cipher", "<init>", "(Lokio/n;Ljavax/crypto/Cipher;)V", "", "c", "()V", "d", "a", "Lokio/l;", "sink", "", "byteCount", "D4", "(Lokio/l;J)J", "Lokio/f1;", "I", "()Lokio/f1;", "close", "Lokio/n;", "b", "Ljavax/crypto/Cipher;", "()Ljavax/crypto/Cipher;", "", "blockSize", "Lokio/l;", "buffer", "", "e", "Z", "final", "f", "closed", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCipherSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CipherSource.kt\nokio/CipherSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
public final class q implements c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n f115914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Cipher f115915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f115916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final l f115917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f115918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f115919f;

    public q(@qd.l n source, @qd.l Cipher cipher) {
        Intrinsics.p(source, "source");
        Intrinsics.p(cipher, "cipher");
        this.f115914a = source;
        this.f115915b = cipher;
        int blockSize = cipher.getBlockSize();
        this.f115916c = blockSize;
        this.f115917d = new l();
        if (blockSize > 0) {
            return;
        }
        throw new IllegalArgumentException(("Block cipher required " + cipher).toString());
    }

    private final void a() throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        int outputSize = this.f115915b.getOutputSize(0);
        if (outputSize == 0) {
            return;
        }
        x0 x0VarG0 = this.f115917d.g0(outputSize);
        int iDoFinal = this.f115915b.doFinal(x0VarG0.f115987a, x0VarG0.f115988b);
        x0VarG0.f115989c += iDoFinal;
        l lVar = this.f115917d;
        lVar.a0(lVar.size() + ((long) iDoFinal));
        if (x0VarG0.f115988b == x0VarG0.f115989c) {
            this.f115917d.f115892a = x0VarG0.b();
            y0.d(x0VarG0);
        }
    }

    private final void c() throws BadPaddingException, IllegalBlockSizeException, IOException, ShortBufferException {
        while (this.f115917d.size() == 0 && !this.f115918e) {
            if (this.f115914a.c4()) {
                this.f115918e = true;
                a();
                return;
            }
            d();
        }
    }

    private final void d() throws BadPaddingException, IllegalBlockSizeException, IOException, ShortBufferException {
        x0 x0Var = this.f115914a.getBuffer().f115892a;
        Intrinsics.m(x0Var);
        int i10 = x0Var.f115989c - x0Var.f115988b;
        int outputSize = this.f115915b.getOutputSize(i10);
        int i11 = i10;
        while (outputSize > 8192) {
            int i12 = this.f115916c;
            if (i11 <= i12) {
                this.f115918e = true;
                l lVar = this.f115917d;
                byte[] bArrDoFinal = this.f115915b.doFinal(this.f115914a.L1());
                Intrinsics.o(bArrDoFinal, "doFinal(...)");
                lVar.n0(bArrDoFinal);
                return;
            }
            i11 -= i12;
            outputSize = this.f115915b.getOutputSize(i11);
        }
        x0 x0VarG0 = this.f115917d.g0(outputSize);
        int iUpdate = this.f115915b.update(x0Var.f115987a, x0Var.f115988b, i11, x0VarG0.f115987a, x0VarG0.f115988b);
        this.f115914a.skip(i11);
        x0VarG0.f115989c += iUpdate;
        l lVar2 = this.f115917d;
        lVar2.a0(lVar2.size() + ((long) iUpdate));
        if (x0VarG0.f115988b == x0VarG0.f115989c) {
            this.f115917d.f115892a = x0VarG0.b();
            y0.d(x0VarG0);
        }
    }

    @Override // okio.c1
    public long D4(@qd.l l sink, long j10) throws BadPaddingException, IllegalBlockSizeException, IOException, ShortBufferException {
        Intrinsics.p(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("byteCount < 0: ", j10).toString());
        }
        if (this.f115919f) {
            throw new IllegalStateException("closed");
        }
        if (j10 == 0) {
            return 0L;
        }
        c();
        return this.f115917d.D4(sink, j10);
    }

    @Override // okio.c1
    @qd.l
    public f1 I() {
        return this.f115914a.I();
    }

    @qd.l
    public final Cipher b() {
        return this.f115915b;
    }

    @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f115919f = true;
        this.f115914a.close();
    }
}