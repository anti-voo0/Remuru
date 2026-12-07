package kotlinx.serialization.internal;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.i
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00010\u0004B\t\b\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\u00020\n*\u00028\u0001H$¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f*\u00028\u0001H$¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00028\u0002H$¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\n*\u00028\u0002H$¢\u0006\u0004\b\u0014\u0010\u000eJ\u0013\u0010\u0015\u001a\u00028\u0001*\u00028\u0002H$¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00028\u0002*\u00028\u0001H$¢\u0006\u0004\b\u0017\u0010\u0016J\u001b\u0010\u001a\u001a\u00020\u0019*\u00028\u00022\u0006\u0010\u0018\u001a\u00020\nH$¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00028\u0001H&¢\u0006\u0004\b\u001f\u0010 J!\u0010#\u001a\u00028\u00012\u0006\u0010\b\u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00018\u0001H\u0007¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00028\u00012\u0006\u0010\b\u001a\u00020!H\u0016¢\u0006\u0004\b%\u0010&J1\u0010*\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u00022\b\b\u0002\u0010)\u001a\u00020(H$¢\u0006\u0004\b*\u0010+J/\u0010-\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u00022\u0006\u0010,\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\nH$¢\u0006\u0004\b-\u0010.\u0082\u0001\u0002/0¨\u00061"}, d2 = {"Lkotlinx/serialization/internal/a;", "Element", "Collection", "Builder", "Lkotlinx/serialization/j;", "<init>", "()V", "Lkotlinx/serialization/encoding/d;", "decoder", "builder", "", "o", "(Lkotlinx/serialization/encoding/d;Ljava/lang/Object;)I", "j", "(Ljava/lang/Object;)I", "", "i", "(Ljava/lang/Object;)Ljava/util/Iterator;", "f", "()Ljava/lang/Object;", "g", "q", "(Ljava/lang/Object;)Ljava/lang/Object;", "p", "size", "", "h", "(Ljava/lang/Object;I)V", "Lkotlinx/serialization/encoding/h;", "encoder", "value", "b", "(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)V", "Lkotlinx/serialization/encoding/f;", "previous", "k", "(Lkotlinx/serialization/encoding/f;Ljava/lang/Object;)Ljava/lang/Object;", "d", "(Lkotlinx/serialization/encoding/f;)Ljava/lang/Object;", "index", "", "checkIndex", "m", "(Lkotlinx/serialization/encoding/d;ILjava/lang/Object;Z)V", "startIndex", "l", "(Lkotlinx/serialization/encoding/d;Ljava/lang/Object;II)V", "Lkotlinx/serialization/internal/x;", "Lkotlinx/serialization/internal/o1;", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class a<Element, Collection, Builder> implements kotlinx.serialization.j<Collection> {
    private a() {
    }

    public static /* synthetic */ void n(a aVar, kotlinx.serialization.encoding.d dVar, int i10, Object obj, boolean z10, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readElement");
        }
        if ((i11 & 8) != 0) {
            z10 = true;
        }
        aVar.m(dVar, i10, obj, z10);
    }

    private final int o(kotlinx.serialization.encoding.d dVar, Builder builder) {
        dVar.t(a());
        h(builder, -1);
        return -1;
    }

    @Override // kotlinx.serialization.b0
    public abstract void b(@qd.l kotlinx.serialization.encoding.h hVar, Collection collection);

    @Override // kotlinx.serialization.e
    public Collection d(@qd.l kotlinx.serialization.encoding.f decoder) {
        Intrinsics.p(decoder, "decoder");
        return k(decoder, null);
    }

    protected abstract Builder f();

    protected abstract int g(Builder builder);

    protected abstract void h(Builder builder, int i10);

    @qd.l
    protected abstract Iterator<Element> i(Collection collection);

    protected abstract int j(Collection collection);

    @kotlinx.serialization.i
    public final Collection k(@qd.l kotlinx.serialization.encoding.f decoder, @qd.m Collection collection) {
        Intrinsics.p(decoder, "decoder");
        Builder builderP = collection != null ? p(collection) : f();
        int iG = g(builderP);
        kotlinx.serialization.encoding.d dVarB = decoder.b(a());
        while (true) {
            int iU = dVarB.u(a());
            if (iU == -1) {
                dVarB.c(a());
                return q(builderP);
            }
            n(this, dVarB, iG + iU, builderP, false, 8, null);
        }
    }

    protected abstract void l(@qd.l kotlinx.serialization.encoding.d dVar, Builder builder, int i10, int i11);

    protected abstract void m(@qd.l kotlinx.serialization.encoding.d dVar, int i10, Builder builder, boolean z10);

    protected abstract Builder p(Collection collection);

    protected abstract Collection q(Builder builder);

    public a(DefaultConstructorMarker defaultConstructorMarker) {
    }
}