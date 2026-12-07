package androidx.compose.ui.layout;

import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.t7;
import androidx.compose.ui.node.g;
import androidx.media3.exoplayer.i5;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Layout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u001a:\u0010\t\u001a\u00020\u00012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0002¢\u0006\u0002\b\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0087\b¢\u0006\u0004\b\t\u0010\n\u001a\"\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0087\b¢\u0006\u0004\b\u000b\u0010\f\u001a@\u0010\u0010\u001a\u00020\u00012\u001c\u0010\u000e\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0002¢\u0006\u0002\b\u00030\r2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000fH\u0087\b¢\u0006\u0004\b\u0010\u0010\u0011\u001a=\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0002¢\u0006\u0002\b\u00032\u001c\u0010\u000e\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0002¢\u0006\u0002\b\u00030\rH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a3\u0010\u0018\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0002\b\u0002¢\u0006\u0002\b\u00172\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a3\u0010\u001a\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0002\b\u0002¢\u0006\u0002\b\u00172\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u001a\u0010\u0019\u001a9\u0010\u001b\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0002¢\u0006\u0002\b\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\"\u0014\u0010\u001f\u001a\u00020\u001d8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000b\u0010\u001e¨\u0006 "}, d2 = {"Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "Landroidx/compose/ui/n0;", "content", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/layout/f1;", "measurePolicy", "c", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;II)V", "a", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;II)V", "", "contents", "Landroidx/compose/ui/layout/m1;", "b", "(Ljava/util/List;Landroidx/compose/ui/g0;Landroidx/compose/ui/layout/m1;Landroidx/compose/runtime/h0;II)V", "e", "(Ljava/util/List;)Lkotlin/jvm/functions/Function2;", "Lkotlin/Function1;", "Landroidx/compose/runtime/t7;", "Landroidx/compose/ui/node/g;", "Lkotlin/ExtensionFunctionType;", "g", "(Landroidx/compose/ui/g0;)Lkotlin/jvm/functions/Function3;", "f", "d", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;II)V", "", "I", "LargeDimension", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,420:1\n81#1,6:450\n88#1,6:465\n96#1:474\n402#2,12:421\n327#2,11:433\n402#2,9:456\n411#2,3:471\n402#2,12:475\n1047#3,6:444\n*S KotlinDebug\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n*L\n170#1:450,6\n170#1:465,6\n170#1:474\n85#1:421,12\n128#1:433,11\n170#1:456,9\n170#1:471,3\n247#1:475,12\n173#1:444,6\n*E\n"})
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f34279a = 32767;

    /* JADX INFO: compiled from: Layout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/node/l0;", "", "d", "(Landroidx/compose/ui/node/l0;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<androidx.compose.ui.node.l0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f34280b = new a(1);

        a() {
            super(1);
        }

        public final void d(androidx.compose.ui.node.l0 l0Var) {
            l0Var.f2(true);
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(androidx.compose.ui.node.l0 l0Var) {
            l0Var.f2(true);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Layout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f34281b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f34282c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f1 f34283d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f34284e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f34285f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(androidx.compose.ui.g0 g0Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, f1 f1Var, int i10, int i11) {
            super(2);
            this.f34281b = g0Var;
            this.f34282c = function2;
            this.f34283d = f1Var;
            this.f34284e = i10;
            this.f34285f = i11;
        }

        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            s0.d(this.f34281b, this.f34282c, this.f34283d, h0Var, n6.a(this.f34284e | 1), this.f34285f);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Layout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/LayoutKt$combineAsVirtualLayouts$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,420:1\n35#2,3:421\n39#2:436\n402#3,12:424\n*S KotlinDebug\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/LayoutKt$combineAsVirtualLayouts$1\n*L\n181#1:421,3\n181#1:436\n183#1:424,12\n*E\n"})
    static final class c extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<Function2<androidx.compose.runtime.h0, Integer, Unit>> f34286b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(List<? extends Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>> list) {
            super(2);
            this.f34286b = list;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 7739, key = 1271844412, startOffset = 7398)
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1271844412, i10, -1, "androidx.compose.ui.layout.combineAsVirtualLayouts.<anonymous> (Layout.kt:180)");
            }
            List<Function2<androidx.compose.runtime.h0, Integer, Unit>> list = this.f34286b;
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = list.get(i11);
                int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0Var, 0));
                g.a aVar = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0J = aVar.j();
                if (h0Var.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0J);
                } else {
                    h0Var.v();
                }
                q9.o(h0Var, Integer.valueOf(iHashCode), aVar.c());
                function2.invoke(h0Var, 0);
                h0Var.y();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Layout.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/runtime/t7;", "Landroidx/compose/ui/node/g;", "", "d", "(Landroidx/compose/runtime/h0;Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/LayoutKt$materializerOf$1\n+ 2 Composer.kt\nandroidx/compose/runtime/SkippableUpdater\n*L\n1#1,420:1\n1302#2,4:421\n*S KotlinDebug\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/LayoutKt$materializerOf$1\n*L\n203#1:421,4\n*E\n"})
    static final class d extends Lambda implements Function3<t7<androidx.compose.ui.node.g>, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f34287b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(androidx.compose.ui.g0 g0Var) {
            super(3);
            this.f34287b = g0Var;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 8395, key = -511438721, startOffset = 8156)
        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, androidx.compose.runtime.h0 h0Var2, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-511438721, i10, -1, "androidx.compose.ui.layout.materializerOf.<anonymous> (Layout.kt:200)");
            }
            int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0Var2, 0));
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var2, this.f34287b);
            h0Var.q0(509942095);
            g.a aVar = androidx.compose.ui.node.g.S;
            q9.o(h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarN, iHashCode), aVar.c());
            h0Var.F0();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(t7<androidx.compose.ui.node.g> t7Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(t7Var.h(), h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Layout.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/runtime/t7;", "Landroidx/compose/ui/node/g;", "", "d", "(Landroidx/compose/runtime/h0;Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/LayoutKt$materializerOfWithCompositionLocalInjection$1\n+ 2 Composer.kt\nandroidx/compose/runtime/SkippableUpdater\n*L\n1#1,420:1\n1302#2,4:421\n*S KotlinDebug\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/LayoutKt$materializerOfWithCompositionLocalInjection$1\n*L\n225#1:421,4\n*E\n"})
    static final class e extends Lambda implements Function3<t7<androidx.compose.ui.node.g>, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f34288b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(androidx.compose.ui.g0 g0Var) {
            super(3);
            this.f34288b = g0Var;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 9236, key = -2123382363, startOffset = 8964)
        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, androidx.compose.runtime.h0 h0Var2, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2123382363, i10, -1, "androidx.compose.ui.layout.materializerOfWithCompositionLocalInjection.<anonymous> (Layout.kt:222)");
            }
            int iHashCode = Integer.hashCode(androidx.compose.runtime.a0.j(h0Var2, 0));
            androidx.compose.ui.g0 g0VarO = androidx.compose.ui.n.o(h0Var2, this.f34288b);
            h0Var.q0(509942095);
            g.a aVar = androidx.compose.ui.node.g.S;
            q9.o(h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarO, iHashCode), aVar.c());
            h0Var.F0();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(t7<androidx.compose.ui.node.g> t7Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(t7Var.h(), h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 5574, key = 544976794, startOffset = 4917)
    @androidx.compose.runtime.q
    @androidx.compose.ui.n0
    public static final void a(@qd.m androidx.compose.ui.g0 g0Var, @qd.l f1 f1Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            g0Var = androidx.compose.ui.g0.O;
        }
        int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0Var, 0));
        androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0Var);
        androidx.compose.runtime.z0 z0VarU = h0Var.u();
        g.a aVar = androidx.compose.ui.node.g.S;
        Function0<androidx.compose.ui.node.g> function0B = aVar.b();
        if (h0Var.b0() == null) {
            androidx.compose.runtime.a0.r();
            throw null;
        }
        h0Var.A();
        if (h0Var.Y()) {
            h0Var.z0(function0B);
        } else {
            h0Var.v();
        }
        q9.o(h0Var, f1Var, aVar.f());
        q9.o(h0Var, z0VarU, aVar.h());
        q9.l(h0Var, aVar.a());
        q9.o(h0Var, g0VarN, aVar.g());
        q9.o(h0Var, Integer.valueOf(iHashCode), aVar.c());
        h0Var.y();
    }

    @androidx.compose.runtime.internal.k0(endOffset = 7245, key = 1399185516, startOffset = 6901)
    @androidx.compose.runtime.q
    @androidx.compose.ui.n0
    public static final void b(@qd.l List<? extends Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>> list, @qd.m androidx.compose.ui.g0 g0Var, @qd.l m1 m1Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            g0Var = androidx.compose.ui.g0.O;
        }
        Function2<androidx.compose.runtime.h0, Integer, Unit> function2E = e(list);
        boolean z10 = (((i10 & 896) ^ i5.R0) > 256 && h0Var.M(m1Var)) || (i10 & i5.R0) == 256;
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new n1(m1Var);
            h0Var.h0(objR0);
        }
        f1 f1Var = (f1) objR0;
        int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0Var, 0));
        androidx.compose.runtime.z0 z0VarU = h0Var.u();
        androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0Var);
        g.a aVar = androidx.compose.ui.node.g.S;
        Function0<androidx.compose.ui.node.g> function0B = aVar.b();
        if (h0Var.b0() == null) {
            androidx.compose.runtime.a0.r();
            throw null;
        }
        h0Var.A();
        if (h0Var.Y()) {
            h0Var.z0(function0B);
        } else {
            h0Var.v();
        }
        androidx.compose.animation.h0.a(aVar, h0Var, f1Var, h0Var, z0VarU);
        q9.o(h0Var, g0VarN, androidx.compose.foundation.q0.a(aVar, h0Var, Integer.valueOf(iHashCode), h0Var));
        ((androidx.compose.runtime.internal.z) function2E).invoke(h0Var, 0);
        h0Var.y();
    }

    @androidx.compose.runtime.internal.k0(endOffset = 3938, key = -1159599143, startOffset = 3192)
    @androidx.compose.runtime.q
    @androidx.compose.ui.n0
    public static final void c(@qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, @qd.l f1 f1Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            g0Var = androidx.compose.ui.g0.O;
        }
        int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0Var, 0));
        androidx.compose.runtime.z0 z0VarU = h0Var.u();
        androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0Var);
        g.a aVar = androidx.compose.ui.node.g.S;
        Function0<androidx.compose.ui.node.g> function0B = aVar.b();
        int i12 = ((i10 << 6) & 896) | 6;
        if (h0Var.b0() == null) {
            androidx.compose.runtime.a0.r();
            throw null;
        }
        h0Var.A();
        if (h0Var.Y()) {
            h0Var.z0(function0B);
        } else {
            h0Var.v();
        }
        androidx.compose.animation.h0.a(aVar, h0Var, f1Var, h0Var, z0VarU);
        q9.o(h0Var, g0VarN, androidx.compose.foundation.q0.a(aVar, h0Var, Integer.valueOf(iHashCode), h0Var));
        function2.invoke(h0Var, Integer.valueOf((i12 >> 6) & 14));
        h0Var.y();
    }

    @androidx.compose.runtime.internal.k0(endOffset = 10329, key = -1663319424, startOffset = 9506)
    @androidx.compose.ui.n0
    @Deprecated(message = "This API is unsafe for UI performance at scale - using it incorrectly will lead to exponential performance issues. This API should be avoided whenever possible.")
    @androidx.compose.runtime.q
    public static final void d(@qd.m androidx.compose.ui.g0 g0Var, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l f1 f1Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1663319424);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.M(f1Var) ? 256 : 128;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1663319424, i12, -1, "androidx.compose.ui.layout.MultiMeasureLayout (Layout.kt:241)");
            }
            int iHashCode = Integer.hashCode(androidx.compose.runtime.a0.j(h0VarA0, 0));
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.node.l0.f34638w2.getClass();
            Function0 function0 = androidx.compose.ui.node.l0.A2;
            int i14 = ((i12 << 3) & 896) | 6;
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0);
            } else {
                h0VarA0.v();
            }
            g.a aVar = androidx.compose.ui.node.g.S;
            androidx.compose.animation.h0.a(aVar, h0VarA0, f1Var, h0VarA0, z0VarU);
            q9.j(h0VarA0, a.f34280b);
            q9.l(h0VarA0, aVar.a());
            q9.o(h0VarA0, g0VarN, aVar.g());
            q9.o(h0VarA0, Integer.valueOf(iHashCode), aVar.c());
            if (androidx.compose.foundation.r0.a((i14 >> 6) & 14, function2, h0VarA0)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.ui.g0 g0Var2 = g0Var;
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new b(g0Var2, function2, f1Var, i10, i11));
        }
    }

    @qd.l
    @PublishedApi
    public static final Function2<androidx.compose.runtime.h0, Integer, Unit> e(@qd.l List<? extends Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>> list) {
        return new androidx.compose.runtime.internal.z(1271844412, true, new c(list));
    }

    @qd.l
    @JvmName(name = "materializerOf")
    @Deprecated(level = DeprecationLevel.WARNING, message = "Needed only for backwards compatibility. Do not use.")
    @PublishedApi
    public static final Function3<t7<androidx.compose.ui.node.g>, androidx.compose.runtime.h0, Integer, Unit> f(@qd.l androidx.compose.ui.g0 g0Var) {
        return new androidx.compose.runtime.internal.z(-2123382363, true, new e(g0Var));
    }

    @qd.l
    @PublishedApi
    @JvmName(name = "modifierMaterializerOf")
    public static final Function3<t7<androidx.compose.ui.node.g>, androidx.compose.runtime.h0, Integer, Unit> g(@qd.l androidx.compose.ui.g0 g0Var) {
        return new androidx.compose.runtime.internal.z(-511438721, true, new d(g0Var));
    }
}