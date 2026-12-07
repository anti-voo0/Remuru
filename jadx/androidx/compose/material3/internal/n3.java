package androidx.compose.material3.internal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: BasicEdgeToEdgeDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/material3/internal/n3;", "", "<init>", "(Ljava/lang/String;I)V", "Left", "Right", "None", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class n3 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ n3[] $VALUES;
    public static final n3 Left = new n3("Left", 0);
    public static final n3 Right = new n3("Right", 1);
    public static final n3 None = new n3("None", 2);

    static {
        n3[] n3VarArrA = a();
        $VALUES = n3VarArrA;
        $ENTRIES = EnumEntriesKt.c(n3VarArrA);
    }

    private n3(String str, int i10) {
    }

    private static final /* synthetic */ n3[] a() {
        return new n3[]{Left, Right, None};
    }

    @qd.l
    public static EnumEntries<n3> b() {
        return $ENTRIES;
    }

    public static n3 valueOf(String str) {
        return (n3) Enum.valueOf(n3.class, str);
    }

    public static n3[] values() {
        return (n3[]) $VALUES.clone();
    }
}