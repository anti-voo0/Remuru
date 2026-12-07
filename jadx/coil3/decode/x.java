package coil3.decode;

import coil3.decode.u;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.m0;
import okio.s0;
import okio.v0;

/* JADX INFO: compiled from: ImageSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u00060\u001bj\u0002`\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcoil3/decode/x;", "Lcoil3/decode/u;", "Lokio/n;", "source", "Lokio/v;", "fileSystem", "Lcoil3/decode/u$a;", "metadata", "<init>", "(Lokio/n;Lokio/v;Lcoil3/decode/u$a;)V", "", "a", "()V", "()Lokio/n;", "i1", "Lokio/s0;", "file", "()Lokio/s0;", "s2", "close", "Lokio/v;", "X", "()Lokio/v;", "b", "Lcoil3/decode/u$a;", "getMetadata", "()Lcoil3/decode/u$a;", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "c", "Ljava/lang/Object;", "lock", "", "d", "Z", "isClosed", "e", "Lokio/n;", "f", "Lokio/s0;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSource.kt\ncoil3/decode/SourceImageSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FileSystem.kt\nokio/FileSystem\n+ 4 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,188:1\n1#2:189\n80#3:190\n165#3:191\n81#3:192\n82#3:197\n52#4,4:193\n60#4,10:198\n56#4,18:208\n*S KotlinDebug\n*F\n+ 1 ImageSource.kt\ncoil3/decode/SourceImageSource\n*L\n166#1:190\n166#1:191\n166#1:192\n166#1:197\n166#1:193,4\n166#1:198,10\n166#1:208,18\n*E\n"})
public final class x implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final okio.v f68945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final u.a f68946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Object f68947c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f68948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private okio.n f68949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private s0 f68950f;

    public x(@qd.l okio.n nVar, @qd.l okio.v vVar, @qd.m u.a aVar) {
        this.f68945a = vVar;
        this.f68946b = aVar;
        this.f68949e = nVar;
    }

    private final void a() {
        if (this.f68948d) {
            throw new IllegalStateException("closed");
        }
    }

    @Override // coil3.decode.u
    @qd.l
    public okio.v X() {
        return this.f68945a;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.f68947c) {
            try {
                this.f68948d = true;
                okio.n nVar = this.f68949e;
                if (nVar != null) {
                    coil3.util.j0.h(nVar);
                }
                s0 s0Var = this.f68950f;
                if (s0Var != null) {
                    this.f68945a.q(s0Var);
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // coil3.decode.u
    @qd.l
    public s0 file() {
        Throwable th;
        synchronized (this.f68947c) {
            a();
            s0 s0Var = this.f68950f;
            if (s0Var != null) {
                return s0Var;
            }
            s0 s0VarC = coil3.util.n.c(this.f68945a);
            okio.m mVarD = m0.d(this.f68945a.K(s0VarC, false));
            try {
                okio.n nVar = this.f68949e;
                Intrinsics.m(nVar);
                v0 v0Var = (v0) mVarD;
                v0Var.o3(nVar);
                try {
                    v0Var.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    ((v0) mVarD).close();
                } catch (Throwable th4) {
                    ExceptionsKt.a(th3, th4);
                }
                th = th3;
            }
            if (th != null) {
                throw th;
            }
            this.f68949e = null;
            this.f68950f = s0VarC;
            return s0VarC;
        }
    }

    @Override // coil3.decode.u
    @qd.m
    public u.a getMetadata() {
        return this.f68946b;
    }

    @Override // coil3.decode.u
    @qd.l
    public okio.n i1() {
        return source();
    }

    @Override // coil3.decode.u
    @qd.m
    public s0 s2() {
        s0 s0Var;
        synchronized (this.f68947c) {
            a();
            s0Var = this.f68950f;
        }
        return s0Var;
    }

    @Override // coil3.decode.u
    @qd.l
    public okio.n source() {
        synchronized (this.f68947c) {
            a();
            okio.n nVar = this.f68949e;
            if (nVar != null) {
                return nVar;
            }
            okio.v vVar = this.f68945a;
            s0 s0Var = this.f68950f;
            Intrinsics.m(s0Var);
            okio.n nVarE = m0.e(vVar.M(s0Var));
            this.f68949e = nVarE;
            return nVarE;
        }
    }
}