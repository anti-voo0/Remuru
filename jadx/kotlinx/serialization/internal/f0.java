package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlinx.serialization.descriptors.e;

/* JADX INFO: compiled from: BuiltInSerializers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lkotlinx/serialization/internal/f0;", "Lkotlinx/serialization/j;", "Lkotlin/time/Duration;", "<init>", "()V", "Lkotlinx/serialization/encoding/h;", "encoder", "value", "", "g", "(Lkotlinx/serialization/encoding/h;J)V", "Lkotlinx/serialization/encoding/f;", "decoder", "f", "(Lkotlinx/serialization/encoding/f;)J", "Lkotlinx/serialization/descriptors/f;", "b", "Lkotlinx/serialization/descriptors/f;", "a", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
public final class f0 implements kotlinx.serialization.j<Duration> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final f0 f110948a = new f0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f110949b = new s2("kotlin.time.Duration", e.i.f110887a);

    private f0() {
    }

    @Override // kotlinx.serialization.j, kotlinx.serialization.b0, kotlinx.serialization.e
    @qd.l
    public kotlinx.serialization.descriptors.f a() {
        return f110949b;
    }

    @Override // kotlinx.serialization.b0
    public /* bridge */ /* synthetic */ void b(kotlinx.serialization.encoding.h hVar, Object obj) {
        g(hVar, ((Duration) obj).h0());
    }

    @Override // kotlinx.serialization.e
    public /* bridge */ /* synthetic */ Object d(kotlinx.serialization.encoding.f fVar) {
        return Duration.f(f(fVar));
    }

    public long f(@qd.l kotlinx.serialization.encoding.f decoder) {
        Intrinsics.p(decoder, "decoder");
        return Duration.f108853b.V(decoder.p());
    }

    public void g(@qd.l kotlinx.serialization.encoding.h encoder, long j10) {
        Intrinsics.p(encoder, "encoder");
        encoder.t(Duration.Y(j10));
    }
}