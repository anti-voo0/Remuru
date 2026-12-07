package coil3.network;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0083@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0018"}, d2 = {"Lcoil3/network/a;", "Lcoil3/network/p;", "Lokio/o;", "bytes", "b", "(Lokio/o;)Lokio/o;", "Lokio/m;", "sink", "", "h", "(Lokio/o;Lokio/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lokio/o;", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
final class a implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final okio.o f69288a;

    private /* synthetic */ a(okio.o oVar) {
        this.f69288a = oVar;
    }

    public static final /* synthetic */ a a(okio.o oVar) {
        return new a(oVar);
    }

    @qd.l
    public static okio.o b(@qd.l okio.o oVar) {
        return oVar;
    }

    public static boolean c(okio.o oVar, Object obj) {
        return (obj instanceof a) && Intrinsics.g(oVar, ((a) obj).f69288a);
    }

    public static final boolean d(okio.o oVar, okio.o oVar2) {
        return Intrinsics.g(oVar, oVar2);
    }

    public static int e(okio.o oVar) {
        return oVar.hashCode();
    }

    public static String f(okio.o oVar) {
        return "ByteStringNetworkRequestBody(bytes=" + oVar + ')';
    }

    @qd.m
    public static Object h(okio.o oVar, @qd.l okio.m mVar, @qd.l Continuation<? super Unit> continuation) throws IOException {
        mVar.v2(oVar);
        return Unit.f107790a;
    }

    @Override // coil3.network.p
    @qd.m
    public Object E(@qd.l okio.m mVar, @qd.l Continuation<? super Unit> continuation) throws IOException {
        mVar.v2(this.f69288a);
        return Unit.f107790a;
    }

    public boolean equals(Object obj) {
        return c(this.f69288a, obj);
    }

    public final /* synthetic */ okio.o g() {
        return this.f69288a;
    }

    public int hashCode() {
        return this.f69288a.hashCode();
    }

    public String toString() {
        return f(this.f69288a);
    }
}