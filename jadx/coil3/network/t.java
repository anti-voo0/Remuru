package coil3.network;

import java.io.IOException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.m0;
import okio.s0;
import okio.v;
import okio.v0;

/* JADX INFO: compiled from: NetworkClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0083@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006 "}, d2 = {"Lcoil3/network/t;", "Lcoil3/network/r;", "Lokio/n;", "source", "c", "(Lokio/n;)Lokio/n;", "Lokio/m;", "sink", "", "i", "(Lokio/n;Lokio/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokio/v;", "fileSystem", "Lokio/s0;", "path", "k", "(Lokio/n;Lokio/v;Lokio/s0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lokio/n;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lokio/n;", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nNetworkClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkClient.kt\ncoil3/network/SourceResponseBody\n+ 2 FileSystem.kt\nokio/FileSystem\n+ 3 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,136:1\n80#2:137\n165#2:138\n81#2:139\n82#2:144\n52#3,4:140\n60#3,10:145\n56#3,18:155\n*S KotlinDebug\n*F\n+ 1 NetworkClient.kt\ncoil3/network/SourceResponseBody\n*L\n127#1:137\n127#1:138\n127#1:139\n127#1:144\n127#1:140,4\n127#1:145,10\n127#1:155,18\n*E\n"})
final class t implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final okio.n f69394a;

    private /* synthetic */ t(okio.n nVar) {
        this.f69394a = nVar;
    }

    public static final /* synthetic */ t a(okio.n nVar) {
        return new t(nVar);
    }

    public static void b(okio.n nVar) throws IOException {
        nVar.close();
    }

    @qd.l
    public static okio.n c(@qd.l okio.n nVar) {
        return nVar;
    }

    public static boolean d(okio.n nVar, Object obj) {
        return (obj instanceof t) && Intrinsics.g(nVar, ((t) obj).f69394a);
    }

    public static final boolean e(okio.n nVar, okio.n nVar2) {
        return Intrinsics.g(nVar, nVar2);
    }

    public static int f(okio.n nVar) {
        return nVar.hashCode();
    }

    public static String g(okio.n nVar) {
        return "SourceResponseBody(source=" + nVar + ')';
    }

    @qd.m
    public static Object i(okio.n nVar, @qd.l okio.m mVar, @qd.l Continuation<? super Unit> continuation) throws IOException {
        nVar.x2(mVar);
        return Unit.f107790a;
    }

    @qd.m
    public static Object k(okio.n nVar, @qd.l v vVar, @qd.l s0 s0Var, @qd.l Continuation<? super Unit> continuation) throws Throwable {
        okio.m mVarD = m0.d(vVar.K(s0Var, false));
        try {
            Boxing.g(nVar.x2(mVarD));
            try {
                ((v0) mVarD).close();
                th = null;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                ((v0) mVarD).close();
            } catch (Throwable th3) {
                ExceptionsKt.a(th, th3);
            }
        }
        if (th == null) {
            return Unit.f107790a;
        }
        throw th;
    }

    @Override // coil3.network.r
    @qd.m
    public Object E(@qd.l okio.m mVar, @qd.l Continuation<? super Unit> continuation) throws IOException {
        this.f69394a.x2(mVar);
        return Unit.f107790a;
    }

    @Override // java.lang.AutoCloseable
    public void close() throws IOException {
        this.f69394a.close();
    }

    @Override // coil3.network.r
    @qd.m
    public Object e4(@qd.l v vVar, @qd.l s0 s0Var, @qd.l Continuation<? super Unit> continuation) {
        return k(this.f69394a, vVar, s0Var, continuation);
    }

    public boolean equals(Object obj) {
        return d(this.f69394a, obj);
    }

    public final /* synthetic */ okio.n h() {
        return this.f69394a;
    }

    public int hashCode() {
        return this.f69394a.hashCode();
    }

    public String toString() {
        return g(this.f69394a);
    }
}