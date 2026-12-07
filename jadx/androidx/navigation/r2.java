package androidx.navigation;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.k2;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aE\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001aW\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0010\b\n\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00052\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001aC\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001aU\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0010\b\n\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00052\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0017²\u0006\f\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/lifecycle/g2;", "VM", "Landroidx/fragment/app/Fragment;", "", "navGraphId", "Lkotlin/Function0;", "Landroidx/lifecycle/k2$c;", "factoryProducer", "Lkotlin/Lazy;", "e", "(Landroidx/fragment/app/Fragment;ILkotlin/jvm/functions/Function0;)Lkotlin/Lazy;", "Lx2/a;", "extrasProducer", "f", "(Landroidx/fragment/app/Fragment;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;", "", "navGraphRoute", "g", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;", "h", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;", "Landroidx/navigation/p0;", "backStackEntry", "navigation-fragment_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class r2 {

    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class a implements Function0<x2.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Lazy<p0> f59285a;

        public a(Lazy<p0> lazy) {
            this.f59285a = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final x2.a invoke() {
            return this.f59285a.getValue().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class b implements Function0<k2.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Lazy<p0> f59286a;

        public b(Lazy<p0> lazy) {
            this.f59286a = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final k2.c invoke() {
            return this.f59286a.getValue().getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class c implements Function0<x2.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<x2.a> f59287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Lazy<p0> f59288b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function0<? extends x2.a> function0, Lazy<p0> lazy) {
            this.f59287a = function0;
            this.f59288b = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final x2.a invoke() {
            x2.a aVarInvoke;
            Function0<x2.a> function0 = this.f59287a;
            return (function0 == null || (aVarInvoke = function0.invoke()) == null) ? this.f59288b.getValue().getDefaultViewModelCreationExtras() : aVarInvoke;
        }
    }

    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class d implements Function0<k2.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Lazy<p0> f59289a;

        public d(Lazy<p0> lazy) {
            this.f59289a = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final k2.c invoke() {
            return this.f59289a.getValue().getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class e implements Function0<x2.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Lazy<p0> f59290a;

        public e(Lazy<p0> lazy) {
            this.f59290a = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final x2.a invoke() {
            return this.f59290a.getValue().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class f implements Function0<k2.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Lazy<p0> f59291a;

        public f(Lazy<p0> lazy) {
            this.f59291a = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final k2.c invoke() {
            return this.f59291a.getValue().getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class g implements Function0<x2.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<x2.a> f59292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Lazy<p0> f59293b;

        /* JADX WARN: Multi-variable type inference failed */
        public g(Function0<? extends x2.a> function0, Lazy<p0> lazy) {
            this.f59292a = function0;
            this.f59293b = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final x2.a invoke() {
            x2.a aVarInvoke;
            Function0<x2.a> function0 = this.f59292a;
            return (function0 == null || (aVarInvoke = function0.invoke()) == null) ? this.f59293b.getValue().getDefaultViewModelCreationExtras() : aVarInvoke;
        }
    }

    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class h implements Function0<k2.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Lazy<p0> f59294a;

        public h(Lazy<p0> lazy) {
            this.f59294a = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final k2.c invoke() {
            return this.f59294a.getValue().getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class i implements Function0<p0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f59295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f59296b;

        public i(Fragment fragment, String str) {
            this.f59295a = fragment;
            this.f59296b = str;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final p0 invoke() {
            return androidx.navigation.fragment.f.a(this.f59295a).D(this.f59296b);
        }
    }

    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class j implements Function0<p0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f59297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f59298b;

        public j(Fragment fragment, int i10) {
            this.f59297a = fragment;
            this.f59298b = i10;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final p0 invoke() {
            return androidx.navigation.fragment.f.a(this.f59297a).B(this.f59298b);
        }
    }

    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class k implements Function0<p0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f59299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f59300b;

        public k(Fragment fragment, int i10) {
            this.f59299a = fragment;
            this.f59300b = i10;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final p0 invoke() {
            return androidx.navigation.fragment.f.a(this.f59299a).B(this.f59300b);
        }
    }

    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class l implements Function0<p0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f59301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f59302b;

        public l(Fragment fragment, String str) {
            this.f59301a = fragment;
            this.f59302b = str;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final p0 invoke() {
            return androidx.navigation.fragment.f.a(this.f59301a).D(this.f59302b);
        }
    }

    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class m implements Function0<androidx.lifecycle.n2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Lazy<p0> f59303a;

        public m(Lazy<p0> lazy) {
            this.f59303a = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.n2 invoke() {
            return this.f59303a.getValue().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class n implements Function0<androidx.lifecycle.n2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Lazy<p0> f59304a;

        public n(Lazy<p0> lazy) {
            this.f59304a = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.n2 invoke() {
            return this.f59304a.getValue().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class o implements Function0<androidx.lifecycle.n2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Lazy<p0> f59305a;

        public o(Lazy<p0> lazy) {
            this.f59305a = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.n2 invoke() {
            return this.f59305a.getValue().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: NavGraphViewModelLazy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class p implements Function0<androidx.lifecycle.n2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Lazy<p0> f59306a;

        public p(Lazy<p0> lazy) {
            this.f59306a = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.n2 invoke() {
            return this.f59306a.getValue().getViewModelStore();
        }
    }

    public static final p0 a(Lazy lazy) {
        return (p0) lazy.getValue();
    }

    public static final p0 b(Lazy lazy) {
        return (p0) lazy.getValue();
    }

    public static final p0 c(Lazy lazy) {
        return (p0) lazy.getValue();
    }

    public static final p0 d(Lazy lazy) {
        return (p0) lazy.getValue();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Superseded by navGraphViewModels that takes a CreationExtras producer")
    @androidx.annotation.l0
    public static final <VM extends androidx.lifecycle.g2> Lazy<VM> e(Fragment fragment, @androidx.annotation.d0 int i10, Function0<? extends k2.c> function0) {
        Intrinsics.p(fragment, "<this>");
        LazyKt.c(new j(fragment, i10));
        Intrinsics.P();
        throw null;
    }

    @androidx.annotation.l0
    public static final <VM extends androidx.lifecycle.g2> Lazy<VM> f(Fragment fragment, @androidx.annotation.d0 int i10, Function0<? extends x2.a> function0, Function0<? extends k2.c> function02) {
        Intrinsics.p(fragment, "<this>");
        LazyKt.c(new k(fragment, i10));
        Intrinsics.P();
        throw null;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Superseded by navGraphViewModels that takes a CreationExtras producer")
    @androidx.annotation.l0
    public static final <VM extends androidx.lifecycle.g2> Lazy<VM> g(Fragment fragment, String navGraphRoute, Function0<? extends k2.c> function0) {
        Intrinsics.p(fragment, "<this>");
        Intrinsics.p(navGraphRoute, "navGraphRoute");
        LazyKt.c(new l(fragment, navGraphRoute));
        Intrinsics.P();
        throw null;
    }

    @androidx.annotation.l0
    public static final <VM extends androidx.lifecycle.g2> Lazy<VM> h(Fragment fragment, String navGraphRoute, Function0<? extends x2.a> function0, Function0<? extends k2.c> function02) {
        Intrinsics.p(fragment, "<this>");
        Intrinsics.p(navGraphRoute, "navGraphRoute");
        LazyKt.c(new i(fragment, navGraphRoute));
        Intrinsics.P();
        throw null;
    }

    public static Lazy i(Fragment fragment, int i10, Function0 function0, int i11, Object obj) {
        Intrinsics.p(fragment, "<this>");
        LazyKt.c(new j(fragment, i10));
        Intrinsics.P();
        throw null;
    }

    public static Lazy j(Fragment fragment, int i10, Function0 function0, Function0 function02, int i11, Object obj) {
        Intrinsics.p(fragment, "<this>");
        LazyKt.c(new k(fragment, i10));
        Intrinsics.P();
        throw null;
    }

    public static Lazy k(Fragment fragment, String navGraphRoute, Function0 function0, int i10, Object obj) {
        Intrinsics.p(fragment, "<this>");
        Intrinsics.p(navGraphRoute, "navGraphRoute");
        LazyKt.c(new l(fragment, navGraphRoute));
        Intrinsics.P();
        throw null;
    }

    public static Lazy l(Fragment fragment, String navGraphRoute, Function0 function0, Function0 function02, int i10, Object obj) {
        Intrinsics.p(fragment, "<this>");
        Intrinsics.p(navGraphRoute, "navGraphRoute");
        LazyKt.c(new i(fragment, navGraphRoute));
        Intrinsics.P();
        throw null;
    }

    private static final p0 m(Lazy<p0> lazy) {
        return lazy.getValue();
    }

    private static final p0 n(Lazy<p0> lazy) {
        return lazy.getValue();
    }

    private static final p0 o(Lazy<p0> lazy) {
        return lazy.getValue();
    }

    private static final p0 p(Lazy<p0> lazy) {
        return lazy.getValue();
    }
}