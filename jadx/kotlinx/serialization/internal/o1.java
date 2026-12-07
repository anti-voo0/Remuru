package kotlinx.serialization.internal;

import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.encoding.d;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u0003*\u0014\b\u0003\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042 \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006B%\b\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00020\u0011*\u00028\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u0001H$¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00028\u00032\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rH\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00028\u00032\u0006\u0010\u001c\u001a\u00020\u001bH\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00028\u0002H\u0016¢\u0006\u0004\b!\u0010\"R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010$\u001a\u0004\b'\u0010&R\u0014\u0010*\u001a\u00020(8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010)\u0082\u0001\u0002+,¨\u0006-"}, d2 = {"Lkotlinx/serialization/internal/o1;", "Key", "Value", "Collection", "", "Builder", "Lkotlinx/serialization/internal/a;", "", "Lkotlinx/serialization/j;", "keySerializer", "valueSerializer", "<init>", "(Lkotlinx/serialization/j;Lkotlinx/serialization/j;)V", "", "index", "key", "value", "", "t", "(Ljava/util/Map;ILjava/lang/Object;Ljava/lang/Object;)V", "Lkotlinx/serialization/encoding/d;", "decoder", "builder", "startIndex", "size", "u", "(Lkotlinx/serialization/encoding/d;Ljava/util/Map;II)V", "", "checkIndex", "v", "(Lkotlinx/serialization/encoding/d;ILjava/util/Map;Z)V", "Lkotlinx/serialization/encoding/h;", "encoder", "b", "(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)V", "a", "Lkotlinx/serialization/j;", "r", "()Lkotlinx/serialization/j;", "s", "Lkotlinx/serialization/descriptors/f;", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "Lkotlinx/serialization/internal/r0;", "Lkotlinx/serialization/internal/e1;", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@kotlinx.serialization.i
@SourceDebugExtension({"SMAP\nCollectionSerializers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionSerializers.kt\nkotlinx/serialization/internal/MapLikeSerializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n+ 4 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,283:1\n1#2:284\n488#3,2:285\n490#3,2:289\n32#4,2:287\n*S KotlinDebug\n*F\n+ 1 CollectionSerializers.kt\nkotlinx/serialization/internal/MapLikeSerializer\n*L\n118#1:285,2\n118#1:289,2\n121#1:287,2\n*E\n"})
public abstract class o1<Key, Value, Collection, Builder extends Map<Key, Value>> extends a<Map.Entry<? extends Key, ? extends Value>, Collection, Builder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.j<Key> f111036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.j<Value> f111037b;

    public /* synthetic */ o1(kotlinx.serialization.j jVar, kotlinx.serialization.j jVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(jVar, jVar2);
    }

    @Override // kotlinx.serialization.j, kotlinx.serialization.b0, kotlinx.serialization.e
    @qd.l
    public abstract kotlinx.serialization.descriptors.f a();

    @Override // kotlinx.serialization.internal.a, kotlinx.serialization.b0
    public void b(@qd.l kotlinx.serialization.encoding.h encoder, Collection collection) {
        Intrinsics.p(encoder, "encoder");
        int iJ = j(collection);
        kotlinx.serialization.descriptors.f fVarA = a();
        kotlinx.serialization.encoding.e eVarX = encoder.x(fVarA, iJ);
        Iterator itI = i(collection);
        int i10 = 0;
        while (itI.hasNext()) {
            Map.Entry entry = (Map.Entry) itI.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i11 = i10 + 1;
            eVarX.E(a(), i10, this.f111036a, key);
            i10 += 2;
            eVarX.E(a(), i11, this.f111037b, value);
        }
        eVarX.c(fVarA);
    }

    @qd.l
    public final kotlinx.serialization.j<Key> r() {
        return this.f111036a;
    }

    @qd.l
    public final kotlinx.serialization.j<Value> s() {
        return this.f111037b;
    }

    protected abstract void t(@qd.l Builder builder, int i10, Key key, Value value);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.a
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final void l(@qd.l kotlinx.serialization.encoding.d decoder, @qd.l Builder builder, int i10, int i11) {
        Intrinsics.p(decoder, "decoder");
        Intrinsics.p(builder, "builder");
        if (i11 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        IntProgression intProgressionB1 = RangesKt.B1(RangesKt.W1(0, i11 * 2), 2);
        int iJ = intProgressionB1.j();
        int iL = intProgressionB1.l();
        int iM = intProgressionB1.m();
        if ((iM <= 0 || iJ > iL) && (iM >= 0 || iL > iJ)) {
            return;
        }
        while (true) {
            y(decoder, i10 + iJ, builder, false);
            if (iJ == iL) {
                return;
            } else {
                iJ += iM;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public final void y(@qd.l kotlinx.serialization.encoding.d decoder, int i10, @qd.l Builder builder, boolean z10) {
        int iU;
        Intrinsics.p(decoder, "decoder");
        Intrinsics.p(builder, "builder");
        Object objD = d.b.d(decoder, a(), i10, this.f111036a, null, 8, null);
        if (z10) {
            iU = decoder.u(a());
            if (iU != i10 + 1) {
                throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Value must follow key in a map, index for key: ", i10, ", returned index for value: ", iU).toString());
            }
        } else {
            iU = i10 + 1;
        }
        int i11 = iU;
        builder.put(objD, (!builder.containsKey(objD) || (this.f111037b.a().U() instanceof kotlinx.serialization.descriptors.e)) ? d.b.d(decoder, a(), i11, this.f111037b, null, 8, null) : decoder.o(a(), i11, this.f111037b, MapsKt.K(builder, objD)));
    }

    private o1(kotlinx.serialization.j<Key> jVar, kotlinx.serialization.j<Value> jVar2) {
        this.f111036a = jVar;
        this.f111037b = jVar2;
    }
}