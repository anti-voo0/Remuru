package androidx.compose.material;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Drawer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/material/x9;", "", "<init>", "(Ljava/lang/String;I)V", "Closed", "Open", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class x9 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ x9[] $VALUES;
    public static final x9 Closed = new x9("Closed", 0);
    public static final x9 Open = new x9("Open", 1);

    static {
        x9[] x9VarArrA = a();
        $VALUES = x9VarArrA;
        $ENTRIES = EnumEntriesKt.c(x9VarArrA);
    }

    private x9(String str, int i10) {
    }

    private static final /* synthetic */ x9[] a() {
        return new x9[]{Closed, Open};
    }

    @qd.l
    public static EnumEntries<x9> b() {
        return $ENTRIES;
    }

    public static x9 valueOf(String str) {
        return (x9) Enum.valueOf(x9.class, str);
    }

    public static x9[] values() {
        return (x9[]) $VALUES.clone();
    }
}