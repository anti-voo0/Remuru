package androidx.compose.animation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SharedTransitionStateMachine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/animation/w2;", "", "<init>", "(Ljava/lang/String;I)V", "NoRequest", "MatchFound", "VisibleContentAbsentDuringTransition", "NoMatchFound", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w2 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ w2[] $VALUES;
    public static final w2 NoRequest = new w2("NoRequest", 0);
    public static final w2 MatchFound = new w2("MatchFound", 1);
    public static final w2 VisibleContentAbsentDuringTransition = new w2("VisibleContentAbsentDuringTransition", 2);
    public static final w2 NoMatchFound = new w2("NoMatchFound", 3);

    static {
        w2[] w2VarArrA = a();
        $VALUES = w2VarArrA;
        $ENTRIES = EnumEntriesKt.c(w2VarArrA);
    }

    private w2(String str, int i10) {
    }

    private static final /* synthetic */ w2[] a() {
        return new w2[]{NoRequest, MatchFound, VisibleContentAbsentDuringTransition, NoMatchFound};
    }

    @qd.l
    public static EnumEntries<w2> b() {
        return $ENTRIES;
    }

    public static w2 valueOf(String str) {
        return (w2) Enum.valueOf(w2.class, str);
    }

    public static w2[] values() {
        return (w2[]) $VALUES.clone();
    }
}