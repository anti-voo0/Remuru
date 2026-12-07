package g4;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: WindowHeightSizeClass.kt */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated(message = "WindowHeightSizeClass will not be developed further, use WindowSizeClass instead.")
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lg4/a;", "", "", "rawValue", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "I", "b", "window-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    public static final C1053a f96915b = new C1053a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    @JvmField
    public static final a f96916c = new a(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    @JvmField
    public static final a f96917d = new a(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    @JvmField
    public static final a f96918e = new a(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f96919a;

    /* JADX INFO: renamed from: g4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WindowHeightSizeClass.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u0012\u0004\b\u000b\u0010\u0003R\u001a\u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\n\u0012\u0004\b\r\u0010\u0003R\u001a\u0010\u000e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u0012\u0004\b\u000f\u0010\u0003¨\u0006\u0010"}, d2 = {"Lg4/a$a;", "", "<init>", "()V", "", "dpHeight", "Lg4/a;", "a", "(F)Lg4/a;", "COMPACT", "Lg4/a;", "b", "MEDIUM", "d", "EXPANDED", "c", "window-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWindowHeightSizeClass.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowHeightSizeClass.kt\nandroidx/window/core/layout/WindowHeightSizeClass$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n1#2:95\n*E\n"})
    public static final class C1053a {
        private C1053a() {
        }

        @Deprecated(message = "WindowHeightSizeClass not be developed further.")
        public static /* synthetic */ void b() {
        }

        @Deprecated(message = "WindowHeightSizeClass not be developed further.")
        public static /* synthetic */ void c() {
        }

        @Deprecated(message = "WindowHeightSizeClass not be developed further.")
        public static /* synthetic */ void d() {
        }

        @Deprecated(message = "WindowHeightSizeClass not be developed further.")
        @l
        public final a a(float f10) {
            if (f10 >= 0.0f) {
                return f10 < 480.0f ? a.f96916c : f10 < 900.0f ? a.f96917d : a.f96918e;
            }
            throw new IllegalArgumentException(("Height must be positive, received " + f10).toString());
        }

        public C1053a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private a(int i10) {
        this.f96919a = i10;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && a.class == obj.getClass() && this.f96919a == ((a) obj).f96919a;
    }

    public int hashCode() {
        return this.f96919a;
    }

    @l
    public String toString() {
        return "WindowHeightSizeClass: ".concat(equals(f96916c) ? "COMPACT" : equals(f96917d) ? "MEDIUM" : equals(f96918e) ? "EXPANDED" : "UNKNOWN");
    }
}