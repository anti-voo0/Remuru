package androidx.compose.ui.text.font;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FontMatcher.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJH\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0080\b¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0014\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/text/font/p0;", "", "<init>", "()V", "", "Landroidx/compose/ui/text/font/x;", "fontList", "Landroidx/compose/ui/text/font/v0;", "fontWeight", "Landroidx/compose/ui/text/font/q0;", "fontStyle", "e", "(Ljava/util/List;Landroidx/compose/ui/text/font/v0;I)Ljava/util/List;", "", "preferBelow", "minSearchRange", "maxSearchRange", "a", "(Ljava/util/List;Landroidx/compose/ui/text/font/v0;ZLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/v0;)Ljava/util/List;", "Landroidx/compose/ui/text/font/y;", "fontFamily", "c", "(Landroidx/compose/ui/text/font/y;Landroidx/compose/ui/text/font/v0;I)Ljava/util/List;", "Landroidx/compose/ui/text/font/k0;", "d", "(Landroidx/compose/ui/text/font/k0;Landroidx/compose/ui/text/font/v0;I)Ljava/util/List;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nFontMatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontMatcher.kt\nandroidx/compose/ui/text/font/FontMatcher\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n104#1,39:190\n104#1,39:237\n110#1,33:284\n110#1,33:325\n231#2,2:173\n35#2,5:175\n233#2:180\n231#2,2:181\n35#2,5:183\n233#2:188\n231#2,2:229\n35#2,5:231\n233#2:236\n231#2,2:276\n35#2,5:278\n233#2:283\n231#2,2:317\n35#2,5:319\n233#2:324\n231#2,2:358\n35#2,5:360\n233#2:365\n231#2,2:366\n35#2,5:368\n233#2:373\n231#2,2:374\n35#2,5:376\n233#2:381\n1#3:189\n*S KotlinDebug\n*F\n+ 1 FontMatcher.kt\nandroidx/compose/ui/text/font/FontMatcher\n*L\n65#1:190,39\n72#1:237,39\n82#1:284,33\n89#1:325,33\n46#1:173,2\n46#1:175,5\n46#1:180\n55#1:181,2\n55#1:183,5\n55#1:188\n65#1:229,2\n65#1:231,5\n65#1:236\n72#1:276,2\n72#1:278,5\n72#1:283\n82#1:317,2\n82#1:319,5\n82#1:324\n89#1:358,2\n89#1:360,5\n89#1:365\n142#1:366,2\n142#1:368,5\n142#1:373\n142#1:374,2\n142#1:376,5\n142#1:381\n*E\n"})
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f36501a = 0;

    public static /* synthetic */ List b(p0 p0Var, List list, v0 v0Var, boolean z10, v0 v0Var2, v0 v0Var3, int i10, Object obj) {
        v0 v0Var4 = null;
        if ((i10 & 4) != 0) {
            v0Var2 = null;
        }
        if ((i10 & 8) != 0) {
            v0Var3 = null;
        }
        int size = list.size();
        int i11 = 0;
        v0 v0Var5 = null;
        while (true) {
            if (i11 >= size) {
                break;
            }
            v0 v0VarB = ((x) list.get(i11)).b();
            if ((v0Var2 == null || v0VarB.compareTo(v0Var2) >= 0) && (v0Var3 == null || v0VarB.compareTo(v0Var3) <= 0)) {
                if (v0VarB.compareTo(v0Var) >= 0) {
                    if (v0VarB.compareTo(v0Var) <= 0) {
                        v0Var4 = v0VarB;
                        v0Var5 = v0Var4;
                        break;
                    }
                    if (v0Var5 == null || v0VarB.compareTo(v0Var5) < 0) {
                        v0Var5 = v0VarB;
                    }
                } else if (v0Var4 == null || v0VarB.compareTo(v0Var4) > 0) {
                    v0Var4 = v0VarB;
                }
            }
            i11++;
        }
        if (!z10 ? v0Var5 != null : v0Var4 == null) {
            v0Var4 = v0Var5;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        for (int i12 = 0; i12 < size2; i12++) {
            Object obj2 = list.get(i12);
            if (Intrinsics.g(((x) obj2).b(), v0Var4)) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    @qd.l
    public final List<x> a(@qd.l List<? extends x> list, @qd.l v0 v0Var, boolean z10, @qd.m v0 v0Var2, @qd.m v0 v0Var3) {
        int size = list.size();
        v0 v0Var4 = null;
        v0 v0Var5 = null;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                break;
            }
            v0 v0VarB = list.get(i10).b();
            if ((v0Var2 == null || v0VarB.compareTo(v0Var2) >= 0) && (v0Var3 == null || v0VarB.compareTo(v0Var3) <= 0)) {
                if (v0VarB.compareTo(v0Var) >= 0) {
                    if (v0VarB.compareTo(v0Var) <= 0) {
                        v0Var4 = v0VarB;
                        v0Var5 = v0Var4;
                        break;
                    }
                    if (v0Var5 == null || v0VarB.compareTo(v0Var5) < 0) {
                        v0Var5 = v0VarB;
                    }
                } else if (v0Var4 == null || v0VarB.compareTo(v0Var4) > 0) {
                    v0Var4 = v0VarB;
                }
            }
            i10++;
        }
        if (!z10 ? v0Var5 != null : v0Var4 == null) {
            v0Var4 = v0Var5;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        for (int i11 = 0; i11 < size2; i11++) {
            x xVar = list.get(i11);
            if (Intrinsics.g(xVar.b(), v0Var4)) {
                arrayList.add(xVar);
            }
        }
        return arrayList;
    }

    @qd.l
    public final List<x> c(@qd.l y yVar, @qd.l v0 v0Var, int i10) {
        if (yVar instanceof k0) {
            return d((k0) yVar, v0Var, i10);
        }
        throw new IllegalArgumentException("Only FontFamily instances that presents a list of Fonts can be used");
    }

    @qd.l
    public final List<x> d(@qd.l k0 k0Var, @qd.l v0 v0Var, int i10) {
        return e(k0Var.x(), v0Var, i10);
    }

    @qd.l
    public final List<x> e(@qd.l List<? extends x> list, @qd.l v0 v0Var, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        List<? extends x> list2 = list;
        int size = list2.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            x xVar = list.get(i12);
            x xVar2 = xVar;
            if (Intrinsics.g(xVar2.b(), v0Var) && xVar2.d() == i10) {
                arrayList.add(xVar);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        int size2 = list2.size();
        for (int i13 = 0; i13 < size2; i13++) {
            x xVar3 = list.get(i13);
            if (xVar3.d() == i10) {
                arrayList2.add(xVar3);
            }
        }
        if (!arrayList2.isEmpty()) {
            list = arrayList2;
        }
        List<? extends x> list3 = list;
        v0.f36556b.getClass();
        v0 v0Var2 = null;
        if (v0Var.compareTo(v0.f36561g) < 0) {
            List<? extends x> list4 = list3;
            int size3 = list4.size();
            v0 v0Var3 = null;
            int i14 = 0;
            while (true) {
                if (i14 >= size3) {
                    break;
                }
                v0 v0VarB = ((x) list3.get(i14)).b();
                if (v0VarB.compareTo(v0Var) >= 0) {
                    if (v0VarB.compareTo(v0Var) <= 0) {
                        v0Var2 = v0VarB;
                        v0Var3 = v0Var2;
                        break;
                    }
                    if (v0Var3 == null || v0VarB.compareTo(v0Var3) < 0) {
                        v0Var3 = v0VarB;
                    }
                } else if (v0Var2 == null || v0VarB.compareTo(v0Var2) > 0) {
                    v0Var2 = v0VarB;
                }
                i14++;
            }
            if (v0Var2 == null) {
                v0Var2 = v0Var3;
            }
            ArrayList arrayList3 = new ArrayList(list3.size());
            int size4 = list4.size();
            while (i11 < size4) {
                Object obj = list3.get(i11);
                if (Intrinsics.g(((x) obj).b(), v0Var2)) {
                    arrayList3.add(obj);
                }
                i11++;
            }
            return arrayList3;
        }
        if (v0Var.compareTo(v0.f36562h) > 0) {
            List<? extends x> list5 = list3;
            int size5 = list5.size();
            v0 v0Var4 = null;
            int i15 = 0;
            while (true) {
                if (i15 >= size5) {
                    break;
                }
                v0 v0VarB2 = ((x) list3.get(i15)).b();
                if (v0VarB2.compareTo(v0Var) >= 0) {
                    if (v0VarB2.compareTo(v0Var) <= 0) {
                        v0Var2 = v0VarB2;
                        v0Var4 = v0Var2;
                        break;
                    }
                    if (v0Var4 == null || v0VarB2.compareTo(v0Var4) < 0) {
                        v0Var4 = v0VarB2;
                    }
                } else if (v0Var2 == null || v0VarB2.compareTo(v0Var2) > 0) {
                    v0Var2 = v0VarB2;
                }
                i15++;
            }
            if (v0Var4 != null) {
                v0Var2 = v0Var4;
            }
            ArrayList arrayList4 = new ArrayList(list3.size());
            int size6 = list5.size();
            while (i11 < size6) {
                Object obj2 = list3.get(i11);
                if (Intrinsics.g(((x) obj2).b(), v0Var2)) {
                    arrayList4.add(obj2);
                }
                i11++;
            }
            return arrayList4;
        }
        v0 v0Var5 = v0.f36562h;
        List<? extends x> list6 = list3;
        int size7 = list6.size();
        v0 v0Var6 = null;
        v0 v0Var7 = null;
        int i16 = 0;
        while (true) {
            if (i16 >= size7) {
                break;
            }
            v0 v0VarB3 = ((x) list3.get(i16)).b();
            if (v0Var5 == null || v0VarB3.compareTo(v0Var5) <= 0) {
                if (v0VarB3.compareTo(v0Var) >= 0) {
                    if (v0VarB3.compareTo(v0Var) <= 0) {
                        v0Var6 = v0VarB3;
                        v0Var7 = v0Var6;
                        break;
                    }
                    if (v0Var7 == null || v0VarB3.compareTo(v0Var7) < 0) {
                        v0Var7 = v0VarB3;
                    }
                } else if (v0Var6 == null || v0VarB3.compareTo(v0Var6) > 0) {
                    v0Var6 = v0VarB3;
                }
            }
            i16++;
        }
        if (v0Var7 != null) {
            v0Var6 = v0Var7;
        }
        ArrayList arrayList5 = new ArrayList(list3.size());
        int size8 = list6.size();
        for (int i17 = 0; i17 < size8; i17++) {
            Object obj3 = list3.get(i17);
            if (Intrinsics.g(((x) obj3).b(), v0Var6)) {
                arrayList5.add(obj3);
            }
        }
        if (!arrayList5.isEmpty()) {
            return arrayList5;
        }
        v0.f36556b.getClass();
        v0 v0Var8 = v0.f36562h;
        int size9 = list6.size();
        v0 v0Var9 = null;
        int i18 = 0;
        while (true) {
            if (i18 >= size9) {
                break;
            }
            v0 v0VarB4 = ((x) list3.get(i18)).b();
            if (v0Var8 == null || v0VarB4.compareTo(v0Var8) >= 0) {
                if (v0VarB4.compareTo(v0Var) >= 0) {
                    if (v0VarB4.compareTo(v0Var) <= 0) {
                        v0Var2 = v0VarB4;
                        v0Var9 = v0Var2;
                        break;
                    }
                    if (v0Var9 == null || v0VarB4.compareTo(v0Var9) < 0) {
                        v0Var9 = v0VarB4;
                    }
                } else if (v0Var2 == null || v0VarB4.compareTo(v0Var2) > 0) {
                    v0Var2 = v0VarB4;
                }
            }
            i18++;
        }
        if (v0Var9 != null) {
            v0Var2 = v0Var9;
        }
        ArrayList arrayList6 = new ArrayList(list3.size());
        int size10 = list6.size();
        while (i11 < size10) {
            Object obj4 = list3.get(i11);
            if (Intrinsics.g(((x) obj4).b(), v0Var2)) {
                arrayList6.add(obj4);
            }
            i11++;
        }
        return arrayList6;
    }
}