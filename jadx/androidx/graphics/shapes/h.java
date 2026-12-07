package androidx.graphics.shapes;

import androidx.graphics.shapes.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.AbstractMutableList;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: FeatureMapping.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a3\u0010\u0006\u001a\u00020\u00052\u0010\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u00010\u0000j\u0002`\u00022\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00010\u0000j\u0002`\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a=\u0010\u000e\u001a\f\u0012\u0004\u0012\u00020\u00010\u0000j\u0002`\u00022\u0010\u0010\t\u001a\f\u0012\u0004\u0012\u00020\u00010\u0000j\u0002`\u00022\u0010\u0010\n\u001a\f\u0012\u0004\u0012\u00020\u00010\u0000j\u0002`\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011*\u0018\b\u0000\u0010\u0013\"\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0012\u0004\u0012\u00020\u00010\u0000¨\u0006\u0014"}, d2 = {"", "Landroidx/graphics/shapes/u;", "Landroidx/graphics/shapes/MeasuredFeatures;", "features1", "features2", "Landroidx/graphics/shapes/f;", "c", "(Ljava/util/List;Ljava/util/List;)Landroidx/graphics/shapes/f;", "Landroidx/graphics/shapes/g;", "f1", "f2", "", "b", "(Landroidx/graphics/shapes/g;Landroidx/graphics/shapes/g;)F", "a", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "", "Ljava/lang/String;", "LOG_TAG", "MeasuredFeatures", "graphics-shapes_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFeatureMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeatureMapping.kt\nandroidx/graphics/shapes/FeatureMappingKt\n+ 2 Utils.kt\nandroidx/graphics/shapes/Utils\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n108#2,4:132\n108#2,4:138\n108#2,4:142\n37#3,2:136\n2310#4,14:146\n2310#4,14:161\n1#5:160\n*S KotlinDebug\n*F\n+ 1 FeatureMapping.kt\nandroidx/graphics/shapes/FeatureMappingKt\n*L\n65#1:132,4\n67#1:138,4\n90#1:142,4\n66#1:136,2\n111#1:146,14\n123#1:161,14\n*E\n"})
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f46512a = "FeatureMapping";

    /* JADX INFO: compiled from: FeatureMapping.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Pair;", "", "it", "", "d", "(Lkotlin/Pair;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 8, 0})
    static final class a extends Lambda implements Function1<Pair<? extends Float, ? extends Float>, CharSequence> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f46513b = new a(1);

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @qd.l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(@qd.l Pair<Float, Float> it) {
            Intrinsics.p(it, "it");
            return it.e().floatValue() + " -> " + it.f().floatValue();
        }
    }

    /* JADX INFO: compiled from: FeatureMapping.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "i", "", "d", "(I)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 8, 0})
    static final class b extends Lambda implements Function1<Integer, CharSequence> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f46514b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f46515c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(f fVar, int i10) {
            super(1);
            this.f46514b = fVar;
            this.f46515c = i10;
        }

        @qd.l
        public final CharSequence d(int i10) {
            return k.a(this.f46514b.a(i10 / this.f46515c));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ CharSequence invoke(Integer num) {
            return d(num.intValue());
        }
    }

    /* JADX INFO: compiled from: FeatureMapping.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "i", "", "d", "(I)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 8, 0})
    static final class c extends Lambda implements Function1<Integer, CharSequence> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f46516b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f46517c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(f fVar, int i10) {
            super(1);
            this.f46516b = fVar;
            this.f46517c = i10;
        }

        @qd.l
        public final CharSequence d(int i10) {
            return k.a(this.f46516b.b(i10 / this.f46517c));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ CharSequence invoke(Integer num) {
            return d(num.intValue());
        }
    }

    @qd.l
    public static final List<u> a(@qd.l List<u> f12, @qd.l List<u> f22) {
        Intrinsics.p(f12, "f1");
        Intrinsics.p(f22, "f2");
        Iterator<Integer> it = CollectionsKt.K(f22).iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        IntIterator intIterator = (IntIterator) it;
        int iB = intIterator.b();
        if (it.hasNext()) {
            float fB = b(f12.get(0).e(), f22.get(iB).e());
            do {
                int iB2 = intIterator.b();
                float fB2 = b(f12.get(0).e(), f22.get(iB2).e());
                if (Float.compare(fB, fB2) > 0) {
                    iB = iB2;
                    fB = fB2;
                }
            } while (it.hasNext());
        }
        int size = f12.size();
        int size2 = f22.size();
        List<u> listU = CollectionsKt.U(f22.get(iB));
        int i10 = iB;
        for (int i11 = 1; i11 < size; i11++) {
            int i12 = iB - (size - i11);
            if (i12 <= i10) {
                i12 += size2;
            }
            Iterator<Integer> it2 = new IntRange(i10 + 1, i12, 1).iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            IntIterator intIterator2 = (IntIterator) it2;
            int iB3 = intIterator2.b();
            if (it2.hasNext()) {
                float fB3 = b(f12.get(i11).e(), f22.get(iB3 % size2).e());
                do {
                    int iB4 = intIterator2.b();
                    float fB4 = b(f12.get(i11).e(), f22.get(iB4 % size2).e());
                    if (Float.compare(fB3, fB4) > 0) {
                        iB3 = iB4;
                        fB3 = fB4;
                    }
                } while (it2.hasNext());
            }
            i10 = iB3;
            ((ArrayList) listU).add(f22.get(i10 % size2));
        }
        return listU;
    }

    public static final float b(@qd.l g f12, @qd.l g f22) {
        Intrinsics.p(f12, "f1");
        Intrinsics.p(f22, "f2");
        if ((f12 instanceof g.a) && (f22 instanceof g.a) && ((g.a) f12).c() != ((g.a) f22).c()) {
            return Float.MAX_VALUE;
        }
        float fH = (((d) CollectionsKt.u3(f12.a())).h() + ((d) CollectionsKt.G2(f12.a())).f()) / 2.0f;
        float fI = (((d) CollectionsKt.u3(f12.a())).i() + ((d) CollectionsKt.G2(f12.a())).g()) / 2.0f;
        float fH2 = (((d) CollectionsKt.u3(f22.a())).h() + ((d) CollectionsKt.G2(f22.a())).f()) / 2.0f;
        float f10 = fH - fH2;
        float fI2 = fI - ((((d) CollectionsKt.u3(f22.a())).i() + ((d) CollectionsKt.G2(f22.a())).g()) / 2.0f);
        return (fI2 * fI2) + (f10 * f10);
    }

    @qd.l
    public static final f c(@qd.l List<u> features1, @qd.l List<u> features2) {
        Intrinsics.p(features1, "features1");
        Intrinsics.p(features2, "features2");
        List listJ = CollectionsKt.j();
        int size = features1.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (features1.get(i10).e() instanceof g.a) {
                ((ListBuilder) listJ).add(features1.get(i10));
            }
        }
        List listB = CollectionsKt.b(listJ);
        List listJ2 = CollectionsKt.j();
        int size2 = features2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            if (features2.get(i11).e() instanceof g.a) {
                ((ListBuilder) listJ2).add(features2.get(i11));
            }
        }
        List listB2 = CollectionsKt.b(listJ2);
        Pair pair = ((AbstractMutableList) listB).b() > ((AbstractMutableList) listB2).b() ? new Pair(a(listB2, listB), listB2) : new Pair(listB, a(listB, listB2));
        List list = (List) pair.a();
        List list2 = (List) pair.b();
        List listJ3 = CollectionsKt.j();
        int size3 = list.size();
        for (int i12 = 0; i12 < size3 && i12 != list2.size(); i12++) {
            ((ListBuilder) listJ3).add(new Pair(Float.valueOf(((u) list.get(i12)).f()), Float.valueOf(((u) list2.get(i12)).f())));
        }
        Pair[] pairArr = (Pair[]) CollectionsKt.b(listJ3).toArray(new Pair[0]);
        return new f((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
    }
}