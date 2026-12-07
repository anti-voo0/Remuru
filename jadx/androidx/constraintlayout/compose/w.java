package androidx.constraintlayout.compose;

import androidx.compose.foundation.layout.f7;
import androidx.compose.runtime.a9;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@f7
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002+,B\t\b\u0001¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\b\u001a\u00060\u0007R\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J4\u0010\u0012\u001a\u00020\f*\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000e¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u001c\u001a\u00020\u00148\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001f\u001a\b\u0018\u00010\u0007R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"R$\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\u00040&j\b\u0012\u0004\u0012\u00020\u0004`'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, d2 = {"Landroidx/constraintlayout/compose/w;", "Landroidx/constraintlayout/compose/t;", "<init>", "()V", "Landroidx/constraintlayout/compose/q;", "l0", "()Landroidx/constraintlayout/compose/q;", "Landroidx/constraintlayout/compose/w$b;", "m0", "()Landroidx/constraintlayout/compose/w$b;", "", "b0", "Landroidx/compose/ui/g0;", "ref", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/p;", "Lkotlin/ExtensionFunctionType;", "constrainBlock", "k0", "(Landroidx/compose/ui/g0;Landroidx/constraintlayout/compose/q;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "", "g", "Z", "n0", "()Z", "p0", "(Z)V", "o0", "isAnimateChanges", "h", "Landroidx/constraintlayout/compose/w$b;", "referencesObject", "", "i", "I", "ChildrenStartIndex", "j", "childId", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "k", "Ljava/util/ArrayList;", "childrenRefs", "a", "b", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nConstraintLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutScope\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2303:1\n1#2:2304\n*E\n"})
public final class w extends t {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f38474l = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f38475g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private b f38476h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f38477i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f38478j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final ArrayList<q> f38479k;

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @a9
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B(\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f*\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019R%\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/constraintlayout/compose/w$a;", "Landroidx/compose/ui/layout/p2;", "Landroidx/compose/ui/platform/o2;", "Landroidx/constraintlayout/compose/q;", "ref", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/p;", "", "Lkotlin/ExtensionFunctionType;", "constrainBlock", "<init>", "(Landroidx/constraintlayout/compose/q;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/unit/e;", "", "parentData", "Landroidx/constraintlayout/compose/v;", "d", "(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Landroidx/constraintlayout/compose/v;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/constraintlayout/compose/q;", "e", "Lkotlin/jvm/functions/Function1;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nConstraintLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutScope$ConstrainAsModifier\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,2303:1\n135#2:2304\n*S KotlinDebug\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutScope$ConstrainAsModifier\n*L\n995#1:2304\n*E\n"})
    private static final class a extends androidx.compose.ui.platform.o2 implements androidx.compose.ui.layout.p2 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final q f38480d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final Function1<p, Unit> f38481e;

        /* JADX INFO: renamed from: androidx.constraintlayout.compose.w$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: InspectableValue.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {1, 8, 0})
        @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutScope$ConstrainAsModifier\n*L\n1#1,178:1\n996#2,4:179\n*E\n"})
        public static final class C0306a extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ q f38482b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function1 f38483c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0306a(q qVar, Function1 function1) {
                super(1);
                this.f38482b = qVar;
                this.f38483c = function1;
            }

            public final void d(@qd.l androidx.compose.ui.platform.n2 n2Var) {
                n2Var.d("constrainAs");
                n2Var.b().c("ref", this.f38482b);
                n2Var.b().c("constrainBlock", this.f38483c);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
                d(n2Var);
                return Unit.f107790a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(@qd.l q qVar, @qd.l Function1<? super p, Unit> function1) {
            super(androidx.compose.ui.platform.l2.e() ? new C0306a(qVar, function1) : androidx.compose.ui.platform.l2.b());
            this.f38480d = qVar;
            this.f38481e = function1;
        }

        @Override // androidx.compose.ui.layout.p2
        @qd.l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public v Z(@qd.l androidx.compose.ui.unit.e eVar, @qd.m Object obj) {
            return new v(this.f38480d, this.f38481e);
        }

        public boolean equals(@qd.m Object obj) {
            Function1<p, Unit> function1 = this.f38481e;
            a aVar = obj instanceof a ? (a) obj : null;
            return function1 == (aVar != null ? aVar.f38481e : null);
        }

        public int hashCode() {
            return this.f38481e.hashCode();
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0004\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0010\u0010\t\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\u0006J\u0010\u0010\n\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u0010\u0010\f\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0010\u0010\r\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\r\u0010\u0006J\u0010\u0010\u000e\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u0010\u0010\u000f\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u0010\u0010\u0010\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0006J\u0010\u0010\u0011\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u0010\u0010\u0012\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0012\u0010\u0006J\u0010\u0010\u0013\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u0006J\u0010\u0010\u0014\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0014\u0010\u0006J\u0010\u0010\u0015\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0015\u0010\u0006¨\u0006\u0016"}, d2 = {"Landroidx/constraintlayout/compose/w$b;", "", "<init>", "(Landroidx/constraintlayout/compose/w;)V", "Landroidx/constraintlayout/compose/q;", "a", "()Landroidx/constraintlayout/compose/q;", "i", "j", "k", "l", "m", "n", "o", "p", "b", "c", "d", "e", "f", "g", "h", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class b {
        public b() {
        }

        @qd.l
        public final q a() {
            return w.this.l0();
        }

        @qd.l
        public final q b() {
            return w.this.l0();
        }

        @qd.l
        public final q c() {
            return w.this.l0();
        }

        @qd.l
        public final q d() {
            return w.this.l0();
        }

        @qd.l
        public final q e() {
            return w.this.l0();
        }

        @qd.l
        public final q f() {
            return w.this.l0();
        }

        @qd.l
        public final q g() {
            return w.this.l0();
        }

        @qd.l
        public final q h() {
            return w.this.l0();
        }

        @qd.l
        public final q i() {
            return w.this.l0();
        }

        @qd.l
        public final q j() {
            return w.this.l0();
        }

        @qd.l
        public final q k() {
            return w.this.l0();
        }

        @qd.l
        public final q l() {
            return w.this.l0();
        }

        @qd.l
        public final q m() {
            return w.this.l0();
        }

        @qd.l
        public final q n() {
            return w.this.l0();
        }

        @qd.l
        public final q o() {
            return w.this.l0();
        }

        @qd.l
        public final q p() {
            return w.this.l0();
        }
    }

    @PublishedApi
    public w() {
        super(null);
        this.f38478j = this.f38477i;
        this.f38479k = new ArrayList<>();
    }

    @PublishedApi
    public static /* synthetic */ void o0() {
    }

    @Override // androidx.constraintlayout.compose.t
    public void b0() {
        super.b0();
        this.f38478j = this.f38477i;
    }

    @a9
    @qd.l
    public final androidx.compose.ui.g0 k0(@qd.l androidx.compose.ui.g0 g0Var, @qd.l q qVar, @qd.l Function1<? super p, Unit> function1) {
        if (this.f38475g) {
            function1.invoke(new p(qVar.c(), b(qVar)));
        }
        return g0Var.w3(new a(qVar, function1));
    }

    @qd.l
    public final q l0() {
        ArrayList<q> arrayList = this.f38479k;
        int i10 = this.f38478j;
        this.f38478j = i10 + 1;
        q qVar = (q) CollectionsKt.b3(arrayList, i10);
        if (qVar != null) {
            return qVar;
        }
        q qVar2 = new q(Integer.valueOf(this.f38478j));
        this.f38479k.add(qVar2);
        return qVar2;
    }

    @a9
    @qd.l
    public final b m0() {
        b bVar = this.f38476h;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        this.f38476h = bVar2;
        return bVar2;
    }

    public final boolean n0() {
        return this.f38475g;
    }

    public final void p0(boolean z10) {
        this.f38475g = z10;
    }
}