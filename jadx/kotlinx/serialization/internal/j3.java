package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.encoding.d;

/* JADX INFO: compiled from: Tuples.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00050\u0004B1\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ)\u0010\r\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ1\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u001a\u0010\"\u001a\u00020\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001a\u0010!¨\u0006#"}, d2 = {"Lkotlinx/serialization/internal/j3;", "A", "B", "C", "Lkotlinx/serialization/j;", "Lkotlin/Triple;", "aSerializer", "bSerializer", "cSerializer", "<init>", "(Lkotlinx/serialization/j;Lkotlinx/serialization/j;Lkotlinx/serialization/j;)V", "Lkotlinx/serialization/encoding/d;", "composite", "g", "(Lkotlinx/serialization/encoding/d;)Lkotlin/Triple;", "h", "Lkotlinx/serialization/encoding/h;", "encoder", "value", "", "k", "(Lkotlinx/serialization/encoding/h;Lkotlin/Triple;)V", "Lkotlinx/serialization/encoding/f;", "decoder", "j", "(Lkotlinx/serialization/encoding/f;)Lkotlin/Triple;", "a", "Lkotlinx/serialization/j;", "b", "c", "Lkotlinx/serialization/descriptors/f;", "d", "Lkotlinx/serialization/descriptors/f;", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
public final class j3<A, B, C> implements kotlinx.serialization.j<Triple<? extends A, ? extends B, ? extends C>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.j<A> f110987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.j<B> f110988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.j<C> f110989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.descriptors.f f110990d;

    public j3(@qd.l kotlinx.serialization.j<A> aSerializer, @qd.l kotlinx.serialization.j<B> bSerializer, @qd.l kotlinx.serialization.j<C> cSerializer) {
        Intrinsics.p(aSerializer, "aSerializer");
        Intrinsics.p(bSerializer, "bSerializer");
        Intrinsics.p(cSerializer, "cSerializer");
        this.f110987a = aSerializer;
        this.f110988b = bSerializer;
        this.f110989c = cSerializer;
        this.f110990d = kotlinx.serialization.descriptors.m.e("kotlin.Triple", new kotlinx.serialization.descriptors.f[0], new Function1() { // from class: kotlinx.serialization.internal.i3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return j3.i(this.f110980a, (kotlinx.serialization.descriptors.a) obj);
            }
        });
    }

    private final Triple<A, B, C> g(kotlinx.serialization.encoding.d dVar) {
        Object objD = d.b.d(dVar, this.f110990d, 0, this.f110987a, null, 8, null);
        Object objD2 = d.b.d(dVar, this.f110990d, 1, this.f110988b, null, 8, null);
        Object objD3 = d.b.d(dVar, this.f110990d, 2, this.f110989c, null, 8, null);
        dVar.c(this.f110990d);
        return new Triple<>(objD, objD2, objD3);
    }

    private final Triple<A, B, C> h(kotlinx.serialization.encoding.d dVar) {
        kotlinx.serialization.encoding.d dVar2;
        Object objD = k3.f110998a;
        Object objD2 = k3.f110998a;
        Object objD3 = k3.f110998a;
        while (true) {
            int iU = dVar.u(this.f110990d);
            if (iU == -1) {
                dVar.c(this.f110990d);
                if (objD == k3.f110998a) {
                    throw new SerializationException("Element 'first' is missing");
                }
                if (objD2 == k3.f110998a) {
                    throw new SerializationException("Element 'second' is missing");
                }
                if (objD3 != k3.f110998a) {
                    return new Triple<>(objD, objD2, objD3);
                }
                throw new SerializationException("Element 'third' is missing");
            }
            if (iU == 0) {
                dVar2 = dVar;
                objD = d.b.d(dVar2, this.f110990d, 0, this.f110987a, null, 8, null);
            } else if (iU == 1) {
                dVar2 = dVar;
                objD2 = d.b.d(dVar2, this.f110990d, 1, this.f110988b, null, 8, null);
            } else {
                if (iU != 2) {
                    throw new SerializationException(android.support.v4.media.a.a("Unexpected index ", iU));
                }
                objD3 = d.b.d(dVar, this.f110990d, 2, this.f110989c, null, 8, null);
            }
            dVar = dVar2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(j3 j3Var, kotlinx.serialization.descriptors.a buildClassSerialDescriptor) {
        Intrinsics.p(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        kotlinx.serialization.descriptors.a.b(buildClassSerialDescriptor, "first", j3Var.f110987a.a(), null, false, 12, null);
        kotlinx.serialization.descriptors.a.b(buildClassSerialDescriptor, "second", j3Var.f110988b.a(), null, false, 12, null);
        kotlinx.serialization.descriptors.a.b(buildClassSerialDescriptor, "third", j3Var.f110989c.a(), null, false, 12, null);
        return Unit.f107790a;
    }

    @Override // kotlinx.serialization.j, kotlinx.serialization.b0, kotlinx.serialization.e
    @qd.l
    public kotlinx.serialization.descriptors.f a() {
        return this.f110990d;
    }

    @Override // kotlinx.serialization.e
    @qd.l
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Triple<A, B, C> d(@qd.l kotlinx.serialization.encoding.f decoder) {
        Intrinsics.p(decoder, "decoder");
        return h(decoder.b(this.f110990d));
    }

    @Override // kotlinx.serialization.b0
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void b(@qd.l kotlinx.serialization.encoding.h encoder, @qd.l Triple<? extends A, ? extends B, ? extends C> value) {
        Intrinsics.p(encoder, "encoder");
        Intrinsics.p(value, "value");
        kotlinx.serialization.encoding.e eVarB = encoder.b(this.f110990d);
        eVarB.E(this.f110990d, 0, this.f110987a, value.f());
        eVarB.E(this.f110990d, 1, this.f110988b, value.g());
        eVarB.E(this.f110990d, 2, this.f110989c, value.h());
        eVarB.c(this.f110990d);
    }
}