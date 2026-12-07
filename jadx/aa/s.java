package aa;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SnapshotDataEntity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Laa/s;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "c", "()I", "CameraSnapshot", "ScreenSnapshot", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class s {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ s[] $VALUES;
    public static final s CameraSnapshot = new s("CameraSnapshot", 0, 1);
    public static final s ScreenSnapshot = new s("ScreenSnapshot", 1, 2);
    private final int value;

    static {
        s[] sVarArrA = a();
        $VALUES = sVarArrA;
        $ENTRIES = EnumEntriesKt.c(sVarArrA);
    }

    private s(String str, int i10, int i11) {
        this.value = i11;
    }

    private static final /* synthetic */ s[] a() {
        return new s[]{CameraSnapshot, ScreenSnapshot};
    }

    @qd.l
    public static EnumEntries<s> b() {
        return $ENTRIES;
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) $VALUES.clone();
    }

    public final int c() {
        return this.value;
    }
}