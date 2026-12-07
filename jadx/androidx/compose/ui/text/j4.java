package androidx.compose.ui.text;

import kotlin.Metadata;

/* JADX INFO: compiled from: TextInclusionStrategy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/j4;", "", "Lo0/j;", "textBounds", "rect", "", "a", "(Lo0/j;Lo0/j;)Z", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface j4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f36805a = a.f36806a;

    /* JADX INFO: compiled from: TextInclusionStrategy.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/text/j4$a;", "", "<init>", "()V", "Landroidx/compose/ui/text/j4;", "b", "Landroidx/compose/ui/text/j4;", "g", "()Landroidx/compose/ui/text/j4;", "AnyOverlap", "c", "h", "ContainsAll", "d", "i", "ContainsCenter", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f36806a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private static final j4 f36807b = new g4();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private static final j4 f36808c = new h4();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private static final j4 f36809d = new i4();

        private a() {
        }

        public static boolean c(o0.j jVar, o0.j jVar2) {
            return jVar.R(jVar2);
        }

        private static final boolean d(o0.j jVar, o0.j jVar2) {
            return jVar.R(jVar2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean e(o0.j jVar, o0.j jVar2) {
            return !jVar2.L() && jVar.t() >= jVar2.t() && jVar.x() <= jVar2.x() && jVar.B() >= jVar2.B() && jVar.j() <= jVar2.j();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean f(o0.j jVar, o0.j jVar2) {
            return jVar2.f(jVar.o());
        }

        @qd.l
        public final j4 g() {
            return f36807b;
        }

        @qd.l
        public final j4 h() {
            return f36808c;
        }

        @qd.l
        public final j4 i() {
            return f36809d;
        }
    }

    boolean a(@qd.l o0.j jVar, @qd.l o0.j jVar2);
}