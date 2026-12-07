package com.airbnb.lottie.compose;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PointF;
import android.graphics.Typeface;
import androidx.compose.runtime.internal.y0;
import com.airbnb.lottie.compose.o;
import com.airbnb.lottie.w0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LottieDynamicProperties.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001BÁ\u0001\b\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00030\u0002\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00030\u0002\u0012\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00030\u0002\u0012\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u0002\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\u00030\u0002\u0012\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00030\u0002\u0012\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00030\u0002\u0012\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00030\u0002¢\u0006\u0004\b\u0016\u0010\u0017B\u001b\b\u0016\u0012\u0010\u0010\u0018\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002¢\u0006\u0004\b\u0016\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001f\u0010\u001eR \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010 R \u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R \u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R \u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010 R \u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010 R$\u0010\u000f\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010 R \u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010 R \u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010 R \u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010 ¨\u0006("}, d2 = {"Lcom/airbnb/lottie/compose/n;", "", "", "Lcom/airbnb/lottie/compose/p;", "", "intProperties", "Landroid/graphics/PointF;", "pointFProperties", "", "floatProperties", "Lcom/airbnb/lottie/value/k;", "scaleProperties", "Landroid/graphics/ColorFilter;", "colorFilterProperties", "", "intArrayProperties", "Landroid/graphics/Typeface;", "typefaceProperties", "Landroid/graphics/Bitmap;", "bitmapProperties", "", "charSequenceProperties", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "properties", "(Ljava/util/List;)V", "Lcom/airbnb/lottie/w0;", "drawable", "", "a", "(Lcom/airbnb/lottie/w0;)V", "b", "Ljava/util/List;", "c", "d", "e", "f", "g", "h", "i", "lottie-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLottieDynamicProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LottieDynamicProperties.kt\ncom/airbnb/lottie/compose/LottieDynamicProperties\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,184:1\n766#2:185\n857#2,2:186\n766#2:188\n857#2,2:189\n766#2:191\n857#2,2:192\n766#2:194\n857#2,2:195\n766#2:197\n857#2,2:198\n766#2:200\n857#2,2:201\n766#2:203\n857#2,2:204\n766#2:206\n857#2,2:207\n766#2:209\n857#2,2:210\n1855#2,2:212\n1855#2,2:214\n1855#2,2:216\n1855#2,2:218\n1855#2,2:220\n1855#2,2:222\n1855#2,2:224\n1855#2,2:226\n1855#2,2:228\n1855#2,2:230\n1855#2,2:232\n1855#2,2:234\n1855#2,2:236\n1855#2,2:238\n1855#2,2:240\n1855#2,2:242\n1855#2,2:244\n1855#2,2:246\n*S KotlinDebug\n*F\n+ 1 LottieDynamicProperties.kt\ncom/airbnb/lottie/compose/LottieDynamicProperties\n*L\n108#1:185\n108#1:186,2\n109#1:188\n109#1:189,2\n110#1:191\n110#1:192,2\n111#1:194\n111#1:195,2\n112#1:197\n112#1:198,2\n113#1:200\n113#1:201,2\n114#1:203\n114#1:204,2\n115#1:206\n115#1:207,2\n116#1:209\n116#1:210,2\n120#1:212,2\n123#1:214,2\n126#1:216,2\n129#1:218,2\n132#1:220,2\n135#1:222,2\n138#1:224,2\n141#1:226,2\n144#1:228,2\n150#1:230,2\n153#1:232,2\n156#1:234,2\n159#1:236,2\n162#1:238,2\n165#1:240,2\n168#1:242,2\n171#1:244,2\n174#1:246,2\n*E\n"})
public final class n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f70184j = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<p<Integer>> f70185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final List<p<PointF>> f70186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<p<Float>> f70187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final List<p<com.airbnb.lottie.value.k>> f70188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final List<p<ColorFilter>> f70189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final List<p<Object[]>> f70190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final List<p<Typeface>> f70191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final List<p<Bitmap>> f70192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final List<p<CharSequence>> f70193i;

    public n(@qd.l List<p<Integer>> intProperties, @qd.l List<p<PointF>> pointFProperties, @qd.l List<p<Float>> floatProperties, @qd.l List<p<com.airbnb.lottie.value.k>> scaleProperties, @qd.l List<p<ColorFilter>> colorFilterProperties, @qd.l List<p<Object[]>> intArrayProperties, @qd.l List<p<Typeface>> typefaceProperties, @qd.l List<p<Bitmap>> bitmapProperties, @qd.l List<p<CharSequence>> charSequenceProperties) {
        Intrinsics.p(intProperties, "intProperties");
        Intrinsics.p(pointFProperties, "pointFProperties");
        Intrinsics.p(floatProperties, "floatProperties");
        Intrinsics.p(scaleProperties, "scaleProperties");
        Intrinsics.p(colorFilterProperties, "colorFilterProperties");
        Intrinsics.p(intArrayProperties, "intArrayProperties");
        Intrinsics.p(typefaceProperties, "typefaceProperties");
        Intrinsics.p(bitmapProperties, "bitmapProperties");
        Intrinsics.p(charSequenceProperties, "charSequenceProperties");
        this.f70185a = intProperties;
        this.f70186b = pointFProperties;
        this.f70187c = floatProperties;
        this.f70188d = scaleProperties;
        this.f70189e = colorFilterProperties;
        this.f70190f = intArrayProperties;
        this.f70191g = typefaceProperties;
        this.f70192h = bitmapProperties;
        this.f70193i = charSequenceProperties;
    }

    public final void a(@qd.l w0 drawable) {
        Intrinsics.p(drawable, "drawable");
        Iterator<T> it = this.f70185a.iterator();
        while (it.hasNext()) {
            p pVar = (p) it.next();
            drawable.x(pVar.b(), pVar.c(), new o.b(pVar.a()));
        }
        Iterator<T> it2 = this.f70186b.iterator();
        while (it2.hasNext()) {
            p pVar2 = (p) it2.next();
            drawable.x(pVar2.b(), pVar2.c(), new o.b(pVar2.a()));
        }
        Iterator<T> it3 = this.f70187c.iterator();
        while (it3.hasNext()) {
            p pVar3 = (p) it3.next();
            drawable.x(pVar3.b(), pVar3.c(), new o.b(pVar3.a()));
        }
        Iterator<T> it4 = this.f70188d.iterator();
        while (it4.hasNext()) {
            p pVar4 = (p) it4.next();
            drawable.x(pVar4.b(), pVar4.c(), new o.b(pVar4.a()));
        }
        Iterator<T> it5 = this.f70189e.iterator();
        while (it5.hasNext()) {
            p pVar5 = (p) it5.next();
            drawable.x(pVar5.b(), pVar5.c(), new o.b(pVar5.a()));
        }
        Iterator<T> it6 = this.f70190f.iterator();
        while (it6.hasNext()) {
            p pVar6 = (p) it6.next();
            drawable.x(pVar6.b(), pVar6.c(), new o.b(pVar6.a()));
        }
        Iterator<T> it7 = this.f70191g.iterator();
        while (it7.hasNext()) {
            p pVar7 = (p) it7.next();
            drawable.x(pVar7.b(), pVar7.c(), new o.b(pVar7.a()));
        }
        Iterator<T> it8 = this.f70192h.iterator();
        while (it8.hasNext()) {
            p pVar8 = (p) it8.next();
            drawable.x(pVar8.b(), pVar8.c(), new o.b(pVar8.a()));
        }
        Iterator<T> it9 = this.f70193i.iterator();
        while (it9.hasNext()) {
            p pVar9 = (p) it9.next();
            drawable.x(pVar9.b(), pVar9.c(), new o.b(pVar9.a()));
        }
    }

    public final void b(@qd.l w0 drawable) {
        Intrinsics.p(drawable, "drawable");
        Iterator<T> it = this.f70185a.iterator();
        while (it.hasNext()) {
            p pVar = (p) it.next();
            drawable.x(pVar.b(), pVar.c(), null);
        }
        Iterator<T> it2 = this.f70186b.iterator();
        while (it2.hasNext()) {
            p pVar2 = (p) it2.next();
            drawable.x(pVar2.b(), pVar2.c(), null);
        }
        Iterator<T> it3 = this.f70187c.iterator();
        while (it3.hasNext()) {
            p pVar3 = (p) it3.next();
            drawable.x(pVar3.b(), pVar3.c(), null);
        }
        Iterator<T> it4 = this.f70188d.iterator();
        while (it4.hasNext()) {
            p pVar4 = (p) it4.next();
            drawable.x(pVar4.b(), pVar4.c(), null);
        }
        Iterator<T> it5 = this.f70189e.iterator();
        while (it5.hasNext()) {
            p pVar5 = (p) it5.next();
            drawable.x(pVar5.b(), pVar5.c(), null);
        }
        Iterator<T> it6 = this.f70190f.iterator();
        while (it6.hasNext()) {
            p pVar6 = (p) it6.next();
            drawable.x(pVar6.b(), pVar6.c(), null);
        }
        Iterator<T> it7 = this.f70191g.iterator();
        while (it7.hasNext()) {
            p pVar7 = (p) it7.next();
            drawable.x(pVar7.b(), pVar7.c(), null);
        }
        Iterator<T> it8 = this.f70192h.iterator();
        while (it8.hasNext()) {
            p pVar8 = (p) it8.next();
            drawable.x(pVar8.b(), pVar8.c(), null);
        }
        Iterator<T> it9 = this.f70193i.iterator();
        while (it9.hasNext()) {
            p pVar9 = (p) it9.next();
            drawable.x(pVar9.b(), pVar9.c(), null);
        }
    }

    public n(@qd.l List<? extends p<?>> properties) {
        Intrinsics.p(properties, "properties");
        List<? extends p<?>> list = properties;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((p) obj).c() instanceof Integer) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((p) obj2).c() instanceof PointF) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            if (((p) obj3).c() instanceof Float) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : list) {
            if (((p) obj4).c() instanceof com.airbnb.lottie.value.k) {
                arrayList4.add(obj4);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj5 : list) {
            if (((p) obj5).c() instanceof ColorFilter) {
                arrayList5.add(obj5);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj6 : list) {
            if (((p) obj6).c() instanceof Object[]) {
                arrayList6.add(obj6);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj7 : list) {
            if (((p) obj7).c() instanceof Typeface) {
                arrayList7.add(obj7);
            }
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj8 : list) {
            if (((p) obj8).c() instanceof Bitmap) {
                arrayList8.add(obj8);
            }
        }
        ArrayList arrayList9 = new ArrayList();
        for (Object obj9 : list) {
            if (((p) obj9).c() instanceof CharSequence) {
                arrayList9.add(obj9);
            }
        }
        this(arrayList, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6, arrayList7, arrayList8, arrayList9);
    }
}