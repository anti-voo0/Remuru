package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TabRow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/material3/h40;", "", "<init>", "(Ljava/lang/String;I)V", "Tabs", "Divider", "Indicator", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class h40 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ h40[] $VALUES;
    public static final h40 Tabs = new h40("Tabs", 0);
    public static final h40 Divider = new h40("Divider", 1);
    public static final h40 Indicator = new h40("Indicator", 2);

    static {
        h40[] h40VarArrA = a();
        $VALUES = h40VarArrA;
        $ENTRIES = EnumEntriesKt.c(h40VarArrA);
    }

    private h40(String str, int i10) {
    }

    private static final /* synthetic */ h40[] a() {
        return new h40[]{Tabs, Divider, Indicator};
    }

    @qd.l
    public static EnumEntries<h40> b() {
        return $ENTRIES;
    }

    public static h40 valueOf(String str) {
        return (h40) Enum.valueOf(h40.class, str);
    }

    public static h40[] values() {
        return (h40[]) $VALUES.clone();
    }
}