package androidx.compose.animation;

import androidx.compose.animation.core.l5;
import androidx.compose.animation.core.n3;
import androidx.compose.animation.p0;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: AnimatedContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u001dJ\u001e\u0010\u0006\u001a\u00020\u0003*\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H¦\u0004¢\u0006\u0004\b\u0006\u0010\u0007JL\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2#\b\u0002\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b\u0014\u0010\u0015JL\u0010\u0018\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2#\b\u0002\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001f\u001a\u00020\u0017*\u00020\u001a8VX\u0096\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010#\u001a\u00020 8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"\u0082\u0001\u0001$ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006%À\u0006\u0001"}, d2 = {"Landroidx/compose/animation/m;", "S", "Landroidx/compose/animation/core/n3$b;", "Landroidx/compose/animation/f0;", "Landroidx/compose/animation/l2;", "sizeTransform", "k", "(Landroidx/compose/animation/f0;Landroidx/compose/animation/l2;)Landroidx/compose/animation/f0;", "Landroidx/compose/animation/m$a;", "towards", "Landroidx/compose/animation/core/z0;", "Landroidx/compose/ui/unit/r;", "animationSpec", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "offsetForFullSlide", "initialOffset", "Landroidx/compose/animation/n0;", "h", "(ILandroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;", "targetOffset", "Landroidx/compose/animation/p0;", "c", "(ILandroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;", "Landroidx/compose/animation/p0$a;", "i", "(Landroidx/compose/animation/p0$a;)Landroidx/compose/animation/p0;", "a", "(Landroidx/compose/animation/p0$a;)V", "KeepUntilTransitionsFinished", "Landroidx/compose/ui/e;", "g", "()Landroidx/compose/ui/e;", "contentAlignment", "Landroidx/compose/animation/n;", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface m<S> extends n3.b<S> {

    /* JADX INFO: compiled from: AnimatedContent.kt */
    @androidx.compose.runtime.z2
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, d2 = {"Landroidx/compose/animation/m$a;", "", "", "value", "h", "(I)I", "", "l", "(I)Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @JvmInline
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final C0042a f7341b = new C0042a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f7342c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f7343d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f7344e = 2;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f7345f = 3;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final int f7346g = 4;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final int f7347h = 5;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f7348a;

        /* JADX INFO: renamed from: androidx.compose.animation.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AnimatedContent.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Landroidx/compose/animation/m$a$a;", "", "<init>", "()V", "Landroidx/compose/animation/m$a;", "Left", "I", "c", "()I", "Right", "d", "Up", "f", "Down", "a", "Start", "e", "End", "b", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0042a {
            private C0042a() {
            }

            public final int a() {
                return a.f7345f;
            }

            public final int b() {
                return a.f7347h;
            }

            public final int c() {
                return a.f7342c;
            }

            public final int d() {
                return a.f7343d;
            }

            public final int e() {
                return a.f7346g;
            }

            public final int f() {
                return a.f7344e;
            }

            public C0042a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private /* synthetic */ a(int i10) {
            this.f7348a = i10;
        }

        public static final /* synthetic */ a g(int i10) {
            return new a(i10);
        }

        public static int h(int i10) {
            return i10;
        }

        public static boolean i(int i10, Object obj) {
            return (obj instanceof a) && i10 == ((a) obj).f7348a;
        }

        public static final boolean j(int i10, int i11) {
            return i10 == i11;
        }

        public static int k(int i10) {
            return Integer.hashCode(i10);
        }

        @qd.l
        public static String l(int i10) {
            return i10 == f7342c ? "Left" : i10 == f7343d ? "Right" : i10 == f7344e ? "Up" : i10 == f7345f ? "Down" : i10 == f7346g ? "Start" : i10 == f7347h ? "End" : "Invalid";
        }

        public boolean equals(Object obj) {
            return i(this.f7348a, obj);
        }

        public int hashCode() {
            return Integer.hashCode(this.f7348a);
        }

        public final /* synthetic */ int m() {
            return this.f7348a;
        }

        @qd.l
        public String toString() {
            return l(this.f7348a);
        }
    }

    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f7349b = new b(1);

        b() {
            super(1);
        }

        public final Integer d(int i10) {
            return Integer.valueOf(i10);
        }

        @Override // kotlin.jvm.functions.Function1
        public Integer invoke(Integer num) {
            return Integer.valueOf(num.intValue());
        }
    }

    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "d", "(I)Ljava/lang/Integer;"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function1<Integer, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f7350b = new c(1);

        c() {
            super(1);
        }

        public final Integer d(int i10) {
            return Integer.valueOf(i10);
        }

        @Override // kotlin.jvm.functions.Function1
        public Integer invoke(Integer num) {
            return Integer.valueOf(num.intValue());
        }
    }

    static /* synthetic */ void a(p0.a aVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ p0 b(m mVar, int i10, androidx.compose.animation.core.z0 z0Var, Function1 function1, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: slideOutOfContainer-mOhB8PU");
        }
        if ((i11 & 2) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 0.0f, androidx.compose.ui.unit.r.c(l5.d(androidx.compose.ui.unit.r.f37255b)), 3, null);
        }
        if ((i11 & 4) != 0) {
            function1 = c.f7350b;
        }
        return mVar.c(i10, z0Var, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ n0 d(m mVar, int i10, androidx.compose.animation.core.z0 z0Var, Function1 function1, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: slideIntoContainer-mOhB8PU");
        }
        if ((i11 & 2) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 0.0f, androidx.compose.ui.unit.r.c(l5.d(androidx.compose.ui.unit.r.f37255b)), 3, null);
        }
        if ((i11 & 4) != 0) {
            function1 = b.f7349b;
        }
        return mVar.h(i10, z0Var, function1);
    }

    @qd.l
    p0 c(int i10, @qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var, @qd.l Function1<? super Integer, Integer> function1);

    @qd.l
    androidx.compose.ui.e g();

    @qd.l
    n0 h(int i10, @qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var, @qd.l Function1<? super Integer, Integer> function1);

    @qd.l
    default p0 i(@qd.l p0.a aVar) {
        aVar.getClass();
        return p0.f7557d;
    }

    @qd.l
    f0 k(@qd.l f0 f0Var, @qd.m l2 l2Var);
}