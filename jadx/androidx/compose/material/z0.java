package androidx.compose.material;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: BackdropScaffold.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/material/z0;", "", "<init>", "(Ljava/lang/String;I)V", "Back", "Front", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class z0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ z0[] $VALUES;
    public static final z0 Back = new z0("Back", 0);
    public static final z0 Front = new z0("Front", 1);

    static {
        z0[] z0VarArrA = a();
        $VALUES = z0VarArrA;
        $ENTRIES = EnumEntriesKt.c(z0VarArrA);
    }

    private z0(String str, int i10) {
    }

    private static final /* synthetic */ z0[] a() {
        return new z0[]{Back, Front};
    }

    @qd.l
    public static EnumEntries<z0> b() {
        return $ENTRIES;
    }

    public static z0 valueOf(String str) {
        return (z0) Enum.valueOf(z0.class, str);
    }

    public static z0[] values() {
        return (z0[]) $VALUES.clone();
    }
}