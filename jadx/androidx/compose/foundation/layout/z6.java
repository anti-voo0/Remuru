package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Intrinsic.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/layout/z6;", "", "<init>", "(Ljava/lang/String;I)V", "Min", "Max", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class z6 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ z6[] $VALUES;
    public static final z6 Min = new z6("Min", 0);
    public static final z6 Max = new z6("Max", 1);

    static {
        z6[] z6VarArrA = a();
        $VALUES = z6VarArrA;
        $ENTRIES = EnumEntriesKt.c(z6VarArrA);
    }

    private z6(String str, int i10) {
    }

    private static final /* synthetic */ z6[] a() {
        return new z6[]{Min, Max};
    }

    @qd.l
    public static EnumEntries<z6> b() {
        return $ENTRIES;
    }

    public static z6 valueOf(String str) {
        return (z6) Enum.valueOf(z6.class, str);
    }

    public static z6[] values() {
        return (z6[]) $VALUES.clone();
    }
}