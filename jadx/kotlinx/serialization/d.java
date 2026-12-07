package kotlinx.serialization;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.descriptors.n;
import kotlinx.serialization.internal.f2;
import kotlinx.serialization.internal.n2;

/* JADX INFO: compiled from: ContextualSerializer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B7\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\u0012\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0007¢\u0006\u0004\b\t\u0010\nB\u0017\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\t\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001cR\u001e\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010#\u001a\u00020 8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010!\u001a\u0004\b\u001a\u0010\"¨\u0006$"}, d2 = {"Lkotlinx/serialization/d;", "", "T", "Lkotlinx/serialization/j;", "Lkotlin/reflect/KClass;", "serializableClass", "fallbackSerializer", "", "typeArgumentsSerializers", "<init>", "(Lkotlin/reflect/KClass;Lkotlinx/serialization/j;[Lkotlinx/serialization/j;)V", "(Lkotlin/reflect/KClass;)V", "Lkotlinx/serialization/modules/f;", "serializersModule", "h", "(Lkotlinx/serialization/modules/f;)Lkotlinx/serialization/j;", "Lkotlinx/serialization/encoding/h;", "encoder", "value", "", "b", "(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)V", "Lkotlinx/serialization/encoding/f;", "decoder", "d", "(Lkotlinx/serialization/encoding/f;)Ljava/lang/Object;", "a", "Lkotlin/reflect/KClass;", "Lkotlinx/serialization/j;", "", "c", "Ljava/util/List;", "Lkotlinx/serialization/descriptors/f;", "Lkotlinx/serialization/descriptors/f;", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@g
public final class d<T> implements j<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final KClass<T> f110862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final j<T> f110863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<j<?>> f110864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.descriptors.f f110865d;

    public d(@qd.l KClass<T> serializableClass, @qd.m j<T> jVar, @qd.l j<?>[] typeArgumentsSerializers) {
        Intrinsics.p(serializableClass, "serializableClass");
        Intrinsics.p(typeArgumentsSerializers, "typeArgumentsSerializers");
        this.f110862a = serializableClass;
        this.f110863b = jVar;
        this.f110864c = ArraysKt.t(typeArgumentsSerializers);
        this.f110865d = kotlinx.serialization.descriptors.b.e(kotlinx.serialization.descriptors.m.h("kotlinx.serialization.ContextualSerializer", n.a.f110908a, new kotlinx.serialization.descriptors.f[0], new Function1() { // from class: kotlinx.serialization.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d.g(this.f110861a, (kotlinx.serialization.descriptors.a) obj);
            }
        }), serializableClass);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(d dVar, kotlinx.serialization.descriptors.a buildSerialDescriptor) {
        kotlinx.serialization.descriptors.f fVarA;
        Intrinsics.p(buildSerialDescriptor, "$this$buildSerialDescriptor");
        j<T> jVar = dVar.f110863b;
        List<Annotation> annotations = (jVar == null || (fVarA = jVar.a()) == null) ? null : fVarA.getAnnotations();
        if (annotations == null) {
            annotations = EmptyList.f107855a;
        }
        buildSerialDescriptor.l(annotations);
        return Unit.f107790a;
    }

    private final j<T> h(kotlinx.serialization.modules.f fVar) {
        j<T> jVarC = fVar.c(this.f110862a, this.f110864c);
        if (jVarC != null) {
            return jVarC;
        }
        j<T> jVar = this.f110863b;
        if (jVar != null) {
            return jVar;
        }
        f2.j(this.f110862a);
        throw null;
    }

    @Override // kotlinx.serialization.j, kotlinx.serialization.b0, kotlinx.serialization.e
    @qd.l
    public kotlinx.serialization.descriptors.f a() {
        return this.f110865d;
    }

    @Override // kotlinx.serialization.b0
    public void b(@qd.l kotlinx.serialization.encoding.h encoder, @qd.l T value) {
        Intrinsics.p(encoder, "encoder");
        Intrinsics.p(value, "value");
        encoder.d(h(encoder.a()), value);
    }

    @Override // kotlinx.serialization.e
    @qd.l
    public T d(@qd.l kotlinx.serialization.encoding.f decoder) {
        Intrinsics.p(decoder, "decoder");
        return (T) decoder.E(h(decoder.a()));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(@qd.l KClass<T> serializableClass) {
        this(serializableClass, null, n2.f111030a);
        Intrinsics.p(serializableClass, "serializableClass");
    }
}