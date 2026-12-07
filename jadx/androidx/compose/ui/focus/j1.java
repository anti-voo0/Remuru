package androidx.compose.ui.focus;

import androidx.compose.ui.focus.h;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.j;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TwoDimensionalFocusSearch.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a;\u0010\b\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\n\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\r\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a7\u0010\u000f\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u000e\u001a!\u0010\u0014\u001a\u00020\u0013*\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a+\u0010\u0017\u001a\u0004\u0018\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00000\u00112\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a/\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a/\u0010!\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b!\u0010\u001d\u001a\u0013\u0010\"\u001a\u00020\u0003*\u00020\u0003H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010$\u001a\u00020\u0003*\u00020\u0003H\u0002¢\u0006\u0004\b$\u0010#\u001a\u0013\u0010%\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b%\u0010&\"\u0014\u0010*\u001a\u00020'8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010)\"\u0014\u0010+\u001a\u00020'8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010)¨\u0006,"}, d2 = {"Landroidx/compose/ui/focus/z0;", "Landroidx/compose/ui/focus/h;", "direction", "Lo0/j;", "previouslyFocusedRect", "Lkotlin/Function1;", "", "onFound", "t", "(Landroidx/compose/ui/focus/z0;ILo0/j;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;", "k", "(Landroidx/compose/ui/focus/z0;ILkotlin/jvm/functions/Function1;)Z", "focusedItem", "l", "(Landroidx/compose/ui/focus/z0;Lo0/j;ILkotlin/jvm/functions/Function1;)Z", "r", "Landroidx/compose/ui/node/j;", "Landroidx/compose/runtime/collection/d;", "accessibleChildren", "", "i", "(Landroidx/compose/ui/node/j;Landroidx/compose/runtime/collection/d;)V", "focusRect", "j", "(Landroidx/compose/runtime/collection/d;Lo0/j;I)Landroidx/compose/ui/focus/z0;", "proposedCandidate", "currentCandidate", "focusedRect", "m", "(Lo0/j;Lo0/j;Lo0/j;I)Z", "source", "rect1", "rect2", "c", "s", "(Lo0/j;)Lo0/j;", "h", "b", "(Landroidx/compose/ui/focus/z0;)Landroidx/compose/ui/focus/z0;", "", "a", "Ljava/lang/String;", "InvalidFocusDirection", "NoActiveChild", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTwoDimensionalFocusSearch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TwoDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/TwoDimensionalFocusSearchKt\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 8 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 9 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 10 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 11 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,430:1\n1085#2,2:431\n1085#2,2:437\n1107#2:451\n1085#2,2:452\n1107#2:535\n1085#2,2:536\n340#3:433\n516#3:434\n472#3:435\n519#3:457\n44#3:459\n519#3:522\n519#3:541\n44#3:543\n424#3,8:610\n1#4:436\n119#5:439\n119#5:523\n321#6,5:440\n159#6:445\n160#6:450\n161#6,3:454\n164#6:458\n165#6,9:460\n573#6:469\n586#6,12:470\n602#6,2:483\n604#6,17:488\n621#6,8:508\n174#6,6:516\n321#6,5:524\n159#6:529\n160#6:534\n161#6,3:538\n164#6:542\n165#6,9:544\n573#6:553\n586#6,12:554\n602#6,2:567\n604#6,17:572\n621#6,8:592\n174#6,6:600\n57#7,4:446\n57#7,4:530\n247#8:482\n247#8:566\n240#9,3:485\n243#9,3:505\n240#9,3:569\n243#9,3:589\n57#10:606\n57#10:607\n62#10:608\n62#10:609\n62#10:619\n57#10:620\n69#11:618\n69#11:621\n69#11:622\n*S KotlinDebug\n*F\n+ 1 TwoDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/TwoDimensionalFocusSearchKt\n*L\n125#1:431,2\n192#1:437,2\n193#1:451\n193#1:452,2\n222#1:535\n222#1:536,2\n130#1:433\n130#1:434\n130#1:435\n193#1:457\n193#1:459\n199#1:522\n222#1:541\n222#1:543\n254#1:610,8\n193#1:439\n222#1:523\n193#1:440,5\n193#1:445\n193#1:450\n193#1:454,3\n193#1:458\n193#1:460,9\n193#1:469\n193#1:470,12\n193#1:483,2\n193#1:488,17\n193#1:508,8\n193#1:516,6\n222#1:524,5\n222#1:529\n222#1:534\n222#1:538,3\n222#1:542\n222#1:544,9\n222#1:553\n222#1:554,12\n222#1:567,2\n222#1:572,17\n222#1:592,8\n222#1:600,6\n193#1:446,4\n222#1:530,4\n193#1:482\n222#1:566\n193#1:485,3\n193#1:505,3\n222#1:569,3\n222#1:589,3\n246#1:606\n247#1:607\n248#1:608\n249#1:609\n313#1:619\n316#1:620\n304#1:618\n383#1:621\n398#1:622\n*E\n"})
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f32088a = "This function should only be used for 2-D focus search";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f32089b = "ActiveParent must have a focusedChild";

    /* JADX INFO: compiled from: TwoDimensionalFocusSearch.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32090a;

        static {
            int[] iArr = new int[w0.values().length];
            try {
                iArr[w0.ActiveParent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w0.Active.ordinal()] = 2;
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
            f32090a = iArr;
        }
    }

    /* JADX INFO: compiled from: TwoDimensionalFocusSearch.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/j$a;", "", "d", "(Landroidx/compose/ui/layout/j$a;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<j.a, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z0 f32091b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z0 f32092c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o0.j f32093d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f32094e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function1<z0, Boolean> f32095f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(z0 z0Var, z0 z0Var2, o0.j jVar, int i10, Function1<? super z0, Boolean> function1) {
            super(1);
            this.f32091b = z0Var;
            this.f32092c = z0Var2;
            this.f32093d = jVar;
            this.f32094e = i10;
            this.f32095f = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(j.a aVar) {
            if (this.f32091b != androidx.compose.ui.node.k.A(this.f32092c).Y().m()) {
                return Boolean.TRUE;
            }
            boolean zR = j1.r(this.f32092c, this.f32093d, this.f32094e, this.f32095f);
            Boolean boolValueOf = Boolean.valueOf(zR);
            if (zR || !aVar.a()) {
                return boolValueOf;
            }
            return null;
        }
    }

    private static final z0 b(z0 z0Var) {
        if (z0Var.K6() != w0.ActiveParent) {
            throw new IllegalStateException("Searching for active node in inactive hierarchy");
        }
        z0 z0VarB = c1.b(z0Var);
        if (z0VarB != null) {
            return z0VarB;
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }

    private static final boolean c(o0.j jVar, o0.j jVar2, o0.j jVar3, int i10) {
        if (!d(jVar3, i10, jVar) && d(jVar2, i10, jVar)) {
            if (!e(jVar3, i10, jVar)) {
                return true;
            }
            h.a aVar = h.f32076b;
            aVar.getClass();
            if (i10 != h.f32079e) {
                aVar.getClass();
                if (i10 == h.f32080f || f(jVar2, i10, jVar) < g(jVar3, i10, jVar)) {
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    private static final boolean d(o0.j jVar, int i10, o0.j jVar2) {
        h.a aVar = h.f32076b;
        aVar.getClass();
        if (i10 != h.f32079e) {
            aVar.getClass();
            if (i10 != h.f32080f) {
                aVar.getClass();
                if (i10 != h.f32081g) {
                    aVar.getClass();
                    if (i10 != h.f32082h) {
                        throw new IllegalStateException("This function should only be used for 2-D focus search");
                    }
                }
                return jVar.x() > jVar2.t() && jVar.t() < jVar2.x();
            }
        }
        return jVar.j() > jVar2.B() && jVar.B() < jVar2.j();
    }

    private static final boolean e(o0.j jVar, int i10, o0.j jVar2) {
        h.a aVar = h.f32076b;
        aVar.getClass();
        if (i10 == h.f32079e) {
            return jVar2.t() >= jVar.x();
        }
        aVar.getClass();
        if (i10 == h.f32080f) {
            return jVar2.x() <= jVar.t();
        }
        aVar.getClass();
        if (i10 == h.f32081g) {
            return jVar2.B() >= jVar.j();
        }
        aVar.getClass();
        if (i10 == h.f32082h) {
            return jVar2.j() <= jVar.B();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0052 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0053 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final float f(o0.j jVar, int i10, o0.j jVar2) {
        float fB;
        float fJ;
        float fB2;
        float fJ2;
        float f10;
        h.a aVar = h.f32076b;
        aVar.getClass();
        if (i10 != h.f32079e) {
            aVar.getClass();
            if (i10 == h.f32080f) {
                fB = jVar.t();
                fJ = jVar2.x();
            } else {
                aVar.getClass();
                if (i10 == h.f32081g) {
                    fB2 = jVar2.B();
                    fJ2 = jVar.j();
                } else {
                    aVar.getClass();
                    if (i10 != h.f32082h) {
                        throw new IllegalStateException("This function should only be used for 2-D focus search");
                    }
                    fB = jVar.B();
                    fJ = jVar2.j();
                }
            }
            f10 = fB - fJ;
            if (f10 >= 0.0f) {
                return 0.0f;
            }
            return f10;
        }
        fB2 = jVar2.t();
        fJ2 = jVar.x();
        f10 = fB2 - fJ2;
        if (f10 >= 0.0f) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0053 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final float g(o0.j jVar, int i10, o0.j jVar2) {
        float fJ;
        float fJ2;
        float fB;
        float fB2;
        float f10;
        h.a aVar = h.f32076b;
        aVar.getClass();
        if (i10 != h.f32079e) {
            aVar.getClass();
            if (i10 == h.f32080f) {
                fJ = jVar.x();
                fJ2 = jVar2.x();
            } else {
                aVar.getClass();
                if (i10 == h.f32081g) {
                    fB = jVar2.B();
                    fB2 = jVar.B();
                } else {
                    aVar.getClass();
                    if (i10 != h.f32082h) {
                        throw new IllegalStateException("This function should only be used for 2-D focus search");
                    }
                    fJ = jVar.j();
                    fJ2 = jVar2.j();
                }
            }
            f10 = fJ - fJ2;
            if (f10 >= 1.0f) {
                return 1.0f;
            }
            return f10;
        }
        fB = jVar2.t();
        fB2 = jVar.t();
        f10 = fB - fB2;
        if (f10 >= 1.0f) {
        }
    }

    private static final o0.j h(o0.j jVar) {
        return new o0.j(jVar.x(), jVar.j(), jVar.x(), jVar.j());
    }

    private static final void i(androidx.compose.ui.node.j jVar, androidx.compose.runtime.collection.d<z0> dVar) {
        if (!jVar.z().Lb()) {
            u0.a.i("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = jVar.z().zb();
        if (dVarZb == null) {
            androidx.compose.ui.node.k.c(dVar2, jVar.z(), false);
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
                                z0 z0Var = (z0) dVarS;
                                if (z0Var.Lb() && !androidx.compose.ui.node.k.z(z0Var).c0()) {
                                    if (((e0) z0Var.qc()).Z()) {
                                        dVar.add(z0Var);
                                    } else {
                                        i(z0Var, dVar);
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
    }

    private static final z0 j(androidx.compose.runtime.collection.d<z0> dVar, o0.j jVar, int i10) {
        o0.j jVarS;
        h.a aVar = h.f32076b;
        aVar.getClass();
        if (i10 == h.f32079e) {
            jVarS = jVar.S((jVar.x() - jVar.t()) + 1, 0.0f);
        } else {
            aVar.getClass();
            if (i10 == h.f32080f) {
                jVarS = jVar.S(-((jVar.x() - jVar.t()) + 1), 0.0f);
            } else {
                aVar.getClass();
                if (i10 == h.f32081g) {
                    jVarS = jVar.S(0.0f, (jVar.j() - jVar.B()) + 1);
                } else {
                    aVar.getClass();
                    if (i10 != h.f32082h) {
                        throw new IllegalStateException("This function should only be used for 2-D focus search");
                    }
                    jVarS = jVar.S(0.0f, -((jVar.j() - jVar.B()) + 1));
                }
            }
        }
        Object[] objArr = dVar.f29587a;
        int iJ = dVar.J();
        z0 z0Var = null;
        for (int i11 = 0; i11 < iJ; i11++) {
            z0 z0Var2 = (z0) objArr[i11];
            if (c1.g(z0Var2)) {
                o0.j jVarD = c1.d(z0Var2);
                if (m(jVarD, jVarS, jVar, i10)) {
                    z0Var = z0Var2;
                    jVarS = jVarD;
                }
            }
        }
        return z0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean k(@qd.l z0 z0Var, int i10, @qd.l Function1<? super z0, Boolean> function1) {
        o0.j jVarS;
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new z0[16], 0);
        i(z0Var, dVar);
        if (dVar.J() <= 1) {
            z0 z0Var2 = (z0) (dVar.J() == 0 ? null : dVar.f29587a[0]);
            if (z0Var2 != null) {
                return function1.invoke(z0Var2).booleanValue();
            }
            return false;
        }
        h.a aVar = h.f32076b;
        aVar.getClass();
        if (i10 == h.f32083i) {
            aVar.getClass();
            i10 = h.f32080f;
        }
        aVar.getClass();
        if (i10 == h.f32080f) {
            jVarS = s(c1.d(z0Var));
        } else {
            aVar.getClass();
            if (i10 != h.f32082h) {
                aVar.getClass();
                if (i10 != h.f32079e) {
                    aVar.getClass();
                    if (i10 != h.f32081g) {
                        throw new IllegalStateException("This function should only be used for 2-D focus search");
                    }
                }
                jVarS = h(c1.d(z0Var));
            }
        }
        z0 z0VarJ = j(dVar, jVarS, i10);
        if (z0VarJ != null) {
            return function1.invoke(z0VarJ).booleanValue();
        }
        return false;
    }

    private static final boolean l(z0 z0Var, o0.j jVar, int i10, Function1<? super z0, Boolean> function1) {
        if (r(z0Var, jVar, i10, function1)) {
            return true;
        }
        Boolean bool = (Boolean) androidx.compose.ui.focus.b.a(z0Var, i10, new b(androidx.compose.ui.node.k.A(z0Var).Y().m(), z0Var, jVar, i10, function1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean m(@qd.l o0.j jVar, @qd.l o0.j jVar2, @qd.l o0.j jVar3, int i10) {
        if (!n(jVar, i10, jVar3)) {
            return false;
        }
        if (n(jVar2, i10, jVar3) && !c(jVar3, jVar, jVar2, i10)) {
            return !c(jVar3, jVar2, jVar, i10) && q(i10, jVar3, jVar) < q(i10, jVar3, jVar2);
        }
        return true;
    }

    private static final boolean n(o0.j jVar, int i10, o0.j jVar2) {
        h.a aVar = h.f32076b;
        aVar.getClass();
        if (i10 == h.f32079e) {
            return (jVar2.x() > jVar.x() || jVar2.t() >= jVar.x()) && jVar2.t() > jVar.t();
        }
        aVar.getClass();
        if (i10 == h.f32080f) {
            return (jVar2.t() < jVar.t() || jVar2.x() <= jVar.t()) && jVar2.x() < jVar.x();
        }
        aVar.getClass();
        if (i10 == h.f32081g) {
            return (jVar2.j() > jVar.j() || jVar2.B() >= jVar.j()) && jVar2.B() > jVar.B();
        }
        aVar.getClass();
        if (i10 == h.f32082h) {
            return (jVar2.B() < jVar.B() || jVar2.j() <= jVar.B()) && jVar2.j() < jVar.j();
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0052 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0053 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final float o(o0.j jVar, int i10, o0.j jVar2) {
        float fB;
        float fJ;
        float fB2;
        float fJ2;
        float f10;
        h.a aVar = h.f32076b;
        aVar.getClass();
        if (i10 != h.f32079e) {
            aVar.getClass();
            if (i10 == h.f32080f) {
                fB = jVar.t();
                fJ = jVar2.x();
            } else {
                aVar.getClass();
                if (i10 == h.f32081g) {
                    fB2 = jVar2.B();
                    fJ2 = jVar.j();
                } else {
                    aVar.getClass();
                    if (i10 != h.f32082h) {
                        throw new IllegalStateException("This function should only be used for 2-D focus search");
                    }
                    fB = jVar.B();
                    fJ = jVar2.j();
                }
            }
            f10 = fB - fJ;
            if (f10 >= 0.0f) {
                return 0.0f;
            }
            return f10;
        }
        fB2 = jVar2.t();
        fJ2 = jVar.x();
        f10 = fB2 - fJ2;
        if (f10 >= 0.0f) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final float p(o0.j jVar, int i10, o0.j jVar2) {
        float f10;
        float f11;
        float fB;
        float fJ;
        float fB2;
        h.a aVar = h.f32076b;
        aVar.getClass();
        if (i10 == h.f32079e) {
            float fB3 = jVar2.B();
            float fJ2 = jVar2.j() - jVar2.B();
            f10 = 2;
            f11 = (fJ2 / f10) + fB3;
            fB = jVar.B();
            fJ = jVar.j();
            fB2 = jVar.B();
        } else {
            aVar.getClass();
            if (i10 != h.f32080f) {
                aVar.getClass();
                if (i10 != h.f32081g) {
                    aVar.getClass();
                    if (i10 != h.f32082h) {
                        throw new IllegalStateException("This function should only be used for 2-D focus search");
                    }
                }
                float fT = jVar2.t();
                float fX = jVar2.x() - jVar2.t();
                f10 = 2;
                f11 = (fX / f10) + fT;
                fB = jVar.t();
                fJ = jVar.x();
                fB2 = jVar.t();
            }
        }
        return f11 - (((fJ - fB2) / f10) + fB);
    }

    private static final long q(int i10, o0.j jVar, o0.j jVar2) {
        long jO = (long) o(jVar2, i10, jVar);
        long jP = (long) p(jVar2, i10, jVar);
        return (jP * jP) + (((long) 13) * jO * jO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(z0 z0Var, o0.j jVar, int i10, Function1<? super z0, Boolean> function1) {
        z0 z0VarJ;
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new z0[16], 0);
        if (!z0Var.z().Lb()) {
            u0.a.i("visitChildren called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
        g0.d dVarZb = z0Var.z().zb();
        if (dVarZb == null) {
            androidx.compose.ui.node.k.c(dVar2, z0Var.z(), false);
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
                                z0 z0Var2 = (z0) dVarS;
                                if (z0Var2.Lb()) {
                                    dVar.add(z0Var2);
                                }
                            } else if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                int i11 = 0;
                                for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                    if ((dVarJc.Eb() & 1024) != 0) {
                                        i11++;
                                        if (i11 == 1) {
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
        while (dVar.J() != 0 && (z0VarJ = j(dVar, jVar, i10)) != null) {
            if (((e0) z0VarJ.qc()).Z()) {
                return function1.invoke(z0VarJ).booleanValue();
            }
            if (l(z0VarJ, jVar, i10, function1)) {
                return true;
            }
            dVar.remove(z0VarJ);
        }
        return false;
    }

    private static final o0.j s(o0.j jVar) {
        return new o0.j(jVar.t(), jVar.B(), jVar.t(), jVar.B());
    }

    @qd.m
    public static final Boolean t(@qd.l z0 z0Var, int i10, @qd.m o0.j jVar, @qd.l Function1<? super z0, Boolean> function1) {
        w0 w0VarK6 = z0Var.K6();
        int[] iArr = a.f32090a;
        int i11 = iArr[w0VarK6.ordinal()];
        if (i11 != 1) {
            if (i11 == 2 || i11 == 3) {
                return Boolean.valueOf(k(z0Var, i10, function1));
            }
            if (i11 == 4) {
                return ((e0) z0Var.qc()).Z() ? function1.invoke(z0Var) : jVar == null ? Boolean.valueOf(k(z0Var, i10, function1)) : Boolean.valueOf(r(z0Var, jVar, i10, function1));
            }
            throw new NoWhenBranchMatchedException();
        }
        z0 z0VarF = c1.f(z0Var);
        if (z0VarF == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i12 = iArr[z0VarF.K6().ordinal()];
        if (i12 == 1) {
            Boolean boolT = t(z0VarF, i10, jVar, function1);
            if (!Intrinsics.g(boolT, Boolean.FALSE)) {
                return boolT;
            }
            if (jVar == null) {
                jVar = c1.d(b(z0VarF));
            }
            return Boolean.valueOf(l(z0Var, jVar, i10, function1));
        }
        if (i12 == 2 || i12 == 3) {
            if (jVar == null) {
                jVar = c1.d(z0VarF);
            }
            return Boolean.valueOf(l(z0Var, jVar, i10, function1));
        }
        if (i12 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }
}