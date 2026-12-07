package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.o;

/* JADX INFO: compiled from: ObjectSerializer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bB'\b\u0011\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0007\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0017\u0010\u001f¨\u0006!"}, d2 = {"Lkotlinx/serialization/internal/z1;", "", "T", "Lkotlinx/serialization/j;", "", "serialName", "objectInstance", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "", "", "classAnnotations", "(Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/annotation/Annotation;)V", "Lkotlinx/serialization/encoding/h;", "encoder", "value", "", "b", "(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)V", "Lkotlinx/serialization/encoding/f;", "decoder", "d", "(Lkotlinx/serialization/encoding/f;)Ljava/lang/Object;", "a", "Ljava/lang/Object;", "", "Ljava/util/List;", "_annotations", "Lkotlinx/serialization/descriptors/f;", "c", "Lkotlin/Lazy;", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
@SourceDebugExtension({"SMAP\nObjectSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectSerializer.kt\nkotlinx/serialization/internal/ObjectSerializer\n+ 2 Decoding.kt\nkotlinx/serialization/encoding/DecodingKt\n*L\n1#1,57:1\n570#2,4:58\n*S KotlinDebug\n*F\n+ 1 ObjectSerializer.kt\nkotlinx/serialization/internal/ObjectSerializer\n*L\n43#1:58,4\n*E\n"})
public final class z1<T> implements kotlinx.serialization.j<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final T f111113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private List<? extends Annotation> f111114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Lazy f111115c;

    public z1(@qd.l final String serialName, @qd.l T objectInstance) {
        Intrinsics.p(serialName, "serialName");
        Intrinsics.p(objectInstance, "objectInstance");
        this.f111113a = objectInstance;
        this.f111114b = EmptyList.f107855a;
        this.f111115c = LazyKt.b(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: kotlinx.serialization.internal.x1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return z1.h(serialName, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlinx.serialization.descriptors.f h(String str, final z1 z1Var) {
        return kotlinx.serialization.descriptors.m.h(str, o.d.f110913a, new kotlinx.serialization.descriptors.f[0], new Function1() { // from class: kotlinx.serialization.internal.y1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return z1.i(this.f111106a, (kotlinx.serialization.descriptors.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(z1 z1Var, kotlinx.serialization.descriptors.a buildSerialDescriptor) {
        Intrinsics.p(buildSerialDescriptor, "$this$buildSerialDescriptor");
        buildSerialDescriptor.l(z1Var.f111114b);
        return Unit.f107790a;
    }

    @Override // kotlinx.serialization.j, kotlinx.serialization.b0, kotlinx.serialization.e
    @qd.l
    public kotlinx.serialization.descriptors.f a() {
        return (kotlinx.serialization.descriptors.f) this.f111115c.getValue();
    }

    @Override // kotlinx.serialization.b0
    public void b(@qd.l kotlinx.serialization.encoding.h encoder, @qd.l T value) {
        Intrinsics.p(encoder, "encoder");
        Intrinsics.p(value, "value");
        encoder.b(a()).c(a());
    }

    @Override // kotlinx.serialization.e
    @qd.l
    public T d(@qd.l kotlinx.serialization.encoding.f decoder) {
        Intrinsics.p(decoder, "decoder");
        kotlinx.serialization.descriptors.f fVarA = a();
        kotlinx.serialization.encoding.d dVarB = decoder.b(fVarA);
        int iU = dVarB.u(a());
        if (iU != -1) {
            throw new SerializationException(android.support.v4.media.a.a("Unexpected index ", iU));
        }
        Unit unit = Unit.f107790a;
        dVarB.c(fVarA);
        return this.f111113a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @PublishedApi
    public z1(@qd.l String serialName, @qd.l T objectInstance, @qd.l Annotation[] classAnnotations) {
        this(serialName, objectInstance);
        Intrinsics.p(serialName, "serialName");
        Intrinsics.p(objectInstance, "objectInstance");
        Intrinsics.p(classAnnotations, "classAnnotations");
        this.f111114b = ArraysKt.t(classAnnotations);
    }
}