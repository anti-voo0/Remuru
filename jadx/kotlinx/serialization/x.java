package kotlinx.serialization;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: SerialFormat.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u0006\u001a$\u0010\u0004\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a$\u0010\u0007\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0003H\u0086\b¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\f\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a$\u0010\u0013\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\t2\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a$\u0010\u0015\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0003H\u0086\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a$\u0010\u0018\u001a\u00020\u0017\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\t2\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a$\u0010\u001b\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0017H\u0086\b¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"T", "Lkotlinx/serialization/p0;", "value", "", "h", "(Lkotlinx/serialization/p0;Ljava/lang/Object;)Ljava/lang/String;", "string", "d", "(Lkotlinx/serialization/p0;Ljava/lang/String;)Ljava/lang/Object;", "Lkotlinx/serialization/a;", "Lkotlinx/serialization/b0;", "serializer", "g", "(Lkotlinx/serialization/a;Lkotlinx/serialization/b0;Ljava/lang/Object;)Ljava/lang/String;", "Lkotlinx/serialization/e;", "deserializer", "hex", "c", "(Lkotlinx/serialization/a;Lkotlinx/serialization/e;Ljava/lang/String;)Ljava/lang/Object;", "f", "(Lkotlinx/serialization/a;Ljava/lang/Object;)Ljava/lang/String;", "b", "(Lkotlinx/serialization/a;Ljava/lang/String;)Ljava/lang/Object;", "", "e", "(Lkotlinx/serialization/a;Ljava/lang/Object;)[B", "bytes", "a", "(Lkotlinx/serialization/a;[B)Ljava/lang/Object;", "kotlinx-serialization-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class x {
    public static final <T> T a(a aVar, byte[] bytes) {
        Intrinsics.p(aVar, "<this>");
        Intrinsics.p(bytes, "bytes");
        aVar.a();
        Intrinsics.P();
        throw null;
    }

    public static final <T> T b(a aVar, String hex) {
        Intrinsics.p(aVar, "<this>");
        Intrinsics.p(hex, "hex");
        aVar.a();
        Intrinsics.P();
        throw null;
    }

    public static final <T> T c(@qd.l a aVar, @qd.l e<? extends T> deserializer, @qd.l String hex) {
        Intrinsics.p(aVar, "<this>");
        Intrinsics.p(deserializer, "deserializer");
        Intrinsics.p(hex, "hex");
        return (T) aVar.e(deserializer, z0.f111111a.b(hex));
    }

    public static final <T> T d(p0 p0Var, String string) {
        Intrinsics.p(p0Var, "<this>");
        Intrinsics.p(string, "string");
        p0Var.a();
        Intrinsics.P();
        throw null;
    }

    public static final <T> byte[] e(a aVar, T t10) {
        Intrinsics.p(aVar, "<this>");
        aVar.a();
        Intrinsics.P();
        throw null;
    }

    public static final <T> String f(a aVar, T t10) {
        Intrinsics.p(aVar, "<this>");
        aVar.a();
        Intrinsics.P();
        throw null;
    }

    @qd.l
    public static final <T> String g(@qd.l a aVar, @qd.l b0<? super T> serializer, T t10) {
        Intrinsics.p(aVar, "<this>");
        Intrinsics.p(serializer, "serializer");
        return z0.f111111a.c(aVar.b(serializer, t10), true);
    }

    public static final <T> String h(p0 p0Var, T t10) {
        Intrinsics.p(p0Var, "<this>");
        p0Var.a();
        Intrinsics.P();
        throw null;
    }
}