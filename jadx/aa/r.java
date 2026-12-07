package aa;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SnapshotDataEntity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Laa/r;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "c", "()I", "Init", "CapturingSnapshot", "UploadingSnapshot", "Success", "Failure", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class r {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ r[] $VALUES;
    private final int value;
    public static final r Init = new r("Init", 0, 0);
    public static final r CapturingSnapshot = new r("CapturingSnapshot", 1, 1);
    public static final r UploadingSnapshot = new r("UploadingSnapshot", 2, 2);
    public static final r Success = new r("Success", 3, 3);
    public static final r Failure = new r("Failure", 4, 4);

    static {
        r[] rVarArrA = a();
        $VALUES = rVarArrA;
        $ENTRIES = EnumEntriesKt.c(rVarArrA);
    }

    private r(String str, int i10, int i11) {
        this.value = i11;
    }

    private static final /* synthetic */ r[] a() {
        return new r[]{Init, CapturingSnapshot, UploadingSnapshot, Success, Failure};
    }

    @qd.l
    public static EnumEntries<r> b() {
        return $ENTRIES;
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) $VALUES.clone();
    }

    public final int c() {
        return this.value;
    }
}