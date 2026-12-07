package kotlinx.serialization;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: PolymorphicSerializer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a9\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"", "T", "Lkotlinx/serialization/internal/b;", "Lkotlinx/serialization/encoding/d;", "decoder", "", "klassName", "Lkotlinx/serialization/e;", "a", "(Lkotlinx/serialization/internal/b;Lkotlinx/serialization/encoding/d;Ljava/lang/String;)Lkotlinx/serialization/e;", "Lkotlinx/serialization/encoding/h;", "encoder", "value", "Lkotlinx/serialization/b0;", "b", "(Lkotlinx/serialization/internal/b;Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)Lkotlinx/serialization/b0;", "kotlinx-serialization-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class q {
    @i
    @qd.l
    public static final <T> e<T> a(@qd.l kotlinx.serialization.internal.b<T> bVar, @qd.l kotlinx.serialization.encoding.d decoder, @qd.m String str) {
        Intrinsics.p(bVar, "<this>");
        Intrinsics.p(decoder, "decoder");
        e<T> eVarH = bVar.h(decoder, str);
        if (eVarH != null) {
            return eVarH;
        }
        kotlinx.serialization.internal.c.a(str, bVar.j());
        throw null;
    }

    @i
    @qd.l
    public static final <T> b0<T> b(@qd.l kotlinx.serialization.internal.b<T> bVar, @qd.l kotlinx.serialization.encoding.h encoder, @qd.l T value) {
        Intrinsics.p(bVar, "<this>");
        Intrinsics.p(encoder, "encoder");
        Intrinsics.p(value, "value");
        b0<T> b0VarI = bVar.i(encoder, value);
        if (b0VarI != null) {
            return b0VarI;
        }
        kotlinx.serialization.internal.c.b(Reflection.d(value.getClass()), bVar.j());
        throw null;
    }
}