package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.q;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y8;
import androidx.compose.ui.text.f;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TransformedTextFieldState.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0001\u0018\u0000 v2\u00020\u0001:\u0002PNB3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\r¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\r¢\u0006\u0004\b&\u0010%J1\u0010,\u001a\u00020\r2\u0006\u0010!\u001a\u00020 2\u0006\u0010'\u001a\u00020\u00162\b\b\u0002\u0010)\u001a\u00020(2\b\b\u0002\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J3\u0010/\u001a\u00020\r2\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010.\u001a\u00020*2\b\b\u0002\u0010)\u001a\u00020(2\b\b\u0002\u0010+\u001a\u00020*¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\r¢\u0006\u0004\b1\u0010%J\r\u00102\u001a\u00020\r¢\u0006\u0004\b2\u0010%J\r\u00103\u001a\u00020\r¢\u0006\u0004\b3\u0010%J\r\u00104\u001a\u00020\r¢\u0006\u0004\b4\u0010%J3\u00108\u001a\u00020\r2\b\b\u0002\u0010+\u001a\u00020*2\u0017\u00107\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r05¢\u0006\u0002\b6H\u0086\b¢\u0006\u0004\b8\u00109J\u0015\u0010;\u001a\u00020\u00162\u0006\u0010:\u001a\u00020\u0012¢\u0006\u0004\b;\u0010<J\u0015\u0010=\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u0016¢\u0006\u0004\b=\u0010>J\u0015\u0010?\u001a\u00020\u00162\u0006\u0010:\u001a\u00020\u0012¢\u0006\u0004\b?\u0010<J\u0015\u0010@\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u0016¢\u0006\u0004\b@\u0010>J\u0018\u0010D\u001a\u00020C2\u0006\u0010B\u001a\u00020AH\u0086@¢\u0006\u0004\bD\u0010EJ\u001a\u0010G\u001a\u00020*2\b\u0010F\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0012H\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bL\u0010MR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u001e\u0010Z\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010W\u0018\u00010V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001e\u0010\\\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010W\u0018\u00010V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010YR+\u0010e\u001a\u00020]2\u0006\u0010^\u001a\u00020]8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u0011\u0010i\u001a\u00020f8F¢\u0006\u0006\u001a\u0004\bg\u0010hR\u0013\u0010l\u001a\u0004\u0018\u00010\u00168F¢\u0006\u0006\u001a\u0004\bj\u0010kR\u0011\u0010o\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\bm\u0010nR\u0011\u0010q\u001a\u00020f8F¢\u0006\u0006\u001a\u0004\bp\u0010hR\u0011\u0010s\u001a\u00020f8F¢\u0006\u0006\u001a\u0004\br\u0010hR\u0011\u0010u\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\bt\u0010n¨\u0006w"}, d2 = {"Landroidx/compose/foundation/text/input/internal/n7;", "", "Landroidx/compose/foundation/text/input/q;", "textFieldState", "Landroidx/compose/foundation/text/input/c;", "inputTransformation", "Landroidx/compose/foundation/text/input/internal/s;", "codepointTransformation", "Landroidx/compose/foundation/text/input/h;", "outputTransformation", "<init>", "(Landroidx/compose/foundation/text/input/q;Landroidx/compose/foundation/text/input/c;Landroidx/compose/foundation/text/input/internal/s;Landroidx/compose/foundation/text/input/h;)V", "Landroidx/compose/foundation/text/input/k;", "", "T", "(Landroidx/compose/foundation/text/input/k;)V", "S", "(Landroidx/compose/foundation/text/input/c;)V", "", "transformedOffset", "G", "(I)V", "Landroidx/compose/ui/text/t4;", "transformedRange", "O", "(J)V", "untransformedRange", "P", "Landroidx/compose/foundation/text/input/t;", "type", "x", "(IJ)V", "", "newText", "I", "(Ljava/lang/CharSequence;)V", "N", "()V", "o", "range", "Landroidx/compose/foundation/text/input/internal/undo/c;", "undoBehavior", "", "restartImeIfContentChanges", "L", "(Ljava/lang/CharSequence;JLandroidx/compose/foundation/text/input/internal/undo/c;Z)V", "clearComposition", "J", "(Ljava/lang/CharSequence;ZLandroidx/compose/foundation/text/input/internal/undo/c;Z)V", "l", "k", "R", "H", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "p", "(ZLkotlin/jvm/functions/Function1;)V", "offset", "C", "(I)J", "D", "(J)J", "z", "A", "Landroidx/compose/foundation/text/input/q$a;", "notifyImeListener", "", "m", "(Landroidx/compose/foundation/text/input/q$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/foundation/text/input/q;", "b", "Landroidx/compose/foundation/text/input/c;", "c", "Landroidx/compose/foundation/text/input/internal/s;", "d", "Landroidx/compose/foundation/text/input/h;", "Landroidx/compose/runtime/d9;", "Landroidx/compose/foundation/text/input/internal/n7$b;", "e", "Landroidx/compose/runtime/d9;", "outputTransformedText", "f", "codepointTransformedText", "Landroidx/compose/foundation/text/input/internal/u4;", "<set-?>", "g", "Landroidx/compose/runtime/e5;", "s", "()Landroidx/compose/foundation/text/input/internal/u4;", "Q", "(Landroidx/compose/foundation/text/input/internal/u4;)V", "selectionWedgeAffinity", "Landroidx/compose/foundation/text/input/m;", "u", "()Landroidx/compose/foundation/text/input/m;", "untransformedText", "t", "()Landroidx/compose/ui/text/t4;", "untransformedComposition", "v", "()Z", "userCommit", "r", "outputText", "w", "visualText", "y", "isTransformed", "h", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransformedTextFieldState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,768:1\n85#2:769\n117#2,2:770\n280#3,16:772\n280#3,16:788\n280#3,16:804\n280#3,16:820\n280#3,16:836\n286#3,10:852\n286#3,10:862\n280#3,16:872\n280#3,16:888\n280#3,16:904\n1#4:920\n351#5,11:921\n*S KotlinDebug\n*F\n+ 1 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldState\n*L\n192#1:769\n192#1:770,2\n216#1:772,16\n223#1:788,16\n230#1:804,16\n238#1:820,16\n242#1:836,16\n263#1:852,10\n282#1:862,10\n301#1:872,16\n308#1:888,16\n337#1:904,16\n474#1:921,11\n*E\n"})
public final class n7 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final a f14115h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f14116i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.text.input.q f14117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private androidx.compose.foundation.text.input.c f14118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final s f14119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.text.input.h f14120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final d9<b> f14121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final d9<b> f14122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f14123g;

    /* JADX INFO: compiled from: TransformedTextFieldState.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\bH\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/text/input/internal/n7$a;", "", "<init>", "()V", "Landroidx/compose/foundation/text/input/m;", "untransformedValue", "Landroidx/compose/foundation/text/input/h;", "outputTransformation", "Landroidx/compose/foundation/text/input/internal/u4;", "wedgeAffinity", "Landroidx/compose/foundation/text/input/internal/n7$b;", "e", "(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/h;Landroidx/compose/foundation/text/input/internal/u4;)Landroidx/compose/foundation/text/input/internal/n7$b;", "Landroidx/compose/foundation/text/input/internal/s;", "codepointTransformation", "f", "(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/s;Landroidx/compose/foundation/text/input/internal/u4;)Landroidx/compose/foundation/text/input/internal/n7$b;", "Landroidx/compose/ui/text/t4;", "range", "Landroidx/compose/foundation/text/input/internal/n4;", "mapping", "selectionWedgeAffinity", "h", "(JLandroidx/compose/foundation/text/input/internal/n4;Landroidx/compose/foundation/text/input/internal/u4;)J", "g", "(JLandroidx/compose/foundation/text/input/internal/n4;)J", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTransformedTextFieldState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldState$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,768:1\n1#2:769\n*E\n"})
    private static final class a {

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.n7$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TransformedTextFieldState.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final /* synthetic */ class C0118a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f14124a;

            static {
                int[] iArr = new int[p7.values().length];
                try {
                    iArr[p7.Start.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p7.End.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f14124a = iArr;
            }
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final b e(androidx.compose.foundation.text.input.m mVar, androidx.compose.foundation.text.input.h hVar, u4 u4Var) {
            List<f.e<f.a>> list;
            n4 n4Var = new n4();
            androidx.compose.foundation.text.input.k kVar = new androidx.compose.foundation.text.input.k(mVar, null, null, n4Var, 6, null);
            kVar.I(true);
            hVar.a(kVar);
            kVar.I(false);
            List<f.e<f.a>> listV = kVar.v();
            if (kVar.l().a() == 0 && ((list = listV) == null || list.isEmpty())) {
                return null;
            }
            long jH = h(mVar.h(), n4Var, u4Var);
            androidx.compose.ui.text.t4 t4VarD = mVar.d();
            return new b(androidx.compose.foundation.text.input.k.R(kVar, jH, t4VarD != null ? androidx.compose.ui.text.t4.b(n7.f14115h.h(t4VarD.r(), n4Var, u4Var)) : null, null, listV, 4, null), n4Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final b f(androidx.compose.foundation.text.input.m mVar, s sVar, u4 u4Var) {
            n4 n4Var = new n4();
            CharSequence charSequenceB = t.b(mVar, sVar, n4Var);
            androidx.compose.ui.text.t4 t4VarB = null;
            if (charSequenceB == mVar) {
                return null;
            }
            long jH = h(mVar.h(), n4Var, u4Var);
            androidx.compose.ui.text.t4 t4VarD = mVar.d();
            if (t4VarD != null) {
                t4VarB = androidx.compose.ui.text.t4.b(n7.f14115h.h(t4VarD.r(), n4Var, u4Var));
            }
            return new b(new androidx.compose.foundation.text.input.m(charSequenceB, jH, t4VarB, null, null, null, 56, null), n4Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final long g(long j10, n4 n4Var) {
            long jB = n4Var.b(androidx.compose.ui.text.t4.n(j10));
            long jB2 = androidx.compose.ui.text.t4.h(j10) ? jB : n4Var.b((int) (4294967295L & j10));
            int iMin = Math.min(androidx.compose.ui.text.t4.l(jB), androidx.compose.ui.text.t4.l(jB2));
            int iMax = Math.max(androidx.compose.ui.text.t4.k(jB), androidx.compose.ui.text.t4.k(jB2));
            return androidx.compose.ui.text.t4.m(j10) ? androidx.compose.ui.text.u4.b(iMax, iMin) : androidx.compose.ui.text.u4.b(iMin, iMax);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final long h(long j10, n4 n4Var, u4 u4Var) {
            long jB;
            long jC = n4Var.c(androidx.compose.ui.text.t4.n(j10));
            long jC2 = androidx.compose.ui.text.t4.h(j10) ? jC : n4Var.c((int) (j10 & 4294967295L));
            p7 p7VarE = null;
            p7 p7VarF = u4Var != null ? u4Var.f() : null;
            if (androidx.compose.ui.text.t4.h(j10)) {
                p7VarE = p7VarF;
            } else if (u4Var != null) {
                p7VarE = u4Var.e();
            }
            if (p7VarF != null && !androidx.compose.ui.text.t4.h(jC)) {
                int i10 = C0118a.f14124a[p7VarF.ordinal()];
                if (i10 == 1) {
                    int i11 = (int) (jC >> 32);
                    jC = androidx.compose.ui.text.u4.b(i11, i11);
                } else {
                    if (i10 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    int i12 = (int) (jC & 4294967295L);
                    jC = androidx.compose.ui.text.u4.b(i12, i12);
                }
            }
            if (p7VarE != null && !androidx.compose.ui.text.t4.h(jC2)) {
                int i13 = C0118a.f14124a[p7VarE.ordinal()];
                if (i13 == 1) {
                    int i14 = (int) (jC2 >> 32);
                    jB = androidx.compose.ui.text.u4.b(i14, i14);
                } else {
                    if (i13 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    int i15 = (int) (jC2 & 4294967295L);
                    jB = androidx.compose.ui.text.u4.b(i15, i15);
                }
                jC2 = jB;
            }
            int iMin = Math.min(androidx.compose.ui.text.t4.l(jC), androidx.compose.ui.text.t4.l(jC2));
            int iMax = Math.max(androidx.compose.ui.text.t4.k(jC), androidx.compose.ui.text.t4.k(jC2));
            return androidx.compose.ui.text.t4.m(j10) ? androidx.compose.ui.text.u4.b(iMax, iMin) : androidx.compose.ui.text.u4.b(iMin, iMax);
        }

        static /* synthetic */ long i(a aVar, long j10, n4 n4Var, u4 u4Var, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                u4Var = null;
            }
            return aVar.h(j10, n4Var, u4Var);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TransformedTextFieldState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/text/input/internal/n7$b;", "", "Landroidx/compose/foundation/text/input/m;", "text", "Landroidx/compose/foundation/text/input/internal/n4;", "offsetMapping", "<init>", "(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/n4;)V", "a", "()Landroidx/compose/foundation/text/input/m;", "b", "()Landroidx/compose/foundation/text/input/internal/n4;", "c", "(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/n4;)Landroidx/compose/foundation/text/input/internal/n7$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/foundation/text/input/m;", "f", "Landroidx/compose/foundation/text/input/internal/n4;", "e", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final androidx.compose.foundation.text.input.m f14125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final n4 f14126b;

        public b(@qd.l androidx.compose.foundation.text.input.m mVar, @qd.l n4 n4Var) {
            this.f14125a = mVar;
            this.f14126b = n4Var;
        }

        public static b d(b bVar, androidx.compose.foundation.text.input.m mVar, n4 n4Var, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                mVar = bVar.f14125a;
            }
            if ((i10 & 2) != 0) {
                n4Var = bVar.f14126b;
            }
            bVar.getClass();
            return new b(mVar, n4Var);
        }

        @qd.l
        public final androidx.compose.foundation.text.input.m a() {
            return this.f14125a;
        }

        @qd.l
        public final n4 b() {
            return this.f14126b;
        }

        @qd.l
        public final b c(@qd.l androidx.compose.foundation.text.input.m mVar, @qd.l n4 n4Var) {
            return new b(mVar, n4Var);
        }

        @qd.l
        public final n4 e() {
            return this.f14126b;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.g(this.f14125a, bVar.f14125a) && Intrinsics.g(this.f14126b, bVar.f14126b);
        }

        @qd.l
        public final androidx.compose.foundation.text.input.m f() {
            return this.f14125a;
        }

        public int hashCode() {
            return this.f14126b.hashCode() + (this.f14125a.hashCode() * 31);
        }

        @qd.l
        public String toString() {
            return "TransformedText(text=" + ((Object) this.f14125a) + ", offsetMapping=" + this.f14126b + ')';
        }
    }

    /* JADX INFO: compiled from: TransformedTextFieldState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.TransformedTextFieldState", f = "TransformedTextFieldState.kt", i = {0}, l = {769}, m = "collectImeNotifications", n = {"transformedNotifyImeListener"}, s = {"L$0"}, v = 1)
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f14127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f14128b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f14130d;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f14128b = obj;
            this.f14130d |= Integer.MIN_VALUE;
            return n7.this.m(null, this);
        }
    }

    /* JADX INFO: compiled from: TransformedTextFieldState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class d implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q.a f14132b;

        d(q.a aVar) {
            this.f14132b = aVar;
        }

        public final void d(Throwable th) {
            n7.this.f14117a.y(this.f14132b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            d(th);
            return Unit.f107790a;
        }
    }

    public n7(@qd.l androidx.compose.foundation.text.input.q qVar, @qd.m androidx.compose.foundation.text.input.c cVar, @qd.m final s sVar, @qd.m final androidx.compose.foundation.text.input.h hVar) {
        this.f14117a = qVar;
        this.f14118b = cVar;
        this.f14119c = sVar;
        this.f14120d = hVar;
        this.f14121e = hVar != null ? t8.e(new Function0() { // from class: androidx.compose.foundation.text.input.internal.l7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return n7.F(this.f14094a, hVar);
            }
        }) : null;
        this.f14122f = sVar != null ? t8.e(new Function0() { // from class: androidx.compose.foundation.text.input.internal.m7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return n7.j(this.f14103a, sVar);
            }
        }) : null;
        p7 p7Var = p7.Start;
        this.f14123g = y8.g(new u4(p7Var, p7Var), null, 2, null);
    }

    @JvmStatic
    private static final long B(long j10, n4 n4Var) {
        return f14115h.g(j10, n4Var);
    }

    @JvmStatic
    private static final long E(long j10, n4 n4Var, u4 u4Var) {
        return f14115h.h(j10, n4Var, u4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b F(n7 n7Var, androidx.compose.foundation.text.input.h hVar) {
        return f14115h.e(n7Var.f14117a.v(), hVar, n7Var.s());
    }

    public static /* synthetic */ void K(n7 n7Var, CharSequence charSequence, boolean z10, androidx.compose.foundation.text.input.internal.undo.c cVar, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            cVar = androidx.compose.foundation.text.input.internal.undo.c.MergeIfPossible;
        }
        if ((i10 & 8) != 0) {
            z11 = true;
        }
        n7Var.J(charSequence, z10, cVar, z11);
    }

    public static /* synthetic */ void M(n7 n7Var, CharSequence charSequence, long j10, androidx.compose.foundation.text.input.internal.undo.c cVar, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            cVar = androidx.compose.foundation.text.input.internal.undo.c.MergeIfPossible;
        }
        androidx.compose.foundation.text.input.internal.undo.c cVar2 = cVar;
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        n7Var.L(charSequence, j10, cVar2, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T(androidx.compose.foundation.text.input.k kVar) {
        if (kVar.l().a() <= 0 || !androidx.compose.ui.text.t4.h(kVar.w())) {
            return;
        }
        p7 p7Var = p7.Start;
        Q(new u4(p7Var, p7Var));
    }

    @JvmStatic
    private static final b h(androidx.compose.foundation.text.input.m mVar, androidx.compose.foundation.text.input.h hVar, u4 u4Var) {
        return f14115h.e(mVar, hVar, u4Var);
    }

    @JvmStatic
    private static final b i(androidx.compose.foundation.text.input.m mVar, s sVar, u4 u4Var) {
        return f14115h.f(mVar, sVar, u4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b j(n7 n7Var, s sVar) {
        androidx.compose.foundation.text.input.m mVarV;
        b value;
        a aVar = f14115h;
        d9<b> d9Var = n7Var.f14121e;
        if (d9Var == null || (value = d9Var.getValue()) == null || (mVarV = value.f()) == null) {
            mVarV = n7Var.f14117a.v();
        }
        return aVar.f(mVarV, sVar, n7Var.s());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(q.a aVar, n7 n7Var, androidx.compose.foundation.text.input.m mVar, androidx.compose.foundation.text.input.m mVar2, boolean z10) {
        androidx.compose.foundation.text.input.m mVarF;
        b bVarE = f14115h.e(mVar, n7Var.f14120d, n7Var.s());
        if (bVarE != null && (mVarF = bVarE.f()) != null) {
            mVar = mVarF;
        }
        aVar.a(mVar, n7Var.w(), z10);
    }

    public static /* synthetic */ void q(n7 n7Var, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        androidx.compose.foundation.text.input.q qVar = n7Var.f14117a;
        androidx.compose.foundation.text.input.c cVar = n7Var.f14118b;
        androidx.compose.foundation.text.input.internal.undo.c cVar2 = androidx.compose.foundation.text.input.internal.undo.c.MergeIfPossible;
        qVar.n().l().e();
        androidx.compose.foundation.text.input.k kVarN = qVar.n();
        function1.invoke(kVarN);
        n7Var.T(kVarN);
        qVar.f(cVar, z10, cVar2);
        qVar.B(true);
    }

    public final long A(long j10) {
        b value;
        b value2;
        d9<b> d9Var = this.f14121e;
        n4 n4VarE = null;
        n4 n4VarE2 = (d9Var == null || (value2 = d9Var.getValue()) == null) ? null : value2.e();
        d9<b> d9Var2 = this.f14122f;
        if (d9Var2 != null && (value = d9Var2.getValue()) != null) {
            n4VarE = value.e();
        }
        if (n4VarE != null) {
            j10 = f14115h.g(j10, n4VarE);
        }
        return n4VarE2 != null ? f14115h.g(j10, n4VarE2) : j10;
    }

    public final long C(int i10) {
        b value;
        b value2;
        d9<b> d9Var = this.f14121e;
        n4 n4VarE = null;
        n4 n4VarE2 = (d9Var == null || (value2 = d9Var.getValue()) == null) ? null : value2.e();
        d9<b> d9Var2 = this.f14122f;
        if (d9Var2 != null && (value = d9Var2.getValue()) != null) {
            n4VarE = value.e();
        }
        long jC = n4VarE2 != null ? n4VarE2.c(i10) : androidx.compose.ui.text.u4.b(i10, i10);
        return n4VarE != null ? f14115h.h(jC, n4VarE, s()) : jC;
    }

    public final long D(long j10) {
        b value;
        b value2;
        d9<b> d9Var = this.f14121e;
        n4 n4VarE = null;
        n4 n4VarE2 = (d9Var == null || (value2 = d9Var.getValue()) == null) ? null : value2.e();
        d9<b> d9Var2 = this.f14122f;
        if (d9Var2 != null && (value = d9Var2.getValue()) != null) {
            n4VarE = value.e();
        }
        if (n4VarE2 != null) {
            j10 = a.i(f14115h, j10, n4VarE2, null, 4, null);
        }
        return n4VarE != null ? f14115h.h(j10, n4VarE, s()) : j10;
    }

    public final void G(int i10) {
        O(androidx.compose.ui.text.u4.b(i10, i10));
    }

    public final void H() {
        this.f14117a.s().f();
    }

    public final void I(@qd.l CharSequence charSequence) {
        androidx.compose.foundation.text.input.q qVar = this.f14117a;
        androidx.compose.foundation.text.input.c cVar = this.f14118b;
        androidx.compose.foundation.text.input.internal.undo.c cVar2 = androidx.compose.foundation.text.input.internal.undo.c.MergeIfPossible;
        qVar.n().l().e();
        androidx.compose.foundation.text.input.k kVarN = qVar.n();
        androidx.compose.foundation.text.input.l.b(kVarN, 0, kVarN.r());
        kVarN.append(charSequence.toString());
        T(kVarN);
        qVar.f(cVar, true, cVar2);
        qVar.B(true);
    }

    public final void J(@qd.l CharSequence charSequence, boolean z10, @qd.l androidx.compose.foundation.text.input.internal.undo.c cVar, boolean z11) {
        androidx.compose.foundation.text.input.q qVar = this.f14117a;
        androidx.compose.foundation.text.input.c cVar2 = this.f14118b;
        qVar.n().l().e();
        androidx.compose.foundation.text.input.k kVarN = qVar.n();
        if (z10) {
            kVarN.i();
        }
        long jW = kVarN.w();
        kVarN.C(androidx.compose.ui.text.t4.l(jW), androidx.compose.ui.text.t4.k(jW), charSequence);
        androidx.compose.foundation.text.input.l.j(kVarN, charSequence.length() + androidx.compose.ui.text.t4.l(jW), 0, 2, null);
        T(kVarN);
        qVar.f(cVar2, z11, cVar);
        qVar.B(true);
    }

    public final void L(@qd.l CharSequence charSequence, long j10, @qd.l androidx.compose.foundation.text.input.internal.undo.c cVar, boolean z10) {
        androidx.compose.foundation.text.input.q qVar = this.f14117a;
        androidx.compose.foundation.text.input.c cVar2 = this.f14118b;
        qVar.n().l().e();
        androidx.compose.foundation.text.input.k kVarN = qVar.n();
        long jA = A(j10);
        kVarN.C(androidx.compose.ui.text.t4.l(jA), androidx.compose.ui.text.t4.k(jA), charSequence);
        androidx.compose.foundation.text.input.l.j(kVarN, charSequence.length() + androidx.compose.ui.text.t4.l(jA), 0, 2, null);
        T(kVarN);
        qVar.f(cVar2, z10, cVar);
        qVar.B(true);
    }

    public final void N() {
        androidx.compose.foundation.text.input.q qVar = this.f14117a;
        androidx.compose.foundation.text.input.c cVar = this.f14118b;
        androidx.compose.foundation.text.input.internal.undo.c cVar2 = androidx.compose.foundation.text.input.internal.undo.c.MergeIfPossible;
        qVar.n().l().e();
        androidx.compose.foundation.text.input.k kVarN = qVar.n();
        androidx.compose.foundation.text.input.l.i(kVarN, 0, kVarN.r());
        qVar.f(cVar, true, cVar2);
        qVar.B(true);
    }

    public final void O(long j10) {
        P(A(j10));
    }

    public final void P(long j10) {
        androidx.compose.foundation.text.input.q qVar = this.f14117a;
        androidx.compose.foundation.text.input.c cVar = this.f14118b;
        androidx.compose.foundation.text.input.internal.undo.c cVar2 = androidx.compose.foundation.text.input.internal.undo.c.MergeIfPossible;
        qVar.n().l().e();
        androidx.compose.foundation.text.input.l.i(qVar.n(), androidx.compose.ui.text.t4.n(j10), (int) (j10 & 4294967295L));
        qVar.f(cVar, true, cVar2);
        qVar.B(true);
    }

    public final void Q(@qd.l u4 u4Var) {
        this.f14123g.setValue(u4Var);
    }

    public final void R() {
        this.f14117a.s().g();
    }

    public final void S(@qd.m androidx.compose.foundation.text.input.c cVar) {
        this.f14118b = cVar;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n7)) {
            return false;
        }
        n7 n7Var = (n7) obj;
        if (Intrinsics.g(this.f14117a, n7Var.f14117a) && Intrinsics.g(this.f14119c, n7Var.f14119c)) {
            return Intrinsics.g(this.f14120d, n7Var.f14120d);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f14117a.hashCode() * 31;
        s sVar = this.f14119c;
        int iHashCode2 = (iHashCode + (sVar != null ? sVar.hashCode() : 0)) * 31;
        androidx.compose.foundation.text.input.h hVar = this.f14120d;
        return iHashCode2 + (hVar != null ? hVar.hashCode() : 0);
    }

    public final void k() {
        androidx.compose.foundation.text.input.q qVar = this.f14117a;
        androidx.compose.foundation.text.input.c cVar = this.f14118b;
        androidx.compose.foundation.text.input.internal.undo.c cVar2 = androidx.compose.foundation.text.input.internal.undo.c.MergeIfPossible;
        qVar.n().l().e();
        androidx.compose.foundation.text.input.k kVarN = qVar.n();
        androidx.compose.foundation.text.input.l.j(kVarN, androidx.compose.ui.text.t4.i(kVarN.w()), 0, 2, null);
        qVar.f(cVar, true, cVar2);
        qVar.B(true);
    }

    public final void l() {
        androidx.compose.foundation.text.input.q qVar = this.f14117a;
        androidx.compose.foundation.text.input.c cVar = this.f14118b;
        androidx.compose.foundation.text.input.internal.undo.c cVar2 = androidx.compose.foundation.text.input.internal.undo.c.MergeIfPossible;
        qVar.n().l().e();
        androidx.compose.foundation.text.input.k kVarN = qVar.n();
        androidx.compose.foundation.text.input.l.j(kVarN, androidx.compose.ui.text.t4.k(kVarN.w()), 0, 2, null);
        qVar.f(cVar, true, cVar2);
        qVar.B(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(@qd.l final q.a aVar, @qd.l Continuation<?> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f14130d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f14130d = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object obj = cVar.f14128b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f14130d;
        if (i11 == 0) {
            ResultKt.n(obj);
            if (this.f14120d != null) {
                aVar = new q.a() { // from class: androidx.compose.foundation.text.input.internal.k7
                    @Override // androidx.compose.foundation.text.input.q.a
                    public final void a(androidx.compose.foundation.text.input.m mVar, androidx.compose.foundation.text.input.m mVar2, boolean z10) {
                        n7.n(aVar, this, mVar, mVar2, z10);
                    }
                };
            }
            cVar.f14127a = aVar;
            cVar.f14130d = 1;
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(cVar), 1);
            pVar.j0();
            this.f14117a.d(aVar);
            pVar.Y(new d(aVar));
            if (pVar.x() == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
        }
        throw new KotlinNothingValueException();
    }

    public final void o() {
        androidx.compose.foundation.text.input.q qVar = this.f14117a;
        androidx.compose.foundation.text.input.c cVar = this.f14118b;
        androidx.compose.foundation.text.input.internal.undo.c cVar2 = androidx.compose.foundation.text.input.internal.undo.c.NeverMerge;
        qVar.n().l().e();
        androidx.compose.foundation.text.input.k kVarN = qVar.n();
        androidx.compose.foundation.text.input.l.b(kVarN, androidx.compose.ui.text.t4.l(kVarN.w()), androidx.compose.ui.text.t4.k(kVarN.w()));
        androidx.compose.foundation.text.input.l.j(kVarN, androidx.compose.ui.text.t4.l(kVarN.w()), 0, 2, null);
        T(kVarN);
        qVar.f(cVar, true, cVar2);
        qVar.B(true);
    }

    public final void p(boolean z10, @qd.l Function1<? super androidx.compose.foundation.text.input.k, Unit> function1) {
        androidx.compose.foundation.text.input.q qVar = this.f14117a;
        androidx.compose.foundation.text.input.c cVar = this.f14118b;
        androidx.compose.foundation.text.input.internal.undo.c cVar2 = androidx.compose.foundation.text.input.internal.undo.c.MergeIfPossible;
        qVar.n().l().e();
        androidx.compose.foundation.text.input.k kVarN = qVar.n();
        function1.invoke(kVarN);
        T(kVarN);
        qVar.f(cVar, z10, cVar2);
        qVar.B(true);
    }

    @qd.l
    public final androidx.compose.foundation.text.input.m r() {
        b value;
        androidx.compose.foundation.text.input.m mVarF;
        d9<b> d9Var = this.f14121e;
        return (d9Var == null || (value = d9Var.getValue()) == null || (mVarF = value.f()) == null) ? this.f14117a.v() : mVarF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final u4 s() {
        return (u4) this.f14123g.getValue();
    }

    @qd.m
    public final androidx.compose.ui.text.t4 t() {
        return this.f14117a.m();
    }

    @qd.l
    public String toString() {
        return "TransformedTextFieldState(textFieldState=" + this.f14117a + ", outputTransformation=" + this.f14120d + ", outputTransformedText=" + this.f14121e + ", codepointTransformation=" + this.f14119c + ", codepointTransformedText=" + this.f14122f + ", outputText=\"" + ((Object) r()) + "\", visualText=\"" + ((Object) w()) + "\")";
    }

    @qd.l
    public final androidx.compose.foundation.text.input.m u() {
        return this.f14117a.v();
    }

    public final boolean v() {
        return this.f14117a.u();
    }

    @qd.l
    public final androidx.compose.foundation.text.input.m w() {
        b value;
        androidx.compose.foundation.text.input.m mVarF;
        d9<b> d9Var = this.f14122f;
        return (d9Var == null || (value = d9Var.getValue()) == null || (mVarF = value.f()) == null) ? r() : mVarF;
    }

    public final void x(int i10, long j10) {
        long jA = A(j10);
        androidx.compose.foundation.text.input.q qVar = this.f14117a;
        androidx.compose.foundation.text.input.c cVar = this.f14118b;
        androidx.compose.foundation.text.input.internal.undo.c cVar2 = androidx.compose.foundation.text.input.internal.undo.c.MergeIfPossible;
        qVar.n().l().e();
        qVar.n().M(i10, androidx.compose.ui.text.t4.n(jA), (int) (jA & 4294967295L));
        qVar.f(cVar, true, cVar2);
        qVar.B(true);
    }

    public final boolean y() {
        return (this.f14120d == null && this.f14119c == null) ? false : true;
    }

    public final long z(int i10) {
        b value;
        b value2;
        d9<b> d9Var = this.f14121e;
        n4 n4VarE = null;
        n4 n4VarE2 = (d9Var == null || (value2 = d9Var.getValue()) == null) ? null : value2.e();
        d9<b> d9Var2 = this.f14122f;
        if (d9Var2 != null && (value = d9Var2.getValue()) != null) {
            n4VarE = value.e();
        }
        long jB = n4VarE != null ? n4VarE.b(i10) : androidx.compose.ui.text.u4.b(i10, i10);
        return n4VarE2 != null ? f14115h.g(jB, n4VarE2) : jB;
    }

    public /* synthetic */ n7(androidx.compose.foundation.text.input.q qVar, androidx.compose.foundation.text.input.c cVar, s sVar, androidx.compose.foundation.text.input.h hVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(qVar, (i10 & 2) != 0 ? null : cVar, (i10 & 4) != 0 ? null : sVar, (i10 & 8) != 0 ? null : hVar);
    }
}