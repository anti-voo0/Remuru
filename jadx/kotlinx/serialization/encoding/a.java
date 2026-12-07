package kotlinx.serialization.encoding;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.encoding.d;
import kotlinx.serialization.encoding.f;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: AbstractDecoder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u001b\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00152\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00012\u0006\u0010+\u001a\u00020'H\u0016¢\u0006\u0004\b,\u0010-J5\u00102\u001a\u00028\u0000\"\n\b\u0000\u0010.*\u0004\u0018\u00010\u00052\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/2\n\b\u0002\u00101\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00022\u0006\u0010+\u001a\u00020'H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u0002062\u0006\u0010+\u001a\u00020'H\u0016¢\u0006\u0004\b7\u00108J\u001d\u0010:\u001a\u00020\b2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\b:\u0010;J\u001d\u0010<\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\b<\u0010=J\u001d\u0010>\u001a\u00020\u00122\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\b>\u0010?J\u001d\u0010@\u001a\u00020\u00152\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\b@\u0010AJ\u001d\u0010B\u001a\u00020\u00182\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bB\u0010CJ\u001d\u0010D\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bD\u0010EJ\u001d\u0010F\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bF\u0010GJ\u001d\u0010H\u001a\u00020!2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bH\u0010IJ\u001d\u0010J\u001a\u00020$2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bJ\u0010KJ\u001f\u0010L\u001a\u00020\u00012\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015H\u0016¢\u0006\u0004\bL\u0010MJ=\u0010N\u001a\u00028\u0000\"\u0004\b\u0000\u0010.2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u00152\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/2\b\u00101\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\bN\u0010OJC\u0010P\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010.*\u00020\u00052\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u00152\u000e\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000/2\b\u00101\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\bP\u0010O¨\u0006Q"}, d2 = {"Lkotlinx/serialization/encoding/a;", "Lkotlinx/serialization/encoding/f;", "Lkotlinx/serialization/encoding/d;", "<init>", "()V", "", "J", "()Ljava/lang/Object;", "", "B", "()Z", "", "f", "()Ljava/lang/Void;", "y", "", "F", "()B", "", "l", "()S", "", "s", "()I", "", "g", "()J", "", "w", "()F", "", "m", "()D", "", "n", "()C", "", "p", "()Ljava/lang/String;", "Lkotlinx/serialization/descriptors/f;", "enumDescriptor", "r", "(Lkotlinx/serialization/descriptors/f;)I", "descriptor", "v", "(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/f;", "T", "Lkotlinx/serialization/e;", "deserializer", "previousValue", "H", "(Lkotlinx/serialization/e;Ljava/lang/Object;)Ljava/lang/Object;", "b", "(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/d;", "", "c", "(Lkotlinx/serialization/descriptors/f;)V", "index", "A", "(Lkotlinx/serialization/descriptors/f;I)Z", "z", "(Lkotlinx/serialization/descriptors/f;I)B", "C", "(Lkotlinx/serialization/descriptors/f;I)S", "e", "(Lkotlinx/serialization/descriptors/f;I)I", "d", "(Lkotlinx/serialization/descriptors/f;I)J", "x", "(Lkotlinx/serialization/descriptors/f;I)F", "D", "(Lkotlinx/serialization/descriptors/f;I)D", "q", "(Lkotlinx/serialization/descriptors/f;I)C", "h", "(Lkotlinx/serialization/descriptors/f;I)Ljava/lang/String;", "k", "(Lkotlinx/serialization/descriptors/f;I)Lkotlinx/serialization/encoding/f;", "o", "(Lkotlinx/serialization/descriptors/f;ILkotlinx/serialization/e;Ljava/lang/Object;)Ljava/lang/Object;", "i", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAbstractDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractDecoder.kt\nkotlinx/serialization/encoding/AbstractDecoder\n+ 2 Decoding.kt\nkotlinx/serialization/encoding/DecodingKt\n*L\n1#1,81:1\n270#2,2:82\n*S KotlinDebug\n*F\n+ 1 AbstractDecoder.kt\nkotlinx/serialization/encoding/AbstractDecoder\n*L\n77#1:82,2\n*E\n"})
@kotlinx.serialization.g
public abstract class a implements f, d {
    public static /* synthetic */ Object I(a aVar, kotlinx.serialization.e eVar, Object obj, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeSerializableValue");
        }
        if ((i10 & 2) != 0) {
            obj = null;
        }
        return aVar.H(eVar, obj);
    }

    @Override // kotlinx.serialization.encoding.d
    public final boolean A(@l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return y();
    }

    @Override // kotlinx.serialization.encoding.f
    public boolean B() {
        return true;
    }

    @Override // kotlinx.serialization.encoding.d
    public final short C(@l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return l();
    }

    @Override // kotlinx.serialization.encoding.d
    public final double D(@l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return m();
    }

    @Override // kotlinx.serialization.encoding.f
    public <T> T E(@l kotlinx.serialization.e<? extends T> eVar) {
        return (T) f.a.b(this, eVar);
    }

    @Override // kotlinx.serialization.encoding.f
    public byte F() {
        Object objJ = J();
        Intrinsics.n(objJ, "null cannot be cast to non-null type kotlin.Byte");
        return ((Byte) objJ).byteValue();
    }

    @Override // kotlinx.serialization.encoding.f
    @m
    @kotlinx.serialization.g
    public <T> T G(@l kotlinx.serialization.e<? extends T> eVar) {
        return (T) f.a.a(this, eVar);
    }

    public <T> T H(@l kotlinx.serialization.e<? extends T> deserializer, @m T t10) {
        Intrinsics.p(deserializer, "deserializer");
        return (T) E(deserializer);
    }

    @l
    public Object J() {
        throw new SerializationException(Reflection.d(getClass()) + " can't retrieve untyped values");
    }

    @Override // kotlinx.serialization.encoding.f
    @l
    public d b(@l kotlinx.serialization.descriptors.f descriptor) {
        Intrinsics.p(descriptor, "descriptor");
        return this;
    }

    @Override // kotlinx.serialization.encoding.d
    public void c(@l kotlinx.serialization.descriptors.f descriptor) {
        Intrinsics.p(descriptor, "descriptor");
    }

    @Override // kotlinx.serialization.encoding.d
    public final long d(@l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return g();
    }

    @Override // kotlinx.serialization.encoding.d
    public final int e(@l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return s();
    }

    @Override // kotlinx.serialization.encoding.f
    @m
    public Void f() {
        return null;
    }

    @Override // kotlinx.serialization.encoding.f
    public long g() {
        Object objJ = J();
        Intrinsics.n(objJ, "null cannot be cast to non-null type kotlin.Long");
        return ((Long) objJ).longValue();
    }

    @Override // kotlinx.serialization.encoding.d
    @l
    public final String h(@l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return p();
    }

    @Override // kotlinx.serialization.encoding.d
    @m
    public final <T> T i(@l kotlinx.serialization.descriptors.f descriptor, int i10, @l kotlinx.serialization.e<? extends T> deserializer, @m T t10) {
        Intrinsics.p(descriptor, "descriptor");
        Intrinsics.p(deserializer, "deserializer");
        if (deserializer.a().b() || B()) {
            return (T) H(deserializer, t10);
        }
        return null;
    }

    @Override // kotlinx.serialization.encoding.d
    @kotlinx.serialization.g
    public boolean j() {
        return false;
    }

    @Override // kotlinx.serialization.encoding.d
    @l
    public f k(@l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return v(descriptor.d(i10));
    }

    @Override // kotlinx.serialization.encoding.f
    public short l() {
        Object objJ = J();
        Intrinsics.n(objJ, "null cannot be cast to non-null type kotlin.Short");
        return ((Short) objJ).shortValue();
    }

    @Override // kotlinx.serialization.encoding.f
    public double m() {
        Object objJ = J();
        Intrinsics.n(objJ, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) objJ).doubleValue();
    }

    @Override // kotlinx.serialization.encoding.f
    public char n() {
        Object objJ = J();
        Intrinsics.n(objJ, "null cannot be cast to non-null type kotlin.Char");
        return ((Character) objJ).charValue();
    }

    @Override // kotlinx.serialization.encoding.d
    public <T> T o(@l kotlinx.serialization.descriptors.f descriptor, int i10, @l kotlinx.serialization.e<? extends T> deserializer, @m T t10) {
        Intrinsics.p(descriptor, "descriptor");
        Intrinsics.p(deserializer, "deserializer");
        return (T) H(deserializer, t10);
    }

    @Override // kotlinx.serialization.encoding.f
    @l
    public String p() {
        Object objJ = J();
        Intrinsics.n(objJ, "null cannot be cast to non-null type kotlin.String");
        return (String) objJ;
    }

    @Override // kotlinx.serialization.encoding.d
    public final char q(@l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return n();
    }

    @Override // kotlinx.serialization.encoding.f
    public int r(@l kotlinx.serialization.descriptors.f enumDescriptor) {
        Intrinsics.p(enumDescriptor, "enumDescriptor");
        Object objJ = J();
        Intrinsics.n(objJ, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objJ).intValue();
    }

    @Override // kotlinx.serialization.encoding.f
    public int s() {
        Object objJ = J();
        Intrinsics.n(objJ, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objJ).intValue();
    }

    @Override // kotlinx.serialization.encoding.d
    public int t(@l kotlinx.serialization.descriptors.f fVar) {
        d.b.a(this, fVar);
        return -1;
    }

    @Override // kotlinx.serialization.encoding.f
    @l
    public f v(@l kotlinx.serialization.descriptors.f descriptor) {
        Intrinsics.p(descriptor, "descriptor");
        return this;
    }

    @Override // kotlinx.serialization.encoding.f
    public float w() {
        Object objJ = J();
        Intrinsics.n(objJ, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) objJ).floatValue();
    }

    @Override // kotlinx.serialization.encoding.d
    public final float x(@l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return w();
    }

    @Override // kotlinx.serialization.encoding.f
    public boolean y() {
        Object objJ = J();
        Intrinsics.n(objJ, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objJ).booleanValue();
    }

    @Override // kotlinx.serialization.encoding.d
    public final byte z(@l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        return F();
    }
}