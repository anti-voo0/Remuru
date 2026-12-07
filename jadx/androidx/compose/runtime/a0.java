package androidx.compose.runtime;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.PublishedApi;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Composables.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0013\b\u0004\u0010\u0003\u001a\r\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0002\b\u0002H\u0087\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a5\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0013\b\u0004\u0010\u0003\u001a\r\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0002\b\u0002H\u0087\b¢\u0006\u0004\b\b\u0010\t\u001a?\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00062\u0013\b\u0004\u0010\u0003\u001a\r\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0002\b\u0002H\u0087\b¢\u0006\u0004\b\u000b\u0010\f\u001aI\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00062\u0013\b\u0004\u0010\u0003\u001a\r\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0002\b\u0002H\u0087\b¢\u0006\u0004\b\u000e\u0010\u000f\u001aC\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0016\u0010\u0011\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u0010\"\u0004\u0018\u00010\u00062\u0013\b\u0004\u0010\u0003\u001a\r\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0002\b\u0002H\u0087\b¢\u0006\u0004\b\u0012\u0010\u0013\u001aA\u0010\u0016\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0016\u0010\u0011\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u0010\"\u0004\u0018\u00010\u00062\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0002\b\u0014H\u0087\b¢\u0006\u0004\b\u0016\u0010\u0017\u001a-\u0010\u001b\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\u00190\u0001¢\u0006\u0002\b\u0014H\u0087\b¢\u0006\u0004\b\u001b\u0010\u001c\u001a-\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0013\b\u0004\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\u00190\u0001¢\u0006\u0002\b\u0014H\u0087\b¢\u0006\u0004\b\u001f\u0010 \u001a^\u0010(\u001a\u00020\u0019\"\b\b\u0000\u0010\u0000*\u00020\u0006\"\u000e\b\u0001\u0010\"\u0018\u0001*\u0006\u0012\u0002\b\u00030!2\u000e\b\b\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010'\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000%\u0012\u0004\u0012\u00020\u00190$¢\u0006\u0002\b\u0002¢\u0006\u0002\b&H\u0087\b¢\u0006\u0004\b(\u0010)\u001a^\u0010*\u001a\u00020\u0019\"\b\b\u0000\u0010\u0000*\u00020\u0006\"\u000e\b\u0001\u0010\"\u0018\u0001*\u0006\u0012\u0002\b\u00030!2\u000e\b\b\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010'\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000%\u0012\u0004\u0012\u00020\u00190$¢\u0006\u0002\b\u0002¢\u0006\u0002\b&H\u0087\b¢\u0006\u0004\b*\u0010)\u001as\u0010+\u001a\u00020\u0019\"\n\b\u0000\u0010\u0000*\u0004\u0018\u00010\u0006\"\u000e\b\u0001\u0010\"\u0018\u0001*\u0006\u0012\u0002\b\u00030!2\u000e\b\b\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010'\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000%\u0012\u0004\u0012\u00020\u00190$¢\u0006\u0002\b\u0002¢\u0006\u0002\b&2\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\u00190\u0001¢\u0006\u0002\b\u0014H\u0087\b¢\u0006\u0004\b+\u0010,\u001as\u0010-\u001a\u00020\u0019\"\n\b\u0000\u0010\u0000*\u0004\u0018\u00010\u0006\"\u000e\b\u0001\u0010\"\u0018\u0001*\u0006\u0012\u0002\b\u00030!2\u000e\b\b\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010'\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000%\u0012\u0004\u0012\u00020\u00190$¢\u0006\u0002\b\u0002¢\u0006\u0002\b&2\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\u00190\u0001¢\u0006\u0002\b\u0014H\u0087\b¢\u0006\u0004\b-\u0010,\u001a\u0093\u0001\u00100\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u0000\"\u000e\b\u0001\u0010\"\u0018\u0001*\u0006\u0012\u0002\b\u00030!2\u000e\b\b\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010'\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000%\u0012\u0004\u0012\u00020\u00190$¢\u0006\u0002\b\u0002¢\u0006\u0002\b&2$\b\b\u0010/\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000.\u0012\u0004\u0012\u00020\u00190$¢\u0006\u0002\b\u0014¢\u0006\u0002\b&2\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\u00190\u0001¢\u0006\u0002\b\u0014H\u0087\b¢\u0006\u0004\b0\u00101\u001a\u0093\u0001\u00102\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u0000\"\u000e\b\u0001\u0010\"\u0018\u0001*\u0006\u0012\u0002\b\u00030!2\u000e\b\b\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010'\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000%\u0012\u0004\u0012\u00020\u00190$¢\u0006\u0002\b\u0002¢\u0006\u0002\b&2$\b\b\u0010/\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000.\u0012\u0004\u0012\u00020\u00190$¢\u0006\u0002\b\u0014¢\u0006\u0002\b&2\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\u00190\u0001¢\u0006\u0002\b\u0014H\u0087\b¢\u0006\u0004\b2\u00101\u001a\u000f\u00103\u001a\u00020\u0019H\u0001¢\u0006\u0004\b3\u00104\u001a\u000f\u00106\u001a\u000205H\u0007¢\u0006\u0004\b6\u00107\"\u0011\u0010;\u001a\u0002088G¢\u0006\u0006\u001a\u0004\b9\u0010:\"\u001a\u0010?\u001a\u0002058GX\u0087\u0004¢\u0006\f\u0012\u0004\b=\u0010>\u001a\u0004\b<\u00107\"\u0011\u0010C\u001a\u00020@8G¢\u0006\u0006\u001a\u0004\bA\u0010B\"\u0017\u0010H\u001a\u00020D8G¢\u0006\f\u0012\u0004\bG\u0010>\u001a\u0004\bE\u0010F\"\u001a\u0010M\u001a\u00020I8GX\u0087\u0004¢\u0006\f\u0012\u0004\bL\u0010>\u001a\u0004\bJ\u0010K\"\u0015\u0010R\u001a\u00060Nj\u0002`O8G¢\u0006\u0006\u001a\u0004\bP\u0010Q¨\u0006S"}, d2 = {"T", "Lkotlin/Function0;", "Landroidx/compose/runtime/p1;", "calculation", "w", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;", "", "key1", "v", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;", "key2", "u", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;", "key3", "t", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;", "", "keys", "x", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;", "Landroidx/compose/runtime/q;", "block", "s", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;", "key", "", "content", "g", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "", "active", "h", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/runtime/h;", "E", "factory", "Lkotlin/Function1;", "Landroidx/compose/runtime/q9;", "Lkotlin/ExtensionFunctionType;", "update", "a", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V", "d", "b", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "e", "Landroidx/compose/runtime/t7;", "skippableUpdate", "c", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "f", "r", "()V", "Landroidx/compose/runtime/m0;", "y", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/m0;", "Landroidx/compose/runtime/h0;", "i", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/h0;", "currentComposer", "m", "n", "(Landroidx/compose/runtime/h0;I)V", "currentCompositionContext", "Landroidx/compose/runtime/k6;", "q", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/k6;", "currentRecomposeScope", "Landroidx/compose/runtime/t0;", "o", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/t0;", "p", "currentCompositionLocalContext", "", "j", "(Landroidx/compose/runtime/h0;I)I", "k", "currentCompositeKeyHash", "", "Landroidx/compose/runtime/CompositeKeyHashCode;", "l", "(Landroidx/compose/runtime/h0;I)J", "currentCompositeKeyHashCode", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,520:1\n1047#2,6:521\n1047#2,6:527\n1047#2,6:533\n1047#2,6:539\n1047#2,6:545\n*S KotlinDebug\n*F\n+ 1 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n25#1:521,6\n36#1:527,6\n50#1:533,6\n68#1:539,6\n88#1:545,6\n*E\n"})
public final class a0 {
    @androidx.compose.runtime.internal.k0(endOffset = 12026, key = 1886828752, startOffset = 11586)
    @q
    public static final <T, E extends h<?>> void a(Function0<? extends T> function0, Function1<? super q9<T>, Unit> function1, h0 h0Var, int i10) {
        h0Var.getClass();
        Intrinsics.P();
        throw null;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 14756, key = -1291542257, startOffset = 14264)
    @r(scheme = "[0[0]]")
    @q
    public static final <T, E extends h<?>> void b(Function0<? extends T> function0, Function1<? super q9<T>, Unit> function1, Function2<? super h0, ? super Integer, Unit> function2, h0 h0Var, int i10) {
        h0Var.getClass();
        Intrinsics.P();
        throw null;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 18183, key = 417406607, startOffset = 17469)
    @r(scheme = "[0[0][0]]")
    @q
    public static final <T, E extends h<?>> void c(Function0<? extends T> function0, Function1<? super q9<T>, Unit> function1, Function3<? super t7<T>, ? super h0, ? super Integer, Unit> function3, Function2<? super h0, ? super Integer, Unit> function2, h0 h0Var, int i10) {
        h0Var.getClass();
        Intrinsics.P();
        throw null;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 13311, key = 1405779621, startOffset = 12855)
    @q
    public static final <T, E extends h<?>> void d(Function0<? extends T> function0, Function1<? super q9<T>, Unit> function1, h0 h0Var, int i10) {
        h0Var.getClass();
        Intrinsics.P();
        throw null;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 16228, key = -553112988, startOffset = 15720)
    @r(scheme = "[0[0]]")
    @q
    public static final <T, E extends h<?>> void e(Function0<? extends T> function0, Function1<? super q9<T>, Unit> function1, Function2<? super h0, ? super Integer, Unit> function2, h0 h0Var, int i10) {
        h0Var.getClass();
        Intrinsics.P();
        throw null;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 20165, key = 797944676, startOffset = 19435)
    @r(scheme = "[0[0][0]]")
    @q
    public static final <T, E extends h<?>> void f(Function0<? extends T> function0, Function1<? super q9<T>, Unit> function1, Function3<? super t7<T>, ? super h0, ? super Integer, Unit> function3, Function2<? super h0, ? super Integer, Unit> function2, h0 h0Var, int i10) {
        h0Var.getClass();
        Intrinsics.P();
        throw null;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 5536, key = 1800201264, startOffset = 5362)
    @q
    public static final void g(@qd.m Object obj, @qd.l Function2<? super h0, ? super Integer, Unit> function2, @qd.m h0 h0Var, int i10) {
        h0Var.B(207, obj);
        function2.invoke(h0Var, Integer.valueOf((i10 >> 3) & 14));
        h0Var.p0();
    }

    @androidx.compose.runtime.internal.k0(endOffset = 6897, key = 1991829300, startOffset = 6530)
    @r(scheme = "[0[0]]")
    @q
    public static final void h(boolean z10, @qd.l Function2<? super h0, ? super Integer, Unit> function2, @qd.m h0 h0Var, int i10) {
        h0Var.B(207, Boolean.valueOf(z10));
        boolean zP = h0Var.P(z10);
        if (z10) {
            function2.invoke(h0Var, Integer.valueOf((i10 >> 3) & 14));
        } else {
            h0Var.m(zP);
        }
        h0Var.p0();
    }

    @androidx.compose.runtime.internal.k0(endOffset = 7695, key = -554250212, startOffset = 7577)
    @qd.l
    @JvmName(name = "getCurrentComposer")
    @j6
    @q
    public static final h0 i(@qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-554250212, i10, -1, "androidx.compose.runtime.<get-currentComposer> (Composables.kt:191)");
        }
        throw new NotImplementedError("Implemented as an intrinsic");
    }

    @androidx.compose.runtime.internal.k0(endOffset = 9930, key = 524444915, startOffset = 9807)
    @q
    @JvmName(name = "getCurrentCompositeKeyHash")
    public static final int j(@qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(524444915, i10, -1, "androidx.compose.runtime.<get-currentCompositeKeyHash> (Composables.kt:252)");
        }
        int iD0 = h0Var.D0();
        if (j0.G()) {
            j0.P();
        }
        return iD0;
    }

    @Deprecated(message = "Prefer the higher-precision currentCompositeKeyHashCode", replaceWith = @ReplaceWith(expression = "currentCompositeKeyHashCode", imports = {}))
    public static /* synthetic */ void k(h0 h0Var, int i10) {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 10768, key = -168259424, startOffset = 10640)
    @q
    @JvmName(name = "getCurrentCompositeKeyHashCode")
    public static final long l(@qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-168259424, i10, -1, "androidx.compose.runtime.<get-currentCompositeKeyHashCode> (Composables.kt:268)");
        }
        long jQ = h0Var.q();
        if (j0.G()) {
            j0.P();
        }
        return jQ;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 8087, key = 1645225943, startOffset = 7970)
    @qd.l
    @JvmName(name = "getCurrentCompositionContext")
    @j6
    @qd.p
    @q
    public static final m0 m(@qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(1645225943, i10, -1, "androidx.compose.runtime.<get-currentCompositionContext> (Composables.kt:206)");
        }
        j1 j1VarI = h0Var.i();
        Intrinsics.n(j1VarI, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
        m0 m0VarN = ((p0) j1VarI).N();
        if (j0.G()) {
            j0.P();
        }
        return m0VarN;
    }

    @c3
    public static /* synthetic */ void n(h0 h0Var, int i10) {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 9144, key = -43352356, startOffset = 9038)
    @qd.l
    @JvmName(name = "getCurrentCompositionLocalContext")
    @q
    public static final t0 o(@qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-43352356, i10, -1, "androidx.compose.runtime.<get-currentCompositionLocalContext> (Composables.kt:231)");
        }
        t0 t0Var = new t0(h0Var.K().j());
        if (j0.G()) {
            j0.P();
        }
        return t0Var;
    }

    public static /* synthetic */ void p(h0 h0Var, int i10) {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 8554, key = 394957799, startOffset = 8312)
    @qd.l
    @JvmName(name = "getCurrentRecomposeScope")
    @j6
    @q
    public static final k6 q(@qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(394957799, i10, -1, "androidx.compose.runtime.<get-currentRecomposeScope> (Composables.kt:216)");
        }
        k6 k6VarO0 = h0Var.o0();
        if (k6VarO0 == null) {
            throw new IllegalStateException("no recompose scope found");
        }
        h0Var.I(k6VarO0);
        if (j0.G()) {
            j0.P();
        }
        return k6VarO0;
    }

    @PublishedApi
    public static final void r() {
        throw new IllegalStateException("Invalid applier");
    }

    @androidx.compose.runtime.internal.k0(endOffset = 4839, key = 1839058670, startOffset = 4727)
    @r(scheme = "[0[0]]")
    @q
    public static final <T> T s(@qd.l Object[] objArr, @qd.l Function2<? super h0, ? super Integer, ? extends T> function2, @qd.m h0 h0Var, int i10) {
        return function2.invoke(h0Var, Integer.valueOf((i10 >> 3) & 14));
    }

    @androidx.compose.runtime.internal.k0(endOffset = 2494, key = 1618982084, startOffset = 2167)
    @q
    public static final <T> T t(@qd.m Object obj, @qd.m Object obj2, @qd.m Object obj3, @qd.l Function0<? extends T> function0, @qd.m h0 h0Var, int i10) {
        boolean zM = h0Var.M(obj) | h0Var.M(obj2) | h0Var.M(obj3);
        T t10 = (T) h0Var.r0();
        if (!zM && t10 != h0.f30440a.a()) {
            return t10;
        }
        T tInvoke = function0.invoke();
        h0Var.h0(tInvoke);
        return tInvoke;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 1914, key = 511388516, startOffset = 1660)
    @q
    public static final <T> T u(@qd.m Object obj, @qd.m Object obj2, @qd.l Function0<? extends T> function0, @qd.m h0 h0Var, int i10) {
        boolean zM = h0Var.M(obj) | h0Var.M(obj2);
        T t10 = (T) h0Var.r0();
        if (!zM && t10 != h0.f30440a.a()) {
            return t10;
        }
        T tInvoke = function0.invoke();
        h0Var.h0(tInvoke);
        return tInvoke;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 1411, key = 1157296644, startOffset = 1229)
    @q
    public static final <T> T v(@qd.m Object obj, @qd.l Function0<? extends T> function0, @qd.m h0 h0Var, int i10) {
        boolean zM = h0Var.M(obj);
        T t10 = (T) h0Var.r0();
        if (!zM && t10 != h0.f30440a.a()) {
            return t10;
        }
        T tInvoke = function0.invoke();
        h0Var.h0(tInvoke);
        return tInvoke;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 992, key = -492369756, startOffset = 866)
    @q
    public static final <T> T w(@qd.l Function0<? extends T> function0, @qd.m h0 h0Var, int i10) {
        T t10 = (T) h0Var.r0();
        if (t10 != h0.f30440a.a()) {
            return t10;
        }
        T tInvoke = function0.invoke();
        h0Var.h0(tInvoke);
        return tInvoke;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 3009, key = -568225417, startOffset = 2746)
    @q
    public static final <T> T x(@qd.l Object[] objArr, @qd.l Function0<? extends T> function0, @qd.m h0 h0Var, int i10) {
        boolean zM = false;
        for (Object obj : objArr) {
            zM |= h0Var.M(obj);
        }
        T t10 = (T) h0Var.r0();
        if (!zM && t10 != h0.f30440a.a()) {
            return t10;
        }
        T tInvoke = function0.invoke();
        h0Var.h0(tInvoke);
        return tInvoke;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 20710, key = -1165786124, startOffset = 20612)
    @qd.l
    @q
    public static final m0 y(@qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-1165786124, i10, -1, "androidx.compose.runtime.rememberCompositionContext (Composables.kt:516)");
        }
        m0 m0VarK = h0Var.K();
        if (j0.G()) {
            j0.P();
        }
        return m0VarK;
    }
}