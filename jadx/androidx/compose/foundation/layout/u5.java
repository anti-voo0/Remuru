package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: compiled from: Grid.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/layout/u5;", "", "", "value", "b", "(F)F", "", "g", "(F)Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", "e", "()F", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
@n2
public final class u5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f10497a;

    private /* synthetic */ u5(float f10) {
        this.f10497a = f10;
    }

    public static final /* synthetic */ u5 a(float f10) {
        return new u5(f10);
    }

    public static float b(float f10) {
        return f10;
    }

    public static boolean c(float f10, Object obj) {
        return (obj instanceof u5) && Float.compare(f10, ((u5) obj).f10497a) == 0;
    }

    public static final boolean d(float f10, float f11) {
        return Float.compare(f10, f11) == 0;
    }

    public static int f(float f10) {
        return Float.hashCode(f10);
    }

    @qd.l
    public static String g(float f10) {
        return f10 + ".fr";
    }

    public final float e() {
        return this.f10497a;
    }

    public boolean equals(Object obj) {
        return c(this.f10497a, obj);
    }

    public final /* synthetic */ float h() {
        return this.f10497a;
    }

    public int hashCode() {
        return Float.hashCode(this.f10497a);
    }

    @qd.l
    public String toString() {
        return g(this.f10497a);
    }
}