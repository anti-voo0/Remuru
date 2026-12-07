package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Orientation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/gestures/u3;", "", "<init>", "(Ljava/lang/String;I)V", "Vertical", "Horizontal", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class u3 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ u3[] $VALUES;
    public static final u3 Vertical = new u3("Vertical", 0);
    public static final u3 Horizontal = new u3("Horizontal", 1);

    static {
        u3[] u3VarArrA = a();
        $VALUES = u3VarArrA;
        $ENTRIES = EnumEntriesKt.c(u3VarArrA);
    }

    private u3(String str, int i10) {
    }

    private static final /* synthetic */ u3[] a() {
        return new u3[]{Vertical, Horizontal};
    }

    @qd.l
    public static EnumEntries<u3> b() {
        return $ENTRIES;
    }

    public static u3 valueOf(String str) {
        return (u3) Enum.valueOf(u3.class, str);
    }

    public static u3[] values() {
        return (u3[]) $VALUES.clone();
    }
}