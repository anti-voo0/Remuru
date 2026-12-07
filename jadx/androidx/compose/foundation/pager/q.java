package androidx.compose.foundation.pager;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PageSize.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001:\u0002\u0006\bJ#\u0010\u0006\u001a\u00020\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/pager/q;", "", "Landroidx/compose/ui/unit/e;", "", "availableSpace", "pageSpacing", "a", "(Landroidx/compose/ui/unit/e;II)I", "b", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface q {

    /* JADX INFO: compiled from: PageSize.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/pager/q$a;", "Landroidx/compose/foundation/pager/q;", "<init>", "()V", "Landroidx/compose/ui/unit/e;", "", "availableSpace", "pageSpacing", "a", "(Landroidx/compose/ui/unit/e;II)I", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static final class a implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final a f12559a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f12560b = 0;

        private a() {
        }

        @Override // androidx.compose.foundation.pager.q
        public int a(@qd.l androidx.compose.ui.unit.e eVar, int i10, int i11) {
            return i10;
        }
    }

    /* JADX INFO: compiled from: PageSize.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\u0007*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/pager/q$b;", "Landroidx/compose/foundation/pager/q;", "Landroidx/compose/ui/unit/i;", "pageSize", "<init>", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/e;", "", "availableSpace", "pageSpacing", "a", "(Landroidx/compose/ui/unit/e;II)I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "F", "b", "()F", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static final class b implements q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f12561b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f12562a;

        public /* synthetic */ b(float f10, DefaultConstructorMarker defaultConstructorMarker) {
            this(f10);
        }

        @Override // androidx.compose.foundation.pager.q
        public int a(@qd.l androidx.compose.ui.unit.e eVar, int i10, int i11) {
            return eVar.f8(this.f12562a);
        }

        public final float b() {
            return this.f12562a;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return androidx.compose.ui.unit.i.l(this.f12562a, ((b) obj).f12562a);
            }
            return false;
        }

        public int hashCode() {
            return Float.hashCode(this.f12562a);
        }

        private b(float f10) {
            this.f12562a = f10;
        }
    }

    int a(@qd.l androidx.compose.ui.unit.e eVar, int i10, int i11);
}