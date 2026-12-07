package androidx.compose.animation.core;

import androidx.compose.ui.graphics.j4;
import androidx.compose.ui.graphics.o4;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PathEasing.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/animation/core/c2;", "Landroidx/compose/animation/core/l0;", "Landroidx/compose/ui/graphics/d4;", "path", "<init>", "(Landroidx/compose/ui/graphics/d4;)V", "", "b", "()V", "", "fraction", "a", "(F)F", "Landroidx/compose/ui/graphics/d4;", "Landroidx/compose/ui/graphics/r3;", "Landroidx/compose/ui/graphics/o4;", "Landroidx/compose/ui/graphics/r3;", "intervals", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPathEasing.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathEasing.kt\nandroidx/compose/animation/core/PathEasing\n+ 2 Preconditions.kt\nandroidx/compose/animation/core/PreconditionsKt\n+ 3 FloatFloatPair.kt\nandroidx/collection/FloatFloatPair\n+ 4 PackingHelpers.jvm.kt\nandroidx/collection/internal/PackingHelpers_jvmKt\n*L\n1#1,116:1\n64#2,4:117\n53#2,4:121\n34#2,4:125\n34#2,4:132\n51#3:129\n55#3:131\n22#4:130\n*S KotlinDebug\n*F\n+ 1 PathEasing.kt\nandroidx/compose/animation/core/PathEasing\n*L\n69#1:117,4\n74#1:121,4\n96#1:125,4\n109#1:132,4\n104#1:129\n104#1:131\n104#1:130\n*E\n"})
public final class c2 implements l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f6505c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.d4 f6506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.compose.ui.graphics.r3<androidx.compose.ui.graphics.o4> f6507b;

    public c2(@qd.l androidx.compose.ui.graphics.d4 d4Var) {
        this.f6506a = d4Var;
    }

    private final void b() {
        float[] fArr = new float[5];
        androidx.compose.ui.graphics.r3<androidx.compose.ui.graphics.o4> r3Var = new androidx.compose.ui.graphics.r3<>();
        androidx.compose.ui.graphics.j4 j4VarM = this.f6506a.M(j4.a.AsQuadratics, 2.0E-4f);
        while (j4VarM.hasNext()) {
            androidx.compose.ui.graphics.o4 next = j4VarM.next();
            if (next.b() == o4.a.Close) {
                d2.d("The path cannot contain a close() command.");
            }
            if (next.b() != o4.a.Move && next.b() != o4.a.Done) {
                long jH = androidx.compose.ui.graphics.m1.h(next, fArr, 0, 4, null);
                r3Var.a(Float.intBitsToFloat((int) (jH >> 32)), Float.intBitsToFloat((int) (jH & 4294967295L)), next);
            }
        }
        if (!r3Var.c(0.0f) || !r3Var.c(1.0f)) {
            d2.d("The easing path must start at 0.0f and end at 1.0f.");
        }
        this.f6507b = r3Var;
    }

    @Override // androidx.compose.animation.core.l0
    public float a(float f10) {
        if (f10 <= 0.0f) {
            return 0.0f;
        }
        if (f10 >= 1.0f) {
            return 1.0f;
        }
        if (this.f6507b == null) {
            b();
        }
        androidx.compose.ui.graphics.r3<androidx.compose.ui.graphics.o4> r3Var = this.f6507b;
        if (r3Var == null) {
            Intrinsics.S("intervals");
            throw null;
        }
        Object objB = androidx.compose.ui.graphics.r3.g(r3Var, f10, 0.0f, 2, null).b();
        if (objB == null) {
            d2.f("The easing path is invalid. Make sure it is continuous on the x axis.");
            throw new KotlinNothingValueException();
        }
        androidx.compose.ui.graphics.o4 o4Var = (androidx.compose.ui.graphics.o4) objB;
        float fY = androidx.compose.ui.graphics.m1.y(o4Var, f10);
        if (Float.isNaN(fY)) {
            d2.e("The easing path is invalid. Make sure it does not contain NaN/Infinity values.");
        }
        return androidx.compose.ui.graphics.m1.s(o4Var, fY);
    }
}