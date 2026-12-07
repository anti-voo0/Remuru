package androidx.compose.material;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TextFieldImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/material/wp;", "", "<init>", "(Ljava/lang/String;I)V", "Filled", "Outlined", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class wp {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ wp[] $VALUES;
    public static final wp Filled = new wp("Filled", 0);
    public static final wp Outlined = new wp("Outlined", 1);

    static {
        wp[] wpVarArrA = a();
        $VALUES = wpVarArrA;
        $ENTRIES = EnumEntriesKt.c(wpVarArrA);
    }

    private wp(String str, int i10) {
    }

    private static final /* synthetic */ wp[] a() {
        return new wp[]{Filled, Outlined};
    }

    @qd.l
    public static EnumEntries<wp> b() {
        return $ENTRIES;
    }

    public static wp valueOf(String str) {
        return (wp) Enum.valueOf(wp.class, str);
    }

    public static wp[] values() {
        return (wp[]) $VALUES.clone();
    }
}