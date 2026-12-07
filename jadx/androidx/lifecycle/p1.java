package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.d0;
import androidx.lifecycle.k2;
import androidx.savedstate.j;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import x2.a;

/* JADX INFO: compiled from: SavedStateHandleSupport.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001*\u00028\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0018\u00010\nj\u0004\u0018\u0001`\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\r*\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013\"\u0014\u0010\u0015\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013\"\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00000\u00168\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017\"\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00168\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017\"\u001e\u0010\u001c\u001a\f\u0012\b\u0012\u00060\nj\u0002`\u000b0\u00168\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017\"\u0018\u0010\u001f\u001a\u00020\u001d*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001e\"\u0018\u0010\"\u001a\u00020 *\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010!¨\u0006#"}, d2 = {"Landroidx/savedstate/m;", "Landroidx/lifecycle/o2;", "T", "", "c", "(Landroidx/savedstate/m;)V", "savedStateRegistryOwner", "viewModelStoreOwner", "", "key", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "defaultArgs", "Landroidx/lifecycle/m1;", "a", "(Landroidx/savedstate/m;Landroidx/lifecycle/o2;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/lifecycle/m1;", "Lx2/a;", "b", "(Lx2/a;)Landroidx/lifecycle/m1;", "Ljava/lang/String;", "VIEWMODEL_KEY", "SAVED_STATE_KEY", "Lx2/a$c;", "Lx2/a$c;", "SAVED_STATE_REGISTRY_OWNER_KEY", "d", "VIEW_MODEL_STORE_OWNER_KEY", "e", "DEFAULT_ARGS_KEY", "Landroidx/lifecycle/t1;", "(Landroidx/lifecycle/o2;)Landroidx/lifecycle/t1;", "savedStateHandlesVM", "Landroidx/lifecycle/s1;", "(Landroidx/savedstate/m;)Landroidx/lifecycle/s1;", "savedStateHandlesProvider", "lifecycle-viewmodel-savedstate_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "SavedStateHandleSupport")
@SourceDebugExtension({"SMAP\nSavedStateHandleSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandleSupport.kt\nandroidx/lifecycle/SavedStateHandleSupport\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CreationExtras.kt\nandroidx/lifecycle/viewmodel/CreationExtras$Companion\n*L\n1#1,240:1\n1#2:241\n68#3:242\n68#3:243\n68#3:244\n*S KotlinDebug\n*F\n+ 1 SavedStateHandleSupport.kt\nandroidx/lifecycle/SavedStateHandleSupport\n*L\n230#1:242\n235#1:243\n239#1:244\n*E\n"})
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final String f46892a = "androidx.lifecycle.internal.SavedStateHandlesVM";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final String f46893b = "androidx.lifecycle.internal.SavedStateHandlesProvider";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final a.c<androidx.savedstate.m> f46894c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final a.c<o2> f46895d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final a.c<Bundle> f46896e = new d();

    /* JADX INFO: compiled from: SavedStateHandleSupport.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"androidx/lifecycle/p1$a", "Landroidx/lifecycle/k2$c;", "Landroidx/lifecycle/g2;", "T", "Lkotlin/reflect/KClass;", "modelClass", "Lx2/a;", "extras", "create", "(Lkotlin/reflect/KClass;Lx2/a;)Landroidx/lifecycle/g2;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements k2.c {
        a() {
        }

        @Override // androidx.lifecycle.k2.c
        public <T extends g2> T create(KClass<T> modelClass, x2.a extras) {
            Intrinsics.p(modelClass, "modelClass");
            Intrinsics.p(extras, "extras");
            return new t1();
        }
    }

    /* JADX INFO: compiled from: CreationExtras.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002¸\u0006\u0000"}, d2 = {"x2/a$a$a", "Lx2/a$c;", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements a.c<androidx.savedstate.m> {
    }

    /* JADX INFO: compiled from: CreationExtras.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002¸\u0006\u0000"}, d2 = {"x2/a$a$a", "Lx2/a$c;", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements a.c<o2> {
    }

    /* JADX INFO: compiled from: CreationExtras.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002¸\u0006\u0000"}, d2 = {"x2/a$a$a", "Lx2/a$c;", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d implements a.c<Bundle> {
    }

    private static final m1 a(androidx.savedstate.m mVar, o2 o2Var, String str, Bundle bundle) {
        s1 s1VarD = d(mVar);
        t1 t1VarE = e(o2Var);
        m1 m1Var = t1VarE.b().get(str);
        if (m1Var != null) {
            return m1Var;
        }
        m1 m1VarA = m1.f46876c.a(s1VarD.b(str), bundle);
        t1VarE.b().put(str, m1VarA);
        return m1VarA;
    }

    @qd.l
    @androidx.annotation.l0
    public static final m1 b(@qd.l x2.a aVar) {
        Intrinsics.p(aVar, "<this>");
        androidx.savedstate.m mVar = (androidx.savedstate.m) aVar.a(f46894c);
        if (mVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        o2 o2Var = (o2) aVar.a(f46895d);
        if (o2Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) aVar.a(f46896e);
        String str = (String) aVar.a(k2.f46850c);
        if (str != null) {
            return a(mVar, o2Var, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @androidx.annotation.l0
    public static final <T extends androidx.savedstate.m & o2> void c(@qd.l T t10) {
        Intrinsics.p(t10, "<this>");
        d0.b bVarD = t10.getLifecycle().d();
        if (bVarD != d0.b.INITIALIZED && bVarD != d0.b.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (t10.getSavedStateRegistry().b("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            s1 s1Var = new s1(t10.getSavedStateRegistry(), t10);
            t10.getSavedStateRegistry().d("androidx.lifecycle.internal.SavedStateHandlesProvider", s1Var);
            t10.getLifecycle().c(new n1(s1Var));
        }
    }

    @qd.l
    public static final s1 d(@qd.l androidx.savedstate.m mVar) {
        Intrinsics.p(mVar, "<this>");
        j.b bVarB = mVar.getSavedStateRegistry().b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        s1 s1Var = bVarB instanceof s1 ? (s1) bVarB : null;
        if (s1Var != null) {
            return s1Var;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    @qd.l
    public static final t1 e(@qd.l o2 o2Var) {
        Intrinsics.p(o2Var, "<this>");
        return (t1) k2.b.d(k2.f46849b, o2Var, new a(), null, 4, null).e("androidx.lifecycle.internal.SavedStateHandlesVM", Reflection.d(t1.class));
    }
}