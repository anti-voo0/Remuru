package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TransformedTextFieldState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/text/input/internal/r3;", "", "<init>", "(Ljava/lang/String;I)V", "Untransformed", "Insertion", "Replacement", "Deletion", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class r3 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ r3[] $VALUES;
    public static final r3 Untransformed = new r3("Untransformed", 0);
    public static final r3 Insertion = new r3("Insertion", 1);
    public static final r3 Replacement = new r3("Replacement", 2);
    public static final r3 Deletion = new r3("Deletion", 3);

    static {
        r3[] r3VarArrA = a();
        $VALUES = r3VarArrA;
        $ENTRIES = EnumEntriesKt.c(r3VarArrA);
    }

    private r3(String str, int i10) {
    }

    private static final /* synthetic */ r3[] a() {
        return new r3[]{Untransformed, Insertion, Replacement, Deletion};
    }

    @qd.l
    public static EnumEntries<r3> b() {
        return $ENTRIES;
    }

    public static r3 valueOf(String str) {
        return (r3) Enum.valueOf(r3.class, str);
    }

    public static r3[] values() {
        return (r3[]) $VALUES.clone();
    }
}