package androidx.compose.foundation.text.selection;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SelectionGestures.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/text/selection/s;", "", "<init>", "(Ljava/lang/String;I)V", "Up", "Drag", "Timeout", "Cancel", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class s {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ s[] $VALUES;
    public static final s Up = new s("Up", 0);
    public static final s Drag = new s("Drag", 1);
    public static final s Timeout = new s("Timeout", 2);
    public static final s Cancel = new s("Cancel", 3);

    static {
        s[] sVarArrA = a();
        $VALUES = sVarArrA;
        $ENTRIES = EnumEntriesKt.c(sVarArrA);
    }

    private s(String str, int i10) {
    }

    private static final /* synthetic */ s[] a() {
        return new s[]{Up, Drag, Timeout, Cancel};
    }

    @qd.l
    public static EnumEntries<s> b() {
        return $ENTRIES;
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) $VALUES.clone();
    }
}