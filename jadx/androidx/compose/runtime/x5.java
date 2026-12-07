package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PausableComposition.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/runtime/x5;", "", "<init>", "(Ljava/lang/String;I)V", "Invalid", "Cancelled", "InitialPending", "RecomposePending", "Recomposing", "ApplyPending", "Applied", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class x5 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ x5[] $VALUES;
    public static final x5 Invalid = new x5("Invalid", 0);
    public static final x5 Cancelled = new x5("Cancelled", 1);
    public static final x5 InitialPending = new x5("InitialPending", 2);
    public static final x5 RecomposePending = new x5("RecomposePending", 3);
    public static final x5 Recomposing = new x5("Recomposing", 4);
    public static final x5 ApplyPending = new x5("ApplyPending", 5);
    public static final x5 Applied = new x5("Applied", 6);

    static {
        x5[] x5VarArrA = a();
        $VALUES = x5VarArrA;
        $ENTRIES = EnumEntriesKt.c(x5VarArrA);
    }

    private x5(String str, int i10) {
    }

    private static final /* synthetic */ x5[] a() {
        return new x5[]{Invalid, Cancelled, InitialPending, RecomposePending, Recomposing, ApplyPending, Applied};
    }

    @qd.l
    public static EnumEntries<x5> b() {
        return $ENTRIES;
    }

    public static x5 valueOf(String str) {
        return (x5) Enum.valueOf(x5.class, str);
    }

    public static x5[] values() {
        return (x5[]) $VALUES.clone();
    }
}