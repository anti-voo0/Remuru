package androidx.graphics.shapes;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Features.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b \u0018\u00002\u00020\u0001:\u0002\u000b\tB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H ¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/graphics/shapes/g;", "", "", "Landroidx/graphics/shapes/d;", "cubics", "<init>", "(Ljava/util/List;)V", "Landroidx/graphics/shapes/s;", "f", "b", "(Landroidx/graphics/shapes/s;)Landroidx/graphics/shapes/g;", "a", "Ljava/util/List;", "()Ljava/util/List;", "graphics-shapes_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<d> f46508a;

    /* JADX INFO: compiled from: Features.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006\u0012\n\u0010\b\u001a\u00060\u0005j\u0002`\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\rH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R!\u0010\u0007\u001a\u00060\u0005j\u0002`\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R!\u0010\b\u001a\u00060\u0005j\u0002`\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0017\u0010\u001a\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001b"}, d2 = {"Landroidx/graphics/shapes/g$a;", "Landroidx/graphics/shapes/g;", "", "Landroidx/graphics/shapes/d;", "cubics", "Landroidx/collection/t;", "Landroidx/graphics/shapes/Point;", "vertex", "roundedCenter", "", "convex", "<init>", "(Ljava/util/List;JJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/graphics/shapes/s;", "f", "b", "(Landroidx/graphics/shapes/s;)Landroidx/graphics/shapes/g;", "", "toString", "()Ljava/lang/String;", "J", "e", "()J", "c", "d", "Z", "()Z", "graphics-shapes_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f46509b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f46510c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f46511d;

        public /* synthetic */ a(List list, long j10, long j11, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, j10, j11, (i10 & 8) != 0 ? true : z10);
        }

        @Override // androidx.graphics.shapes.g
        @qd.l
        public g b(@qd.l s f10) {
            Intrinsics.p(f10, "f");
            List listJ = CollectionsKt.j();
            int size = a().size();
            for (int i10 = 0; i10 < size; i10++) {
                ((ListBuilder) listJ).add(a().get(i10).v(f10));
            }
            return new a(CollectionsKt.b(listJ), r.q(this.f46509b, f10), r.q(this.f46510c, f10), this.f46511d);
        }

        public final boolean c() {
            return this.f46511d;
        }

        public final long d() {
            return this.f46510c;
        }

        public final long e() {
            return this.f46509b;
        }

        @qd.l
        public String toString() {
            return "Corner: vertex=" + ((Object) androidx.collection.t.k(this.f46509b)) + ", center=" + ((Object) androidx.collection.t.k(this.f46510c)) + ", convex=" + this.f46511d;
        }

        public /* synthetic */ a(List list, long j10, long j11, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, j10, j11, z10);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private a(List<? extends d> cubics, long j10, long j11, boolean z10) {
            super(cubics);
            Intrinsics.p(cubics, "cubics");
            this.f46509b = j10;
            this.f46510c = j11;
            this.f46511d = z10;
        }
    }

    /* JADX INFO: compiled from: Features.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/graphics/shapes/g$b;", "Landroidx/graphics/shapes/g;", "", "Landroidx/graphics/shapes/d;", "cubics", "<init>", "(Ljava/util/List;)V", "Landroidx/graphics/shapes/s;", "f", "c", "(Landroidx/graphics/shapes/s;)Landroidx/graphics/shapes/g$b;", "", "toString", "()Ljava/lang/String;", "graphics-shapes_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b extends g {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@qd.l List<? extends d> cubics) {
            super(cubics);
            Intrinsics.p(cubics, "cubics");
        }

        @Override // androidx.graphics.shapes.g
        @qd.l
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public b b(@qd.l s f10) {
            Intrinsics.p(f10, "f");
            List listJ = CollectionsKt.j();
            int size = a().size();
            for (int i10 = 0; i10 < size; i10++) {
                ((ListBuilder) listJ).add(a().get(i10).v(f10));
            }
            return new b(CollectionsKt.b(listJ));
        }

        @qd.l
        public String toString() {
            return "Edge";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(@qd.l List<? extends d> cubics) {
        Intrinsics.p(cubics, "cubics");
        this.f46508a = cubics;
    }

    @qd.l
    public final List<d> a() {
        return this.f46508a;
    }

    @qd.l
    public abstract g b(@qd.l s sVar);
}