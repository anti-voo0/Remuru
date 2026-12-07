package kotlinx.serialization.descriptors;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KType;
import kotlin.text.StringsKt;
import kotlinx.serialization.descriptors.o;
import kotlinx.serialization.internal.q0;
import kotlinx.serialization.internal.s0;
import kotlinx.serialization.internal.t2;
import kotlinx.serialization.internal.v2;
import kotlinx.serialization.k0;

/* JADX INFO: compiled from: SerialDescriptors.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u001aD\u0010\n\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u00032\u0019\b\u0002\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aN\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00132\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u00032\u0019\b\u0002\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0018\u0010\u0018\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0017\u0018\u0001H\u0086\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0015\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u0018\u0010!\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0017\u0018\u0001H\u0087\b¢\u0006\u0004\b!\u0010\u0019\u001a\u001f\u0010$\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0003H\u0007¢\u0006\u0004\b$\u0010%\u001a \u0010(\u001a\u00020\u0003\"\u0006\b\u0000\u0010&\u0018\u0001\"\u0006\b\u0001\u0010'\u0018\u0001H\u0087\b¢\u0006\u0004\b(\u0010\u0019\u001a\u0017\u0010)\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0003H\u0007¢\u0006\u0004\b)\u0010 \u001a\u0018\u0010*\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0017\u0018\u0001H\u0087\b¢\u0006\u0004\b*\u0010\u0019\u001a>\u00101\u001a\u00020\u0007\"\u0006\b\u0000\u0010\u0017\u0018\u0001*\u00020\u00062\u0006\u0010+\u001a\u00020\u00002\u000e\b\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,2\b\b\u0002\u00100\u001a\u00020/H\u0086\b¢\u0006\u0004\b1\u00102\"\u001b\u00106\u001a\u00020\u0003*\u00020\u00038F¢\u0006\f\u0012\u0004\b4\u00105\u001a\u0004\b3\u0010 \"\u001e\u00109\u001a\u00020\u0003*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b8\u00105\u001a\u0004\b7\u0010 ¨\u0006:"}, d2 = {"", "serialName", "", "Lkotlinx/serialization/descriptors/f;", "typeParameters", "Lkotlin/Function1;", "Lkotlinx/serialization/descriptors/a;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "e", "(Ljava/lang/String;[Lkotlinx/serialization/descriptors/f;Lkotlin/jvm/functions/Function1;)Lkotlinx/serialization/descriptors/f;", "Lkotlinx/serialization/descriptors/e;", "kind", "c", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/e;)Lkotlinx/serialization/descriptors/f;", "original", "d", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/descriptors/f;", "Lkotlinx/serialization/descriptors/n;", "builder", "h", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/n;[Lkotlinx/serialization/descriptors/f;Lkotlin/jvm/functions/Function1;)Lkotlinx/serialization/descriptors/f;", "T", "u", "()Lkotlinx/serialization/descriptors/f;", "Lkotlin/reflect/KType;", "type", "v", "(Lkotlin/reflect/KType;)Lkotlinx/serialization/descriptors/f;", "elementDescriptor", "r", "(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/descriptors/f;", "q", "keyDescriptor", "valueDescriptor", "t", "(Lkotlinx/serialization/descriptors/f;Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/descriptors/f;", "K", "V", "s", "x", "w", "elementName", "", "", "annotations", "", "isOptional", "k", "(Lkotlinx/serialization/descriptors/a;Ljava/lang/String;Ljava/util/List;Z)V", "o", "p", "(Lkotlinx/serialization/descriptors/f;)V", "nullable", "m", "n", "nonNullOriginal", "kotlinx-serialization-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSerialDescriptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerialDescriptors.kt\nkotlinx/serialization/descriptors/SerialDescriptorsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n1#2:367\n*E\n"})
public final class m {
    @qd.l
    public static final f c(@qd.l String serialName, @qd.l e kind) {
        Intrinsics.p(serialName, "serialName");
        Intrinsics.p(kind, "kind");
        if (StringsKt.O3(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        return t2.a(serialName, kind);
    }

    @qd.l
    @kotlinx.serialization.g
    public static final f d(@qd.l String serialName, @qd.l f original) {
        Intrinsics.p(serialName, "serialName");
        Intrinsics.p(original, "original");
        if (StringsKt.O3(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (original.U() instanceof e) {
            throw new IllegalArgumentException("For primitive descriptors please use 'PrimitiveSerialDescriptor' instead");
        }
        if (!serialName.equals(original.h())) {
            return new p(serialName, original);
        }
        StringBuilder sbA = androidx.appcompat.view.g.a("The name of the wrapped descriptor (", serialName, ") cannot be the same as the name of the original descriptor (");
        sbA.append(original.h());
        sbA.append(')');
        throw new IllegalArgumentException(sbA.toString().toString());
    }

    @qd.l
    public static final f e(@qd.l String serialName, @qd.l f[] typeParameters, @qd.l Function1<? super a, Unit> builderAction) {
        Intrinsics.p(serialName, "serialName");
        Intrinsics.p(typeParameters, "typeParameters");
        Intrinsics.p(builderAction, "builderAction");
        if (StringsKt.O3(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        a aVar = new a(serialName);
        builderAction.invoke(aVar);
        return new i(serialName, o.a.f110910a, aVar.g().size(), ArraysKt.cz(typeParameters), aVar);
    }

    public static /* synthetic */ f f(String str, f[] fVarArr, Function1 function1, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function1 = new k();
        }
        return e(str, fVarArr, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(a aVar) {
        Intrinsics.p(aVar, "<this>");
        return Unit.f107790a;
    }

    @kotlinx.serialization.i
    @qd.l
    public static final f h(@qd.l String serialName, @qd.l n kind, @qd.l f[] typeParameters, @qd.l Function1<? super a, Unit> builder) {
        Intrinsics.p(serialName, "serialName");
        Intrinsics.p(kind, "kind");
        Intrinsics.p(typeParameters, "typeParameters");
        Intrinsics.p(builder, "builder");
        if (StringsKt.O3(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (kind.equals(o.a.f110910a)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        a aVar = new a(serialName);
        builder.invoke(aVar);
        return new i(serialName, kind, aVar.g().size(), ArraysKt.cz(typeParameters), aVar);
    }

    public static /* synthetic */ f i(String str, n nVar, f[] fVarArr, Function1 function1, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            function1 = new l();
        }
        return h(str, nVar, fVarArr, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(a aVar) {
        Intrinsics.p(aVar, "<this>");
        return Unit.f107790a;
    }

    public static final <T> void k(a aVar, String elementName, List<? extends Annotation> annotations, boolean z10) {
        Intrinsics.p(aVar, "<this>");
        Intrinsics.p(elementName, "elementName");
        Intrinsics.p(annotations, "annotations");
        Intrinsics.P();
        throw null;
    }

    public static void l(a aVar, String elementName, List annotations, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            annotations = EmptyList.f107855a;
        }
        Intrinsics.p(aVar, "<this>");
        Intrinsics.p(elementName, "elementName");
        Intrinsics.p(annotations, "annotations");
        Intrinsics.P();
        throw null;
    }

    @qd.l
    public static final f m(@qd.l f fVar) {
        Intrinsics.p(fVar, "<this>");
        return fVar instanceof v2 ? ((v2) fVar).j() : fVar;
    }

    @kotlinx.serialization.g
    public static /* synthetic */ void n(f fVar) {
    }

    @qd.l
    public static final f o(@qd.l f fVar) {
        Intrinsics.p(fVar, "<this>");
        return fVar.b() ? fVar : new v2(fVar);
    }

    public static /* synthetic */ void p(f fVar) {
    }

    @kotlinx.serialization.g
    public static final <T> f q() {
        Intrinsics.P();
        throw null;
    }

    @qd.l
    @kotlinx.serialization.g
    public static final f r(@qd.l f elementDescriptor) {
        Intrinsics.p(elementDescriptor, "elementDescriptor");
        return new kotlinx.serialization.internal.e(elementDescriptor);
    }

    @kotlinx.serialization.g
    public static final <K, V> f s() {
        Intrinsics.P();
        throw null;
    }

    @qd.l
    @kotlinx.serialization.g
    public static final f t(@qd.l f keyDescriptor, @qd.l f valueDescriptor) {
        Intrinsics.p(keyDescriptor, "keyDescriptor");
        Intrinsics.p(valueDescriptor, "valueDescriptor");
        return new q0(keyDescriptor, valueDescriptor);
    }

    public static final <T> f u() {
        Intrinsics.P();
        throw null;
    }

    @qd.l
    public static final f v(@qd.l KType type) {
        Intrinsics.p(type, "type");
        return k0.k(type).a();
    }

    @kotlinx.serialization.g
    public static final <T> f w() {
        Intrinsics.P();
        throw null;
    }

    @qd.l
    @kotlinx.serialization.g
    public static final f x(@qd.l f elementDescriptor) {
        Intrinsics.p(elementDescriptor, "elementDescriptor");
        return new s0(elementDescriptor);
    }
}