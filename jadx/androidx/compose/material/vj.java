package androidx.compose.material;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/material/vj;", "", "<init>", "(Ljava/lang/String;I)V", "Short", "Long", "Indefinite", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class vj {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ vj[] $VALUES;
    public static final vj Short = new vj("Short", 0);
    public static final vj Long = new vj("Long", 1);
    public static final vj Indefinite = new vj("Indefinite", 2);

    static {
        vj[] vjVarArrA = a();
        $VALUES = vjVarArrA;
        $ENTRIES = EnumEntriesKt.c(vjVarArrA);
    }

    private vj(String str, int i10) {
    }

    private static final /* synthetic */ vj[] a() {
        return new vj[]{Short, Long, Indefinite};
    }

    @qd.l
    public static EnumEntries<vj> b() {
        return $ENTRIES;
    }

    public static vj valueOf(String str) {
        return (vj) Enum.valueOf(vj.class, str);
    }

    public static vj[] values() {
        return (vj[]) $VALUES.clone();
    }
}