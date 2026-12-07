package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MutatorMutex.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/z4;", "", "<init>", "(Ljava/lang/String;I)V", "Default", "UserInput", "PreventUserInput", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class z4 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ z4[] $VALUES;
    public static final z4 Default = new z4("Default", 0);
    public static final z4 UserInput = new z4("UserInput", 1);
    public static final z4 PreventUserInput = new z4("PreventUserInput", 2);

    static {
        z4[] z4VarArrA = a();
        $VALUES = z4VarArrA;
        $ENTRIES = EnumEntriesKt.c(z4VarArrA);
    }

    private z4(String str, int i10) {
    }

    private static final /* synthetic */ z4[] a() {
        return new z4[]{Default, UserInput, PreventUserInput};
    }

    @qd.l
    public static EnumEntries<z4> b() {
        return $ENTRIES;
    }

    public static z4 valueOf(String str) {
        return (z4) Enum.valueOf(z4.class, str);
    }

    public static z4[] values() {
        return (z4[]) $VALUES.clone();
    }
}