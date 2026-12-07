package androidx.compose.material;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ModalBottomSheet.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/material/me;", "", "<init>", "(Ljava/lang/String;I)V", "Hidden", "Expanded", "HalfExpanded", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class me {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ me[] $VALUES;
    public static final me Hidden = new me("Hidden", 0);
    public static final me Expanded = new me("Expanded", 1);
    public static final me HalfExpanded = new me("HalfExpanded", 2);

    static {
        me[] meVarArrA = a();
        $VALUES = meVarArrA;
        $ENTRIES = EnumEntriesKt.c(meVarArrA);
    }

    private me(String str, int i10) {
    }

    private static final /* synthetic */ me[] a() {
        return new me[]{Hidden, Expanded, HalfExpanded};
    }

    @qd.l
    public static EnumEntries<me> b() {
        return $ENTRIES;
    }

    public static me valueOf(String str) {
        return (me) Enum.valueOf(me.class, str);
    }

    public static me[] values() {
        return (me[]) $VALUES.clone();
    }
}