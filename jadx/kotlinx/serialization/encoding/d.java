package kotlinx.serialization.encoding;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Decoding.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 32\u00020\u0001:\u00013J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH&¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH&¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH&¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH&¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH&¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH&¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020%2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH&¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020(2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH&¢\u0006\u0004\b)\u0010*JE\u0010/\u001a\u00028\u0000\"\n\b\u0000\u0010+*\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\n2\f\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000,2\n\b\u0002\u0010.\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b/\u00100JG\u00101\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010+*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\n2\u000e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000,2\n\b\u0002\u0010.\u001a\u0004\u0018\u00018\u0000H'¢\u0006\u0004\b1\u00100R\u0014\u00105\u001a\u0002028&X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Lkotlinx/serialization/encoding/d;", "", "Lkotlinx/serialization/descriptors/f;", "descriptor", "", "c", "(Lkotlinx/serialization/descriptors/f;)V", "", "j", "()Z", "", "u", "(Lkotlinx/serialization/descriptors/f;)I", "t", "index", "A", "(Lkotlinx/serialization/descriptors/f;I)Z", "", "z", "(Lkotlinx/serialization/descriptors/f;I)B", "", "q", "(Lkotlinx/serialization/descriptors/f;I)C", "", "C", "(Lkotlinx/serialization/descriptors/f;I)S", "e", "(Lkotlinx/serialization/descriptors/f;I)I", "", "d", "(Lkotlinx/serialization/descriptors/f;I)J", "", "x", "(Lkotlinx/serialization/descriptors/f;I)F", "", "D", "(Lkotlinx/serialization/descriptors/f;I)D", "", "h", "(Lkotlinx/serialization/descriptors/f;I)Ljava/lang/String;", "Lkotlinx/serialization/encoding/f;", "k", "(Lkotlinx/serialization/descriptors/f;I)Lkotlinx/serialization/encoding/f;", "T", "Lkotlinx/serialization/e;", "deserializer", "previousValue", "o", "(Lkotlinx/serialization/descriptors/f;ILkotlinx/serialization/e;Ljava/lang/Object;)Ljava/lang/Object;", "i", "Lkotlinx/serialization/modules/f;", "a", "()Lkotlinx/serialization/modules/f;", "serializersModule", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final a f110916a = a.f110919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f110917b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f110918c = -3;

    /* JADX INFO: compiled from: Decoding.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"Lkotlinx/serialization/encoding/d$a;", "", "<init>", "()V", "", "b", "I", "DECODE_DONE", "c", "UNKNOWN_NAME", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f110919a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f110920b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f110921c = -3;

        private a() {
        }
    }

    /* JADX INFO: compiled from: Decoding.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class b {
        public static int a(@l d dVar, @l kotlinx.serialization.descriptors.f descriptor) {
            Intrinsics.p(descriptor, "descriptor");
            return -1;
        }

        public static /* synthetic */ Object b(d dVar, kotlinx.serialization.descriptors.f fVar, int i10, kotlinx.serialization.e eVar, Object obj, int i11, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeNullableSerializableElement");
            }
            if ((i11 & 8) != 0) {
                obj = null;
            }
            return dVar.i(fVar, i10, eVar, obj);
        }

        @kotlinx.serialization.g
        public static boolean c(@l d dVar) {
            return false;
        }

        public static /* synthetic */ Object d(d dVar, kotlinx.serialization.descriptors.f fVar, int i10, kotlinx.serialization.e eVar, Object obj, int i11, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeSerializableElement");
            }
            if ((i11 & 8) != 0) {
                obj = null;
            }
            return dVar.o(fVar, i10, eVar, obj);
        }
    }

    boolean A(@l kotlinx.serialization.descriptors.f fVar, int i10);

    short C(@l kotlinx.serialization.descriptors.f fVar, int i10);

    double D(@l kotlinx.serialization.descriptors.f fVar, int i10);

    @l
    kotlinx.serialization.modules.f a();

    void c(@l kotlinx.serialization.descriptors.f fVar);

    long d(@l kotlinx.serialization.descriptors.f fVar, int i10);

    int e(@l kotlinx.serialization.descriptors.f fVar, int i10);

    @l
    String h(@l kotlinx.serialization.descriptors.f fVar, int i10);

    @m
    @kotlinx.serialization.g
    <T> T i(@l kotlinx.serialization.descriptors.f fVar, int i10, @l kotlinx.serialization.e<? extends T> eVar, @m T t10);

    @kotlinx.serialization.g
    boolean j();

    @l
    f k(@l kotlinx.serialization.descriptors.f fVar, int i10);

    <T> T o(@l kotlinx.serialization.descriptors.f fVar, int i10, @l kotlinx.serialization.e<? extends T> eVar, @m T t10);

    char q(@l kotlinx.serialization.descriptors.f fVar, int i10);

    int t(@l kotlinx.serialization.descriptors.f fVar);

    int u(@l kotlinx.serialization.descriptors.f fVar);

    float x(@l kotlinx.serialization.descriptors.f fVar, int i10);

    byte z(@l kotlinx.serialization.descriptors.f fVar, int i10);
}