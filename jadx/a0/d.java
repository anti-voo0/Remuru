package a0;

import androidx.compose.runtime.internal.y0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import qd.l;

/* JADX INFO: compiled from: TextContextMenuData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\nB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"La0/d;", "", "", "La0/b;", "components", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f12c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final List<b> f14a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    public static final a f11b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private static final d f13d = new d(EmptyList.f107855a);

    /* JADX INFO: compiled from: TextContextMenuData.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"La0/d$a;", "", "<init>", "()V", "La0/d;", "Empty", "La0/d;", "a", "()La0/d;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @l
        public final d a() {
            return d.f13d;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(@l List<? extends b> list) {
        this.f14a = list;
    }

    @l
    public final List<b> b() {
        return this.f14a;
    }

    @l
    public String toString() {
        return c.a("TextContextMenuData(components=", androidx.compose.ui.util.e.r(this.f14a, "\n\t", "[\n\t", "\n]", 0, null, null, 56, null), ')');
    }
}