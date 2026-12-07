package androidx.compose.animation.core;

import androidx.compose.animation.core.v;
import kotlin.Metadata;

/* JADX INFO: compiled from: Animatable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B#\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/animation/core/l;", "T", "Landroidx/compose/animation/core/v;", "V", "", "Landroidx/compose/animation/core/p;", "endState", "Landroidx/compose/animation/core/i;", "endReason", "<init>", "(Landroidx/compose/animation/core/p;Landroidx/compose/animation/core/i;)V", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/animation/core/p;", "b", "()Landroidx/compose/animation/core/p;", "Landroidx/compose/animation/core/i;", "()Landroidx/compose/animation/core/i;", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 4)
public final class l<T, V extends v> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f6717c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final p<T, V> f6718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final i f6719b;

    public l(@qd.l p<T, V> pVar, @qd.l i iVar) {
        this.f6718a = pVar;
        this.f6719b = iVar;
    }

    @qd.l
    public final i a() {
        return this.f6719b;
    }

    @qd.l
    public final p<T, V> b() {
        return this.f6718a;
    }

    @qd.l
    public String toString() {
        return "AnimationResult(endReason=" + this.f6719b + ", endState=" + this.f6718a + ')';
    }
}