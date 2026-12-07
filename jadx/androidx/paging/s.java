package androidx.paging;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: FlowExt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/paging/s;", "", "<init>", "(Ljava/lang/String;I)V", "INITIAL", "RECEIVER", "OTHER", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class s {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ s[] $VALUES;
    public static final s INITIAL = new s("INITIAL", 0);
    public static final s RECEIVER = new s("RECEIVER", 1);
    public static final s OTHER = new s("OTHER", 2);

    static {
        s[] sVarArrA = a();
        $VALUES = sVarArrA;
        $ENTRIES = EnumEntriesKt.c(sVarArrA);
    }

    private s(String str, int i10) {
    }

    private static final /* synthetic */ s[] a() {
        return new s[]{INITIAL, RECEIVER, OTHER};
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