package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/animation/core/g2;", "", "<init>", "(Ljava/lang/String;I)V", "Restart", "Reverse", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class g2 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ g2[] $VALUES;
    public static final g2 Restart = new g2("Restart", 0);
    public static final g2 Reverse = new g2("Reverse", 1);

    static {
        g2[] g2VarArrA = a();
        $VALUES = g2VarArrA;
        $ENTRIES = EnumEntriesKt.c(g2VarArrA);
    }

    private g2(String str, int i10) {
    }

    private static final /* synthetic */ g2[] a() {
        return new g2[]{Restart, Reverse};
    }

    @qd.l
    public static EnumEntries<g2> b() {
        return $ENTRIES;
    }

    public static g2 valueOf(String str) {
        return (g2) Enum.valueOf(g2.class, str);
    }

    public static g2[] values() {
        return (g2[]) $VALUES.clone();
    }
}