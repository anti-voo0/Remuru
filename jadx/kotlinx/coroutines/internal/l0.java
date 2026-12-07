package kotlinx.coroutines.internal;

import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.w2;

/* JADX INFO: compiled from: MainDispatchers.kt */
/* JADX INFO: loaded from: classes7.dex */
@h2
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lkotlinx/coroutines/internal/l0;", "Lkotlinx/coroutines/internal/h0;", "<init>", "()V", "", "allFactories", "Lkotlinx/coroutines/w2;", "c", "(Ljava/util/List;)Lkotlinx/coroutines/w2;", "", "a", "()I", "loadPriority", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class l0 implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final l0 f110462a = new l0();

    private l0() {
    }

    @Override // kotlinx.coroutines.internal.h0
    public int a() {
        return -1;
    }

    @Override // kotlinx.coroutines.internal.h0
    @qd.m
    public String b() {
        return null;
    }

    @Override // kotlinx.coroutines.internal.h0
    @qd.l
    public w2 c(@qd.l List<? extends h0> list) {
        return new k0(null, null, 2, null);
    }
}