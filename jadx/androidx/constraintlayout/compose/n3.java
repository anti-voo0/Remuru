package androidx.constraintlayout.compose;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ConstraintLayoutBaseScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u0006B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/constraintlayout/compose/n3;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "b", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class n3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f38195c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f38199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f38194b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final n3 f38196d = new n3("visible");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final n3 f38197e = new n3("invisible");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final n3 f38198f = new n3("gone");

    /* JADX INFO: compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\bR \u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000e\u0010\b¨\u0006\u0010"}, d2 = {"Landroidx/constraintlayout/compose/n3$a;", "", "<init>", "()V", "Landroidx/constraintlayout/compose/n3;", "Visible", "Landroidx/constraintlayout/compose/n3;", "e", "()Landroidx/constraintlayout/compose/n3;", "f", "Invisible", "c", "d", "Gone", "a", "b", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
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

        @qd.l
        public final n3 a() {
            return n3.f38198f;
        }

        @qd.l
        public final n3 c() {
            return n3.f38197e;
        }

        @qd.l
        public final n3 e() {
            return n3.f38196d;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public n3(@qd.l String str) {
        this.f38199a = str;
    }

    @qd.l
    public final String d() {
        return this.f38199a;
    }
}