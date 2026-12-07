package androidx.compose.ui.node;

import androidx.compose.ui.g0;
import androidx.compose.ui.node.r2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TraversableNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0006*\u00020\u0003*\u00028\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\r\u001a\u00020\f*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u000f\u001a\u00020\f\"\b\b\u0000\u0010\u0006*\u00020\u0003*\u00028\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000f\u0010\u0010\u001a/\u0010\u0011\u001a\u00020\f*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0011\u0010\u000e\u001a/\u0010\u0012\u001a\u00020\f\"\b\b\u0000\u0010\u0006*\u00020\u0003*\u00028\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0012\u0010\u0010\u001a/\u0010\u0014\u001a\u00020\f*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00130\t¢\u0006\u0004\b\u0014\u0010\u000e\u001a/\u0010\u0015\u001a\u00020\f\"\b\b\u0000\u0010\u0006*\u00020\u0003*\u00028\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00130\t¢\u0006\u0004\b\u0015\u0010\u0010¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/node/j;", "", "key", "Landroidx/compose/ui/node/r2;", "a", "(Landroidx/compose/ui/node/j;Ljava/lang/Object;)Landroidx/compose/ui/node/r2;", "T", "b", "(Landroidx/compose/ui/node/r2;)Landroidx/compose/ui/node/r2;", "Lkotlin/Function1;", "", "block", "", "c", "(Landroidx/compose/ui/node/j;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "d", "(Landroidx/compose/ui/node/r2;Lkotlin/jvm/functions/Function1;)V", "e", "f", "Landroidx/compose/ui/node/r2$a$a;", "g", "h", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTraversableNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TraversableNode.kt\nandroidx/compose/ui/node/TraversableNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,222:1\n147#2:223\n147#2:299\n147#2:375\n147#2:451\n147#2:527\n147#2:610\n147#2:693\n147#2:777\n269#3,6:224\n101#3:230\n102#3,8:235\n586#3,12:243\n602#3,2:256\n604#3,8:261\n612#3,9:272\n621#3,8:284\n111#3,7:292\n269#3,6:300\n101#3:306\n102#3,8:311\n586#3,12:319\n602#3,2:332\n604#3,8:337\n612#3,9:348\n621#3,8:360\n111#3,7:368\n269#3,6:376\n101#3:382\n102#3,8:387\n586#3,12:395\n602#3,2:408\n604#3,8:413\n612#3,9:424\n621#3,8:436\n111#3,7:444\n269#3,6:452\n101#3:458\n102#3,8:463\n586#3,12:471\n602#3,2:484\n604#3,8:489\n612#3,9:500\n621#3,8:512\n111#3,7:520\n321#3,5:528\n159#3:533\n160#3:538\n161#3,3:542\n164#3:546\n165#3,9:548\n573#3:557\n586#3,12:558\n602#3,2:571\n604#3,17:576\n621#3,8:596\n174#3,6:604\n321#3,5:611\n159#3:616\n160#3:621\n161#3,3:625\n164#3:629\n165#3,9:631\n573#3:640\n586#3,12:641\n602#3,2:654\n604#3,17:659\n621#3,8:679\n174#3,6:687\n336#3,6:694\n190#3:700\n191#3:705\n192#3,3:709\n195#3,6:713\n342#3:719\n573#3:720\n586#3,12:721\n602#3,2:734\n604#3,17:739\n621#3,8:759\n343#3:767\n201#3,8:768\n344#3:776\n336#3,6:778\n190#3:784\n191#3:789\n192#3,3:793\n195#3,6:797\n342#3:803\n573#3:804\n586#3,12:805\n602#3,2:818\n604#3,17:823\n621#3,8:843\n343#3:851\n201#3,8:852\n344#3:860\n57#4,4:231\n57#4,4:307\n57#4,4:383\n57#4,4:459\n57#4,4:534\n57#4,4:617\n57#4,4:701\n57#4,4:785\n247#5:255\n247#5:331\n247#5:407\n247#5:483\n247#5:570\n247#5:653\n247#5:733\n247#5:817\n240#6,3:258\n243#6,3:281\n240#6,3:334\n243#6,3:357\n240#6,3:410\n243#6,3:433\n240#6,3:486\n243#6,3:509\n240#6,3:573\n243#6,3:593\n240#6,3:656\n243#6,3:676\n240#6,3:736\n243#6,3:756\n240#6,3:820\n243#6,3:840\n1107#7:269\n1085#7,2:270\n1107#7:345\n1085#7,2:346\n1107#7:421\n1085#7,2:422\n1107#7:497\n1085#7,2:498\n1107#7:539\n1085#7,2:540\n1107#7:622\n1085#7,2:623\n1107#7:706\n1085#7,2:707\n1107#7:790\n1085#7,2:791\n519#8:545\n44#8:547\n519#8:628\n44#8:630\n519#8:712\n519#8:796\n*S KotlinDebug\n*F\n+ 1 TraversableNode.kt\nandroidx/compose/ui/node/TraversableNodeKt\n*L\n57#1:223\n68#1:299\n87#1:375\n107#1:451\n130#1:527\n152#1:610\n179#1:693\n207#1:777\n57#1:224,6\n57#1:230\n57#1:235,8\n57#1:243,12\n57#1:256,2\n57#1:261,8\n57#1:272,9\n57#1:284,8\n57#1:292,7\n68#1:300,6\n68#1:306\n68#1:311,8\n68#1:319,12\n68#1:332,2\n68#1:337,8\n68#1:348,9\n68#1:360,8\n68#1:368,7\n87#1:376,6\n87#1:382\n87#1:387,8\n87#1:395,12\n87#1:408,2\n87#1:413,8\n87#1:424,9\n87#1:436,8\n87#1:444,7\n107#1:452,6\n107#1:458\n107#1:463,8\n107#1:471,12\n107#1:484,2\n107#1:489,8\n107#1:500,9\n107#1:512,8\n107#1:520,7\n130#1:528,5\n130#1:533\n130#1:538\n130#1:542,3\n130#1:546\n130#1:548,9\n130#1:557\n130#1:558,12\n130#1:571,2\n130#1:576,17\n130#1:596,8\n130#1:604,6\n152#1:611,5\n152#1:616\n152#1:621\n152#1:625,3\n152#1:629\n152#1:631,9\n152#1:640\n152#1:641,12\n152#1:654,2\n152#1:659,17\n152#1:679,8\n152#1:687,6\n179#1:694,6\n179#1:700\n179#1:705\n179#1:709,3\n179#1:713,6\n179#1:719\n179#1:720\n179#1:721,12\n179#1:734,2\n179#1:739,17\n179#1:759,8\n179#1:767\n179#1:768,8\n179#1:776\n207#1:778,6\n207#1:784\n207#1:789\n207#1:793,3\n207#1:797,6\n207#1:803\n207#1:804\n207#1:805,12\n207#1:818,2\n207#1:823,17\n207#1:843,8\n207#1:851\n207#1:852,8\n207#1:860\n57#1:231,4\n68#1:307,4\n87#1:383,4\n107#1:459,4\n130#1:534,4\n152#1:617,4\n179#1:701,4\n207#1:785,4\n57#1:255\n68#1:331\n87#1:407\n107#1:483\n130#1:570\n152#1:653\n179#1:733\n207#1:817\n57#1:258,3\n57#1:281,3\n68#1:334,3\n68#1:357,3\n87#1:410,3\n87#1:433,3\n107#1:486,3\n107#1:509,3\n130#1:573,3\n130#1:593,3\n152#1:656,3\n152#1:676,3\n179#1:736,3\n179#1:756,3\n207#1:820,3\n207#1:840,3\n57#1:269\n57#1:270,2\n68#1:345\n68#1:346,2\n87#1:421\n87#1:422,2\n107#1:497\n107#1:498,2\n130#1:539\n130#1:540,2\n152#1:622\n152#1:623,2\n179#1:706\n179#1:707,2\n207#1:790\n207#1:791,2\n130#1:545\n130#1:547\n152#1:628\n152#1:630\n179#1:712\n207#1:796\n*E\n"})
public final class s2 {
    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final r2 a(@qd.l j jVar, @qd.m Object obj) {
        k1 k1VarD0;
        boolean z10 = androidx.compose.ui.l.f34032i;
        if (!jVar.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarHb = jVar.z().Hb();
        l0 l0VarZ = k.z(jVar);
        while (l0VarZ != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & 262144) != 0) {
                while (dVarHb != null) {
                    if ((dVarHb.Eb() & 262144) != 0) {
                        g0.d dVarS = dVarHb;
                        androidx.compose.runtime.collection.d dVar = null;
                        while (dVarS != null) {
                            if (dVarS instanceof r2) {
                                r2 r2Var = (r2) dVarS;
                                if (Intrinsics.g(obj, r2Var.v6())) {
                                    return r2Var;
                                }
                                if (z10) {
                                    if ((dVarS.Eb() & 262144) != 0 && (dVarS instanceof m)) {
                                        int i10 = 0;
                                        for (g0.d dVarJc = ((m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                            if ((dVarJc.Eb() & 262144) != 0) {
                                                i10++;
                                                if (i10 == 1) {
                                                    dVarS = dVarJc;
                                                } else {
                                                    if (dVar == null) {
                                                        dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                    }
                                                    if (dVarS != null) {
                                                        dVar.add(dVarS);
                                                        dVarS = null;
                                                    }
                                                    dVar.add(dVarJc);
                                                }
                                            }
                                        }
                                        if (i10 == 1) {
                                        }
                                    }
                                }
                                dVarS = k.s(dVar);
                            }
                        }
                    }
                    dVarHb = dVarHb.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarHb = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T extends r2> T b(@qd.l T t10) {
        k1 k1VarD0;
        boolean z10 = androidx.compose.ui.l.f34032i;
        if (!t10.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarHb = t10.z().Hb();
        l0 l0VarZ = k.z(t10);
        while (l0VarZ != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & 262144) != 0) {
                while (dVarHb != null) {
                    if ((dVarHb.Eb() & 262144) != 0) {
                        g0.d dVarS = dVarHb;
                        androidx.compose.runtime.collection.d dVar = null;
                        while (dVarS != null) {
                            if (dVarS instanceof r2) {
                                T t11 = (T) dVarS;
                                if (Intrinsics.g(t10.v6(), t11.v6()) && androidx.compose.ui.d.a(t10, t11)) {
                                    return t11;
                                }
                                if (z10) {
                                    if ((dVarS.Eb() & 262144) != 0 && (dVarS instanceof m)) {
                                        int i10 = 0;
                                        for (g0.d dVarJc = ((m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                            if ((dVarJc.Eb() & 262144) != 0) {
                                                i10++;
                                                if (i10 == 1) {
                                                    dVarS = dVarJc;
                                                } else {
                                                    if (dVar == null) {
                                                        dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                    }
                                                    if (dVarS != null) {
                                                        dVar.add(dVarS);
                                                        dVarS = null;
                                                    }
                                                    dVar.add(dVarJc);
                                                }
                                            }
                                        }
                                        if (i10 == 1) {
                                        }
                                    }
                                }
                                dVarS = k.s(dVar);
                            }
                        }
                    }
                    dVarHb = dVarHb.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarHb = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
        return null;
    }

    public static final void c(@qd.l j jVar, @qd.m Object obj, @qd.l Function1<? super r2, Boolean> function1) {
        k1 k1VarD0;
        boolean z10;
        if (!jVar.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarHb = jVar.z().Hb();
        l0 l0VarZ = k.z(jVar);
        while (l0VarZ != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & 262144) != 0) {
                while (dVarHb != null) {
                    if ((dVarHb.Eb() & 262144) != 0) {
                        g0.d dVarS = dVarHb;
                        androidx.compose.runtime.collection.d dVar = null;
                        while (dVarS != null) {
                            if (dVarS instanceof r2) {
                                r2 r2Var = (r2) dVarS;
                                if (!(Intrinsics.g(obj, r2Var.v6()) ? function1.invoke(r2Var).booleanValue() : true)) {
                                    return;
                                } else {
                                    z10 = false;
                                }
                            } else {
                                z10 = true;
                            }
                            if (z10) {
                                if (((dVarS.Eb() & 262144) != 0) && (dVarS instanceof m)) {
                                    int i10 = 0;
                                    for (g0.d dVarJc = ((m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                        if ((dVarJc.Eb() & 262144) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                dVarS = dVarJc;
                                            } else {
                                                if (dVar == null) {
                                                    dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                }
                                                if (dVarS != null) {
                                                    dVar.add(dVarS);
                                                    dVarS = null;
                                                }
                                                dVar.add(dVarJc);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                            }
                            dVarS = k.s(dVar);
                        }
                    }
                    dVarHb = dVarHb.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarHb = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
    }

    public static final <T extends r2> void d(@qd.l T t10, @qd.l Function1<? super T, Boolean> function1) {
        k1 k1VarD0;
        boolean z10;
        if (!t10.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarHb = t10.z().Hb();
        l0 l0VarZ = k.z(t10);
        while (l0VarZ != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & 262144) != 0) {
                while (dVarHb != null) {
                    if ((dVarHb.Eb() & 262144) != 0) {
                        g0.d dVarS = dVarHb;
                        androidx.compose.runtime.collection.d dVar = null;
                        while (dVarS != null) {
                            if (dVarS instanceof r2) {
                                r2 r2Var = (r2) dVarS;
                                if (!((Intrinsics.g(t10.v6(), r2Var.v6()) && androidx.compose.ui.d.a(t10, r2Var)) ? function1.invoke(r2Var).booleanValue() : true)) {
                                    return;
                                } else {
                                    z10 = false;
                                }
                            } else {
                                z10 = true;
                            }
                            if (z10) {
                                if (((dVarS.Eb() & 262144) != 0) && (dVarS instanceof m)) {
                                    int i10 = 0;
                                    for (g0.d dVarJc = ((m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                        if ((dVarJc.Eb() & 262144) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                dVarS = dVarJc;
                                            } else {
                                                if (dVar == null) {
                                                    dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                }
                                                if (dVarS != null) {
                                                    dVar.add(dVarS);
                                                    dVarS = null;
                                                }
                                                dVar.add(dVarJc);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                            }
                            dVarS = k.s(dVar);
                        }
                    }
                    dVarHb = dVarHb.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarHb = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x002e, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(@qd.l j jVar, @qd.m Object obj, @qd.l Function1<? super r2, Boolean> function1) {
        boolean z10;
        if (!jVar.z().Lb()) {
            u0.a.i("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = jVar.z().zb();
        if (dVarZb == null) {
            k.c(dVar, jVar.z(), false);
        } else {
            dVar.add(dVarZb);
        }
        while (dVar.J() != 0) {
            g0.d dVarS = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar, 1);
            if ((dVarS.yb() & 262144) == 0) {
                k.c(dVar, dVarS, false);
            } else {
                while (true) {
                    if (dVarS == null) {
                        break;
                    }
                    if ((dVarS.Eb() & 262144) != 0) {
                        androidx.compose.runtime.collection.d dVar2 = null;
                        while (dVarS != null) {
                            if (dVarS instanceof r2) {
                                r2 r2Var = (r2) dVarS;
                                if (!(Intrinsics.g(obj, r2Var.v6()) ? function1.invoke(r2Var).booleanValue() : true)) {
                                    return;
                                } else {
                                    z10 = false;
                                }
                            } else {
                                z10 = true;
                            }
                            if (z10) {
                                if (((dVarS.Eb() & 262144) != 0) && (dVarS instanceof m)) {
                                    int i10 = 0;
                                    for (g0.d dVarJc = ((m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                        if ((dVarJc.Eb() & 262144) != 0) {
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
                            }
                            dVarS = k.s(dVar2);
                        }
                    } else {
                        dVarS = dVarS.zb();
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x002e, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T extends r2> void f(@qd.l T t10, @qd.l Function1<? super T, Boolean> function1) {
        boolean z10;
        if (!t10.z().Lb()) {
            u0.a.i("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = t10.z().zb();
        if (dVarZb == null) {
            k.c(dVar, t10.z(), false);
        } else {
            dVar.add(dVarZb);
        }
        while (dVar.J() != 0) {
            g0.d dVarS = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar, 1);
            if ((dVarS.yb() & 262144) == 0) {
                k.c(dVar, dVarS, false);
            } else {
                while (true) {
                    if (dVarS == null) {
                        break;
                    }
                    if ((dVarS.Eb() & 262144) != 0) {
                        androidx.compose.runtime.collection.d dVar2 = null;
                        while (dVarS != null) {
                            if (dVarS instanceof r2) {
                                r2 r2Var = (r2) dVarS;
                                if (!((Intrinsics.g(t10.v6(), r2Var.v6()) && androidx.compose.ui.d.a(t10, r2Var)) ? function1.invoke(r2Var).booleanValue() : true)) {
                                    return;
                                } else {
                                    z10 = false;
                                }
                            } else {
                                z10 = true;
                            }
                            if (z10) {
                                if (((dVarS.Eb() & 262144) != 0) && (dVarS instanceof m)) {
                                    int i10 = 0;
                                    for (g0.d dVarJc = ((m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                        if ((dVarJc.Eb() & 262144) != 0) {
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
                            }
                            dVarS = k.s(dVar2);
                        }
                    } else {
                        dVarS = dVarS.zb();
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    public static final void g(@qd.l j jVar, @qd.m Object obj, @qd.l Function1<? super r2, ? extends r2.a.EnumC0258a> function1) {
        if (!jVar.z().Lb()) {
            u0.a.i("visitSubtreeIf called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = jVar.z().zb();
        if (dVarZb == null) {
            k.c(dVar, jVar.z(), false);
        } else {
            dVar.add(dVarZb);
        }
        while (dVar.J() != 0) {
            g0.d dVar2 = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar, 1);
            if ((dVar2.yb() & 262144) != 0) {
                for (g0.d dVarZb2 = dVar2; dVarZb2 != null && dVarZb2.Lb(); dVarZb2 = dVarZb2.zb()) {
                    if ((dVarZb2.Eb() & 262144) != 0) {
                        g0.d dVarS = dVarZb2;
                        androidx.compose.runtime.collection.d dVar3 = null;
                        while (dVarS != 0) {
                            if (dVarS instanceof r2) {
                                r2 r2Var = (r2) dVarS;
                                r2.a.EnumC0258a enumC0258aInvoke = Intrinsics.g(obj, r2Var.v6()) ? function1.invoke(r2Var) : r2.a.EnumC0258a.ContinueTraversal;
                                if (enumC0258aInvoke == r2.a.EnumC0258a.CancelTraversal) {
                                    return;
                                }
                                if (enumC0258aInvoke == r2.a.EnumC0258a.SkipSubtreeAndContinueTraversal) {
                                    break;
                                }
                            } else if ((dVarS.Eb() & 262144) != 0 && (dVarS instanceof m)) {
                                g0.d dVarJc = ((m) dVarS).jc();
                                int i10 = 0;
                                dVarS = dVarS;
                                while (dVarJc != null) {
                                    if ((dVarJc.Eb() & 262144) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            dVarS = dVarJc;
                                        } else {
                                            if (dVar3 == null) {
                                                dVar3 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                            }
                                            if (dVarS != 0) {
                                                dVar3.add(dVarS);
                                                dVarS = 0;
                                            }
                                            dVar3.add(dVarJc);
                                        }
                                    }
                                    dVarJc = dVarJc.zb();
                                    dVarS = dVarS;
                                }
                                if (i10 == 1) {
                                }
                            }
                            dVarS = k.s(dVar3);
                        }
                    }
                }
            }
            k.c(dVar, dVar2, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10 */
    public static final <T extends r2> void h(@qd.l T t10, @qd.l Function1<? super T, ? extends r2.a.EnumC0258a> function1) {
        if (!t10.z().Lb()) {
            u0.a.i("visitSubtreeIf called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = t10.z().zb();
        if (dVarZb == null) {
            k.c(dVar, t10.z(), false);
        } else {
            dVar.add(dVarZb);
        }
        while (dVar.J() != 0) {
            g0.d dVar2 = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar, 1);
            if ((dVar2.yb() & 262144) != 0) {
                for (g0.d dVarZb2 = dVar2; dVarZb2 != null && dVarZb2.Lb(); dVarZb2 = dVarZb2.zb()) {
                    if ((dVarZb2.Eb() & 262144) != 0) {
                        g0.d dVarS = dVarZb2;
                        androidx.compose.runtime.collection.d dVar3 = null;
                        while (dVarS != 0) {
                            if (dVarS instanceof r2) {
                                r2 r2Var = (r2) dVarS;
                                r2.a.EnumC0258a enumC0258aInvoke = (Intrinsics.g(t10.v6(), r2Var.v6()) && androidx.compose.ui.d.a(t10, r2Var)) ? function1.invoke(r2Var) : r2.a.EnumC0258a.ContinueTraversal;
                                if (enumC0258aInvoke == r2.a.EnumC0258a.CancelTraversal) {
                                    return;
                                }
                                if (enumC0258aInvoke == r2.a.EnumC0258a.SkipSubtreeAndContinueTraversal) {
                                    break;
                                }
                            } else if ((dVarS.Eb() & 262144) != 0 && (dVarS instanceof m)) {
                                g0.d dVarJc = ((m) dVarS).jc();
                                int i10 = 0;
                                dVarS = dVarS;
                                while (dVarJc != null) {
                                    if ((dVarJc.Eb() & 262144) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            dVarS = dVarJc;
                                        } else {
                                            if (dVar3 == null) {
                                                dVar3 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                            }
                                            if (dVarS != 0) {
                                                dVar3.add(dVarS);
                                                dVarS = 0;
                                            }
                                            dVar3.add(dVarJc);
                                        }
                                    }
                                    dVarJc = dVarJc.zb();
                                    dVarS = dVarS;
                                }
                                if (i10 == 1) {
                                }
                            }
                            dVarS = k.s(dVar3);
                        }
                    }
                }
            }
            k.c(dVar, dVar2, false);
        }
    }
}