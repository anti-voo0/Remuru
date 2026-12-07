package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CoreTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/m4;", "", "<init>", "(Ljava/lang/String;I)V", "Cursor", "SelectionStart", "SelectionEnd", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class m4 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ m4[] $VALUES;
    public static final m4 Cursor = new m4("Cursor", 0);
    public static final m4 SelectionStart = new m4("SelectionStart", 1);
    public static final m4 SelectionEnd = new m4("SelectionEnd", 2);

    static {
        m4[] m4VarArrA = a();
        $VALUES = m4VarArrA;
        $ENTRIES = EnumEntriesKt.c(m4VarArrA);
    }

    private m4(String str, int i10) {
    }

    private static final /* synthetic */ m4[] a() {
        return new m4[]{Cursor, SelectionStart, SelectionEnd};
    }

    @qd.l
    public static EnumEntries<m4> b() {
        return $ENTRIES;
    }

    public static m4 valueOf(String str) {
        return (m4) Enum.valueOf(m4.class, str);
    }

    public static m4[] values() {
        return (m4[]) $VALUES.clone();
    }
}