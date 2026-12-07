package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: AbstractPolymorphicSerializer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0006\u001a%\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\b\u001a\u00020\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00022\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "subClassName", "Lkotlin/reflect/KClass;", "baseClass", "", "a", "(Ljava/lang/String;Lkotlin/reflect/KClass;)Ljava/lang/Void;", "subClass", "b", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;)Ljava/lang/Void;", "kotlinx-serialization-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c {
    @qd.l
    @JvmName(name = "throwSubtypeNotRegistered")
    public static final Void a(@qd.m String str, @qd.l KClass<?> baseClass) {
        String string;
        Intrinsics.p(baseClass, "baseClass");
        String str2 = "in the polymorphic scope of '" + baseClass.V() + '\'';
        if (str == null) {
            string = a0.c.a("Class discriminator was missing and no default serializers were registered ", str2, org.apache.commons.io.j.f116242a);
        } else {
            StringBuilder sbA = androidx.constraintlayout.core.parser.b.a("Serializer for subclass '", str, "' is not found ", str2, ".\nCheck if class with serial name '");
            androidx.constraintlayout.core.dsl.p.a(sbA, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            sbA.append(baseClass.V());
            sbA.append("' has to be sealed and '@Serializable'.");
            string = sbA.toString();
        }
        throw new SerializationException(string);
    }

    @qd.l
    @JvmName(name = "throwSubtypeNotRegistered")
    public static final Void b(@qd.l KClass<?> subClass, @qd.l KClass<?> baseClass) {
        Intrinsics.p(subClass, "subClass");
        Intrinsics.p(baseClass, "baseClass");
        String strV = subClass.V();
        if (strV == null) {
            strV = String.valueOf(subClass);
        }
        a(strV, baseClass);
        throw null;
    }
}