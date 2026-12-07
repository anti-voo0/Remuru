package coil3.disk;

import java.io.EOFException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okio.a1;
import okio.f1;
import qd.l;

/* JADX INFO: compiled from: FaultHidingSink.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0016\u0010\u0007\u001a\u0012\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0013H\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R$\u0010\u0007\u001a\u0012\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\u0004\u0012\u00020\u00060\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcoil3/disk/e;", "Lokio/a1;", "delegate", "Lkotlin/Function1;", "Ljava/io/IOException;", "Lokio/IOException;", "", "onException", "<init>", "(Lokio/a1;Lkotlin/jvm/functions/Function1;)V", "Lokio/l;", "source", "", "byteCount", "m3", "(Lokio/l;J)V", "flush", "()V", "close", "Lokio/f1;", "I", "()Lokio/f1;", "a", "Lokio/a1;", "b", "Lkotlin/jvm/functions/Function1;", "", "c", "Z", "hasErrors", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final a1 f69003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final Function1<IOException, Unit> f69004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f69005c;

    /* JADX WARN: Multi-variable type inference failed */
    public e(@l a1 a1Var, @l Function1<? super IOException, Unit> function1) {
        this.f69003a = a1Var;
        this.f69004b = function1;
    }

    @Override // okio.a1
    @l
    public f1 I() {
        return this.f69003a.I();
    }

    @Override // okio.a1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f69003a.close();
        } catch (IOException e10) {
            this.f69005c = true;
            this.f69004b.invoke(e10);
        }
    }

    @Override // okio.a1, java.io.Flushable
    public void flush() {
        try {
            this.f69003a.flush();
        } catch (IOException e10) {
            this.f69005c = true;
            this.f69004b.invoke(e10);
        }
    }

    @Override // okio.a1
    public void m3(@l okio.l lVar, long j10) throws EOFException {
        if (this.f69005c) {
            lVar.skip(j10);
            return;
        }
        try {
            this.f69003a.m3(lVar, j10);
        } catch (IOException e10) {
            this.f69005c = true;
            this.f69004b.invoke(e10);
        }
    }
}