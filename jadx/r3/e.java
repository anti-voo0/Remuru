package r3;

import androidx.compose.runtime.snapshots.k0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.descriptors.m;
import kotlinx.serialization.encoding.h;
import kotlinx.serialization.j;
import qd.l;

/* JADX INFO: compiled from: SnapshotStateMapSerializer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0003B#\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R&\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00130\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u001d\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u001a¨\u0006\u001e"}, d2 = {"Lr3/e;", "K", "V", "Lkotlinx/serialization/j;", "Landroidx/compose/runtime/snapshots/k0;", "keySerializer", "valueSerializer", "<init>", "(Lkotlinx/serialization/j;Lkotlinx/serialization/j;)V", "Lkotlinx/serialization/encoding/h;", "encoder", "value", "", "h", "(Lkotlinx/serialization/encoding/h;Landroidx/compose/runtime/snapshots/k0;)V", "Lkotlinx/serialization/encoding/f;", "decoder", "f", "(Lkotlinx/serialization/encoding/f;)Landroidx/compose/runtime/snapshots/k0;", "", "a", "Lkotlinx/serialization/j;", "base", "Lkotlinx/serialization/descriptors/f;", "b", "Lkotlinx/serialization/descriptors/f;", "()Lkotlinx/serialization/descriptors/f;", "g", "()V", "descriptor", "savedstate-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotStateMapSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateMapSerializer.kt\nandroidx/savedstate/compose/serialization/serializers/SnapshotStateMapSerializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
public final class e<K, V> implements j<k0<K, V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final j<Map<K, V>> f118259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final kotlinx.serialization.descriptors.f f118260b;

    public e(@l j<K> keySerializer, @l j<V> valueSerializer) {
        Intrinsics.p(keySerializer, "keySerializer");
        Intrinsics.p(valueSerializer, "valueSerializer");
        j<Map<K, V>> jVarL = cc.a.l(keySerializer, valueSerializer);
        this.f118259a = jVarL;
        this.f118260b = m.d("androidx.compose.runtime.SnapshotStateMap", jVarL.a());
    }

    public static /* synthetic */ void g() {
    }

    @Override // kotlinx.serialization.j, kotlinx.serialization.b0, kotlinx.serialization.e
    @l
    public kotlinx.serialization.descriptors.f a() {
        return this.f118260b;
    }

    @Override // kotlinx.serialization.e
    @l
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public k0<K, V> d(@l kotlinx.serialization.encoding.f decoder) {
        Intrinsics.p(decoder, "decoder");
        Map<? extends K, ? extends V> map = (Map) decoder.E(this.f118259a);
        k0<K, V> k0Var = new k0<>();
        k0Var.putAll(map);
        return k0Var;
    }

    @Override // kotlinx.serialization.b0
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void b(@l h encoder, @l k0<K, V> value) {
        Intrinsics.p(encoder, "encoder");
        Intrinsics.p(value, "value");
        encoder.d(this.f118259a, value);
    }
}