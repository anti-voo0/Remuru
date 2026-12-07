package androidx.compose.foundation.text.selection;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SelectionMode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0004H ¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0011\u0010\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/text/selection/v3;", "", "<init>", "(Ljava/lang/String;I)V", "Lo0/j;", "Lo0/g;", "offset", "", "c", "(Lo0/j;J)Z", "position", "bounds", "", "b", "(JLo0/j;)I", "start", "end", "e", "(Lo0/j;JJ)Z", "Vertical", "Horizontal", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectionMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionMode.kt\nandroidx/compose/foundation/text/selection/SelectionMode\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,111:1\n65#2:112\n69#2:115\n60#3:113\n70#3:116\n23#4:114\n*S KotlinDebug\n*F\n+ 1 SelectionMode.kt\nandroidx/compose/foundation/text/selection/SelectionMode\n*L\n109#1:112\n109#1:115\n109#1:113\n109#1:116\n109#1:114\n*E\n"})
public abstract class v3 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ v3[] $VALUES;
    public static final v3 Vertical = new v3("Vertical", 0) { // from class: androidx.compose.foundation.text.selection.v3.b
        @Override // androidx.compose.foundation.text.selection.v3
        public int b(long j10, @qd.l o0.j jVar) {
            if (i3.g(jVar, j10)) {
                return 0;
            }
            int i10 = (int) (4294967295L & j10);
            if (Float.intBitsToFloat(i10) < jVar.B()) {
                return -1;
            }
            return (Float.intBitsToFloat((int) (j10 >> 32)) >= jVar.t() || Float.intBitsToFloat(i10) >= jVar.j()) ? 1 : -1;
        }
    };
    public static final v3 Horizontal = new v3("Horizontal", 1) { // from class: androidx.compose.foundation.text.selection.v3.a
        @Override // androidx.compose.foundation.text.selection.v3
        public int b(long j10, @qd.l o0.j jVar) {
            if (i3.g(jVar, j10)) {
                return 0;
            }
            int i10 = (int) (j10 >> 32);
            if (Float.intBitsToFloat(i10) < jVar.t()) {
                return -1;
            }
            return (Float.intBitsToFloat((int) (j10 & 4294967295L)) >= jVar.B() || Float.intBitsToFloat(i10) >= jVar.x()) ? 1 : -1;
        }
    };

    static {
        v3[] v3VarArrA = a();
        $VALUES = v3VarArrA;
        $ENTRIES = EnumEntriesKt.c(v3VarArrA);
    }

    private v3(String str, int i10) {
    }

    private static final /* synthetic */ v3[] a() {
        return new v3[]{Vertical, Horizontal};
    }

    private final boolean c(o0.j jVar, long j10) {
        float fT = jVar.t();
        float fX = jVar.x();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        if (fT > fIntBitsToFloat || fIntBitsToFloat > fX) {
            return false;
        }
        float fB = jVar.B();
        float fJ = jVar.j();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return fB <= fIntBitsToFloat2 && fIntBitsToFloat2 <= fJ;
    }

    @qd.l
    public static EnumEntries<v3> d() {
        return $ENTRIES;
    }

    public static v3 valueOf(String str) {
        return (v3) Enum.valueOf(v3.class, str);
    }

    public static v3[] values() {
        return (v3[]) $VALUES.clone();
    }

    public abstract int b(long j10, @qd.l o0.j jVar);

    public final boolean e(@qd.l o0.j jVar, long j10, long j11) {
        if (c(jVar, j10) || c(jVar, j11)) {
            return true;
        }
        return (b(j10, jVar) > 0) ^ (b(j11, jVar) > 0);
    }

    public v3(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
    }
}