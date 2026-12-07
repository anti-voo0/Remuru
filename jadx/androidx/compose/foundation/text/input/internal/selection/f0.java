package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.runtime.d9;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d9 f14343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.contextmenu.u f14344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f14345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f14346d;

    public /* synthetic */ f0(d9 d9Var, androidx.compose.foundation.contextmenu.u uVar, Function2 function2, a0 a0Var) {
        this.f14343a = d9Var;
        this.f14344b = uVar;
        this.f14345c = function2;
        this.f14346d = a0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return g0.e(this.f14343a, this.f14344b, this.f14345c, this.f14346d, (androidx.compose.foundation.contextmenu.s) obj);
    }
}