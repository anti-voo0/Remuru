package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.ui.g0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w0;
import androidx.media3.exoplayer.i5;
import i1.a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidViewBinding.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u008b\u0001\u0010\u0012\u001a\u00020\u000f\"\b\b\u0000\u0010\u0001*\u00020\u00002K\u0010\u000b\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\r\u001a\u00020\f2\u0019\b\u0002\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aÃ\u0001\u0010\u0016\u001a\u00020\u000f\"\b\b\u0000\u0010\u0001*\u00020\u00002K\u0010\u000b\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\r\u001a\u00020\f2\u001b\b\u0002\u0010\u0014\u001a\u0015\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0002\b\u00102\u0019\b\u0002\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0002\b\u00102\u0019\b\u0002\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a%\u0010\u001a\u001a\u00020\u000f\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00182\u0006\u0010\u0019\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001d\u0010\u001c\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a+\u0010!\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u00072\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"La4/b;", "T", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Lkotlin/ParameterName;", "name", "inflater", "Landroid/view/ViewGroup;", "parent", "", "attachToParent", "factory", "Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "update", "k", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "onReset", "onRelease", "l", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "Landroid/view/View;", "binding", "y", "(Landroid/view/View;La4/b;)V", "x", "(Landroid/view/View;)La4/b;", "viewGroup", "Landroidx/fragment/app/FragmentContainerView;", "action", "w", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V", "ui-viewbinding"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidViewBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidViewBinding.kt\nandroidx/compose/ui/viewinterop/AndroidViewBindingKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 6 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,218:1\n1047#2,6:219\n1047#2,6:225\n1047#2,6:231\n1047#2,6:238\n1047#2,6:245\n1047#2,6:252\n1047#2,6:258\n1047#2,6:264\n75#3:237\n75#3:244\n1#4:251\n54#5,4:270\n48#6,11:274\n*S KotlinDebug\n*F\n+ 1 AndroidViewBinding.kt\nandroidx/compose/ui/viewinterop/AndroidViewBindingKt\n*L\n77#1:219,6\n147#1:225,6\n148#1:231,6\n155#1:238,6\n166#1:245,6\n174#1:252,6\n175#1:258,6\n195#1:264,6\n150#1:237\n164#1:244\n211#1:270,4\n190#1:274,11\n*E\n"})
public final class k {
    public static Unit d(a4.b bVar) {
        return Unit.f107790a;
    }

    public static Unit e(a4.b bVar) {
        return Unit.f107790a;
    }

    public static Unit j(a4.b bVar) {
        return Unit.f107790a;
    }

    @k0(endOffset = 4115, key = -1985291610, startOffset = 3816)
    @androidx.compose.runtime.q
    public static final <T extends a4.b> void k(@qd.l final Function3<? super LayoutInflater, ? super ViewGroup, ? super Boolean, ? extends T> function3, @qd.m g0 g0Var, @qd.m Function1<? super T, Unit> function1, @qd.m h0 h0Var, final int i10, final int i11) {
        int i12;
        final g0 g0Var2;
        final Function1<? super T, Unit> function12;
        Function1<? super T, Unit> function13;
        h0 h0VarA0 = h0Var.a0(-1985291610);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function3) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 != 0) {
            i12 |= i5.R0;
        } else if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.t0(function1) ? 256 : 128;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            if (i13 != 0) {
                g0Var = g0.O;
            }
            g0 g0Var3 = g0Var;
            if (i14 != 0) {
                Object objR0 = h0VarA0.r0();
                if (objR0 == h0.f30440a.a()) {
                    objR0 = new i();
                    h0VarA0.h0(objR0);
                }
                function13 = (Function1) objR0;
            } else {
                function13 = function1;
            }
            if (j0.G()) {
                j0.Q(-1985291610, i12, -1, "androidx.compose.ui.viewinterop.AndroidViewBinding (AndroidViewBinding.kt:77)");
            }
            l(function3, g0Var3, null, null, function13, h0VarA0, (i12 & 14) | i5.R0 | (i12 & org.objectweb.asm.w.Y1) | (57344 & (i12 << 6)), 8);
            if (j0.G()) {
                j0.P();
            }
            g0Var2 = g0Var3;
            function12 = function13;
        } else {
            h0VarA0.E();
            g0Var2 = g0Var;
            function12 = function1;
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.ui.viewinterop.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return k.n(function3, g0Var2, function12, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    @k0(endOffset = 11270, key = 509101952, startOffset = 8706)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T extends a4.b> void l(@qd.l final Function3<? super LayoutInflater, ? super ViewGroup, ? super Boolean, ? extends T> function3, @qd.m g0 g0Var, @qd.m Function1<? super T, Unit> function1, @qd.m Function1<? super T, Unit> function12, @qd.m Function1<? super T, Unit> function13, @qd.m h0 h0Var, final int i10, final int i11) {
        int i12;
        g0 g0Var2;
        int i13;
        int i14;
        Function1<? super T, Unit> function14;
        int i15;
        final Function1<? super T, Unit> function15;
        final Function1<? super T, Unit> function16;
        final g0 g0Var3;
        final Function1<? super T, Unit> function17;
        o7 o7VarC0;
        final Function1<? super T, Unit> function18;
        h0 h0VarA0 = h0Var.a0(509101952);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function3) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= i5.R0;
            } else {
                if ((i10 & i5.R0) == 0) {
                    i12 |= h0VarA0.t0(function1) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function14 = function12;
                        i12 |= h0VarA0.t0(function14) ? 2048 : 1024;
                    }
                    i15 = i11 & 16;
                    if (i15 != 0) {
                        if ((i10 & 24576) == 0) {
                            function15 = function13;
                            i12 |= h0VarA0.t0(function15) ? 16384 : 8192;
                        }
                        if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
                            g0 g0Var4 = i16 != 0 ? g0.O : g0Var2;
                            Function1 function19 = null;
                            final Function1<? super T, Unit> function110 = i13 != 0 ? null : function1;
                            if (i14 != 0) {
                                Object objR0 = h0VarA0.r0();
                                if (objR0 == h0.f30440a.a()) {
                                    objR0 = new b();
                                    h0VarA0.h0(objR0);
                                }
                                function18 = (Function1) objR0;
                            } else {
                                function18 = function14;
                            }
                            if (i15 != 0) {
                                Object objR02 = h0VarA0.r0();
                                if (objR02 == h0.f30440a.a()) {
                                    objR02 = new c();
                                    h0VarA0.h0(objR02);
                                }
                                function15 = (Function1) objR02;
                            }
                            if (j0.G()) {
                                j0.Q(509101952, i12, -1, "androidx.compose.ui.viewinterop.AndroidViewBinding (AndroidViewBinding.kt:148)");
                            }
                            View view = (View) h0VarA0.f0(AndroidCompositionLocals_androidKt.i());
                            boolean zM = h0VarA0.M(view);
                            Object objR03 = h0VarA0.r0();
                            if (zM || objR03 == h0.f30440a.a()) {
                                try {
                                    objR03 = FragmentManager.u0(view);
                                } catch (IllegalStateException unused) {
                                    objR03 = null;
                                }
                                h0VarA0.h0(objR03);
                            }
                            final Fragment fragment = (Fragment) objR03;
                            final Context context = (Context) h0VarA0.f0(AndroidCompositionLocals_androidKt.c());
                            boolean zT0 = ((i12 & 14) == 4) | h0VarA0.t0(fragment);
                            Object objR04 = h0VarA0.r0();
                            if (zT0 || objR04 == h0.f30440a.a()) {
                                objR04 = new Function1() { // from class: androidx.compose.ui.viewinterop.d
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return k.q(fragment, function3, (Context) obj);
                                    }
                                };
                                h0VarA0.h0(objR04);
                            }
                            Function1 function111 = (Function1) objR04;
                            if (function110 == null) {
                                h0VarA0.N(1128074792);
                            } else {
                                h0VarA0.N(1128074793);
                                boolean zM2 = h0VarA0.M(function110);
                                Object objR05 = h0VarA0.r0();
                                if (zM2 || objR05 == h0.f30440a.a()) {
                                    objR05 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return k.r(function110, (View) obj);
                                        }
                                    };
                                    h0VarA0.h0(objR05);
                                }
                                function19 = (Function1) objR05;
                            }
                            h0VarA0.J();
                            boolean zT02 = ((i12 & 7168) == 2048) | h0VarA0.t0(fragment) | h0VarA0.t0(context);
                            Object objR06 = h0VarA0.r0();
                            if (zT02 || objR06 == h0.f30440a.a()) {
                                objR06 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return k.s(function18, fragment, context, (View) obj);
                                    }
                                };
                                h0VarA0.h0(objR06);
                            }
                            Function1 function112 = (Function1) objR06;
                            boolean z10 = (57344 & i12) == 16384;
                            Object objR07 = h0VarA0.r0();
                            if (z10 || objR07 == h0.f30440a.a()) {
                                objR07 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return k.u(function15, (View) obj);
                                    }
                                };
                                h0VarA0.h0(objR07);
                            }
                            Function1<? super T, Unit> function113 = function18;
                            o.b(function111, g0Var4, function19, function112, (Function1) objR07, h0VarA0, i12 & org.objectweb.asm.w.Y1, 0);
                            if (j0.G()) {
                                j0.P();
                            }
                            function17 = function113;
                            function16 = function110;
                            g0Var3 = g0Var4;
                        } else {
                            h0VarA0.E();
                            function16 = function1;
                            g0Var3 = g0Var2;
                            function17 = function14;
                        }
                        final Function1<? super T, Unit> function114 = function15;
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.ui.viewinterop.h
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return k.v(function3, g0Var3, function16, function17, function114, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 24576;
                    function15 = function13;
                    if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
                    }
                    final Function1 function1142 = function15;
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function14 = function12;
                i15 = i11 & 16;
                if (i15 != 0) {
                }
                function15 = function13;
                if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
                }
                final Function1 function11422 = function15;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            function14 = function12;
            i15 = i11 & 16;
            if (i15 != 0) {
            }
            function15 = function13;
            if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
            }
            final Function1 function114222 = function15;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        function14 = function12;
        i15 = i11 & 16;
        if (i15 != 0) {
        }
        function15 = function13;
        if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
        }
        final Function1 function1142222 = function15;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    private static final Unit m(a4.b bVar) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Function3 function3, g0 g0Var, Function1 function1, int i10, int i11, h0 h0Var, int i12) {
        k(function3, g0Var, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final Unit o(a4.b bVar) {
        return Unit.f107790a;
    }

    private static final Unit p(a4.b bVar) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View q(Fragment fragment, Function3 function3, Context context) {
        LayoutInflater layoutInflaterFrom;
        if (fragment == null || (layoutInflaterFrom = fragment.getLayoutInflater()) == null) {
            layoutInflaterFrom = LayoutInflater.from(context);
        }
        a4.b bVar = (a4.b) function3.r(layoutInflaterFrom, new FrameLayout(context), Boolean.FALSE);
        View root = bVar.getRoot();
        y(root, bVar);
        return root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(Function1 function1, View view) {
        function1.invoke(x(view));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(Function1 function1, Fragment fragment, Context context, View view) {
        FragmentManager childFragmentManager;
        function1.invoke(x(view));
        final FragmentManager supportFragmentManager = null;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            if (fragment == null || (childFragmentManager = fragment.getChildFragmentManager()) == null) {
                FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
                if (fragmentActivity != null) {
                    supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                }
            } else {
                supportFragmentManager = childFragmentManager;
            }
            w(viewGroup, new Function1() { // from class: androidx.compose.ui.viewinterop.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return k.t(supportFragmentManager, (FragmentContainerView) obj);
                }
            });
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(FragmentManager fragmentManager, FragmentContainerView fragmentContainerView) {
        Fragment fragmentV0 = fragmentManager != null ? fragmentManager.v0(fragmentContainerView.getId()) : null;
        if (fragmentV0 != null && !fragmentManager.i1()) {
            w0 w0VarW = fragmentManager.w();
            w0VarW.B(fragmentV0);
            w0VarW.s();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(Function1 function1, View view) {
        function1.invoke(x(view));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(Function3 function3, g0 g0Var, Function1 function1, Function1 function12, Function1 function13, int i10, int i11, h0 h0Var, int i12) {
        l(function3, g0Var, function1, function12, function13, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final void w(ViewGroup viewGroup, Function1<? super FragmentContainerView, Unit> function1) {
        if (viewGroup instanceof FragmentContainerView) {
            function1.invoke(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            Intrinsics.h(childAt, "getChildAt(index)");
            if (childAt instanceof ViewGroup) {
                w((ViewGroup) childAt, function1);
            }
        }
    }

    private static final <T extends a4.b> T x(View view) {
        Object tag = view.getTag(a.C1061a.f98401a);
        Intrinsics.n(tag, "null cannot be cast to non-null type T of androidx.compose.ui.viewinterop.AndroidViewBindingKt.getBinding");
        return (T) tag;
    }

    private static final <T extends a4.b> void y(View view, T t10) {
        view.setTag(a.C1061a.f98401a, t10);
    }
}