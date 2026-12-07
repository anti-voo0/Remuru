package androidx.constraintlayout.compose;

import androidx.compose.foundation.layout.f7;
import androidx.compose.runtime.a9;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChainConstrainScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@f7
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0007\u0010\u0013¨\u0006\u0016"}, d2 = {"Landroidx/constraintlayout/compose/m3;", "", "id", "Landroidx/constraintlayout/core/parser/h;", "containerObject", "<init>", "(Ljava/lang/Object;Landroidx/constraintlayout/core/parser/h;)V", "a", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "Landroidx/constraintlayout/compose/q;", "Landroidx/constraintlayout/compose/q;", "c", "()Landroidx/constraintlayout/compose/q;", "parent", "Landroidx/constraintlayout/compose/z0;", "Landroidx/constraintlayout/compose/z0;", "d", "()Landroidx/constraintlayout/compose/z0;", "top", "bottom", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class m3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f38185e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Object f38186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final q f38187b = new q("parent");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final z0 f38188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final z0 f38189d;

    public m3(@qd.l Object obj, @qd.l androidx.constraintlayout.core.parser.h hVar) {
        this.f38186a = obj;
        this.f38188c = new k(hVar, 0);
        this.f38189d = new k(hVar, 1);
    }

    @qd.l
    public final z0 a() {
        return this.f38189d;
    }

    @qd.l
    public final Object b() {
        return this.f38186a;
    }

    @qd.l
    public final q c() {
        return this.f38187b;
    }

    @qd.l
    public final z0 d() {
        return this.f38188c;
    }
}