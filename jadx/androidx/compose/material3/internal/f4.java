package androidx.compose.material3.internal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TextFieldImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/material3/internal/f4;", "", "<init>", "(Ljava/lang/String;I)V", "Filled", "Outlined", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f4 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ f4[] $VALUES;
    public static final f4 Filled = new f4("Filled", 0);
    public static final f4 Outlined = new f4("Outlined", 1);

    static {
        f4[] f4VarArrA = a();
        $VALUES = f4VarArrA;
        $ENTRIES = EnumEntriesKt.c(f4VarArrA);
    }

    private f4(String str, int i10) {
    }

    private static final /* synthetic */ f4[] a() {
        return new f4[]{Filled, Outlined};
    }

    @qd.l
    public static EnumEntries<f4> b() {
        return $ENTRIES;
    }

    public static f4 valueOf(String str) {
        return (f4) Enum.valueOf(f4.class, str);
    }

    public static f4[] values() {
        return (f4[]) $VALUES.clone();
    }
}