package androidx.compose.ui.focus;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.r2;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FocusRequesterModifierNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0015\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/focus/p0;", "", "d", "(Landroidx/compose/ui/focus/p0;)Z", "a", "b", "f", "e", "Landroidx/compose/ui/layout/r2$a;", "c", "(Landroidx/compose/ui/focus/p0;)Landroidx/compose/ui/layout/r2$a;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFocusRequesterModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusRequesterModifierNode.kt\nandroidx/compose/ui/focus/FocusRequesterModifierNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 5 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 6 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,128:1\n119#2:129\n119#2:259\n119#2:389\n119#2:519\n119#2:649\n119#2:779\n327#3,6:130\n573#3:136\n586#3,12:137\n602#3,2:150\n604#3,8:155\n612#3,9:166\n621#3,8:178\n333#3:186\n159#3:187\n160#3,4:192\n164#3:197\n165#3,9:199\n573#3:208\n586#3,43:209\n174#3,6:252\n334#3:258\n327#3,6:260\n573#3:266\n586#3,12:267\n602#3,2:280\n604#3,8:285\n612#3,9:296\n621#3,8:308\n333#3:316\n159#3:317\n160#3,4:322\n164#3:327\n165#3,9:329\n573#3:338\n586#3,43:339\n174#3,6:382\n334#3:388\n327#3,6:390\n573#3:396\n586#3,12:397\n602#3,2:410\n604#3,8:415\n612#3,9:426\n621#3,8:438\n333#3:446\n159#3:447\n160#3,4:452\n164#3:457\n165#3,9:459\n573#3:468\n586#3,43:469\n174#3,6:512\n334#3:518\n327#3,6:520\n573#3:526\n586#3,12:527\n602#3,2:540\n604#3,8:545\n612#3,9:556\n621#3,8:568\n333#3:576\n159#3:577\n160#3,4:582\n164#3:587\n165#3,9:589\n573#3:598\n586#3,43:599\n174#3,6:642\n334#3:648\n327#3,6:650\n573#3:656\n586#3,12:657\n602#3,2:670\n604#3,8:675\n612#3,9:686\n621#3,8:698\n333#3:706\n159#3:707\n160#3,4:712\n164#3:717\n165#3,9:719\n573#3:728\n586#3,43:729\n174#3,6:772\n334#3:778\n327#3,6:780\n573#3:786\n586#3,12:787\n602#3,2:800\n604#3,8:805\n612#3,9:816\n621#3,8:828\n333#3:836\n159#3:837\n160#3,4:842\n164#3:847\n165#3,9:849\n573#3:858\n586#3,43:859\n174#3,6:902\n334#3:908\n247#4:149\n247#4:279\n247#4:409\n247#4:539\n247#4:669\n247#4:799\n240#5,3:152\n243#5,3:175\n240#5,3:282\n243#5,3:305\n240#5,3:412\n243#5,3:435\n240#5,3:542\n243#5,3:565\n240#5,3:672\n243#5,3:695\n240#5,3:802\n243#5,3:825\n1107#6:163\n1085#6,2:164\n1107#6:293\n1085#6,2:294\n1107#6:423\n1085#6,2:424\n1107#6:553\n1085#6,2:554\n1107#6:683\n1085#6,2:684\n1107#6:813\n1085#6,2:814\n57#7,4:188\n57#7,4:318\n57#7,4:448\n57#7,4:578\n57#7,4:708\n57#7,4:838\n519#8:196\n44#8:198\n519#8:326\n44#8:328\n519#8:456\n44#8:458\n519#8:586\n44#8:588\n519#8:716\n44#8:718\n519#8:846\n44#8:848\n*S KotlinDebug\n*F\n+ 1 FocusRequesterModifierNode.kt\nandroidx/compose/ui/focus/FocusRequesterModifierNodeKt\n*L\n38#1:129\n58#1:259\n78#1:389\n98#1:519\n115#1:649\n121#1:779\n38#1:130,6\n38#1:136\n38#1:137,12\n38#1:150,2\n38#1:155,8\n38#1:166,9\n38#1:178,8\n38#1:186\n38#1:187\n38#1:192,4\n38#1:197\n38#1:199,9\n38#1:208\n38#1:209,43\n38#1:252,6\n38#1:258\n58#1:260,6\n58#1:266\n58#1:267,12\n58#1:280,2\n58#1:285,8\n58#1:296,9\n58#1:308,8\n58#1:316\n58#1:317\n58#1:322,4\n58#1:327\n58#1:329,9\n58#1:338\n58#1:339,43\n58#1:382,6\n58#1:388\n78#1:390,6\n78#1:396\n78#1:397,12\n78#1:410,2\n78#1:415,8\n78#1:426,9\n78#1:438,8\n78#1:446\n78#1:447\n78#1:452,4\n78#1:457\n78#1:459,9\n78#1:468\n78#1:469,43\n78#1:512,6\n78#1:518\n98#1:520,6\n98#1:526\n98#1:527,12\n98#1:540,2\n98#1:545,8\n98#1:556,9\n98#1:568,8\n98#1:576\n98#1:577\n98#1:582,4\n98#1:587\n98#1:589,9\n98#1:598\n98#1:599,43\n98#1:642,6\n98#1:648\n115#1:650,6\n115#1:656\n115#1:657,12\n115#1:670,2\n115#1:675,8\n115#1:686,9\n115#1:698,8\n115#1:706\n115#1:707\n115#1:712,4\n115#1:717\n115#1:719,9\n115#1:728\n115#1:729,43\n115#1:772,6\n115#1:778\n121#1:780,6\n121#1:786\n121#1:787,12\n121#1:800,2\n121#1:805,8\n121#1:816,9\n121#1:828,8\n121#1:836\n121#1:837\n121#1:842,4\n121#1:847\n121#1:849,9\n121#1:858\n121#1:859,43\n121#1:902,6\n121#1:908\n38#1:149\n58#1:279\n78#1:409\n98#1:539\n115#1:669\n121#1:799\n38#1:152,3\n38#1:175,3\n58#1:282,3\n58#1:305,3\n78#1:412,3\n78#1:435,3\n98#1:542,3\n98#1:565,3\n115#1:672,3\n115#1:695,3\n121#1:802,3\n121#1:825,3\n38#1:163\n38#1:164,2\n58#1:293\n58#1:294,2\n78#1:423\n78#1:424,2\n98#1:553\n98#1:554,2\n115#1:683\n115#1:684,2\n121#1:813\n121#1:814,2\n38#1:188,4\n58#1:318,4\n78#1:448,4\n98#1:578,4\n115#1:708,4\n121#1:838,4\n38#1:196\n38#1:198\n58#1:326\n58#1:328\n78#1:456\n78#1:458\n98#1:586\n98#1:588\n115#1:716\n115#1:718\n121#1:846\n121#1:848\n*E\n"})
public final class q0 {
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0088, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean a(@qd.l p0 p0Var) {
        g0.d dVarZ = p0Var.z();
        androidx.compose.runtime.collection.d dVar = null;
        while (true) {
            if (dVarZ == null) {
                if (!p0Var.z().Lb()) {
                    u0.a.i("visitChildren called on an unattached node");
                }
                androidx.compose.runtime.collection.d dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                g0.d dVarZb = p0Var.z().zb();
                if (dVarZb == null) {
                    androidx.compose.ui.node.k.c(dVar2, p0Var.z(), false);
                } else {
                    dVar2.add(dVarZb);
                }
                while (dVar2.J() != 0) {
                    g0.d dVarS = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar2, 1);
                    if ((dVarS.yb() & 1024) == 0) {
                        androidx.compose.ui.node.k.c(dVar2, dVarS, false);
                    } else {
                        while (true) {
                            if (dVarS == null) {
                                break;
                            }
                            if ((dVarS.Eb() & 1024) != 0) {
                                androidx.compose.runtime.collection.d dVar3 = null;
                                while (dVarS != null) {
                                    if (dVarS instanceof z0) {
                                        if (b1.a((z0) dVarS)) {
                                        }
                                    } else if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                        int i10 = 0;
                                        for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                            if ((dVarJc.Eb() & 1024) != 0) {
                                                i10++;
                                                if (i10 == 1) {
                                                    dVarS = dVarJc;
                                                } else {
                                                    if (dVar3 == null) {
                                                        dVar3 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                    }
                                                    if (dVarS != null) {
                                                        dVar3.add(dVarS);
                                                        dVarS = null;
                                                    }
                                                    dVar3.add(dVarJc);
                                                }
                                            }
                                        }
                                        if (i10 == 1) {
                                        }
                                    }
                                    dVarS = androidx.compose.ui.node.k.s(dVar3);
                                }
                            } else {
                                dVarS = dVarS.zb();
                            }
                        }
                    }
                }
                return false;
            }
            if (dVarZ instanceof z0) {
                if (b1.a((z0) dVarZ)) {
                    break;
                }
            } else if ((dVarZ.Eb() & 1024) != 0 && (dVarZ instanceof androidx.compose.ui.node.m)) {
                int i11 = 0;
                for (g0.d dVarJc2 = ((androidx.compose.ui.node.m) dVarZ).jc(); dVarJc2 != null; dVarJc2 = dVarJc2.zb()) {
                    if ((dVarJc2.Eb() & 1024) != 0) {
                        i11++;
                        if (i11 == 1) {
                            dVarZ = dVarJc2;
                        } else {
                            if (dVar == null) {
                                dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                            }
                            if (dVarZ != null) {
                                dVar.add(dVarZ);
                                dVarZ = null;
                            }
                            dVar.add(dVarJc2);
                        }
                    }
                }
                if (i11 == 1) {
                }
            }
            dVarZ = androidx.compose.ui.node.k.s(dVar);
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0088, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean b(@qd.l p0 p0Var) {
        g0.d dVarZ = p0Var.z();
        androidx.compose.runtime.collection.d dVar = null;
        while (true) {
            if (dVarZ == null) {
                if (!p0Var.z().Lb()) {
                    u0.a.i("visitChildren called on an unattached node");
                }
                androidx.compose.runtime.collection.d dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                g0.d dVarZb = p0Var.z().zb();
                if (dVarZb == null) {
                    androidx.compose.ui.node.k.c(dVar2, p0Var.z(), false);
                } else {
                    dVar2.add(dVarZb);
                }
                while (dVar2.J() != 0) {
                    g0.d dVarS = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar2, 1);
                    if ((dVarS.yb() & 1024) == 0) {
                        androidx.compose.ui.node.k.c(dVar2, dVarS, false);
                    } else {
                        while (true) {
                            if (dVarS == null) {
                                break;
                            }
                            if ((dVarS.Eb() & 1024) != 0) {
                                androidx.compose.runtime.collection.d dVar3 = null;
                                while (dVarS != null) {
                                    if (dVarS instanceof z0) {
                                        if (b1.f((z0) dVarS)) {
                                        }
                                    } else if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                        int i10 = 0;
                                        for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                            if ((dVarJc.Eb() & 1024) != 0) {
                                                i10++;
                                                if (i10 == 1) {
                                                    dVarS = dVarJc;
                                                } else {
                                                    if (dVar3 == null) {
                                                        dVar3 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                    }
                                                    if (dVarS != null) {
                                                        dVar3.add(dVarS);
                                                        dVarS = null;
                                                    }
                                                    dVar3.add(dVarJc);
                                                }
                                            }
                                        }
                                        if (i10 == 1) {
                                        }
                                    }
                                    dVarS = androidx.compose.ui.node.k.s(dVar3);
                                }
                            } else {
                                dVarS = dVarS.zb();
                            }
                        }
                    }
                }
                return false;
            }
            if (dVarZ instanceof z0) {
                if (b1.f((z0) dVarZ)) {
                    break;
                }
            } else if ((dVarZ.Eb() & 1024) != 0 && (dVarZ instanceof androidx.compose.ui.node.m)) {
                int i11 = 0;
                for (g0.d dVarJc2 = ((androidx.compose.ui.node.m) dVarZ).jc(); dVarJc2 != null; dVarJc2 = dVarJc2.zb()) {
                    if ((dVarJc2.Eb() & 1024) != 0) {
                        i11++;
                        if (i11 == 1) {
                            dVarZ = dVarJc2;
                        } else {
                            if (dVar == null) {
                                dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                            }
                            if (dVarZ != null) {
                                dVar.add(dVarZ);
                                dVarZ = null;
                            }
                            dVar.add(dVarJc2);
                        }
                    }
                }
                if (i11 == 1) {
                }
            }
            dVarZ = androidx.compose.ui.node.k.s(dVar);
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0087, code lost:
    
        continue;
     */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final r2.a c(@qd.l p0 p0Var) {
        g0.d dVarZ = p0Var.z();
        androidx.compose.runtime.collection.d dVar = null;
        while (dVarZ != null) {
            if (dVarZ instanceof z0) {
                r2.a aVarD = t0.d((z0) dVarZ);
                if (aVarD != null) {
                    return aVarD;
                }
            } else if ((dVarZ.Eb() & 1024) != 0 && (dVarZ instanceof androidx.compose.ui.node.m)) {
                int i10 = 0;
                for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarZ).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                    if ((dVarJc.Eb() & 1024) != 0) {
                        i10++;
                        if (i10 == 1) {
                            dVarZ = dVarJc;
                        } else {
                            if (dVar == null) {
                                dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                            }
                            if (dVarZ != null) {
                                dVar.add(dVarZ);
                                dVarZ = null;
                            }
                            dVar.add(dVarJc);
                        }
                    }
                }
                if (i10 == 1) {
                }
            }
            dVarZ = androidx.compose.ui.node.k.s(dVar);
        }
        if (!p0Var.z().Lb()) {
            u0.a.i("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = p0Var.z().zb();
        if (dVarZb == null) {
            androidx.compose.ui.node.k.c(dVar2, p0Var.z(), false);
        } else {
            dVar2.add(dVarZb);
        }
        while (dVar2.J() != 0) {
            g0.d dVarS = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar2, 1);
            if ((dVarS.yb() & 1024) == 0) {
                androidx.compose.ui.node.k.c(dVar2, dVarS, false);
            } else {
                while (true) {
                    if (dVarS == null) {
                        break;
                    }
                    if ((dVarS.Eb() & 1024) != 0) {
                        androidx.compose.runtime.collection.d dVar3 = null;
                        while (dVarS != null) {
                            if (dVarS instanceof z0) {
                                r2.a aVarD2 = t0.d((z0) dVarS);
                                if (aVarD2 != null) {
                                    return aVarD2;
                                }
                            } else if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                int i11 = 0;
                                for (g0.d dVarJc2 = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc2 != null; dVarJc2 = dVarJc2.zb()) {
                                    if ((dVarJc2.Eb() & 1024) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            dVarS = dVarJc2;
                                        } else {
                                            if (dVar3 == null) {
                                                dVar3 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                            }
                                            if (dVarS != null) {
                                                dVar3.add(dVarS);
                                                dVarS = null;
                                            }
                                            dVar3.add(dVarJc2);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            dVarS = androidx.compose.ui.node.k.s(dVar3);
                        }
                    } else {
                        dVarS = dVarS.zb();
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x0085, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean d(@qd.l p0 p0Var) {
        g0.d dVarZ = p0Var.z();
        androidx.compose.runtime.collection.d dVar = null;
        while (dVarZ != null) {
            if (dVarZ instanceof z0) {
                return x0.c2((z0) dVarZ, 0, 1, null);
            }
            if ((dVarZ.Eb() & 1024) != 0 && (dVarZ instanceof androidx.compose.ui.node.m)) {
                int i10 = 0;
                for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarZ).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                    if ((dVarJc.Eb() & 1024) != 0) {
                        i10++;
                        if (i10 == 1) {
                            dVarZ = dVarJc;
                        } else {
                            if (dVar == null) {
                                dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                            }
                            if (dVarZ != null) {
                                dVar.add(dVarZ);
                                dVarZ = null;
                            }
                            dVar.add(dVarJc);
                        }
                    }
                }
                if (i10 == 1) {
                }
            }
            dVarZ = androidx.compose.ui.node.k.s(dVar);
        }
        if (!p0Var.z().Lb()) {
            u0.a.i("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = p0Var.z().zb();
        if (dVarZb == null) {
            androidx.compose.ui.node.k.c(dVar2, p0Var.z(), false);
        } else {
            dVar2.add(dVarZb);
        }
        while (dVar2.J() != 0) {
            g0.d dVarS = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar2, 1);
            if ((dVarS.yb() & 1024) == 0) {
                androidx.compose.ui.node.k.c(dVar2, dVarS, false);
            } else {
                while (true) {
                    if (dVarS == null) {
                        break;
                    }
                    if ((dVarS.Eb() & 1024) != 0) {
                        androidx.compose.runtime.collection.d dVar3 = null;
                        while (dVarS != null) {
                            if (dVarS instanceof z0) {
                                return x0.c2((z0) dVarS, 0, 1, null);
                            }
                            if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                int i11 = 0;
                                for (g0.d dVarJc2 = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc2 != null; dVarJc2 = dVarJc2.zb()) {
                                    if ((dVarJc2.Eb() & 1024) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            dVarS = dVarJc2;
                                        } else {
                                            if (dVar3 == null) {
                                                dVar3 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                            }
                                            if (dVarS != null) {
                                                dVar3.add(dVarS);
                                                dVarS = null;
                                            }
                                            dVar3.add(dVarJc2);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            dVarS = androidx.compose.ui.node.k.s(dVar3);
                        }
                    } else {
                        dVarS = dVarS.zb();
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0088, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean e(@qd.l p0 p0Var) {
        g0.d dVarZ = p0Var.z();
        androidx.compose.runtime.collection.d dVar = null;
        while (true) {
            if (dVarZ == null) {
                if (!p0Var.z().Lb()) {
                    u0.a.i("visitChildren called on an unattached node");
                }
                androidx.compose.runtime.collection.d dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                g0.d dVarZb = p0Var.z().zb();
                if (dVarZb == null) {
                    androidx.compose.ui.node.k.c(dVar2, p0Var.z(), false);
                } else {
                    dVar2.add(dVarZb);
                }
                while (dVar2.J() != 0) {
                    g0.d dVarS = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar2, 1);
                    if ((dVarS.yb() & 1024) == 0) {
                        androidx.compose.ui.node.k.c(dVar2, dVarS, false);
                    } else {
                        while (true) {
                            if (dVarS == null) {
                                break;
                            }
                            if ((dVarS.Eb() & 1024) != 0) {
                                androidx.compose.runtime.collection.d dVar3 = null;
                                while (dVarS != null) {
                                    if (dVarS instanceof z0) {
                                        if (t0.e((z0) dVarS)) {
                                        }
                                    } else if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                        int i10 = 0;
                                        for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                            if ((dVarJc.Eb() & 1024) != 0) {
                                                i10++;
                                                if (i10 == 1) {
                                                    dVarS = dVarJc;
                                                } else {
                                                    if (dVar3 == null) {
                                                        dVar3 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                    }
                                                    if (dVarS != null) {
                                                        dVar3.add(dVarS);
                                                        dVarS = null;
                                                    }
                                                    dVar3.add(dVarJc);
                                                }
                                            }
                                        }
                                        if (i10 == 1) {
                                        }
                                    }
                                    dVarS = androidx.compose.ui.node.k.s(dVar3);
                                }
                            } else {
                                dVarS = dVarS.zb();
                            }
                        }
                    }
                }
                return false;
            }
            if (dVarZ instanceof z0) {
                if (t0.e((z0) dVarZ)) {
                    break;
                }
            } else if ((dVarZ.Eb() & 1024) != 0 && (dVarZ instanceof androidx.compose.ui.node.m)) {
                int i11 = 0;
                for (g0.d dVarJc2 = ((androidx.compose.ui.node.m) dVarZ).jc(); dVarJc2 != null; dVarJc2 = dVarJc2.zb()) {
                    if ((dVarJc2.Eb() & 1024) != 0) {
                        i11++;
                        if (i11 == 1) {
                            dVarZ = dVarJc2;
                        } else {
                            if (dVar == null) {
                                dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                            }
                            if (dVarZ != null) {
                                dVar.add(dVarZ);
                                dVarZ = null;
                            }
                            dVar.add(dVarJc2);
                        }
                    }
                }
                if (i11 == 1) {
                }
            }
            dVarZ = androidx.compose.ui.node.k.s(dVar);
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0088, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean f(@qd.l p0 p0Var) {
        g0.d dVarZ = p0Var.z();
        androidx.compose.runtime.collection.d dVar = null;
        while (true) {
            if (dVarZ == null) {
                if (!p0Var.z().Lb()) {
                    u0.a.i("visitChildren called on an unattached node");
                }
                androidx.compose.runtime.collection.d dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                g0.d dVarZb = p0Var.z().zb();
                if (dVarZb == null) {
                    androidx.compose.ui.node.k.c(dVar2, p0Var.z(), false);
                } else {
                    dVar2.add(dVarZb);
                }
                while (dVar2.J() != 0) {
                    g0.d dVarS = (g0.d) androidx.compose.foundation.gestures.i0.a(dVar2, 1);
                    if ((dVarS.yb() & 1024) == 0) {
                        androidx.compose.ui.node.k.c(dVar2, dVarS, false);
                    } else {
                        while (true) {
                            if (dVarS == null) {
                                break;
                            }
                            if ((dVarS.Eb() & 1024) != 0) {
                                androidx.compose.runtime.collection.d dVar3 = null;
                                while (dVarS != null) {
                                    if (dVarS instanceof z0) {
                                        if (t0.f((z0) dVarS)) {
                                        }
                                    } else if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                        int i10 = 0;
                                        for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                            if ((dVarJc.Eb() & 1024) != 0) {
                                                i10++;
                                                if (i10 == 1) {
                                                    dVarS = dVarJc;
                                                } else {
                                                    if (dVar3 == null) {
                                                        dVar3 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                    }
                                                    if (dVarS != null) {
                                                        dVar3.add(dVarS);
                                                        dVarS = null;
                                                    }
                                                    dVar3.add(dVarJc);
                                                }
                                            }
                                        }
                                        if (i10 == 1) {
                                        }
                                    }
                                    dVarS = androidx.compose.ui.node.k.s(dVar3);
                                }
                            } else {
                                dVarS = dVarS.zb();
                            }
                        }
                    }
                }
                return false;
            }
            if (dVarZ instanceof z0) {
                if (t0.f((z0) dVarZ)) {
                    break;
                }
            } else if ((dVarZ.Eb() & 1024) != 0 && (dVarZ instanceof androidx.compose.ui.node.m)) {
                int i11 = 0;
                for (g0.d dVarJc2 = ((androidx.compose.ui.node.m) dVarZ).jc(); dVarJc2 != null; dVarJc2 = dVarJc2.zb()) {
                    if ((dVarJc2.Eb() & 1024) != 0) {
                        i11++;
                        if (i11 == 1) {
                            dVarZ = dVarJc2;
                        } else {
                            if (dVar == null) {
                                dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                            }
                            if (dVarZ != null) {
                                dVar.add(dVarZ);
                                dVarZ = null;
                            }
                            dVar.add(dVarJc2);
                        }
                    }
                }
                if (i11 == 1) {
                }
            }
            dVarZ = androidx.compose.ui.node.k.s(dVar);
        }
        return true;
    }
}