package androidx.compose.runtime.tooling;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: ComposeStackTraceBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/tooling/j0;", "Landroidx/compose/runtime/tooling/b;", "Landroidx/compose/runtime/composer/gapbuffer/q;", "writer", "<init>", "(Landroidx/compose/runtime/composer/gapbuffer/q;)V", "Landroidx/compose/runtime/g;", "anchor", "Le0/d;", "g", "(Landroidx/compose/runtime/g;)Le0/d;", "", "d", "(Landroidx/compose/runtime/g;)I", "c", "Landroidx/compose/runtime/composer/gapbuffer/q;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class j0 extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f31410d = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.composer.gapbuffer.q f31411c;

    public j0(@qd.l androidx.compose.runtime.composer.gapbuffer.q qVar) {
        this.f31411c = qVar;
    }

    @Override // androidx.compose.runtime.tooling.b
    public int d(@qd.l androidx.compose.runtime.g gVar) {
        androidx.compose.runtime.composer.gapbuffer.q qVar = this.f31411c;
        return qVar.s0(qVar.E(androidx.compose.runtime.composer.gapbuffer.f.a(gVar)));
    }

    @Override // androidx.compose.runtime.tooling.b
    @qd.m
    public e0.d g(@qd.l androidx.compose.runtime.g gVar) {
        androidx.compose.runtime.composer.gapbuffer.q qVar = this.f31411c;
        return qVar.E1(qVar.E(androidx.compose.runtime.composer.gapbuffer.f.a(gVar)));
    }
}