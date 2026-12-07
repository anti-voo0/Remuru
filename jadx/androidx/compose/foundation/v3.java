package androidx.compose.foundation;

import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Image.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aU\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a_\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aU\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001aU\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/graphics/l3;", "bitmap", "", "contentDescription", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/e;", "alignment", "Landroidx/compose/ui/layout/n;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "", "c", "(Landroidx/compose/ui/graphics/l3;Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/graphics/c3;", "filterQuality", "h", "(Landroidx/compose/ui/graphics/l3;Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;ILandroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/graphics/vector/d;", "imageVector", "e", "(Landroidx/compose/ui/graphics/vector/d;Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/graphics/painter/e;", "painter", "d", "(Landroidx/compose/ui/graphics/painter/e;Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;Landroidx/compose/runtime/h0;II)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Image.kt\nandroidx/compose/foundation/ImageKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,276:1\n1047#2,6:277\n1047#2,6:283\n1047#2,6:289\n124#3,6:295\n131#3,6:310\n138#3:318\n327#4,9:301\n336#4,2:316\n*S KotlinDebug\n*F\n+ 1 Image.kt\nandroidx/compose/foundation/ImageKt\n*L\n158#1:277,6\n251#1:283,6\n272#1:289,6\n261#1:295,6\n261#1:310,6\n261#1:318\n261#1:301,9\n261#1:316,2\n*E\n"})
public final class v3 {

    /* JADX INFO: compiled from: Image.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f16136a = new a();

        a() {
        }

        public static Unit f(t2.a aVar) {
            return Unit.f107790a;
        }

        private static final Unit g(t2.a aVar) {
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            return androidx.compose.ui.layout.h1.h8(h1Var, androidx.compose.ui.unit.c.r(j10), androidx.compose.ui.unit.c.q(j10), null, new u3(), 4, null);
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 4845, key = -2123228673, startOffset = 4386)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Consider usage of the Image composable that consumes an optional FilterQuality parameter", replaceWith = @ReplaceWith(expression = "Image(bitmap, contentDescription, modifier, alignment, contentScale, alpha, colorFilter, DefaultFilterQuality)", imports = {"androidx.compose.foundation", "androidx.compose.ui.graphics.DefaultAlpha", "androidx.compose.ui.Alignment", "androidx.compose.ui.graphics.drawscope.DrawScope.Companion.DefaultFilterQuality", "androidx.compose.ui.layout.ContentScale.Fit"}))
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void c(androidx.compose.ui.graphics.l3 l3Var, String str, androidx.compose.ui.g0 g0Var, androidx.compose.ui.e eVar, androidx.compose.ui.layout.n nVar, float f10, androidx.compose.ui.graphics.i2 i2Var, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 4) != 0) {
            g0Var = androidx.compose.ui.g0.O;
        }
        androidx.compose.ui.g0 g0Var2 = g0Var;
        androidx.compose.ui.e eVarI = (i11 & 8) != 0 ? androidx.compose.ui.e.f31990a.i() : eVar;
        androidx.compose.ui.layout.n nVarI = (i11 & 16) != 0 ? androidx.compose.ui.layout.n.f34236a.i() : nVar;
        float f11 = (i11 & 32) != 0 ? 1.0f : f10;
        androidx.compose.ui.graphics.i2 i2Var2 = (i11 & 64) != 0 ? null : i2Var;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2123228673, i10, -1, "androidx.compose.foundation.Image (Image.kt:98)");
        }
        androidx.compose.ui.graphics.c3.f32223b.getClass();
        h(l3Var, str, g0Var2, eVarI, nVarI, f11, i2Var2, androidx.compose.ui.graphics.c3.f32225d, h0Var, i10 & 4194302, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d8  */
    @androidx.compose.runtime.internal.k0(endOffset = 12530, key = 1142754848, startOffset = 11482)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(@qd.l final androidx.compose.ui.graphics.painter.e eVar, @qd.m final String str, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.e eVar2, @qd.m androidx.compose.ui.layout.n nVar, float f10, @qd.m androidx.compose.ui.graphics.i2 i2Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        int i14;
        androidx.compose.ui.layout.n nVar2;
        int i15;
        float f11;
        int i16;
        final androidx.compose.ui.e eVar3;
        final androidx.compose.ui.graphics.i2 i2Var2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.layout.n nVar3;
        final float f12;
        o7 o7VarC0;
        androidx.compose.ui.g0 g0VarF;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1142754848);
        if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? h0VarA0.M(eVar) : h0VarA0.t0(eVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(str) ? 32 : 16;
        }
        int i17 = i11 & 4;
        if (i17 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    i12 |= h0VarA0.M(eVar2) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        nVar2 = nVar;
                        i12 |= h0VarA0.M(nVar2) ? 16384 : 8192;
                    }
                    i15 = i11 & 32;
                    if (i15 != 0) {
                        if ((196608 & i10) == 0) {
                            f11 = f10;
                            i12 |= h0VarA0.R(f11) ? 131072 : 65536;
                        }
                        i16 = i11 & 64;
                        if (i16 != 0) {
                            i12 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            i12 |= h0VarA0.M(i2Var) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
                            androidx.compose.ui.g0 g0Var4 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            androidx.compose.ui.e eVarI = i13 != 0 ? androidx.compose.ui.e.f31990a.i() : eVar2;
                            androidx.compose.ui.layout.n nVarI = i14 != 0 ? androidx.compose.ui.layout.n.f34236a.i() : nVar2;
                            float f13 = i15 != 0 ? 1.0f : f11;
                            androidx.compose.ui.graphics.i2 i2Var3 = i16 != 0 ? null : i2Var;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1142754848, i12, -1, "androidx.compose.foundation.Image (Image.kt:247)");
                            }
                            if (str != null) {
                                h0VarA0.N(1899222916);
                                g0.a aVar = androidx.compose.ui.g0.O;
                                boolean z10 = (i12 & org.objectweb.asm.w.Y1) == 32;
                                Object objR0 = h0VarA0.r0();
                                if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = new Function1() { // from class: androidx.compose.foundation.s3
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return v3.f(str, (androidx.compose.ui.semantics.k0) obj);
                                        }
                                    };
                                    h0VarA0.h0(objR0);
                                }
                                g0VarF = androidx.compose.ui.semantics.y.f(aVar, false, (Function1) objR0, 1, null);
                                h0VarA0.J();
                            } else {
                                h0VarA0.N(1899381698);
                                h0VarA0.J();
                                g0VarF = androidx.compose.ui.g0.O;
                            }
                            androidx.compose.ui.g0 g0Var5 = g0Var4;
                            androidx.compose.ui.g0 g0VarB = androidx.compose.ui.draw.z.b(androidx.compose.ui.draw.l.b(g0Var4.w3(g0VarF)), eVar, false, eVarI, nVarI, f13, i2Var3, 2, null);
                            Object objR02 = h0VarA0.r0();
                            if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR02 = a.f16136a;
                                h0VarA0.h0(objR02);
                            }
                            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR02;
                            int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarB);
                            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                            g.a aVar2 = androidx.compose.ui.node.g.S;
                            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
                            if (h0VarA0.b0() == null) {
                                androidx.compose.runtime.a0.r();
                                throw null;
                            }
                            h0VarA0.A();
                            if (h0VarA0.Y()) {
                                h0VarA0.z0(function0B);
                            } else {
                                h0VarA0.v();
                            }
                            q9.o(h0VarA0, f1Var, aVar2.f());
                            q9.o(h0VarA0, z0VarU, aVar2.h());
                            q9.l(h0VarA0, aVar2.a());
                            q9.o(h0VarA0, g0VarN, aVar2.g());
                            q9.o(h0VarA0, Integer.valueOf(iHashCode), aVar2.c());
                            h0VarA0.y();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            i2Var2 = i2Var3;
                            f12 = f13;
                            nVar3 = nVarI;
                            eVar3 = eVarI;
                            g0Var3 = g0Var5;
                        } else {
                            h0VarA0.E();
                            eVar3 = eVar2;
                            i2Var2 = i2Var;
                            g0Var3 = g0Var2;
                            nVar3 = nVar2;
                            f12 = f11;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.t3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return v3.g(eVar, str, g0Var3, eVar3, nVar3, f12, i2Var2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= n.c.f61245m;
                    f11 = f10;
                    i16 = i11 & 64;
                    if (i16 != 0) {
                    }
                    if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                nVar2 = nVar;
                i15 = i11 & 32;
                if (i15 != 0) {
                }
                f11 = f10;
                i16 = i11 & 64;
                if (i16 != 0) {
                }
                if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            i14 = i11 & 16;
            if (i14 != 0) {
            }
            nVar2 = nVar;
            i15 = i11 & 32;
            if (i15 != 0) {
            }
            f11 = f10;
            i16 = i11 & 64;
            if (i16 != 0) {
            }
            if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        i14 = i11 & 16;
        if (i14 != 0) {
        }
        nVar2 = nVar;
        i15 = i11 & 32;
        if (i15 != 0) {
        }
        f11 = f10;
        i16 = i11 & 64;
        if (i16 != 0) {
        }
        if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 9702, key = 1595907091, startOffset = 9148)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void e(@qd.l androidx.compose.ui.graphics.vector.d dVar, @qd.m String str, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.e eVar, @qd.m androidx.compose.ui.layout.n nVar, float f10, @qd.m androidx.compose.ui.graphics.i2 i2Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 4) != 0) {
            g0Var = androidx.compose.ui.g0.O;
        }
        androidx.compose.ui.g0 g0Var2 = g0Var;
        if ((i11 & 8) != 0) {
            eVar = androidx.compose.ui.e.f31990a.i();
        }
        androidx.compose.ui.e eVar2 = eVar;
        androidx.compose.ui.layout.n nVarI = (i11 & 16) != 0 ? androidx.compose.ui.layout.n.f34236a.i() : nVar;
        float f11 = (i11 & 32) != 0 ? 1.0f : f10;
        androidx.compose.ui.graphics.i2 i2Var2 = (i11 & 64) != 0 ? null : i2Var;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1595907091, i10, -1, "androidx.compose.foundation.Image (Image.kt:202)");
        }
        d(androidx.compose.ui.graphics.vector.v.j(dVar, h0Var, i10 & 14), str, g0Var2, eVar2, nVarI, f11, i2Var2, h0Var, androidx.compose.ui.graphics.vector.u.f33376o | (i10 & org.objectweb.asm.w.Y1) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10), 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        androidx.compose.ui.semantics.n.f35988b.getClass();
        androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35994h);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(androidx.compose.ui.graphics.painter.e eVar, String str, androidx.compose.ui.g0 g0Var, androidx.compose.ui.e eVar2, androidx.compose.ui.layout.n nVar, float f10, androidx.compose.ui.graphics.i2 i2Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        d(eVar, str, g0Var, eVar2, nVar, f10, i2Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 7656, key = -1396260732, startOffset = 6971)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void h(@qd.l androidx.compose.ui.graphics.l3 l3Var, @qd.m String str, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.e eVar, @qd.m androidx.compose.ui.layout.n nVar, float f10, @qd.m androidx.compose.ui.graphics.i2 i2Var, int i10, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        androidx.compose.ui.g0 g0Var2 = (i12 & 4) != 0 ? androidx.compose.ui.g0.O : g0Var;
        androidx.compose.ui.e eVarI = (i12 & 8) != 0 ? androidx.compose.ui.e.f31990a.i() : eVar;
        androidx.compose.ui.layout.n nVarI = (i12 & 16) != 0 ? androidx.compose.ui.layout.n.f34236a.i() : nVar;
        float f11 = (i12 & 32) != 0 ? 1.0f : f10;
        androidx.compose.ui.graphics.i2 i2Var2 = (i12 & 64) != 0 ? null : i2Var;
        int iB = (i12 & 128) != 0 ? androidx.compose.ui.graphics.drawscope.f.R.b() : i10;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1396260732, i11, -1, "androidx.compose.foundation.Image (Image.kt:156)");
        }
        boolean zM = h0Var.M(l3Var);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = androidx.compose.ui.graphics.painter.b.b(l3Var, 0L, 0L, iB, 6, null);
            h0Var.h0(objR0);
        }
        d((androidx.compose.ui.graphics.painter.a) objR0, str, g0Var2, eVarI, nVarI, f11, i2Var2, h0Var, androidx.compose.ui.graphics.painter.a.f32833o | (i11 & org.objectweb.asm.w.Y1) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (i11 & 3670016), 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
    }
}