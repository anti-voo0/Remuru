package androidx.compose.material;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Drawer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/material/b3;", "", "<init>", "(Ljava/lang/String;I)V", "Closed", "Open", "Expanded", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b3 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ b3[] $VALUES;
    public static final b3 Closed = new b3("Closed", 0);
    public static final b3 Open = new b3("Open", 1);
    public static final b3 Expanded = new b3("Expanded", 2);

    static {
        b3[] b3VarArrA = a();
        $VALUES = b3VarArrA;
        $ENTRIES = EnumEntriesKt.c(b3VarArrA);
    }

    private b3(String str, int i10) {
    }

    private static final /* synthetic */ b3[] a() {
        return new b3[]{Closed, Open, Expanded};
    }

    @qd.l
    public static EnumEntries<b3> b() {
        return $ENTRIES;
    }

    public static b3 valueOf(String str) {
        return (b3) Enum.valueOf(b3.class, str);
    }

    public static b3[] values() {
        return (b3[]) $VALUES.clone();
    }
}