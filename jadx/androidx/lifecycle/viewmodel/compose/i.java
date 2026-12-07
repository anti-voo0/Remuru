package androidx.lifecycle.viewmodel.compose;

import androidx.compose.runtime.saveable.d0;
import androidx.lifecycle.m1;
import kotlin.jvm.functions.Function0;
import kotlin.properties.PropertyDelegateProvider;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements PropertyDelegateProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f47000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f47001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f47002c;

    public /* synthetic */ i(m1 m1Var, d0 d0Var, Function0 function0) {
        this.f47000a = m1Var;
        this.f47001b = d0Var;
        this.f47002c = function0;
    }

    @Override // kotlin.properties.PropertyDelegateProvider
    public final Object a(Object obj, KProperty kProperty) {
        return k.p(this.f47000a, this.f47001b, this.f47002c, obj, kProperty);
    }
}