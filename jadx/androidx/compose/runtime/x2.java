package androidx.compose.runtime;

import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: HotReloader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0002\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/compose/runtime/x2;", "", "<init>", "()V", "a", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f31617a = new a();

    /* JADX INFO: compiled from: HotReloader.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010H\u0001¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\bH\u0001¢\u0006\u0004\b\u0016\u0010\u0003¨\u0006\u0017"}, d2 = {"Landroidx/compose/runtime/x2$a;", "", "<init>", "()V", "context", "f", "(Ljava/lang/Object;)Ljava/lang/Object;", "token", "", "e", "(Ljava/lang/Object;)V", "g", "", "key", "d", "(I)V", "", "Landroidx/compose/runtime/z6;", "b", "()Ljava/util/List;", "Landroidx/compose/runtime/a7;", "c", "a", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        private final void e(Object obj) {
            w6.E.i(obj);
        }

        private final Object f(Object obj) {
            return w6.E.k();
        }

        @qd.p
        @JvmName(name = "clearErrors")
        public final void a() {
            w6.E.d();
        }

        @qd.l
        @JvmName(name = "getCurrentErrors")
        @Deprecated(message = "`getCurrentErrors` only exists for backwards compatibility. Use `getRecomposerErrors` instead", replaceWith = @ReplaceWith(expression = "getRecomposerErrors", imports = {}))
        @qd.p
        public final List<z6> b() {
            return w6.E.e();
        }

        @qd.l
        @qd.p
        @JvmName(name = "getRecomposerErrors")
        public final List<a7> c() {
            return w6.E.f();
        }

        @qd.p
        @JvmName(name = "invalidateGroupsWithKey")
        public final void d(int i10) {
            w6.E.h(i10);
        }

        @qd.p
        public final void g(@qd.l Object obj) {
            e(w6.E.k());
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }
}