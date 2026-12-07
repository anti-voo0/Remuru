package androidx.navigation;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: NavGraphBuilder.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@d2
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0010!\n\u0002\b\u0004\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\b\u0010\fBH\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\r\u0012\f\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\r\u0012\u001b\u0010\u0012\u001a\u0017\u0012\u0004\u0012\u00020\u000f\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u0010¢\u0006\u0002\b\u00110\u000e¢\u0006\u0004\b\b\u0010\u0013BD\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0014\u0012\f\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\r\u0012\u001b\u0010\u0012\u001a\u0017\u0012\u0004\u0012\u00020\u000f\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u0010¢\u0006\u0002\b\u00110\u000e¢\u0006\u0004\b\b\u0010\u0015J%\u0010\u001a\u001a\u00020\u0019\"\b\b\u0000\u0010\u0017*\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u0019*\u00020\u0016H\u0086\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010!R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u001c\u0010.\u001a\b\u0012\u0002\b\u0003\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u0016028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Landroidx/navigation/i2;", "Landroidx/navigation/c2;", "Landroidx/navigation/g2;", "Landroidx/navigation/u3;", "provider", "", "id", "startDestination", "<init>", "(Landroidx/navigation/u3;II)V", "", "route", "(Landroidx/navigation/u3;Ljava/lang/String;Ljava/lang/String;)V", "Lkotlin/reflect/KClass;", "", "Lkotlin/reflect/KType;", "Landroidx/navigation/g3;", "Lkotlin/jvm/JvmSuppressWildcards;", "typeMap", "(Landroidx/navigation/u3;Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Ljava/util/Map;)V", "", "(Landroidx/navigation/u3;Ljava/lang/Object;Lkotlin/reflect/KClass;Ljava/util/Map;)V", "Landroidx/navigation/a2;", "D", "navDestination", "", "u", "(Landroidx/navigation/c2;)V", "w", "(Landroidx/navigation/a2;)V", "destination", "r", "s", "()Landroidx/navigation/g2;", "i", "Landroidx/navigation/u3;", "v", "()Landroidx/navigation/u3;", "j", "I", "startDestinationId", "k", "Ljava/lang/String;", "startDestinationRoute", "l", "Lkotlin/reflect/KClass;", "startDestinationClass", "m", "Ljava/lang/Object;", "startDestinationObject", "", "n", "Ljava/util/List;", "destinations", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavGraphBuilder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavGraphBuilder.android.kt\nandroidx/navigation/NavGraphBuilder\n+ 2 NavigatorProvider.android.kt\nandroidx/navigation/NavigatorProviderKt__NavigatorProvider_androidKt\n*L\n1#1,175:1\n115#2:176\n115#2:177\n115#2:178\n115#2:179\n*S KotlinDebug\n*F\n+ 1 NavGraphBuilder.android.kt\nandroidx/navigation/NavGraphBuilder\n*L\n100#1:176\n109#1:177\n119#1:178\n129#1:179\n*E\n"})
public class i2 extends c2<g2> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final u3 f59104i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.d0
    private int f59105j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private String f59106k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private KClass<?> f59107l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private Object f59108m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final List<a2> f59109n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Use routes to build your NavGraph instead", replaceWith = @ReplaceWith(expression = "NavGraphBuilder(provider, startDestination = startDestination.toString(), route = id.toString())", imports = {}))
    public i2(@qd.l u3 provider, @androidx.annotation.d0 int i10, @androidx.annotation.d0 int i11) {
        super(provider.e(q2.class), i10);
        Intrinsics.p(provider, "provider");
        this.f59109n = new ArrayList();
        this.f59104i = provider;
        this.f59105j = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String t(a2 it) {
        Intrinsics.p(it, "it");
        String strO = it.O();
        Intrinsics.m(strO);
        return strO;
    }

    public final void r(@qd.l a2 destination) {
        Intrinsics.p(destination, "destination");
        this.f59109n.add(destination);
    }

    @Override // androidx.navigation.c2
    @qd.l
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public g2 d() {
        g2 g2Var = (g2) super.d();
        g2Var.x0(this.f59109n);
        int i10 = this.f59105j;
        if (i10 == 0 && this.f59106k == null && this.f59107l == null && this.f59108m == null) {
            if (n() != null) {
                throw new IllegalStateException("You must set a start destination route");
            }
            throw new IllegalStateException("You must set a start destination id");
        }
        String str = this.f59106k;
        if (str != null) {
            Intrinsics.m(str);
            g2Var.c1(str);
            return g2Var;
        }
        KClass<?> kClass = this.f59107l;
        if (kClass != null) {
            Intrinsics.m(kClass);
            g2Var.e1(kotlinx.serialization.k0.i(kClass), new h2());
            return g2Var;
        }
        Object obj = this.f59108m;
        if (obj == null) {
            g2Var.Z0(i10);
            return g2Var;
        }
        Intrinsics.m(obj);
        g2Var.a1(obj);
        return g2Var;
    }

    public final <D extends a2> void u(@qd.l c2<? extends D> navDestination) {
        Intrinsics.p(navDestination, "navDestination");
        this.f59109n.add(navDestination.d());
    }

    @qd.l
    public final u3 v() {
        return this.f59104i;
    }

    public final void w(@qd.l a2 a2Var) {
        Intrinsics.p(a2Var, "<this>");
        r(a2Var);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(@qd.l u3 provider, @qd.l String startDestination, @qd.m String str) {
        super(provider.e(q2.class), str);
        Intrinsics.p(provider, "provider");
        Intrinsics.p(startDestination, "startDestination");
        this.f59109n = new ArrayList();
        this.f59104i = provider;
        this.f59106k = startDestination;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(@qd.l u3 provider, @qd.l KClass<?> startDestination, @qd.m KClass<?> kClass, @qd.l Map<KType, g3<?>> typeMap) {
        super(provider.e(q2.class), kClass, typeMap);
        Intrinsics.p(provider, "provider");
        Intrinsics.p(startDestination, "startDestination");
        Intrinsics.p(typeMap, "typeMap");
        this.f59109n = new ArrayList();
        this.f59104i = provider;
        this.f59107l = startDestination;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(@qd.l u3 provider, @qd.l Object startDestination, @qd.m KClass<?> kClass, @qd.l Map<KType, g3<?>> typeMap) {
        super(provider.e(q2.class), kClass, typeMap);
        Intrinsics.p(provider, "provider");
        Intrinsics.p(startDestination, "startDestination");
        Intrinsics.p(typeMap, "typeMap");
        this.f59109n = new ArrayList();
        this.f59104i = provider;
        this.f59108m = startDestination;
    }
}