package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: InternalMutatorMutex.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/animation/core/z1;", "", "<init>", "(Ljava/lang/String;I)V", "Default", "UserInput", "PreventUserInput", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class z1 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ z1[] $VALUES;
    public static final z1 Default = new z1("Default", 0);
    public static final z1 UserInput = new z1("UserInput", 1);
    public static final z1 PreventUserInput = new z1("PreventUserInput", 2);

    static {
        z1[] z1VarArrA = a();
        $VALUES = z1VarArrA;
        $ENTRIES = EnumEntriesKt.c(z1VarArrA);
    }

    private z1(String str, int i10) {
    }

    private static final /* synthetic */ z1[] a() {
        return new z1[]{Default, UserInput, PreventUserInput};
    }

    @qd.l
    public static EnumEntries<z1> b() {
        return $ENTRIES;
    }

    public static z1 valueOf(String str) {
        return (z1) Enum.valueOf(z1.class, str);
    }

    public static z1[] values() {
        return (z1[]) $VALUES.clone();
    }
}