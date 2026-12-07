package androidx.navigation;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.c1;
import androidx.navigation.a2;
import d3.a;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.reflect.KClass;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: NavGraph.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010)\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000 t2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002:\u0001uB\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u0019\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\u000b2\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010 ¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\u000b2\u0012\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010$\"\u00020\u0001¢\u0006\u0004\b%\u0010&J\u0019\u0010)\u001a\u0004\u0018\u00010\u00012\b\b\u0001\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J9\u0010,\u001a\u0004\u0018\u00010\u00012\b\b\u0001\u0010(\u001a\u00020'2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u0004\u0018\u00010\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b.\u0010/J\u001a\u00101\u001a\u0004\u0018\u00010\u0001\"\u0006\b\u0000\u00100\u0018\u0001H\u0086\b¢\u0006\u0004\b1\u00102J\u001b\u00104\u001a\u0004\u0018\u00010\u00012\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u000303¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u001002\b\u0010\u000f\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b6\u00107J!\u00109\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\u0010H\u0007¢\u0006\u0004\b9\u0010:J\u0016\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00010;H\u0086\u0002¢\u0006\u0004\b<\u0010=J\u0015\u0010?\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u0000¢\u0006\u0004\b?\u0010@J\u0015\u0010A\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0001¢\u0006\u0004\bA\u0010\u001fJ\r\u0010B\u001a\u00020\u000b¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020'H\u0007¢\u0006\u0004\bD\u0010EJ\u0015\u0010G\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020'¢\u0006\u0004\bG\u0010HJ\u0015\u0010J\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020\u000e¢\u0006\u0004\bJ\u0010KJ\u001c\u0010M\u001a\u00020\u000b\"\n\b\u0000\u00100\u0018\u0001*\u00020LH\u0086\b¢\u0006\u0004\bM\u0010CJ%\u0010N\u001a\u00020\u000b\"\b\b\u0000\u00100*\u00020L2\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u000003¢\u0006\u0004\bN\u0010OJ\u001f\u0010P\u001a\u00020\u000b\"\b\b\u0000\u00100*\u00020L2\u0006\u0010I\u001a\u00028\u0000¢\u0006\u0004\bP\u0010QJ7\u0010V\u001a\u00020\u000b\"\u0004\b\u0000\u001002\f\u0010S\u001a\b\u0012\u0004\u0012\u00028\u00000R2\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000e0TH\u0007¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\u000eH\u0016¢\u0006\u0004\bX\u0010YJ\u001a\u0010Z\u001a\u00020\u00102\b\u0010>\u001a\u0004\u0018\u00010LH\u0096\u0002¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020'H\u0016¢\u0006\u0004\b\\\u0010ER\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R+\u0010f\u001a\u00020'2\u0006\u0010a\u001a\u00020'8G@BX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bb\u0010E\"\u0004\bc\u0010H*\u0004\bd\u0010eR/\u0010j\u001a\u0004\u0018\u00010\u000e2\b\u0010a\u001a\u0004\u0018\u00010\u000e8F@BX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bg\u0010Y\"\u0004\bh\u0010K*\u0004\bi\u0010eR!\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010k8GX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\bl\u0010m*\u0004\bn\u0010eR\u0014\u0010p\u001a\u00020\u000e8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bo\u0010YR\u001b\u0010s\u001a\u00020\u000e8GX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\bq\u0010Y*\u0004\br\u0010e¨\u0006v"}, d2 = {"Landroidx/navigation/g2;", "Landroidx/navigation/a2;", "", "Landroidx/navigation/t3;", "navGraphNavigator", "<init>", "(Landroidx/navigation/t3;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "e0", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "route", "", "searchChildren", "searchParent", "lastVisited", "Landroidx/navigation/a2$c;", "W0", "(Ljava/lang/String;ZZLandroidx/navigation/a2;)Landroidx/navigation/a2$c;", "Landroidx/navigation/y1;", "navDeepLinkRequest", "U0", "(Landroidx/navigation/y1;ZZLandroidx/navigation/a2;)Landroidx/navigation/a2$c;", "a0", "(Landroidx/navigation/y1;)Landroidx/navigation/a2$c;", "node", "w0", "(Landroidx/navigation/a2;)V", "", "nodes", "x0", "(Ljava/util/Collection;)V", "", "y0", "([Landroidx/navigation/a2;)V", "", "resId", "A0", "(I)Landroidx/navigation/a2;", "matchingDest", "F0", "(ILandroidx/navigation/a2;ZLandroidx/navigation/a2;)Landroidx/navigation/a2;", "C0", "(Ljava/lang/String;)Landroidx/navigation/a2;", "T", "z0", "()Landroidx/navigation/a2;", "Lkotlin/reflect/KClass;", "E0", "(Lkotlin/reflect/KClass;)Landroidx/navigation/a2;", "B0", "(Ljava/lang/Object;)Landroidx/navigation/a2;", "searchParents", "D0", "(Ljava/lang/String;Z)Landroidx/navigation/a2;", "", "iterator", "()Ljava/util/Iterator;", "other", "v0", "(Landroidx/navigation/g2;)V", "X0", "clear", "()V", "O0", "()I", "startDestId", "Z0", "(I)V", "startDestRoute", "c1", "(Ljava/lang/String;)V", "", "Y0", "d1", "(Lkotlin/reflect/KClass;)V", "a1", "(Ljava/lang/Object;)V", "Lkotlinx/serialization/j;", "serializer", "Lkotlin/Function1;", "parseRoute", "e1", "(Lkotlinx/serialization/j;Lkotlin/jvm/functions/Function1;)V", "toString", "()Ljava/lang/String;", "equals", "(Ljava/lang/Object;)Z", "hashCode", "Landroidx/navigation/internal/f0;", "h", "Landroidx/navigation/internal/f0;", "impl", "<set-?>", "P0", "f1", "getStartDestinationId$delegate", "(Landroidx/navigation/g2;)Ljava/lang/Object;", "startDestinationId", "S0", "g1", "getStartDestinationRoute$delegate", "startDestinationRoute", "Landroidx/collection/q3;", "J0", "()Landroidx/collection/q3;", "getNodes$delegate", "x", "displayName", "M0", "getStartDestDisplayName$delegate", "startDestDisplayName", "i", "a", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavGraph.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraph.android.kt\nandroidx/navigation/NavGraph\n+ 2 TypedArray.kt\nandroidx/core/content/res/TypedArrayKt\n+ 3 SparseArray.kt\nandroidx/collection/SparseArrayKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,304:1\n233#2,3:305\n22#3:308\n62#3,4:311\n1228#4,2:309\n*S KotlinDebug\n*F\n+ 1 NavGraph.android.kt\nandroidx/navigation/NavGraph\n*L\n49#1:305,3\n263#1:308\n270#1:311,4\n265#1:309,2\n*E\n"})
public class g2 extends a2 implements Iterable<a2>, KMappedMarker {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final a f59067i = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.navigation.internal.f0 f59068h;

    /* JADX INFO: compiled from: NavGraph.android.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b*\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/navigation/g2$a;", "", "<init>", "()V", "Landroidx/navigation/g2;", "Landroidx/navigation/a2;", "d", "(Landroidx/navigation/g2;)Landroidx/navigation/a2;", "Lkotlin/sequences/Sequence;", "b", "(Landroidx/navigation/g2;)Lkotlin/sequences/Sequence;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final a2 c(a2 it) {
            Intrinsics.p(it, "it");
            if (!(it instanceof g2)) {
                return null;
            }
            g2 g2Var = (g2) it;
            return g2Var.A0(g2Var.P0());
        }

        @qd.l
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public final Sequence<a2> b(@qd.l g2 g2Var) {
            Intrinsics.p(g2Var, "<this>");
            return SequencesKt.t(g2Var, new f2());
        }

        @JvmStatic
        @qd.l
        public final a2 d(@qd.l g2 g2Var) {
            Intrinsics.p(g2Var, "<this>");
            return (a2) SequencesKt.I1(b(g2Var));
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(@qd.l t3<? extends g2> navGraphNavigator) {
        super(navGraphNavigator);
        Intrinsics.p(navGraphNavigator, "navGraphNavigator");
        this.f59068h = new androidx.navigation.internal.f0(this);
    }

    public static a2 G0(g2 g2Var, int i10, a2 a2Var, boolean z10, a2 a2Var2, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findNodeComprehensive");
        }
        if ((i11 & 8) != 0) {
            a2Var2 = null;
        }
        return g2Var.f59068h.m(i10, a2Var, z10, a2Var2);
    }

    @JvmStatic
    @qd.l
    public static final a2 I0(@qd.l g2 g2Var) {
        return f59067i.d(g2Var);
    }

    private static Object L0(g2 g2Var) {
        return Reflection.t(new PropertyReference0Impl(g2Var.f59068h, androidx.navigation.internal.f0.class, "nodes", "getNodes$navigation_common_release()Landroidx/collection/SparseArrayCompat;", 0));
    }

    private static Object N0(g2 g2Var) {
        return Reflection.t(new PropertyReference0Impl(g2Var.f59068h, androidx.navigation.internal.f0.class, "startDestDisplayName", "getStartDestDisplayName$navigation_common_release()Ljava/lang/String;", 0));
    }

    private static Object Q0(g2 g2Var) {
        return Reflection.j(new MutablePropertyReference0Impl(g2Var.f59068h, androidx.navigation.internal.f0.class, "startDestinationId", "getStartDestinationId$navigation_common_release()I", 0));
    }

    private static Object T0(g2 g2Var) {
        return Reflection.j(new MutablePropertyReference0Impl(g2Var.f59068h, androidx.navigation.internal.f0.class, "startDestinationRoute", "getStartDestinationRoute$navigation_common_release()Ljava/lang/String;", 0));
    }

    private final void f1(int i10) {
        this.f59068h.K(i10);
    }

    private final void g1(String str) {
        this.f59068h.L(str);
    }

    @qd.m
    public final a2 A0(@androidx.annotation.d0 int i10) {
        return this.f59068h.h(i10);
    }

    @qd.m
    public final <T> a2 B0(@qd.m T t10) {
        return this.f59068h.i(t10);
    }

    @qd.m
    public final a2 C0(@qd.m String str) {
        return this.f59068h.j(str);
    }

    @qd.m
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final a2 D0(@qd.l String route, boolean z10) {
        Intrinsics.p(route, "route");
        return this.f59068h.k(route, z10);
    }

    @qd.m
    public final a2 E0(@qd.l KClass<?> route) {
        Intrinsics.p(route, "route");
        return this.f59068h.l(route);
    }

    @qd.m
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final a2 F0(@androidx.annotation.d0 int i10, @qd.m a2 a2Var, boolean z10, @qd.m a2 a2Var2) {
        return this.f59068h.m(i10, a2Var, z10, a2Var2);
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final androidx.collection.q3<a2> J0() {
        return this.f59068h.q();
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final String M0() {
        return this.f59068h.r();
    }

    @androidx.annotation.d0
    @Deprecated(message = "Use getStartDestinationId instead.", replaceWith = @ReplaceWith(expression = "startDestinationId", imports = {}))
    public final int O0() {
        return this.f59068h.u();
    }

    @androidx.annotation.d0
    public final int P0() {
        return this.f59068h.u();
    }

    @qd.m
    public final String S0() {
        return this.f59068h.v();
    }

    @qd.m
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final a2.c U0(@qd.l y1 navDeepLinkRequest, boolean z10, boolean z11, @qd.l a2 lastVisited) {
        Intrinsics.p(navDeepLinkRequest, "navDeepLinkRequest");
        Intrinsics.p(lastVisited, "lastVisited");
        return this.f59068h.y(super.a0(navDeepLinkRequest), navDeepLinkRequest, z10, z11, lastVisited);
    }

    @qd.m
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final a2.c W0(@qd.l String route, boolean z10, boolean z11, @qd.l a2 lastVisited) {
        Intrinsics.p(route, "route");
        Intrinsics.p(lastVisited, "lastVisited");
        return this.f59068h.z(route, z10, z11, lastVisited);
    }

    public final void X0(@qd.l a2 node) {
        Intrinsics.p(node, "node");
        this.f59068h.A(node);
    }

    public final <T> void Y0() {
        Intrinsics.P();
        throw null;
    }

    public final void Z0(int i10) {
        this.f59068h.K(i10);
    }

    @Override // androidx.navigation.a2
    @qd.m
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public a2.c a0(@qd.l y1 navDeepLinkRequest) {
        Intrinsics.p(navDeepLinkRequest, "navDeepLinkRequest");
        return this.f59068h.x(super.a0(navDeepLinkRequest), navDeepLinkRequest);
    }

    public final /* synthetic */ void a1(Object startDestRoute) {
        Intrinsics.p(startDestRoute, "startDestRoute");
        this.f59068h.G(startDestRoute);
    }

    public final void c1(@qd.l String startDestRoute) {
        Intrinsics.p(startDestRoute, "startDestRoute");
        androidx.navigation.internal.f0 f0Var = this.f59068h;
        f0Var.getClass();
        f0Var.L(startDestRoute);
    }

    public final void clear() {
        this.f59068h.g();
    }

    public final /* synthetic */ void d1(KClass startDestRoute) {
        Intrinsics.p(startDestRoute, "startDestRoute");
        this.f59068h.I(startDestRoute);
    }

    @Override // androidx.navigation.a2
    public void e0(@qd.l Context context, @qd.l AttributeSet attrs) {
        Intrinsics.p(context, "context");
        Intrinsics.p(attrs, "attrs");
        super.e0(context, attrs);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, a.b.f96410w);
        Intrinsics.o(typedArrayObtainAttributes, "obtainAttributes(...)");
        f1(typedArrayObtainAttributes.getResourceId(a.b.f96411x, 0));
        androidx.navigation.internal.f0 f0Var = this.f59068h;
        f0Var.C(a2.f58648f.d(new androidx.navigation.internal.h(context), f0Var.s()));
        Unit unit = Unit.f107790a;
        typedArrayObtainAttributes.recycle();
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final <T> void e1(@qd.l kotlinx.serialization.j<T> serializer, @qd.l Function1<? super a2, String> parseRoute) {
        Intrinsics.p(serializer, "serializer");
        Intrinsics.p(parseRoute, "parseRoute");
        this.f59068h.J(serializer, parseRoute);
    }

    @Override // androidx.navigation.a2
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof g2) && super.equals(obj)) {
            g2 g2Var = (g2) obj;
            if (this.f59068h.q().x() == g2Var.f59068h.q().x() && this.f59068h.u() == g2Var.f59068h.u()) {
                for (a2 a2Var : SequencesKt.j(androidx.collection.s3.k(this.f59068h.q()))) {
                    if (!a2Var.equals(g2Var.f59068h.q().g(a2Var.E()))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // androidx.navigation.a2
    public int hashCode() {
        int iU = this.f59068h.u();
        androidx.collection.q3<a2> q3VarQ = this.f59068h.q();
        int iX = q3VarQ.x();
        for (int i10 = 0; i10 < iX; i10++) {
            iU = (((iU * 31) + q3VarQ.m(i10)) * 31) + ((a2) q3VarQ.y(i10)).hashCode();
        }
        return iU;
    }

    @Override // java.lang.Iterable
    @qd.l
    public final Iterator<a2> iterator() {
        return this.f59068h.w();
    }

    @Override // androidx.navigation.a2
    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        a2 a2VarJ = this.f59068h.j(this.f59068h.v());
        if (a2VarJ == null) {
            a2VarJ = this.f59068h.h(this.f59068h.u());
        }
        sb2.append(" startDestination=");
        if (a2VarJ != null) {
            sb2.append("{");
            sb2.append(a2VarJ.toString());
            sb2.append("}");
        } else if (this.f59068h.v() != null) {
            sb2.append(this.f59068h.v());
        } else if (this.f59068h.t() != null) {
            sb2.append(this.f59068h.t());
        } else {
            sb2.append("0x" + Integer.toHexString(this.f59068h.s()));
        }
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    public final void v0(@qd.l g2 other) {
        Intrinsics.p(other, "other");
        this.f59068h.c(other);
    }

    public final void w0(@qd.l a2 node) {
        Intrinsics.p(node, "node");
        this.f59068h.d(node);
    }

    @Override // androidx.navigation.a2
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public String x() {
        return this.f59068h.o(super.x());
    }

    public final void x0(@qd.l Collection<? extends a2> nodes) {
        Intrinsics.p(nodes, "nodes");
        this.f59068h.e(nodes);
    }

    public final void y0(@qd.l a2... nodes) {
        Intrinsics.p(nodes, "nodes");
        this.f59068h.f((a2[]) Arrays.copyOf(nodes, nodes.length));
    }

    public final <T> a2 z0() {
        Intrinsics.P();
        throw null;
    }
}