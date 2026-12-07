package kotlinx.serialization.modules;

import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.b0;
import qd.l;

/* JADX INFO: compiled from: SerializersModuleCollector.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J5\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0002*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJX\u0010\u0010\u001a\u00020\u0007\"\b\b\u0000\u0010\u0002*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032/\u0010\u000f\u001a+\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\nH&¢\u0006\u0004\b\u0010\u0010\u0011JM\u0010\u0017\u001a\u00020\u0007\"\b\b\u0000\u0010\u0012*\u00020\u0001\"\b\b\u0001\u0010\u0013*\u00028\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H&¢\u0006\u0004\b\u0017\u0010\u0018JR\u0010\u001c\u001a\u00020\u0007\"\b\b\u0000\u0010\u0012*\u00020\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032)\u0010\u001b\u001a%\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0019\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001a0\nH&¢\u0006\u0004\b\u001c\u0010\u0011JT\u0010!\u001a\u00020\u0007\"\b\b\u0000\u0010\u0012*\u00020\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032+\u0010 \u001a'\u0012\u0015\u0012\u0013\u0018\u00010\u001d¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u001e\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001f0\nH&¢\u0006\u0004\b!\u0010\u0011JT\u0010\"\u001a\u00020\u0007\"\b\b\u0000\u0010\u0012*\u00020\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032+\u0010 \u001a'\u0012\u0015\u0012\u0013\u0018\u00010\u001d¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u001e\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001f0\nH\u0017¢\u0006\u0004\b\"\u0010\u0011¨\u0006#"}, d2 = {"Lkotlinx/serialization/modules/j;", "", "T", "Lkotlin/reflect/KClass;", "kClass", "Lkotlinx/serialization/j;", "serializer", "", "d", "(Lkotlin/reflect/KClass;Lkotlinx/serialization/j;)V", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "typeArgumentsSerializers", "provider", "f", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)V", "Base", "Sub", "baseClass", "actualClass", "actualSerializer", "c", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lkotlinx/serialization/j;)V", "value", "Lkotlinx/serialization/b0;", "defaultSerializerProvider", "b", "", "className", "Lkotlinx/serialization/e;", "defaultDeserializerProvider", "a", "e", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@kotlinx.serialization.g
public interface j {

    /* JADX INFO: compiled from: SerializersModuleCollector.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        public static kotlinx.serialization.j a(kotlinx.serialization.j jVar, List it) {
            Intrinsics.p(it, "it");
            return jVar;
        }

        public static <T> void b(@l j jVar, @l KClass<T> kClass, @l final kotlinx.serialization.j<T> serializer) {
            Intrinsics.p(kClass, "kClass");
            Intrinsics.p(serializer, "serializer");
            jVar.f(kClass, new Function1() { // from class: kotlinx.serialization.modules.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    kotlinx.serialization.j jVar2 = serializer;
                    List it = (List) obj;
                    Intrinsics.p(it, "it");
                    return jVar2;
                }
            });
        }

        private static kotlinx.serialization.j c(kotlinx.serialization.j jVar, List it) {
            Intrinsics.p(it, "it");
            return jVar;
        }

        @Deprecated(level = DeprecationLevel.WARNING, message = "Deprecated in favor of function with more precise name: polymorphicDefaultDeserializer", replaceWith = @ReplaceWith(expression = "polymorphicDefaultDeserializer(baseClass, defaultDeserializerProvider)", imports = {}))
        public static <Base> void d(@l j jVar, @l KClass<Base> baseClass, @l Function1<? super String, ? extends kotlinx.serialization.e<? extends Base>> defaultDeserializerProvider) {
            Intrinsics.p(baseClass, "baseClass");
            Intrinsics.p(defaultDeserializerProvider, "defaultDeserializerProvider");
            jVar.a(baseClass, defaultDeserializerProvider);
        }
    }

    <Base> void a(@l KClass<Base> kClass, @l Function1<? super String, ? extends kotlinx.serialization.e<? extends Base>> function1);

    <Base> void b(@l KClass<Base> kClass, @l Function1<? super Base, ? extends b0<? super Base>> function1);

    <Base, Sub extends Base> void c(@l KClass<Base> kClass, @l KClass<Sub> kClass2, @l kotlinx.serialization.j<Sub> jVar);

    <T> void d(@l KClass<T> kClass, @l kotlinx.serialization.j<T> jVar);

    @Deprecated(level = DeprecationLevel.WARNING, message = "Deprecated in favor of function with more precise name: polymorphicDefaultDeserializer", replaceWith = @ReplaceWith(expression = "polymorphicDefaultDeserializer(baseClass, defaultDeserializerProvider)", imports = {}))
    <Base> void e(@l KClass<Base> kClass, @l Function1<? super String, ? extends kotlinx.serialization.e<? extends Base>> function1);

    <T> void f(@l KClass<T> kClass, @l Function1<? super List<? extends kotlinx.serialization.j<?>>, ? extends kotlinx.serialization.j<?>> function1);
}