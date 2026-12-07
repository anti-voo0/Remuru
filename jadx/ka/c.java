package ka;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: KidInitEvent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \f2\u00020\u0001:\u0002\n\bB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\tJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u0018"}, d2 = {"Lka/c;", "", "", "code", "", "msg", "<init>", "(ILjava/lang/String;)V", "a", "()I", "b", "()Ljava/lang/String;", "c", "(ILjava/lang/String;)Lka/c;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "e", "Ljava/lang/String;", "f", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    public static final a f107711c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f107712d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f107713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private final String f107714b;

    /* JADX INFO: compiled from: KidInitEvent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lka/c$a;", "", "<init>", "()V", "", "state", "", "a", "(I)Ljava/lang/String;", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @l
        public final String a(int i10) {
            return i10 == b.SUCCESS.c() ? "SUCCESS" : i10 == b.INIT_DEVICE_ERROR.c() ? "INIT_DEVICE_ERROR" : i10 == b.GET_TOKEN_ERROR.c() ? "GET_TOKEN_ERROR" : i10 == b.NETWORK_ERROR.c() ? "NETWORK_ERROR" : "Unknown state";
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: KidInitEvent.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lka/c$b;", "", "", "state", "<init>", "(Ljava/lang/String;II)V", "I", "c", "()I", "SUCCESS", "INIT_DEVICE_ERROR", "GET_TOKEN_ERROR", "NETWORK_ERROR", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        private final int state;
        public static final b SUCCESS = new b("SUCCESS", 0, 1);
        public static final b INIT_DEVICE_ERROR = new b("INIT_DEVICE_ERROR", 1, -1);
        public static final b GET_TOKEN_ERROR = new b("GET_TOKEN_ERROR", 2, -2);
        public static final b NETWORK_ERROR = new b("NETWORK_ERROR", 3, -3);

        static {
            b[] bVarArrA = a();
            $VALUES = bVarArrA;
            $ENTRIES = EnumEntriesKt.c(bVarArrA);
        }

        private b(String str, int i10, int i11) {
            this.state = i11;
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{SUCCESS, INIT_DEVICE_ERROR, GET_TOKEN_ERROR, NETWORK_ERROR};
        }

        @l
        public static EnumEntries<b> b() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        public final int c() {
            return this.state;
        }
    }

    public c(int i10, @m String str) {
        this.f107713a = i10;
        this.f107714b = str;
    }

    public static c d(c cVar, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = cVar.f107713a;
        }
        if ((i11 & 2) != 0) {
            str = cVar.f107714b;
        }
        cVar.getClass();
        return new c(i10, str);
    }

    public final int a() {
        return this.f107713a;
    }

    @m
    public final String b() {
        return this.f107714b;
    }

    @l
    public final c c(int i10, @m String str) {
        return new c(i10, str);
    }

    public final int e() {
        return this.f107713a;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f107713a == cVar.f107713a && Intrinsics.g(this.f107714b, cVar.f107714b);
    }

    @m
    public final String f() {
        return this.f107714b;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f107713a) * 31;
        String str = this.f107714b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @l
    public String toString() {
        return "KidInitEvent(code=" + this.f107713a + ", msg=" + this.f107714b + ")";
    }

    public /* synthetic */ c(int i10, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? null : str);
    }
}