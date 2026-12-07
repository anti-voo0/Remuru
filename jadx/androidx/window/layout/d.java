package androidx.window.layout;

import android.graphics.Rect;
import androidx.window.layout.c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: HardwareFoldingFeature.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0002\u0015\u0017B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010#R\u0014\u0010'\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010&R\u0014\u0010*\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010)¨\u0006+"}, d2 = {"Landroidx/window/layout/d;", "Landroidx/window/layout/c;", "Landroidx/window/core/c;", "featureBounds", "Landroidx/window/layout/d$b;", "type", "Landroidx/window/layout/c$c;", "state", "<init>", "(Landroidx/window/core/c;Landroidx/window/layout/d$b;Landroidx/window/layout/c$c;)V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Landroidx/window/core/c;", "b", "Landroidx/window/layout/d$b;", "d", "()Landroidx/window/layout/d$b;", "c", "Landroidx/window/layout/c$c;", "getState", "()Landroidx/window/layout/c$c;", "Landroid/graphics/Rect;", "getBounds", "()Landroid/graphics/Rect;", "bounds", "()Z", "isSeparating", "Landroidx/window/layout/c$a;", "()Landroidx/window/layout/c$a;", "occlusionType", "Landroidx/window/layout/c$b;", "()Landroidx/window/layout/c$b;", "orientation", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f64793d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.window.core.c f64794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final b f64795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final c.C0638c f64796c;

    /* JADX INFO: compiled from: HardwareFoldingFeature.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/window/layout/d$a;", "", "<init>", "()V", "Landroidx/window/core/c;", "bounds", "", "a", "(Landroidx/window/core/c;)V", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHardwareFoldingFeature.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HardwareFoldingFeature.kt\nandroidx/window/layout/HardwareFoldingFeature$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
    public static final class a {
        private a() {
        }

        public final void a(@qd.l androidx.window.core.c bounds) {
            Intrinsics.p(bounds, "bounds");
            if (bounds.g() == 0 && bounds.c() == 0) {
                throw new IllegalArgumentException("Bounds must be non zero");
            }
            if (bounds.d() != 0 && bounds.f() != 0) {
                throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
            }
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: HardwareFoldingFeature.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0000\u0018\u0000 \n2\u00020\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/window/layout/d$b;", "", "", "description", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final a f64797b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private static final b f64798c = new b("FOLD");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private static final b f64799d = new b("HINGE");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f64800a;

        /* JADX INFO: compiled from: HardwareFoldingFeature.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Landroidx/window/layout/d$b$a;", "", "<init>", "()V", "Landroidx/window/layout/d$b;", "FOLD", "Landroidx/window/layout/d$b;", "a", "()Landroidx/window/layout/d$b;", "HINGE", "b", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            @qd.l
            public final b a() {
                return b.f64798c;
            }

            @qd.l
            public final b b() {
                return b.f64799d;
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private b(String str) {
            this.f64800a = str;
        }

        @qd.l
        public String toString() {
            return this.f64800a;
        }
    }

    public d(@qd.l androidx.window.core.c featureBounds, @qd.l b type, @qd.l c.C0638c state) {
        Intrinsics.p(featureBounds, "featureBounds");
        Intrinsics.p(type, "type");
        Intrinsics.p(state, "state");
        this.f64794a = featureBounds;
        this.f64795b = type;
        this.f64796c = state;
        f64793d.a(featureBounds);
    }

    @Override // androidx.window.layout.c
    @qd.l
    public c.b a() {
        return this.f64794a.g() > this.f64794a.c() ? c.b.f64787d : c.b.f64786c;
    }

    @Override // androidx.window.layout.c
    public boolean b() {
        b bVar = this.f64795b;
        b.a aVar = b.f64797b;
        aVar.getClass();
        if (Intrinsics.g(bVar, b.f64799d)) {
            return true;
        }
        b bVar2 = this.f64795b;
        aVar.getClass();
        return Intrinsics.g(bVar2, b.f64798c) && Intrinsics.g(this.f64796c, c.C0638c.f64791d);
    }

    @Override // androidx.window.layout.c
    @qd.l
    public c.a c() {
        return (this.f64794a.g() == 0 || this.f64794a.c() == 0) ? c.a.f64782c : c.a.f64783d;
    }

    @qd.l
    public final b d() {
        return this.f64795b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!d.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.n(obj, "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        d dVar = (d) obj;
        return Intrinsics.g(this.f64794a, dVar.f64794a) && Intrinsics.g(this.f64795b, dVar.f64795b) && Intrinsics.g(this.f64796c, dVar.f64796c);
    }

    @Override // androidx.window.layout.a
    @qd.l
    public Rect getBounds() {
        return this.f64794a.j();
    }

    @Override // androidx.window.layout.c
    @qd.l
    public c.C0638c getState() {
        return this.f64796c;
    }

    public int hashCode() {
        return this.f64796c.hashCode() + ((this.f64795b.hashCode() + (this.f64794a.hashCode() * 31)) * 31);
    }

    @qd.l
    public String toString() {
        return d.class.getSimpleName() + " { " + this.f64794a + ", type=" + this.f64795b + ", state=" + this.f64796c + " }";
    }
}