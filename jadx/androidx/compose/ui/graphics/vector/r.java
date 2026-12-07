package androidx.compose.ui.graphics.vector;

import androidx.compose.animation.v0;
import androidx.compose.foundation.layout.c5;
import androidx.compose.runtime.z2;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: ImageVector.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002By\b\u0000\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0013H\u0086\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u0017H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'R\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b-\u0010'R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b.\u0010%\u001a\u0004\b/\u0010'R\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b0\u0010%\u001a\u0004\b1\u0010'R\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b2\u0010'R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b)\u00103\u001a\u0004\b*\u00104R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00103R\u0011\u00107\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b6\u0010 ¨\u00068"}, d2 = {"Landroidx/compose/ui/graphics/vector/r;", "Landroidx/compose/ui/graphics/vector/t;", "", "", "name", "", "rotation", "pivotX", "pivotY", "scaleX", "scaleY", "translationX", "translationY", "", "Landroidx/compose/ui/graphics/vector/h;", "clipPathData", "children", "<init>", "(Ljava/lang/String;FFFFFFFLjava/util/List;Ljava/util/List;)V", "", "index", "c", "(I)Landroidx/compose/ui/graphics/vector/t;", "", "iterator", "()Ljava/util/Iterator;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "b", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "F", "m", "()F", "d", "j", "e", "l", "f", "n", "g", "o", "h", "s", "t", "Ljava/util/List;", "()Ljava/util/List;", "k", "q", "size", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class r extends t implements Iterable<t>, KMappedMarker {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f33343l = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f33344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f33345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f33346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f33347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f33348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f33349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f33350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f33351i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final List<h> f33352j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final List<t> f33353k;

    /* JADX INFO: compiled from: ImageVector.kt */
    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\f"}, d2 = {"androidx/compose/ui/graphics/vector/r$a", "", "Landroidx/compose/ui/graphics/vector/t;", "", "hasNext", "()Z", "b", "()Landroidx/compose/ui/graphics/vector/t;", "a", "Ljava/util/Iterator;", "()Ljava/util/Iterator;", "it", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Iterator<t>, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator<t> f33354a;

        a(r rVar) {
            this.f33354a = rVar.f33353k.iterator();
        }

        public final Iterator<t> a() {
            return this.f33354a;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public t next() {
            return this.f33354a.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f33354a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public r() {
        this(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 1023, null);
    }

    @qd.l
    public final t c(int i10) {
        return this.f33353k.get(i10);
    }

    @qd.l
    public final List<h> e() {
        return this.f33352j;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof r)) {
            r rVar = (r) obj;
            return Intrinsics.g(this.f33344b, rVar.f33344b) && this.f33345c == rVar.f33345c && this.f33346d == rVar.f33346d && this.f33347e == rVar.f33347e && this.f33348f == rVar.f33348f && this.f33349g == rVar.f33349g && this.f33350h == rVar.f33350h && this.f33351i == rVar.f33351i && Intrinsics.g(this.f33352j, rVar.f33352j) && Intrinsics.g(this.f33353k, rVar.f33353k);
        }
        return false;
    }

    public int hashCode() {
        return this.f33353k.hashCode() + c5.a(this.f33352j, v0.a(this.f33351i, v0.a(this.f33350h, v0.a(this.f33349g, v0.a(this.f33348f, v0.a(this.f33347e, v0.a(this.f33346d, v0.a(this.f33345c, this.f33344b.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @qd.l
    public final String i() {
        return this.f33344b;
    }

    @Override // java.lang.Iterable
    @qd.l
    public Iterator<t> iterator() {
        return new a(this);
    }

    public final float j() {
        return this.f33346d;
    }

    public final float l() {
        return this.f33347e;
    }

    public final float m() {
        return this.f33345c;
    }

    public final float n() {
        return this.f33348f;
    }

    public final float o() {
        return this.f33349g;
    }

    public final int q() {
        return this.f33353k.size();
    }

    public final float s() {
        return this.f33350h;
    }

    public final float t() {
        return this.f33351i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public r(@qd.l String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, @qd.l List<? extends h> list, @qd.l List<? extends t> list2) {
        super(null);
        this.f33344b = str;
        this.f33345c = f10;
        this.f33346d = f11;
        this.f33347e = f12;
        this.f33348f = f13;
        this.f33349g = f14;
        this.f33350h = f15;
        this.f33351i = f16;
        this.f33352j = list;
        this.f33353k = list2;
    }

    public r(String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? 0.0f : f10, (i10 & 4) != 0 ? 0.0f : f11, (i10 & 8) != 0 ? 0.0f : f12, (i10 & 16) != 0 ? 1.0f : f13, (i10 & 32) != 0 ? 1.0f : f14, (i10 & 64) != 0 ? 0.0f : f15, (i10 & 128) != 0 ? 0.0f : f16, (i10 & 256) != 0 ? s.h() : list, (i10 & 512) != 0 ? EmptyList.f107855a : list2);
    }
}