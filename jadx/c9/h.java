package c9;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.s2;

/* JADX INFO: compiled from: DispatcherModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lc9/h;", "", "<init>", "()V", "Lc9/k;", "b", "()Lc9/k;", "Lkotlinx/coroutines/r0;", "a", "()Lkotlinx/coroutines/r0;", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
@dagger.h
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f68579a = 0;

    @dagger.i
    @a
    @qd.l
    @wb.f
    public final r0 a() {
        return s0.a(CoroutineContext.Element.DefaultImpls.d((s2) m3.c(null, 1, null), j1.c()));
    }

    @dagger.i
    @qd.l
    public final k b() {
        return new g();
    }
}