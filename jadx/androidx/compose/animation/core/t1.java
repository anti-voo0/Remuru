package androidx.compose.animation.core;

import androidx.compose.animation.core.q1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0004B\t\b\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00028\u00012\u0006\u0010\u0007\u001a\u00028\u0000H ¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\f\u001a\u00028\u0001*\u00028\u00002\b\b\u0001\u0010\u000b\u001a\u00020\nH\u0096\u0004¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0010\u001a\u00028\u0001*\u00028\u00002\b\b\u0001\u0010\u000f\u001a\u00020\u000eH\u0096\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u0014\u001a\u00028\u0001*\u00028\u00012\u0006\u0010\u0013\u001a\u00020\u0012H\u0086\u0004¢\u0006\u0004\b\u0014\u0010\u0015R,\u0010\u001b\u001a\u00020\n2\b\b\u0001\u0010\u0007\u001a\u00020\n8\u0007@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR,\u0010\u001e\u001a\u00020\n2\b\b\u0001\u0010\u0007\u001a\u00020\n8\u0007@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR \u0010#\u001a\b\u0012\u0004\u0012\u00028\u00010\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"\u0082\u0001\u0002$%¨\u0006&"}, d2 = {"Landroidx/compose/animation/core/t1;", "T", "Landroidx/compose/animation/core/q1;", "E", "", "<init>", "()V", "value", "c", "(Ljava/lang/Object;)Landroidx/compose/animation/core/q1;", "", "timeStamp", "a", "(Ljava/lang/Object;I)Landroidx/compose/animation/core/q1;", "", "fraction", "b", "(Ljava/lang/Object;F)Landroidx/compose/animation/core/q1;", "Landroidx/compose/animation/core/l0;", "easing", "i", "(Landroidx/compose/animation/core/q1;Landroidx/compose/animation/core/l0;)Landroidx/compose/animation/core/q1;", "I", "e", "()I", "h", "(I)V", "durationMillis", "d", "g", "delayMillis", "Landroidx/collection/a2;", "Landroidx/collection/a2;", "f", "()Landroidx/collection/a2;", "keyframes", "Landroidx/compose/animation/core/s1$b;", "Landroidx/compose/animation/core/u1$a;", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAnimationSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesSpecBaseConfig\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1096:1\n26#2:1097\n*S KotlinDebug\n*F\n+ 1 AnimationSpec.kt\nandroidx/compose/animation/core/KeyframesSpecBaseConfig\n*L\n525#1:1097\n*E\n"})
public abstract class t1<T, E extends q1<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f6949d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.collection.a2<E> f6952c;

    public /* synthetic */ t1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @qd.l
    public E a(T t10, @androidx.annotation.g0(from = 0) int i10) {
        E e10 = (E) c(t10);
        this.f6952c.j0(i10, e10);
        return e10;
    }

    @qd.l
    public E b(T t10, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
        return (E) a(t10, Math.round(this.f6950a * f10));
    }

    @qd.l
    public abstract E c(T t10);

    @androidx.annotation.g0(from = 0)
    public final int d() {
        return this.f6951b;
    }

    @androidx.annotation.g0(from = 0)
    public final int e() {
        return this.f6950a;
    }

    @qd.l
    public final androidx.collection.a2<E> f() {
        return this.f6952c;
    }

    public final void g(@androidx.annotation.g0(from = 0) int i10) {
        this.f6951b = i10;
    }

    public final void h(@androidx.annotation.g0(from = 0) int i10) {
        this.f6950a = i10;
    }

    @qd.l
    public final E i(@qd.l E e10, @qd.l l0 l0Var) {
        e10.c(l0Var);
        return e10;
    }

    private t1() {
        this.f6950a = 300;
        this.f6952c = androidx.collection.r0.j();
    }
}