package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SwipeToDismissBox.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/material3/n20;", "", "<init>", "(Ljava/lang/String;I)V", "StartToEnd", "EndToStart", "Settled", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class n20 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ n20[] $VALUES;
    public static final n20 StartToEnd = new n20("StartToEnd", 0);
    public static final n20 EndToStart = new n20("EndToStart", 1);
    public static final n20 Settled = new n20("Settled", 2);

    static {
        n20[] n20VarArrA = a();
        $VALUES = n20VarArrA;
        $ENTRIES = EnumEntriesKt.c(n20VarArrA);
    }

    private n20(String str, int i10) {
    }

    private static final /* synthetic */ n20[] a() {
        return new n20[]{StartToEnd, EndToStart, Settled};
    }

    @qd.l
    public static EnumEntries<n20> b() {
        return $ENTRIES;
    }

    public static n20 valueOf(String str) {
        return (n20) Enum.valueOf(n20.class, str);
    }

    public static n20[] values() {
        return (n20[]) $VALUES.clone();
    }
}