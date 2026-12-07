package androidx.compose.material;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: BottomSheetScaffold.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/material/r4;", "", "<init>", "(Ljava/lang/String;I)V", "Collapsed", "Expanded", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class r4 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ r4[] $VALUES;
    public static final r4 Collapsed = new r4("Collapsed", 0);
    public static final r4 Expanded = new r4("Expanded", 1);

    static {
        r4[] r4VarArrA = a();
        $VALUES = r4VarArrA;
        $ENTRIES = EnumEntriesKt.c(r4VarArrA);
    }

    private r4(String str, int i10) {
    }

    private static final /* synthetic */ r4[] a() {
        return new r4[]{Collapsed, Expanded};
    }

    @qd.l
    public static EnumEntries<r4> b() {
        return $ENTRIES;
    }

    public static r4 valueOf(String str) {
        return (r4) Enum.valueOf(r4.class, str);
    }

    public static r4[] values() {
        return (r4[]) $VALUES.clone();
    }
}