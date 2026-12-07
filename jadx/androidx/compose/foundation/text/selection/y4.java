package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.d9;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y4 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d9 f15801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s4 f15802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.contextmenu.u f15803c;

    public /* synthetic */ y4(d9 d9Var, s4 s4Var, androidx.compose.foundation.contextmenu.u uVar) {
        this.f15801a = d9Var;
        this.f15802b = s4Var;
        this.f15803c = uVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return f5.l(this.f15801a, this.f15802b, this.f15803c, (androidx.compose.foundation.contextmenu.s) obj);
    }
}