package androidx.lifecycle;

import androidx.lifecycle.g2;
import androidx.lifecycle.k2;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import x2.a;

/* JADX INFO: compiled from: ViewModelLazy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003BC\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/lifecycle/j2;", "Landroidx/lifecycle/g2;", "VM", "Lkotlin/Lazy;", "Lkotlin/reflect/KClass;", "viewModelClass", "Lkotlin/Function0;", "Landroidx/lifecycle/n2;", "storeProducer", "Landroidx/lifecycle/k2$c;", "factoryProducer", "Lx2/a;", "extrasProducer", "<init>", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "b0", "()Z", "a", "Lkotlin/reflect/KClass;", "b", "Lkotlin/jvm/functions/Function0;", "c", "d", "e", "Landroidx/lifecycle/g2;", "cached", "()Landroidx/lifecycle/g2;", "value", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j2<VM extends g2> implements Lazy<VM> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final KClass<VM> f46832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function0<n2> f46833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function0<k2.c> f46834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function0<x2.a> f46835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private VM f46836e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public j2(@qd.l KClass<VM> viewModelClass, @qd.l Function0<? extends n2> storeProducer, @qd.l Function0<? extends k2.c> factoryProducer) {
        this(viewModelClass, storeProducer, factoryProducer, null, 8, null);
        Intrinsics.p(viewModelClass, "viewModelClass");
        Intrinsics.p(storeProducer, "storeProducer");
        Intrinsics.p(factoryProducer, "factoryProducer");
    }

    public static a.b a() {
        return a.b.f119643c;
    }

    private static final a.b b() {
        return a.b.f119643c;
    }

    @Override // kotlin.Lazy
    public boolean b0() {
        return this.f46836e != null;
    }

    @Override // kotlin.Lazy
    @qd.l
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public VM getValue() {
        VM vm = this.f46836e;
        if (vm != null) {
            return vm;
        }
        VM vm2 = (VM) k2.f46849b.a(this.f46833b.invoke(), this.f46834c.invoke(), this.f46835d.invoke()).f(this.f46832a);
        this.f46836e = vm2;
        return vm2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public j2(@qd.l KClass<VM> viewModelClass, @qd.l Function0<? extends n2> storeProducer, @qd.l Function0<? extends k2.c> factoryProducer, @qd.l Function0<? extends x2.a> extrasProducer) {
        Intrinsics.p(viewModelClass, "viewModelClass");
        Intrinsics.p(storeProducer, "storeProducer");
        Intrinsics.p(factoryProducer, "factoryProducer");
        Intrinsics.p(extrasProducer, "extrasProducer");
        this.f46832a = viewModelClass;
        this.f46833b = storeProducer;
        this.f46834c = factoryProducer;
        this.f46835d = extrasProducer;
    }

    public /* synthetic */ j2(KClass kClass, Function0 function0, Function0 function02, Function0 function03, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kClass, function0, function02, (i10 & 8) != 0 ? new i2() : function03);
    }
}