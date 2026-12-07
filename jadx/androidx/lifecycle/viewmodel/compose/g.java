package androidx.lifecycle.viewmodel.compose;

import androidx.compose.runtime.saveable.d0;
import androidx.lifecycle.m1;
import kotlin.jvm.functions.Function0;
import kotlin.properties.PropertyDelegateProvider;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements PropertyDelegateProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f46995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f46996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f46997c;

    public /* synthetic */ g(m1 m1Var, d0 d0Var, Function0 function0) {
        this.f46995a = m1Var;
        this.f46996b = d0Var;
        this.f46997c = function0;
    }

    @Override // kotlin.properties.PropertyDelegateProvider
    public final Object a(Object obj, KProperty kProperty) {
        return k.n(this.f46995a, this.f46996b, this.f46997c, obj, kProperty);
    }
}