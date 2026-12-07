package androidx.constraintlayout.compose;

import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MotionLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Unnecessary, MotionLayout remeasures when its content changes.")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\t\n\u0002\b\u0006\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Landroidx/constraintlayout/compose/c2;", "", "", "value", "<init>", "(Ljava/lang/String;IJ)V", "Default", "FullMeasure", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c2 {
    public static final c2 Default = new c2("Default", 0);
    public static final c2 FullMeasure = new c2("FullMeasure", 1);
    private static final /* synthetic */ c2[] $VALUES = a();

    private c2(String str, int i10, long j10) {
    }

    private static final /* synthetic */ c2[] a() {
        return new c2[]{Default, FullMeasure};
    }

    public static c2 valueOf(String str) {
        return (c2) Enum.valueOf(c2.class, str);
    }

    public static c2[] values() {
        return (c2[]) $VALUES.clone();
    }
}