package androidx.graphics.shapes;

import androidx.collection.s1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FloatMapping.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\tB3\u0012*\u0010\u0005\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u0002\"\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\rR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u0011"}, d2 = {"Landroidx/graphics/shapes/f;", "", "", "Lkotlin/Pair;", "", "mappings", "<init>", "([Lkotlin/Pair;)V", "x", "a", "(F)F", "b", "Landroidx/collection/s1;", "Landroidx/collection/s1;", "sourceValues", "targetValues", "c", "graphics-shapes_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f46504c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final f f46505d = new f(new Pair(Float.valueOf(0.0f), Float.valueOf(0.0f)), new Pair(Float.valueOf(0.5f), Float.valueOf(0.5f)));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final s1 f46506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final s1 f46507b;

    /* JADX INFO: compiled from: FloatMapping.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/graphics/shapes/f$a;", "", "<init>", "()V", "Landroidx/graphics/shapes/f;", "Identity", "Landroidx/graphics/shapes/f;", "graphics-shapes_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public f(@qd.l Pair<Float, Float>... mappings) {
        Intrinsics.p(mappings, "mappings");
        this.f46506a = new s1(mappings.length, null);
        this.f46507b = new s1(mappings.length, null);
        int length = mappings.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f46506a.b0(mappings[i10].e().floatValue());
            this.f46507b.b0(mappings[i10].f().floatValue());
        }
        j.c(this.f46506a);
        j.c(this.f46507b);
    }

    public final float a(float f10) {
        return j.a(this.f46506a, this.f46507b, f10);
    }

    public final float b(float f10) {
        return j.a(this.f46507b, this.f46506a, f10);
    }
}