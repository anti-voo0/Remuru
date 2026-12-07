package androidx.compose.ui.focus;

import androidx.compose.runtime.a9;
import androidx.compose.ui.g0;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FocusRequester.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0017B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\fJ$\u0010\u0013\u001a\u00020\b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0\u0010H\u0080\b¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/focus/k0;", "", "<init>", "()V", "", "h", "Landroidx/compose/ui/focus/h;", "focusDirection", "", "i", "(I)Z", "d", "()Z", "f", "l", "k", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/z0;", "onFound", "e", "(Lkotlin/jvm/functions/Function1;)Z", "Landroidx/compose/runtime/collection/d;", "Landroidx/compose/ui/focus/p0;", "a", "Landroidx/compose/runtime/collection/d;", "g", "()Landroidx/compose/runtime/collection/d;", "focusRequesterNodes", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFocusRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusRequester.kt\nandroidx/compose/ui/focus/FocusRequester\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 8 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 9 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,280:1\n262#1:284\n263#1,2:286\n265#1,5:289\n270#1:299\n271#1,5:337\n276#1:394\n277#1:398\n1107#2:281\n1085#2,2:282\n1107#2:312\n1085#2,2:313\n1107#2:454\n1085#2,2:455\n1#3:285\n1#3:435\n516#4:288\n424#4,5:294\n519#4:318\n44#4:320\n429#4,3:395\n516#4:399\n424#4,8:400\n516#4:408\n424#4,8:409\n516#4:417\n424#4,8:418\n516#4:426\n424#4,8:427\n516#4:436\n424#4,5:437\n519#4:460\n44#4:462\n429#4,3:525\n119#5:300\n119#5:442\n321#6,5:301\n159#6:306\n160#6:311\n161#6,3:315\n164#6:319\n165#6,9:321\n573#6:330\n586#6,6:331\n592#6,3:342\n589#6,9:345\n602#6,2:355\n604#6,17:360\n621#6,8:380\n174#6,6:388\n321#6,5:443\n159#6:448\n160#6:453\n161#6,3:457\n164#6:461\n165#6,9:463\n573#6:472\n586#6,12:473\n602#6,2:486\n604#6,17:491\n621#6,8:511\n174#6,6:519\n57#7,4:307\n57#7,4:449\n247#8:354\n247#8:485\n240#9,3:357\n243#9,3:377\n240#9,3:488\n243#9,3:508\n*S KotlinDebug\n*F\n+ 1 FocusRequester.kt\nandroidx/compose/ui/focus/FocusRequester\n*L\n84#1:284\n84#1:286,2\n84#1:289,5\n84#1:299\n84#1:337,5\n84#1:394\n84#1:398\n54#1:281\n54#1:282,2\n84#1:312\n84#1:313,2\n270#1:454\n270#1:455,2\n84#1:285\n84#1:288\n84#1:294,5\n84#1:318\n84#1:320\n84#1:395,3\n102#1:399\n106#1:400,8\n128#1:408\n132#1:409,8\n157#1:417\n161#1:418,8\n175#1:426\n180#1:427,8\n264#1:436\n269#1:437,5\n270#1:460\n270#1:462\n269#1:525,3\n84#1:300\n270#1:442\n84#1:301,5\n84#1:306\n84#1:311\n84#1:315,3\n84#1:319\n84#1:321,9\n84#1:330\n84#1:331,6\n84#1:342,3\n84#1:345,9\n84#1:355,2\n84#1:360,17\n84#1:380,8\n84#1:388,6\n270#1:443,5\n270#1:448\n270#1:453\n270#1:457,3\n270#1:461\n270#1:463,9\n270#1:472\n270#1:473,12\n270#1:486,2\n270#1:491,17\n270#1:511,8\n270#1:519,6\n84#1:307,4\n270#1:449,4\n84#1:354\n270#1:485\n84#1:357,3\n84#1:377,3\n270#1:488,3\n270#1:508,3\n*E\n"})
public final class k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f32097c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<p0> f32101a = new androidx.compose.runtime.collection.d<>(new p0[16], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f32096b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final k0 f32098d = new k0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final k0 f32099e = new k0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final k0 f32100f = new k0();

    /* JADX INFO: compiled from: FocusRequester.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/focus/k0$a;", "", "<init>", "()V", "Landroidx/compose/ui/focus/k0$a$a;", "a", "()Landroidx/compose/ui/focus/k0$a$a;", "Landroidx/compose/ui/focus/k0;", "Default", "Landroidx/compose/ui/focus/k0;", "c", "()Landroidx/compose/ui/focus/k0;", "Cancel", "b", "Redirect", "d", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: androidx.compose.ui.focus.k0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FocusRequester.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0010\u0010\t\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\u0006J\u0010\u0010\n\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\u0006J\u0010\u0010\f\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0010\u0010\r\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\r\u0010\u0006J\u0010\u0010\u000e\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u0010\u0010\u000f\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u0010\u0010\u0010\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0006J\u0010\u0010\u0011\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u0010\u0010\u0012\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0012\u0010\u0006J\u0010\u0010\u0013\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u0006J\u0010\u0010\u0014\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0014\u0010\u0006J\u0010\u0010\u0015\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0015\u0010\u0006¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/focus/k0$a$a;", "", "<init>", "()V", "Landroidx/compose/ui/focus/k0;", "a", "()Landroidx/compose/ui/focus/k0;", "i", "j", "k", "l", "m", "n", "o", "p", "b", "c", "d", "e", "f", "g", "h", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @androidx.compose.runtime.internal.y0(parameters = 1)
        public static final class C0230a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            public static final C0230a f32102a = new C0230a();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final int f32103b = 0;

            private C0230a() {
            }

            @qd.l
            public final k0 a() {
                return new k0();
            }

            @qd.l
            public final k0 b() {
                return new k0();
            }

            @qd.l
            public final k0 c() {
                return new k0();
            }

            @qd.l
            public final k0 d() {
                return new k0();
            }

            @qd.l
            public final k0 e() {
                return new k0();
            }

            @qd.l
            public final k0 f() {
                return new k0();
            }

            @qd.l
            public final k0 g() {
                return new k0();
            }

            @qd.l
            public final k0 h() {
                return new k0();
            }

            @qd.l
            public final k0 i() {
                return new k0();
            }

            @qd.l
            public final k0 j() {
                return new k0();
            }

            @qd.l
            public final k0 k() {
                return new k0();
            }

            @qd.l
            public final k0 l() {
                return new k0();
            }

            @qd.l
            public final k0 m() {
                return new k0();
            }

            @qd.l
            public final k0 n() {
                return new k0();
            }

            @qd.l
            public final k0 o() {
                return new k0();
            }

            @qd.l
            public final k0 p() {
                return new k0();
            }
        }

        private a() {
        }

        @qd.l
        public final C0230a a() {
            return C0230a.f32102a;
        }

        @qd.l
        public final k0 b() {
            return k0.f32099e;
        }

        @qd.l
        public final k0 c() {
            return k0.f32098d;
        }

        @qd.l
        public final k0 d() {
            return k0.f32100f;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @d0.d
    public k0() {
    }

    public static boolean j(k0 k0Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            h.f32076b.getClass();
            i10 = h.f32083i;
        }
        return k0Var.i(i10);
    }

    public final boolean d() {
        if (this.f32101a.J() == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return false;
        }
        androidx.compose.runtime.collection.d<p0> dVar = this.f32101a;
        p0[] p0VarArr = dVar.f29587a;
        int iJ = dVar.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            if (q0.a(p0VarArr[i10])) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x005d, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(@qd.l Function1<? super z0, Boolean> function1) {
        f32096b.getClass();
        if (this == f32098d) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (this == f32099e) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (this.f32101a.J() == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return false;
        }
        androidx.compose.runtime.collection.d<p0> dVar = this.f32101a;
        p0[] p0VarArr = dVar.f29587a;
        int iJ = dVar.J();
        boolean z10 = false;
        for (int i10 = 0; i10 < iJ; i10++) {
            p0 p0Var = p0VarArr[i10];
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
            while (true) {
                if (dVar2.J() != 0) {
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
                                        if (function1.invoke((z0) dVarS).booleanValue()) {
                                            z10 = true;
                                            break;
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
            }
        }
        return z10;
    }

    public final boolean f() {
        if (this.f32101a.J() == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return false;
        }
        androidx.compose.runtime.collection.d<p0> dVar = this.f32101a;
        p0[] p0VarArr = dVar.f29587a;
        int iJ = dVar.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            if (q0.b(p0VarArr[i10])) {
                return true;
            }
        }
        return false;
    }

    @qd.l
    public final androidx.compose.runtime.collection.d<p0> g() {
        return this.f32101a;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "use the version the has a FocusDirection", replaceWith = @ReplaceWith(expression = "this.requestFocus()", imports = {}))
    public final void h() {
        h.f32076b.getClass();
        i(h.f32083i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x005d, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(int i10) {
        f32096b.getClass();
        if (this == f32098d) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (this == f32099e) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (this.f32101a.J() == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return false;
        }
        androidx.compose.runtime.collection.d<p0> dVar = this.f32101a;
        p0[] p0VarArr = dVar.f29587a;
        int iJ = dVar.J();
        boolean z10 = false;
        for (int i11 = 0; i11 < iJ; i11++) {
            p0 p0Var = p0VarArr[i11];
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
            while (true) {
                if (dVar2.J() != 0) {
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
                                        if (((z0) dVarS).n6(i10)) {
                                            z10 = true;
                                            break;
                                        }
                                    } else if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                        int i12 = 0;
                                        for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                            if ((dVarJc.Eb() & 1024) != 0) {
                                                i12++;
                                                if (i12 == 1) {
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
                                        if (i12 == 1) {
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
        }
        return z10;
    }

    public final boolean k() {
        if (this.f32101a.J() == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return false;
        }
        androidx.compose.runtime.collection.d<p0> dVar = this.f32101a;
        p0[] p0VarArr = dVar.f29587a;
        int iJ = dVar.J();
        boolean z10 = false;
        for (int i10 = 0; i10 < iJ; i10++) {
            z10 = q0.e(p0VarArr[i10]) || z10;
        }
        return z10;
    }

    public final boolean l() {
        if (this.f32101a.J() == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return false;
        }
        androidx.compose.runtime.collection.d<p0> dVar = this.f32101a;
        p0[] p0VarArr = dVar.f29587a;
        int iJ = dVar.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            if (q0.f(p0VarArr[i10])) {
                return true;
            }
        }
        return false;
    }
}