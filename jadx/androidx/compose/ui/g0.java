package androidx.compose.ui;

import androidx.compose.runtime.a9;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.node.m1;
import androidx.compose.ui.node.u1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.n2;
import kotlinx.coroutines.s0;

/* JADX INFO: compiled from: Modifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\f\bg\u0018\u0000 \u00132\u00020\u0001:\u0003\u0014\u0015\u0016J7\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0004H&¢\u0006\u0004\b\t\u0010\bJ#\u0010\r\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\nH&¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\nH&¢\u0006\u0004\b\u000f\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000H\u0096\u0004¢\u0006\u0004\b\u0011\u0010\u0012ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0017À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/g0;", "", "R", "initial", "Lkotlin/Function2;", "Landroidx/compose/ui/g0$c;", "operation", "M", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "h0", "Lkotlin/Function1;", "", "predicate", "c0", "(Lkotlin/jvm/functions/Function1;)Z", "P", "other", "w3", "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;", "O", "c", "d", "a", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface g0 {

    @qd.l
    public static final a O = a.f32172a;

    /* JADX INFO: compiled from: Modifier.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00028\u00002\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ7\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0005\u001a\u00028\u00002\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ#\u0010\u000f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0011\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0018\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0001H\u0096\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/g0$a;", "Landroidx/compose/ui/g0;", "<init>", "()V", "R", "initial", "Lkotlin/Function2;", "Landroidx/compose/ui/g0$c;", "operation", "M", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "h0", "Lkotlin/Function1;", "", "predicate", "c0", "(Lkotlin/jvm/functions/Function1;)Z", "P", "other", "w3", "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;", "", "toString", "()Ljava/lang/String;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements g0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f32172a = new a();

        private a() {
        }

        @Override // androidx.compose.ui.g0
        public <R> R M(R r10, @qd.l Function2<? super R, ? super c, ? extends R> function2) {
            return r10;
        }

        @Override // androidx.compose.ui.g0
        public boolean P(@qd.l Function1<? super c, Boolean> function1) {
            return true;
        }

        @Override // androidx.compose.ui.g0
        public boolean c0(@qd.l Function1<? super c, Boolean> function1) {
            return false;
        }

        @Override // androidx.compose.ui.g0
        public <R> R h0(R r10, @qd.l Function2<? super c, ? super R, ? extends R> function2) {
            return r10;
        }

        @qd.l
        public String toString() {
            return "Modifier";
        }

        @Override // androidx.compose.ui.g0
        @qd.l
        public g0 w3(@qd.l g0 g0Var) {
            return g0Var;
        }
    }

    /* JADX INFO: compiled from: Modifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        @qd.l
        @Deprecated
        public static g0 a(@qd.l g0 g0Var, @qd.l g0 g0Var2) {
            return g0.super.w3(g0Var2);
        }
    }

    /* JADX INFO: compiled from: Modifier.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J7\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0007J#\u0010\f\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000e\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000e\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/g0$c;", "Landroidx/compose/ui/g0;", "R", "initial", "Lkotlin/Function2;", "operation", "M", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "h0", "Lkotlin/Function1;", "", "predicate", "c0", "(Lkotlin/jvm/functions/Function1;)Z", "P", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface c extends g0 {

        /* JADX INFO: compiled from: Modifier.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            @Deprecated
            public static boolean a(@qd.l c cVar, @qd.l Function1<? super c, Boolean> function1) {
                return c.super.P(function1);
            }

            @Deprecated
            public static boolean b(@qd.l c cVar, @qd.l Function1<? super c, Boolean> function1) {
                return c.super.c0(function1);
            }

            @Deprecated
            public static <R> R c(@qd.l c cVar, R r10, @qd.l Function2<? super R, ? super c, ? extends R> function2) {
                return (R) c.Q7(cVar, r10, function2);
            }

            @Deprecated
            public static <R> R d(@qd.l c cVar, R r10, @qd.l Function2<? super c, ? super R, ? extends R> function2) {
                return (R) c.h7(cVar, r10, function2);
            }

            @qd.l
            @Deprecated
            public static g0 e(@qd.l c cVar, @qd.l g0 g0Var) {
                return c.super.w3(g0Var);
            }
        }

        static Object Q7(c cVar, Object obj, Function2 function2) {
            cVar.getClass();
            return function2.invoke(obj, cVar);
        }

        static Object h7(c cVar, Object obj, Function2 function2) {
            cVar.getClass();
            return function2.invoke(cVar, obj);
        }

        @Override // androidx.compose.ui.g0
        default <R> R M(R r10, @qd.l Function2<? super R, ? super c, ? extends R> function2) {
            return function2.invoke(r10, this);
        }

        @Override // androidx.compose.ui.g0
        default boolean P(@qd.l Function1<? super c, Boolean> function1) {
            return function1.invoke(this).booleanValue();
        }

        @Override // androidx.compose.ui.g0
        default boolean c0(@qd.l Function1<? super c, Boolean> function1) {
            return function1.invoke(this).booleanValue();
        }

        @Override // androidx.compose.ui.g0
        default <R> R h0(R r10, @qd.l Function2<? super c, ? super R, ? extends R> function2) {
            return function2.invoke(this, r10);
        }
    }

    /* JADX INFO: compiled from: Modifier.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b*\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\f\u001a\u00020\u000b2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0080\b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u001b\u0010\u0018\u001a\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0000H\u0010¢\u0006\u0004\b\u001b\u0010\u001cR*\u0010#\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00008\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b \u0010!R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00103\u001a\u00020(8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u0010*\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.R$\u00107\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u0010\u001f\u001a\u0004\b5\u0010!\"\u0004\b6\u0010\u001cR$\u0010;\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b8\u0010\u001f\u001a\u0004\b9\u0010!\"\u0004\b:\u0010\u001cR$\u0010C\u001a\u0004\u0018\u00010<8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR(\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\"\u0010N\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010R\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bO\u0010I\u001a\u0004\bP\u0010K\"\u0004\bQ\u0010MR\u0016\u0010T\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010IR\u0016\u0010V\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010IR*\u0010\\\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\u0019R$\u0010_\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b]\u0010I\u001a\u0004\b^\u0010KR\u001a\u0010b\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\f\u0012\u0004\ba\u0010\u0003\u001a\u0004\b`\u0010KR\u0011\u0010e\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\bc\u0010d¨\u0006f"}, d2 = {"Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/j;", "<init>", "()V", "Landroidx/compose/ui/node/m1;", "coordinator", "", "fc", "(Landroidx/compose/ui/node/m1;)V", "Landroidx/compose/ui/node/o1;", "kind", "", "Mb", "(I)Z", "Nb", "Tb", "Ub", "Ob", "Sb", "Pb", "Qb", "Rb", "Lkotlin/Function0;", "effect", "ec", "(Lkotlin/jvm/functions/Function0;)V", "owner", "Wb", "(Landroidx/compose/ui/g0$d;)V", "value", "a", "Landroidx/compose/ui/g0$d;", "z", "()Landroidx/compose/ui/g0$d;", "Fb", "node", "Lkotlinx/coroutines/r0;", "b", "Lkotlinx/coroutines/r0;", "scope", "", "c", "I", "Eb", "()I", "ac", "(I)V", "kindSet", "d", "yb", "Vb", "aggregateChildKindSet", "e", "Hb", "cc", "parent", "f", "zb", "Xb", "child", "Landroidx/compose/ui/node/u1;", "g", "Landroidx/compose/ui/node/u1;", "Gb", "()Landroidx/compose/ui/node/u1;", "bc", "(Landroidx/compose/ui/node/u1;)V", "ownerScope", "h", "Landroidx/compose/ui/node/m1;", "Ab", "()Landroidx/compose/ui/node/m1;", "i", "Z", "Db", "()Z", "Zb", "(Z)V", "insertedNodeAwaitingAttachForInvalidation", "j", "Kb", "dc", "updatedNodeAwaitingAttachForInvalidation", "k", "onAttachRunExpected", "l", "onDetachRunExpected", "m", "Lkotlin/jvm/functions/Function0;", "Cb", "()Lkotlin/jvm/functions/Function0;", "Yb", "detachedListener", "n", "Lb", "isAttached", "Ib", "Jb", "shouldAutoInvalidate", "Bb", "()Lkotlinx/coroutines/r0;", "coroutineScope", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 0)
    @SourceDebugExtension({"SMAP\nModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,416:1\n1#2:417\n57#3,4:418\n57#3,4:422\n57#3,4:426\n57#3,4:430\n57#3,4:434\n57#3,4:438\n57#3,4:442\n57#3,4:446\n57#3,4:450\n57#3,4:454\n57#3,4:458\n*S KotlinDebug\n*F\n+ 1 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n*L\n250#1:418,4\n251#1:422,4\n259#1:426,4\n262#1:430,4\n271#1:434,4\n272#1:438,4\n275#1:442,4\n285#1:446,4\n286#1:450,4\n289#1:454,4\n301#1:458,4\n*E\n"})
    public static abstract class d implements androidx.compose.ui.node.j {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final int f32173o = 8;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private kotlinx.coroutines.r0 f32175b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f32176c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.m
        private d f32178e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.m
        private d f32179f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.m
        private u1 f32180g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.m
        private m1 f32181h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f32182i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f32183j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f32184k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f32185l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @qd.m
        private Function0<Unit> f32186m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f32187n;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private d f32174a = this;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f32177d = -1;

        public static /* synthetic */ void Fb() {
        }

        public static /* synthetic */ void Jb() {
        }

        @qd.m
        public final m1 Ab() {
            return this.f32181h;
        }

        @qd.l
        public final kotlinx.coroutines.r0 Bb() {
            kotlinx.coroutines.r0 r0Var = this.f32175b;
            if (r0Var != null) {
                return r0Var;
            }
            kotlinx.coroutines.r0 r0VarA = s0.a(androidx.compose.ui.node.k.A(this).getCoroutineContext().P(new n2((m2) androidx.compose.ui.node.k.A(this).getCoroutineContext().e(m2.Z1))));
            this.f32175b = r0VarA;
            return r0VarA;
        }

        @qd.m
        public final Function0<Unit> Cb() {
            return this.f32186m;
        }

        public final boolean Db() {
            return this.f32182i;
        }

        public final int Eb() {
            return this.f32176c;
        }

        @qd.m
        public final u1 Gb() {
            return this.f32180g;
        }

        @qd.m
        public final d Hb() {
            return this.f32178e;
        }

        public boolean Ib() {
            return !(this instanceof androidx.compose.foundation.style.q);
        }

        public final boolean Kb() {
            return this.f32183j;
        }

        public final boolean Lb() {
            return this.f32187n;
        }

        public final boolean Mb(int i10) {
            return (i10 & this.f32176c) != 0;
        }

        public void Nb() {
            if (this.f32187n) {
                u0.a.i("node attached multiple times");
            }
            if (!(this.f32181h != null)) {
                u0.a.i("attach invoked on a node without a coordinator");
            }
            this.f32187n = true;
            this.f32184k = true;
        }

        public void Ob() {
            if (!this.f32187n) {
                u0.a.i("Cannot detach a node that is not attached");
            }
            if (this.f32184k) {
                u0.a.i("Must run runAttachLifecycle() before markAsDetached()");
            }
            if (this.f32185l) {
                u0.a.i("Must run runDetachLifecycle() before markAsDetached()");
            }
            this.f32187n = false;
            kotlinx.coroutines.r0 r0Var = this.f32175b;
            if (r0Var != null) {
                s0.d(r0Var, new ModifierNodeDetachedCancellationException());
                this.f32175b = null;
            }
        }

        public void Pb() {
        }

        public void Qb() {
        }

        public void Rb() {
        }

        public void Sb() {
            if (!this.f32187n) {
                u0.a.i("reset() called on an unattached node");
            }
            Rb();
        }

        public void Tb() {
            if (!this.f32187n) {
                u0.a.i("Must run markAsAttached() prior to runAttachLifecycle");
            }
            if (!this.f32184k) {
                u0.a.i("Must run runAttachLifecycle() only once after markAsAttached()");
            }
            this.f32184k = false;
            Pb();
            this.f32185l = true;
        }

        public void Ub() {
            if (!this.f32187n) {
                u0.a.i("node detached multiple times");
            }
            if (!(this.f32181h != null)) {
                u0.a.i("detach invoked on a node without a coordinator");
            }
            if (!this.f32185l) {
                u0.a.i("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            }
            this.f32185l = false;
            Function0<Unit> function0 = this.f32186m;
            if (function0 != null) {
                function0.invoke();
            }
            Qb();
        }

        public final void Vb(int i10) {
            this.f32177d = i10;
        }

        public void Wb(@qd.l d dVar) {
            this.f32174a = dVar;
        }

        public final void Xb(@qd.m d dVar) {
            this.f32179f = dVar;
        }

        public final void Yb(@qd.m Function0<Unit> function0) {
            this.f32186m = function0;
        }

        public final void Zb(boolean z10) {
            this.f32182i = z10;
        }

        public final void ac(int i10) {
            this.f32176c = i10;
        }

        public final void bc(@qd.m u1 u1Var) {
            this.f32180g = u1Var;
        }

        public final void cc(@qd.m d dVar) {
            this.f32178e = dVar;
        }

        public final void dc(boolean z10) {
            this.f32183j = z10;
        }

        public final void ec(@qd.l Function0<Unit> function0) {
            androidx.compose.ui.node.k.A(this).K0(function0);
        }

        public void fc(@qd.m m1 m1Var) {
            this.f32181h = m1Var;
        }

        public final int yb() {
            return this.f32177d;
        }

        @Override // androidx.compose.ui.node.j
        @qd.l
        public final d z() {
            return this.f32174a;
        }

        @qd.m
        public final d zb() {
            return this.f32179f;
        }
    }

    <R> R M(R r10, @qd.l Function2<? super R, ? super c, ? extends R> function2);

    boolean P(@qd.l Function1<? super c, Boolean> function1);

    boolean c0(@qd.l Function1<? super c, Boolean> function1);

    <R> R h0(R r10, @qd.l Function2<? super c, ? super R, ? extends R> function2);

    @qd.l
    default g0 w3(@qd.l g0 g0Var) {
        return g0Var == O ? this : new k(this, g0Var);
    }
}