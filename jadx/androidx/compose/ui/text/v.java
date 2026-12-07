package androidx.compose.ui.text;

import androidx.compose.ui.text.font.x;
import androidx.compose.ui.text.font.y;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextLayoutResult.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/text/v;", "Landroidx/compose/ui/text/font/x$b;", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "<init>", "(Landroidx/compose/ui/text/font/y$b;)V", "Landroidx/compose/ui/text/font/x;", "font", "", "a", "(Landroidx/compose/ui/text/font/x;)Ljava/lang/Object;", "Landroidx/compose/ui/text/font/y$b;", "b", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextLayoutResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayoutResult.kt\nandroidx/compose/ui/text/DeprecatedBridgeFontResourceLoader\n+ 2 Synchronization.android.kt\nandroidx/compose/ui/text/platform/Synchronization_jvmKt\n*L\n1#1,581:1\n28#2:582\n*S KotlinDebug\n*F\n+ 1 TextLayoutResult.kt\nandroidx/compose/ui/text/DeprecatedBridgeFontResourceLoader\n*L\n272#1:582\n*E\n"})
final class v implements x.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f37122b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static androidx.collection.r2<y.b, x.b> f37123c = androidx.collection.i3.u();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.text.platform.c0 f37124d = new androidx.compose.ui.text.platform.c0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final y.b f37125a;

    /* JADX INFO: compiled from: TextLayoutResult.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR.\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/text/v$a;", "", "<init>", "()V", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/x$b;", "a", "(Landroidx/compose/ui/text/font/y$b;)Landroidx/compose/ui/text/font/x$b;", "Landroidx/collection/r2;", "cache", "Landroidx/collection/r2;", "b", "()Landroidx/collection/r2;", "d", "(Landroidx/collection/r2;)V", "Landroidx/compose/ui/text/platform/c0;", "lock", "Landroidx/compose/ui/text/platform/c0;", "c", "()Landroidx/compose/ui/text/platform/c0;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextLayoutResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayoutResult.kt\nandroidx/compose/ui/text/DeprecatedBridgeFontResourceLoader$Companion\n+ 2 Synchronization.android.kt\nandroidx/compose/ui/text/platform/Synchronization_jvmKt\n*L\n1#1,581:1\n35#2:582\n*S KotlinDebug\n*F\n+ 1 TextLayoutResult.kt\nandroidx/compose/ui/text/DeprecatedBridgeFontResourceLoader$Companion\n*L\n275#1:582\n*E\n"})
    public static final class a {
        private a() {
        }

        @qd.l
        public final x.b a(@qd.l y.b bVar) {
            synchronized (v.f37124d) {
                a aVar = v.f37122b;
                aVar.getClass();
                x.b bVar2 = (x.b) v.f37123c.p(bVar);
                if (bVar2 != null) {
                    return bVar2;
                }
                v vVar = new v(bVar, null);
                aVar.getClass();
                v.f37123c.q0(bVar, vVar);
                return vVar;
            }
        }

        @qd.l
        public final androidx.collection.r2<y.b, x.b> b() {
            return v.f37123c;
        }

        @qd.l
        public final androidx.compose.ui.text.platform.c0 c() {
            return v.f37124d;
        }

        public final void d(@qd.l androidx.collection.r2<y.b, x.b> r2Var) {
            v.f37123c = r2Var;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ v(y.b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    @Override // androidx.compose.ui.text.font.x.b
    @Deprecated(message = "Replaced by FontFamily.Resolver, this method should not be called", replaceWith = @ReplaceWith(expression = "FontFamily.Resolver.resolve(font, )", imports = {}))
    @qd.l
    public Object a(@qd.l androidx.compose.ui.text.font.x xVar) {
        return y.b.c(this.f37125a, androidx.compose.ui.text.font.j0.g(xVar), xVar.b(), xVar.d(), 0, 8, null).getValue();
    }

    private v(y.b bVar) {
        this.f37125a = bVar;
    }
}