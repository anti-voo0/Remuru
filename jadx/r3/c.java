package r3;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.descriptors.m;
import kotlinx.serialization.encoding.h;
import kotlinx.serialization.j;
import qd.l;

/* JADX INFO: compiled from: SnapshotStateListSerializer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R \u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R \u0010\u001c\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0011\u0010\u0019¨\u0006\u001d"}, d2 = {"Lr3/c;", "T", "Lkotlinx/serialization/j;", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "elementSerializer", "<init>", "(Lkotlinx/serialization/j;)V", "Lkotlinx/serialization/encoding/h;", "encoder", "value", "", "h", "(Lkotlinx/serialization/encoding/h;Landroidx/compose/runtime/snapshots/SnapshotStateList;)V", "Lkotlinx/serialization/encoding/f;", "decoder", "f", "(Lkotlinx/serialization/encoding/f;)Landroidx/compose/runtime/snapshots/SnapshotStateList;", "a", "Lkotlinx/serialization/j;", "", "b", "base", "Lkotlinx/serialization/descriptors/f;", "c", "Lkotlinx/serialization/descriptors/f;", "()Lkotlinx/serialization/descriptors/f;", "g", "()V", "descriptor", "savedstate-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotStateListSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateListSerializer.kt\nandroidx/savedstate/compose/serialization/serializers/SnapshotStateListSerializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
public final class c<T> implements j<SnapshotStateList<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final j<T> f118256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final j<List<T>> f118257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final kotlinx.serialization.descriptors.f f118258c;

    public c(@l j<T> elementSerializer) {
        Intrinsics.p(elementSerializer, "elementSerializer");
        this.f118256a = elementSerializer;
        j<List<T>> jVarI = cc.a.i(elementSerializer);
        this.f118257b = jVarI;
        this.f118258c = m.d("androidx.compose.runtime.SnapshotStateList", jVarI.a());
    }

    public static /* synthetic */ void g() {
    }

    @Override // kotlinx.serialization.j, kotlinx.serialization.b0, kotlinx.serialization.e
    @l
    public kotlinx.serialization.descriptors.f a() {
        return this.f118258c;
    }

    @Override // kotlinx.serialization.e
    @l
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public SnapshotStateList<T> d(@l kotlinx.serialization.encoding.f decoder) {
        Intrinsics.p(decoder, "decoder");
        List list = (List) decoder.E(this.f118257b);
        SnapshotStateList<T> snapshotStateList = new SnapshotStateList<>();
        snapshotStateList.addAll(CollectionsKt.a6(list));
        return snapshotStateList;
    }

    @Override // kotlinx.serialization.b0
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void b(@l h encoder, @l SnapshotStateList<T> value) {
        Intrinsics.p(encoder, "encoder");
        Intrinsics.p(value, "value");
        encoder.d(this.f118257b, value);
    }
}