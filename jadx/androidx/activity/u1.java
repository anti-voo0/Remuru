package androidx.activity;

import android.content.res.Resources;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EdgeToEdge.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u0000 \u00182\u00020\u0001:\u0001\u0010B5\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0014R&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/activity/u1;", "", "", "lightScrim", "darkScrim", "nightMode", "Lkotlin/Function1;", "Landroid/content/res/Resources;", "", "detectDarkMode", "<init>", "(IIILkotlin/jvm/functions/Function1;)V", "isDark", "g", "(Z)I", "h", "a", "I", "b", "d", "()I", "c", "f", "Lkotlin/jvm/functions/Function1;", "e", "()Lkotlin/jvm/functions/Function1;", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class u1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f1494e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function1<Resources, Boolean> f1498d;

    /* JADX INFO: compiled from: EdgeToEdge.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000b2\b\b\u0001\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0011\u001a\u00020\u000b2\b\b\u0001\u0010\u000e\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/activity/u1$a;", "", "<init>", "()V", "", "lightScrim", "darkScrim", "Lkotlin/Function1;", "Landroid/content/res/Resources;", "", "detectDarkMode", "Landroidx/activity/u1;", "e", "(IILkotlin/jvm/functions/Function1;)Landroidx/activity/u1;", "scrim", "h", "(I)Landroidx/activity/u1;", "j", "(II)Landroidx/activity/u1;", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static /* synthetic */ boolean b(Resources resources) {
            k(resources);
            return false;
        }

        public static /* synthetic */ boolean c(Resources resources) {
            i(resources);
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ u1 f(a aVar, int i10, int i11, Function1 function1, int i12, Object obj) {
            if ((i12 & 4) != 0) {
                function1 = new t1();
            }
            return aVar.e(i10, i11, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean g(Resources resources) {
            Intrinsics.p(resources, "resources");
            return (resources.getConfiguration().uiMode & 48) == 32;
        }

        private static final boolean i(Resources resources) {
            Intrinsics.p(resources, "<unused var>");
            return true;
        }

        private static final boolean k(Resources resources) {
            Intrinsics.p(resources, "<unused var>");
            return false;
        }

        @JvmStatic
        @JvmOverloads
        @qd.l
        public final u1 d(@androidx.annotation.l int i10, @androidx.annotation.l int i11) {
            return f(this, i10, i11, null, 4, null);
        }

        @JvmStatic
        @JvmOverloads
        @qd.l
        public final u1 e(@androidx.annotation.l int i10, @androidx.annotation.l int i11, @qd.l Function1<? super Resources, Boolean> detectDarkMode) {
            Intrinsics.p(detectDarkMode, "detectDarkMode");
            return new u1(i10, i11, 0, detectDarkMode, null);
        }

        @JvmStatic
        @qd.l
        public final u1 h(@androidx.annotation.l int i10) {
            return new u1(i10, i10, 2, new s1(), null);
        }

        @JvmStatic
        @qd.l
        public final u1 j(@androidx.annotation.l int i10, @androidx.annotation.l int i11) {
            return new u1(i10, i11, 1, new r1(), null);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ u1(int i10, int i11, int i12, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, function1);
    }

    @JvmStatic
    @JvmOverloads
    @qd.l
    public static final u1 a(@androidx.annotation.l int i10, @androidx.annotation.l int i11) {
        return f1494e.d(i10, i11);
    }

    @JvmStatic
    @JvmOverloads
    @qd.l
    public static final u1 b(@androidx.annotation.l int i10, @androidx.annotation.l int i11, @qd.l Function1<? super Resources, Boolean> function1) {
        return f1494e.e(i10, i11, function1);
    }

    @JvmStatic
    @qd.l
    public static final u1 c(@androidx.annotation.l int i10) {
        return f1494e.h(i10);
    }

    @JvmStatic
    @qd.l
    public static final u1 i(@androidx.annotation.l int i10, @androidx.annotation.l int i11) {
        return f1494e.j(i10, i11);
    }

    public final int d() {
        return this.f1496b;
    }

    @qd.l
    public final Function1<Resources, Boolean> e() {
        return this.f1498d;
    }

    public final int f() {
        return this.f1497c;
    }

    public final int g(boolean z10) {
        return z10 ? this.f1496b : this.f1495a;
    }

    public final int h(boolean z10) {
        if (this.f1497c == 0) {
            return 0;
        }
        return z10 ? this.f1496b : this.f1495a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private u1(int i10, int i11, int i12, Function1<? super Resources, Boolean> function1) {
        this.f1495a = i10;
        this.f1496b = i11;
        this.f1497c = i12;
        this.f1498d = function1;
    }
}