package androidx.constraintlayout.compose;

import androidx.compose.runtime.a9;
import androidx.constraintlayout.compose.t;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConstraintLayoutBaseScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR \u0010\u0011\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR \u0010\u0013\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\f\u0012\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u000b\u0010\u000eR \u0010\u001a\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u0017\u0010\u0018R \u0010\u001e\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\f\u0012\u0004\b\u001d\u0010\u0010\u001a\u0004\b\u001c\u0010\u000eR \u0010 \u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010\f\u0012\u0004\b\u001b\u0010\u0010\u001a\u0004\b\u0015\u0010\u000eR \u0010$\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\u0016\u0012\u0004\b#\u0010\u0010\u001a\u0004\b\"\u0010\u0018R \u0010(\u001a\u00020%8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010&\u0012\u0004\b!\u0010\u0010\u001a\u0004\b\u001f\u0010'¨\u0006)"}, d2 = {"Landroidx/constraintlayout/compose/q;", "Landroidx/constraintlayout/compose/p1;", "", "id", "<init>", "(Ljava/lang/Object;)V", "d", "Ljava/lang/Object;", "c", "()Ljava/lang/Object;", "Landroidx/constraintlayout/compose/t$c;", "e", "Landroidx/constraintlayout/compose/t$c;", "o", "()Landroidx/constraintlayout/compose/t$c;", "p", "()V", "start", "f", "absoluteLeft", "Landroidx/constraintlayout/compose/t$b;", "g", "Landroidx/constraintlayout/compose/t$b;", "q", "()Landroidx/constraintlayout/compose/t$b;", "r", "top", "h", "m", "n", "end", "i", "absoluteRight", "j", "k", "l", "bottom", "Landroidx/constraintlayout/compose/t$a;", "Landroidx/constraintlayout/compose/t$a;", "()Landroidx/constraintlayout/compose/t$a;", "baseline", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class q extends p1 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f38259l = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Object f38260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final t.c f38261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final t.c f38262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final t.b f38263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final t.c f38264h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final t.c f38265i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final t.b f38266j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final t.a f38267k;

    public q(@qd.l Object obj) {
        super(obj);
        this.f38260d = obj;
        this.f38261e = new t.c(obj, -2, this);
        this.f38262f = new t.c(obj, 0, this);
        this.f38263g = new t.b(obj, 0, this);
        this.f38264h = new t.c(obj, -1, this);
        this.f38265i = new t.c(obj, 1, this);
        this.f38266j = new t.b(obj, 1, this);
        this.f38267k = new t.a(obj, this);
    }

    @a9
    public static /* synthetic */ void f() {
    }

    @a9
    public static /* synthetic */ void h() {
    }

    @a9
    public static /* synthetic */ void j() {
    }

    @a9
    public static /* synthetic */ void l() {
    }

    @a9
    public static /* synthetic */ void n() {
    }

    @a9
    public static /* synthetic */ void p() {
    }

    @a9
    public static /* synthetic */ void r() {
    }

    @Override // androidx.constraintlayout.compose.p1
    @qd.l
    public Object c() {
        return this.f38260d;
    }

    @qd.l
    public final t.c e() {
        return this.f38262f;
    }

    @qd.l
    public final t.c g() {
        return this.f38265i;
    }

    @qd.l
    public final t.a i() {
        return this.f38267k;
    }

    @qd.l
    public final t.b k() {
        return this.f38266j;
    }

    @qd.l
    public final t.c m() {
        return this.f38264h;
    }

    @qd.l
    public final t.c o() {
        return this.f38261e;
    }

    @qd.l
    public final t.b q() {
        return this.f38263g;
    }
}