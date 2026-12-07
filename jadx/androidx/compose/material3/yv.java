package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SearchBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/material3/yv;", "", "<init>", "(Ljava/lang/String;I)V", "Collapsed", "Expanded", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@af
public final class yv {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ yv[] $VALUES;
    public static final yv Collapsed = new yv("Collapsed", 0);
    public static final yv Expanded = new yv("Expanded", 1);

    static {
        yv[] yvVarArrA = a();
        $VALUES = yvVarArrA;
        $ENTRIES = EnumEntriesKt.c(yvVarArrA);
    }

    private yv(String str, int i10) {
    }

    private static final /* synthetic */ yv[] a() {
        return new yv[]{Collapsed, Expanded};
    }

    @qd.l
    public static EnumEntries<yv> b() {
        return $ENTRIES;
    }

    public static yv valueOf(String str) {
        return (yv) Enum.valueOf(yv.class, str);
    }

    public static yv[] values() {
        return (yv[]) $VALUES.clone();
    }
}