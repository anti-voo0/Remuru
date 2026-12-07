package androidx.compose.ui.text.platform;

import android.content.Context;
import android.graphics.Typeface;
import androidx.collection.h3;
import androidx.collection.i3;
import androidx.collection.r2;
import androidx.collection.s2;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.text.font.k0;
import androidx.compose.ui.text.font.o0;
import androidx.compose.ui.text.font.p0;
import androidx.compose.ui.text.font.q0;
import androidx.compose.ui.text.font.t0;
import androidx.compose.ui.text.font.v0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidFontListTypeface.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00182\u00020\u0001:\u0001\u0016B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0018\u00010\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00130\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0016\u0010!¨\u0006\""}, d2 = {"Landroidx/compose/ui/text/platform/c;", "Landroidx/compose/ui/text/platform/q;", "Landroidx/compose/ui/text/font/k0;", "fontFamily", "Landroid/content/Context;", "context", "", "Lkotlin/Pair;", "Landroidx/compose/ui/text/font/v0;", "Landroidx/compose/ui/text/font/q0;", "necessaryStyles", "Landroidx/compose/ui/text/font/p0;", "fontMatcher", "<init>", "(Landroidx/compose/ui/text/font/k0;Landroid/content/Context;Ljava/util/List;Landroidx/compose/ui/text/font/p0;)V", "fontWeight", "fontStyle", "Landroidx/compose/ui/text/font/r0;", "synthesis", "Landroid/graphics/Typeface;", "b", "(Landroidx/compose/ui/text/font/v0;II)Landroid/graphics/Typeface;", "a", "Landroidx/compose/ui/text/font/p0;", "d", "()Landroidx/compose/ui/text/font/p0;", "Landroidx/collection/h3;", "Landroidx/compose/ui/text/font/x;", "Landroidx/collection/h3;", "loadedTypefaces", "Landroidx/compose/ui/text/font/y;", "c", "Landroidx/compose/ui/text/font/y;", "()Landroidx/compose/ui/text/font/y;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@Deprecated(message = "This is not supported after downloadable fonts.")
@SourceDebugExtension({"SMAP\nAndroidFontListTypeface.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidFontListTypeface.android.kt\nandroidx/compose/ui/text/platform/AndroidFontListTypeface\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,175:1\n231#2,2:176\n35#2,5:178\n233#2:183\n151#2,2:184\n35#2,5:186\n153#2:191\n483#2,3:192\n35#2,3:195\n486#2,3:198\n39#2:201\n489#2:202\n35#2,5:207\n81#3,4:203\n99#3,5:236\n99#3,5:241\n365#4,3:212\n329#4,6:215\n339#4,3:222\n342#4,9:226\n368#4:235\n1399#5:221\n1270#5:225\n*S KotlinDebug\n*F\n+ 1 AndroidFontListTypeface.android.kt\nandroidx/compose/ui/text/platform/AndroidFontListTypeface\n*L\n68#1:176,2\n68#1:178,5\n68#1:183\n71#1:184,2\n71#1:186,5\n71#1:191\n75#1:192,3\n75#1:195,3\n75#1:198,3\n75#1:201\n75#1:202\n80#1:207,5\n77#1:203,4\n101#1:236,5\n104#1:241,5\n99#1:212,3\n99#1:215,6\n99#1:222,3\n99#1:226,9\n99#1:235\n99#1:221\n99#1:225\n*E\n"})
public final class c implements q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f36910e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final p0 f36912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final h3<androidx.compose.ui.text.font.x, Typeface> f36913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.font.y f36914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final a f36909d = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final p0 f36911f = new p0();

    /* JADX INFO: compiled from: AndroidFontListTypeface.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/text/platform/c$a;", "", "<init>", "()V", "Landroidx/compose/ui/text/font/p0;", "fontMatcher", "Landroidx/compose/ui/text/font/p0;", "a", "()Landroidx/compose/ui/text/font/p0;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a {
        private a() {
        }

        @qd.l
        public final p0 a() {
            return c.f36911f;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public c(@qd.l k0 k0Var, @qd.l Context context, @qd.m List<Pair<v0, q0>> list, @qd.l p0 p0Var) {
        ArrayList arrayList;
        this.f36912a = p0Var;
        List listX = k0Var.x();
        ArrayList arrayList2 = new ArrayList(listX.size());
        int size = listX.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = listX.get(i10);
            int iC = ((androidx.compose.ui.text.font.x) obj).c();
            o0.f36495b.getClass();
            if (iC == o0.f36496c) {
                arrayList2.add(obj);
            }
        }
        if (list != null) {
            ArrayList arrayList3 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i11 = 0; i11 < size2; i11++) {
                Pair<v0, q0> pair = list.get(i11);
                arrayList3.add((androidx.compose.ui.text.font.x) CollectionsKt.L2(this.f36912a.e(arrayList2, pair.a(), pair.b().j())));
            }
            List listF = androidx.compose.ui.util.e.f(arrayList3);
            ArrayList arrayList4 = (ArrayList) listF;
            s2 s2Var = new s2(arrayList4.size());
            arrayList = new ArrayList(arrayList4.size());
            int size3 = listF.size();
            for (int i12 = 0; i12 < size3; i12++) {
                Object obj2 = arrayList4.get(i12);
                if (s2Var.C((androidx.compose.ui.text.font.x) obj2)) {
                    arrayList.add(obj2);
                }
            }
        } else {
            arrayList = null;
        }
        arrayList2 = arrayList != null ? arrayList : arrayList2;
        if (arrayList2.isEmpty()) {
            z0.a.g("Could not match font");
        }
        r2 r2VarU = i3.u();
        int size4 = arrayList2.size();
        for (int i13 = 0; i13 < size4; i13++) {
            androidx.compose.ui.text.font.x xVar = (androidx.compose.ui.text.font.x) arrayList2.get(i13);
            try {
                r2VarU.q0(xVar, r.f36955a.b(context, xVar));
            } catch (Exception unused) {
                z0.a.g("Cannot create Typeface from " + xVar);
            }
        }
        this.f36913b = r2VarU;
        this.f36914c = k0Var;
    }

    @Override // androidx.compose.ui.text.font.o1
    @qd.l
    public androidx.compose.ui.text.font.y a() {
        return this.f36914c;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    @Override // androidx.compose.ui.text.platform.q
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Typeface b(@qd.l v0 v0Var, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        h3<androidx.compose.ui.text.font.x, Typeface> h3Var = this.f36913b;
        Object[] objArr = h3Var.f6001b;
        long[] jArr = h3Var.f6000a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i12 = 0;
            while (true) {
                long j10 = jArr[i12];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8 - ((~(i12 - length)) >>> 31);
                    for (int i14 = 0; i14 < i13; i14++) {
                        if ((255 & j10) < 128) {
                            arrayList.add((androidx.compose.ui.text.font.x) objArr[(i12 << 3) + i14]);
                        }
                        j10 >>= 8;
                    }
                    if (i13 != 8) {
                        break;
                    }
                    if (i12 == length) {
                        break;
                    }
                    i12++;
                }
            }
        }
        androidx.compose.ui.text.font.x xVar = (androidx.compose.ui.text.font.x) CollectionsKt.L2(this.f36912a.e(arrayList, v0Var, i10));
        if (xVar == null) {
            z0.a.h("Could not load font");
            throw new KotlinNothingValueException();
        }
        Typeface typeface = (Typeface) this.f36913b.p(xVar);
        if (typeface == null) {
            z0.a.h("Could not load typeface");
            throw new KotlinNothingValueException();
        }
        Object objA = t0.a(i11, typeface, xVar, v0Var, i10);
        Intrinsics.n(objA, "null cannot be cast to non-null type android.graphics.Typeface");
        return (Typeface) objA;
    }

    @qd.l
    public final p0 d() {
        return this.f36912a;
    }

    public /* synthetic */ c(k0 k0Var, Context context, List list, p0 p0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(k0Var, context, (i10 & 4) != 0 ? null : list, (i10 & 8) != 0 ? f36911f : p0Var);
    }
}