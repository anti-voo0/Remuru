package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;

/* JADX INFO: compiled from: MovableContent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u001a-\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a?\u0010\b\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002\"\u0004\b\u0000\u0010\u00062\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002H\u0007¢\u0006\u0004\b\b\u0010\t\u001aQ\u0010\r\u001a\u0019\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\u0002\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u000b2\u001d\u0010\u0003\u001a\u0019\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\u0002H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001ac\u0010\u0011\u001a\u001f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0002\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u000b\"\u0004\b\u0002\u0010\u000f2#\u0010\u0003\u001a\u001f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001au\u0010\u0015\u001a%\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0002\b\u0002\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u000b\"\u0004\b\u0002\u0010\u000f\"\u0004\b\u0003\u0010\u00132)\u0010\u0003\u001a%\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0002\b\u0002H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aI\u0010\u0019\u001a\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002¢\u0006\u0002\b\u0018\"\u0004\b\u0000\u0010\u00172\u001c\u0010\u0003\u001a\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0004\b\u0019\u0010\t\u001a[\u0010\u001a\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\u0002¢\u0006\u0002\b\u0018\"\u0004\b\u0000\u0010\u0017\"\u0004\b\u0001\u0010\u00062\"\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\u0002¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u000e\u001am\u0010\u001b\u001a$\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0002¢\u0006\u0002\b\u0018\"\u0004\b\u0000\u0010\u0017\"\u0004\b\u0001\u0010\n\"\u0004\b\u0002\u0010\u000b2(\u0010\u0003\u001a$\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0002¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u0012\u001a\u007f\u0010\u001c\u001a*\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0002\b\u0002¢\u0006\u0002\b\u0018\"\u0004\b\u0000\u0010\u0017\"\u0004\b\u0001\u0010\n\"\u0004\b\u0002\u0010\u000b\"\u0004\b\u0003\u0010\u000f2.\u0010\u0003\u001a*\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0002\b\u0002¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0004\b\u001c\u0010\u0016\"\u0014\u0010 \u001a\u00020\u001d8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "q", "(Lkotlin/jvm/functions/Function2;)Lkotlin/jvm/functions/Function2;", "P", "Lkotlin/Function1;", "r", "(Lkotlin/jvm/functions/Function3;)Lkotlin/jvm/functions/Function3;", "P1", "P2", "Lkotlin/Function2;", "s", "(Lkotlin/jvm/functions/Function4;)Lkotlin/jvm/functions/Function4;", "P3", "Lkotlin/Function3;", "t", "(Lkotlin/jvm/functions/Function5;)Lkotlin/jvm/functions/Function5;", "P4", "Lkotlin/Function4;", "u", "(Lkotlin/jvm/functions/Function6;)Lkotlin/jvm/functions/Function6;", "R", "Lkotlin/ExtensionFunctionType;", "D", "E", "F", "G", "", "a", "I", "movableContentKey", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class t4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f31363a = 126665345;

    /* JADX INFO: compiled from: MovableContent.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements Function3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<h0, Integer, Unit> f31364a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super h0, ? super Integer, Unit> function2) {
            this.f31364a = function2;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 1606, key = -703201834, startOffset = 1593)
        @q
        public final void d(Void r32, h0 h0Var, int i10) {
            if (j0.G()) {
                j0.Q(-703201834, i10, -1, "androidx.compose.runtime.movableContentOf.<anonymous> (MovableContent.kt:39)");
            }
            if (androidx.compose.foundation.s0.a(0, this.f31364a, h0Var)) {
                j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
            d((Void) obj, (h0) obj2, ((Number) obj3).intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 4761, key = 1477386365, startOffset = 4659)
    @q
    public static final Unit A(c4 c4Var, Object obj, Object obj2, Object obj3, h0 h0Var, int i10) {
        int i11;
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? h0Var.M(obj) : h0Var.t0(obj) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? h0Var.M(obj2) : h0Var.t0(obj2) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= (i10 & 512) == 0 ? h0Var.M(obj3) : h0Var.t0(obj3) ? 256 : 128;
        }
        if (h0Var.r((i11 & 1171) != 1170, i11 & 1)) {
            if (j0.G()) {
                j0.Q(1477386365, i11, -1, "androidx.compose.runtime.movableContentOf.<anonymous> (MovableContent.kt:115)");
            }
            h0Var.k0(c4Var, new Triple(obj, obj2, obj3));
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 5865, key = 743481490, startOffset = 5703)
    @q
    public static final Unit B(Function6 function6, Object[] objArr, h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(743481490, i10, -1, "androidx.compose.runtime.movableContentOf.<anonymous> (MovableContent.kt:142)");
        }
        function6.K(objArr[0], objArr[1], objArr[2], objArr[3], h0Var, 0);
        if (j0.G()) {
            j0.P();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 5988, key = -1304803723, startOffset = 5877)
    @q
    public static final Unit C(c4 c4Var, Object obj, Object obj2, Object obj3, Object obj4, h0 h0Var, int i10) {
        int i11;
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? h0Var.M(obj) : h0Var.t0(obj) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? h0Var.M(obj2) : h0Var.t0(obj2) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= (i10 & 512) == 0 ? h0Var.M(obj3) : h0Var.t0(obj3) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? h0Var.M(obj4) : h0Var.t0(obj4) ? 2048 : 1024;
        }
        if (h0Var.r((i11 & 9363) != 9362, i11 & 1)) {
            if (j0.G()) {
                j0.Q(-1304803723, i11, -1, "androidx.compose.runtime.movableContentOf.<anonymous> (MovableContent.kt:146)");
            }
            h0Var.k0(c4Var, new Object[]{obj, obj2, obj3, obj4});
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    @r(scheme = "[0[0]:[_]]")
    @qd.l
    @d0.d
    public static final <R> Function3<R, h0, Integer, Unit> D(@qd.l final Function3<? super R, ? super h0, ? super Integer, Unit> function3) {
        final c4 c4Var = new c4(new androidx.compose.runtime.internal.z(668517896, true, new Function3() { // from class: androidx.compose.runtime.n4
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return t4.H(function3, obj, (h0) obj2, ((Integer) obj3).intValue());
            }
        }));
        return new androidx.compose.runtime.internal.z(-1655274392, true, new Function3() { // from class: androidx.compose.runtime.o4
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return t4.I(c4Var, obj, (h0) obj2, ((Integer) obj3).intValue());
            }
        });
    }

    @qd.l
    @d0.d
    public static final <R, P> Function4<R, P, h0, Integer, Unit> E(@qd.l final Function4<? super R, ? super P, ? super h0, ? super Integer, Unit> function4) {
        final c4 c4Var = new c4(new androidx.compose.runtime.internal.z(-95003188, true, new Function3() { // from class: androidx.compose.runtime.p4
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return t4.J(function4, (Pair) obj, (h0) obj2, ((Integer) obj3).intValue());
            }
        }));
        return new androidx.compose.runtime.internal.z(1349529900, true, new Function4() { // from class: androidx.compose.runtime.q4
            @Override // kotlin.jvm.functions.Function4
            public final Object H(Object obj, Object obj2, Object obj3, Object obj4) {
                return t4.K(c4Var, obj, obj2, (h0) obj3, ((Integer) obj4).intValue());
            }
        });
    }

    @qd.l
    @d0.d
    public static final <R, P1, P2> Function5<R, P1, P2, h0, Integer, Unit> F(@qd.l final Function5<? super R, ? super P1, ? super P2, ? super h0, ? super Integer, Unit> function5) {
        final c4 c4Var = new c4(new androidx.compose.runtime.internal.z(-963896566, true, new Function3() { // from class: androidx.compose.runtime.r4
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return t4.L(function5, (Triple) obj, (h0) obj2, ((Integer) obj3).intValue());
            }
        }));
        return new androidx.compose.runtime.internal.z(2121535275, true, new Function5() { // from class: androidx.compose.runtime.s4
            @Override // kotlin.jvm.functions.Function5
            public final Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return t4.M(c4Var, obj, obj2, obj3, (h0) obj4, ((Integer) obj5).intValue());
            }
        });
    }

    @qd.l
    @d0.d
    public static final <R, P1, P2, P3> Function6<R, P1, P2, P3, h0, Integer, Unit> G(@qd.l final Function6<? super R, ? super P1, ? super P2, ? super P3, ? super h0, ? super Integer, Unit> function6) {
        final c4 c4Var = new c4(new androidx.compose.runtime.internal.z(-346590649, true, new Function3() { // from class: androidx.compose.runtime.f4
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return t4.N(function6, (Object[]) obj, (h0) obj2, ((Integer) obj3).intValue());
            }
        }));
        return new androidx.compose.runtime.internal.z(572330192, true, new Function6() { // from class: androidx.compose.runtime.g4
            @Override // kotlin.jvm.functions.Function6
            public final Object K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                return t4.O(c4Var, obj, obj2, obj3, obj4, (h0) obj5, ((Integer) obj6).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 6919, key = 668517896, startOffset = 6903)
    @q
    public static final Unit H(Function3 function3, Object obj, h0 h0Var, int i10) {
        if ((i10 & 6) == 0) {
            i10 |= (i10 & 8) == 0 ? h0Var.M(obj) : h0Var.t0(obj) ? 4 : 2;
        }
        if (h0Var.r((i10 & 19) != 18, i10 & 1)) {
            if (j0.G()) {
                j0.Q(668517896, i10, -1, "androidx.compose.runtime.movableContentWithReceiverOf.<anonymous> (MovableContent.kt:171)");
            }
            function3.r(obj, h0Var, Integer.valueOf(i10 & 14));
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 6994, key = -1655274392, startOffset = 6932)
    @q
    public static final Unit I(c4 c4Var, Object obj, h0 h0Var, int i10) {
        if ((i10 & 6) == 0) {
            i10 |= (i10 & 8) == 0 ? h0Var.M(obj) : h0Var.t0(obj) ? 4 : 2;
        }
        if (h0Var.r((i10 & 19) != 18, i10 & 1)) {
            if (j0.G()) {
                j0.Q(-1655274392, i10, -1, "androidx.compose.runtime.movableContentWithReceiverOf.<anonymous> (MovableContent.kt:172)");
            }
            h0Var.k0(c4Var, obj);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 7954, key = -95003188, startOffset = 7923)
    @q
    public static final Unit J(Function4 function4, Pair pair, h0 h0Var, int i10) {
        if ((i10 & 6) == 0) {
            i10 |= (i10 & 8) == 0 ? h0Var.M(pair) : h0Var.t0(pair) ? 4 : 2;
        }
        if (h0Var.r((i10 & 19) != 18, i10 & 1)) {
            if (j0.G()) {
                j0.Q(-95003188, i10, -1, "androidx.compose.runtime.movableContentWithReceiverOf.<anonymous> (MovableContent.kt:196)");
            }
            function4.H(pair.e(), pair.f(), h0Var, 0);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 8035, key = 1349529900, startOffset = 7967)
    @q
    public static final Unit K(c4 c4Var, Object obj, Object obj2, h0 h0Var, int i10) {
        int i11;
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? h0Var.M(obj) : h0Var.t0(obj) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? h0Var.M(obj2) : h0Var.t0(obj2) ? 32 : 16;
        }
        if (h0Var.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (j0.G()) {
                j0.Q(1349529900, i11, -1, "androidx.compose.runtime.movableContentWithReceiverOf.<anonymous> (MovableContent.kt:197)");
            }
            h0Var.k0(c4Var, new Pair(obj, obj2));
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 9027, key = -963896566, startOffset = 8986)
    @q
    public static final Unit L(Function5 function5, Triple triple, h0 h0Var, int i10) {
        if ((i10 & 6) == 0) {
            i10 |= (i10 & 8) == 0 ? h0Var.M(triple) : h0Var.t0(triple) ? 4 : 2;
        }
        if (h0Var.r((i10 & 19) != 18, i10 & 1)) {
            if (j0.G()) {
                j0.Q(-963896566, i10, -1, "androidx.compose.runtime.movableContentWithReceiverOf.<anonymous> (MovableContent.kt:221)");
            }
            function5.v(triple.f(), triple.g(), triple.h(), h0Var, 0);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 9127, key = 2121535275, startOffset = 9039)
    @q
    public static final Unit M(c4 c4Var, Object obj, Object obj2, Object obj3, h0 h0Var, int i10) {
        int i11;
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? h0Var.M(obj) : h0Var.t0(obj) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? h0Var.M(obj2) : h0Var.t0(obj2) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= (i10 & 512) == 0 ? h0Var.M(obj3) : h0Var.t0(obj3) ? 256 : 128;
        }
        if (h0Var.r((i11 & 1171) != 1170, i11 & 1)) {
            if (j0.G()) {
                j0.Q(2121535275, i11, -1, "androidx.compose.runtime.movableContentWithReceiverOf.<anonymous> (MovableContent.kt:222)");
            }
            h0Var.k0(c4Var, new Triple(obj, obj2, obj3));
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 10252, key = -346590649, startOffset = 10092)
    @q
    public static final Unit N(Function6 function6, Object[] objArr, h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-346590649, i10, -1, "androidx.compose.runtime.movableContentWithReceiverOf.<anonymous> (MovableContent.kt:248)");
        }
        function6.K(objArr[0], objArr[1], objArr[2], objArr[3], h0Var, 0);
        if (j0.G()) {
            j0.P();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 10373, key = 572330192, startOffset = 10264)
    @q
    public static final Unit O(c4 c4Var, Object obj, Object obj2, Object obj3, Object obj4, h0 h0Var, int i10) {
        int i11;
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? h0Var.M(obj) : h0Var.t0(obj) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? h0Var.M(obj2) : h0Var.t0(obj2) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= (i10 & 512) == 0 ? h0Var.M(obj3) : h0Var.t0(obj3) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? h0Var.M(obj4) : h0Var.t0(obj4) ? 2048 : 1024;
        }
        if (h0Var.r((i11 & 9363) != 9362, i11 & 1)) {
            if (j0.G()) {
                j0.Q(572330192, i11, -1, "androidx.compose.runtime.movableContentWithReceiverOf.<anonymous> (MovableContent.kt:252)");
            }
            h0Var.k0(c4Var, new Object[]{obj, obj2, obj3, obj4});
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    @qd.l
    @d0.d
    public static final Function2<h0, Integer, Unit> q(@qd.l Function2<? super h0, ? super Integer, Unit> function2) {
        final c4 c4Var = new c4(new androidx.compose.runtime.internal.z(-703201834, true, new a(function2)));
        return new androidx.compose.runtime.internal.z(-328108779, true, new Function2() { // from class: androidx.compose.runtime.e4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return t4.v(c4Var, (h0) obj, ((Integer) obj2).intValue());
            }
        });
    }

    @qd.l
    @d0.d
    public static final <P> Function3<P, h0, Integer, Unit> r(@qd.l Function3<? super P, ? super h0, ? super Integer, Unit> function3) {
        final c4 c4Var = new c4(function3);
        return new androidx.compose.runtime.internal.z(1032736913, true, new Function3() { // from class: androidx.compose.runtime.h4
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return t4.w(c4Var, obj, (h0) obj2, ((Integer) obj3).intValue());
            }
        });
    }

    @qd.l
    @d0.d
    public static final <P1, P2> Function4<P1, P2, h0, Integer, Unit> s(@qd.l final Function4<? super P1, ? super P2, ? super h0, ? super Integer, Unit> function4) {
        final c4 c4Var = new c4(new androidx.compose.runtime.internal.z(561467799, true, new Function3() { // from class: androidx.compose.runtime.i4
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return t4.x(function4, (Pair) obj, (h0) obj2, ((Integer) obj3).intValue());
            }
        }));
        return new androidx.compose.runtime.internal.z(-525773808, true, new Function4() { // from class: androidx.compose.runtime.j4
            @Override // kotlin.jvm.functions.Function4
            public final Object H(Object obj, Object obj2, Object obj3, Object obj4) {
                return t4.y(c4Var, obj, obj2, (h0) obj3, ((Integer) obj4).intValue());
            }
        });
    }

    @qd.l
    @d0.d
    public static final <P1, P2, P3> Function5<P1, P2, P3, h0, Integer, Unit> t(@qd.l final Function5<? super P1, ? super P2, ? super P3, ? super h0, ? super Integer, Unit> function5) {
        final c4 c4Var = new c4(new androidx.compose.runtime.internal.z(-846116651, true, new Function3() { // from class: androidx.compose.runtime.d4
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return t4.z(function5, (Triple) obj, (h0) obj2, ((Integer) obj3).intValue());
            }
        }));
        return new androidx.compose.runtime.internal.z(1477386365, true, new Function5() { // from class: androidx.compose.runtime.k4
            @Override // kotlin.jvm.functions.Function5
            public final Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return t4.A(c4Var, obj, obj2, obj3, (h0) obj4, ((Integer) obj5).intValue());
            }
        });
    }

    @qd.l
    @d0.d
    public static final <P1, P2, P3, P4> Function6<P1, P2, P3, P4, h0, Integer, Unit> u(@qd.l final Function6<? super P1, ? super P2, ? super P3, ? super P4, ? super h0, ? super Integer, Unit> function6) {
        final c4 c4Var = new c4(new androidx.compose.runtime.internal.z(743481490, true, new Function3() { // from class: androidx.compose.runtime.l4
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return t4.B(function6, (Object[]) obj, (h0) obj2, ((Integer) obj3).intValue());
            }
        }));
        return new androidx.compose.runtime.internal.z(-1304803723, true, new Function6() { // from class: androidx.compose.runtime.m4
            @Override // kotlin.jvm.functions.Function6
            public final Object K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                return t4.C(c4Var, obj, obj2, obj3, obj4, (h0) obj5, ((Integer) obj6).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 1681, key = -328108779, startOffset = 1619)
    @q
    public static final Unit v(c4 c4Var, h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (j0.G()) {
                j0.Q(-328108779, i10, -1, "androidx.compose.runtime.movableContentOf.<anonymous> (MovableContent.kt:40)");
            }
            h0Var.k0(c4Var, null);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 2637, key = 1032736913, startOffset = 2577)
    @q
    public static final Unit w(c4 c4Var, Object obj, h0 h0Var, int i10) {
        if ((i10 & 6) == 0) {
            i10 |= (i10 & 8) == 0 ? h0Var.M(obj) : h0Var.t0(obj) ? 4 : 2;
        }
        if (h0Var.r((i10 & 19) != 18, i10 & 1)) {
            if (j0.G()) {
                j0.Q(1032736913, i10, -1, "androidx.compose.runtime.movableContentOf.<anonymous> (MovableContent.kt:63)");
            }
            h0Var.k0(c4Var, obj);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 3580, key = 561467799, startOffset = 3548)
    @q
    public static final Unit x(Function4 function4, Pair pair, h0 h0Var, int i10) {
        if ((i10 & 6) == 0) {
            i10 |= (i10 & 8) == 0 ? h0Var.M(pair) : h0Var.t0(pair) ? 4 : 2;
        }
        if (h0Var.r((i10 & 19) != 18, i10 & 1)) {
            if (j0.G()) {
                j0.Q(561467799, i10, -1, "androidx.compose.runtime.movableContentOf.<anonymous> (MovableContent.kt:87)");
            }
            function4.H(pair.e(), pair.f(), h0Var, 0);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 3668, key = -525773808, startOffset = 3592)
    @q
    public static final Unit y(c4 c4Var, Object obj, Object obj2, h0 h0Var, int i10) {
        int i11;
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? h0Var.M(obj) : h0Var.t0(obj) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? h0Var.M(obj2) : h0Var.t0(obj2) ? 32 : 16;
        }
        if (h0Var.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (j0.G()) {
                j0.Q(-525773808, i11, -1, "androidx.compose.runtime.movableContentOf.<anonymous> (MovableContent.kt:88)");
            }
            h0Var.k0(c4Var, new Pair(obj, obj2));
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 4647, key = -846116651, startOffset = 4605)
    @q
    public static final Unit z(Function5 function5, Triple triple, h0 h0Var, int i10) {
        if ((i10 & 6) == 0) {
            i10 |= (i10 & 8) == 0 ? h0Var.M(triple) : h0Var.t0(triple) ? 4 : 2;
        }
        if (h0Var.r((i10 & 19) != 18, i10 & 1)) {
            if (j0.G()) {
                j0.Q(-846116651, i10, -1, "androidx.compose.runtime.movableContentOf.<anonymous> (MovableContent.kt:113)");
            }
            function5.v(triple.f(), triple.g(), triple.h(), h0Var, 0);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }
}