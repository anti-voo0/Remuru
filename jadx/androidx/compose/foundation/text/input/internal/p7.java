package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TransformedTextFieldState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/text/input/internal/p7;", "", "<init>", "(Ljava/lang/String;I)V", "Start", "End", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p7 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ p7[] $VALUES;
    public static final p7 Start = new p7("Start", 0);
    public static final p7 End = new p7("End", 1);

    static {
        p7[] p7VarArrA = a();
        $VALUES = p7VarArrA;
        $ENTRIES = EnumEntriesKt.c(p7VarArrA);
    }

    private p7(String str, int i10) {
    }

    private static final /* synthetic */ p7[] a() {
        return new p7[]{Start, End};
    }

    @qd.l
    public static EnumEntries<p7> b() {
        return $ENTRIES;
    }

    public static p7 valueOf(String str) {
        return (p7) Enum.valueOf(p7.class, str);
    }

    public static p7[] values() {
        return (p7[]) $VALUES.clone();
    }
}