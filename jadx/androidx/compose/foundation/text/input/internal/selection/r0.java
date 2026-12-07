package androidx.compose.foundation.text.input.internal.selection;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TextFieldSelectionState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/r0;", "", "<init>", "(Ljava/lang/String;I)V", "None", "Cursor", "Selection", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class r0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ r0[] $VALUES;
    public static final r0 None = new r0("None", 0);
    public static final r0 Cursor = new r0("Cursor", 1);
    public static final r0 Selection = new r0("Selection", 2);

    static {
        r0[] r0VarArrA = a();
        $VALUES = r0VarArrA;
        $ENTRIES = EnumEntriesKt.c(r0VarArrA);
    }

    private r0(String str, int i10) {
    }

    private static final /* synthetic */ r0[] a() {
        return new r0[]{None, Cursor, Selection};
    }

    @qd.l
    public static EnumEntries<r0> b() {
        return $ENTRIES;
    }

    public static r0 valueOf(String str) {
        return (r0) Enum.valueOf(r0.class, str);
    }

    public static r0[] values() {
        return (r0[]) $VALUES.clone();
    }
}