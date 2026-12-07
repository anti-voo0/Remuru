package androidx.compose.runtime.composer.linkbuffer.changelist;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ComposerChangeListWriter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/d;", "", "<init>", "(Ljava/lang/String;I)V", "AbsoluteAddressing", "AnchorAddressing", "RelativeAddressing", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final d AbsoluteAddressing = new d("AbsoluteAddressing", 0);
    public static final d AnchorAddressing = new d("AnchorAddressing", 1);
    public static final d RelativeAddressing = new d("RelativeAddressing", 2);

    static {
        d[] dVarArrA = a();
        $VALUES = dVarArrA;
        $ENTRIES = EnumEntriesKt.c(dVarArrA);
    }

    private d(String str, int i10) {
    }

    private static final /* synthetic */ d[] a() {
        return new d[]{AbsoluteAddressing, AnchorAddressing, RelativeAddressing};
    }

    @qd.l
    public static EnumEntries<d> b() {
        return $ENTRIES;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }
}