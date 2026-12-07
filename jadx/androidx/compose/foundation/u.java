package androidx.compose.foundation;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.compose.foundation.l;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.o7;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidExternalSurface.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0001\u0010\u0002\u001aZ\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001aR\u0010\u0018\u001a\u00020\u000e2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/k;", "t", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/k;", "Landroidx/compose/ui/g0;", "modifier", "", "isOpaque", "Landroidx/compose/ui/unit/v;", "surfaceSize", "Landroidx/compose/foundation/l;", "zOrder", "isSecure", "Lkotlin/Function1;", "Landroidx/compose/foundation/j;", "", "Lkotlin/ExtensionFunctionType;", "onInit", "n", "(Landroidx/compose/ui/g0;ZJIZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/foundation/i;", "s", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/i;", "Landroidx/compose/ui/graphics/v3;", "transform", "i", "(Landroidx/compose/ui/g0;ZJ[FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidExternalSurface.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidExternalSurface.android.kt\nandroidx/compose/foundation/AndroidExternalSurface_androidKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,456:1\n615#2:457\n612#2,6:458\n615#2:495\n612#2,6:496\n1047#3,3:464\n1050#3,3:468\n1047#3,6:471\n1047#3,6:477\n1047#3,6:483\n1047#3,6:489\n1047#3,3:502\n1050#3,3:506\n1047#3,6:509\n1047#3,6:515\n1047#3,6:521\n1047#3,6:527\n613#4:467\n613#4:505\n54#5:533\n59#5:535\n54#5:537\n59#5:539\n85#6:534\n90#6:536\n85#6:538\n90#6:540\n1#7:541\n*S KotlinDebug\n*F\n+ 1 AndroidExternalSurface.android.kt\nandroidx/compose/foundation/AndroidExternalSurface_androidKt\n*L\n189#1:457\n189#1:458,6\n372#1:495\n372#1:496,6\n189#1:464,3\n189#1:468,3\n190#1:471,6\n279#1:477,6\n286#1:483,6\n287#1:489,6\n372#1:502,3\n372#1:506,3\n373#1:509,6\n437#1:515,6\n439#1:521,6\n440#1:527,6\n189#1:467\n372#1:505\n289#1:533\n289#1:535\n442#1:537\n442#1:539\n289#1:534\n289#1:536\n442#1:538\n442#1:540\n*E\n"})
public final class u {
    public static Unit a(TextureView textureView) {
        return Unit.f107790a;
    }

    public static TextureView c(Context context) {
        return new TextureView(context);
    }

    public static Unit f(SurfaceView surfaceView) {
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011d  */
    @androidx.compose.runtime.internal.k0(endOffset = 19421, key = 217541314, startOffset = 18357)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(@qd.m androidx.compose.ui.g0 g0Var, boolean z10, long j10, @qd.m float[] fArr, @qd.l final Function1<? super j, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        boolean z11;
        long j11;
        int i13;
        Function1<? super j, Unit> function12;
        final float[] fArr2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final long j12;
        o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        final float[] fArr3;
        final boolean z13;
        final i iVarS;
        Object objR0;
        h0.a aVar;
        Object objR02;
        boolean zT0;
        Object objR03;
        final long j13;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(217541314);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i12 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i12 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i12 = i10;
        }
        int i15 = i11 & 2;
        if (i15 == 0) {
            if ((i10 & 48) == 0) {
                z11 = z10;
                i12 |= h0VarA0.P(z11) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                j11 = j10;
                i12 |= ((i11 & 4) == 0 && h0VarA0.U(j11)) ? 256 : 128;
            } else {
                j11 = j10;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                i12 |= h0VarA0.t0(fArr != null ? androidx.compose.ui.graphics.v3.a(fArr) : null) ? 2048 : 1024;
            }
            if ((i10 & 24576) != 0) {
                function12 = function1;
                i12 |= h0VarA0.t0(function12) ? 16384 : 8192;
            } else {
                function12 = function1;
            }
            if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
                h0VarA0.E();
                fArr2 = fArr;
                g0Var3 = g0Var2;
                z12 = z11;
                j12 = j11;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    g0Var4 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if (i15 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 4) != 0) {
                        androidx.compose.ui.unit.v.f37266b.getClass();
                        i12 &= -897;
                        j11 = androidx.compose.ui.unit.v.f37267c;
                    }
                    if (i13 != 0) {
                        z13 = z11;
                        fArr3 = null;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(217541314, i12, -1, "androidx.compose.foundation.AndroidEmbeddedExternalSurface (AndroidExternalSurface.android.kt:432)");
                        }
                        iVarS = s(h0VarA0, 0);
                        objR0 = h0VarA0.r0();
                        aVar = androidx.compose.runtime.h0.f30440a;
                        if (objR0 == aVar.a()) {
                            objR0 = new q();
                            h0VarA0.h0(objR0);
                        }
                        Function1 function13 = (Function1) objR0;
                        objR02 = h0VarA0.r0();
                        if (objR02 == aVar.a()) {
                            objR02 = new r();
                            h0VarA0.h0(objR02);
                        }
                        Function1 function14 = (Function1) objR02;
                        zT0 = ((((i12 & 896) ^ androidx.media3.exoplayer.i5.R0) <= 256 && h0VarA0.U(j11)) || (i12 & androidx.media3.exoplayer.i5.R0) == 256) | h0VarA0.t0(iVarS) | ((57344 & i12) == 16384) | ((i12 & org.objectweb.asm.w.Y1) == 32) | h0VarA0.t0(fArr3 != null ? androidx.compose.ui.graphics.v3.a(fArr3) : null);
                        objR03 = h0VarA0.r0();
                        if (zT0 || objR03 == aVar.a()) {
                            j13 = j11;
                            final Function1<? super j, Unit> function15 = function12;
                            objR03 = new Function1() { // from class: androidx.compose.foundation.s
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return u.l(j13, iVarS, function15, z13, fArr3, (TextureView) obj);
                                }
                            };
                            h0VarA0.h0(objR03);
                        } else {
                            j13 = j11;
                        }
                        androidx.compose.ui.g0 g0Var5 = g0Var4;
                        androidx.compose.ui.viewinterop.o.b(function13, g0Var5, function14, null, (Function1) objR03, h0VarA0, ((i12 << 3) & org.objectweb.asm.w.Y1) | 390, 8);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var5;
                        j12 = j13;
                        z12 = z13;
                        fArr2 = fArr3;
                    } else {
                        fArr3 = fArr;
                    }
                } else {
                    h0VarA0.E();
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    fArr3 = fArr;
                    g0Var4 = g0Var2;
                }
                z13 = z11;
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                iVarS = s(h0VarA0, 0);
                objR0 = h0VarA0.r0();
                aVar = androidx.compose.runtime.h0.f30440a;
                if (objR0 == aVar.a()) {
                }
                Function1 function132 = (Function1) objR0;
                objR02 = h0VarA0.r0();
                if (objR02 == aVar.a()) {
                }
                Function1 function142 = (Function1) objR02;
                if (((i12 & 896) ^ androidx.media3.exoplayer.i5.R0) <= 256) {
                    zT0 = ((((i12 & 896) ^ androidx.media3.exoplayer.i5.R0) <= 256 && h0VarA0.U(j11)) || (i12 & androidx.media3.exoplayer.i5.R0) == 256) | h0VarA0.t0(iVarS) | ((57344 & i12) == 16384) | ((i12 & org.objectweb.asm.w.Y1) == 32) | h0VarA0.t0(fArr3 != null ? androidx.compose.ui.graphics.v3.a(fArr3) : null);
                    objR03 = h0VarA0.r0();
                    if (zT0) {
                        j13 = j11;
                        final Function1 function152 = function12;
                        objR03 = new Function1() { // from class: androidx.compose.foundation.s
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return u.l(j13, iVarS, function152, z13, fArr3, (TextureView) obj);
                            }
                        };
                        h0VarA0.h0(objR03);
                        androidx.compose.ui.g0 g0Var52 = g0Var4;
                        androidx.compose.ui.viewinterop.o.b(function132, g0Var52, function142, null, (Function1) objR03, h0VarA0, ((i12 << 3) & org.objectweb.asm.w.Y1) | 390, 8);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        g0Var3 = g0Var52;
                        j12 = j13;
                        z12 = z13;
                        fArr2 = fArr3;
                    }
                } else {
                    zT0 = ((((i12 & 896) ^ androidx.media3.exoplayer.i5.R0) <= 256 && h0VarA0.U(j11)) || (i12 & androidx.media3.exoplayer.i5.R0) == 256) | h0VarA0.t0(iVarS) | ((57344 & i12) == 16384) | ((i12 & org.objectweb.asm.w.Y1) == 32) | h0VarA0.t0(fArr3 != null ? androidx.compose.ui.graphics.v3.a(fArr3) : null);
                    objR03 = h0VarA0.r0();
                    if (zT0) {
                    }
                }
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.t
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return u.m(g0Var3, z12, j12, fArr2, function1, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 48;
        z11 = z10;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        if ((i10 & 24576) != 0) {
        }
        if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    private static final TextureView j(Context context) {
        return new TextureView(context);
    }

    private static final Unit k(TextureView textureView) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(long j10, i iVar, Function1 function1, boolean z10, float[] fArr, TextureView textureView) {
        Matrix matrixJ;
        SurfaceTexture surfaceTexture;
        if (!h.a(androidx.compose.ui.unit.v.f37266b, j10) && (surfaceTexture = textureView.getSurfaceTexture()) != null) {
            surfaceTexture.setDefaultBufferSize((int) (j10 >> 32), (int) (4294967295L & j10));
        }
        iVar.l(j10);
        if (textureView.getSurfaceTextureListener() != iVar) {
            function1.invoke(iVar);
            textureView.setSurfaceTextureListener(iVar);
        }
        textureView.setOpaque(z10);
        if (fArr != null) {
            matrixJ = iVar.j();
            androidx.compose.ui.graphics.s0.a(matrixJ, fArr);
        } else {
            matrixJ = null;
        }
        textureView.setTransform(matrixJ);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(androidx.compose.ui.g0 g0Var, boolean z10, long j10, float[] fArr, Function1 function1, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        i(g0Var, z10, j10, fArr, function1, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    @androidx.compose.runtime.internal.k0(endOffset = 13107, key = 640888974, startOffset = 11713)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(@qd.m androidx.compose.ui.g0 g0Var, boolean z10, long j10, int i10, boolean z11, @qd.l final Function1<? super j, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z12;
        long j11;
        int i14;
        int iA;
        int i15;
        boolean z13;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z14;
        final long j12;
        final boolean z15;
        final int i16;
        o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        long j13;
        boolean z16;
        int i17;
        boolean z17;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(640888974);
        int i18 = i12 & 1;
        if (i18 != 0) {
            i13 = i11 | 6;
            g0Var2 = g0Var;
        } else if ((i11 & 6) == 0) {
            g0Var2 = g0Var;
            i13 = (h0VarA0.M(g0Var2) ? 4 : 2) | i11;
        } else {
            g0Var2 = g0Var;
            i13 = i11;
        }
        int i19 = i12 & 2;
        if (i19 != 0) {
            i13 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                z12 = z10;
                i13 |= h0VarA0.P(z12) ? 32 : 16;
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
                j11 = j10;
                i13 |= ((i12 & 4) == 0 && h0VarA0.U(j11)) ? 256 : 128;
            } else {
                j11 = j10;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i11 & 3072) == 0) {
                    iA = i10;
                    i13 |= h0VarA0.T(iA) ? 2048 : 1024;
                }
                i15 = i12 & 16;
                if (i15 == 0) {
                    if ((i11 & 24576) == 0) {
                        z13 = z11;
                        i13 |= h0VarA0.P(z13) ? 16384 : 8192;
                    }
                    if ((i11 & n.c.f61245m) == 0) {
                        i13 |= h0VarA0.t0(function1) ? 131072 : 65536;
                    }
                    if (h0VarA0.r((i13 & 74899) == 74898, i13 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        z14 = z12;
                        j12 = j11;
                        z15 = z13;
                        i16 = iA;
                    } else {
                        h0VarA0.u0();
                        if ((i11 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var5 = i18 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if (i19 != 0) {
                                z12 = true;
                            }
                            if ((i12 & 4) != 0) {
                                androidx.compose.ui.unit.v.f37266b.getClass();
                                i13 &= -897;
                                j11 = androidx.compose.ui.unit.v.f37267c;
                            }
                            if (i14 != 0) {
                                l.f9710b.getClass();
                                iA = l.a();
                            }
                            if (i15 != 0) {
                                z13 = false;
                            }
                            g0Var4 = g0Var5;
                        } else {
                            h0VarA0.E();
                            if ((i12 & 4) != 0) {
                                i13 &= -897;
                            }
                            g0Var4 = g0Var2;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(640888974, i13, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:274)");
                        }
                        final k kVarT = t(h0VarA0, 0);
                        boolean zT0 = ((458752 & i13) == 131072) | h0VarA0.t0(kVarT);
                        Object objR0 = h0VarA0.r0();
                        if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR0 = new Function1() { // from class: androidx.compose.foundation.m
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return u.o(function1, kVarT, (Context) obj);
                                }
                            };
                            h0VarA0.h0(objR0);
                        }
                        Function1 function12 = (Function1) objR0;
                        Object objR02 = h0VarA0.r0();
                        h0.a aVar = androidx.compose.runtime.h0.f30440a;
                        if (objR02 == aVar.a()) {
                            objR02 = new n();
                            h0VarA0.h0(objR02);
                        }
                        Function1 function13 = (Function1) objR02;
                        boolean z18 = ((i13 & org.objectweb.asm.w.Y1) == 32) | ((((i13 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0VarA0.U(j11)) || (i13 & androidx.media3.exoplayer.i5.R0) == 256) | ((i13 & 7168) == 2048) | ((57344 & i13) == 16384);
                        Object objR03 = h0VarA0.r0();
                        if (z18 || objR03 == aVar.a()) {
                            final boolean z19 = z12;
                            final long j14 = j11;
                            final boolean z20 = z13;
                            final int i20 = iA;
                            objR03 = new Function1() { // from class: androidx.compose.foundation.o
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return u.q(j14, z19, i20, z20, (SurfaceView) obj);
                                }
                            };
                            j13 = j14;
                            z16 = z19;
                            i17 = i20;
                            z17 = z20;
                            h0VarA0.h0(objR03);
                        } else {
                            z16 = z12;
                            j13 = j11;
                            z17 = z13;
                            i17 = iA;
                        }
                        androidx.compose.ui.viewinterop.o.b(function12, g0Var4, function13, null, (Function1) objR03, h0VarA0, ((i13 << 3) & org.objectweb.asm.w.Y1) | androidx.media3.exoplayer.i5.R0, 8);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        j12 = j13;
                        g0Var3 = g0Var4;
                        z15 = z17;
                        i16 = i17;
                        z14 = z16;
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.p
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return u.r(g0Var3, z14, j12, i16, z15, function1, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i13 |= 24576;
                z13 = z11;
                if ((i11 & n.c.f61245m) == 0) {
                }
                if (h0VarA0.r((i13 & 74899) == 74898, i13 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            iA = i10;
            i15 = i12 & 16;
            if (i15 == 0) {
            }
            z13 = z11;
            if ((i11 & n.c.f61245m) == 0) {
            }
            if (h0VarA0.r((i13 & 74899) == 74898, i13 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        z12 = z10;
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        iA = i10;
        i15 = i12 & 16;
        if (i15 == 0) {
        }
        z13 = z11;
        if ((i11 & n.c.f61245m) == 0) {
        }
        if (h0VarA0.r((i13 & 74899) == 74898, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SurfaceView o(Function1 function1, k kVar, Context context) {
        SurfaceView surfaceView = new SurfaceView(context);
        function1.invoke(kVar);
        surfaceView.getHolder().addCallback(kVar);
        return surfaceView;
    }

    private static final Unit p(SurfaceView surfaceView) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(long j10, boolean z10, int i10, boolean z11, SurfaceView surfaceView) {
        if (h.a(androidx.compose.ui.unit.v.f37266b, j10)) {
            surfaceView.getHolder().setSizeFromLayout();
        } else {
            surfaceView.getHolder().setFixedSize((int) (j10 >> 32), (int) (j10 & 4294967295L));
        }
        surfaceView.getHolder().setFormat(z10 ? -1 : -3);
        l.a aVar = l.f9710b;
        aVar.getClass();
        if (i10 == l.a()) {
            surfaceView.setZOrderOnTop(false);
        } else {
            aVar.getClass();
            if (i10 == l.b()) {
                surfaceView.setZOrderMediaOverlay(true);
            } else {
                aVar.getClass();
                if (i10 == l.c()) {
                    surfaceView.setZOrderOnTop(true);
                }
            }
        }
        surfaceView.setSecure(z11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(androidx.compose.ui.g0 g0Var, boolean z10, long j10, int i10, boolean z11, Function1 function1, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        n(g0Var, z10, j10, i10, z11, function1, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 14994, key = -1057437053, startOffset = 14796)
    @androidx.compose.runtime.q
    private static final i s(androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1057437053, i10, -1, "androidx.compose.foundation.rememberAndroidEmbeddedExternalSurfaceState (AndroidExternalSurface.android.kt:370)");
        }
        Object objR0 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR0 == aVar.a()) {
            objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0Var);
            h0Var.h0(objR0);
        }
        kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
        Object objR02 = h0Var.r0();
        if (objR02 == aVar.a()) {
            objR02 = new i(r0Var);
            h0Var.h0(objR02);
        }
        i iVar = (i) objR02;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return iVar;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 7265, key = -873615933, startOffset = 7091)
    @androidx.compose.runtime.q
    private static final k t(androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-873615933, i10, -1, "androidx.compose.foundation.rememberAndroidExternalSurfaceState (AndroidExternalSurface.android.kt:187)");
        }
        Object objR0 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR0 == aVar.a()) {
            objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0Var);
            h0Var.h0(objR0);
        }
        kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
        Object objR02 = h0Var.r0();
        if (objR02 == aVar.a()) {
            objR02 = new k(r0Var);
            h0Var.h0(objR02);
        }
        k kVar = (k) objR02;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return kVar;
    }
}