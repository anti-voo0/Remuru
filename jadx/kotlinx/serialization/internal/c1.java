package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.encoding.d;

/* JADX INFO: compiled from: Tuples.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u0004B%\b\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00028\u00022\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0001H$¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00028\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0018\u0010\t\u001a\u00028\u0000*\u00028\u00028$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\n\u001a\u00028\u0001*\u00028\u00028$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001c\u0082\u0001\u0002\u001e\u001f¨\u0006 "}, d2 = {"Lkotlinx/serialization/internal/c1;", "K", "V", "R", "Lkotlinx/serialization/j;", "keySerializer", "valueSerializer", "<init>", "(Lkotlinx/serialization/j;Lkotlinx/serialization/j;)V", "key", "value", "j", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/serialization/encoding/h;", "encoder", "", "b", "(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)V", "Lkotlinx/serialization/encoding/f;", "decoder", "d", "(Lkotlinx/serialization/encoding/f;)Ljava/lang/Object;", "a", "Lkotlinx/serialization/j;", "g", "()Lkotlinx/serialization/j;", "i", "f", "(Ljava/lang/Object;)Ljava/lang/Object;", "h", "Lkotlinx/serialization/internal/m1;", "Lkotlinx/serialization/internal/b2;", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
@SourceDebugExtension({"SMAP\nTuples.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tuples.kt\nkotlinx/serialization/internal/KeyValueSerializer\n+ 2 Decoding.kt\nkotlinx/serialization/encoding/DecodingKt\n*L\n1#1,168:1\n570#2,4:169\n*S KotlinDebug\n*F\n+ 1 Tuples.kt\nkotlinx/serialization/internal/KeyValueSerializer\n*L\n35#1:169,4\n*E\n"})
public abstract class c1<K, V, R> implements kotlinx.serialization.j<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.j<K> f110935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.j<V> f110936b;

    public /* synthetic */ c1(kotlinx.serialization.j jVar, kotlinx.serialization.j jVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(jVar, jVar2);
    }

    @Override // kotlinx.serialization.b0
    public void b(@qd.l kotlinx.serialization.encoding.h encoder, R r10) {
        Intrinsics.p(encoder, "encoder");
        kotlinx.serialization.encoding.e eVarB = encoder.b(a());
        eVarB.E(a(), 0, this.f110935a, f(r10));
        eVarB.E(a(), 1, this.f110936b, h(r10));
        eVarB.c(a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.e
    public R d(@qd.l kotlinx.serialization.encoding.f decoder) {
        Intrinsics.p(decoder, "decoder");
        kotlinx.serialization.descriptors.f fVarA = a();
        kotlinx.serialization.encoding.d dVarB = decoder.b(fVarA);
        Object objD = k3.f110998a;
        Object objD2 = k3.f110998a;
        while (true) {
            int iU = dVarB.u(a());
            if (iU == -1) {
                if (objD == k3.f110998a) {
                    throw new SerializationException("Element 'key' is missing");
                }
                if (objD2 == k3.f110998a) {
                    throw new SerializationException("Element 'value' is missing");
                }
                R r10 = (R) j(objD, objD2);
                dVarB.c(fVarA);
                return r10;
            }
            if (iU == 0) {
                objD = d.b.d(dVarB, a(), 0, this.f110935a, null, 8, null);
            } else {
                if (iU != 1) {
                    throw new SerializationException(android.support.v4.media.a.a("Invalid index: ", iU));
                }
                objD2 = d.b.d(dVarB, a(), 1, this.f110936b, null, 8, null);
            }
        }
    }

    protected abstract K f(R r10);

    @qd.l
    protected final kotlinx.serialization.j<K> g() {
        return this.f110935a;
    }

    protected abstract V h(R r10);

    @qd.l
    protected final kotlinx.serialization.j<V> i() {
        return this.f110936b;
    }

    protected abstract R j(K k10, V v10);

    private c1(kotlinx.serialization.j<K> jVar, kotlinx.serialization.j<V> jVar2) {
        this.f110935a = jVar;
        this.f110936b = jVar2;
    }
}