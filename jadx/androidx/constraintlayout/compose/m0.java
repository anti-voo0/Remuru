package androidx.constraintlayout.compose;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bf\u0018\u0000 \u00022\u00020\u0001:\u0004\u0002\u0003\u0004\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Landroidx/constraintlayout/compose/m0;", "", "a", "b", "c", "d", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final b f38148a = b.f38149a;

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/constraintlayout/compose/m0$a;", "Landroidx/constraintlayout/compose/m0;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface a extends m0 {
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u000bR\u0011\u0010\u0016\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0019\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u001d\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, d2 = {"Landroidx/constraintlayout/compose/m0$b;", "", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "dp", "Landroidx/constraintlayout/compose/m0$d;", "f", "(F)Landroidx/constraintlayout/compose/m0$d;", "Landroidx/constraintlayout/compose/m0;", "h", "(F)Landroidx/constraintlayout/compose/m0;", "", "ratio", "g", "(Ljava/lang/String;)Landroidx/constraintlayout/compose/m0;", "", "percent", "e", "Landroidx/constraintlayout/compose/m0$a;", "c", "()Landroidx/constraintlayout/compose/m0$a;", "preferredWrapContent", "d", "()Landroidx/constraintlayout/compose/m0;", "wrapContent", "b", "matchParent", "a", "fillToConstraints", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nConstraintLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/Dimension$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2303:1\n1#2:2304\n*E\n"})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f38149a = new b();

        private b() {
        }

        @qd.l
        public final a a() {
            return new n0("spread");
        }

        @qd.l
        public final m0 b() {
            return new n0("parent");
        }

        @qd.l
        public final a c() {
            return new n0("preferWrap");
        }

        @qd.l
        public final m0 d() {
            return new n0("wrap");
        }

        @qd.l
        public final m0 e(float f10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(f10 * 100.0f);
            sb2.append('%');
            return new n0(sb2.toString());
        }

        @qd.l
        public final d f(float f10) {
            n0 n0Var = new n0("spread");
            n0Var.b().d(f10);
            return n0Var;
        }

        @qd.l
        public final m0 g(@qd.l String str) {
            return new n0(str);
        }

        @qd.l
        public final m0 h(float f10) {
            return new n0(f10, (DefaultConstructorMarker) null);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/constraintlayout/compose/m0$c;", "Landroidx/constraintlayout/compose/m0;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface c extends m0 {
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Landroidx/constraintlayout/compose/m0$d;", "Landroidx/constraintlayout/compose/m0;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface d extends m0 {
    }
}