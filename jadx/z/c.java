package z;

import a0.e;
import a0.h;
import a0.i;
import android.view.textclassifier.TextClassification;
import androidx.annotation.v;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import qd.l;

/* JADX INFO: compiled from: TextContextMenuBuilderScope.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aD\u0010\f\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0004\b\f\u0010\r\u001a+\u0010\u0011\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lz/a;", "", "key", "", "label", "", "leadingIcon", "Lkotlin/Function1;", "La0/h;", "", "Lkotlin/ExtensionFunctionType;", "onClick", "a", "(Lz/a;Ljava/lang/Object;Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V", "Landroid/view/textclassifier/TextClassification;", "textClassification", "index", "c", "(Lz/a;Ljava/lang/Object;Landroid/view/textclassifier/TextClassification;I)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c {
    public static final void a(@l a aVar, @l Object obj, @l String str, @v int i10, @l Function1<? super h, Unit> function1) {
        aVar.a(new e(obj, str, i10, function1));
    }

    public static /* synthetic */ void b(a aVar, Object obj, String str, int i10, Function1 function1, int i11, Object obj2) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        a(aVar, obj, str, i10, function1);
    }

    public static final void c(@l a aVar, @l Object obj, @l TextClassification textClassification, int i10) {
        aVar.a(new i(obj, textClassification, i10));
    }
}