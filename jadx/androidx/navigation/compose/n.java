package androidx.navigation.compose;

import androidx.navigation.a2;
import androidx.navigation.t3;
import androidx.navigation.y2;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DialogNavigator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0006\b\u0007\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002#$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0010\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u001a\u0010\tR \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n0\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR \u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u001f0\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001d¨\u0006%"}, d2 = {"Landroidx/navigation/compose/n;", "Landroidx/navigation/t3;", "Landroidx/navigation/compose/n$b;", "<init>", "()V", "Landroidx/navigation/p0;", "backStackEntry", "", "r", "(Landroidx/navigation/p0;)V", "", "entries", "Landroidx/navigation/y2;", "navOptions", "Landroidx/navigation/t3$a;", "navigatorExtras", "h", "(Ljava/util/List;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)V", "q", "()Landroidx/navigation/compose/n$b;", "popUpTo", "", "savedState", "o", "(Landroidx/navigation/p0;Z)V", "entry", "u", "Lkotlinx/coroutines/flow/x0;", "s", "()Lkotlinx/coroutines/flow/x0;", "backStack", "", "t", "transitionInProgress", "d", "b", "a", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@t3.b("dialog")
@SourceDebugExtension({"SMAP\nDialogNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogNavigator.kt\nandroidx/navigation/compose/DialogNavigator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,89:1\n1863#2,2:90\n1872#2,3:92\n*S KotlinDebug\n*F\n+ 1 DialogNavigator.kt\nandroidx/navigation/compose/DialogNavigator\n*L\n55#1:90,2\n68#1:92,3\n*E\n"})
public final class n extends t3<b> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f58860e = 8;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final String f58861f = "dialog";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f58859d = new a();

    /* JADX INFO: compiled from: DialogNavigator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/navigation/compose/n$a;", "", "<init>", "()V", "", "NAME", "Ljava/lang/String;", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public n() {
        super("dialog");
    }

    @Override // androidx.navigation.t3
    public void h(@qd.l List<androidx.navigation.p0> list, @qd.m y2 y2Var, @qd.m t3.a aVar) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            e().l((androidx.navigation.p0) it.next());
        }
    }

    @Override // androidx.navigation.t3
    public void o(@qd.l androidx.navigation.p0 p0Var, boolean z10) {
        e().j(p0Var, z10);
        int iH3 = CollectionsKt.h3(e().d().getValue(), p0Var);
        int i10 = 0;
        for (Object obj : e().d().getValue()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.b0();
                throw null;
            }
            androidx.navigation.p0 p0Var2 = (androidx.navigation.p0) obj;
            if (i10 > iH3) {
                u(p0Var2);
            }
            i10 = i11;
        }
    }

    @Override // androidx.navigation.t3
    @qd.l
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public b c() {
        return new b(this, null, c.f58712a.a(), 2, null);
    }

    public final void r(@qd.l androidx.navigation.p0 p0Var) {
        o(p0Var, false);
    }

    @qd.l
    public final kotlinx.coroutines.flow.x0<List<androidx.navigation.p0>> s() {
        return e().c();
    }

    @qd.l
    public final kotlinx.coroutines.flow.x0<Set<androidx.navigation.p0>> t() {
        return e().d();
    }

    public final void u(@qd.l androidx.navigation.p0 p0Var) {
        e().f(p0Var);
    }

    /* JADX INFO: compiled from: DialogNavigator.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B2\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R+\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/navigation/compose/n$b;", "Landroidx/navigation/a2;", "Landroidx/navigation/v;", "Landroidx/navigation/compose/n;", "navigator", "Landroidx/compose/ui/window/l;", "dialogProperties", "Lkotlin/Function1;", "Landroidx/navigation/p0;", "", "Landroidx/compose/runtime/q;", "content", "<init>", "(Landroidx/navigation/compose/n;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;)V", "h", "Landroidx/compose/ui/window/l;", "w0", "()Landroidx/compose/ui/window/l;", "i", "Lkotlin/jvm/functions/Function3;", "v0", "()Lkotlin/jvm/functions/Function3;", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    @a2.a(androidx.compose.runtime.q.class)
    public static final class b extends a2 implements androidx.navigation.v {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f58862j = 8;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        private final androidx.compose.ui.window.l f58863h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        private final Function3<androidx.navigation.p0, androidx.compose.runtime.h0, Integer, Unit> f58864i;

        public /* synthetic */ b(n nVar, androidx.compose.ui.window.l lVar, Function3 function3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(nVar, (i10 & 2) != 0 ? new androidx.compose.ui.window.l(false, false, false, 7, (DefaultConstructorMarker) null) : lVar, function3);
        }

        @qd.l
        public final Function3<androidx.navigation.p0, androidx.compose.runtime.h0, Integer, Unit> v0() {
            return this.f58864i;
        }

        @qd.l
        public final androidx.compose.ui.window.l w0() {
            return this.f58863h;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(@qd.l n nVar, @qd.l androidx.compose.ui.window.l lVar, @qd.l Function3<? super androidx.navigation.p0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            super(nVar);
            this.f58863h = lVar;
            this.f58864i = function3;
        }
    }
}