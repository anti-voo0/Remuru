package androidx.activity;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a@\u0010\n\u001a\u00020\u0006*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/activity/j1;", "Landroidx/lifecycle/o0;", "owner", "", "enabled", "Lkotlin/Function1;", "Landroidx/activity/f1;", "", "Lkotlin/ExtensionFunctionType;", "onBackPressed", "a", "(Landroidx/activity/j1;Landroidx/lifecycle/o0;ZLkotlin/jvm/functions/Function1;)Landroidx/activity/f1;", "activity"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class k1 {

    /* JADX INFO: compiled from: OnBackPressedDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/activity/k1$a", "Landroidx/activity/f1;", "", "handleOnBackPressed", "()V", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<f1, Unit> f1395a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(boolean z10, Function1<? super f1, Unit> function1) {
            super(z10);
            this.f1395a = function1;
        }

        @Override // androidx.activity.f1
        public void handleOnBackPressed() {
            this.f1395a.invoke(this);
        }
    }

    @qd.l
    public static final f1 a(@qd.l j1 j1Var, @qd.m androidx.lifecycle.o0 o0Var, boolean z10, @qd.l Function1<? super f1, Unit> onBackPressed) {
        Intrinsics.p(j1Var, "<this>");
        Intrinsics.p(onBackPressed, "onBackPressed");
        a aVar = new a(z10, onBackPressed);
        if (o0Var != null) {
            j1Var.f(o0Var, aVar);
            return aVar;
        }
        j1Var.e(aVar);
        return aVar;
    }

    public static /* synthetic */ f1 b(j1 j1Var, androidx.lifecycle.o0 o0Var, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            o0Var = null;
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return a(j1Var, o0Var, z10, function1);
    }
}