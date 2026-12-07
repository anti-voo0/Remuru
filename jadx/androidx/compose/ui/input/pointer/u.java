package androidx.compose.ui.input.pointer;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PointerEvent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/input/pointer/u;", "", "<init>", "(Ljava/lang/String;I)V", "Initial", "Main", "Final", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class u {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ u[] $VALUES;
    public static final u Initial = new u("Initial", 0);
    public static final u Main = new u("Main", 1);
    public static final u Final = new u("Final", 2);

    static {
        u[] uVarArrA = a();
        $VALUES = uVarArrA;
        $ENTRIES = EnumEntriesKt.c(uVarArrA);
    }

    private u(String str, int i10) {
    }

    private static final /* synthetic */ u[] a() {
        return new u[]{Initial, Main, Final};
    }

    @qd.l
    public static EnumEntries<u> b() {
        return $ENTRIES;
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) $VALUES.clone();
    }
}