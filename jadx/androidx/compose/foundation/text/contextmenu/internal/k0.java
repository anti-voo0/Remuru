package androidx.compose.foundation.text.contextmenu.internal;

import android.content.Context;
import android.os.Build;
import androidx.compose.foundation.layout.u9;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.t8;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.exoplayer.i5;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DefaultTextContextMenuDropdownProvider.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\"\u0010\u0004\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0002H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a*\u0010\b\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0002H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0000H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a!\u0010\u001d\u001a\u00020\u00012\b\b\u0001\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\"\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#²\u0006\f\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "B", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/g0;", "modifier", "A", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/foundation/text/contextmenu/provider/c;", "G", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/text/contextmenu/provider/c;", "La0/h;", "session", "Landroidx/compose/foundation/text/contextmenu/provider/k;", "dataProvider", "Landroidx/compose/ui/layout/j0;", "anchorLayoutCoordinates", "u", "(La0/h;Landroidx/compose/foundation/text/contextmenu/provider/k;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V", "La0/d;", "data", "m", "(La0/h;La0/d;Landroidx/compose/runtime/h0;I)V", "", "resId", "Landroidx/compose/ui/graphics/h2;", "tint", "r", "(IJLandroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/window/w;", "a", "Landroidx/compose/ui/window/w;", "DefaultPopupProperties", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultTextContextMenuDropdownProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultTextContextMenuDropdownProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/DefaultTextContextMenuDropdownProvider_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,286:1\n1047#2,6:287\n1047#2,6:293\n1047#2,6:300\n1047#2,6:307\n1047#2,3:313\n1050#2,3:317\n1047#2,6:321\n75#3:299\n75#3:306\n640#4:316\n85#5:320\n35#6,5:327\n*S KotlinDebug\n*F\n+ 1 DefaultTextContextMenuDropdownProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/DefaultTextContextMenuDropdownProvider_androidKt\n*L\n112#1:287,6\n122#1:293,6\n141#1:300,6\n170#1:307,6\n178#1:313,3\n178#1:317,3\n125#1:321,6\n137#1:299\n168#1:306\n178#1:316\n125#1:320\n142#1:327,5\n*E\n"})
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.window.w f13299a = new androidx.compose.ui.window.w(true, false, false, false, false, 30, (DefaultConstructorMarker) null);

    /* JADX INFO: compiled from: DefaultTextContextMenuDropdownProvider.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements Function3<h2, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a0.b f13300a;

        a(a0.b bVar) {
            this.f13300a = bVar;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 6414, key = -1930700965, startOffset = 6364)
        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(long j10, androidx.compose.runtime.h0 h0Var, int i10) {
            if ((i10 & 6) == 0) {
                i10 |= h0Var.U(j10) ? 4 : 2;
            }
            if (!h0Var.r((i10 & 19) != 18, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1930700965, i10, -1, "androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdown.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:150)");
            }
            k0.r(((a0.e) this.f13300a).c(), j10, h0Var, (i10 << 3) & org.objectweb.asm.w.Y1);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(h2 h2Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h2Var.M(), h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: DefaultTextContextMenuDropdownProvider.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function0<a0.d> {
        b(Object obj) {
            super(0, obj, androidx.compose.foundation.text.contextmenu.provider.k.class, "data", "data()Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final a0.d invoke() {
            return ((androidx.compose.foundation.text.contextmenu.provider.k) this.receiver).o();
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 4514, key = 1392105195, startOffset = 4074)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void A(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        final androidx.compose.ui.g0 g0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1392105195);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1392105195, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideDefaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:85)");
            }
            g0Var2 = g0Var;
            function22 = function2;
            androidx.compose.foundation.text.contextmenu.provider.j.h(g0Var2, androidx.compose.foundation.text.contextmenu.provider.o.e(), x.f13352a.f(), function22, h0VarA0, (i11 & 14) | 432 | ((i11 << 6) & 7168));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            g0Var2 = g0Var;
            function22 = function2;
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.contextmenu.internal.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k0.D(g0Var2, function22, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 4051, key = 422095256, startOffset = 3671)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void B(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(422095256);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(422095256, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideDefaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:71)");
            }
            androidx.compose.foundation.text.contextmenu.provider.j.g(androidx.compose.foundation.text.contextmenu.provider.o.e(), x.f13352a.e(), function2, h0VarA0, ((i11 << 6) & 896) | 54);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.contextmenu.internal.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k0.C(function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        B(function2, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(androidx.compose.ui.g0 g0Var, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        A(g0Var, function2, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 4768, key = 1197778906, startOffset = 4537)
    @qd.l
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final androidx.compose.foundation.text.contextmenu.provider.c G(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1197778906, i10, -1, "androidx.compose.foundation.text.contextmenu.internal.defaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:98)");
        }
        androidx.compose.foundation.text.contextmenu.provider.c cVarP = androidx.compose.foundation.text.contextmenu.provider.j.p(x.f13352a.d(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return cVarP;
    }

    public static Unit g(a0.h hVar) {
        hVar.close();
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 6839, key = 1904307118, startOffset = 5651)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void m(final a0.h hVar, final a0.d dVar, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        final Context context;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1904307118);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? h0VarA0.M(hVar) : h0VarA0.t0(hVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(dVar) ? 32 : 16;
        }
        boolean z10 = true;
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1904307118, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:133)");
            }
            if (Build.VERSION.SDK_INT >= 28) {
                h0VarA0.N(-1009482584);
                context = (Context) h0VarA0.f0(AndroidCompositionLocals_androidKt.c());
                h0VarA0.J();
            } else {
                h0VarA0.N(-1009433480);
                h0VarA0.J();
                context = null;
            }
            boolean zT0 = h0VarA0.t0(dVar);
            if ((i11 & 14) != 4 && ((i11 & 8) == 0 || !h0VarA0.t0(hVar))) {
                z10 = false;
            }
            boolean zT02 = zT0 | z10 | h0VarA0.t0(context);
            Object objR0 = h0VarA0.r0();
            if (zT02 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.foundation.text.contextmenu.internal.b0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return k0.n(dVar, context, hVar, (androidx.compose.foundation.contextmenu.s) obj);
                    }
                };
                h0VarA0.h0(objR0);
            }
            androidx.compose.foundation.contextmenu.f0.k(null, null, (Function1) objR0, h0VarA0, 0, 3);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.contextmenu.internal.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k0.q(hVar, dVar, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(a0.d dVar, Context context, final a0.h hVar, androidx.compose.foundation.contextmenu.s sVar) {
        androidx.compose.foundation.contextmenu.s sVar2;
        List listB = dVar.b();
        int size = listB.size();
        int i10 = 0;
        while (i10 < size) {
            final a0.b bVar = (a0.b) listB.get(i10);
            if (bVar instanceof a0.e) {
                sVar2 = sVar;
                androidx.compose.foundation.contextmenu.s.g(sVar2, new Function2() { // from class: androidx.compose.foundation.text.contextmenu.internal.e0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return k0.o(bVar, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                }, null, false, ((a0.e) bVar).c() == 0 ? null : new androidx.compose.runtime.internal.z(-1930700965, true, new a(bVar)), new Function0() { // from class: androidx.compose.foundation.text.contextmenu.internal.f0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return k0.p(bVar, hVar);
                    }
                }, 6, null);
            } else {
                sVar2 = sVar;
                if (bVar instanceof a0.i) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        k1.f13301a.q(sVar2, context, (a0.i) bVar);
                    }
                } else if (bVar instanceof a0.g) {
                    sVar2.i();
                }
            }
            i10++;
            sVar = sVar2;
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 6140, key = 666084174, startOffset = 6121)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final String o(a0.b bVar, androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(666084174);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(666084174, i10, -1, "androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdown.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:145)");
        }
        String strB = ((a0.e) bVar).b();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return strB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(a0.b bVar, a0.h hVar) {
        ((a0.e) bVar).d().invoke(hVar);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(a0.h hVar, a0.d dVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        m(hVar, dVar, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 7553, key = -1240244237, startOffset = 6896)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void r(@androidx.annotation.v final int i10, final long j10, androidx.compose.runtime.h0 h0Var, final int i11) {
        int i12;
        o7 o7VarC0;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1240244237);
        if ((i11 & 6) == 0) {
            i12 = (h0VarA0.T(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= h0VarA0.U(j10) ? 32 : 16;
        }
        if (h0VarA0.r((i12 & 19) != 18, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1240244237, i12, -1, "androidx.compose.foundation.text.contextmenu.internal.IconBox (DefaultTextContextMenuDropdownProvider.android.kt:166)");
            }
            Context context = (Context) h0VarA0.f0(AndroidCompositionLocals_androidKt.c());
            boolean zM = ((i12 & 14) == 4) | h0VarA0.M(context);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = Integer.valueOf(context.obtainStyledAttributes(new int[]{i10}).getResourceId(0, -1));
                h0VarA0.h0(objR0);
            }
            int iIntValue = ((Number) objR0).intValue();
            if (iIntValue == -1) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    function2 = new Function2() { // from class: androidx.compose.foundation.text.contextmenu.internal.g0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return k0.s(i10, j10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    };
                    ((m6) o7VarC0).a(function2);
                }
                return;
            }
            androidx.compose.ui.graphics.painter.e eVarC = w0.e.c(iIntValue, h0VarA0, 0);
            boolean z10 = (i12 & org.objectweb.asm.w.Y1) == 32;
            Object objR02 = h0VarA0.r0();
            if (z10 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = j10 == 16 ? null : i2.a.d(i2.f32542b, j10, 0, 2, null);
                h0VarA0.h0(objR02);
            }
            androidx.compose.foundation.layout.c0.b(androidx.compose.ui.draw.z.b(u9.w(androidx.compose.ui.g0.O, androidx.compose.foundation.contextmenu.t.f7940a.i()), eVarC, false, null, androidx.compose.ui.layout.n.f34236a.i(), 0.0f, (i2) objR02, 22, null), h0VarA0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            function2 = new Function2() { // from class: androidx.compose.foundation.text.contextmenu.internal.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k0.t(i10, j10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            };
            ((m6) o7VarC0).a(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(int i10, long j10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        r(i10, j10, h0Var, n6.a(i11 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(int i10, long j10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        r(i10, j10, h0Var, n6.a(i11 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 5629, key = -2040393164, startOffset = 4862)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void u(final a0.h hVar, final androidx.compose.foundation.text.contextmenu.provider.k kVar, final Function0<? extends androidx.compose.ui.layout.j0> function0, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2040393164);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? h0VarA0.M(hVar) : h0VarA0.t0(hVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? h0VarA0.M(kVar) : h0VarA0.t0(kVar) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i11 |= h0VarA0.t0(function0) ? 256 : 128;
        }
        boolean z10 = false;
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2040393164, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.OpenContextMenu (DefaultTextContextMenuDropdownProvider.android.kt:109)");
            }
            boolean z11 = (i11 & org.objectweb.asm.w.Y1) == 32 || ((i11 & 64) != 0 && h0VarA0.M(kVar));
            Object objR0 = h0VarA0.r0();
            if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new m0(new androidx.compose.foundation.contextmenu.o(new Function0() { // from class: androidx.compose.foundation.text.contextmenu.internal.i0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return k0.v(kVar, function0);
                    }
                }, (Function2) null, 2, (DefaultConstructorMarker) null));
                h0VarA0.h0(objR0);
            }
            m0 m0Var = (m0) objR0;
            if ((i11 & 14) == 4 || ((i11 & 8) != 0 && h0VarA0.t0(hVar))) {
                z10 = true;
            }
            Object objR02 = h0VarA0.r0();
            if (z10 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new Function0() { // from class: androidx.compose.foundation.text.contextmenu.internal.j0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return k0.g(hVar);
                    }
                };
                h0VarA0.h0(objR02);
            }
            androidx.compose.ui.window.c.a(m0Var, (Function0) objR02, f13299a, androidx.compose.runtime.internal.a0.e(1315155414, true, new Function2() { // from class: androidx.compose.foundation.text.contextmenu.internal.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k0.x(kVar, hVar, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0VarA0, 54), h0VarA0, 3456, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.contextmenu.internal.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k0.z(hVar, kVar, function0, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.unit.r v(androidx.compose.foundation.text.contextmenu.provider.k kVar, Function0 function0) {
        return androidx.compose.ui.unit.r.c(androidx.compose.ui.unit.s.g(kVar.H5((androidx.compose.ui.layout.j0) function0.invoke())));
    }

    private static final Unit w(a0.h hVar) {
        hVar.close();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 5627, key = 1315155414, startOffset = 5484)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit x(androidx.compose.foundation.text.contextmenu.provider.k kVar, a0.h hVar, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1315155414, i10, -1, "androidx.compose.foundation.text.contextmenu.internal.OpenContextMenu.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:124)");
            }
            boolean zM = h0Var.M(kVar);
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = t8.e(new b(kVar));
                h0Var.h0(objR0);
            }
            m(hVar, (a0.d) ((d9) objR0).getValue(), h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    private static final a0.d y(d9<a0.d> d9Var) {
        return d9Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(a0.h hVar, androidx.compose.foundation.text.contextmenu.provider.k kVar, Function0 function0, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        u(hVar, kVar, function0, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }
}