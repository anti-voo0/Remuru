package androidx.compose.material;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SwipeToDismiss.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/material/u7;", "", "<init>", "(Ljava/lang/String;I)V", "StartToEnd", "EndToStart", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class u7 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ u7[] $VALUES;
    public static final u7 StartToEnd = new u7("StartToEnd", 0);
    public static final u7 EndToStart = new u7("EndToStart", 1);

    static {
        u7[] u7VarArrA = a();
        $VALUES = u7VarArrA;
        $ENTRIES = EnumEntriesKt.c(u7VarArrA);
    }

    private u7(String str, int i10) {
    }

    private static final /* synthetic */ u7[] a() {
        return new u7[]{StartToEnd, EndToStart};
    }

    @qd.l
    public static EnumEntries<u7> b() {
        return $ENTRIES;
    }

    public static u7 valueOf(String str) {
        return (u7) Enum.valueOf(u7.class, str);
    }

    public static u7[] values() {
        return (u7[]) $VALUES.clone();
    }
}