package androidx.compose.foundation.text;

import androidx.compose.foundation.text.h2;
import androidx.compose.runtime.h0;
import androidx.compose.ui.g0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.profileinstaller.n;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ClickableText.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001as\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/text/f;", "text", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/text/v4;", "style", "", "softWrap", "Landroidx/compose/ui/text/style/z;", "overflow", "", "maxLines", "Lkotlin/Function1;", "Landroidx/compose/ui/text/m4;", "", "onTextLayout", "onClick", "d", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;ZIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClickableText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClickableText.kt\nandroidx/compose/foundation/text/ClickableTextKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,104:1\n1047#2,6:105\n1047#2,6:111\n1047#2,6:117\n1047#2,6:123\n*S KotlinDebug\n*F\n+ 1 ClickableText.kt\nandroidx/compose/foundation/text/ClickableTextKt\n*L\n78#1:105,6\n81#1:111,6\n83#1:117,6\n98#1:123,6\n*E\n"})
public final class h2 {

    /* JADX INFO: compiled from: ClickableText.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<androidx.compose.ui.text.m4> f13652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Unit> f13653b;

        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.runtime.e5<androidx.compose.ui.text.m4> e5Var, Function1<? super Integer, Unit> function1) {
            this.f13652a = e5Var;
            this.f13653b = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(androidx.compose.runtime.e5 e5Var, Function1 function1, o0.g gVar) {
            androidx.compose.ui.text.m4 m4Var = (androidx.compose.ui.text.m4) e5Var.getValue();
            if (m4Var != null) {
                function1.invoke(Integer.valueOf(m4Var.y(gVar.B())));
            }
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            final androidx.compose.runtime.e5<androidx.compose.ui.text.m4> e5Var = this.f13652a;
            final Function1<Integer, Unit> function1 = this.f13653b;
            Object objO = androidx.compose.foundation.gestures.j5.o(n0Var, null, null, null, new Function1() { // from class: androidx.compose.foundation.text.g2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return h2.a.b(e5Var, function1, (o0.g) obj);
                }
            }, continuation, 7, null);
            return objO == CoroutineSingletons.COROUTINE_SUSPENDED ? objO : Unit.f107790a;
        }
    }

    public static Unit a(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f5  */
    @androidx.compose.runtime.internal.k0(endOffset = 4456, key = -246609449, startOffset = 3483)
    @Deprecated(message = "Use Text or BasicText and pass an AnnotatedString that contains a LinkAnnotation. Check LinkAnnotation's documentation for more details and samples.")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(@qd.l final androidx.compose.ui.text.f fVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.text.v4 v4Var, boolean z10, int i10, int i11, @qd.m Function1<? super androidx.compose.ui.text.m4, Unit> function1, @qd.l final Function1<? super Integer, Unit> function12, @qd.m androidx.compose.runtime.h0 h0Var, final int i12, final int i13) {
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        androidx.compose.ui.text.v4 v4Var2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        androidx.compose.runtime.h0 h0Var2;
        final boolean z11;
        final int i21;
        final androidx.compose.ui.text.v4 v4Var3;
        final Function1<? super androidx.compose.ui.text.m4, Unit> function13;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.text.v4 v4Var4;
        int i22;
        int i23;
        final Function1<? super androidx.compose.ui.text.m4, Unit> function14;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-246609449);
        if ((i12 & 6) == 0) {
            i14 = (h0VarA0.M(fVar) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        int i24 = i13 & 2;
        if (i24 != 0) {
            i14 |= 48;
        } else {
            if ((i12 & 48) == 0) {
                g0Var2 = g0Var;
                i14 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i15 = i13 & 4;
            if (i15 == 0) {
                i14 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                    v4Var2 = v4Var;
                    i14 |= h0VarA0.M(v4Var2) ? 256 : 128;
                }
                i16 = i13 & 8;
                if (i16 != 0) {
                    i14 |= 3072;
                } else {
                    if ((i12 & 3072) == 0) {
                        i14 |= h0VarA0.P(z10) ? 2048 : 1024;
                    }
                    i17 = i13 & 16;
                    if (i17 != 0) {
                        if ((i12 & 24576) == 0) {
                            i18 = i10;
                            i14 |= h0VarA0.T(i18) ? 16384 : 8192;
                        }
                        i19 = i13 & 32;
                        if (i19 != 0) {
                            i14 |= n.c.f61245m;
                        } else if ((i12 & n.c.f61245m) == 0) {
                            i14 |= h0VarA0.T(i11) ? 131072 : 65536;
                        }
                        i20 = i13 & 64;
                        if (i20 != 0) {
                            i14 |= 1572864;
                        } else if ((i12 & 1572864) == 0) {
                            i14 |= h0VarA0.t0(function1) ? 1048576 : 524288;
                        }
                        if ((i12 & 12582912) == 0) {
                            i14 |= h0VarA0.t0(function12) ? 8388608 : 4194304;
                        }
                        if (h0VarA0.r((i14 & 4793491) != 4793490, i14 & 1)) {
                            if (i24 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if (i15 != 0) {
                                androidx.compose.ui.text.v4.f37127d.getClass();
                                v4Var4 = androidx.compose.ui.text.v4.f37129f;
                            } else {
                                v4Var4 = v4Var2;
                            }
                            boolean z12 = i16 != 0 ? true : z10;
                            if (i17 != 0) {
                                androidx.compose.ui.text.style.z.f37097b.getClass();
                                i18 = androidx.compose.ui.text.style.z.f37098c;
                            }
                            if (i19 != 0) {
                                i23 = Integer.MAX_VALUE;
                                i22 = i20;
                            } else {
                                i22 = i20;
                                i23 = i11;
                            }
                            if (i22 != 0) {
                                Object objR0 = h0VarA0.r0();
                                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = new d2();
                                    h0VarA0.h0(objR0);
                                }
                                function14 = (Function1) objR0;
                            } else {
                                function14 = function1;
                            }
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-246609449, i14, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                            }
                            Object objR02 = h0VarA0.r0();
                            h0.a aVar = androidx.compose.runtime.h0.f30440a;
                            if (objR02 == aVar.a()) {
                                objR02 = androidx.compose.runtime.y8.g(null, null, 2, null);
                                h0VarA0.h0(objR02);
                            }
                            final androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR02;
                            g0.a aVar2 = androidx.compose.ui.g0.O;
                            boolean z13 = (29360128 & i14) == 8388608;
                            Object objR03 = h0VarA0.r0();
                            if (z13 || objR03 == aVar.a()) {
                                objR03 = new a(e5Var, function12);
                                h0VarA0.h0(objR03);
                            }
                            androidx.compose.ui.g0 g0VarW3 = g0Var2.w3(androidx.compose.ui.input.pointer.a1.e(aVar2, function12, (PointerInputEventHandler) objR03));
                            boolean z14 = (i14 & 3670016) == 1048576;
                            Object objR04 = h0VarA0.r0();
                            if (z14 || objR04 == aVar.a()) {
                                objR04 = new Function1() { // from class: androidx.compose.foundation.text.e2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return h2.f(e5Var, function14, (androidx.compose.ui.text.m4) obj);
                                    }
                                };
                                h0VarA0.h0(objR04);
                            }
                            h0Var2 = h0VarA0;
                            y1.y(fVar, g0VarW3, v4Var4, (Function1) objR04, i18, z12, i23, 0, null, null, null, h0Var2, (58254 & i14) | (458752 & (i14 << 6)) | ((i14 << 3) & 3670016), 0, 1920);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            function13 = function14;
                            v4Var3 = v4Var4;
                            z11 = z12;
                            i21 = i23;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            z11 = z10;
                            i21 = i11;
                            v4Var3 = v4Var2;
                            function13 = function1;
                        }
                        final androidx.compose.ui.g0 g0Var3 = g0Var2;
                        final int i25 = i18;
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.f2
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return h2.g(fVar, g0Var3, v4Var3, z11, i25, i21, function13, function12, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i14 |= 24576;
                    i18 = i10;
                    i19 = i13 & 32;
                    if (i19 != 0) {
                    }
                    i20 = i13 & 64;
                    if (i20 != 0) {
                    }
                    if ((i12 & 12582912) == 0) {
                    }
                    if (h0VarA0.r((i14 & 4793491) != 4793490, i14 & 1)) {
                    }
                    final androidx.compose.ui.g0 g0Var32 = g0Var2;
                    final int i252 = i18;
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i17 = i13 & 16;
                if (i17 != 0) {
                }
                i18 = i10;
                i19 = i13 & 32;
                if (i19 != 0) {
                }
                i20 = i13 & 64;
                if (i20 != 0) {
                }
                if ((i12 & 12582912) == 0) {
                }
                if (h0VarA0.r((i14 & 4793491) != 4793490, i14 & 1)) {
                }
                final androidx.compose.ui.g0 g0Var322 = g0Var2;
                final int i2522 = i18;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            v4Var2 = v4Var;
            i16 = i13 & 8;
            if (i16 != 0) {
            }
            i17 = i13 & 16;
            if (i17 != 0) {
            }
            i18 = i10;
            i19 = i13 & 32;
            if (i19 != 0) {
            }
            i20 = i13 & 64;
            if (i20 != 0) {
            }
            if ((i12 & 12582912) == 0) {
            }
            if (h0VarA0.r((i14 & 4793491) != 4793490, i14 & 1)) {
            }
            final androidx.compose.ui.g0 g0Var3222 = g0Var2;
            final int i25222 = i18;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i15 = i13 & 4;
        if (i15 == 0) {
        }
        v4Var2 = v4Var;
        i16 = i13 & 8;
        if (i16 != 0) {
        }
        i17 = i13 & 16;
        if (i17 != 0) {
        }
        i18 = i10;
        i19 = i13 & 32;
        if (i19 != 0) {
        }
        i20 = i13 & 64;
        if (i20 != 0) {
        }
        if ((i12 & 12582912) == 0) {
        }
        if (h0VarA0.r((i14 & 4793491) != 4793490, i14 & 1)) {
        }
        final androidx.compose.ui.g0 g0Var32222 = g0Var2;
        final int i252222 = i18;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    private static final Unit e(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(androidx.compose.runtime.e5 e5Var, Function1 function1, androidx.compose.ui.text.m4 m4Var) {
        e5Var.setValue(m4Var);
        function1.invoke(m4Var);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(androidx.compose.ui.text.f fVar, androidx.compose.ui.g0 g0Var, androidx.compose.ui.text.v4 v4Var, boolean z10, int i10, int i11, Function1 function1, Function1 function12, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        d(fVar, g0Var, v4Var, z10, i10, i11, function1, function12, h0Var, androidx.compose.runtime.n6.a(i12 | 1), i13);
        return Unit.f107790a;
    }
}