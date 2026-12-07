package androidx.constraintlayout.compose;

import androidx.compose.foundation.layout.f7;
import androidx.compose.runtime.a9;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChainConstrainScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@f7
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0007\u0010\u0015R\u0017\u0010\u0018\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015R\u0017\u0010\u0019\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\f\u0010\u0015¨\u0006\u001a"}, d2 = {"Landroidx/constraintlayout/compose/b1;", "", "id", "Landroidx/constraintlayout/core/parser/h;", "containerObject", "<init>", "(Ljava/lang/Object;Landroidx/constraintlayout/core/parser/h;)V", "a", "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "Landroidx/constraintlayout/compose/q;", "b", "Landroidx/constraintlayout/compose/q;", "e", "()Landroidx/constraintlayout/compose/q;", "parent", "Landroidx/constraintlayout/compose/k3;", "c", "Landroidx/constraintlayout/compose/k3;", "f", "()Landroidx/constraintlayout/compose/k3;", "start", "absoluteLeft", "end", "absoluteRight", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f37634g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Object f37635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final q f37636b = new q("parent");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final k3 f37637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final k3 f37638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final k3 f37639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final k3 f37640f;

    public b1(@qd.l Object obj, @qd.l androidx.constraintlayout.core.parser.h hVar) {
        this.f37635a = obj;
        this.f37637c = new n(hVar, -2);
        this.f37638d = new n(hVar, 0);
        this.f37639e = new n(hVar, -1);
        this.f37640f = new n(hVar, 1);
    }

    @qd.l
    public final k3 a() {
        return this.f37638d;
    }

    @qd.l
    public final k3 b() {
        return this.f37640f;
    }

    @qd.l
    public final k3 c() {
        return this.f37639e;
    }

    @qd.l
    public final Object d() {
        return this.f37635a;
    }

    @qd.l
    public final q e() {
        return this.f37636b;
    }

    @qd.l
    public final k3 f() {
        return this.f37637c;
    }
}