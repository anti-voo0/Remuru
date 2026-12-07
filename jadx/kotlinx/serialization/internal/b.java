package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.encoding.d;

/* JADX INFO: compiled from: AbstractPolymorphicSerializer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\t\b\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0000H\u0017¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lkotlinx/serialization/internal/b;", "", "T", "Lkotlinx/serialization/j;", "<init>", "()V", "Lkotlinx/serialization/encoding/d;", "compositeDecoder", "g", "(Lkotlinx/serialization/encoding/d;)Ljava/lang/Object;", "Lkotlinx/serialization/encoding/h;", "encoder", "value", "", "b", "(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)V", "Lkotlinx/serialization/encoding/f;", "decoder", "d", "(Lkotlinx/serialization/encoding/f;)Ljava/lang/Object;", "", "klassName", "Lkotlinx/serialization/e;", "h", "(Lkotlinx/serialization/encoding/d;Ljava/lang/String;)Lkotlinx/serialization/e;", "Lkotlinx/serialization/b0;", "i", "(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)Lkotlinx/serialization/b0;", "Lkotlin/reflect/KClass;", "j", "()Lkotlin/reflect/KClass;", "baseClass", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@kotlinx.serialization.i
@SourceDebugExtension({"SMAP\nAbstractPolymorphicSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractPolymorphicSerializer.kt\nkotlinx/serialization/internal/AbstractPolymorphicSerializer\n+ 2 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n+ 3 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 4 Decoding.kt\nkotlinx/serialization/encoding/DecodingKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n475#2,2:116\n477#2,2:119\n82#3:118\n570#4,2:121\n572#4,2:124\n1#5:123\n*S KotlinDebug\n*F\n+ 1 AbstractPolymorphicSerializer.kt\nkotlinx/serialization/internal/AbstractPolymorphicSerializer\n*L\n33#1:116,2\n33#1:119,2\n35#1:118\n39#1:121,2\n39#1:124,2\n*E\n"})
public abstract class b<T> implements kotlinx.serialization.j<T> {
    /* JADX INFO: Access modifiers changed from: private */
    public final T g(kotlinx.serialization.encoding.d dVar) {
        return (T) d.b.d(dVar, a(), 1, kotlinx.serialization.q.a(this, dVar, dVar.h(a(), 0)), null, 8, null);
    }

    @Override // kotlinx.serialization.b0
    public final void b(@qd.l kotlinx.serialization.encoding.h encoder, @qd.l T value) {
        Intrinsics.p(encoder, "encoder");
        Intrinsics.p(value, "value");
        kotlinx.serialization.b0 b0VarB = kotlinx.serialization.q.b(this, encoder, value);
        kotlinx.serialization.descriptors.f fVarA = a();
        kotlinx.serialization.encoding.e eVarB = encoder.b(fVarA);
        eVarB.o(a(), 0, b0VarB.a().h());
        eVarB.E(a(), 1, b0VarB, value);
        eVarB.c(fVarA);
    }

    @Override // kotlinx.serialization.e
    @qd.l
    public final T d(@qd.l kotlinx.serialization.encoding.f decoder) {
        Intrinsics.p(decoder, "decoder");
        kotlinx.serialization.descriptors.f fVarA = a();
        kotlinx.serialization.encoding.d dVarB = decoder.b(fVarA);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        T t10 = null;
        while (true) {
            int iU = dVarB.u(a());
            if (iU == -1) {
                if (t10 != null) {
                    dVarB.c(fVarA);
                    return t10;
                }
                throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) objectRef.f108336a)).toString());
            }
            if (iU == 0) {
                objectRef.f108336a = dVarB.h(a(), iU);
            } else {
                if (iU != 1) {
                    StringBuilder sb2 = new StringBuilder("Invalid index in polymorphic deserialization of ");
                    String str = (String) objectRef.f108336a;
                    if (str == null) {
                        str = "unknown class";
                    }
                    sb2.append(str);
                    sb2.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                    sb2.append(iU);
                    throw new SerializationException(sb2.toString());
                }
                Object obj = objectRef.f108336a;
                if (obj == null) {
                    throw new IllegalArgumentException("Cannot read polymorphic value before its type token");
                }
                objectRef.f108336a = obj;
                t10 = (T) d.b.d(dVarB, a(), iU, kotlinx.serialization.q.a(this, dVarB, (String) obj), null, 8, null);
            }
        }
    }

    @qd.m
    @kotlinx.serialization.i
    public kotlinx.serialization.e<T> h(@qd.l kotlinx.serialization.encoding.d decoder, @qd.m String str) {
        Intrinsics.p(decoder, "decoder");
        return decoder.a().g(j(), str);
    }

    @qd.m
    @kotlinx.serialization.i
    public kotlinx.serialization.b0<T> i(@qd.l kotlinx.serialization.encoding.h encoder, @qd.l T value) {
        Intrinsics.p(encoder, "encoder");
        Intrinsics.p(value, "value");
        return encoder.a().h(j(), value);
    }

    @qd.l
    public abstract KClass<T> j();
}