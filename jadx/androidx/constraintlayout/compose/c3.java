package androidx.constraintlayout.compose;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ToolingUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\u001a7\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a5\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0014\u001a\u00020\u0007*\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0016\u001a\u00020\u0007*\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a+\u0010\u001d\u001a\n \u001c*\u0004\u0018\u00010\u00180\u0018*\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a]\u0010)\u001a\u00020\u0010*\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00182\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070$2\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010'\u001a\u00020!2\b\b\u0002\u0010(\u001a\u00020!H\u0002¢\u0006\u0004\b)\u0010*\"\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020,0+8\u0006¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b.\u0010/\"\u0014\u00102\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u00101\"\u0014\u00103\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u00101\"\u0014\u00105\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u00101\"5\u0010?\u001a\u00020,*\u0002062\u0006\u00107\u001a\u00020,8@@@X\u0081\u008e\u0002¢\u0006\u0018\u0012\u0004\b;\u0010<\u001a\u0004\b4\u00108\"\u0004\b9\u0010:*\u0004\b=\u0010>¨\u0006@"}, d2 = {"Landroidx/constraintlayout/core/widgets/f;", "root", "Landroidx/constraintlayout/compose/x2;", "state", "", "startX", "startY", "", "args", "j", "(Landroidx/constraintlayout/core/widgets/f;Landroidx/constraintlayout/compose/x2;IILjava/lang/String;)Ljava/lang/String;", "Landroidx/constraintlayout/core/widgets/j;", "helperWidget", "", "helperReferences", "rootId", "", "a", "(Landroidx/constraintlayout/core/widgets/j;Ljava/util/List;Landroidx/constraintlayout/core/widgets/f;Ljava/lang/String;)V", "Landroidx/constraintlayout/core/widgets/e;", "h", "(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/compose/x2;)Ljava/lang/String;", "i", "(Landroidx/constraintlayout/core/widgets/e;)Ljava/lang/String;", "Lorg/json/JSONObject;", "content", "c", "(Lorg/json/JSONObject;)Ljava/lang/String;", "kotlin.jvm.PlatformType", "b", "(Landroidx/constraintlayout/core/widgets/e;II)Lorg/json/JSONObject;", "viewId", "boxJson", "", "isHelper", "isRoot", "", "Lorg/json/JSONArray;", "constraintsInfoArray", "withConstraints", "withBounds", "k", "(Lorg/json/JSONObject;Ljava/lang/String;Lorg/json/JSONObject;ZZLjava/util/List;Lorg/json/JSONArray;ZZ)V", "Landroidx/compose/ui/semantics/j0;", "Landroidx/constraintlayout/compose/l0;", "Landroidx/compose/ui/semantics/j0;", "d", "()Landroidx/compose/ui/semantics/j0;", "DesignInfoDataKey", "I", "CONSTRAINTS_JSON_VERSION", "CONSTRAINTS", "e", "BOUNDS", "Landroidx/compose/ui/semantics/k0;", "<set-?>", "(Landroidx/compose/ui/semantics/k0;)Landroidx/constraintlayout/compose/l0;", "m", "(Landroidx/compose/ui/semantics/k0;Landroidx/constraintlayout/compose/l0;)V", "f", "(Landroidx/compose/ui/semantics/k0;)V", "getDesignInfoProvider$delegate", "(Landroidx/compose/ui/semantics/k0;)Ljava/lang/Object;", "designInfoProvider", "constraintlayout-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nToolingUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ToolingUtils.kt\nandroidx/constraintlayout/compose/ToolingUtilsKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,193:1\n33#2,4:194\n33#2,6:198\n38#2:204\n33#2,6:205\n*S KotlinDebug\n*F\n+ 1 ToolingUtils.kt\nandroidx/constraintlayout/compose/ToolingUtilsKt\n*L\n75#1:194,4\n85#1:198,6\n75#1:204\n185#1:205,6\n*E\n"})
public final class c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty<Object>[] f37669a = {f.a(c3.class, "designInfoProvider", "getDesignInfoProvider(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/constraintlayout/compose/DesignInfoProvider;", 1)};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.semantics.j0<l0> f37670b = new androidx.compose.ui.semantics.j0<>("DesignInfoProvider", (Function2) null, 2, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f37671c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f37672d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f37673e = 1;

    private static final void a(androidx.constraintlayout.core.widgets.j jVar, List<String> list, androidx.constraintlayout.core.widgets.f fVar, String str) {
        int i10 = jVar.C1;
        for (int i11 = 0; i11 < i10; i11++) {
            androidx.constraintlayout.core.widgets.e eVar = jVar.B1[i11];
            list.add(Intrinsics.g(eVar, fVar) ? str : i(eVar));
        }
    }

    private static final JSONObject b(androidx.constraintlayout.core.widgets.e eVar, int i10, int i11) {
        return new JSONObject().put("left", eVar.L() + i10).put("top", eVar.e0() + i11).put("right", eVar.X() + i10).put("bottom", eVar.v() + i11);
    }

    private static final String c(JSONObject jSONObject) {
        return new JSONObject().put("type", "CONSTRAINTS").put("version", 1).put("content", jSONObject).toString();
    }

    @qd.l
    public static final androidx.compose.ui.semantics.j0<l0> d() {
        return f37670b;
    }

    @qd.l
    public static final l0 e(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.j0<l0> j0Var = f37670b;
        KProperty<Object> kProperty = f37669a[0];
        j0Var.getClass();
        androidx.compose.ui.semantics.h0.d();
        throw null;
    }

    @PublishedApi
    public static /* synthetic */ void f(androidx.compose.ui.semantics.k0 k0Var) {
    }

    private static Object g(androidx.compose.ui.semantics.k0 k0Var) {
        return f37670b;
    }

    private static final String h(androidx.constraintlayout.core.widgets.e eVar, x2 x2Var) {
        Intrinsics.n(eVar, "null cannot be cast to non-null type androidx.constraintlayout.core.widgets.HelperWidget");
        return String.valueOf(x2Var.T((androidx.constraintlayout.core.widgets.j) eVar));
    }

    private static final String i(androidx.constraintlayout.core.widgets.e eVar) {
        Object objA;
        String string;
        Object objW = eVar != null ? eVar.w() : null;
        androidx.compose.ui.layout.e1 e1Var = objW instanceof androidx.compose.ui.layout.e1 ? (androidx.compose.ui.layout.e1) objW : null;
        if (e1Var == null || (objA = androidx.compose.ui.layout.n0.a(e1Var)) == null || (string = objA.toString()) == null) {
            return String.valueOf(eVar != null ? eVar.f40023o : null);
        }
        return string;
    }

    @qd.l
    public static final String j(@qd.l androidx.constraintlayout.core.widgets.f fVar, @qd.l x2 x2Var, int i10, int i11, @qd.l String str) throws JSONException {
        boolean z10;
        boolean z11;
        int i12;
        JSONObject jSONObject;
        String str2;
        int i13;
        String strValueOf = String.valueOf(androidx.constraintlayout.core.state.k.f39698o);
        JSONObject jSONObject2 = new JSONObject();
        Integer numP1 = StringsKt.p1(str);
        if (numP1 != null) {
            int iIntValue = numP1.intValue();
            boolean z12 = (iIntValue >> 1) == 1;
            z10 = iIntValue == 1;
            z11 = z12;
        } else {
            z10 = true;
            z11 = true;
        }
        ArrayList<androidx.constraintlayout.core.widgets.e> arrayListM2 = fVar.m2();
        int size = arrayListM2.size();
        int i14 = 0;
        while (i14 < size) {
            androidx.constraintlayout.core.widgets.e eVar = arrayListM2.get(i14);
            boolean z13 = z11;
            JSONArray jSONArray = new JSONArray();
            boolean z14 = z10;
            ArrayList arrayList = new ArrayList();
            boolean z15 = eVar instanceof androidx.constraintlayout.core.widgets.j;
            int i15 = i14;
            String str3 = eVar.f40023o;
            if (z15) {
                a((androidx.constraintlayout.core.widgets.j) eVar, arrayList, fVar, strValueOf);
            }
            ArrayList<androidx.constraintlayout.core.widgets.d> arrayListS = eVar.s();
            int size2 = arrayListS.size();
            ArrayList<androidx.constraintlayout.core.widgets.e> arrayList2 = arrayListM2;
            int i16 = 0;
            while (i16 < size2) {
                androidx.constraintlayout.core.widgets.d dVar = arrayListS.get(i16);
                if (dVar.p()) {
                    i12 = i16;
                    androidx.constraintlayout.core.widgets.e eVarI = dVar.k().i();
                    jSONObject = jSONObject2;
                    String strH = fVar.equals(eVarI) ? strValueOf : eVarI instanceof androidx.constraintlayout.core.widgets.j ? h(eVarI, x2Var) : i(eVarI);
                    str2 = strValueOf;
                    i13 = size;
                    JSONObject jSONObjectPut = new JSONObject().put("originAnchor", dVar.l());
                    androidx.constraintlayout.core.widgets.d dVarK = dVar.k();
                    Intrinsics.m(dVarK);
                    jSONArray.put(jSONObjectPut.put("targetAnchor", dVarK.l()).put("target", strH).put("margin", dVar.g()));
                } else {
                    i12 = i16;
                    jSONObject = jSONObject2;
                    str2 = strValueOf;
                    i13 = size;
                }
                i16 = i12 + 1;
                strValueOf = str2;
                jSONObject2 = jSONObject;
                size = i13;
            }
            JSONObject jSONObject3 = jSONObject2;
            k(jSONObject3, str3, b(eVar, i10, i11), eVar instanceof androidx.constraintlayout.core.widgets.j, false, arrayList, jSONArray, z14, z13);
            jSONObject2 = jSONObject3;
            i14 = i15 + 1;
            z10 = z14;
            z11 = z13;
            arrayListM2 = arrayList2;
            size = size;
        }
        k(jSONObject2, strValueOf, b(fVar, i10, i11), false, true, EmptyList.f107855a, new JSONArray(), z10, z11);
        return c(jSONObject2);
    }

    private static final void k(JSONObject jSONObject, String str, JSONObject jSONObject2, boolean z10, boolean z11, List<String> list, JSONArray jSONArray, boolean z12, boolean z13) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("viewId", str);
        if (z13) {
            jSONObject3.put("box", jSONObject2);
        }
        jSONObject3.put("isHelper", z10);
        jSONObject3.put("isRoot", z11);
        JSONArray jSONArray2 = new JSONArray();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            jSONArray2.put(list.get(i10));
        }
        jSONObject3.put("helperReferences", jSONArray2);
        if (z12) {
            jSONObject3.put("constraints", jSONArray);
        }
        jSONObject.put(str, jSONObject3);
    }

    static /* synthetic */ void l(JSONObject jSONObject, String str, JSONObject jSONObject2, boolean z10, boolean z11, List list, JSONArray jSONArray, boolean z12, boolean z13, int i10, Object obj) throws JSONException {
        if ((i10 & 64) != 0) {
            z12 = true;
        }
        if ((i10 & 128) != 0) {
            z13 = true;
        }
        k(jSONObject, str, jSONObject2, z10, z11, list, jSONArray, z12, z13);
    }

    public static final void m(@qd.l androidx.compose.ui.semantics.k0 k0Var, @qd.l l0 l0Var) {
        androidx.compose.ui.semantics.j0<l0> j0Var = f37670b;
        KProperty<Object> kProperty = f37669a[0];
        j0Var.getClass();
        k0Var.b(j0Var, l0Var);
    }
}