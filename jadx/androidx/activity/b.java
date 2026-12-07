package androidx.activity;

import androidx.lifecycle.g2;
import androidx.lifecycle.k2;
import androidx.lifecycle.n2;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ActivityViewModelLazy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0010\b\n\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001aM\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0010\b\n\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00032\u0010\b\n\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"Landroidx/lifecycle/g2;", "VM", "Landroidx/activity/ComponentActivity;", "Lkotlin/Function0;", "Landroidx/lifecycle/k2$c;", "factoryProducer", "Lkotlin/Lazy;", "a", "(Landroidx/activity/ComponentActivity;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;", "Lx2/a;", "extrasProducer", "b", "(Landroidx/activity/ComponentActivity;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;", "activity"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b {

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nActivityViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt$viewModels$1\n*L\n1#1,83:1\n*E\n"})
    public static final class a implements Function0<n2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentActivity f1228a;

        public a(ComponentActivity componentActivity) {
            this.f1228a = componentActivity;
        }

        public final n2 d() {
            return this.f1228a.getViewModelStore();
        }

        @Override // kotlin.jvm.functions.Function0
        public n2 invoke() {
            return this.f1228a.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: androidx.activity.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nActivityViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt$viewModels$2\n*L\n1#1,83:1\n*E\n"})
    public static final class C0002b implements Function0<x2.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentActivity f1229a;

        public C0002b(ComponentActivity componentActivity) {
            this.f1229a = componentActivity;
        }

        public final x2.a d() {
            return this.f1229a.getDefaultViewModelCreationExtras();
        }

        @Override // kotlin.jvm.functions.Function0
        public x2.a invoke() {
            return this.f1229a.getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nActivityViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt$viewModels$3\n*L\n1#1,83:1\n*E\n"})
    public static final class c implements Function0<n2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentActivity f1230a;

        public c(ComponentActivity componentActivity) {
            this.f1230a = componentActivity;
        }

        public final n2 d() {
            return this.f1230a.getViewModelStore();
        }

        @Override // kotlin.jvm.functions.Function0
        public n2 invoke() {
            return this.f1230a.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nActivityViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt$viewModels$4\n*L\n1#1,83:1\n*E\n"})
    public static final class d implements Function0<x2.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<x2.a> f1231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ComponentActivity f1232b;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function0<? extends x2.a> function0, ComponentActivity componentActivity) {
            this.f1231a = function0;
            this.f1232b = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final x2.a invoke() {
            x2.a aVarInvoke;
            Function0<x2.a> function0 = this.f1231a;
            return (function0 == null || (aVarInvoke = function0.invoke()) == null) ? this.f1232b.getDefaultViewModelCreationExtras() : aVarInvoke;
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nActivityViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt$viewModels$factoryPromise$1\n*L\n1#1,83:1\n*E\n"})
    public static final class e implements Function0<k2.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentActivity f1233a;

        public e(ComponentActivity componentActivity) {
            this.f1233a = componentActivity;
        }

        public final k2.c d() {
            return this.f1233a.getDefaultViewModelProviderFactory();
        }

        @Override // kotlin.jvm.functions.Function0
        public k2.c invoke() {
            return this.f1233a.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nActivityViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt$viewModels$factoryPromise$2\n*L\n1#1,83:1\n*E\n"})
    public static final class f implements Function0<k2.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ComponentActivity f1234a;

        public f(ComponentActivity componentActivity) {
            this.f1234a = componentActivity;
        }

        public final k2.c d() {
            return this.f1234a.getDefaultViewModelProviderFactory();
        }

        @Override // kotlin.jvm.functions.Function0
        public k2.c invoke() {
            return this.f1234a.getDefaultViewModelProviderFactory();
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Superseded by viewModels that takes a CreationExtras")
    @androidx.annotation.l0
    public static final <VM extends g2> Lazy<VM> a(ComponentActivity componentActivity, Function0<? extends k2.c> function0) {
        Intrinsics.p(componentActivity, "<this>");
        Intrinsics.P();
        throw null;
    }

    @androidx.annotation.l0
    public static final <VM extends g2> Lazy<VM> b(ComponentActivity componentActivity, Function0<? extends x2.a> function0, Function0<? extends k2.c> function02) {
        Intrinsics.p(componentActivity, "<this>");
        Intrinsics.P();
        throw null;
    }

    public static Lazy c(ComponentActivity componentActivity, Function0 function0, int i10, Object obj) {
        Intrinsics.p(componentActivity, "<this>");
        Intrinsics.P();
        throw null;
    }

    public static Lazy d(ComponentActivity componentActivity, Function0 function0, Function0 function02, int i10, Object obj) {
        Intrinsics.p(componentActivity, "<this>");
        Intrinsics.P();
        throw null;
    }
}