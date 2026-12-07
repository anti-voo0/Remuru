package androidx.compose.ui.text.font;

import androidx.compose.runtime.d9;
import androidx.compose.runtime.z2;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FontFamily.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \f2\u00020\u0001:\u0002\f\u0006B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t\u0082\u0001\u0003\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/text/font/y;", "", "", "canLoadSynchronously", "<init>", "(Z)V", "a", "Z", "l", "()Z", "m", "()V", "b", "Landroidx/compose/ui/text/font/w;", "Landroidx/compose/ui/text/font/a1;", "Landroidx/compose/ui/text/font/n1;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36593c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f36599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f36592b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final n1 f36594d = new p(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final z0 f36595e = new z0("sans-serif", "FontFamily.SansSerif");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final z0 f36596f = new z0("serif", "FontFamily.Serif");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final z0 f36597g = new z0("monospace", "FontFamily.Monospace");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final z0 f36598h = new z0("cursive", "FontFamily.Cursive");

    /* JADX INFO: compiled from: FontFamily.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0010\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\u0012\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\r¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/text/font/y$a;", "", "<init>", "()V", "Landroidx/compose/ui/text/font/n1;", "Default", "Landroidx/compose/ui/text/font/n1;", "b", "()Landroidx/compose/ui/text/font/n1;", "Landroidx/compose/ui/text/font/z0;", "SansSerif", "Landroidx/compose/ui/text/font/z0;", "d", "()Landroidx/compose/ui/text/font/z0;", "Serif", "e", "Monospace", "c", "Cursive", "a", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final z0 a() {
            return y.f36598h;
        }

        @qd.l
        public final n1 b() {
            return y.f36594d;
        }

        @qd.l
        public final z0 c() {
            return y.f36597g;
        }

        @qd.l
        public final z0 d() {
            return y.f36595e;
        }

        @qd.l
        public final z0 e() {
            return y.f36596f;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: FontFamily.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J?\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0001\u0001\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/font/y$b;", "", "Landroidx/compose/ui/text/font/y;", "fontFamily", "", "a", "(Landroidx/compose/ui/text/font/y;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/text/font/v0;", "fontWeight", "Landroidx/compose/ui/text/font/q0;", "fontStyle", "Landroidx/compose/ui/text/font/r0;", "fontSynthesis", "Landroidx/compose/runtime/d9;", "b", "(Landroidx/compose/ui/text/font/y;Landroidx/compose/ui/text/font/v0;II)Landroidx/compose/runtime/d9;", "Landroidx/compose/ui/text/font/f0;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface b {
        static d9 c(b bVar, y yVar, v0 v0Var, int i10, int i11, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resolve-DPcqOEQ");
            }
            if ((i12 & 1) != 0) {
                yVar = null;
            }
            if ((i12 & 2) != 0) {
                v0.f36556b.getClass();
                v0Var = v0.f36570p;
            }
            if ((i12 & 4) != 0) {
                q0.f36507b.getClass();
                i10 = q0.f36508c;
            }
            if ((i12 & 8) != 0) {
                r0.f36516b.getClass();
                i11 = r0.f36520f;
            }
            return bVar.b(yVar, v0Var, i10, i11);
        }

        @qd.m
        Object a(@qd.l y yVar, @qd.l Continuation<? super Unit> continuation);

        @qd.l
        d9<Object> b(@qd.m y yVar, @qd.l v0 v0Var, int i10, int i11);
    }

    public /* synthetic */ y(boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10);
    }

    public static /* synthetic */ void m() {
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Unused property that has no meaning. Do not use.")
    public final boolean l() {
        return this.f36599a;
    }

    private y(boolean z10) {
        this.f36599a = z10;
    }
}