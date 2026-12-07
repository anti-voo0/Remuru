package androidx.constraintlayout.compose;

import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: MotionSceneScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001:\u0001GB\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J#\u0010\r\u001a\u00020\f*\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0010\u001a\u00020\u0004*\u00020\u000fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0012\u0010\u0003J8\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0019\b\u0002\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\f0\u0016¢\u0006\u0002\b\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ>\u0010\u001f\u001a\u00020\u00132\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00132\u0017\u0010\u001e\u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\f0\u0016¢\u0006\u0002\b\u0018¢\u0006\u0004\b\u001f\u0010 JB\u0010!\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\u0017\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\f0\u0016¢\u0006\u0002\b\u0018¢\u0006\u0004\b!\u0010\"J!\u0010%\u001a\u00020\u00132\u0006\u0010$\u001a\u00020#2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b%\u0010&J!\u0010)\u001a\u00020\f2\u0006\u0010(\u001a\u00020'2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020\u0001¢\u0006\u0004\b-\u0010.J%\u00102\u001a\u000601R\u00020\u00002\u0012\u00100\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010/\"\u00020\u0001¢\u0006\u0004\b2\u00103J!\u00104\u001a\u00020\f*\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b4\u0010\u000eJ$\u00105\u001a\u00020\f*\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b5\u00106J!\u00108\u001a\u00020\f*\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u000207¢\u0006\u0004\b8\u00109J$\u0010;\u001a\u00020\f*\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020:ø\u0001\u0000¢\u0006\u0004\b;\u0010\u000eJ$\u0010=\u001a\u00020\f*\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020<ø\u0001\u0000¢\u0006\u0004\b=\u00106J!\u0010?\u001a\u00020\f*\u00020>2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b?\u0010@J$\u0010A\u001a\u00020\f*\u00020>2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\bA\u0010BJ!\u0010C\u001a\u00020\f*\u00020>2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u000207¢\u0006\u0004\bC\u0010DJ$\u0010E\u001a\u00020\f*\u00020>2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020:ø\u0001\u0000¢\u0006\u0004\bE\u0010@J$\u0010F\u001a\u00020\f*\u00020>2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020<ø\u0001\u0000¢\u0006\u0004\bF\u0010BR\u0016\u0010I\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010J\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010HR>\u0010S\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020#0Kj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020#`L8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR>\u0010V\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020'0Kj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020'`L8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010N\u001a\u0004\bT\u0010P\"\u0004\bU\u0010RR(\u0010[\u001a\u00020\n*\u00020\b2\u0006\u0010\u000b\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bW\u0010X\"\u0004\bY\u0010Z\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\\"}, d2 = {"Landroidx/constraintlayout/compose/l2;", "", "<init>", "()V", "", "z", "()Ljava/lang/String;", "y", "Landroidx/constraintlayout/compose/p;", "name", "", "value", "", "C", "(Landroidx/constraintlayout/compose/p;Ljava/lang/String;F)V", "Landroidx/compose/ui/graphics/h2;", "F", "(J)Ljava/lang/String;", "A", "Landroidx/constraintlayout/compose/d0;", "from", "to", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/h3;", "Lkotlin/ExtensionFunctionType;", "transitionContent", "t", "(Landroidx/constraintlayout/compose/d0;Landroidx/constraintlayout/compose/d0;Lkotlin/jvm/functions/Function1;)V", "extendConstraintSet", "Landroidx/constraintlayout/compose/e0;", "constraintSetContent", "f", "(Ljava/lang/String;Landroidx/constraintlayout/compose/d0;Lkotlin/jvm/functions/Function1;)Landroidx/constraintlayout/compose/d0;", "G", "(Landroidx/constraintlayout/compose/d0;Landroidx/constraintlayout/compose/d0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Landroidx/constraintlayout/compose/a0;", "constraintSet", "b", "(Landroidx/constraintlayout/compose/a0;Ljava/lang/String;)Landroidx/constraintlayout/compose/d0;", "Landroidx/constraintlayout/compose/d3;", "transition", "d", "(Landroidx/constraintlayout/compose/d3;Ljava/lang/String;)V", "id", "Landroidx/constraintlayout/compose/q;", "h", "(Ljava/lang/Object;)Landroidx/constraintlayout/compose/q;", "", "ids", "Landroidx/constraintlayout/compose/l2$a;", "i", "([Ljava/lang/Object;)Landroidx/constraintlayout/compose/l2$a;", "n", "j", "(Landroidx/constraintlayout/compose/p;Ljava/lang/String;J)V", "", "r", "(Landroidx/constraintlayout/compose/p;Ljava/lang/String;I)V", "Landroidx/compose/ui/unit/i;", "l", "Landroidx/compose/ui/unit/a0;", "p", "Landroidx/constraintlayout/compose/g1;", "o", "(Landroidx/constraintlayout/compose/g1;Ljava/lang/String;F)V", "k", "(Landroidx/constraintlayout/compose/g1;Ljava/lang/String;J)V", "s", "(Landroidx/constraintlayout/compose/g1;Ljava/lang/String;I)V", "m", "q", "a", "I", "generatedCount", "generatedIdCount", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "c", "Ljava/util/HashMap;", "v", "()Ljava/util/HashMap;", "B", "(Ljava/util/HashMap;)V", "constraintSetsByName", "x", "E", "transitionsByName", "w", "(Landroidx/constraintlayout/compose/p;)F", "D", "(Landroidx/constraintlayout/compose/p;F)V", "staggeredWeight", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@s0
@SourceDebugExtension({"SMAP\nMotionSceneScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionSceneScope.kt\nandroidx/constraintlayout/compose/MotionSceneScope\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,397:1\n1#2:398\n*E\n"})
public final class l2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f38130e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f38131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f38132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private HashMap<String, a0> f38133c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private HashMap<String, d3> f38134d = new HashMap<>();

    /* JADX INFO: compiled from: MotionSceneScope.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\n\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\n\u0010\bJ\u0010\u0010\u000b\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u0010\u0010\f\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\r\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\r\u0010\bJ\u0010\u0010\u000e\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\bJ\u0010\u0010\u0011\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\bJ\u0010\u0010\u0012\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u0010\u0010\u0013\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u0010\u0010\u0014\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0014\u0010\bJ\u0010\u0010\u0015\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u0010\u0010\u0016\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0016\u0010\bJ\u0010\u0010\u0017\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0017\u0010\bR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/constraintlayout/compose/l2$a;", "", "", "ids", "<init>", "(Landroidx/constraintlayout/compose/l2;[Ljava/lang/Object;)V", "Landroidx/constraintlayout/compose/q;", "a", "()Landroidx/constraintlayout/compose/q;", "i", "j", "k", "l", "m", "n", "o", "p", "b", "c", "d", "e", "f", "g", "h", "[Ljava/lang/Object;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMotionSceneScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionSceneScope.kt\nandroidx/constraintlayout/compose/MotionSceneScope$ConstrainedLayoutReferences\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,397:1\n1#2:398\n*E\n"})
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Object[] f38135a;

        public a(@qd.l Object[] objArr) {
            this.f38135a = objArr;
        }

        @qd.l
        public final q a() {
            Object[] objArr = this.f38135a;
            return new q(ArraysKt.Oe(objArr) >= 0 ? objArr[0] : l2.this.y());
        }

        @qd.l
        public final q b() {
            l2 l2Var = l2.this;
            Object[] objArr = this.f38135a;
            Object objY = 9 <= ArraysKt.Oe(objArr) ? objArr[9] : l2Var.y();
            l2Var.getClass();
            return new q(objY);
        }

        @qd.l
        public final q c() {
            l2 l2Var = l2.this;
            Object[] objArr = this.f38135a;
            Object objY = 10 <= ArraysKt.Oe(objArr) ? objArr[10] : l2Var.y();
            l2Var.getClass();
            return new q(objY);
        }

        @qd.l
        public final q d() {
            l2 l2Var = l2.this;
            Object[] objArr = this.f38135a;
            Object objY = 11 <= ArraysKt.Oe(objArr) ? objArr[11] : l2Var.y();
            l2Var.getClass();
            return new q(objY);
        }

        @qd.l
        public final q e() {
            l2 l2Var = l2.this;
            Object[] objArr = this.f38135a;
            Object objY = 12 <= ArraysKt.Oe(objArr) ? objArr[12] : l2Var.y();
            l2Var.getClass();
            return new q(objY);
        }

        @qd.l
        public final q f() {
            l2 l2Var = l2.this;
            Object[] objArr = this.f38135a;
            Object objY = 13 <= ArraysKt.Oe(objArr) ? objArr[13] : l2Var.y();
            l2Var.getClass();
            return new q(objY);
        }

        @qd.l
        public final q g() {
            l2 l2Var = l2.this;
            Object[] objArr = this.f38135a;
            Object objY = 14 <= ArraysKt.Oe(objArr) ? objArr[14] : l2Var.y();
            l2Var.getClass();
            return new q(objY);
        }

        @qd.l
        public final q h() {
            l2 l2Var = l2.this;
            Object[] objArr = this.f38135a;
            Object objY = 15 <= ArraysKt.Oe(objArr) ? objArr[15] : l2Var.y();
            l2Var.getClass();
            return new q(objY);
        }

        @qd.l
        public final q i() {
            l2 l2Var = l2.this;
            Object[] objArr = this.f38135a;
            Object objY = 1 <= ArraysKt.Oe(objArr) ? objArr[1] : l2Var.y();
            l2Var.getClass();
            return new q(objY);
        }

        @qd.l
        public final q j() {
            l2 l2Var = l2.this;
            Object[] objArr = this.f38135a;
            Object objY = 2 <= ArraysKt.Oe(objArr) ? objArr[2] : l2Var.y();
            l2Var.getClass();
            return new q(objY);
        }

        @qd.l
        public final q k() {
            l2 l2Var = l2.this;
            Object[] objArr = this.f38135a;
            Object objY = 3 <= ArraysKt.Oe(objArr) ? objArr[3] : l2Var.y();
            l2Var.getClass();
            return new q(objY);
        }

        @qd.l
        public final q l() {
            l2 l2Var = l2.this;
            Object[] objArr = this.f38135a;
            Object objY = 4 <= ArraysKt.Oe(objArr) ? objArr[4] : l2Var.y();
            l2Var.getClass();
            return new q(objY);
        }

        @qd.l
        public final q m() {
            l2 l2Var = l2.this;
            Object[] objArr = this.f38135a;
            Object objY = 5 <= ArraysKt.Oe(objArr) ? objArr[5] : l2Var.y();
            l2Var.getClass();
            return new q(objY);
        }

        @qd.l
        public final q n() {
            l2 l2Var = l2.this;
            Object[] objArr = this.f38135a;
            Object objY = 6 <= ArraysKt.Oe(objArr) ? objArr[6] : l2Var.y();
            l2Var.getClass();
            return new q(objY);
        }

        @qd.l
        public final q o() {
            l2 l2Var = l2.this;
            Object[] objArr = this.f38135a;
            Object objY = 7 <= ArraysKt.Oe(objArr) ? objArr[7] : l2Var.y();
            l2Var.getClass();
            return new q(objY);
        }

        @qd.l
        public final q p() {
            l2 l2Var = l2.this;
            Object[] objArr = this.f38135a;
            Object objY = 8 <= ArraysKt.Oe(objArr) ? objArr[8] : l2Var.y();
            l2Var.getClass();
            return new q(objY);
        }
    }

    /* JADX INFO: compiled from: MotionSceneScope.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/constraintlayout/compose/h3;", "", "d", "(Landroidx/constraintlayout/compose/h3;)V"}, k = 3, mv = {1, 8, 0})
    static final class b extends Lambda implements Function1<h3, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f38137b = new b(1);

        b() {
            super(1);
        }

        public final void d(h3 h3Var) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(h3 h3Var) {
            return Unit.f107790a;
        }
    }

    private final void C(p pVar, String str, float f10) {
        if (!pVar.r().v0("motion")) {
            pVar.r().x0("motion", new androidx.constraintlayout.core.parser.h(new char[0]));
        }
        androidx.constraintlayout.core.parser.h hVarN0 = pVar.r().n0("motion");
        if (hVarN0 == null) {
            return;
        }
        hVarN0.y0(str, f10);
    }

    private final String F(long j10) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f108349a;
        return String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(androidx.compose.ui.graphics.j2.t(j10))}, 1));
    }

    public static /* synthetic */ void H(l2 l2Var, d0 d0Var, d0 d0Var2, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = null;
        }
        l2Var.G(d0Var, d0Var2, str, function1);
    }

    public static /* synthetic */ d0 c(l2 l2Var, a0 a0Var, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return l2Var.b(a0Var, str);
    }

    public static /* synthetic */ void e(l2 l2Var, d3 d3Var, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        l2Var.d(d3Var, str);
    }

    public static /* synthetic */ d0 g(l2 l2Var, String str, d0 d0Var, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            d0Var = null;
        }
        return l2Var.f(str, d0Var, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void u(l2 l2Var, d0 d0Var, d0 d0Var2, Function1 function1, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function1 = b.f38137b;
        }
        l2Var.t(d0Var, d0Var2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String y() {
        StringBuilder sb2 = new StringBuilder("androidx.constraintlayoutid");
        int i10 = this.f38132b;
        this.f38132b = i10 + 1;
        sb2.append(i10);
        return sb2.toString();
    }

    private final String z() {
        StringBuilder sb2 = new StringBuilder("androidx.constraintlayout");
        int i10 = this.f38131a;
        this.f38131a = i10 + 1;
        sb2.append(i10);
        return sb2.toString();
    }

    public final void A() {
        this.f38131a = 0;
        this.f38133c.clear();
        this.f38134d.clear();
    }

    public final void B(@qd.l HashMap<String, a0> map) {
        this.f38133c = map;
    }

    public final void D(@qd.l p pVar, float f10) {
        C(pVar, "stagger", f10);
    }

    public final void E(@qd.l HashMap<String, d3> map) {
        this.f38134d = map;
    }

    public final void G(@qd.l d0 d0Var, @qd.l d0 d0Var2, @qd.m String str, @qd.l Function1<? super h3, Unit> function1) {
        if (str == null) {
            str = z();
        }
        HashMap<String, d3> map = this.f38134d;
        h3 h3Var = new h3(d0Var.d(), d0Var2.d());
        function1.invoke(h3Var);
        map.put(str, new f3(h3Var.g()));
    }

    @qd.l
    public final d0 b(@qd.l a0 a0Var, @qd.m String str) {
        if (str == null) {
            str = z();
        }
        this.f38133c.put(str, a0Var);
        return new d0(str);
    }

    public final void d(@qd.l d3 d3Var, @qd.m String str) {
        if (str == null) {
            str = z();
        }
        this.f38134d.put(str, d3Var);
    }

    @qd.l
    public final d0 f(@qd.m String str, @qd.m d0 d0Var, @qd.l Function1<? super e0, Unit> function1) {
        return b(new p0(function1, d0Var != null ? this.f38133c.get(d0Var.d()) : null), str);
    }

    @qd.l
    public final q h(@qd.l Object obj) {
        return new q(obj);
    }

    @qd.l
    public final a i(@qd.l Object... objArr) {
        return new a(Arrays.copyOf(objArr, objArr.length));
    }

    public final void j(@qd.l p pVar, @qd.l String str, long j10) {
        if (!pVar.r().v0("custom")) {
            pVar.r().x0("custom", new androidx.constraintlayout.core.parser.h(new char[0]));
        }
        androidx.constraintlayout.core.parser.h hVarN0 = pVar.r().n0("custom");
        if (hVarN0 == null) {
            return;
        }
        hVarN0.z0(str, F(j10));
    }

    public final void k(@qd.l g1 g1Var, @qd.l String str, long j10) {
        g1Var.g().put(str, F(j10));
    }

    public final void l(@qd.l p pVar, @qd.l String str, float f10) {
        n(pVar, str, f10);
    }

    public final void m(@qd.l g1 g1Var, @qd.l String str, float f10) {
        g1Var.g().put(str, Float.valueOf(f10));
    }

    public final void n(@qd.l p pVar, @qd.l String str, float f10) {
        if (!pVar.r().v0("custom")) {
            pVar.r().x0("custom", new androidx.constraintlayout.core.parser.h(new char[0]));
        }
        androidx.constraintlayout.core.parser.h hVarN0 = pVar.r().n0("custom");
        if (hVarN0 == null) {
            return;
        }
        hVarN0.y0(str, f10);
    }

    public final void o(@qd.l g1 g1Var, @qd.l String str, float f10) {
        g1Var.g().put(str, Float.valueOf(f10));
    }

    public final void p(@qd.l p pVar, @qd.l String str, long j10) {
        n(pVar, str, androidx.compose.ui.unit.a0.n(j10));
    }

    public final void q(@qd.l g1 g1Var, @qd.l String str, long j10) {
        g1Var.g().put(str, Float.valueOf(androidx.compose.ui.unit.a0.n(j10)));
    }

    public final void r(@qd.l p pVar, @qd.l String str, int i10) {
        n(pVar, str, i10);
    }

    public final void s(@qd.l g1 g1Var, @qd.l String str, int i10) {
        g1Var.g().put(str, Integer.valueOf(i10));
    }

    public final void t(@qd.l d0 d0Var, @qd.l d0 d0Var2, @qd.l Function1<? super h3, Unit> function1) {
        G(d0Var, d0Var2, "default", function1);
    }

    @qd.l
    public final HashMap<String, a0> v() {
        return this.f38133c;
    }

    public final float w(@qd.l p pVar) {
        if (pVar.r().v0("motion")) {
            return pVar.r().m0("motion").i0("stagger");
        }
        return Float.NaN;
    }

    @qd.l
    public final HashMap<String, d3> x() {
        return this.f38134d;
    }
}