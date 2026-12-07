package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NullableSerializer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c¨\u0006\u001e"}, d2 = {"Lkotlinx/serialization/internal/w1;", "", "T", "Lkotlinx/serialization/j;", "serializer", "<init>", "(Lkotlinx/serialization/j;)V", "Lkotlinx/serialization/encoding/h;", "encoder", "value", "", "b", "(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)V", "Lkotlinx/serialization/encoding/f;", "decoder", "d", "(Lkotlinx/serialization/encoding/f;)Ljava/lang/Object;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Lkotlinx/serialization/j;", "Lkotlinx/serialization/descriptors/f;", "Lkotlinx/serialization/descriptors/f;", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
public final class w1<T> implements kotlinx.serialization.j<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.j<T> f111094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.descriptors.f f111095b;

    public w1(@qd.l kotlinx.serialization.j<T> serializer) {
        Intrinsics.p(serializer, "serializer");
        this.f111094a = serializer;
        this.f111095b = new v2(serializer.a());
    }

    @Override // kotlinx.serialization.j, kotlinx.serialization.b0, kotlinx.serialization.e
    @qd.l
    public kotlinx.serialization.descriptors.f a() {
        return this.f111095b;
    }

    @Override // kotlinx.serialization.b0
    public void b(@qd.l kotlinx.serialization.encoding.h encoder, @qd.m T t10) {
        Intrinsics.p(encoder, "encoder");
        if (t10 == null) {
            encoder.A();
        } else {
            encoder.D();
            encoder.d(this.f111094a, t10);
        }
    }

    @Override // kotlinx.serialization.e
    @qd.m
    public T d(@qd.l kotlinx.serialization.encoding.f decoder) {
        Intrinsics.p(decoder, "decoder");
        if (decoder.B()) {
            return (T) decoder.E(this.f111094a);
        }
        return null;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && w1.class == obj.getClass() && Intrinsics.g(this.f111094a, ((w1) obj).f111094a);
    }

    public int hashCode() {
        return this.f111094a.hashCode();
    }
}