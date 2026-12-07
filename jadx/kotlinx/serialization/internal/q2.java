package kotlinx.serialization.internal;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.internal.o2;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b!\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u000e\b\u0002\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00010\u00032\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005B\u0017\b\u0000\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00020\n*\u00028\u0002H\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\u00028\u0001*\u00028\u0002H\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u0010*\u00028\u00022\u0006\u0010\u000f\u001a\u00020\nH\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013*\u00028\u0001H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u0010*\u00028\u00022\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00028\u0002H\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00028\u0001H$¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010#\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010 \u001a\u00028\u00022\u0006\u0010\"\u001a\u00020!H$¢\u0006\u0004\b#\u0010$J'\u0010(\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\nH$¢\u0006\u0004\b(\u0010)J\u001d\u0010,\u001a\u00020\u00102\u0006\u0010&\u001a\u00020*2\u0006\u0010+\u001a\u00028\u0001¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00028\u00012\u0006\u0010\u001f\u001a\u00020.¢\u0006\u0004\b/\u00100R\u0017\u00105\u001a\u0002018\u0006¢\u0006\f\n\u0004\b,\u00102\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Lkotlinx/serialization/internal/q2;", "Element", "Array", "Lkotlinx/serialization/internal/o2;", "Builder", "Lkotlinx/serialization/internal/x;", "Lkotlinx/serialization/j;", "primitiveSerializer", "<init>", "(Lkotlinx/serialization/j;)V", "", "u", "(Lkotlinx/serialization/internal/o2;)I", "z", "(Lkotlinx/serialization/internal/o2;)Ljava/lang/Object;", "size", "", "v", "(Lkotlinx/serialization/internal/o2;I)V", "", "i", "(Ljava/lang/Object;)Ljava/util/Iterator;", "index", "element", "x", "(Lkotlinx/serialization/internal/o2;ILjava/lang/Object;)V", "t", "()Lkotlinx/serialization/internal/o2;", "w", "()Ljava/lang/Object;", "Lkotlinx/serialization/encoding/d;", "decoder", "builder", "", "checkIndex", "y", "(Lkotlinx/serialization/encoding/d;ILkotlinx/serialization/internal/o2;Z)V", "Lkotlinx/serialization/encoding/e;", "encoder", "content", "A", "(Lkotlinx/serialization/encoding/e;Ljava/lang/Object;I)V", "Lkotlinx/serialization/encoding/h;", "value", "b", "(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)V", "Lkotlinx/serialization/encoding/f;", "d", "(Lkotlinx/serialization/encoding/f;)Ljava/lang/Object;", "Lkotlinx/serialization/descriptors/f;", "Lkotlinx/serialization/descriptors/f;", "a", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
@SourceDebugExtension({"SMAP\nCollectionSerializers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionSerializers.kt\nkotlinx/serialization/internal/PrimitiveArraySerializer\n+ 2 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n*L\n1#1,283:1\n488#2,4:284\n*S KotlinDebug\n*F\n+ 1 CollectionSerializers.kt\nkotlinx/serialization/internal/PrimitiveArraySerializer\n*L\n174#1:284,4\n*E\n"})
public abstract class q2<Element, Array, Builder extends o2<Array>> extends x<Element, Array, Builder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.descriptors.f f111046b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(@qd.l kotlinx.serialization.j<Element> primitiveSerializer) {
        super(primitiveSerializer, null);
        Intrinsics.p(primitiveSerializer, "primitiveSerializer");
        this.f111046b = new p2(primitiveSerializer.a());
    }

    protected abstract void A(@qd.l kotlinx.serialization.encoding.e eVar, Array array, int i10);

    @Override // kotlinx.serialization.internal.x, kotlinx.serialization.j, kotlinx.serialization.b0, kotlinx.serialization.e
    @qd.l
    public final kotlinx.serialization.descriptors.f a() {
        return this.f111046b;
    }

    @Override // kotlinx.serialization.internal.x, kotlinx.serialization.internal.a, kotlinx.serialization.b0
    public final void b(@qd.l kotlinx.serialization.encoding.h encoder, Array array) {
        Intrinsics.p(encoder, "encoder");
        int iJ = j(array);
        kotlinx.serialization.descriptors.f fVar = this.f111046b;
        kotlinx.serialization.encoding.e eVarX = encoder.x(fVar, iJ);
        A(eVarX, array, iJ);
        eVarX.c(fVar);
    }

    @Override // kotlinx.serialization.internal.a, kotlinx.serialization.e
    public final Array d(@qd.l kotlinx.serialization.encoding.f decoder) {
        Intrinsics.p(decoder, "decoder");
        return (Array) k(decoder, null);
    }

    @Override // kotlinx.serialization.internal.a
    @qd.l
    protected final Iterator<Element> i(Array array) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.x
    public /* bridge */ /* synthetic */ void s(Object obj, int i10, Object obj2) {
        x((o2) obj, i10, obj2);
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.a
    @qd.l
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final Builder f() {
        return (Builder) p(w());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.a
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final int g(@qd.l Builder builder) {
        Intrinsics.p(builder, "<this>");
        return builder.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public final void h(@qd.l Builder builder, int i10) {
        Intrinsics.p(builder, "<this>");
        builder.b(i10);
    }

    protected abstract Array w();

    protected final void x(@qd.l Builder builder, int i10, Element element) {
        Intrinsics.p(builder, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    protected abstract void y(@qd.l kotlinx.serialization.encoding.d dVar, int i10, @qd.l Builder builder, boolean z10);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public final Array q(@qd.l Builder builder) {
        Intrinsics.p(builder, "<this>");
        return (Array) builder.a();
    }
}