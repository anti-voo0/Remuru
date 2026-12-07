package androidx.savedstate.serialization;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SavedStateDecoder.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Landroidx/savedstate/serialization/c;", "Lkotlinx/serialization/encoding/a;", "<init>", "()V", "Lkotlinx/serialization/descriptors/f;", "descriptor", "", "u", "(Lkotlinx/serialization/descriptors/f;)I", "Lkotlinx/serialization/modules/f;", "e", "Lkotlinx/serialization/modules/f;", "a", "()Lkotlinx/serialization/modules/f;", "serializersModule", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class c extends kotlinx.serialization.encoding.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final c f63067d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.modules.f f63068e = kotlinx.serialization.modules.k.a();

    private c() {
    }

    @Override // kotlinx.serialization.encoding.f, kotlinx.serialization.encoding.d
    @qd.l
    public kotlinx.serialization.modules.f a() {
        return f63068e;
    }

    @Override // kotlinx.serialization.encoding.d
    public int u(@qd.l kotlinx.serialization.descriptors.f descriptor) {
        Intrinsics.p(descriptor, "descriptor");
        return -1;
    }
}