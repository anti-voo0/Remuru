package coil3.fetch;

import coil3.decode.x;
import coil3.fetch.e;
import coil3.fetch.j;
import coil3.request.p;
import coil3.t;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okio.m0;

/* JADX INFO: compiled from: ByteBufferFetcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcoil3/fetch/d;", "Lcoil3/fetch/j;", "Ljava/nio/ByteBuffer;", "data", "Lcoil3/request/p;", "options", "<init>", "(Ljava/nio/ByteBuffer;Lcoil3/request/p;)V", "Lcoil3/fetch/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/nio/ByteBuffer;", "b", "Lcoil3/request/p;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ByteBuffer f69025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final p f69026b;

    /* JADX INFO: compiled from: ByteBufferFetcher.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcoil3/fetch/d$a;", "Lcoil3/fetch/j$a;", "Ljava/nio/ByteBuffer;", "<init>", "()V", "data", "Lcoil3/request/p;", "options", "Lcoil3/t;", "imageLoader", "Lcoil3/fetch/j;", "b", "(Ljava/nio/ByteBuffer;Lcoil3/request/p;Lcoil3/t;)Lcoil3/fetch/j;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements j.a<ByteBuffer> {
        @Override // coil3.fetch.j.a
        public j a(ByteBuffer byteBuffer, p pVar, t tVar) {
            return new d(byteBuffer, pVar);
        }

        @qd.l
        public j b(@qd.l ByteBuffer byteBuffer, @qd.l p pVar, @qd.l t tVar) {
            return new d(byteBuffer, pVar);
        }
    }

    public d(@qd.l ByteBuffer byteBuffer, @qd.l p pVar) {
        this.f69025a = byteBuffer;
        this.f69026b = pVar;
    }

    @Override // coil3.fetch.j
    @qd.m
    public Object a(@qd.l Continuation<? super i> continuation) {
        return new o(new x(m0.e(new e.a(this.f69025a)), this.f69026b.g(), new coil3.decode.f(this.f69025a)), null, coil3.decode.h.MEMORY);
    }
}