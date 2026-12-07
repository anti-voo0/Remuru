package androidx.compose.ui.platform;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.compose.ui.semantics.n;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SemanticsUtils.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\f\u001a\u0004\u0018\u00010\t*\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/semantics/s;", "configuration", "Landroidx/compose/ui/text/m4;", "c", "(Landroidx/compose/ui/semantics/s;)Landroidx/compose/ui/text/m4;", "", "b", "(Landroidx/compose/ui/semantics/s;)Ljava/lang/Float;", "", "Landroidx/compose/ui/platform/r4;", "", "id", "a", "(Ljava/util/List;I)Landroidx/compose/ui/platform/r4;", "Landroidx/compose/ui/semantics/n;", "", "e", "(I)Ljava/lang/String;", "Landroidx/compose/ui/platform/AndroidViewsHandler;", "Landroid/view/View;", "d", "(Landroidx/compose/ui/platform/AndroidViewsHandler;I)Landroid/view/View;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsUtils.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsUtils.android.kt\nandroidx/compose/ui/platform/SemanticsUtils_androidKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,125:1\n295#2,2:126\n*S KotlinDebug\n*F\n+ 1 SemanticsUtils.android.kt\nandroidx/compose/ui/platform/SemanticsUtils_androidKt\n*L\n124#1:126,2\n*E\n"})
public final class t4 {
    @qd.m
    public static final r4 a(@qd.l List<r4> list, int i10) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (list.get(i11).e() == i10) {
                return list.get(i11);
            }
        }
        return null;
    }

    @qd.m
    @SuppressLint({"PrimitiveInCollection"})
    public static final Float b(@qd.l androidx.compose.ui.semantics.s sVar) {
        Function1 function1;
        ArrayList arrayList = new ArrayList();
        androidx.compose.ui.semantics.a aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(sVar, androidx.compose.ui.semantics.r.f36017a.h());
        if (aVar == null || (function1 = (Function1) aVar.a()) == null || !((Boolean) function1.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (Float) arrayList.get(0);
    }

    @qd.m
    public static final androidx.compose.ui.text.m4 c(@qd.l androidx.compose.ui.semantics.s sVar) {
        Function1 function1;
        ArrayList arrayList = new ArrayList();
        androidx.compose.ui.semantics.a aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(sVar, androidx.compose.ui.semantics.r.f36017a.i());
        if (aVar == null || (function1 = (Function1) aVar.a()) == null || !((Boolean) function1.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (androidx.compose.ui.text.m4) arrayList.get(0);
    }

    @qd.m
    public static final View d(@qd.l AndroidViewsHandler androidViewsHandler, int i10) {
        Object next;
        Iterator<T> it = androidViewsHandler.c().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((androidx.compose.ui.node.l0) ((Map.Entry) next).getKey()).Z() == i10) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (AndroidViewHolder) entry.getValue();
        }
        return null;
    }

    @qd.m
    public static final String e(int i10) {
        n.a aVar = androidx.compose.ui.semantics.n.f35988b;
        aVar.getClass();
        if (i10 == androidx.compose.ui.semantics.n.f35989c) {
            return "android.widget.Button";
        }
        aVar.getClass();
        if (i10 == androidx.compose.ui.semantics.n.f35990d) {
            return "android.widget.CheckBox";
        }
        aVar.getClass();
        if (i10 == androidx.compose.ui.semantics.n.f35992f) {
            return "android.widget.RadioButton";
        }
        aVar.getClass();
        if (i10 == androidx.compose.ui.semantics.n.f35994h) {
            return "android.widget.ImageView";
        }
        aVar.getClass();
        if (i10 == androidx.compose.ui.semantics.n.f35995i) {
            return "android.widget.Spinner";
        }
        aVar.getClass();
        if (i10 == androidx.compose.ui.semantics.n.f35996j) {
            return "android.widget.NumberPicker";
        }
        return null;
    }
}