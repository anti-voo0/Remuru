package androidx.compose.material;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TabRow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/material/yn;", "", "<init>", "(Ljava/lang/String;I)V", "Tabs", "Divider", "Indicator", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class yn {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ yn[] $VALUES;
    public static final yn Tabs = new yn("Tabs", 0);
    public static final yn Divider = new yn("Divider", 1);
    public static final yn Indicator = new yn("Indicator", 2);

    static {
        yn[] ynVarArrA = a();
        $VALUES = ynVarArrA;
        $ENTRIES = EnumEntriesKt.c(ynVarArrA);
    }

    private yn(String str, int i10) {
    }

    private static final /* synthetic */ yn[] a() {
        return new yn[]{Tabs, Divider, Indicator};
    }

    @qd.l
    public static EnumEntries<yn> b() {
        return $ENTRIES;
    }

    public static yn valueOf(String str) {
        return (yn) Enum.valueOf(yn.class, str);
    }

    public static yn[] values() {
        return (yn[]) $VALUES.clone();
    }
}