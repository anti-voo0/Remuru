package coil3.transition;

import android.graphics.drawable.Drawable;
import coil3.decode.h;
import coil3.n;
import coil3.request.t;
import coil3.size.f;
import coil3.transition.d;
import coil3.x;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: CrossfadeTransition.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0001\rB-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcoil3/transition/b;", "Lcoil3/transition/d;", "Lcoil3/transition/e;", "target", "Lcoil3/request/l;", "result", "", "durationMillis", "", "preferExactIntrinsicSize", "<init>", "(Lcoil3/transition/e;Lcoil3/request/l;IZ)V", "", "a", "()V", "Lcoil3/transition/e;", "b", "Lcoil3/request/l;", "c", "I", "()I", "d", "Z", "()Z", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCrossfadeTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CrossfadeTransition.kt\ncoil3/transition/CrossfadeTransition\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n1#2:68\n*E\n"})
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final e f69603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final coil3.request.l f69604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f69605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f69606d;

    /* JADX INFO: compiled from: CrossfadeTransition.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcoil3/transition/b$a;", "Lcoil3/transition/d$a;", "", "durationMillis", "", "preferExactIntrinsicSize", "<init>", "(IZ)V", "Lcoil3/transition/e;", "target", "Lcoil3/request/l;", "result", "Lcoil3/transition/d;", "a", "(Lcoil3/transition/e;Lcoil3/request/l;)Lcoil3/transition/d;", "c", "I", "b", "()I", "d", "Z", "()Z", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCrossfadeTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CrossfadeTransition.kt\ncoil3/transition/CrossfadeTransition$Factory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n1#2:68\n*E\n"})
    public static final class a implements d.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f69607c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f69608d;

        /* JADX WARN: Multi-variable type inference failed */
        @JvmOverloads
        public a() {
            this(0, 0 == true ? 1 : 0, 3, null);
        }

        @Override // coil3.transition.d.a
        @l
        public d a(@l e eVar, @l coil3.request.l lVar) {
            return !(lVar instanceof t) ? d.a.f69612b.a(eVar, lVar) : ((t) lVar).c() == h.MEMORY_CACHE ? d.a.f69612b.a(eVar, lVar) : new b(eVar, lVar, this.f69607c, this.f69608d);
        }

        public final int b() {
            return this.f69607c;
        }

        public final boolean c() {
            return this.f69608d;
        }

        @JvmOverloads
        public a(int i10) {
            this(i10, false, 2, null);
        }

        @JvmOverloads
        public a(int i10, boolean z10) {
            this.f69607c = i10;
            this.f69608d = z10;
            if (i10 <= 0) {
                throw new IllegalArgumentException("durationMillis must be > 0.");
            }
        }

        public /* synthetic */ a(int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 200 : i10, (i11 & 2) != 0 ? false : z10);
        }
    }

    @JvmOverloads
    public b(@l e eVar, @l coil3.request.l lVar) {
        this(eVar, lVar, 0, false, 12, null);
    }

    @Override // coil3.transition.d
    public void a() {
        Drawable drawableB = this.f69603a.b();
        n nVarI0 = this.f69604b.i0();
        Drawable drawableB2 = nVarI0 != null ? x.b(nVarI0, this.f69603a.getView().getResources()) : null;
        f fVarZ = this.f69604b.getRequest().z();
        int i10 = this.f69605c;
        coil3.request.l lVar = this.f69604b;
        coil3.transition.a aVar = new coil3.transition.a(drawableB, drawableB2, fVarZ, i10, ((lVar instanceof t) && ((t) lVar).f()) ? false : true, this.f69606d);
        coil3.request.l lVar2 = this.f69604b;
        if (lVar2 instanceof t) {
            this.f69603a.c(x.e(aVar));
        } else {
            if (!(lVar2 instanceof coil3.request.e)) {
                throw new NoWhenBranchMatchedException();
            }
            this.f69603a.d(x.e(aVar));
        }
    }

    public final int b() {
        return this.f69605c;
    }

    public final boolean c() {
        return this.f69606d;
    }

    @JvmOverloads
    public b(@l e eVar, @l coil3.request.l lVar, int i10) {
        this(eVar, lVar, i10, false, 8, null);
    }

    @JvmOverloads
    public b(@l e eVar, @l coil3.request.l lVar, int i10, boolean z10) {
        this.f69603a = eVar;
        this.f69604b = lVar;
        this.f69605c = i10;
        this.f69606d = z10;
        if (i10 <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.");
        }
    }

    public /* synthetic */ b(e eVar, coil3.request.l lVar, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, lVar, (i11 & 4) != 0 ? 200 : i10, (i11 & 8) != 0 ? false : z10);
    }
}