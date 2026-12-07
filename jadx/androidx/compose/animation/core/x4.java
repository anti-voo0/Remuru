package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001aC\u0010\r\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0011\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0010\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a3\u0010\u0018\u001a\u00020\u0017\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\"\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 \"\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/w4;", "initialValue", "targetValue", "initialVelocity", "", "g", "(Landroidx/compose/animation/core/w4;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)J", "playTimeMillis", "start", "end", "startVelocity", "h", "(Landroidx/compose/animation/core/w4;JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;", "Landroidx/compose/animation/core/z4;", "playTime", "e", "(Landroidx/compose/animation/core/z4;J)J", "visibilityThreshold", "", "dampingRatio", "stiffness", "Landroidx/compose/animation/core/x;", "f", "(Landroidx/compose/animation/core/v;FF)Landroidx/compose/animation/core/x;", "", "a", "[I", "EmptyIntArray", "", "b", "[F", "EmptyFloatArray", "Landroidx/compose/animation/core/b0;", "c", "Landroidx/compose/animation/core/b0;", "EmptyArcSpline", "animation-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVectorizedAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorizedAnimationSpec.kt\nandroidx/compose/animation/core/VectorizedAnimationSpecKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,1038:1\n119#2,10:1039\n*S KotlinDebug\n*F\n+ 1 VectorizedAnimationSpec.kt\nandroidx/compose/animation/core/VectorizedAnimationSpecKt\n*L\n187#1:1039,10\n*E\n"})
public final class x4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final int[] f7012a = new int[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final float[] f7013b = new float[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final b0 f7014c = new b0(new int[2], new float[2], new float[][]{new float[2], new float[2]});

    /* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\b¨\u0006\n"}, d2 = {"androidx/compose/animation/core/x4$a", "Landroidx/compose/animation/core/x;", "", "index", "Landroidx/compose/animation/core/e1;", "a", "(I)Landroidx/compose/animation/core/e1;", "", "[Landroidx/compose/animation/core/e1;", "anims", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e1[] f7015a;

        /* JADX WARN: Incorrect types in method signature: (TV;FF)V */
        a(v vVar, float f10, float f11) {
            int iB = vVar.b();
            e1[] e1VarArr = new e1[iB];
            for (int i10 = 0; i10 < iB; i10++) {
                e1VarArr[i10] = new e1(f10, f11, vVar.a(i10));
            }
            this.f7015a = e1VarArr;
        }

        public e1 a(int i10) {
            return this.f7015a[i10];
        }

        @Override // androidx.compose.animation.core.x
        public a1 get(int i10) {
            return this.f7015a[i10];
        }
    }

    /* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007¨\u0006\t"}, d2 = {"androidx/compose/animation/core/x4$b", "Landroidx/compose/animation/core/x;", "", "index", "Landroidx/compose/animation/core/e1;", "a", "(I)Landroidx/compose/animation/core/e1;", "Landroidx/compose/animation/core/e1;", "anim", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e1 f7016a;

        b(float f10, float f11) {
            this.f7016a = new e1(f10, f11, 0.0f, 4, null);
        }

        public e1 a(int i10) {
            return this.f7016a;
        }

        @Override // androidx.compose.animation.core.x
        public a1 get(int i10) {
            return this.f7016a;
        }
    }

    public static final long e(@qd.l z4<?> z4Var, long j10) {
        long jK = j10 - ((long) z4Var.k());
        long jA = z4Var.a();
        if (jK < 0) {
            jK = 0;
        }
        return jK > jA ? jA : jK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <V extends v> x f(V v10, float f10, float f11) {
        return v10 != null ? new a(v10, f10, f11) : new b(f10, f11);
    }

    public static final <V extends v> long g(@qd.l w4<V> w4Var, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
        return w4Var.c(v10, v11, v12) / 1000000;
    }

    @qd.l
    public static final <V extends v> V h(@qd.l w4<V> w4Var, long j10, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
        return (V) w4Var.i(j10 * 1000000, v10, v11, v12);
    }
}