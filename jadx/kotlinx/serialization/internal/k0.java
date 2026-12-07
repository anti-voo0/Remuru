package kotlinx.serialization.internal;

import java.lang.Enum;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: Enums.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tB'\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010\u000b\u001a\u00020\n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001b\u0010\"¨\u0006#"}, d2 = {"Lkotlinx/serialization/internal/k0;", "", "T", "Lkotlinx/serialization/j;", "", "serialName", "", "values", "<init>", "(Ljava/lang/String;[Ljava/lang/Enum;)V", "Lkotlinx/serialization/descriptors/f;", "descriptor", "(Ljava/lang/String;[Ljava/lang/Enum;Lkotlinx/serialization/descriptors/f;)V", "g", "(Ljava/lang/String;)Lkotlinx/serialization/descriptors/f;", "Lkotlinx/serialization/encoding/h;", "encoder", "value", "", "j", "(Lkotlinx/serialization/encoding/h;Ljava/lang/Enum;)V", "Lkotlinx/serialization/encoding/f;", "decoder", "i", "(Lkotlinx/serialization/encoding/f;)Ljava/lang/Enum;", "toString", "()Ljava/lang/String;", "a", "[Ljava/lang/Enum;", "b", "Lkotlinx/serialization/descriptors/f;", "overriddenDescriptor", "c", "Lkotlin/Lazy;", "()Lkotlinx/serialization/descriptors/f;", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
@SourceDebugExtension({"SMAP\nEnums.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Enums.kt\nkotlinx/serialization/internal/EnumSerializer\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,148:1\n13409#2,2:149\n*S KotlinDebug\n*F\n+ 1 Enums.kt\nkotlinx/serialization/internal/EnumSerializer\n*L\n120#1:149,2\n*E\n"})
public final class k0<T extends Enum<T>> implements kotlinx.serialization.j<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final T[] f110992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private kotlinx.serialization.descriptors.f f110993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Lazy f110994c;

    public k0(@qd.l final String serialName, @qd.l T[] values) {
        Intrinsics.p(serialName, "serialName");
        Intrinsics.p(values, "values");
        this.f110992a = values;
        this.f110994c = LazyKt.c(new Function0() { // from class: kotlinx.serialization.internal.j0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return k0.h(this.f110983a, serialName);
            }
        });
    }

    private final kotlinx.serialization.descriptors.f g(String str) {
        i0 i0Var = new i0(str, this.f110992a.length);
        for (T t10 : this.f110992a) {
            l2.p(i0Var, t10.name(), false, 2, null);
        }
        return i0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.descriptors.f h(k0 k0Var, String str) {
        kotlinx.serialization.descriptors.f fVar = k0Var.f110993b;
        return fVar == null ? k0Var.g(str) : fVar;
    }

    @Override // kotlinx.serialization.j, kotlinx.serialization.b0, kotlinx.serialization.e
    @qd.l
    public kotlinx.serialization.descriptors.f a() {
        return (kotlinx.serialization.descriptors.f) this.f110994c.getValue();
    }

    @Override // kotlinx.serialization.e
    @qd.l
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public T d(@qd.l kotlinx.serialization.encoding.f decoder) {
        Intrinsics.p(decoder, "decoder");
        int iR = decoder.r(a());
        if (iR >= 0) {
            T[] tArr = this.f110992a;
            if (iR < tArr.length) {
                return tArr[iR];
            }
        }
        throw new SerializationException(iR + " is not among valid " + a().h() + " enum values, values size is " + this.f110992a.length);
    }

    @Override // kotlinx.serialization.b0
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void b(@qd.l kotlinx.serialization.encoding.h encoder, @qd.l T value) {
        Intrinsics.p(encoder, "encoder");
        Intrinsics.p(value, "value");
        int iAg = ArraysKt.ag(this.f110992a, value);
        if (iAg != -1) {
            encoder.f(a(), iAg);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(value);
        sb2.append(" is not a valid enum ");
        sb2.append(a().h());
        sb2.append(", must be one of ");
        String string = Arrays.toString(this.f110992a);
        Intrinsics.o(string, "toString(...)");
        sb2.append(string);
        throw new SerializationException(sb2.toString());
    }

    @qd.l
    public String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + a().h() + '>';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k0(@qd.l String serialName, @qd.l T[] values, @qd.l kotlinx.serialization.descriptors.f descriptor) {
        this(serialName, values);
        Intrinsics.p(serialName, "serialName");
        Intrinsics.p(values, "values");
        Intrinsics.p(descriptor, "descriptor");
        this.f110993b = descriptor;
    }
}