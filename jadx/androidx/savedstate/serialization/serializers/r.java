package androidx.savedstate.serialization.serializers;

import android.annotation.SuppressLint;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.a0;
import kotlinx.serialization.internal.g2;
import kotlinx.serialization.internal.l2;
import kotlinx.serialization.internal.p0;
import kotlinx.serialization.internal.w2;
import kotlinx.serialization.internal.y0;

/* JADX INFO: compiled from: BuiltInSerializer.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002:\u0001\u0012B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/savedstate/serialization/serializers/r;", "T", "Lkotlinx/serialization/j;", "Landroid/util/SparseArray;", "elementSerializer", "<init>", "(Lkotlinx/serialization/j;)V", "Lkotlinx/serialization/encoding/h;", "encoder", "value", "", "g", "(Lkotlinx/serialization/encoding/h;Landroid/util/SparseArray;)V", "Lkotlinx/serialization/encoding/f;", "decoder", "f", "(Lkotlinx/serialization/encoding/f;)Landroid/util/SparseArray;", "Landroidx/savedstate/serialization/serializers/r$a;", "a", "Lkotlinx/serialization/j;", "surrogateSerializer", "Lkotlinx/serialization/descriptors/f;", "b", "Lkotlinx/serialization/descriptors/f;", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBuiltInSerializer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltInSerializer.android.kt\nandroidx/savedstate/serialization/serializers/SparseArraySerializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,421:1\n1#2:422\n*E\n"})
public final class r<T> implements kotlinx.serialization.j<SparseArray<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.j<a<T>> f63142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.descriptors.f f63143b;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: BuiltInSerializer.android.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0003\u0018\u0000 \u001d*\u0004\b\u0001\u0010\u00012\u00020\u0002:\u0002\u0017\u001bB#\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bB;\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0007\u0010\fJG\u0010\u0015\u001a\u00020\u0014\"\n\b\u0002\u0010\u0001*\u0004\u0018\u00010\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001a¨\u0006\u001e"}, d2 = {"Landroidx/savedstate/serialization/serializers/r$a;", "T", "", "", "", "keys", "values", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "seen0", "Lkotlinx/serialization/internal/w2;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/w2;)V", "self", "Lkotlinx/serialization/encoding/e;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "Lkotlinx/serialization/j;", "typeSerial0", "", "f", "(Landroidx/savedstate/serialization/serializers/r$a;Lkotlinx/serialization/encoding/e;Lkotlinx/serialization/descriptors/f;Lkotlinx/serialization/j;)V", "a", "Ljava/util/List;", "d", "()Ljava/util/List;", "b", "e", "Companion", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @a0
    @SuppressLint({"UnsafeOptInUsageError"})
    static final class a<T> {

        @qd.l
        public static final b Companion = new b(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        @JvmField
        private static final Lazy<kotlinx.serialization.j<Object>>[] f63144c = {LazyKt.b(LazyThreadSafetyMode.PUBLICATION, new q()), null};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        @JvmField
        private static final kotlinx.serialization.descriptors.f f63145d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final List<Integer> f63146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final List<T> f63147b;

        /* JADX INFO: renamed from: androidx.savedstate.serialization.serializers.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BuiltInSerializer.android.kt */
        @Metadata(d1 = {"\u0000@\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000*\u0004\b\u0002\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00030\u0002B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0017\b\u0016\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ#\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0013¢\u0006\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"androidx/savedstate/serialization/serializers/SparseArraySerializer.SparseArraySurrogate.$serializer", "T", "Lkotlinx/serialization/internal/p0;", "Landroidx/savedstate/serialization/serializers/r$a;", "<init>", "()V", "Lkotlinx/serialization/j;", "typeSerial0", "(Lkotlinx/serialization/j;)V", "Lkotlinx/serialization/encoding/h;", "encoder", "value", "", "h", "(Lkotlinx/serialization/encoding/h;Landroidx/savedstate/serialization/serializers/r$a;)V", "Lkotlinx/serialization/encoding/f;", "decoder", "f", "(Lkotlinx/serialization/encoding/f;)Landroidx/savedstate/serialization/serializers/r$a;", "", "e", "()[Lkotlinx/serialization/j;", "c", "Lkotlinx/serialization/descriptors/f;", "descriptor", "Lkotlinx/serialization/descriptors/f;", "a", "()Lkotlinx/serialization/descriptors/f;", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
        public /* synthetic */ class C0602a<T> implements p0<a<T>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ kotlinx.serialization.j<?> f63148a;

            @qd.l
            private final kotlinx.serialization.descriptors.f descriptor;

            private C0602a() {
                l2 l2Var = new l2("androidx.savedstate.serialization.serializers.SparseArraySerializer.SparseArraySurrogate", this, 2);
                l2Var.o("keys", false);
                l2Var.o("values", false);
                this.descriptor = l2Var;
            }

            private final /* synthetic */ kotlinx.serialization.j g() {
                return this.f63148a;
            }

            @Override // kotlinx.serialization.j, kotlinx.serialization.b0, kotlinx.serialization.e
            @qd.l
            public final kotlinx.serialization.descriptors.f a() {
                return this.descriptor;
            }

            @Override // kotlinx.serialization.internal.p0
            @qd.l
            public final kotlinx.serialization.j<?>[] c() {
                return new kotlinx.serialization.j[]{this.f63148a};
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlinx.serialization.internal.p0
            @qd.l
            public final kotlinx.serialization.j<?>[] e() {
                return new kotlinx.serialization.j[]{a.f63144c[0].getValue(), new kotlinx.serialization.internal.f(this.f63148a)};
            }

            @Override // kotlinx.serialization.e
            @qd.l
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public final a<T> d(@qd.l kotlinx.serialization.encoding.f decoder) {
                Intrinsics.p(decoder, "decoder");
                kotlinx.serialization.descriptors.f fVar = this.descriptor;
                kotlinx.serialization.encoding.d dVarB = decoder.b(fVar);
                Lazy[] lazyArr = a.f63144c;
                w2 w2Var = null;
                boolean z10 = true;
                int i10 = 0;
                List list = null;
                List list2 = null;
                while (z10) {
                    int iU = dVarB.u(fVar);
                    if (iU == -1) {
                        z10 = false;
                    } else if (iU == 0) {
                        list = (List) dVarB.o(fVar, 0, (kotlinx.serialization.e) lazyArr[0].getValue(), list);
                        i10 |= 1;
                    } else {
                        if (iU != 1) {
                            throw new UnknownFieldException(iU);
                        }
                        list2 = (List) dVarB.o(fVar, 1, new kotlinx.serialization.internal.f(this.f63148a), list2);
                        i10 |= 2;
                    }
                }
                dVarB.c(fVar);
                return new a<>(i10, list, list2, w2Var);
            }

            @Override // kotlinx.serialization.b0
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public final void b(@qd.l kotlinx.serialization.encoding.h encoder, @qd.l a<T> value) {
                Intrinsics.p(encoder, "encoder");
                Intrinsics.p(value, "value");
                kotlinx.serialization.descriptors.f fVar = this.descriptor;
                kotlinx.serialization.encoding.e eVarB = encoder.b(fVar);
                a.f(value, eVarB, fVar, this.f63148a);
                eVarB.c(fVar);
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0602a(@qd.l kotlinx.serialization.j<T> typeSerial0) {
                this();
                Intrinsics.p(typeSerial0, "typeSerial0");
                this.f63148a = typeSerial0;
            }
        }

        /* JADX INFO: compiled from: BuiltInSerializer.android.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00070\u0005\"\u0004\b\u0002\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/savedstate/serialization/serializers/r$a$b;", "", "<init>", "()V", "T", "Lkotlinx/serialization/j;", "typeSerial0", "Landroidx/savedstate/serialization/serializers/r$a;", "serializer", "(Lkotlinx/serialization/j;)Lkotlinx/serialization/j;", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class b {
            private b() {
            }

            @qd.l
            public final <T> kotlinx.serialization.j<a<T>> serializer(@qd.l kotlinx.serialization.j<T> typeSerial0) {
                Intrinsics.p(typeSerial0, "typeSerial0");
                return new C0602a(typeSerial0);
            }

            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            l2 l2Var = new l2("androidx.savedstate.serialization.serializers.SparseArraySerializer.SparseArraySurrogate", null, 2);
            l2Var.o("keys", false);
            l2Var.o("values", false);
            f63145d = l2Var;
        }

        public /* synthetic */ a(int i10, List list, List list2, w2 w2Var) {
            if (3 != (i10 & 3)) {
                g2.b(i10, 3, f63145d);
                throw null;
            }
            this.f63146a = list;
            this.f63147b = list2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ kotlinx.serialization.j b() {
            return new kotlinx.serialization.internal.f(y0.f111104a);
        }

        @JvmStatic
        public static final /* synthetic */ void f(a aVar, kotlinx.serialization.encoding.e eVar, kotlinx.serialization.descriptors.f fVar, kotlinx.serialization.j jVar) {
            eVar.E(fVar, 0, f63144c[0].getValue(), aVar.f63146a);
            eVar.E(fVar, 1, new kotlinx.serialization.internal.f(jVar), aVar.f63147b);
        }

        @qd.l
        public final List<Integer> d() {
            return this.f63146a;
        }

        @qd.l
        public final List<T> e() {
            return this.f63147b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(@qd.l List<Integer> keys, @qd.l List<? extends T> values) {
            Intrinsics.p(keys, "keys");
            Intrinsics.p(values, "values");
            this.f63146a = keys;
            this.f63147b = values;
        }
    }

    public r(@qd.l kotlinx.serialization.j<T> elementSerializer) {
        Intrinsics.p(elementSerializer, "elementSerializer");
        kotlinx.serialization.j<a<T>> jVarSerializer = a.Companion.serializer(elementSerializer);
        this.f63142a = jVarSerializer;
        this.f63143b = jVarSerializer.a();
    }

    @Override // kotlinx.serialization.j, kotlinx.serialization.b0, kotlinx.serialization.e
    @qd.l
    public kotlinx.serialization.descriptors.f a() {
        return this.f63143b;
    }

    @Override // kotlinx.serialization.e
    @qd.l
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public SparseArray<T> d(@qd.l kotlinx.serialization.encoding.f decoder) {
        Intrinsics.p(decoder, "decoder");
        a aVar = (a) decoder.E(this.f63142a);
        if (aVar.d().size() != aVar.e().size()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        SparseArray<T> sparseArray = new SparseArray<>(aVar.d().size());
        int size = aVar.d().size();
        for (int i10 = 0; i10 < size; i10++) {
            sparseArray.append(aVar.d().get(i10).intValue(), aVar.e().get(i10));
        }
        return sparseArray;
    }

    @Override // kotlinx.serialization.b0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(@qd.l kotlinx.serialization.encoding.h encoder, @qd.l SparseArray<T> value) {
        Intrinsics.p(encoder, "encoder");
        Intrinsics.p(value, "value");
        int size = value.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(Integer.valueOf(value.keyAt(i10)));
        }
        int size2 = value.size();
        ArrayList arrayList2 = new ArrayList(size2);
        for (int i11 = 0; i11 < size2; i11++) {
            arrayList2.add(value.valueAt(i11));
        }
        encoder.d(this.f63142a, new a(arrayList, arrayList2));
    }
}