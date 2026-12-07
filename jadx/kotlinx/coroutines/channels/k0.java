package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlinx.coroutines.a4;
import kotlinx.coroutines.internal.u0;

/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\r\u001a\u00020\f2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lkotlinx/coroutines/channels/k0;", "E", "Lkotlinx/coroutines/a4;", "Lkotlinx/coroutines/p;", "Lkotlinx/coroutines/channels/t;", "cont", "<init>", "(Lkotlinx/coroutines/p;)V", "Lkotlinx/coroutines/internal/u0;", "segment", "", "index", "", "b", "(Lkotlinx/coroutines/internal/u0;I)V", "a", "Lkotlinx/coroutines/p;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class k0<E> implements a4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    public final kotlinx.coroutines.p<t<? extends E>> f109189a;

    /* JADX WARN: Multi-variable type inference failed */
    public k0(@qd.l kotlinx.coroutines.p<? super t<? extends E>> pVar) {
        this.f109189a = pVar;
    }

    @Override // kotlinx.coroutines.a4
    public void b(@qd.l u0<?> u0Var, int i10) {
        this.f109189a.b(u0Var, i10);
    }
}