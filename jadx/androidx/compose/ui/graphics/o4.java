package androidx.compose.ui.graphics;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PathSegment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0014B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/graphics/o4;", "", "Landroidx/compose/ui/graphics/o4$a;", "type", "", "points", "", "weight", "<init>", "(Landroidx/compose/ui/graphics/o4$a;[FF)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/graphics/o4$a;", "b", "()Landroidx/compose/ui/graphics/o4$a;", "[F", "()[F", "c", "F", "()F", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class o4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f32815d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final a f32816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final float[] f32817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f32818c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: PathSegment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/graphics/o4$a;", "", "<init>", "(Ljava/lang/String;I)V", "Move", "Line", "Quadratic", "Conic", "Cubic", "Close", "Done", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a Move = new a("Move", 0);
        public static final a Line = new a("Line", 1);
        public static final a Quadratic = new a("Quadratic", 2);
        public static final a Conic = new a("Conic", 3);
        public static final a Cubic = new a("Cubic", 4);
        public static final a Close = new a("Close", 5);
        public static final a Done = new a("Done", 6);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = EnumEntriesKt.c(aVarArrA);
        }

        private a(String str, int i10) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{Move, Line, Quadratic, Conic, Cubic, Close, Done};
        }

        @qd.l
        public static EnumEntries<a> b() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    public o4(@qd.l a aVar, @qd.l float[] fArr, float f10) {
        this.f32816a = aVar;
        this.f32817b = fArr;
        this.f32818c = f10;
    }

    @qd.l
    public final float[] a() {
        return this.f32817b;
    }

    @qd.l
    public final a b() {
        return this.f32816a;
    }

    public final float c() {
        return this.f32818c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o4.class == obj.getClass()) {
            o4 o4Var = (o4) obj;
            if (this.f32816a == o4Var.f32816a && Arrays.equals(this.f32817b, o4Var.f32817b) && this.f32818c == o4Var.f32818c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Float.hashCode(this.f32818c) + ((Arrays.hashCode(this.f32817b) + (this.f32816a.hashCode() * 31)) * 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("PathSegment(type=");
        sb2.append(this.f32816a);
        sb2.append(", points=");
        String string = Arrays.toString(this.f32817b);
        Intrinsics.o(string, "toString(...)");
        sb2.append(string);
        sb2.append(", weight=");
        return androidx.compose.animation.e.a(sb2, this.f32818c, ')');
    }
}