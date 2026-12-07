package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/material3/xs;", "", "<init>", "(Ljava/lang/String;I)V", "ENDTHUMB", "STARTTHUMB", "TRACK", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class xs {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ xs[] $VALUES;
    public static final xs ENDTHUMB = new xs("ENDTHUMB", 0);
    public static final xs STARTTHUMB = new xs("STARTTHUMB", 1);
    public static final xs TRACK = new xs("TRACK", 2);

    static {
        xs[] xsVarArrA = a();
        $VALUES = xsVarArrA;
        $ENTRIES = EnumEntriesKt.c(xsVarArrA);
    }

    private xs(String str, int i10) {
    }

    private static final /* synthetic */ xs[] a() {
        return new xs[]{ENDTHUMB, STARTTHUMB, TRACK};
    }

    @qd.l
    public static EnumEntries<xs> b() {
        return $ENTRIES;
    }

    public static xs valueOf(String str) {
        return (xs) Enum.valueOf(xs.class, str);
    }

    public static xs[] values() {
        return (xs[]) $VALUES.clone();
    }
}