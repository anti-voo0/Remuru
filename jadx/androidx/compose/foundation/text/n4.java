package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CoreTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/n4;", "", "<init>", "(Ljava/lang/String;I)V", "None", "Selection", "Cursor", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n4 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ n4[] $VALUES;
    public static final n4 None = new n4("None", 0);
    public static final n4 Selection = new n4("Selection", 1);
    public static final n4 Cursor = new n4("Cursor", 2);

    static {
        n4[] n4VarArrA = a();
        $VALUES = n4VarArrA;
        $ENTRIES = EnumEntriesKt.c(n4VarArrA);
    }

    private n4(String str, int i10) {
    }

    private static final /* synthetic */ n4[] a() {
        return new n4[]{None, Selection, Cursor};
    }

    @qd.l
    public static EnumEntries<n4> b() {
        return $ENTRIES;
    }

    public static n4 valueOf(String str) {
        return (n4) Enum.valueOf(n4.class, str);
    }

    public static n4[] values() {
        return (n4[]) $VALUES.clone();
    }
}