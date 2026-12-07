package androidx.savedstate.serialization.serializers;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.i0;
import kotlinx.coroutines.flow.z0;

/* JADX INFO: compiled from: MutableStateFlowSerializer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R \u0010\u0019\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u001a"}, d2 = {"Landroidx/savedstate/serialization/serializers/i;", "T", "Lkotlinx/serialization/j;", "Lkotlinx/coroutines/flow/i0;", "valueSerializer", "<init>", "(Lkotlinx/serialization/j;)V", "Lkotlinx/serialization/encoding/h;", "encoder", "value", "", "h", "(Lkotlinx/serialization/encoding/h;Lkotlinx/coroutines/flow/i0;)V", "Lkotlinx/serialization/encoding/f;", "decoder", "f", "(Lkotlinx/serialization/encoding/f;)Lkotlinx/coroutines/flow/i0;", "a", "Lkotlinx/serialization/j;", "Lkotlinx/serialization/descriptors/f;", "b", "Lkotlinx/serialization/descriptors/f;", "()Lkotlinx/serialization/descriptors/f;", "g", "()V", "descriptor", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i<T> implements kotlinx.serialization.j<i0<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.j<T> f63129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.descriptors.f f63130b;

    public i(@qd.l kotlinx.serialization.j<T> valueSerializer) {
        Intrinsics.p(valueSerializer, "valueSerializer");
        this.f63129a = valueSerializer;
        kotlinx.serialization.descriptors.n nVarU = valueSerializer.a().U();
        this.f63130b = nVarU instanceof kotlinx.serialization.descriptors.e ? kotlinx.serialization.descriptors.m.c("kotlinx.coroutines.flow.MutableStateFlow", (kotlinx.serialization.descriptors.e) nVarU) : kotlinx.serialization.descriptors.m.d("kotlinx.coroutines.flow.MutableStateFlow", valueSerializer.a());
    }

    public static /* synthetic */ void g() {
    }

    @Override // kotlinx.serialization.j, kotlinx.serialization.b0, kotlinx.serialization.e
    @qd.l
    public kotlinx.serialization.descriptors.f a() {
        return this.f63130b;
    }

    @Override // kotlinx.serialization.e
    @qd.l
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public i0<T> d(@qd.l kotlinx.serialization.encoding.f decoder) {
        Intrinsics.p(decoder, "decoder");
        return z0.a(decoder.E(this.f63129a));
    }

    @Override // kotlinx.serialization.b0
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void b(@qd.l kotlinx.serialization.encoding.h encoder, @qd.l i0<T> value) {
        Intrinsics.p(encoder, "encoder");
        Intrinsics.p(value, "value");
        encoder.d(this.f63129a, value.getValue());
    }
}