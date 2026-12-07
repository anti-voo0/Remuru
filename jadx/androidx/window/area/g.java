package androidx.window.area;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WindowAreaCapability.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.window.core.f
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0015\u0012B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/window/area/g;", "", "Landroidx/window/area/g$a;", "operation", "Landroidx/window/area/g$b;", "status", "<init>", "(Landroidx/window/area/g$a;Landroidx/window/area/g$b;)V", "", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Landroidx/window/area/g$a;", "()Landroidx/window/area/g$a;", "b", "Landroidx/window/area/g$b;", "()Landroidx/window/area/g$b;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final a f64142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final b f64143b;

    /* JADX INFO: compiled from: WindowAreaCapability.kt */
    @androidx.window.core.f
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/window/area/g$a;", "", "", "description", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final C0624a f64144b = new C0624a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final a f64145c = new a("TRANSFER");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final a f64146d = new a("PRESENT");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f64147a;

        /* JADX INFO: renamed from: androidx.window.area.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WindowAreaCapability.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/window/area/g$a$a;", "", "<init>", "()V", "Landroidx/window/area/g$a;", "OPERATION_TRANSFER_ACTIVITY_TO_AREA", "Landroidx/window/area/g$a;", "OPERATION_PRESENT_ON_AREA", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0624a {
            private C0624a() {
            }

            public C0624a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private a(String str) {
            this.f64147a = str;
        }

        @qd.l
        public String toString() {
            return this.f64147a;
        }
    }

    /* JADX INFO: compiled from: WindowAreaCapability.kt */
    @androidx.window.core.f
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/window/area/g$b;", "", "", "description", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final a f64148b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private static final b f64149c = new b("UNKNOWN");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final b f64150d = new b("UNSUPPORTED");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final b f64151e = new b("UNAVAILABLE");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final b f64152f = new b("AVAILABLE");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final b f64153g = new b("ACTIVE");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f64154a;

        /* JADX INFO: compiled from: WindowAreaCapability.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Landroidx/window/area/g$b$a;", "", "<init>", "()V", "Landroidx/window/area/g$b;", "WINDOW_AREA_STATUS_UNKNOWN", "Landroidx/window/area/g$b;", "a", "()Landroidx/window/area/g$b;", "WINDOW_AREA_STATUS_UNSUPPORTED", "WINDOW_AREA_STATUS_UNAVAILABLE", "WINDOW_AREA_STATUS_AVAILABLE", "WINDOW_AREA_STATUS_ACTIVE", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            @qd.l
            public final b a() {
                return b.f64149c;
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private b(String str) {
            this.f64154a = str;
        }

        @qd.l
        public String toString() {
            return this.f64154a;
        }
    }

    public g(@qd.l a operation, @qd.l b status) {
        Intrinsics.p(operation, "operation");
        Intrinsics.p(status, "status");
        this.f64142a = operation;
        this.f64143b = status;
    }

    @qd.l
    public final a a() {
        return this.f64142a;
    }

    @qd.l
    public final b b() {
        return this.f64143b;
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.g(this.f64142a, gVar.f64142a) && Intrinsics.g(this.f64143b, gVar.f64143b);
    }

    public int hashCode() {
        return this.f64143b.hashCode() + (this.f64142a.hashCode() * 31);
    }

    @qd.l
    public String toString() {
        return "Operation: " + this.f64142a + ": Status: " + this.f64143b;
    }
}