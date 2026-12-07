package androidx.compose.runtime.retain;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RetainedEffect.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\u00072\u000e\b\u0004\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0086\b¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/runtime/retain/x;", "", "<init>", "()V", "Lkotlin/Function0;", "", "onRetiredEffect", "Landroidx/compose/runtime/retain/w;", "a", "(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/retain/w;", "runtime-retain"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f31085a = 0;

    /* JADX INFO: compiled from: RetainedEffect.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/runtime/retain/x$a", "Landroidx/compose/runtime/retain/w;", "", "a", "()V", "runtime-retain"}, k = 1, mv = {2, 1, 0}, xi = 176)
    @SourceDebugExtension({"SMAP\nRetainedEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RetainedEffect.kt\nandroidx/compose/runtime/retain/RetainedEffectScope$onRetire$1\n*L\n1#1,297:1\n*E\n"})
    public static final class a implements w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f31086a;

        public a(Function0<Unit> function0) {
            this.f31086a = function0;
        }

        @Override // androidx.compose.runtime.retain.w
        public void a() {
            this.f31086a.invoke();
        }
    }

    @qd.l
    public final w a(@qd.l Function0<Unit> function0) {
        return new a(function0);
    }
}