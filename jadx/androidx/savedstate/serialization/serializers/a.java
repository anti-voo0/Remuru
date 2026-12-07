package androidx.savedstate.serialization.serializers;

import kotlin.Metadata;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: BuiltInSerializer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\b\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "serialName", "Lkotlinx/serialization/encoding/h;", "encoder", "b", "(Ljava/lang/String;Lkotlinx/serialization/encoding/h;)Ljava/lang/String;", "Lkotlinx/serialization/encoding/f;", "decoder", "a", "(Ljava/lang/String;Lkotlinx/serialization/encoding/f;)Ljava/lang/String;", "savedstate_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a {
    @qd.l
    public static final String a(@qd.l String serialName, @qd.l kotlinx.serialization.encoding.f decoder) {
        Intrinsics.p(serialName, "serialName");
        Intrinsics.p(decoder, "decoder");
        return "Cannot deserialize " + serialName + " with '" + ((ClassReference) Reflection.d(decoder.getClass())).V() + "'. This serializer can only be used with SavedStateDecoder. Use 'decodeFromSavedState' instead.";
    }

    @qd.l
    public static final String b(@qd.l String serialName, @qd.l kotlinx.serialization.encoding.h encoder) {
        Intrinsics.p(serialName, "serialName");
        Intrinsics.p(encoder, "encoder");
        return "Cannot serialize " + serialName + " with '" + ((ClassReference) Reflection.d(encoder.getClass())).V() + "'. This serializer can only be used with SavedStateEncoder. Use 'encodeToSavedState' instead.";
    }
}