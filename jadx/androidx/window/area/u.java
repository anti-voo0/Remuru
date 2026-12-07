package androidx.window.area;

import android.os.Binder;
import androidx.window.area.g;
import androidx.window.extensions.area.ExtensionWindowAreaPresentation;
import androidx.window.extensions.area.WindowAreaComponent;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WindowAreaInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.window.core.f
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0010J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R6\u00100\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00110,j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0011`-8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010.\u001a\u0004\b*\u0010/¨\u00061"}, d2 = {"Landroidx/window/area/u;", "", "Landroidx/window/layout/w;", "metrics", "Landroidx/window/area/u$a;", "type", "Landroid/os/Binder;", "token", "Landroidx/window/extensions/area/WindowAreaComponent;", "windowAreaComponent", "<init>", "(Landroidx/window/layout/w;Landroidx/window/area/u$a;Landroid/os/Binder;Landroidx/window/extensions/area/WindowAreaComponent;)V", "Landroidx/window/area/g$a;", "operation", "Landroidx/window/area/w;", "a", "(Landroidx/window/area/g$a;)Landroidx/window/area/w;", "Landroidx/window/area/g;", "c", "(Landroidx/window/area/g$a;)Landroidx/window/area/g;", "b", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/window/layout/w;", "e", "()Landroidx/window/layout/w;", "h", "(Landroidx/window/layout/w;)V", "Landroidx/window/area/u$a;", "g", "()Landroidx/window/area/u$a;", "Landroid/os/Binder;", "f", "()Landroid/os/Binder;", "d", "Landroidx/window/extensions/area/WindowAreaComponent;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "()Ljava/util/HashMap;", "capabilityMap", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private androidx.window.layout.w f64198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final a f64199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Binder f64200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final WindowAreaComponent f64201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final HashMap<g.a, g> f64202e;

    /* JADX INFO: compiled from: WindowAreaInfo.kt */
    @androidx.window.core.f
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/window/area/u$a;", "", "", "description", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final C0625a f64203b = new C0625a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final a f64204c = new a("REAR FACING");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f64205a;

        /* JADX INFO: renamed from: androidx.window.area.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WindowAreaInfo.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/window/area/u$a$a;", "", "<init>", "()V", "Landroidx/window/area/u$a;", "TYPE_REAR_FACING", "Landroidx/window/area/u$a;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0625a {
            private C0625a() {
            }

            public C0625a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private a(String str) {
            this.f64205a = str;
        }

        @qd.l
        public String toString() {
            return this.f64205a;
        }
    }

    public u(@qd.l androidx.window.layout.w metrics, @qd.l a type, @qd.l Binder token, @qd.l WindowAreaComponent windowAreaComponent) {
        Intrinsics.p(metrics, "metrics");
        Intrinsics.p(type, "type");
        Intrinsics.p(token, "token");
        Intrinsics.p(windowAreaComponent, "windowAreaComponent");
        this.f64198a = metrics;
        this.f64199b = type;
        this.f64200c = token;
        this.f64201d = windowAreaComponent;
        this.f64202e = new HashMap<>();
    }

    private final w a(g.a aVar) {
        if (Intrinsics.g(aVar, g.a.f64145c)) {
            return new d(this.f64201d);
        }
        if (!Intrinsics.g(aVar, g.a.f64146d)) {
            throw new IllegalArgumentException("Invalid operation provided");
        }
        WindowAreaComponent windowAreaComponent = this.f64201d;
        ExtensionWindowAreaPresentation rearDisplayPresentation = windowAreaComponent.getRearDisplayPresentation();
        Intrinsics.m(rearDisplayPresentation);
        return new c(windowAreaComponent, rearDisplayPresentation, androidx.window.core.h.f64296a.a());
    }

    @qd.m
    public final w b(@qd.l g.a operation) {
        Intrinsics.p(operation, "operation");
        if (!Intrinsics.g(c(operation).b(), g.b.f64153g)) {
            throw new IllegalStateException("No session is currently active");
        }
        if (Intrinsics.g(this.f64199b, a.f64204c)) {
            return a(operation);
        }
        return null;
    }

    @qd.l
    public final g c(@qd.l g.a operation) {
        Intrinsics.p(operation, "operation");
        g gVar = this.f64202e.get(operation);
        return gVar == null ? new g(operation, g.b.f64150d) : gVar;
    }

    @qd.l
    public final HashMap<g.a, g> d() {
        return this.f64202e;
    }

    @qd.l
    public final androidx.window.layout.w e() {
        return this.f64198a;
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.g(this.f64198a, uVar.f64198a) && Intrinsics.g(this.f64199b, uVar.f64199b) && Intrinsics.g(this.f64202e.entrySet(), uVar.f64202e.entrySet());
    }

    @qd.l
    public final Binder f() {
        return this.f64200c;
    }

    @qd.l
    public final a g() {
        return this.f64199b;
    }

    public final void h(@qd.l androidx.window.layout.w wVar) {
        Intrinsics.p(wVar, "<set-?>");
        this.f64198a = wVar;
    }

    public int hashCode() {
        return this.f64202e.entrySet().hashCode() + ((this.f64199b.hashCode() + (this.f64198a.hashCode() * 31)) * 31);
    }

    @qd.l
    public String toString() {
        return "WindowAreaInfo{ Metrics: " + this.f64198a + ", type: " + this.f64199b + ", Capabilities: " + this.f64202e.entrySet() + " }";
    }
}