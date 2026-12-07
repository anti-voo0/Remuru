package androidx.navigation;

import androidx.navigation.y2;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NavOptionsBuilder.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@e3
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b+\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u000b\u001a\u00020\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0019\b\u0002\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0019\b\u0002\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u000f\u0010\u0010J:\u0010\u0012\u001a\u00020\b\"\n\b\u0000\u0010\u0011\u0018\u0001*\u00020\u00012\u0019\b\n\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J>\u0010\u0015\u001a\u00020\b\"\b\b\u0000\u0010\u0011*\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u0015\u0010\u0016J:\u0010\u0017\u001a\u00020\b\"\b\b\u0000\u0010\u0011*\u00020\u00012\u0006\u0010\u000e\u001a\u00028\u00002\u0019\b\u0002\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u0017\u0010\u0018J&\u0010\u001b\u001a\u00020\b2\u0017\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u001b\u0010\u0013J\u000f\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010.\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010%\u001a\u0004\b,\u0010'\"\u0004\b-\u0010)R*\u00105\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00048\u0006@@X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R.\u0010;\u001a\u0004\u0018\u00010\r2\b\u0010/\u001a\u0004\u0018\u00010\r8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010%R\u0016\u0010>\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010%R6\u0010E\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00142\f\u0010/\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00148\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR.\u0010K\u001a\u0004\u0018\u00010\u00012\b\u0010/\u001a\u0004\u0018\u00010\u00018\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR*\u0010M\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00048F@GX\u0087\u000e¢\u0006\u0012\u0012\u0004\b?\u0010\u0003\u001a\u0004\b=\u00102\"\u0004\bL\u00104\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006N"}, d2 = {"Landroidx/navigation/c3;", "", "<init>", "()V", "", "id", "Lkotlin/Function1;", "Landroidx/navigation/a4;", "", "Lkotlin/ExtensionFunctionType;", "popUpToBuilder", "n", "(ILkotlin/jvm/functions/Function1;)V", "", "route", "p", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "T", "q", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/reflect/KClass;", "r", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)V", "o", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "Landroidx/navigation/m;", "animBuilder", "d", "Landroidx/navigation/y2;", "e", "()Landroidx/navigation/y2;", "Landroidx/navigation/y2$a;", "a", "Landroidx/navigation/y2$a;", "builder", "", "b", "Z", "f", "()Z", "z", "(Z)V", "launchSingleTop", "c", "m", "F", "restoreState", "value", "I", "i", "()I", "B", "(I)V", "popUpToId", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "C", "(Ljava/lang/String;)V", "popUpToRoute", "inclusive", "g", "saveState", "h", "Lkotlin/reflect/KClass;", "k", "()Lkotlin/reflect/KClass;", "D", "(Lkotlin/reflect/KClass;)V", "popUpToRouteClass", "Ljava/lang/Object;", "l", "()Ljava/lang/Object;", "E", "(Ljava/lang/Object;)V", "popUpToRouteObject", "A", "popUpTo", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavOptionsBuilder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavOptionsBuilder.android.kt\nandroidx/navigation/NavOptionsBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,202:1\n1#2:203\n*E\n"})
public final class c3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f58692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f58693c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private String f58695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f58696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f58697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private KClass<?> f58698h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private Object f58699i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final y2.a f58691a = new y2.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.d0
    private int f58694d = -1;

    /* JADX INFO: compiled from: NavOptionsBuilder.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class a implements Function1<a4, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f58700a = new a();

        public final void d(a4 a4Var) {
            Intrinsics.p(a4Var, "<this>");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a4 a4Var) {
            d(a4Var);
            return Unit.f107790a;
        }
    }

    private final void C(String str) {
        if (str != null) {
            if (StringsKt.O3(str)) {
                throw new IllegalArgumentException("Cannot pop up to an empty route");
            }
            this.f58695e = str;
            this.f58696f = false;
        }
    }

    private final void D(KClass<?> kClass) {
        if (kClass != null) {
            this.f58698h = kClass;
            this.f58696f = false;
        }
    }

    private final void E(Object obj) {
        if (obj != null) {
            this.f58699i = obj;
            this.f58696f = false;
        }
    }

    @Deprecated(message = "Use the popUpToId property.")
    public static /* synthetic */ void h() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void s(c3 c3Var, int i10, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            function1 = new z2();
        }
        c3Var.n(i10, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void t(c3 c3Var, Object obj, Function1 function1, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            function1 = new b3();
        }
        c3Var.o(obj, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void u(c3 c3Var, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = new a3();
        }
        c3Var.p(str, function1);
    }

    public static void v(c3 c3Var, Function1 popUpToBuilder, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            popUpToBuilder = a.f58700a;
        }
        Intrinsics.p(popUpToBuilder, "popUpToBuilder");
        Intrinsics.P();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(a4 a4Var) {
        Intrinsics.p(a4Var, "<this>");
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(a4 a4Var) {
        Intrinsics.p(a4Var, "<this>");
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(a4 a4Var) {
        Intrinsics.p(a4Var, "<this>");
        return Unit.f107790a;
    }

    @Deprecated(message = "Use the popUpTo function and passing in the id.")
    public final void A(int i10) {
        s(this, i10, null, 2, null);
    }

    public final void B(int i10) {
        this.f58694d = i10;
        this.f58696f = false;
    }

    public final void F(boolean z10) {
        this.f58693c = z10;
    }

    public final void d(@qd.l Function1<? super m, Unit> animBuilder) {
        Intrinsics.p(animBuilder, "animBuilder");
        m mVar = new m();
        animBuilder.invoke(mVar);
        y2.a aVar = this.f58691a;
        aVar.b(mVar.a());
        aVar.c(mVar.b());
        aVar.e(mVar.c());
        aVar.f(mVar.d());
    }

    @qd.l
    public final y2 e() {
        y2.a aVar = this.f58691a;
        aVar.d(this.f58692b);
        aVar.v(this.f58693c);
        String str = this.f58695e;
        if (str != null) {
            aVar.l(str, this.f58696f, this.f58697g);
        } else {
            KClass<?> kClass = this.f58698h;
            if (kClass != null) {
                Intrinsics.m(kClass);
                aVar.n(kClass, this.f58696f, this.f58697g);
            } else {
                Object obj = this.f58699i;
                if (obj != null) {
                    Intrinsics.m(obj);
                    aVar.j(obj, this.f58696f, this.f58697g);
                } else {
                    aVar.h(this.f58694d, this.f58696f, this.f58697g);
                }
            }
        }
        return aVar.a();
    }

    public final boolean f() {
        return this.f58692b;
    }

    public final int g() {
        return this.f58694d;
    }

    public final int i() {
        return this.f58694d;
    }

    @qd.m
    public final String j() {
        return this.f58695e;
    }

    @qd.m
    public final KClass<?> k() {
        return this.f58698h;
    }

    @qd.m
    public final Object l() {
        return this.f58699i;
    }

    public final boolean m() {
        return this.f58693c;
    }

    public final void n(@androidx.annotation.d0 int i10, @qd.l Function1<? super a4, Unit> popUpToBuilder) {
        Intrinsics.p(popUpToBuilder, "popUpToBuilder");
        B(i10);
        a4 a4Var = new a4();
        popUpToBuilder.invoke(a4Var);
        this.f58696f = a4Var.a();
        this.f58697g = a4Var.b();
    }

    public final <T> void o(@qd.l T route, @qd.l Function1<? super a4, Unit> popUpToBuilder) {
        Intrinsics.p(route, "route");
        Intrinsics.p(popUpToBuilder, "popUpToBuilder");
        E(route);
        B(-1);
        a4 a4Var = new a4();
        popUpToBuilder.invoke(a4Var);
        this.f58696f = a4Var.a();
        this.f58697g = a4Var.b();
    }

    public final void p(@qd.l String route, @qd.l Function1<? super a4, Unit> popUpToBuilder) {
        Intrinsics.p(route, "route");
        Intrinsics.p(popUpToBuilder, "popUpToBuilder");
        C(route);
        B(-1);
        a4 a4Var = new a4();
        popUpToBuilder.invoke(a4Var);
        this.f58696f = a4Var.a();
        this.f58697g = a4Var.b();
    }

    public final <T> void q(Function1<? super a4, Unit> popUpToBuilder) {
        Intrinsics.p(popUpToBuilder, "popUpToBuilder");
        Intrinsics.P();
        throw null;
    }

    public final <T> void r(@qd.l KClass<T> route, @qd.l Function1<? super a4, Unit> popUpToBuilder) {
        Intrinsics.p(route, "route");
        Intrinsics.p(popUpToBuilder, "popUpToBuilder");
        D(route);
        B(-1);
        a4 a4Var = new a4();
        popUpToBuilder.invoke(a4Var);
        this.f58696f = a4Var.a();
        this.f58697g = a4Var.b();
    }

    public final void z(boolean z10) {
        this.f58692b = z10;
    }
}