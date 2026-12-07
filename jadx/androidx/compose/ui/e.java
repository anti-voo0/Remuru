package androidx.compose.ui;

import androidx.compose.runtime.a9;
import androidx.compose.ui.i;
import kotlin.Metadata;

/* JADX INFO: compiled from: Alignment.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bç\u0080\u0001\u0018\u0000 \b2\u00020\u0001:\u0003\n\u000b\bJ'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/e;", "", "Landroidx/compose/ui/unit/v;", "size", "space", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/r;", "a", "(JJLandroidx/compose/ui/unit/x;)J", "b", "c", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f31990a = a.f31991a;

    /* JADX INFO: compiled from: Alignment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\f\u0010\bR \u0010\u0012\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0006\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u0010\u0010\bR \u0010\u0016\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0006\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0014\u0010\bR \u0010\u001a\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u0006\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u0018\u0010\bR \u0010\u001e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u0006\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u001c\u0010\bR \u0010 \u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010\u0006\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b\u001b\u0010\bR \u0010!\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000b\u0010\bR \u0010\"\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u0006\u0012\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0013\u0010\bR \u0010(\u001a\u00020#8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010$\u0012\u0004\b'\u0010\u0003\u001a\u0004\b%\u0010&R \u0010+\u001a\u00020#8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010$\u0012\u0004\b*\u0010\u0003\u001a\u0004\b)\u0010&R \u0010.\u001a\u00020#8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010$\u0012\u0004\b\u0005\u0010\u0003\u001a\u0004\b-\u0010&R \u00105\u001a\u00020/8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b0\u00101\u0012\u0004\b4\u0010\u0003\u001a\u0004\b2\u00103R \u00106\u001a\u00020/8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u00101\u0012\u0004\b0\u0010\u0003\u001a\u0004\b,\u00103R \u00109\u001a\u00020/8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u00101\u0012\u0004\b8\u0010\u0003\u001a\u0004\b7\u00103¨\u0006:"}, d2 = {"Landroidx/compose/ui/e$a;", "", "<init>", "()V", "Landroidx/compose/ui/e;", "b", "Landroidx/compose/ui/e;", "C", "()Landroidx/compose/ui/e;", "D", "TopStart", "c", "y", "z", "TopCenter", "d", "A", "B", "TopEnd", "e", "o", "p", "CenterStart", "f", "i", "j", "Center", "g", "k", "l", "CenterEnd", "h", "BottomStart", "BottomCenter", "BottomEnd", "Landroidx/compose/ui/e$c;", "Landroidx/compose/ui/e$c;", "w", "()Landroidx/compose/ui/e$c;", "x", "Top", "q", "r", "CenterVertically", "m", "a", "Bottom", "Landroidx/compose/ui/e$b;", "n", "Landroidx/compose/ui/e$b;", "u", "()Landroidx/compose/ui/e$b;", "v", "Start", "CenterHorizontally", "s", "t", "End", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f31991a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private static final e f31992b = new i(-1.0f, -1.0f);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private static final e f31993c = new i(0.0f, -1.0f);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private static final e f31994d = new i(1.0f, -1.0f);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private static final e f31995e = new i(-1.0f, 0.0f);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private static final e f31996f = new i(0.0f, 0.0f);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private static final e f31997g = new i(1.0f, 0.0f);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        private static final e f31998h = new i(-1.0f, 1.0f);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        private static final e f31999i = new i(0.0f, 1.0f);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.l
        private static final e f32000j = new i(1.0f, 1.0f);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.l
        private static final c f32001k = new i.b(-1.0f);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @qd.l
        private static final c f32002l = new i.b(0.0f);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @qd.l
        private static final c f32003m = new i.b(1.0f);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @qd.l
        private static final b f32004n = new i.a(-1.0f);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @qd.l
        private static final b f32005o = new i.a(0.0f);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @qd.l
        private static final b f32006p = new i.a(1.0f);

        private a() {
        }

        @a9
        public static /* synthetic */ void B() {
        }

        @a9
        public static /* synthetic */ void D() {
        }

        @a9
        public static /* synthetic */ void b() {
        }

        @a9
        public static /* synthetic */ void d() {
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

        @a9
        public static /* synthetic */ void t() {
        }

        @a9
        public static /* synthetic */ void v() {
        }

        @a9
        public static /* synthetic */ void x() {
        }

        @a9
        public static /* synthetic */ void z() {
        }

        @qd.l
        public final e A() {
            return f31994d;
        }

        @qd.l
        public final e C() {
            return f31992b;
        }

        @qd.l
        public final c a() {
            return f32003m;
        }

        @qd.l
        public final e c() {
            return f31999i;
        }

        @qd.l
        public final e e() {
            return f32000j;
        }

        @qd.l
        public final e g() {
            return f31998h;
        }

        @qd.l
        public final e i() {
            return f31996f;
        }

        @qd.l
        public final e k() {
            return f31997g;
        }

        @qd.l
        public final b m() {
            return f32005o;
        }

        @qd.l
        public final e o() {
            return f31995e;
        }

        @qd.l
        public final c q() {
            return f32002l;
        }

        @qd.l
        public final b s() {
            return f32006p;
        }

        @qd.l
        public final b u() {
            return f32004n;
        }

        @qd.l
        public final c w() {
            return f32001k;
        }

        @qd.l
        public final e y() {
            return f31993c;
        }
    }

    /* JADX INFO: compiled from: Alignment.kt */
    @a9
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bç\u0080\u0001\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/e$b;", "", "", "size", "space", "Landroidx/compose/ui/unit/x;", "layoutDirection", "a", "(IILandroidx/compose/ui/unit/x;)I", "Landroidx/compose/ui/e$c;", "other", "Landroidx/compose/ui/e;", "b", "(Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface b {
        int a(int i10, int i11, @qd.l androidx.compose.ui.unit.x xVar);

        @qd.l
        default e b(@qd.l c cVar) {
            return new j(this, cVar);
        }
    }

    /* JADX INFO: compiled from: Alignment.kt */
    @a9
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bç\u0080\u0001\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/e$c;", "", "", "size", "space", "a", "(II)I", "Landroidx/compose/ui/e$b;", "other", "Landroidx/compose/ui/e;", "b", "(Landroidx/compose/ui/e$b;)Landroidx/compose/ui/e;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface c {
        int a(int i10, int i11);

        @qd.l
        default e b(@qd.l b bVar) {
            return new j(bVar, this);
        }
    }

    long a(long j10, long j11, @qd.l androidx.compose.ui.unit.x xVar);
}