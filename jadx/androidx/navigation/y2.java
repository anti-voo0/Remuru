package androidx.navigation;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: NavOptions.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\u0018\u00002\u00020\u0001:\u0001$B[\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\b\u0001\u0010\t\u001a\u00020\u0005\u0012\b\b\u0001\u0010\n\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0001\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eBS\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u0011BW\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0012\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u0014BQ\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\r\u0010\u001d\u001a\u00020\u0002¢\u0006\u0004\b\u001d\u0010\u001aJ\u001a\u0010\u001f\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0018J\u000f\u0010\"\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010%R\u001a\u0010\u0006\u001a\u00020\u00058GX\u0087\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010%R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010%R\u0017\u0010\t\u001a\u00020\u00058G¢\u0006\f\n\u0004\b)\u0010(\u001a\u0004\b$\u0010\u0018R\u0017\u0010\n\u001a\u00020\u00058G¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b&\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\u00058G¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b'\u0010\u0018R\u0017\u0010\f\u001a\u00020\u00058G¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b*\u0010\u0018R(\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010.\u001a\u0004\u0018\u00010\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001c\u0010/\u001a\u0004\b+\u0010#R0\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00122\f\u0010.\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0019\u00100\u001a\u0004\b,\u00101R(\u0010\u0015\u001a\u0004\u0018\u00010\u00012\b\u0010.\u001a\u0004\u0018\u00010\u00018\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001d\u00102\u001a\u0004\b-\u00103¨\u00064"}, d2 = {"Landroidx/navigation/y2;", "", "", "singleTop", "restoreState", "", "popUpToId", "popUpToInclusive", "popUpToSaveState", "enterAnim", "exitAnim", "popEnterAnim", "popExitAnim", "<init>", "(ZZIZZIIII)V", "", "popUpToRoute", "(ZZLjava/lang/String;ZZIIII)V", "Lkotlin/reflect/KClass;", "popUpToRouteClass", "(ZZLkotlin/reflect/KClass;ZZIIII)V", "popUpToRouteObject", "(ZZLjava/lang/Object;ZZIIII)V", "e", "()I", "k", "()Z", "m", "j", "l", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "a", "Z", "b", "c", "I", "f", "d", "g", "h", "i", "value", "Ljava/lang/String;", "Lkotlin/reflect/KClass;", "()Lkotlin/reflect/KClass;", "Ljava/lang/Object;", "()Ljava/lang/Object;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f59418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f59419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.d0
    private final int f59420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f59421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f59422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f59423f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f59424g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f59425h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f59426i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private String f59427j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private KClass<?> f59428k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private Object f59429l;

    /* JADX INFO: compiled from: NavOptions.android.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J+\u0010\u000e\u001a\u00020\u00002\b\b\u0001\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0012\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J.\u0010\u0015\u001a\u00020\u0000\"\n\b\u0000\u0010\u0014\u0018\u0001*\u00020\u00012\u0006\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0087\b¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u0018\u001a\u00020\u0000\"\b\b\u0000\u0010\u0014*\u00020\u00012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00172\u0006\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\u001a\u001a\u00020\u0000\"\b\b\u0000\u0010\u0014*\u00020\u00012\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00002\b\b\u0001\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00002\b\b\u0001\u0010\u001f\u001a\u00020\n¢\u0006\u0004\b \u0010\u001eJ\u0017\u0010\"\u001a\u00020\u00002\b\b\u0001\u0010!\u001a\u00020\n¢\u0006\u0004\b\"\u0010\u001eJ\u0017\u0010$\u001a\u00020\u00002\b\b\u0001\u0010#\u001a\u00020\n¢\u0006\u0004\b$\u0010\u001eJ\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010(R\u0016\u0010\b\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010(R\u0016\u0010*\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b \u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010+R\u001c\u0010.\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010/R\u0016\u00102\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010(R\u0016\u00103\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010(R\u0016\u0010\u001c\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b4\u0010)R\u0016\u0010\u001f\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010)R\u0016\u0010!\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b5\u0010)R\u0016\u0010#\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010)¨\u00066"}, d2 = {"Landroidx/navigation/y2$a;", "", "<init>", "()V", "", "singleTop", "d", "(Z)Landroidx/navigation/y2$a;", "restoreState", "v", "", "destinationId", "inclusive", "saveState", "h", "(IZZ)Landroidx/navigation/y2$a;", "", "route", "l", "(Ljava/lang/String;ZZ)Landroidx/navigation/y2$a;", "T", "p", "(ZZ)Landroidx/navigation/y2$a;", "Lkotlin/reflect/KClass;", "n", "(Lkotlin/reflect/KClass;ZZ)Landroidx/navigation/y2$a;", "j", "(Ljava/lang/Object;ZZ)Landroidx/navigation/y2$a;", "enterAnim", "b", "(I)Landroidx/navigation/y2$a;", "exitAnim", "c", "popEnterAnim", "e", "popExitAnim", "f", "Landroidx/navigation/y2;", "a", "()Landroidx/navigation/y2;", "Z", "I", "popUpToId", "Ljava/lang/String;", "popUpToRoute", "Lkotlin/reflect/KClass;", "popUpToRouteClass", "Ljava/lang/Object;", "popUpToRouteObject", "g", "popUpToInclusive", "popUpToSaveState", "i", "k", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavOptions.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavOptions.android.kt\nandroidx/navigation/NavOptions$Builder\n*L\n1#1,481:1\n334#1:482\n208#1:483\n340#1,2:484\n*S KotlinDebug\n*F\n+ 1 NavOptions.android.kt\nandroidx/navigation/NavOptions$Builder\n*L\n-1#1:482\n-1#1:483\n-1#1:484,2\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f59430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f59431b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private String f59433d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.m
        private KClass<?> f59434e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.m
        private Object f59435f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f59436g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f59437h;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.d0
        private int f59432c = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @androidx.annotation.a
        @androidx.annotation.b
        private int f59438i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @androidx.annotation.a
        @androidx.annotation.b
        private int f59439j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @androidx.annotation.a
        @androidx.annotation.b
        private int f59440k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @androidx.annotation.a
        @androidx.annotation.b
        private int f59441l = -1;

        public static /* synthetic */ a q(a aVar, int i10, boolean z10, boolean z11, int i11, Object obj) {
            if ((i11 & 4) != 0) {
                z11 = false;
            }
            aVar.h(i10, z10, z11);
            return aVar;
        }

        public static /* synthetic */ a r(a aVar, Object obj, boolean z10, boolean z11, int i10, Object obj2) {
            if ((i10 & 4) != 0) {
                z11 = false;
            }
            aVar.j(obj, z10, z11);
            return aVar;
        }

        public static /* synthetic */ a s(a aVar, String str, boolean z10, boolean z11, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                z11 = false;
            }
            aVar.l(str, z10, z11);
            return aVar;
        }

        public static /* synthetic */ a t(a aVar, KClass kClass, boolean z10, boolean z11, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                z11 = false;
            }
            aVar.n(kClass, z10, z11);
            return aVar;
        }

        public static a u(a aVar, boolean z10, boolean z11, int i10, Object obj) {
            Intrinsics.P();
            throw null;
        }

        @qd.l
        public final y2 a() {
            String str = this.f59433d;
            if (str != null) {
                return new y2(this.f59430a, this.f59431b, str, this.f59436g, this.f59437h, this.f59438i, this.f59439j, this.f59440k, this.f59441l);
            }
            KClass<?> kClass = this.f59434e;
            if (kClass != null) {
                return new y2(this.f59430a, this.f59431b, kClass, this.f59436g, this.f59437h, this.f59438i, this.f59439j, this.f59440k, this.f59441l);
            }
            Object obj = this.f59435f;
            if (obj == null) {
                return new y2(this.f59430a, this.f59431b, this.f59432c, this.f59436g, this.f59437h, this.f59438i, this.f59439j, this.f59440k, this.f59441l);
            }
            boolean z10 = this.f59430a;
            boolean z11 = this.f59431b;
            Intrinsics.m(obj);
            return new y2(z10, z11, obj, this.f59436g, this.f59437h, this.f59438i, this.f59439j, this.f59440k, this.f59441l);
        }

        @qd.l
        public final a b(@androidx.annotation.a @androidx.annotation.b int i10) {
            this.f59438i = i10;
            return this;
        }

        @qd.l
        public final a c(@androidx.annotation.a @androidx.annotation.b int i10) {
            this.f59439j = i10;
            return this;
        }

        @qd.l
        public final a d(boolean z10) {
            this.f59430a = z10;
            return this;
        }

        @qd.l
        public final a e(@androidx.annotation.a @androidx.annotation.b int i10) {
            this.f59440k = i10;
            return this;
        }

        @qd.l
        public final a f(@androidx.annotation.a @androidx.annotation.b int i10) {
            this.f59441l = i10;
            return this;
        }

        @JvmOverloads
        @qd.l
        public final a g(@androidx.annotation.d0 int i10, boolean z10) {
            q(this, i10, z10, false, 4, null);
            return this;
        }

        @JvmOverloads
        @qd.l
        public final a h(@androidx.annotation.d0 int i10, boolean z10, boolean z11) {
            this.f59432c = i10;
            this.f59433d = null;
            this.f59436g = z10;
            this.f59437h = z11;
            return this;
        }

        @JvmOverloads
        @qd.l
        public final <T> a i(@qd.l T route, boolean z10) {
            Intrinsics.p(route, "route");
            j(route, z10, false);
            return this;
        }

        @JvmOverloads
        @qd.l
        public final <T> a j(@qd.l T route, boolean z10, boolean z11) {
            Intrinsics.p(route, "route");
            this.f59435f = route;
            h(androidx.navigation.serialization.p.k(kotlinx.serialization.k0.i(Reflection.d(route.getClass()))), z10, z11);
            return this;
        }

        @JvmOverloads
        @qd.l
        public final a k(@qd.m String str, boolean z10) {
            s(this, str, z10, false, 4, null);
            return this;
        }

        @JvmOverloads
        @qd.l
        public final a l(@qd.m String str, boolean z10, boolean z11) {
            this.f59433d = str;
            this.f59432c = -1;
            this.f59436g = z10;
            this.f59437h = z11;
            return this;
        }

        @JvmOverloads
        @qd.l
        public final <T> a m(@qd.l KClass<T> route, boolean z10) {
            Intrinsics.p(route, "route");
            n(route, z10, false);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmOverloads
        @qd.l
        public final <T> a n(@qd.l KClass<T> route, boolean z10, boolean z11) {
            Intrinsics.p(route, "route");
            this.f59434e = route;
            this.f59432c = -1;
            this.f59436g = z10;
            this.f59437h = z11;
            return this;
        }

        @JvmOverloads
        public final <T> a o(boolean z10) {
            Intrinsics.P();
            throw null;
        }

        @JvmOverloads
        public final <T> a p(boolean z10, boolean z11) {
            Intrinsics.P();
            throw null;
        }

        @qd.l
        public final a v(boolean z10) {
            this.f59431b = z10;
            return this;
        }
    }

    public y2(boolean z10, boolean z11, @androidx.annotation.d0 int i10, boolean z12, boolean z13, @androidx.annotation.a @androidx.annotation.b int i11, @androidx.annotation.a @androidx.annotation.b int i12, @androidx.annotation.a @androidx.annotation.b int i13, @androidx.annotation.a @androidx.annotation.b int i14) {
        this.f59418a = z10;
        this.f59419b = z11;
        this.f59420c = i10;
        this.f59421d = z12;
        this.f59422e = z13;
        this.f59423f = i11;
        this.f59424g = i12;
        this.f59425h = i13;
        this.f59426i = i14;
    }

    @androidx.annotation.a
    @androidx.annotation.b
    public final int a() {
        return this.f59423f;
    }

    @androidx.annotation.a
    @androidx.annotation.b
    public final int b() {
        return this.f59424g;
    }

    @androidx.annotation.a
    @androidx.annotation.b
    public final int c() {
        return this.f59425h;
    }

    @androidx.annotation.a
    @androidx.annotation.b
    public final int d() {
        return this.f59426i;
    }

    @androidx.annotation.d0
    @Deprecated(message = "Use popUpToId instead.", replaceWith = @ReplaceWith(expression = "popUpToId", imports = {}))
    public final int e() {
        return this.f59420c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof y2)) {
            y2 y2Var = (y2) obj;
            if (this.f59418a == y2Var.f59418a && this.f59419b == y2Var.f59419b && this.f59420c == y2Var.f59420c && Intrinsics.g(this.f59427j, y2Var.f59427j) && Intrinsics.g(this.f59428k, y2Var.f59428k) && Intrinsics.g(this.f59429l, y2Var.f59429l) && this.f59421d == y2Var.f59421d && this.f59422e == y2Var.f59422e && this.f59423f == y2Var.f59423f && this.f59424g == y2Var.f59424g && this.f59425h == y2Var.f59425h && this.f59426i == y2Var.f59426i) {
                return true;
            }
        }
        return false;
    }

    @androidx.annotation.d0
    public final int f() {
        return this.f59420c;
    }

    @qd.m
    public final String g() {
        return this.f59427j;
    }

    @qd.m
    public final KClass<?> h() {
        return this.f59428k;
    }

    public int hashCode() {
        int i10 = (((((this.f59418a ? 1 : 0) * 31) + (this.f59419b ? 1 : 0)) * 31) + this.f59420c) * 31;
        String str = this.f59427j;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        KClass<?> kClass = this.f59428k;
        int iHashCode2 = (iHashCode + (kClass != null ? kClass.hashCode() : 0)) * 31;
        Object obj = this.f59429l;
        return ((((((((((((iHashCode2 + (obj != null ? obj.hashCode() : 0)) * 31) + (this.f59421d ? 1 : 0)) * 31) + (this.f59422e ? 1 : 0)) * 31) + this.f59423f) * 31) + this.f59424g) * 31) + this.f59425h) * 31) + this.f59426i;
    }

    @qd.m
    public final Object i() {
        return this.f59429l;
    }

    public final boolean j() {
        return this.f59421d;
    }

    public final boolean k() {
        return this.f59418a;
    }

    public final boolean l() {
        return this.f59422e;
    }

    public final boolean m() {
        return this.f59419b;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(y2.class.getSimpleName());
        sb2.append("(");
        if (this.f59418a) {
            sb2.append("launchSingleTop ");
        }
        if (this.f59419b) {
            sb2.append("restoreState ");
        }
        String str = this.f59427j;
        if ((str != null || this.f59420c != -1) && str != null) {
            sb2.append("popUpTo(");
            String str2 = this.f59427j;
            if (str2 != null) {
                sb2.append(str2);
            } else {
                KClass<?> kClass = this.f59428k;
                if (kClass != null) {
                    sb2.append(kClass);
                } else {
                    Object obj = this.f59429l;
                    if (obj != null) {
                        sb2.append(obj);
                    } else {
                        sb2.append("0x");
                        sb2.append(Integer.toHexString(this.f59420c));
                    }
                }
            }
            if (this.f59421d) {
                sb2.append(" inclusive");
            }
            if (this.f59422e) {
                sb2.append(" saveState");
            }
            sb2.append(")");
        }
        if (this.f59423f != -1 || this.f59424g != -1 || this.f59425h != -1 || this.f59426i != -1) {
            sb2.append("anim(enterAnim=0x");
            sb2.append(Integer.toHexString(this.f59423f));
            sb2.append(" exitAnim=0x");
            sb2.append(Integer.toHexString(this.f59424g));
            sb2.append(" popEnterAnim=0x");
            sb2.append(Integer.toHexString(this.f59425h));
            sb2.append(" popExitAnim=0x");
            sb2.append(Integer.toHexString(this.f59426i));
            sb2.append(")");
        }
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    public y2(boolean z10, boolean z11, @qd.m String str, boolean z12, boolean z13, int i10, int i11, int i12, int i13) {
        this(z10, z11, a2.f58648f.c(str).hashCode(), z12, z13, i10, i11, i12, i13);
        this.f59427j = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y2(boolean z10, boolean z11, @qd.m KClass<?> kClass, boolean z12, boolean z13, int i10, int i11, int i12, int i13) {
        this(z10, z11, androidx.navigation.serialization.p.k(kotlinx.serialization.k0.i(kClass)), z12, z13, i10, i11, i12, i13);
        Intrinsics.m(kClass);
        this.f59428k = kClass;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y2(boolean z10, boolean z11, @qd.l Object popUpToRouteObject, boolean z12, boolean z13, int i10, int i11, int i12, int i13) {
        this(z10, z11, androidx.navigation.serialization.p.k(kotlinx.serialization.k0.i(Reflection.d(popUpToRouteObject.getClass()))), z12, z13, i10, i11, i12, i13);
        Intrinsics.p(popUpToRouteObject, "popUpToRouteObject");
        this.f59429l = popUpToRouteObject;
    }
}