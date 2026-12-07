package okhttp3.internal.cache;

import java.io.EOFException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.a1;
import okio.x;
import qd.l;

/* JADX INFO: compiled from: FaultHidingSink.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0011R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018¨\u0006\u001a"}, d2 = {"Lokhttp3/internal/cache/e;", "Lokio/x;", "Lokio/a1;", "delegate", "Lkotlin/Function1;", "Ljava/io/IOException;", "", "onException", "<init>", "(Lokio/a1;Lkotlin/jvm/functions/Function1;)V", "Lokio/l;", "source", "", "byteCount", "m3", "(Lokio/l;J)V", "flush", "()V", "close", "b", "Lkotlin/jvm/functions/Function1;", "c", "()Lkotlin/jvm/functions/Function1;", "", "Z", "hasErrors", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class e extends x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final Function1<IOException, Unit> f114916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f114917c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public e(@l a1 delegate, @l Function1<? super IOException, Unit> onException) {
        super(delegate);
        Intrinsics.p(delegate, "delegate");
        Intrinsics.p(onException, "onException");
        this.f114916b = onException;
    }

    @l
    public final Function1<IOException, Unit> c() {
        return this.f114916b;
    }

    @Override // okio.x, okio.a1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f114917c) {
            return;
        }
        try {
            super.close();
        } catch (IOException e10) {
            this.f114917c = true;
            this.f114916b.invoke(e10);
        }
    }

    @Override // okio.x, okio.a1, java.io.Flushable
    public void flush() {
        if (this.f114917c) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e10) {
            this.f114917c = true;
            this.f114916b.invoke(e10);
        }
    }

    @Override // okio.x, okio.a1
    public void m3(@l okio.l source, long j10) throws EOFException {
        Intrinsics.p(source, "source");
        if (this.f114917c) {
            source.skip(j10);
            return;
        }
        try {
            super.m3(source, j10);
        } catch (IOException e10) {
            this.f114917c = true;
            this.f114916b.invoke(e10);
        }
    }
}