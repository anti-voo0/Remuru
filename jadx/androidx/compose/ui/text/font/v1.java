package androidx.compose.ui.text.font;

import androidx.compose.runtime.d9;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FontFamilyResolver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0007\bR\u0014\u0010\u0006\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\t\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/font/v1;", "Landroidx/compose/runtime/d9;", "", "", "n", "()Z", "cacheable", "b", "a", "Landroidx/compose/ui/text/font/v1$a;", "Landroidx/compose/ui/text/font/v1$b;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface v1 extends d9<Object> {

    /* JADX INFO: compiled from: FontFamilyResolver.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00038\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/text/font/v1$a;", "Landroidx/compose/ui/text/font/v1;", "Landroidx/compose/runtime/d9;", "", "Landroidx/compose/ui/text/font/n;", "current", "<init>", "(Landroidx/compose/ui/text/font/n;)V", "a", "Landroidx/compose/ui/text/font/n;", "c", "()Landroidx/compose/ui/text/font/n;", "", "n", "()Z", "cacheable", "getValue", "()Ljava/lang/Object;", "value", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static final class a implements v1, d9<Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f36578b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final n f36579a;

        public a(@qd.l n nVar) {
            this.f36579a = nVar;
        }

        @qd.l
        public final n c() {
            return this.f36579a;
        }

        @Override // androidx.compose.runtime.d9
        @qd.l
        public Object getValue() {
            return this.f36579a.getValue();
        }

        @Override // androidx.compose.ui.text.font.v1
        public boolean n() {
            return this.f36579a.w();
        }
    }

    /* JADX INFO: compiled from: FontFamilyResolver.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/text/font/v1$b;", "Landroidx/compose/ui/text/font/v1;", "", "value", "", "cacheable", "<init>", "(Ljava/lang/Object;Z)V", "a", "Ljava/lang/Object;", "getValue", "()Ljava/lang/Object;", "b", "Z", "n", "()Z", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static final class b implements v1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f36580c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Object f36581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f36582b;

        public b(@qd.l Object obj, boolean z10) {
            this.f36581a = obj;
            this.f36582b = z10;
        }

        @Override // androidx.compose.runtime.d9
        @qd.l
        public Object getValue() {
            return this.f36581a;
        }

        @Override // androidx.compose.ui.text.font.v1
        public boolean n() {
            return this.f36582b;
        }

        public /* synthetic */ b(Object obj, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i10 & 2) != 0 ? true : z10);
        }
    }

    boolean n();
}