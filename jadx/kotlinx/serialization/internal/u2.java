package kotlinx.serialization.internal;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\n\b\u0001\u0010\u0003*\u0004\u0018\u00018\u00002*\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u00070\u0004B#\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011*\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u0007H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u000e*\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u0007H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005*\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u0007H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u0007*\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001e\u001a\u00020\u001d*\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u00072\u0006\u0010\u001c\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ3\u0010\"\u001a\u00020\u001d*\u0012\u0012\u0004\u0012\u00028\u00010\u0006j\b\u0012\u0004\u0012\u00028\u0001`\u00072\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00028\u0001H\u0014¢\u0006\u0004\b\"\u0010#R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010+\u001a\u00020&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lkotlinx/serialization/internal/u2;", "", "ElementKlass", "Element", "Lkotlinx/serialization/internal/x;", "", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Lkotlin/reflect/KClass;", "kClass", "Lkotlinx/serialization/j;", "eSerializer", "<init>", "(Lkotlin/reflect/KClass;Lkotlinx/serialization/j;)V", "", "x", "([Ljava/lang/Object;)I", "", "w", "([Ljava/lang/Object;)Ljava/util/Iterator;", "t", "()Ljava/util/ArrayList;", "u", "(Ljava/util/ArrayList;)I", "A", "(Ljava/util/ArrayList;)[Ljava/lang/Object;", "z", "([Ljava/lang/Object;)Ljava/util/ArrayList;", "size", "", "v", "(Ljava/util/ArrayList;I)V", "index", "element", "y", "(Ljava/util/ArrayList;ILjava/lang/Object;)V", "b", "Lkotlin/reflect/KClass;", "Lkotlinx/serialization/descriptors/f;", "c", "Lkotlinx/serialization/descriptors/f;", "a", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
public final class u2<ElementKlass, Element extends ElementKlass> extends x<Element, Element[], ArrayList<Element>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final KClass<ElementKlass> f111074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.descriptors.f f111075c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2(@qd.l KClass<ElementKlass> kClass, @qd.l kotlinx.serialization.j<Element> eSerializer) {
        super(eSerializer, null);
        Intrinsics.p(kClass, "kClass");
        Intrinsics.p(eSerializer, "eSerializer");
        this.f111074b = kClass;
        this.f111075c = new d(eSerializer.a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.a
    @qd.l
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public Element[] q(@qd.l ArrayList<Element> arrayList) {
        Intrinsics.p(arrayList, "<this>");
        return (Element[]) e2.u(arrayList, this.f111074b);
    }

    @Override // kotlinx.serialization.internal.x, kotlinx.serialization.j, kotlinx.serialization.b0, kotlinx.serialization.e
    @qd.l
    public kotlinx.serialization.descriptors.f a() {
        return this.f111075c;
    }

    @Override // kotlinx.serialization.internal.a
    public Object f() {
        return new ArrayList();
    }

    @qd.l
    protected ArrayList<Element> t() {
        return new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.a
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public int g(@qd.l ArrayList<Element> arrayList) {
        Intrinsics.p(arrayList, "<this>");
        return arrayList.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void h(@qd.l ArrayList<Element> arrayList, int i10) {
        Intrinsics.p(arrayList, "<this>");
        arrayList.ensureCapacity(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.a
    @qd.l
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public Iterator<Element> i(@qd.l Element[] elementArr) {
        Intrinsics.p(elementArr, "<this>");
        return ArrayIteratorKt.a(elementArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.a
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public int j(@qd.l Element[] elementArr) {
        Intrinsics.p(elementArr, "<this>");
        return elementArr.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.x
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void s(@qd.l ArrayList<Element> arrayList, int i10, Element element) {
        Intrinsics.p(arrayList, "<this>");
        arrayList.add(i10, element);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.a
    @qd.l
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public ArrayList<Element> p(@qd.l Element[] elementArr) {
        Intrinsics.p(elementArr, "<this>");
        return new ArrayList<>(ArraysKt.t(elementArr));
    }
}