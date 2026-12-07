package coil3.decode;

import coil3.decode.u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.m0;
import okio.s0;

/* JADX INFO: compiled from: ImageSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b\u001a\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u001b\u0010 R\u001c\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0018\u0010+\u001a\u00060'j\u0002`(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, d2 = {"Lcoil3/decode/t;", "Lcoil3/decode/u;", "Lokio/s0;", "file", "Lokio/v;", "fileSystem", "", "diskCacheKey", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "closeable", "Lcoil3/decode/u$a;", "metadata", "<init>", "(Lokio/s0;Lokio/v;Ljava/lang/String;Ljava/lang/AutoCloseable;Lcoil3/decode/u$a;)V", "", "a", "()V", "Lokio/n;", "source", "()Lokio/n;", "i1", "()Lokio/s0;", "s2", "close", "Lokio/s0;", "c", "b", "Lokio/v;", "X", "()Lokio/v;", "Ljava/lang/String;", "()Ljava/lang/String;", "d", "Ljava/lang/AutoCloseable;", "e", "Lcoil3/decode/u$a;", "getMetadata", "()Lcoil3/decode/u$a;", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "f", "Ljava/lang/Object;", "lock", "", "g", "Z", "isClosed", "h", "Lokio/n;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSource.kt\ncoil3/decode/FileImageSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,188:1\n1#2:189\n*E\n"})
public final class t implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final s0 f68934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final okio.v f68935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final String f68936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final AutoCloseable f68937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final u.a f68938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Object f68939f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f68940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private okio.n f68941h;

    public t(@qd.l s0 s0Var, @qd.l okio.v vVar, @qd.m String str, @qd.m AutoCloseable autoCloseable, @qd.m u.a aVar) {
        this.f68934a = s0Var;
        this.f68935b = vVar;
        this.f68936c = str;
        this.f68937d = autoCloseable;
        this.f68938e = aVar;
    }

    private final void a() {
        if (this.f68940g) {
            throw new IllegalStateException("closed");
        }
    }

    @Override // coil3.decode.u
    @qd.l
    public okio.v X() {
        return this.f68935b;
    }

    @qd.m
    public final String b() {
        return this.f68936c;
    }

    @qd.l
    public final s0 c() {
        return this.f68934a;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.f68939f) {
            try {
                this.f68940g = true;
                okio.n nVar = this.f68941h;
                if (nVar != null) {
                    coil3.util.j0.h(nVar);
                }
                AutoCloseable autoCloseable = this.f68937d;
                if (autoCloseable != null) {
                    coil3.util.j0.i(autoCloseable);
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
        s0 s0Var;
        synchronized (this.f68939f) {
            a();
            s0Var = this.f68934a;
        }
        return s0Var;
    }

    @Override // coil3.decode.u
    @qd.m
    public u.a getMetadata() {
        return this.f68938e;
    }

    @Override // coil3.decode.u
    @qd.m
    public okio.n i1() {
        okio.n nVar;
        synchronized (this.f68939f) {
            a();
            nVar = this.f68941h;
        }
        return nVar;
    }

    @Override // coil3.decode.u
    @qd.l
    public s0 s2() {
        return file();
    }

    @Override // coil3.decode.u
    @qd.l
    public okio.n source() {
        synchronized (this.f68939f) {
            a();
            okio.n nVar = this.f68941h;
            if (nVar != null) {
                return nVar;
            }
            okio.n nVarE = m0.e(this.f68935b.M(this.f68934a));
            this.f68941h = nVarE;
            return nVarE;
        }
    }
}