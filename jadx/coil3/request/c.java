package coil3.request;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CachePolicy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcoil3/request/c;", "", "", "readEnabled", "writeEnabled", "<init>", "(Ljava/lang/String;IZZ)V", "Z", "c", "()Z", "d", "ENABLED", "READ_ONLY", "WRITE_ONLY", "DISABLED", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    private final boolean readEnabled;
    private final boolean writeEnabled;
    public static final c ENABLED = new c("ENABLED", 0, true, true);
    public static final c READ_ONLY = new c("READ_ONLY", 1, true, false);
    public static final c WRITE_ONLY = new c("WRITE_ONLY", 2, false, true);
    public static final c DISABLED = new c("DISABLED", 3, false, false);

    static {
        c[] cVarArrA = a();
        $VALUES = cVarArrA;
        $ENTRIES = EnumEntriesKt.c(cVarArrA);
    }

    private c(String str, int i10, boolean z10, boolean z11) {
        this.readEnabled = z10;
        this.writeEnabled = z11;
    }

    private static final /* synthetic */ c[] a() {
        return new c[]{ENABLED, READ_ONLY, WRITE_ONLY, DISABLED};
    }

    @qd.l
    public static EnumEntries<c> b() {
        return $ENTRIES;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    public final boolean c() {
        return this.readEnabled;
    }

    public final boolean d() {
        return this.writeEnabled;
    }
}