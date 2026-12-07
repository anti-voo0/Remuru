package androidx.compose.ui.focus;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FocusEventModifierNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/focus/m;", "", "b", "(Landroidx/compose/ui/focus/m;)V", "Landroidx/compose/ui/focus/v0;", "a", "(Landroidx/compose/ui/focus/m;)Landroidx/compose/ui/focus/v0;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFocusEventModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusEventModifierNode.kt\nandroidx/compose/ui/focus/FocusEventModifierNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 5 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 6 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,59:1\n119#2:60\n327#3,6:61\n573#3:67\n586#3,12:68\n602#3,2:81\n604#3,8:86\n612#3,9:97\n621#3,8:109\n333#3:117\n159#3:118\n160#3,4:123\n164#3:128\n165#3,9:130\n573#3:139\n586#3,43:140\n174#3,6:183\n334#3:189\n247#4:80\n240#5,3:83\n243#5,3:106\n1107#6:94\n1085#6,2:95\n57#7,4:119\n519#8:127\n44#8:129\n*S KotlinDebug\n*F\n+ 1 FocusEventModifierNode.kt\nandroidx/compose/ui/focus/FocusEventModifierNodeKt\n*L\n46#1:60\n46#1:61,6\n46#1:67\n46#1:68,12\n46#1:81,2\n46#1:86,8\n46#1:97,9\n46#1:109,8\n46#1:117\n46#1:118\n46#1:123,4\n46#1:128\n46#1:130,9\n46#1:139\n46#1:140,43\n46#1:183,6\n46#1:189\n46#1:80\n46#1:83,3\n46#1:106,3\n46#1:94\n46#1:95,2\n46#1:119,4\n46#1:127\n46#1:129\n*E\n"})
public final class n {

    /* JADX INFO: compiled from: FocusEventModifierNode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32107a;

        static {
            int[] iArr = new int[w0.values().length];
            try {
                iArr[w0.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w0.ActiveParent.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[w0.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[w0.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f32107a = iArr;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x009f, code lost:
    
        continue;
     */
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final v0 a(@qd.l m mVar) {
        g0.d dVarZ = mVar.z();
        androidx.compose.runtime.collection.d dVar = null;
        while (dVarZ != null) {
            if (dVarZ instanceof z0) {
                w0 w0VarK6 = ((z0) dVarZ).K6();
                int i10 = a.f32107a[w0VarK6.ordinal()];
                if (i10 == 1 || i10 == 2 || i10 == 3) {
                    return w0VarK6;
                }
                if (i10 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if ((dVarZ.Eb() & 1024) != 0 && (dVarZ instanceof androidx.compose.ui.node.m)) {
                int i11 = 0;
                for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarZ).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                    if ((dVarJc.Eb() & 1024) != 0) {
                        i11++;
                        if (i11 == 1) {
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
                if (i11 == 1) {
                }
            }
            dVarZ = androidx.compose.ui.node.k.s(dVar);
        }
        if (!mVar.z().Lb()) {
            u0.a.i("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = mVar.z().zb();
        if (dVarZb == null) {
            androidx.compose.ui.node.k.c(dVar2, mVar.z(), false);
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
                                w0 w0VarK62 = ((z0) dVarS).K6();
                                int i12 = a.f32107a[w0VarK62.ordinal()];
                                if (i12 == 1 || i12 == 2 || i12 == 3) {
                                    return w0VarK62;
                                }
                                if (i12 != 4) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                int i13 = 0;
                                for (g0.d dVarJc2 = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc2 != null; dVarJc2 = dVarJc2.zb()) {
                                    if ((dVarJc2.Eb() & 1024) != 0) {
                                        i13++;
                                        if (i13 == 1) {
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
                                if (i13 == 1) {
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
        return w0.Inactive;
    }

    public static final void b(@qd.l m mVar) {
        androidx.compose.ui.node.k.A(mVar).Y().w(mVar);
    }
}