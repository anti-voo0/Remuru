package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.a2;
import androidx.compose.foundation.layout.t;
import androidx.compose.ui.e;
import androidx.profileinstaller.n;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ContextualFlowLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0090\u0001\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\f21\u0010\u0016\u001a-\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\u000e¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0090\u0001\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u001c21\u0010\u0016\u001a-\u0012\u0004\u0012\u00020\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\u000e¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a¯\u0001\u0010,\u001a\u0014\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010%\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00130$¢\u0006\u0002\b\u00140#2;\u0010(\u001a7\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110&¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00130\u000e¢\u0006\u0002\b\u0014H\u0001¢\u0006\u0004\b,\u0010-\u001a¯\u0001\u0010.\u001a\u0014\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010%\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00130$¢\u0006\u0002\b\u00140#2;\u0010(\u001a7\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110&¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00130\u000e¢\u0006\u0002\b\u0014H\u0001¢\u0006\u0004\b.\u0010/¨\u00060"}, d2 = {"", "itemCount", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/foundation/layout/t$e;", "horizontalArrangement", "Landroidx/compose/foundation/layout/t$n;", "verticalArrangement", "Landroidx/compose/ui/e$c;", "itemVerticalAlignment", "maxItemsInEachRow", "maxLines", "Landroidx/compose/foundation/layout/v1;", "overflow", "Lkotlin/Function2;", "Landroidx/compose/foundation/layout/y1;", "Lkotlin/ParameterName;", "name", "index", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "h", "(ILandroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILandroidx/compose/foundation/layout/v1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/e$b;", "itemHorizontalAlignment", "maxItemsInEachColumn", "Landroidx/compose/foundation/layout/e1;", "Landroidx/compose/foundation/layout/h1;", "e", "(ILandroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILandroidx/compose/foundation/layout/e1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V", "maxItemsInMainAxis", "Landroidx/compose/foundation/layout/t4;", "overflowState", "", "Lkotlin/Function0;", "overflowComposables", "Landroidx/compose/foundation/layout/u4;", "info", "getComposable", "Landroidx/compose/ui/layout/n3;", "Landroidx/compose/ui/unit/c;", "Landroidx/compose/ui/layout/g1;", "l", "(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILandroidx/compose/foundation/layout/t4;ILjava/util/List;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;I)Lkotlin/jvm/functions/Function2;", "k", "(Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILandroidx/compose/foundation/layout/t4;ILjava/util/List;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;I)Lkotlin/jvm/functions/Function2;", "foundation-layout"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContextualFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextualFlowLayout.kt\nandroidx/compose/foundation/layout/ContextualFlowLayoutKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,584:1\n1047#2,6:585\n1047#2,6:591\n1047#2,6:597\n1047#2,6:603\n1047#2,6:609\n1047#2,6:615\n*S KotlinDebug\n*F\n+ 1 ContextualFlowLayout.kt\nandroidx/compose/foundation/layout/ContextualFlowLayoutKt\n*L\n81#1:585,6\n83#1:591,6\n156#1:597,6\n158#1:603,6\n385#1:609,6\n425#1:615,6\n*E\n"})
public final class o1 {
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0115  */
    @o2
    @androidx.compose.runtime.internal.k0(endOffset = 8449, key = 1986851536, startOffset = 6866)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @Deprecated(message = "ContextualFlowLayouts are no longer maintained")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(final int i10, @qd.m androidx.compose.ui.g0 g0Var, @qd.m t.n nVar, @qd.m t.e eVar, @qd.m e.b bVar, int i11, int i12, @qd.m e1 e1Var, @qd.l final Function4<? super h1, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, @qd.m androidx.compose.runtime.h0 h0Var, final int i13, final int i14) {
        int i15;
        androidx.compose.ui.g0 g0Var2;
        int i16;
        t.n nVar2;
        int i17;
        int i18;
        e.b bVarU;
        int i19;
        int i20;
        int i21;
        final t.e eVar2;
        final int i22;
        final e1 e1Var2;
        final t.n nVar3;
        final int i23;
        androidx.compose.runtime.o7 o7VarC0;
        int i24;
        t.e eVarW;
        e1 e1VarD;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1986851536);
        if ((i13 & 6) == 0) {
            i15 = (h0VarA0.T(i10) ? 4 : 2) | i13;
        } else {
            i15 = i13;
        }
        int i25 = i14 & 2;
        if (i25 != 0) {
            i15 |= 48;
        } else {
            if ((i13 & 48) == 0) {
                g0Var2 = g0Var;
                i15 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i16 = i14 & 4;
            if (i16 == 0) {
                i15 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                    nVar2 = nVar;
                    i15 |= h0VarA0.M(nVar2) ? 256 : 128;
                }
                i17 = i14 & 8;
                if (i17 != 0) {
                    i15 |= 3072;
                } else {
                    if ((i13 & 3072) == 0) {
                        i15 |= h0VarA0.M(eVar) ? 2048 : 1024;
                    }
                    i18 = i14 & 16;
                    if (i18 != 0) {
                        if ((i13 & 24576) == 0) {
                            bVarU = bVar;
                            i15 |= h0VarA0.M(bVarU) ? 16384 : 8192;
                        }
                        i19 = i14 & 32;
                        if (i19 != 0) {
                            i15 |= n.c.f61245m;
                        } else if ((i13 & n.c.f61245m) == 0) {
                            i15 |= h0VarA0.T(i11) ? 131072 : 65536;
                        }
                        i20 = i14 & 64;
                        if (i20 != 0) {
                            i15 |= 1572864;
                        } else if ((i13 & 1572864) == 0) {
                            i15 |= h0VarA0.T(i12) ? 1048576 : 524288;
                        }
                        i21 = i14 & 128;
                        if (i21 != 0) {
                            i15 |= 12582912;
                        } else if ((i13 & 12582912) == 0) {
                            i15 |= h0VarA0.M(e1Var) ? 8388608 : 4194304;
                        }
                        if ((i13 & 100663296) == 0) {
                            i15 |= h0VarA0.t0(function4) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if (h0VarA0.r((i15 & 38347923) != 38347922, i15 & 1)) {
                            if (i25 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            t.n nVarY = i16 != 0 ? t.f10416a.y() : nVar2;
                            if (i17 != 0) {
                                eVarW = t.f10416a.w();
                                i24 = i18;
                            } else {
                                i24 = i18;
                                eVarW = eVar;
                            }
                            if (i24 != 0) {
                                bVarU = androidx.compose.ui.e.f31990a.u();
                            }
                            int i26 = i19 != 0 ? Integer.MAX_VALUE : i11;
                            int i27 = i20 != 0 ? Integer.MAX_VALUE : i12;
                            if (i21 != 0) {
                                e1.f9895g.getClass();
                                e1VarD = e1.d();
                            } else {
                                e1VarD = e1Var;
                            }
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1986851536, i15, -1, "androidx.compose.foundation.layout.ContextualFlowColumn (ContextualFlowLayout.kt:154)");
                            }
                            int i28 = 29360128 & i15;
                            boolean z10 = i28 == 8388608;
                            Object objR0 = h0VarA0.r0();
                            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = e1VarD.b();
                                h0VarA0.h0(objR0);
                            }
                            t4 t4Var = (t4) objR0;
                            boolean z11 = i28 == 8388608;
                            Object objR02 = h0VarA0.r0();
                            if (!z11) {
                                Object obj = objR02;
                                if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                    ArrayList arrayList = new ArrayList();
                                    e1VarD.a(t4Var, arrayList);
                                    h0VarA0.h0(arrayList);
                                    obj = arrayList;
                                }
                                int i29 = i15 >> 6;
                                androidx.compose.ui.layout.k3.a(g0Var2, k(nVarY, eVarW, bVarU, i26, i27, t4Var, i10, (List) obj, androidx.compose.runtime.internal.a0.e(620176540, true, new Function4() { // from class: androidx.compose.foundation.layout.m1
                                    @Override // kotlin.jvm.functions.Function4
                                    public final Object H(Object obj2, Object obj3, Object obj4, Object obj5) {
                                        return o1.f(function4, ((Integer) obj2).intValue(), (u4) obj3, (androidx.compose.runtime.h0) obj4, ((Integer) obj5).intValue());
                                    }
                                }, h0VarA0, 54), h0VarA0, (i29 & 57344) | (i29 & 14) | 100663296 | (i29 & org.objectweb.asm.w.Y1) | (i29 & 896) | (i29 & 7168) | ((i15 << 18) & 3670016)), h0VarA0, (i15 >> 3) & 14, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                e1Var2 = e1VarD;
                                nVar3 = nVarY;
                                eVar2 = eVarW;
                                i22 = i26;
                                i23 = i27;
                            }
                        } else {
                            h0VarA0.E();
                            eVar2 = eVar;
                            i22 = i11;
                            e1Var2 = e1Var;
                            nVar3 = nVar2;
                            i23 = i12;
                        }
                        final androidx.compose.ui.g0 g0Var3 = g0Var2;
                        final e.b bVar2 = bVarU;
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.layout.n1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    return o1.g(i10, g0Var3, nVar3, eVar2, bVar2, i22, i23, e1Var2, function4, i13, i14, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i15 |= 24576;
                    bVarU = bVar;
                    i19 = i14 & 32;
                    if (i19 != 0) {
                    }
                    i20 = i14 & 64;
                    if (i20 != 0) {
                    }
                    i21 = i14 & 128;
                    if (i21 != 0) {
                    }
                    if ((i13 & 100663296) == 0) {
                    }
                    if (h0VarA0.r((i15 & 38347923) != 38347922, i15 & 1)) {
                    }
                    final androidx.compose.ui.g0 g0Var32 = g0Var2;
                    final e.b bVar22 = bVarU;
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i18 = i14 & 16;
                if (i18 != 0) {
                }
                bVarU = bVar;
                i19 = i14 & 32;
                if (i19 != 0) {
                }
                i20 = i14 & 64;
                if (i20 != 0) {
                }
                i21 = i14 & 128;
                if (i21 != 0) {
                }
                if ((i13 & 100663296) == 0) {
                }
                if (h0VarA0.r((i15 & 38347923) != 38347922, i15 & 1)) {
                }
                final androidx.compose.ui.g0 g0Var322 = g0Var2;
                final e.b bVar222 = bVarU;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            nVar2 = nVar;
            i17 = i14 & 8;
            if (i17 != 0) {
            }
            i18 = i14 & 16;
            if (i18 != 0) {
            }
            bVarU = bVar;
            i19 = i14 & 32;
            if (i19 != 0) {
            }
            i20 = i14 & 64;
            if (i20 != 0) {
            }
            i21 = i14 & 128;
            if (i21 != 0) {
            }
            if ((i13 & 100663296) == 0) {
            }
            if (h0VarA0.r((i15 & 38347923) != 38347922, i15 & 1)) {
            }
            final androidx.compose.ui.g0 g0Var3222 = g0Var2;
            final e.b bVar2222 = bVarU;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i16 = i14 & 4;
        if (i16 == 0) {
        }
        nVar2 = nVar;
        i17 = i14 & 8;
        if (i17 != 0) {
        }
        i18 = i14 & 16;
        if (i18 != 0) {
        }
        bVarU = bVar;
        i19 = i14 & 32;
        if (i19 != 0) {
        }
        i20 = i14 & 64;
        if (i20 != 0) {
        }
        i21 = i14 & 128;
        if (i21 != 0) {
        }
        if ((i13 & 100663296) == 0) {
        }
        if (h0VarA0.r((i15 & 38347923) != 38347922, i15 & 1)) {
        }
        final androidx.compose.ui.g0 g0Var32222 = g0Var2;
        final e.b bVar22222 = bVarU;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 8373, key = 620176540, startOffset = 8034)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit f(Function4 function4, int i10, u4 u4Var, androidx.compose.runtime.h0 h0Var, int i11) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(620176540, i11, -1, "androidx.compose.foundation.layout.ContextualFlowColumn.<anonymous> (ContextualFlowLayout.kt:173)");
        }
        function4.H(new i1(u4Var.a(), u4Var.d(), u4Var.b(), u4Var.c(), null), Integer.valueOf(i10), h0Var, Integer.valueOf((i11 << 3) & org.objectweb.asm.w.Y1));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(int i10, androidx.compose.ui.g0 g0Var, t.n nVar, t.e eVar, e.b bVar, int i11, int i12, e1 e1Var, Function4 function4, int i13, int i14, androidx.compose.runtime.h0 h0Var, int i15) {
        e(i10, g0Var, nVar, eVar, bVar, i11, i12, e1Var, function4, h0Var, androidx.compose.runtime.n6.a(i13 | 1), i14);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0115  */
    @o2
    @androidx.compose.runtime.internal.k0(endOffset = 4845, key = -294153140, startOffset = 3291)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @Deprecated(message = "ContextualFlowLayouts are no longer maintained")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(final int i10, @qd.m androidx.compose.ui.g0 g0Var, @qd.m t.e eVar, @qd.m t.n nVar, @qd.m e.c cVar, int i11, int i12, @qd.m v1 v1Var, @qd.l final Function4<? super y1, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, @qd.m androidx.compose.runtime.h0 h0Var, final int i13, final int i14) {
        int i15;
        androidx.compose.ui.g0 g0Var2;
        int i16;
        t.e eVar2;
        int i17;
        int i18;
        e.c cVarW;
        int i19;
        int i20;
        int i21;
        final t.n nVar2;
        final int i22;
        final v1 v1Var2;
        final t.e eVar3;
        final int i23;
        androidx.compose.runtime.o7 o7VarC0;
        int i24;
        t.n nVarY;
        v1 v1Var3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-294153140);
        if ((i13 & 6) == 0) {
            i15 = (h0VarA0.T(i10) ? 4 : 2) | i13;
        } else {
            i15 = i13;
        }
        int i25 = i14 & 2;
        if (i25 != 0) {
            i15 |= 48;
        } else {
            if ((i13 & 48) == 0) {
                g0Var2 = g0Var;
                i15 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i16 = i14 & 4;
            if (i16 == 0) {
                i15 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                    eVar2 = eVar;
                    i15 |= h0VarA0.M(eVar2) ? 256 : 128;
                }
                i17 = i14 & 8;
                if (i17 != 0) {
                    i15 |= 3072;
                } else {
                    if ((i13 & 3072) == 0) {
                        i15 |= h0VarA0.M(nVar) ? 2048 : 1024;
                    }
                    i18 = i14 & 16;
                    if (i18 != 0) {
                        if ((i13 & 24576) == 0) {
                            cVarW = cVar;
                            i15 |= h0VarA0.M(cVarW) ? 16384 : 8192;
                        }
                        i19 = i14 & 32;
                        if (i19 != 0) {
                            i15 |= n.c.f61245m;
                        } else if ((i13 & n.c.f61245m) == 0) {
                            i15 |= h0VarA0.T(i11) ? 131072 : 65536;
                        }
                        i20 = i14 & 64;
                        if (i20 != 0) {
                            i15 |= 1572864;
                        } else if ((i13 & 1572864) == 0) {
                            i15 |= h0VarA0.T(i12) ? 1048576 : 524288;
                        }
                        i21 = i14 & 128;
                        if (i21 != 0) {
                            i15 |= 12582912;
                        } else if ((i13 & 12582912) == 0) {
                            i15 |= h0VarA0.M(v1Var) ? 8388608 : 4194304;
                        }
                        if ((i13 & 100663296) == 0) {
                            i15 |= h0VarA0.t0(function4) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if (h0VarA0.r((i15 & 38347923) != 38347922, i15 & 1)) {
                            if (i25 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            t.e eVarW = i16 != 0 ? t.f10416a.w() : eVar2;
                            if (i17 != 0) {
                                nVarY = t.f10416a.y();
                                i24 = i18;
                            } else {
                                i24 = i18;
                                nVarY = nVar;
                            }
                            if (i24 != 0) {
                                cVarW = androidx.compose.ui.e.f31990a.w();
                            }
                            int i26 = i19 != 0 ? Integer.MAX_VALUE : i11;
                            int i27 = i20 != 0 ? Integer.MAX_VALUE : i12;
                            if (i21 != 0) {
                                v1.f10567g.getClass();
                                v1Var3 = v1.f10570j;
                            } else {
                                v1Var3 = v1Var;
                            }
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-294153140, i15, -1, "androidx.compose.foundation.layout.ContextualFlowRow (ContextualFlowLayout.kt:79)");
                            }
                            int i28 = 29360128 & i15;
                            boolean z10 = i28 == 8388608;
                            Object objR0 = h0VarA0.r0();
                            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = v1Var3.b();
                                h0VarA0.h0(objR0);
                            }
                            t4 t4Var = (t4) objR0;
                            boolean z11 = i28 == 8388608;
                            Object objR02 = h0VarA0.r0();
                            if (!z11) {
                                Object obj = objR02;
                                if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                    ArrayList arrayList = new ArrayList();
                                    v1Var3.a(t4Var, arrayList);
                                    h0VarA0.h0(arrayList);
                                    obj = arrayList;
                                }
                                int i29 = i15 >> 6;
                                androidx.compose.ui.layout.k3.a(g0Var2, l(eVarW, nVarY, cVarW, i26, i27, t4Var, i10, (List) obj, androidx.compose.runtime.internal.a0.e(-1677845586, true, new Function4() { // from class: androidx.compose.foundation.layout.k1
                                    @Override // kotlin.jvm.functions.Function4
                                    public final Object H(Object obj2, Object obj3, Object obj4, Object obj5) {
                                        return o1.i(function4, ((Integer) obj2).intValue(), (u4) obj3, (androidx.compose.runtime.h0) obj4, ((Integer) obj5).intValue());
                                    }
                                }, h0VarA0, 54), h0VarA0, (i29 & 57344) | (i29 & 14) | 100663296 | (i29 & org.objectweb.asm.w.Y1) | (i29 & 896) | (i29 & 7168) | ((i15 << 18) & 3670016)), h0VarA0, (i15 >> 3) & 14, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                v1Var2 = v1Var3;
                                eVar3 = eVarW;
                                nVar2 = nVarY;
                                i22 = i26;
                                i23 = i27;
                            }
                        } else {
                            h0VarA0.E();
                            nVar2 = nVar;
                            i22 = i11;
                            v1Var2 = v1Var;
                            eVar3 = eVar2;
                            i23 = i12;
                        }
                        final androidx.compose.ui.g0 g0Var3 = g0Var2;
                        final e.c cVar2 = cVarW;
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.layout.l1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    return o1.j(i10, g0Var3, eVar3, nVar2, cVar2, i22, i23, v1Var2, function4, i13, i14, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i15 |= 24576;
                    cVarW = cVar;
                    i19 = i14 & 32;
                    if (i19 != 0) {
                    }
                    i20 = i14 & 64;
                    if (i20 != 0) {
                    }
                    i21 = i14 & 128;
                    if (i21 != 0) {
                    }
                    if ((i13 & 100663296) == 0) {
                    }
                    if (h0VarA0.r((i15 & 38347923) != 38347922, i15 & 1)) {
                    }
                    final androidx.compose.ui.g0 g0Var32 = g0Var2;
                    final e.c cVar22 = cVarW;
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i18 = i14 & 16;
                if (i18 != 0) {
                }
                cVarW = cVar;
                i19 = i14 & 32;
                if (i19 != 0) {
                }
                i20 = i14 & 64;
                if (i20 != 0) {
                }
                i21 = i14 & 128;
                if (i21 != 0) {
                }
                if ((i13 & 100663296) == 0) {
                }
                if (h0VarA0.r((i15 & 38347923) != 38347922, i15 & 1)) {
                }
                final androidx.compose.ui.g0 g0Var322 = g0Var2;
                final e.c cVar222 = cVarW;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            eVar2 = eVar;
            i17 = i14 & 8;
            if (i17 != 0) {
            }
            i18 = i14 & 16;
            if (i18 != 0) {
            }
            cVarW = cVar;
            i19 = i14 & 32;
            if (i19 != 0) {
            }
            i20 = i14 & 64;
            if (i20 != 0) {
            }
            i21 = i14 & 128;
            if (i21 != 0) {
            }
            if ((i13 & 100663296) == 0) {
            }
            if (h0VarA0.r((i15 & 38347923) != 38347922, i15 & 1)) {
            }
            final androidx.compose.ui.g0 g0Var3222 = g0Var2;
            final e.c cVar2222 = cVarW;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i16 = i14 & 4;
        if (i16 == 0) {
        }
        eVar2 = eVar;
        i17 = i14 & 8;
        if (i17 != 0) {
        }
        i18 = i14 & 16;
        if (i18 != 0) {
        }
        cVarW = cVar;
        i19 = i14 & 32;
        if (i19 != 0) {
        }
        i20 = i14 & 64;
        if (i20 != 0) {
        }
        i21 = i14 & 128;
        if (i21 != 0) {
        }
        if ((i13 & 100663296) == 0) {
        }
        if (h0VarA0.r((i15 & 38347923) != 38347922, i15 & 1)) {
        }
        final androidx.compose.ui.g0 g0Var32222 = g0Var2;
        final e.c cVar22222 = cVarW;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 4770, key = -1677845586, startOffset = 4434)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit i(Function4 function4, int i10, u4 u4Var, androidx.compose.runtime.h0 h0Var, int i11) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1677845586, i11, -1, "androidx.compose.foundation.layout.ContextualFlowRow.<anonymous> (ContextualFlowLayout.kt:98)");
        }
        function4.H(new z1(u4Var.a(), u4Var.d(), u4Var.c(), u4Var.b(), null), Integer.valueOf(i10), h0Var, Integer.valueOf((i11 << 3) & org.objectweb.asm.w.Y1));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(int i10, androidx.compose.ui.g0 g0Var, t.e eVar, t.n nVar, e.c cVar, int i11, int i12, v1 v1Var, Function4 function4, int i13, int i14, androidx.compose.runtime.h0 h0Var, int i15) {
        h(i10, g0Var, eVar, nVar, cVar, i11, i12, v1Var, function4, h0Var, androidx.compose.runtime.n6.a(i13 | 1), i14);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0072 A[PHI: r4
      0x0072: PHI (r4v16 int) = (r4v14 int), (r4v17 int) binds: [B:36:0x0070, B:32:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010c  */
    @androidx.compose.runtime.internal.k0(endOffset = 19114, key = -676633639, startOffset = 17639)
    @qd.l
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Function2<androidx.compose.ui.layout.n3, androidx.compose.ui.unit.c, androidx.compose.ui.layout.g1> k(@qd.l t.n nVar, @qd.l t.e eVar, @qd.l e.b bVar, int i10, int i11, @qd.l t4 t4Var, int i12, @qd.l List<? extends Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>> list, @qd.l Function4<? super Integer, ? super u4, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, @qd.m androidx.compose.runtime.h0 h0Var, int i13) {
        int i14;
        boolean z10;
        boolean z11;
        boolean z12;
        Object objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-676633639, i13, -1, "androidx.compose.foundation.layout.contextualColumnMeasureHelper (ContextualFlowLayout.kt:423)");
        }
        boolean z13 = ((((i13 & 14) ^ 6) > 4 && h0Var.M(nVar)) || (i13 & 6) == 4) | ((((i13 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(eVar)) || (i13 & 48) == 32) | ((((i13 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0Var.M(bVar)) || (i13 & androidx.media3.exoplayer.i5.R0) == 256);
        if (((i13 & 7168) ^ 3072) > 2048) {
            i14 = i10;
            if (h0Var.T(i14)) {
                z10 = true;
            }
            boolean zM = z13 | z10 | ((((57344 & i13) ^ 24576) <= 16384 && h0Var.T(i11)) || (i13 & 24576) == 16384) | h0Var.M(t4Var) | ((((3670016 & i13) ^ 1572864) <= 1048576 && h0Var.T(i12)) || (i13 & 1572864) == 1048576);
            if (((234881024 & i13) ^ 100663296) > 67108864 || !h0Var.M(function4)) {
                z11 = (i13 & 100663296) == 67108864;
            }
            z12 = zM | z11;
            objR0 = h0Var.r0();
            if (!z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                float fA = nVar.a();
                a2.f9734a.getClass();
                objR0 = new y4(new d5(false, eVar, nVar, fA, new a2.c(bVar), eVar.a(), i12, i11, i14, t4Var, list, function4, null));
                h0Var.h0(objR0);
            }
            Function2<androidx.compose.ui.layout.n3, androidx.compose.ui.unit.c, androidx.compose.ui.layout.g1> function2 = (Function2) objR0;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            return function2;
        }
        i14 = i10;
        if ((i13 & 3072) != 2048) {
            z10 = false;
        }
        boolean zM2 = z13 | z10 | ((((57344 & i13) ^ 24576) <= 16384 && h0Var.T(i11)) || (i13 & 24576) == 16384) | h0Var.M(t4Var) | ((((3670016 & i13) ^ 1572864) <= 1048576 && h0Var.T(i12)) || (i13 & 1572864) == 1048576);
        if (((234881024 & i13) ^ 100663296) > 67108864) {
        }
        if ((i13 & 100663296) == 67108864) {
        }
        z12 = zM2 | z11;
        objR0 = h0Var.r0();
        if (!z12) {
            float fA2 = nVar.a();
            a2.f9734a.getClass();
            objR0 = new y4(new d5(false, eVar, nVar, fA2, new a2.c(bVar), eVar.a(), i12, i11, i14, t4Var, list, function4, null));
            h0Var.h0(objR0);
        }
        Function2<androidx.compose.ui.layout.n3, androidx.compose.ui.unit.c, androidx.compose.ui.layout.g1> function22 = (Function2) objR0;
        if (androidx.compose.runtime.j0.G()) {
        }
        return function22;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0072 A[PHI: r4
      0x0072: PHI (r4v16 int) = (r4v14 int), (r4v17 int) binds: [B:36:0x0070, B:32:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010c  */
    @androidx.compose.runtime.internal.k0(endOffset = 17616, key = 962906403, startOffset = 16151)
    @qd.l
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Function2<androidx.compose.ui.layout.n3, androidx.compose.ui.unit.c, androidx.compose.ui.layout.g1> l(@qd.l t.e eVar, @qd.l t.n nVar, @qd.l e.c cVar, int i10, int i11, @qd.l t4 t4Var, int i12, @qd.l List<? extends Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>> list, @qd.l Function4<? super Integer, ? super u4, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, @qd.m androidx.compose.runtime.h0 h0Var, int i13) {
        int i14;
        boolean z10;
        boolean z11;
        boolean z12;
        Object objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(962906403, i13, -1, "androidx.compose.foundation.layout.contextualRowMeasurementHelper (ContextualFlowLayout.kt:383)");
        }
        boolean z13 = ((((i13 & 14) ^ 6) > 4 && h0Var.M(eVar)) || (i13 & 6) == 4) | ((((i13 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(nVar)) || (i13 & 48) == 32) | ((((i13 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0Var.M(cVar)) || (i13 & androidx.media3.exoplayer.i5.R0) == 256);
        if (((i13 & 7168) ^ 3072) > 2048) {
            i14 = i10;
            if (h0Var.T(i14)) {
                z10 = true;
            }
            boolean zM = z13 | z10 | ((((57344 & i13) ^ 24576) <= 16384 && h0Var.T(i11)) || (i13 & 24576) == 16384) | h0Var.M(t4Var) | ((((3670016 & i13) ^ 1572864) <= 1048576 && h0Var.T(i12)) || (i13 & 1572864) == 1048576);
            if (((234881024 & i13) ^ 100663296) > 67108864 || !h0Var.M(function4)) {
                z11 = (i13 & 100663296) == 67108864;
            }
            z12 = zM | z11;
            objR0 = h0Var.r0();
            if (!z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                float fA = eVar.a();
                a2.f9734a.getClass();
                objR0 = new y4(new d5(true, eVar, nVar, fA, new a2.d(cVar), nVar.a(), i12, i11, i14, t4Var, list, function4, null));
                h0Var.h0(objR0);
            }
            Function2<androidx.compose.ui.layout.n3, androidx.compose.ui.unit.c, androidx.compose.ui.layout.g1> function2 = (Function2) objR0;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            return function2;
        }
        i14 = i10;
        if ((i13 & 3072) != 2048) {
            z10 = false;
        }
        boolean zM2 = z13 | z10 | ((((57344 & i13) ^ 24576) <= 16384 && h0Var.T(i11)) || (i13 & 24576) == 16384) | h0Var.M(t4Var) | ((((3670016 & i13) ^ 1572864) <= 1048576 && h0Var.T(i12)) || (i13 & 1572864) == 1048576);
        if (((234881024 & i13) ^ 100663296) > 67108864) {
        }
        if ((i13 & 100663296) == 67108864) {
        }
        z12 = zM2 | z11;
        objR0 = h0Var.r0();
        if (!z12) {
            float fA2 = eVar.a();
            a2.f9734a.getClass();
            objR0 = new y4(new d5(true, eVar, nVar, fA2, new a2.d(cVar), nVar.a(), i12, i11, i14, t4Var, list, function4, null));
            h0Var.h0(objR0);
        }
        Function2<androidx.compose.ui.layout.n3, androidx.compose.ui.unit.c, androidx.compose.ui.layout.g1> function22 = (Function2) objR0;
        if (androidx.compose.runtime.j0.G()) {
        }
        return function22;
    }
}