package kotlinx.serialization.encoding;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.b0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Encoding.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u001cH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0013H&¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\"H&¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020*2\u0006\u0010'\u001a\u00020\"H&¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020*2\u0006\u0010'\u001a\u00020\"2\u0006\u0010-\u001a\u00020\u0013H\u0016¢\u0006\u0004\b.\u0010/J1\u00103\u001a\u00020\u0002\"\n\b\u0000\u00100*\u0004\u0018\u00010\u00012\f\u00102\u001a\b\u0012\u0004\u0012\u00028\u0000012\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b3\u00104J1\u00105\u001a\u00020\u0002\"\b\b\u0000\u00100*\u00020\u00012\f\u00102\u001a\b\u0012\u0004\u0012\u00028\u0000012\b\u0010\u0007\u001a\u0004\u0018\u00018\u0000H\u0017¢\u0006\u0004\b5\u00104R\u0014\u00109\u001a\u0002068&X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006:"}, d2 = {"Lkotlinx/serialization/encoding/h;", "", "", "D", "()V", "A", "", "value", "k", "(Z)V", "", "e", "(B)V", "", "j", "(S)V", "", "C", "(C)V", "", "q", "(I)V", "", "z", "(J)V", "", "l", "(F)V", "", "v", "(D)V", "", "t", "(Ljava/lang/String;)V", "Lkotlinx/serialization/descriptors/f;", "enumDescriptor", "index", "f", "(Lkotlinx/serialization/descriptors/f;I)V", "descriptor", "g", "(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/h;", "Lkotlinx/serialization/encoding/e;", "b", "(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/e;", "collectionSize", "x", "(Lkotlinx/serialization/descriptors/f;I)Lkotlinx/serialization/encoding/e;", "T", "Lkotlinx/serialization/b0;", "serializer", "d", "(Lkotlinx/serialization/b0;Ljava/lang/Object;)V", "y", "Lkotlinx/serialization/modules/f;", "a", "()Lkotlinx/serialization/modules/f;", "serializersModule", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface h {

    /* JADX INFO: compiled from: Encoding.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        @l
        public static e a(@l h hVar, @l kotlinx.serialization.descriptors.f descriptor, int i10) {
            Intrinsics.p(descriptor, "descriptor");
            return hVar.b(descriptor);
        }

        @kotlinx.serialization.g
        public static void b(@l h hVar) {
        }

        @kotlinx.serialization.g
        public static <T> void c(@l h hVar, @l b0<? super T> serializer, @m T t10) {
            Intrinsics.p(serializer, "serializer");
            if (serializer.a().b()) {
                hVar.d(serializer, t10);
            } else if (t10 == null) {
                hVar.A();
            } else {
                hVar.D();
                hVar.d(serializer, t10);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static <T> void d(@l h hVar, @l b0<? super T> serializer, T t10) {
            Intrinsics.p(serializer, "serializer");
            serializer.b(hVar, t10);
        }
    }

    @kotlinx.serialization.g
    void A();

    void C(char c10);

    @kotlinx.serialization.g
    void D();

    @l
    kotlinx.serialization.modules.f a();

    @l
    e b(@l kotlinx.serialization.descriptors.f fVar);

    <T> void d(@l b0<? super T> b0Var, T t10);

    void e(byte b10);

    void f(@l kotlinx.serialization.descriptors.f fVar, int i10);

    @l
    h g(@l kotlinx.serialization.descriptors.f fVar);

    void j(short s10);

    void k(boolean z10);

    void l(float f10);

    void q(int i10);

    void t(@l String str);

    void v(double d10);

    @l
    e x(@l kotlinx.serialization.descriptors.f fVar, int i10);

    @kotlinx.serialization.g
    <T> void y(@l b0<? super T> b0Var, @m T t10);

    void z(long j10);
}