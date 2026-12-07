package y2;

import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.r0;
import qd.l;

/* JADX INFO: compiled from: CloseableCoroutineScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u00020\u0003H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\b\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0004\u0010\u0007¨\u0006\t"}, d2 = {"Ly2/b;", "b", "()Ly2/b;", "Lkotlinx/coroutines/r0;", "a", "(Lkotlinx/coroutines/r0;)Ly2/b;", "", "Ljava/lang/String;", "VIEW_MODEL_SCOPE_KEY", "lifecycle-viewmodel_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final String f119810a = "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY";

    @l
    public static final b a(@l r0 r0Var) {
        Intrinsics.p(r0Var, "<this>");
        return new b(r0Var);
    }

    @l
    public static final b b() {
        CoroutineContext coroutineContextU0;
        try {
            coroutineContextU0 = j1.e().U0();
        } catch (IllegalStateException unused) {
            coroutineContextU0 = EmptyCoroutineContext.f108033a;
        } catch (NotImplementedError unused2) {
            coroutineContextU0 = EmptyCoroutineContext.f108033a;
        }
        return new b(coroutineContextU0.P(m3.c(null, 1, null)));
    }
}