package androidx.constraintlayout.compose;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ConstraintLayoutBaseScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\bB\u001d\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/constraintlayout/compose/m;", "", "", "name", "", "bias", "<init>", "(Ljava/lang/String;Ljava/lang/Float;)V", "a", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "b", "Ljava/lang/Float;", "d", "()Ljava/lang/Float;", "c", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f38141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f38142d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final m f38143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final m f38144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final m f38145g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f38146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final Float f38147b;

    /* JADX INFO: compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR \u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\n\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000b\u0010\fR \u0010\u000e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010\n\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u000f\u0010\fR \u0010\u0011\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\n\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0012\u0010\f¨\u0006\u0014"}, d2 = {"Landroidx/constraintlayout/compose/m$a;", "", "<init>", "()V", "", "bias", "Landroidx/constraintlayout/compose/m;", "a", "(F)Landroidx/constraintlayout/compose/m;", "Spread", "Landroidx/constraintlayout/compose/m;", "d", "()Landroidx/constraintlayout/compose/m;", "e", "SpreadInside", "f", "g", "Packed", "b", "c", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @a9
        public static /* synthetic */ void c() {
        }

        @a9
        public static /* synthetic */ void e() {
        }

        @a9
        public static /* synthetic */ void g() {
        }

        @a9
        @qd.l
        public final m a(float f10) {
            return new m("packed", Float.valueOf(f10));
        }

        @qd.l
        public final m b() {
            return m.f38145g;
        }

        @qd.l
        public final m d() {
            return m.f38143e;
        }

        @qd.l
        public final m f() {
            return m.f38144f;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        a aVar = new a();
        f38141c = aVar;
        int i10 = 2;
        f38143e = new m("spread", null, i10, 0 == true ? 1 : 0);
        f38144f = new m("spread_inside", 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f38145g = aVar.a(0.5f);
    }

    public m(@qd.l String str, @qd.m Float f10) {
        this.f38146a = str;
        this.f38147b = f10;
    }

    @qd.m
    public final Float d() {
        return this.f38147b;
    }

    @qd.l
    public final String e() {
        return this.f38146a;
    }

    public /* synthetic */ m(String str, Float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : f10);
    }
}