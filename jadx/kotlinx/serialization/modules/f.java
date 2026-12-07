package kotlinx.serialization.modules;

import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.b0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SerializersModule.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\"\b\b\u0000\u0010\u0004*\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJC\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\"\b\b\u0000\u0010\u0004*\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0012\b\u0002\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u000bH'¢\u0006\u0004\b\r\u0010\u000eJ9\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0011\"\b\b\u0000\u0010\u0004*\u00020\u00012\u000e\u0010\u000f\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00052\u0006\u0010\u0010\u001a\u00028\u0000H'¢\u0006\u0004\b\u0012\u0010\u0013J;\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0016\"\b\b\u0000\u0010\u0004*\u00020\u00012\u000e\u0010\u000f\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H'¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H'¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\u00020\u001e8 X¡\u0004¢\u0006\f\u0012\u0004\b!\u0010\u0003\u001a\u0004\b\u001f\u0010 \u0082\u0001\u0001#¨\u0006$"}, d2 = {"Lkotlinx/serialization/modules/f;", "", "<init>", "()V", "T", "Lkotlin/reflect/KClass;", "kclass", "Lkotlinx/serialization/j;", "b", "(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;", "kClass", "", "typeArgumentsSerializers", "c", "(Lkotlin/reflect/KClass;Ljava/util/List;)Lkotlinx/serialization/j;", "baseClass", "value", "Lkotlinx/serialization/b0;", "h", "(Lkotlin/reflect/KClass;Ljava/lang/Object;)Lkotlinx/serialization/b0;", "", "serializedClassName", "Lkotlinx/serialization/e;", "g", "(Lkotlin/reflect/KClass;Ljava/lang/String;)Lkotlinx/serialization/e;", "Lkotlinx/serialization/modules/j;", "collector", "", "a", "(Lkotlinx/serialization/modules/j;)V", "", "e", "()Z", "f", "hasInterfaceContextualSerializers", "Lkotlinx/serialization/modules/d;", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class f {
    public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static kotlinx.serialization.j d(f fVar, KClass kClass, List list, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContextual");
        }
        if ((i10 & 2) != 0) {
            list = EmptyList.f107855a;
        }
        return fVar.c(kClass, list);
    }

    @kotlinx.serialization.i
    public static /* synthetic */ void f() {
    }

    @kotlinx.serialization.g
    public abstract void a(@l j jVar);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Deprecated in favor of overload with default parameter", replaceWith = @ReplaceWith(expression = "getContextual(kclass)", imports = {}))
    @kotlinx.serialization.g
    public final kotlinx.serialization.j b(KClass kclass) {
        Intrinsics.p(kclass, "kclass");
        return c(kclass, EmptyList.f107855a);
    }

    @m
    @kotlinx.serialization.g
    public abstract <T> kotlinx.serialization.j<T> c(@l KClass<T> kClass, @l List<? extends kotlinx.serialization.j<?>> list);

    public abstract boolean e();

    @m
    @kotlinx.serialization.g
    public abstract <T> kotlinx.serialization.e<T> g(@l KClass<? super T> kClass, @m String str);

    @m
    @kotlinx.serialization.g
    public abstract <T> b0<T> h(@l KClass<? super T> kClass, @l T t10);

    private f() {
    }
}