package androidx.paging;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Separators.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/paging/g5;", "", "<init>", "(Ljava/lang/String;I)V", "FULLY_COMPLETE", "SOURCE_COMPLETE", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class g5 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ g5[] $VALUES;
    public static final g5 FULLY_COMPLETE = new g5("FULLY_COMPLETE", 0);
    public static final g5 SOURCE_COMPLETE = new g5("SOURCE_COMPLETE", 1);

    static {
        g5[] g5VarArrA = a();
        $VALUES = g5VarArrA;
        $ENTRIES = EnumEntriesKt.c(g5VarArrA);
    }

    private g5(String str, int i10) {
    }

    private static final /* synthetic */ g5[] a() {
        return new g5[]{FULLY_COMPLETE, SOURCE_COMPLETE};
    }

    @qd.l
    public static EnumEntries<g5> b() {
        return $ENTRIES;
    }

    public static g5 valueOf(String str) {
        return (g5) Enum.valueOf(g5.class, str);
    }

    public static g5[] values() {
        return (g5[]) $VALUES.clone();
    }
}