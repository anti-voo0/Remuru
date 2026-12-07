package androidx.savedstate.serialization.serializers;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BuiltInSerializer.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/savedstate/serialization/serializers/s;", "Lkotlinx/serialization/j;", "Landroid/util/SparseArray;", "Landroid/os/Parcelable;", "<init>", "()V", "Lkotlinx/serialization/encoding/h;", "encoder", "value", "", "g", "(Lkotlinx/serialization/encoding/h;Landroid/util/SparseArray;)V", "Lkotlinx/serialization/encoding/f;", "decoder", "f", "(Lkotlinx/serialization/encoding/f;)Landroid/util/SparseArray;", "Lkotlinx/serialization/descriptors/f;", "b", "Lkotlinx/serialization/descriptors/f;", "a", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBuiltInSerializer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltInSerializer.android.kt\nandroidx/savedstate/serialization/serializers/SparseParcelableArraySerializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 4 SavedStateReader.android.kt\nandroidx/savedstate/SavedStateReader\n*L\n1#1,421:1\n1#2:422\n106#3:423\n90#3:424\n732#4:425\n*S KotlinDebug\n*F\n+ 1 BuiltInSerializer.android.kt\nandroidx/savedstate/serialization/serializers/SparseParcelableArraySerializer\n*L\n368#1:423\n375#1:424\n375#1:425\n*E\n"})
public final class s implements kotlinx.serialization.j<SparseArray<Parcelable>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final s f63149a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f f63150b = kotlinx.serialization.descriptors.m.f("android.util.SparseArray<android.os.Parcelable>", new kotlinx.serialization.descriptors.f[0], null, 4, null);

    private s() {
    }

    @Override // kotlinx.serialization.j, kotlinx.serialization.b0, kotlinx.serialization.e
    @qd.l
    public kotlinx.serialization.descriptors.f a() {
        return f63150b;
    }

    @Override // kotlinx.serialization.e
    @qd.l
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public SparseArray<Parcelable> d(@qd.l kotlinx.serialization.encoding.f decoder) {
        Intrinsics.p(decoder, "decoder");
        if (!(decoder instanceof androidx.savedstate.serialization.j)) {
            f63149a.getClass();
            throw new IllegalArgumentException(a.a(f63150b.h(), decoder).toString());
        }
        androidx.savedstate.serialization.j jVar = (androidx.savedstate.serialization.j) decoder;
        Bundle source = jVar.X();
        Intrinsics.p(source, "source");
        return androidx.savedstate.f.r0(source, jVar.W(), Reflection.d(Parcelable.class));
    }

    @Override // kotlinx.serialization.b0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(@qd.l kotlinx.serialization.encoding.h encoder, @qd.l SparseArray<Parcelable> value) {
        Intrinsics.p(encoder, "encoder");
        Intrinsics.p(value, "value");
        if (!(encoder instanceof androidx.savedstate.serialization.m)) {
            f63149a.getClass();
            throw new IllegalArgumentException(a.b(f63150b.h(), encoder).toString());
        }
        androidx.savedstate.serialization.m mVar = (androidx.savedstate.serialization.m) encoder;
        Bundle source = mVar.U();
        Intrinsics.p(source, "source");
        androidx.savedstate.n.I(source, mVar.T(), value);
    }
}