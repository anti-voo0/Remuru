package kotlinx.coroutines.internal;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.w2;

/* JADX INFO: compiled from: MainDispatchers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\n\u001a!\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013\"\u001a\u0010\u0019\u001a\u00020\u00068\u0002X\u0082D¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lkotlinx/coroutines/internal/h0;", "", "factories", "Lkotlinx/coroutines/w2;", "f", "(Lkotlinx/coroutines/internal/h0;Ljava/util/List;)Lkotlinx/coroutines/w2;", "", "d", "(Lkotlinx/coroutines/w2;)Z", "", "cause", "", "errorHint", "Lkotlinx/coroutines/internal/k0;", "a", "(Ljava/lang/Throwable;Ljava/lang/String;)Lkotlinx/coroutines/internal/k0;", "", "e", "()Ljava/lang/Void;", "Ljava/lang/String;", "FAST_SERVICE_LOADER_PROPERTY_NAME", "b", "Z", "c", "()V", "SUPPORT_MISSING", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMainDispatchers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainDispatchers.kt\nkotlinx/coroutines/internal/MainDispatchersKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n1#2:131\n*E\n"})
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f110451a = "kotlinx.coroutines.fast.service.loader";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f110452b = false;

    private static final k0 a(Throwable th, String str) throws Throwable {
        if (th != null) {
            throw th;
        }
        e();
        throw null;
    }

    static /* synthetic */ k0 b(Throwable th, String str, int i10, Object obj) throws Throwable {
        if ((i10 & 1) != 0) {
            th = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        a(th, str);
        throw null;
    }

    private static /* synthetic */ void c() {
    }

    @h2
    public static final boolean d(@qd.l w2 w2Var) {
        return w2Var.U0() instanceof k0;
    }

    @qd.l
    public static final Void e() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    @h2
    @qd.l
    public static final w2 f(@qd.l h0 h0Var, @qd.l List<? extends h0> list) throws Throwable {
        try {
            return h0Var.c(list);
        } catch (Throwable th) {
            a(th, h0Var.b());
            throw null;
        }
    }
}