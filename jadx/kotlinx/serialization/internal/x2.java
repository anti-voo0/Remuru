package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Platform.common.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b`\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J%\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\t\u001a\u00020\b2\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lkotlinx/serialization/internal/x2;", "T", "", "Lkotlin/reflect/KClass;", "key", "Lkotlinx/serialization/j;", "a", "(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;", "", "b", "(Lkotlin/reflect/KClass;)Z", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface x2<T> {

    /* JADX INFO: compiled from: Platform.common.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        public static <T> boolean a(@qd.l x2<T> x2Var, @qd.l KClass<?> key) {
            Intrinsics.p(key, "key");
            return false;
        }
    }

    @qd.m
    kotlinx.serialization.j<T> a(@qd.l KClass<Object> kClass);

    boolean b(@qd.l KClass<?> kClass);
}