package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0096\u0001¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lkotlinx/serialization/internal/x3;", "Lkotlinx/serialization/j;", "", "<init>", "()V", "Lkotlinx/serialization/encoding/h;", "encoder", "value", "g", "(Lkotlinx/serialization/encoding/h;Lkotlin/Unit;)V", "Lkotlinx/serialization/encoding/f;", "decoder", "f", "(Lkotlinx/serialization/encoding/f;)V", "Lkotlinx/serialization/descriptors/f;", "a", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
public final class x3 implements kotlinx.serialization.j<Unit> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final x3 f111102b = new x3();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ z1<Unit> f111103a = new z1<>("kotlin.Unit", Unit.f107790a);

    private x3() {
    }

    @Override // kotlinx.serialization.j, kotlinx.serialization.b0, kotlinx.serialization.e
    @qd.l
    public kotlinx.serialization.descriptors.f a() {
        return this.f111103a.a();
    }

    @Override // kotlinx.serialization.e
    public /* bridge */ /* synthetic */ Object d(kotlinx.serialization.encoding.f fVar) {
        f(fVar);
        return Unit.f107790a;
    }

    public void f(@qd.l kotlinx.serialization.encoding.f decoder) {
        Intrinsics.p(decoder, "decoder");
        this.f111103a.d(decoder);
    }

    @Override // kotlinx.serialization.b0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(@qd.l kotlinx.serialization.encoding.h encoder, @qd.l Unit value) {
        Intrinsics.p(encoder, "encoder");
        Intrinsics.p(value, "value");
        this.f111103a.b(encoder, value);
    }
}