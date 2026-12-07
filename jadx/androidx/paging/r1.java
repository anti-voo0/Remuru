package androidx.paging;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: LoadType.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/paging/r1;", "", "<init>", "(Ljava/lang/String;I)V", "REFRESH", "PREPEND", "APPEND", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class r1 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ r1[] $VALUES;
    public static final r1 REFRESH = new r1("REFRESH", 0);
    public static final r1 PREPEND = new r1("PREPEND", 1);
    public static final r1 APPEND = new r1("APPEND", 2);

    static {
        r1[] r1VarArrA = a();
        $VALUES = r1VarArrA;
        $ENTRIES = EnumEntriesKt.c(r1VarArrA);
    }

    private r1(String str, int i10) {
    }

    private static final /* synthetic */ r1[] a() {
        return new r1[]{REFRESH, PREPEND, APPEND};
    }

    @qd.l
    public static EnumEntries<r1> b() {
        return $ENTRIES;
    }

    public static r1 valueOf(String str) {
        return (r1) Enum.valueOf(r1.class, str);
    }

    public static r1[] values() {
        return (r1[]) $VALUES.clone();
    }
}