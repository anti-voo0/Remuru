package androidx.compose.ui.focus;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.r2;
import androidx.compose.ui.layout.s2;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FocusRestorer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\u000b\u001a\u00020\b*\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\u000f\u001a\u00020\b*\u00020\b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/focus/z0;", "", "f", "(Landroidx/compose/ui/focus/z0;)Z", "e", "Landroidx/compose/ui/layout/r2$a;", "d", "(Landroidx/compose/ui/focus/z0;)Landroidx/compose/ui/layout/r2$a;", "Landroidx/compose/ui/g0;", "Landroidx/compose/ui/focus/k0;", "fallback", "a", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/focus/k0;)Landroidx/compose/ui/g0;", "Lkotlin/Function0;", "onRestoreFailed", "b", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "", "Ljava/lang/String;", "PrevFocusedChild", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFocusRestorer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusRestorer.kt\nandroidx/compose/ui/focus/FocusRestorerKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 6 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 7 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 8 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n119#2:164\n119#2:248\n321#3,5:165\n159#3:170\n160#3:175\n161#3,3:179\n164#3:183\n165#3,9:185\n573#3:194\n586#3,12:195\n602#3,2:208\n604#3,17:213\n621#3,8:233\n174#3,6:241\n321#3,5:249\n159#3:254\n160#3:259\n161#3,3:263\n164#3:267\n165#3,9:269\n573#3:278\n586#3,12:279\n602#3,2:292\n604#3,17:297\n621#3,8:317\n174#3,6:325\n57#4,4:171\n57#4,4:255\n1107#5:176\n1085#5,2:177\n1107#5:260\n1085#5,2:261\n519#6:182\n44#6:184\n519#6:266\n44#6:268\n247#7:207\n247#7:291\n240#8,3:210\n243#8,3:230\n240#8,3:294\n243#8,3:314\n1#9:247\n*S KotlinDebug\n*F\n+ 1 FocusRestorer.kt\nandroidx/compose/ui/focus/FocusRestorerKt\n*L\n39#1:164\n66#1:248\n39#1:165,5\n39#1:170\n39#1:175\n39#1:179,3\n39#1:183\n39#1:185,9\n39#1:194\n39#1:195,12\n39#1:208,2\n39#1:213,17\n39#1:233,8\n39#1:241,6\n66#1:249,5\n66#1:254\n66#1:259\n66#1:263,3\n66#1:267\n66#1:269,9\n66#1:278\n66#1:279,12\n66#1:292,2\n66#1:297,17\n66#1:317,8\n66#1:325,6\n39#1:171,4\n66#1:255,4\n39#1:176\n39#1:177,2\n66#1:260\n66#1:261,2\n39#1:182\n39#1:184\n66#1:266\n66#1:268\n39#1:207\n66#1:291\n39#1:210,3\n39#1:230,3\n66#1:294,3\n66#1:314,3\n*E\n"})
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f32119a = "pfc";

    /* JADX INFO: compiled from: FocusRestorer.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a extends Lambda implements Function0<Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f32120b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i10) {
            super(0);
            this.f32120b = i10;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(this.f32120b);
        }
    }

    @qd.l
    public static final androidx.compose.ui.g0 a(@qd.l androidx.compose.ui.g0 g0Var, @qd.l k0 k0Var) {
        return g0Var.w3(new s0(k0Var));
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use focusRestorer(FocusRequester) instead", replaceWith = @ReplaceWith(expression = "this.focusRestorer(onRestoreFailed())", imports = {}))
    @qd.l
    @androidx.compose.ui.q
    public static final androidx.compose.ui.g0 b(@qd.l androidx.compose.ui.g0 g0Var, @qd.m Function0<k0> function0) {
        k0 k0VarInvoke;
        if (function0 == null || (k0VarInvoke = function0.invoke()) == null) {
            k0.f32096b.getClass();
            k0VarInvoke = k0.f32098d;
        }
        return a(g0Var, k0VarInvoke);
    }

    public static androidx.compose.ui.g0 c(androidx.compose.ui.g0 g0Var, k0 k0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            k0.f32096b.getClass();
            k0Var = k0.f32098d;
        }
        return a(g0Var, k0Var);
    }

    @qd.m
    public static final r2.a d(@qd.l z0 z0Var) {
        r2 r2Var;
        z0 z0VarB = c1.b(z0Var);
        if (z0VarB == null || (r2Var = (r2) androidx.compose.ui.node.i.a(z0VarB, s2.a())) == null) {
            return null;
        }
        return r2Var.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0069, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean e(@qd.l z0 z0Var) {
        androidx.compose.runtime.saveable.w wVar;
        if (z0Var.vc() == null && (wVar = (androidx.compose.runtime.saveable.w) androidx.compose.ui.node.i.a(z0Var, androidx.compose.runtime.saveable.z.g())) != null) {
            Object objF = wVar.f("pfc" + androidx.compose.ui.node.k.z(z0Var).h());
            if (objF != null) {
                z0Var.yc((Integer) objF);
            }
        }
        if (z0Var.vc() != null) {
            if (!z0Var.z().Lb()) {
                u0.a.i("visitChildren called on an unattached node");
            }
            androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
            g0.d dVarZb = z0Var.z().zb();
            if (dVarZb == null) {
                androidx.compose.ui.node.k.c(dVar, z0Var.z(), false);
            } else {
                dVar.add(dVarZb);
            }
            while (true) {
                if (dVar.J() == 0) {
                    break;
                }
                g0.d dVarS = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar, 1);
                if ((dVarS.yb() & 1024) == 0) {
                    androidx.compose.ui.node.k.c(dVar, dVarS, false);
                } else {
                    while (true) {
                        if (dVarS == null) {
                            break;
                        }
                        if ((dVarS.Eb() & 1024) != 0) {
                            androidx.compose.runtime.collection.d dVar2 = null;
                            while (dVarS != null) {
                                if (dVarS instanceof z0) {
                                    z0 z0Var2 = (z0) dVarS;
                                    if (androidx.compose.ui.l.f34028e) {
                                        if (z0Var2.Lb()) {
                                            int iH = androidx.compose.ui.node.k.z(z0Var2).h();
                                            Integer numVc = z0Var.vc();
                                            if (numVc != null && iH == numVc.intValue()) {
                                                return x0.c2(z0Var2, 0, 1, null);
                                            }
                                        }
                                    } else if (z0Var2.Lb()) {
                                        int iH2 = androidx.compose.ui.node.k.z(z0Var2).h();
                                        Integer numVc2 = z0Var.vc();
                                        if (numVc2 != null && iH2 == numVc2.intValue()) {
                                            if (e(z0Var2) || (((e0) z0Var2.qc()).Z() && x0.c2(z0Var2, 0, 1, null))) {
                                                return true;
                                            }
                                        }
                                    }
                                } else if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                    int i10 = 0;
                                    for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                        if ((dVarJc.Eb() & 1024) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                dVarS = dVarJc;
                                            } else {
                                                if (dVar2 == null) {
                                                    dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                }
                                                if (dVarS != null) {
                                                    dVar2.add(dVarS);
                                                    dVarS = null;
                                                }
                                                dVar2.add(dVarJc);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                dVarS = androidx.compose.ui.node.k.s(dVar2);
                            }
                        } else {
                            dVarS = dVarS.zb();
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x003a, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean f(@qd.l z0 z0Var) {
        if (z0Var.K6().c()) {
            if (!z0Var.z().Lb()) {
                u0.a.i("visitChildren called on an unattached node");
            }
            androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
            g0.d dVarZb = z0Var.z().zb();
            if (dVarZb == null) {
                androidx.compose.ui.node.k.c(dVar, z0Var.z(), false);
            } else {
                dVar.add(dVarZb);
            }
            while (dVar.J() != 0) {
                g0.d dVarS = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar, 1);
                if ((dVarS.yb() & 1024) == 0) {
                    androidx.compose.ui.node.k.c(dVar, dVarS, false);
                } else {
                    while (true) {
                        if (dVarS == null) {
                            break;
                        }
                        if ((dVarS.Eb() & 1024) != 0) {
                            androidx.compose.runtime.collection.d dVar2 = null;
                            while (dVarS != null) {
                                if (dVarS instanceof z0) {
                                    z0 z0Var2 = (z0) dVarS;
                                    if (z0Var2.K6().c()) {
                                        int iH = androidx.compose.ui.node.k.z(z0Var2).h();
                                        z0Var.yc(Integer.valueOf(iH));
                                        androidx.compose.runtime.saveable.w wVar = (androidx.compose.runtime.saveable.w) androidx.compose.ui.node.i.a(z0Var, androidx.compose.runtime.saveable.z.g());
                                        if (wVar != null) {
                                            wVar.b("pfc" + androidx.compose.ui.node.k.z(z0Var).h(), new a(iH));
                                        }
                                        return true;
                                    }
                                } else if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                    int i10 = 0;
                                    for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                        if ((dVarJc.Eb() & 1024) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                dVarS = dVarJc;
                                            } else {
                                                if (dVar2 == null) {
                                                    dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                }
                                                if (dVarS != null) {
                                                    dVar2.add(dVarS);
                                                    dVarS = null;
                                                }
                                                dVar2.add(dVarJc);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                dVarS = androidx.compose.ui.node.k.s(dVar2);
                            }
                        } else {
                            dVarS = dVarS.zb();
                        }
                    }
                }
            }
        }
        return false;
    }
}