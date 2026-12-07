package androidx.compose.ui.node;

import android.view.View;
import androidx.annotation.c1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ViewInterop.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a3\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\r*\u00020\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u000f\"\u0014\u0010\u0012\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/node/v2;", "T", "Landroid/view/View;", "", "id", "Lkotlin/Function0;", "factory", "a", "(Landroid/view/View;ILkotlin/jvm/functions/Function0;)Landroidx/compose/ui/node/v2;", "", "key", "d", "(Ljava/lang/String;)I", "Landroidx/compose/ui/node/f1;", "c", "(Landroid/view/View;)Landroidx/compose/ui/node/f1;", "b", "I", "viewAdaptersKey", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewInterop.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewInterop.android.kt\nandroidx/compose/ui/node/ViewInterop_androidKt\n+ 2 ViewInterop.android.kt\nandroidx/compose/ui/node/MergedViewAdapter\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,96:1\n52#2:97\n53#2,4:105\n118#3:98\n35#3,5:99\n119#3:104\n*S KotlinDebug\n*F\n+ 1 ViewInterop.android.kt\nandroidx/compose/ui/node/ViewInterop_androidKt\n*L\n44#1:97\n44#1:105,4\n44#1:98\n44#1:99,5\n44#1:104\n*E\n"})
public final class w2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f34863a = 524571850;

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final <T extends v2> T a(@qd.l View view, int i10, @qd.l Function0<? extends T> function0) {
        Object obj;
        f1 f1VarB = b(view);
        List listE = f1VarB.e();
        int size = listE.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                obj = null;
                break;
            }
            obj = listE.get(i11);
            if (((v2) obj).getId() == i10) {
                break;
            }
            i11++;
        }
        T t10 = obj instanceof v2 ? (T) obj : null;
        if (t10 != null) {
            return t10;
        }
        T tInvoke = function0.invoke();
        f1VarB.e().add(tInvoke);
        return tInvoke;
    }

    @qd.l
    public static final f1 b(@qd.l View view) {
        int i10 = f34863a;
        Object tag = view.getTag(i10);
        f1 f1Var = tag instanceof f1 ? (f1) tag : null;
        if (f1Var != null) {
            return f1Var;
        }
        f1 f1Var2 = new f1();
        view.setTag(i10, f1Var2);
        return f1Var2;
    }

    @qd.m
    public static final f1 c(@qd.l View view) {
        Object tag = view.getTag(f34863a);
        if (tag instanceof f1) {
            return (f1) tag;
        }
        return null;
    }

    public static final int d(@qd.l String str) {
        return str.hashCode() | 50331648;
    }
}