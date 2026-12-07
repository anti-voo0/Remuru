package androidx.compose.material;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SwipeToDismiss.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/material/z7;", "", "<init>", "(Ljava/lang/String;I)V", "Default", "DismissedToEnd", "DismissedToStart", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class z7 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ z7[] $VALUES;
    public static final z7 Default = new z7("Default", 0);
    public static final z7 DismissedToEnd = new z7("DismissedToEnd", 1);
    public static final z7 DismissedToStart = new z7("DismissedToStart", 2);

    static {
        z7[] z7VarArrA = a();
        $VALUES = z7VarArrA;
        $ENTRIES = EnumEntriesKt.c(z7VarArrA);
    }

    private z7(String str, int i10) {
    }

    private static final /* synthetic */ z7[] a() {
        return new z7[]{Default, DismissedToEnd, DismissedToStart};
    }

    @qd.l
    public static EnumEntries<z7> b() {
        return $ENTRIES;
    }

    public static z7 valueOf(String str) {
        return (z7) Enum.valueOf(z7.class, str);
    }

    public static z7[] values() {
        return (z7[]) $VALUES.clone();
    }
}