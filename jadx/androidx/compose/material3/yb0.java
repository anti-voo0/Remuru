package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: WideNavigationRailState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/material3/yb0;", "", "<init>", "(Ljava/lang/String;I)V", "Collapsed", "Expanded", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class yb0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ yb0[] $VALUES;
    public static final yb0 Collapsed = new yb0("Collapsed", 0);
    public static final yb0 Expanded = new yb0("Expanded", 1);

    static {
        yb0[] yb0VarArrA = a();
        $VALUES = yb0VarArrA;
        $ENTRIES = EnumEntriesKt.c(yb0VarArrA);
    }

    private yb0(String str, int i10) {
    }

    private static final /* synthetic */ yb0[] a() {
        return new yb0[]{Collapsed, Expanded};
    }

    @qd.l
    public static EnumEntries<yb0> b() {
        return $ENTRIES;
    }

    public static yb0 valueOf(String str) {
        return (yb0) Enum.valueOf(yb0.class, str);
    }

    public static yb0[] values() {
        return (yb0[]) $VALUES.clone();
    }
}