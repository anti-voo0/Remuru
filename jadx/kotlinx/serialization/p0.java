package kotlinx.serialization;

import kotlin.Metadata;

/* JADX INFO: compiled from: SerialFormat.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J+\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u000b\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lkotlinx/serialization/p0;", "Lkotlinx/serialization/w;", "T", "Lkotlinx/serialization/b0;", "serializer", "value", "", "c", "(Lkotlinx/serialization/b0;Ljava/lang/Object;)Ljava/lang/String;", "Lkotlinx/serialization/e;", "deserializer", "string", "d", "(Lkotlinx/serialization/e;Ljava/lang/String;)Ljava/lang/Object;", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface p0 extends w {
    @qd.l
    <T> String c(@qd.l b0<? super T> b0Var, T t10);

    <T> T d(@qd.l e<? extends T> eVar, @qd.l String str);
}