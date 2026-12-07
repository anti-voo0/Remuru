package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UndoManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001\u000fB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\bJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0016\u0010!\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010 ¨\u0006\""}, d2 = {"Landroidx/compose/foundation/text/q9;", "", "", "maxStoredCharacters", "<init>", "(I)V", "", "e", "()V", "Landroidx/compose/ui/text/input/y0;", "value", "", "now", "f", "(Landroidx/compose/ui/text/input/y0;J)V", "a", "c", "(Landroidx/compose/ui/text/input/y0;)V", "h", "()Landroidx/compose/ui/text/input/y0;", "d", "I", "b", "()I", "Landroidx/compose/foundation/text/q9$a;", "Landroidx/compose/foundation/text/q9$a;", "undoStack", "redoStack", "storedCharacters", "Ljava/lang/Long;", "lastSnapshot", "", "Z", "forceNextSnapshot", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class q9 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f15181g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private a f15183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private a f15184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private Long f15186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f15187f;

    /* JADX INFO: compiled from: UndoManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\u0002\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/text/q9$a;", "", "next", "Landroidx/compose/ui/text/input/y0;", "value", "<init>", "(Landroidx/compose/foundation/text/q9$a;Landroidx/compose/ui/text/input/y0;)V", "a", "Landroidx/compose/foundation/text/q9$a;", "()Landroidx/compose/foundation/text/q9$a;", "c", "(Landroidx/compose/foundation/text/q9$a;)V", "b", "Landroidx/compose/ui/text/input/y0;", "()Landroidx/compose/ui/text/input/y0;", "d", "(Landroidx/compose/ui/text/input/y0;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private a f15188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private androidx.compose.ui.text.input.y0 f15189b;

        public a(@qd.m a aVar, @qd.l androidx.compose.ui.text.input.y0 y0Var) {
            this.f15188a = aVar;
            this.f15189b = y0Var;
        }

        @qd.m
        public final a a() {
            return this.f15188a;
        }

        @qd.l
        public final androidx.compose.ui.text.input.y0 b() {
            return this.f15189b;
        }

        public final void c(@qd.m a aVar) {
            this.f15188a = aVar;
        }

        public final void d(@qd.l androidx.compose.ui.text.input.y0 y0Var) {
            this.f15189b = y0Var;
        }

        public /* synthetic */ a(a aVar, androidx.compose.ui.text.input.y0 y0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : aVar, y0Var);
        }
    }

    public q9() {
        this(0, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void e() {
        a aVarA;
        a aVarA2 = this.f15183b;
        if ((aVarA2 != null ? aVarA2.a() : null) == null) {
            return;
        }
        while (true) {
            if (aVarA2 == null) {
                aVarA = null;
            } else {
                a aVarA3 = aVarA2.a();
                if (aVarA3 != null) {
                    aVarA = aVarA3.a();
                }
            }
            if (aVarA == null) {
                break;
            } else {
                aVarA2 = aVarA2.a();
            }
        }
        if (aVarA2 != null) {
            aVarA2.c(null);
        }
    }

    public static void g(q9 q9Var, androidx.compose.ui.text.input.y0 y0Var, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = System.currentTimeMillis();
        }
        q9Var.f(y0Var, j10);
    }

    public final void a() {
        this.f15187f = true;
    }

    public final int b() {
        return this.f15182a;
    }

    public final void c(@qd.l androidx.compose.ui.text.input.y0 y0Var) {
        androidx.compose.ui.text.input.y0 y0VarB;
        this.f15187f = false;
        a aVar = this.f15183b;
        if (Intrinsics.g(y0Var, aVar != null ? aVar.b() : null)) {
            return;
        }
        String strM = y0Var.m();
        a aVar2 = this.f15183b;
        if (Intrinsics.g(strM, (aVar2 == null || (y0VarB = aVar2.b()) == null) ? null : y0VarB.m())) {
            a aVar3 = this.f15183b;
            if (aVar3 != null) {
                aVar3.d(y0Var);
                return;
            }
            return;
        }
        this.f15183b = new a(this.f15183b, y0Var);
        this.f15184c = null;
        int length = y0Var.m().length() + this.f15185d;
        this.f15185d = length;
        if (length > this.f15182a) {
            e();
        }
    }

    @qd.m
    public final androidx.compose.ui.text.input.y0 d() {
        a aVar = this.f15184c;
        if (aVar == null) {
            return null;
        }
        this.f15184c = aVar.a();
        this.f15183b = new a(this.f15183b, aVar.b());
        this.f15185d = aVar.b().m().length() + this.f15185d;
        return aVar.b();
    }

    public final void f(@qd.l androidx.compose.ui.text.input.y0 y0Var, long j10) {
        if (!this.f15187f) {
            Long l10 = this.f15186e;
            if (j10 <= (l10 != null ? l10.longValue() : 0L) + ((long) r9.a())) {
                return;
            }
        }
        this.f15186e = Long.valueOf(j10);
        c(y0Var);
    }

    @qd.m
    public final androidx.compose.ui.text.input.y0 h() {
        a aVarA;
        a aVar = this.f15183b;
        if (aVar == null || (aVarA = aVar.a()) == null) {
            return null;
        }
        this.f15183b = aVarA;
        this.f15185d -= aVar.b().m().length();
        this.f15184c = new a(this.f15184c, aVar.b());
        return aVarA.b();
    }

    public q9(int i10) {
        this.f15182a = i10;
    }

    public /* synthetic */ q9(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 100000 : i10);
    }
}