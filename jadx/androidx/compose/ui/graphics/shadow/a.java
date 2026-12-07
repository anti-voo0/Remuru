package androidx.compose.ui.graphics.shadow;

import androidx.collection.r2;
import androidx.compose.animation.v0;
import androidx.compose.foundation.h4;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.graphics.w4;
import androidx.compose.ui.unit.x;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidShadowContext.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001&B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u0006j\u0002`\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010\u0005R*\u0010(\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006j\u0004\u0018\u0001`\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010'R*\u0010)\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f\u0018\u00010\u0006j\u0004\u0018\u0001`\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010*¨\u0006,"}, d2 = {"Landroidx/compose/ui/graphics/shadow/a;", "Landroidx/compose/ui/graphics/shadow/k;", "Landroidx/compose/ui/graphics/shadow/g;", "Landroidx/compose/ui/graphics/shadow/j;", "<init>", "()V", "Landroidx/collection/r2;", "Landroidx/compose/ui/graphics/shadow/a$a;", "Landroidx/compose/ui/graphics/shadow/f;", "Landroidx/compose/ui/graphics/shadow/DropShadowCache;", "f", "()Landroidx/collection/r2;", "Landroidx/compose/ui/graphics/shadow/i;", "Landroidx/compose/ui/graphics/shadow/InnerShadowCache;", "g", "h", "()Landroidx/compose/ui/graphics/shadow/a$a;", "Landroidx/compose/ui/graphics/j5;", "shape", "Lo0/n;", "size", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/graphics/shadow/l;", "shadow", "d", "(Landroidx/compose/ui/graphics/j5;JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/graphics/shadow/l;)Landroidx/compose/ui/graphics/shadow/f;", "b", "(Landroidx/compose/ui/graphics/j5;JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/graphics/shadow/l;)Landroidx/compose/ui/graphics/shadow/i;", "Landroidx/compose/ui/graphics/shadow/e;", "c", "(Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)Landroidx/compose/ui/graphics/shadow/e;", "Landroidx/compose/ui/graphics/shadow/h;", "e", "(Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)Landroidx/compose/ui/graphics/shadow/h;", "", "a", "Landroidx/collection/r2;", "dropShadowCache", "innerShadowCache", "Landroidx/compose/ui/graphics/shadow/a$a;", "shadowKey", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidShadowContext.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidShadowContext.android.kt\nandroidx/compose/ui/graphics/shadow/AndroidShadowContext\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n1#2:129\n*E\n"})
final class a implements k, g, j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private r2<C0236a, f> f32905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private r2<C0236a, i> f32906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private C0236a f32907e;

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.shadow.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidShadowContext.android.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JD\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010$\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010'R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010(\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010+R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010,\u001a\u0004\b-\u0010\u0013\"\u0004\b.\u0010/R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u00100\u001a\u0004\b1\u0010\u0015\"\u0004\b2\u00103R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u00104\u001a\u0004\b5\u0010\u0017\"\u0004\b6\u00107¨\u00068"}, d2 = {"Landroidx/compose/ui/graphics/shadow/a$a;", "", "Landroidx/compose/ui/graphics/j5;", "shape", "Lo0/n;", "size", "Landroidx/compose/ui/unit/x;", "layoutDirection", "", "density", "Landroidx/compose/ui/graphics/shadow/l;", "shadow", "<init>", "(Landroidx/compose/ui/graphics/j5;JLandroidx/compose/ui/unit/x;FLandroidx/compose/ui/graphics/shadow/l;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()Landroidx/compose/ui/graphics/j5;", "b", "()J", "c", "()Landroidx/compose/ui/unit/x;", "d", "()F", "e", "()Landroidx/compose/ui/graphics/shadow/l;", "f", "(Landroidx/compose/ui/graphics/j5;JLandroidx/compose/ui/unit/x;FLandroidx/compose/ui/graphics/shadow/l;)Landroidx/compose/ui/graphics/shadow/a$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/graphics/j5;", "k", "p", "(Landroidx/compose/ui/graphics/j5;)V", "J", "l", "q", "(J)V", "Landroidx/compose/ui/unit/x;", "i", "n", "(Landroidx/compose/ui/unit/x;)V", "F", "h", "m", "(F)V", "Landroidx/compose/ui/graphics/shadow/l;", "j", "o", "(Landroidx/compose/ui/graphics/shadow/l;)V", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 0)
    public static final class C0236a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f32908f = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private j5 f32909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f32910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private x f32911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f32912d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.m
        private l f32913e;

        public /* synthetic */ C0236a(j5 j5Var, long j10, x xVar, float f10, l lVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(j5Var, j10, xVar, f10, lVar);
        }

        public static C0236a g(C0236a c0236a, j5 j5Var, long j10, x xVar, float f10, l lVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j5Var = c0236a.f32909a;
            }
            if ((i10 & 2) != 0) {
                j10 = c0236a.f32910b;
            }
            if ((i10 & 4) != 0) {
                xVar = c0236a.f32911c;
            }
            if ((i10 & 8) != 0) {
                f10 = c0236a.f32912d;
            }
            if ((i10 & 16) != 0) {
                lVar = c0236a.f32913e;
            }
            l lVar2 = lVar;
            c0236a.getClass();
            return new C0236a(j5Var, j10, xVar, f10, lVar2);
        }

        @qd.l
        public final j5 a() {
            return this.f32909a;
        }

        public final long b() {
            return this.f32910b;
        }

        @qd.l
        public final x c() {
            return this.f32911c;
        }

        public final float d() {
            return this.f32912d;
        }

        @qd.m
        public final l e() {
            return this.f32913e;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0236a)) {
                return false;
            }
            C0236a c0236a = (C0236a) obj;
            return Intrinsics.g(this.f32909a, c0236a.f32909a) && o0.n.k(this.f32910b, c0236a.f32910b) && this.f32911c == c0236a.f32911c && Float.compare(this.f32912d, c0236a.f32912d) == 0 && Intrinsics.g(this.f32913e, c0236a.f32913e);
        }

        @qd.l
        public final C0236a f(@qd.l j5 j5Var, long j10, @qd.l x xVar, float f10, @qd.m l lVar) {
            return new C0236a(j5Var, j10, xVar, f10, lVar);
        }

        public final float h() {
            return this.f32912d;
        }

        public int hashCode() {
            int iA = v0.a(this.f32912d, (this.f32911c.hashCode() + h4.a(this.f32910b, this.f32909a.hashCode() * 31, 31)) * 31, 31);
            l lVar = this.f32913e;
            return iA + (lVar == null ? 0 : lVar.hashCode());
        }

        @qd.l
        public final x i() {
            return this.f32911c;
        }

        @qd.m
        public final l j() {
            return this.f32913e;
        }

        @qd.l
        public final j5 k() {
            return this.f32909a;
        }

        public final long l() {
            return this.f32910b;
        }

        public final void m(float f10) {
            this.f32912d = f10;
        }

        public final void n(@qd.l x xVar) {
            this.f32911c = xVar;
        }

        public final void o(@qd.m l lVar) {
            this.f32913e = lVar;
        }

        public final void p(@qd.l j5 j5Var) {
            this.f32909a = j5Var;
        }

        public final void q(long j10) {
            this.f32910b = j10;
        }

        @qd.l
        public String toString() {
            return "ShadowKey(shape=" + this.f32909a + ", size=" + ((Object) o0.n.x(this.f32910b)) + ", layoutDirection=" + this.f32911c + ", density=" + this.f32912d + ", shadow=" + this.f32913e + ')';
        }

        private C0236a(j5 j5Var, long j10, x xVar, float f10, l lVar) {
            this.f32909a = j5Var;
            this.f32910b = j10;
            this.f32911c = xVar;
            this.f32912d = f10;
            this.f32913e = lVar;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public C0236a(j5 j5Var, long j10, x xVar, float f10, l lVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            j5Var = (i10 & 1) != 0 ? w4.a() : j5Var;
            if ((i10 & 2) != 0) {
                o0.n.f114514b.getClass();
                j10 = o0.n.f114515c;
            }
            this(j5Var, j10, (i10 & 4) != 0 ? x.Ltr : xVar, (i10 & 8) != 0 ? 1.0f : f10, (i10 & 16) != 0 ? null : lVar);
        }
    }

    private final r2<C0236a, f> f() {
        r2<C0236a, f> r2Var = this.f32905c;
        if (r2Var != null) {
            return r2Var;
        }
        r2<C0236a, f> r2Var2 = new r2<>(0, 1, null);
        this.f32905c = r2Var2;
        return r2Var2;
    }

    private final r2<C0236a, i> g() {
        r2<C0236a, i> r2Var = this.f32906d;
        if (r2Var != null) {
            return r2Var;
        }
        r2<C0236a, i> r2Var2 = new r2<>(0, 1, null);
        this.f32906d = r2Var2;
        return r2Var2;
    }

    private final C0236a h() {
        C0236a c0236a = this.f32907e;
        if (c0236a != null) {
            return c0236a;
        }
        C0236a c0236a2 = new C0236a(null, 0L, null, 0.0f, null, 31, null);
        this.f32907e = c0236a2;
        return c0236a2;
    }

    @Override // androidx.compose.ui.graphics.shadow.m
    public void a() {
        synchronized (this) {
            try {
                r2<C0236a, f> r2Var = this.f32905c;
                if (r2Var != null) {
                    r2Var.K();
                }
                r2<C0236a, i> r2Var2 = this.f32906d;
                if (r2Var2 != null) {
                    r2Var2.K();
                }
                this.f32907e = null;
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.compose.ui.graphics.shadow.j
    @qd.l
    public i b(@qd.l j5 j5Var, long j10, @qd.l x xVar, @qd.l androidx.compose.ui.unit.e eVar, @qd.l l lVar) {
        i iVar;
        synchronized (this) {
            C0236a c0236aH = h();
            c0236aH.p(j5Var);
            c0236aH.q(j10);
            c0236aH.n(xVar);
            c0236aH.m(eVar.a());
            c0236aH.o(lVar);
            iVar = (i) g().p(c0236aH);
            if (iVar == null) {
                i iVar2 = new i(lVar, j5Var.a(j10, xVar, eVar));
                g().q0(C0236a.g(c0236aH, null, 0L, null, 0.0f, null, 31, null), iVar2);
                iVar = iVar2;
            }
        }
        return iVar;
    }

    @Override // androidx.compose.ui.graphics.shadow.m
    @qd.l
    public e c(@qd.l j5 j5Var, @qd.l l lVar) {
        return new e(j5Var, lVar, this);
    }

    @Override // androidx.compose.ui.graphics.shadow.g
    @qd.l
    public f d(@qd.l j5 j5Var, long j10, @qd.l x xVar, @qd.l androidx.compose.ui.unit.e eVar, @qd.l l lVar) {
        f fVar;
        synchronized (this) {
            C0236a c0236aH = h();
            c0236aH.p(j5Var);
            c0236aH.q(j10);
            c0236aH.n(xVar);
            c0236aH.m(eVar.a());
            c0236aH.o(lVar.a());
            fVar = (f) f().p(c0236aH);
            if (fVar == null) {
                f fVar2 = new f(lVar, j5Var.a(j10, xVar, eVar));
                f().q0(C0236a.g(c0236aH, null, 0L, null, 0.0f, null, 31, null), fVar2);
                fVar = fVar2;
            }
        }
        return fVar;
    }

    @Override // androidx.compose.ui.graphics.shadow.m
    @qd.l
    public h e(@qd.l j5 j5Var, @qd.l l lVar) {
        return new h(j5Var, lVar, this);
    }
}