package cc;

import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.Unit;
import kotlin.jvm.internal.BooleanCompanionObject;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.ShortCompanionObject;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlin.time.Duration;
import kotlin.uuid.ExperimentalUuidApi;
import kotlin.uuid.Uuid;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a3;
import kotlinx.serialization.internal.b2;
import kotlinx.serialization.internal.b3;
import kotlinx.serialization.internal.c3;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.e0;
import kotlinx.serialization.internal.e1;
import kotlinx.serialization.internal.f;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.g1;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.j1;
import kotlinx.serialization.internal.j3;
import kotlinx.serialization.internal.k;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.m3;
import kotlinx.serialization.internal.n0;
import kotlinx.serialization.internal.n3;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.p3;
import kotlinx.serialization.internal.q;
import kotlinx.serialization.internal.q3;
import kotlinx.serialization.internal.r;
import kotlinx.serialization.internal.s3;
import kotlinx.serialization.internal.t3;
import kotlinx.serialization.internal.u2;
import kotlinx.serialization.internal.v1;
import kotlinx.serialization.internal.v3;
import kotlinx.serialization.internal.w1;
import kotlinx.serialization.internal.w3;
import kotlinx.serialization.internal.x0;
import kotlinx.serialization.internal.x3;
import kotlinx.serialization.internal.y0;
import kotlinx.serialization.internal.y3;
import kotlinx.serialization.j;
import qd.l;

/* JADX INFO: compiled from: BuiltinSerializers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Ô\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010&\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0006\u001aG\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001aG\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b0\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\t\u0010\u0007\u001aa\u0010\u0011\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00100\u0002\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u000b\"\u0004\b\u0002\u0010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002*\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0002*\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0002¢\u0006\u0004\b\u001f\u0010\u0019\u001a\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0002H\u0007¢\u0006\u0004\b!\u0010\u0019\u001a\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u0002*\u00020\"¢\u0006\u0004\b$\u0010%\u001a\u0013\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0002¢\u0006\u0004\b'\u0010\u0019\u001a\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u0002H\u0007¢\u0006\u0004\b)\u0010\u0019\u001a\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u0002*\u00020*¢\u0006\u0004\b,\u0010-\u001a\u0013\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u0002¢\u0006\u0004\b/\u0010\u0019\u001a\u0015\u00101\u001a\b\u0012\u0004\u0012\u0002000\u0002H\u0007¢\u0006\u0004\b1\u0010\u0019\u001a\u0017\u00104\u001a\b\u0012\u0004\u0012\u0002030\u0002*\u000202¢\u0006\u0004\b4\u00105\u001a\u0013\u00107\u001a\b\u0012\u0004\u0012\u0002060\u0002¢\u0006\u0004\b7\u0010\u0019\u001a\u0015\u00109\u001a\b\u0012\u0004\u0012\u0002080\u0002H\u0007¢\u0006\u0004\b9\u0010\u0019\u001a\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u0002*\u00020:¢\u0006\u0004\b<\u0010=\u001a\u0013\u0010?\u001a\b\u0012\u0004\u0012\u00020>0\u0002¢\u0006\u0004\b?\u0010\u0019\u001a\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\u0002*\u00020@¢\u0006\u0004\bB\u0010C\u001a\u0013\u0010E\u001a\b\u0012\u0004\u0012\u00020D0\u0002¢\u0006\u0004\bE\u0010\u0019\u001a\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020G0\u0002*\u00020F¢\u0006\u0004\b\f\u0010H\u001a\u0013\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\u0002¢\u0006\u0004\bJ\u0010\u0019\u001a\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020K0\u0002*\u00020K¢\u0006\u0004\b\u000b\u0010L\u001a\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020N0\u0002*\u00020M¢\u0006\u0004\b\u0000\u0010O\u001aD\u0010T\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010S0\u0002\"\n\b\u0000\u0010Q\u0018\u0001*\u00020P\"\f\b\u0001\u0010\u0015\u0018\u0001*\u0004\u0018\u00018\u00002\f\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0087\b¢\u0006\u0004\bT\u0010U\u001aM\u0010X\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010S0\u0002\"\b\b\u0000\u0010Q*\u00020P\"\n\b\u0001\u0010\u0015*\u0004\u0018\u00018\u00002\f\u0010W\u001a\b\u0012\u0004\u0012\u00028\u00000V2\f\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0007¢\u0006\u0004\bX\u0010Y\u001a-\u0010[\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000Z0\u0002\"\u0004\b\u0000\u0010Q2\f\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b[\u0010U\u001a-\u0010]\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\\0\u0002\"\u0004\b\u0000\u0010Q2\f\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b]\u0010U\u001aG\u0010_\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010^0\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b_\u0010\u0007\u001a\u0017\u0010b\u001a\b\u0012\u0004\u0012\u00020a0\u0002*\u00020`¢\u0006\u0004\bb\u0010c\u001a\u0017\u0010f\u001a\b\u0012\u0004\u0012\u00020e0\u0002*\u00020d¢\u0006\u0004\bf\u0010g\u001a\u0017\u0010j\u001a\b\u0012\u0004\u0012\u00020i0\u0002*\u00020h¢\u0006\u0004\bj\u0010k\u001a\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020m0\u0002*\u00020l¢\u0006\u0004\b\n\u0010n\u001a\u0017\u0010q\u001a\b\u0012\u0004\u0012\u00020p0\u0002*\u00020o¢\u0006\u0004\bq\u0010r\u001a\u0019\u0010u\u001a\b\u0012\u0004\u0012\u00020t0\u0002*\u00020sH\u0007¢\u0006\u0004\bu\u0010v\u001a\u0015\u0010x\u001a\b\u0012\u0004\u0012\u00020w0\u0002H\u0007¢\u0006\u0004\bx\u0010\u0019\"3\u0010|\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002\"\b\b\u0000\u0010Q*\u00020P*\b\u0012\u0004\u0012\u00028\u00000\u00028F¢\u0006\f\u0012\u0004\bz\u0010{\u001a\u0004\by\u0010U¨\u0006}"}, d2 = {"K", "V", "Lkotlinx/serialization/j;", "keySerializer", "valueSerializer", "Lkotlin/Pair;", "n", "(Lkotlinx/serialization/j;Lkotlinx/serialization/j;)Lkotlinx/serialization/j;", "", "k", "A", "B", "C", "aSerializer", "bSerializer", "cSerializer", "Lkotlin/Triple;", "q", "(Lkotlinx/serialization/j;Lkotlinx/serialization/j;Lkotlinx/serialization/j;)Lkotlinx/serialization/j;", "Lkotlin/Char$Companion;", "", "E", "(Lkotlin/jvm/internal/CharCompanionObject;)Lkotlinx/serialization/j;", "", "e", "()Lkotlinx/serialization/j;", "Lkotlin/Byte$Companion;", "", "D", "(Lkotlin/jvm/internal/ByteCompanionObject;)Lkotlinx/serialization/j;", "", "d", "Lkotlin/UByteArray;", "r", "Lkotlin/Short$Companion;", "", "J", "(Lkotlin/jvm/internal/ShortCompanionObject;)Lkotlinx/serialization/j;", "", "p", "Lkotlin/UShortArray;", "u", "Lkotlin/Int$Companion;", "", "H", "(Lkotlin/jvm/internal/IntCompanionObject;)Lkotlinx/serialization/j;", "", "h", "Lkotlin/UIntArray;", "s", "Lkotlin/Long$Companion;", "", "I", "(Lkotlin/jvm/internal/LongCompanionObject;)Lkotlinx/serialization/j;", "", "j", "Lkotlin/ULongArray;", "t", "Lkotlin/Float$Companion;", "", "G", "(Lkotlin/jvm/internal/FloatCompanionObject;)Lkotlinx/serialization/j;", "", "g", "Lkotlin/Double$Companion;", "", "F", "(Lkotlin/jvm/internal/DoubleCompanionObject;)Lkotlinx/serialization/j;", "", "f", "Lkotlin/Boolean$Companion;", "", "(Lkotlin/jvm/internal/BooleanCompanionObject;)Lkotlinx/serialization/j;", "", "c", "", "(Lkotlin/Unit;)Lkotlinx/serialization/j;", "Lkotlin/String$Companion;", "", "(Lkotlin/jvm/internal/StringCompanionObject;)Lkotlinx/serialization/j;", "", "T", "elementSerializer", "", "b", "(Lkotlinx/serialization/j;)Lkotlinx/serialization/j;", "Lkotlin/reflect/KClass;", "kClass", "a", "(Lkotlin/reflect/KClass;Lkotlinx/serialization/j;)Lkotlinx/serialization/j;", "", "i", "", "o", "", "l", "Lkotlin/UInt$Companion;", "Lkotlin/UInt;", "y", "(Lkotlin/UInt$Companion;)Lkotlinx/serialization/j;", "Lkotlin/ULong$Companion;", "Lkotlin/ULong;", "z", "(Lkotlin/ULong$Companion;)Lkotlinx/serialization/j;", "Lkotlin/UByte$Companion;", "Lkotlin/UByte;", "x", "(Lkotlin/UByte$Companion;)Lkotlinx/serialization/j;", "Lkotlin/UShort$Companion;", "Lkotlin/UShort;", "(Lkotlin/UShort$Companion;)Lkotlinx/serialization/j;", "Lkotlin/time/Duration$Companion;", "Lkotlin/time/Duration;", "L", "(Lkotlin/time/Duration$Companion;)Lkotlinx/serialization/j;", "Lkotlin/uuid/Uuid$Companion;", "Lkotlin/uuid/Uuid;", "M", "(Lkotlin/uuid/Uuid$Companion;)Lkotlinx/serialization/j;", "", "m", "v", "w", "(Lkotlinx/serialization/j;)V", "nullable", "kotlinx-serialization-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a {
    @l
    public static final j<UShort> A(@l UShort.Companion companion) {
        Intrinsics.p(companion, "<this>");
        return w3.f111096a;
    }

    @l
    public static final j<Unit> B(@l Unit unit) {
        Intrinsics.p(unit, "<this>");
        return x3.f111102b;
    }

    @l
    public static final j<Boolean> C(@l BooleanCompanionObject booleanCompanionObject) {
        Intrinsics.p(booleanCompanionObject, "<this>");
        return i.f110973a;
    }

    @l
    public static final j<Byte> D(@l ByteCompanionObject byteCompanionObject) {
        Intrinsics.p(byteCompanionObject, "<this>");
        return kotlinx.serialization.internal.l.f111000a;
    }

    @l
    public static final j<Character> E(@l CharCompanionObject charCompanionObject) {
        Intrinsics.p(charCompanionObject, "<this>");
        return r.f111049a;
    }

    @l
    public static final j<Double> F(@l DoubleCompanionObject doubleCompanionObject) {
        Intrinsics.p(doubleCompanionObject, "<this>");
        return e0.f110941a;
    }

    @l
    public static final j<Float> G(@l FloatCompanionObject floatCompanionObject) {
        Intrinsics.p(floatCompanionObject, "<this>");
        return o0.f111034a;
    }

    @l
    public static final j<Integer> H(@l IntCompanionObject intCompanionObject) {
        Intrinsics.p(intCompanionObject, "<this>");
        return y0.f111104a;
    }

    @l
    public static final j<Long> I(@l LongCompanionObject longCompanionObject) {
        Intrinsics.p(longCompanionObject, "<this>");
        return k1.f110995a;
    }

    @l
    public static final j<Short> J(@l ShortCompanionObject shortCompanionObject) {
        Intrinsics.p(shortCompanionObject, "<this>");
        return b3.f110931a;
    }

    @l
    public static final j<String> K(@l StringCompanionObject stringCompanionObject) {
        Intrinsics.p(stringCompanionObject, "<this>");
        return c3.f110938a;
    }

    @l
    public static final j<Duration> L(@l Duration.Companion companion) {
        Intrinsics.p(companion, "<this>");
        return f0.f110948a;
    }

    @l
    @ExperimentalUuidApi
    public static final j<Uuid> M(@l Uuid.Companion companion) {
        Intrinsics.p(companion, "<this>");
        return y3.f111107a;
    }

    @l
    @g
    public static final <T, E extends T> j<E[]> a(@l KClass<T> kClass, @l j<E> elementSerializer) {
        Intrinsics.p(kClass, "kClass");
        Intrinsics.p(elementSerializer, "elementSerializer");
        return new u2(kClass, elementSerializer);
    }

    @g
    public static final <T, E extends T> j<E[]> b(j<E> elementSerializer) {
        Intrinsics.p(elementSerializer, "elementSerializer");
        Intrinsics.P();
        throw null;
    }

    @l
    public static final j<boolean[]> c() {
        return h.f110965c;
    }

    @l
    public static final j<byte[]> d() {
        return k.f110991c;
    }

    @l
    public static final j<char[]> e() {
        return q.f111045c;
    }

    @l
    public static final j<double[]> f() {
        return d0.f110940c;
    }

    @l
    public static final j<float[]> g() {
        return n0.f111025c;
    }

    @l
    public static final j<int[]> h() {
        return x0.f111099c;
    }

    @l
    public static final <T> j<List<T>> i(@l j<T> elementSerializer) {
        Intrinsics.p(elementSerializer, "elementSerializer");
        return new f(elementSerializer);
    }

    @l
    public static final j<long[]> j() {
        return j1.f110985c;
    }

    @l
    public static final <K, V> j<Map.Entry<K, V>> k(@l j<K> keySerializer, @l j<V> valueSerializer) {
        Intrinsics.p(keySerializer, "keySerializer");
        Intrinsics.p(valueSerializer, "valueSerializer");
        return new m1(keySerializer, valueSerializer);
    }

    @l
    public static final <K, V> j<Map<K, V>> l(@l j<K> keySerializer, @l j<V> valueSerializer) {
        Intrinsics.p(keySerializer, "keySerializer");
        Intrinsics.p(valueSerializer, "valueSerializer");
        return new e1(keySerializer, valueSerializer);
    }

    @l
    @g
    public static final j m() {
        return v1.f111080a;
    }

    @l
    public static final <K, V> j<Pair<K, V>> n(@l j<K> keySerializer, @l j<V> valueSerializer) {
        Intrinsics.p(keySerializer, "keySerializer");
        Intrinsics.p(valueSerializer, "valueSerializer");
        return new b2(keySerializer, valueSerializer);
    }

    @l
    public static final <T> j<Set<T>> o(@l j<T> elementSerializer) {
        Intrinsics.p(elementSerializer, "elementSerializer");
        return new g1(elementSerializer);
    }

    @l
    public static final j<short[]> p() {
        return a3.f110928c;
    }

    @l
    public static final <A, B, C> j<Triple<A, B, C>> q(@l j<A> aSerializer, @l j<B> bSerializer, @l j<C> cSerializer) {
        Intrinsics.p(aSerializer, "aSerializer");
        Intrinsics.p(bSerializer, "bSerializer");
        Intrinsics.p(cSerializer, "cSerializer");
        return new j3(aSerializer, bSerializer, cSerializer);
    }

    @l
    @ExperimentalUnsignedTypes
    @g
    public static final j<UByteArray> r() {
        return m3.f111024c;
    }

    @l
    @ExperimentalUnsignedTypes
    @g
    public static final j<UIntArray> s() {
        return p3.f111044c;
    }

    @l
    @ExperimentalUnsignedTypes
    @g
    public static final j<ULongArray> t() {
        return s3.f111057c;
    }

    @l
    @ExperimentalUnsignedTypes
    @g
    public static final j<UShortArray> u() {
        return v3.f111085c;
    }

    @l
    public static final <T> j<T> v(@l j<T> jVar) {
        Intrinsics.p(jVar, "<this>");
        return jVar.a().b() ? jVar : new w1(jVar);
    }

    public static /* synthetic */ void w(j jVar) {
    }

    @l
    public static final j<UByte> x(@l UByte.Companion companion) {
        Intrinsics.p(companion, "<this>");
        return n3.f111031a;
    }

    @l
    public static final j<UInt> y(@l UInt.Companion companion) {
        Intrinsics.p(companion, "<this>");
        return q3.f111047a;
    }

    @l
    public static final j<ULong> z(@l ULong.Companion companion) {
        Intrinsics.p(companion, "<this>");
        return t3.f111066a;
    }
}