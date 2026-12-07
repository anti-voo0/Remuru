package androidx.compose.animation;

import androidx.compose.runtime.a6;
import androidx.compose.runtime.b5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimatedContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\u0012R+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R.\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u0010\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/animation/f0;", "", "Landroidx/compose/animation/n0;", "targetContentEnter", "Landroidx/compose/animation/p0;", "initialContentExit", "", "targetContentZIndex", "Landroidx/compose/animation/l2;", "sizeTransform", "<init>", "(Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;FLandroidx/compose/animation/l2;)V", "a", "Landroidx/compose/animation/n0;", "c", "()Landroidx/compose/animation/n0;", "b", "Landroidx/compose/animation/p0;", "()Landroidx/compose/animation/p0;", "<set-?>", "Landroidx/compose/runtime/b5;", "d", "()F", "f", "(F)V", "value", "Landroidx/compose/animation/l2;", "()Landroidx/compose/animation/l2;", "e", "(Landroidx/compose/animation/l2;)V", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/ContentTransform\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,959:1\n80#2:960\n113#2,2:961\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/ContentTransform\n*L\n197#1:960\n197#1:961,2\n*E\n"})
public final class f0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f7113e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n0 f7114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final p0 f7115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final b5 f7116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private l2 f7117d;

    public f0(@qd.l n0 n0Var, @qd.l p0 p0Var, float f10, @qd.m l2 l2Var) {
        this.f7114a = n0Var;
        this.f7115b = p0Var;
        this.f7116c = a6.b(f10);
        this.f7117d = l2Var;
    }

    @qd.l
    public final p0 a() {
        return this.f7115b;
    }

    @qd.m
    public final l2 b() {
        return this.f7117d;
    }

    @qd.l
    public final n0 c() {
        return this.f7114a;
    }

    public final float d() {
        return this.f7116c.d();
    }

    public final void e(@qd.m l2 l2Var) {
        this.f7117d = l2Var;
    }

    public final void f(float f10) {
        this.f7116c.A(f10);
    }

    public /* synthetic */ f0(n0 n0Var, p0 p0Var, float f10, l2 l2Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(n0Var, p0Var, (i10 & 4) != 0 ? 0.0f : f10, (i10 & 8) != 0 ? i.d(false, null, 3, null) : l2Var);
    }
}