package androidx.compose.ui.window;

import android.view.View;
import androidx.compose.foundation.q0;
import androidx.compose.foundation.r0;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.z;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.r1;
import androidx.compose.runtime.s1;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z0;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.e1;
import androidx.compose.ui.layout.f1;
import androidx.compose.ui.layout.g1;
import androidx.compose.ui.layout.h1;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.o1;
import androidx.compose.ui.semantics.k0;
import androidx.media3.exoplayer.i5;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidDialog.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a:\u0010\u0007\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a,\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\t2\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0005H\u0003¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e²\u0006\u0017\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00058\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/window/l;", "properties", "Landroidx/compose/runtime/q;", "content", "a", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/g0;", "modifier", "c", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "currentContent", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,831:1\n75#2:832\n75#2:833\n75#2:834\n1047#3,6:835\n1047#3,6:841\n1047#3,6:847\n1047#3,6:853\n1047#3,6:859\n81#4,6:865\n88#4,6:880\n96#4:889\n402#5,9:871\n411#5,3:886\n85#6:890\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt\n*L\n251#1:832\n252#1:833\n253#1:834\n256#1:835,6\n262#1:841,6\n271#1:847,6\n280#1:853,6\n754#1:859,6\n754#1:865,6\n754#1:880,6\n754#1:889\n754#1:871,9\n754#1:886,3\n255#1:890\n*E\n"})
public final class b {

    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/s1;", "Landroidx/compose/runtime/r1;", "d", "(Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$Dialog$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,831:1\n68#2,5:832\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$Dialog$1$1\n*L\n274#1:832,5\n*E\n"})
    static final class a extends Lambda implements Function1<s1, r1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n f37444b;

        /* JADX INFO: renamed from: androidx.compose.ui.window.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$Dialog$1$1\n*L\n1#1,629:1\n275#2,3:630\n*E\n"})
        public static final class C0290a implements r1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n f37445a;

            public C0290a(n nVar) {
                this.f37445a = nVar;
            }

            @Override // androidx.compose.runtime.r1
            public void dispose() {
                this.f37445a.dismiss();
                this.f37445a.s();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(n nVar) {
            super(1);
            this.f37444b = nVar;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final r1 invoke(s1 s1Var) {
            this.f37444b.show();
            return new C0290a(this.f37444b);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.window.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class C0291b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n f37446b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f37447c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l f37448d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.unit.x f37449e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0291b(n nVar, Function0<Unit> function0, l lVar, androidx.compose.ui.unit.x xVar) {
            super(0);
            this.f37446b = nVar;
            this.f37447c = function0;
            this.f37448d = lVar;
            this.f37449e = xVar;
        }

        public final void d() {
            this.f37446b.w(this.f37447c, this.f37448d, this.f37449e);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class c extends Lambda implements Function2<h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f37450b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l f37451c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<h0, Integer, Unit> f37452d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f37453e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f37454f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Function0<Unit> function0, l lVar, Function2<? super h0, ? super Integer, Unit> function2, int i10, int i11) {
            super(2);
            this.f37450b = function0;
            this.f37451c = lVar;
            this.f37452d = function2;
            this.f37453e = i10;
            this.f37454f = i11;
        }

        public final void d(h0 h0Var, int i10) {
            b.a(this.f37450b, this.f37451c, this.f37452d, h0Var, n6.a(this.f37453e | 1), this.f37454f);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$Dialog$dialog$1$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,831:1\n1047#2,6:832\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$Dialog$dialog$1$1$1\n*L\n266#1:832,6\n*E\n"})
    static final class d extends Lambda implements Function2<h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d9<Function2<h0, Integer, Unit>> f37455b;

        /* JADX INFO: compiled from: AndroidDialog.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/k0;", "", "d", "(Landroidx/compose/ui/semantics/k0;)V"}, k = 3, mv = {2, 1, 0})
        static final class a extends Lambda implements Function1<k0, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final a f37456b = new a(1);

            a() {
                super(1);
            }

            public final void d(k0 k0Var) {
                androidx.compose.ui.semantics.h0.m(k0Var);
            }

            @Override // kotlin.jvm.functions.Function1
            public Unit invoke(k0 k0Var) {
                androidx.compose.ui.semantics.h0.m(k0Var);
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(d9<? extends Function2<? super h0, ? super Integer, Unit>> d9Var) {
            super(2);
            this.f37455b = d9Var;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 12774, key = -1338939603, startOffset = 12665)
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (j0.G()) {
                j0.Q(-1338939603, i10, -1, "androidx.compose.ui.window.Dialog.<anonymous>.<anonymous>.<anonymous> (AndroidDialog.android.kt:265)");
            }
            g0.a aVar = g0.O;
            Object objR0 = h0Var.r0();
            if (objR0 == h0.f30440a.a()) {
                objR0 = a.f37456b;
                h0Var.h0(objR0);
            }
            b.c(androidx.compose.ui.semantics.y.f(aVar, false, (Function1) objR0, 1, null), this.f37455b.getValue(), h0Var, 0, 0);
            if (j0.G()) {
                j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ljava/util/UUID;", "kotlin.jvm.PlatformType", "d", "()Ljava/util/UUID;"}, k = 3, mv = {2, 1, 0})
    static final class e extends Lambda implements Function0<UUID> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f37457b = new e(0);

        e() {
            super(0);
        }

        public final UUID d() {
            return UUID.randomUUID();
        }

        @Override // kotlin.jvm.functions.Function0
        public UUID invoke() {
            return UUID.randomUUID();
        }
    }

    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$DialogLayout$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,831:1\n151#2,2:832\n35#2,5:834\n153#2:839\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$DialogLayout$1$1\n*L\n758#1:832,2\n758#1:834,5\n758#1:839\n*E\n"})
    static final class f implements f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f37458a = new f();

        /* JADX INFO: compiled from: AndroidDialog.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
        @SourceDebugExtension({"SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$DialogLayout$1$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,831:1\n35#2,5:832\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/AndroidDialog_androidKt$DialogLayout$1$1$1\n*L\n768#1:832,5\n*E\n"})
        static final class a extends Lambda implements Function1<t2.a, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ List<t2> f37459b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(List<? extends t2> list) {
                super(1);
                this.f37459b = list;
            }

            public final void d(t2.a aVar) {
                List<t2> list = this.f37459b;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    t2.a.e0(aVar, list.get(i10), 0, 0, 0.0f, 4, null);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
                d(aVar);
                return Unit.f107790a;
            }
        }

        f() {
        }

        @Override // androidx.compose.ui.layout.f1
        public final g1 a(h1 h1Var, List<? extends e1> list, long j10) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            int iR = 0;
            int iQ = 0;
            for (int i10 = 0; i10 < size; i10++) {
                t2 t2VarZ0 = list.get(i10).Z0(j10);
                iR = Math.max(iR, t2VarZ0.w1());
                iQ = Math.max(iQ, t2VarZ0.t1());
                arrayList.add(t2VarZ0);
            }
            if (list.isEmpty()) {
                iR = androidx.compose.ui.unit.c.r(j10);
                iQ = androidx.compose.ui.unit.c.q(j10);
            }
            return h1.h8(h1Var, iR, iQ, null, new a(arrayList), 4, null);
        }
    }

    /* JADX INFO: compiled from: AndroidDialog.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class g extends Lambda implements Function2<h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g0 f37460b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<h0, Integer, Unit> f37461c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f37462d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f37463e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(g0 g0Var, Function2<? super h0, ? super Integer, Unit> function2, int i10, int i11) {
            super(2);
            this.f37460b = g0Var;
            this.f37461c = function2;
            this.f37462d = i10;
            this.f37463e = i11;
        }

        public final void d(h0 h0Var, int i10) {
            b.c(this.f37460b, this.f37461c, h0Var, n6.a(this.f37462d | 1), this.f37463e);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 13164, key = 826668973, startOffset = 11656)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(@qd.l Function0<Unit> function0, @qd.m l lVar, @qd.l Function2<? super h0, ? super Integer, Unit> function2, @qd.m h0 h0Var, int i10, int i11) {
        int i12;
        l lVar2;
        int i13;
        l lVar3;
        o7 o7VarC0;
        h0 h0VarA0 = h0Var.a0(826668973);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 == 0) {
            if ((i10 & 48) == 0) {
                lVar2 = lVar;
                i12 |= h0VarA0.M(lVar2) ? 32 : 16;
            }
            if ((i10 & i5.R0) == 0) {
                i12 |= h0VarA0.t0(function2) ? 256 : 128;
            }
            i13 = i12;
            if (h0VarA0.r((i13 & org.objectweb.asm.w.H2) == 146, i13 & 1)) {
                h0VarA0.E();
                lVar3 = lVar2;
            } else {
                lVar3 = i14 != 0 ? new l(false, false, false, 7, (DefaultConstructorMarker) null) : lVar2;
                if (j0.G()) {
                    j0.Q(826668973, i13, -1, "androidx.compose.ui.window.Dialog (AndroidDialog.android.kt:249)");
                }
                View view = (View) h0VarA0.f0(AndroidCompositionLocals_androidKt.i());
                androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(o1.m());
                androidx.compose.ui.unit.x xVar = (androidx.compose.ui.unit.x) h0VarA0.f0(o1.u());
                m0 m0VarY = a0.y(h0VarA0, 0);
                d9 d9VarW = t8.w(function2, h0VarA0, (i13 >> 6) & 14);
                Object[] objArr = new Object[0];
                Object objR0 = h0VarA0.r0();
                h0.a aVar = h0.f30440a;
                if (objR0 == aVar.a()) {
                    objR0 = e.f37457b;
                    h0VarA0.h0(objR0);
                }
                UUID uuid = (UUID) androidx.compose.runtime.saveable.j.m(objArr, (Function0) objR0, h0VarA0, 48);
                boolean zM = h0VarA0.M(view) | h0VarA0.M(eVar) | h0VarA0.T(lVar3.h()) | h0VarA0.M(lVar3.g());
                Object objR02 = h0VarA0.r0();
                if (zM || objR02 == aVar.a()) {
                    n nVar = new n(function0, lVar3, view, xVar, eVar, uuid);
                    nVar.t(m0VarY, new z(-1338939603, true, new d(d9VarW)));
                    h0VarA0.h0(nVar);
                    objR02 = nVar;
                }
                n nVar2 = (n) objR02;
                boolean zT0 = h0VarA0.t0(nVar2);
                Object objR03 = h0VarA0.r0();
                if (zT0 || objR03 == aVar.a()) {
                    objR03 = new a(nVar2);
                    h0VarA0.h0(objR03);
                }
                y1.d(nVar2, (Function1) objR03, h0VarA0, 0);
                boolean zT02 = h0VarA0.t0(nVar2) | ((i13 & 14) == 4) | ((i13 & org.objectweb.asm.w.Y1) == 32) | h0VarA0.T(xVar.ordinal());
                Object objR04 = h0VarA0.r0();
                if (zT02 || objR04 == aVar.a()) {
                    objR04 = new C0291b(nVar2, function0, lVar3, xVar);
                    h0VarA0.h0(objR04);
                }
                y1.m((Function0) objR04, h0VarA0, 0);
                if (j0.G()) {
                    j0.P();
                }
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((m6) o7VarC0).a(new c(function0, lVar3, function2, i10, i11));
                return;
            }
            return;
        }
        i12 |= 48;
        lVar2 = lVar;
        if ((i10 & i5.R0) == 0) {
        }
        i13 = i12;
        if (h0VarA0.r((i13 & org.objectweb.asm.w.H2) == 146, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    private static final Function2<h0, Integer, Unit> b(d9<? extends Function2<? super h0, ? super Integer, Unit>> d9Var) {
        return (Function2) d9Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 32559, key = 1090521195, startOffset = 31864)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void c(g0 g0Var, Function2<? super h0, ? super Integer, Unit> function2, h0 h0Var, int i10, int i11) {
        int i12;
        h0 h0VarA0 = h0Var.a0(1090521195);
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
        if (h0VarA0.r((i12 & 19) != 18, i12 & 1)) {
            if (i13 != 0) {
                g0Var = g0.O;
            }
            if (j0.G()) {
                j0.Q(1090521195, i12, -1, "androidx.compose.ui.window.DialogLayout (AndroidDialog.android.kt:752)");
            }
            Object objR0 = h0VarA0.r0();
            if (objR0 == h0.f30440a.a()) {
                objR0 = f.f37458a;
                h0VarA0.h0(objR0);
            }
            f1 f1Var = (f1) objR0;
            int i14 = ((i12 >> 3) & 14) | i5.R0 | ((i12 << 3) & org.objectweb.asm.w.Y1);
            int iHashCode = Long.hashCode(a0.l(h0VarA0, 0));
            z0 z0VarU = h0VarA0.u();
            g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            int i15 = ((i14 << 6) & 896) | 6;
            if (h0VarA0.b0() == null) {
                a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B);
            } else {
                h0VarA0.v();
            }
            androidx.compose.animation.h0.a(aVar, h0VarA0, f1Var, h0VarA0, z0VarU);
            q9.o(h0VarA0, g0VarN, q0.a(aVar, h0VarA0, Integer.valueOf(iHashCode), h0VarA0));
            if (r0.a((i15 >> 6) & 14, function2, h0VarA0)) {
                j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new g(g0Var, function2, i10, i11));
        }
    }

    public static final Function2 d(d9 d9Var) {
        return (Function2) d9Var.getValue();
    }
}