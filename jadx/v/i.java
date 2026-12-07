package v;

import android.content.ClipData;
import android.content.ClipDescription;
import androidx.compose.foundation.w2;
import androidx.compose.ui.platform.f1;
import androidx.compose.ui.platform.g1;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: TransferableContent.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a)\u0010\u0005\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lv/h;", "Lkotlin/Function1;", "Landroid/content/ClipData$Item;", "", "predicate", "a", "(Lv/h;Lkotlin/jvm/functions/Function1;)Lv/h;", "Lv/a;", "mediaType", "b", "(Lv/h;Lv/a;)Z", "Landroidx/compose/ui/platform/f1;", "", "c", "(Landroidx/compose/ui/platform/f1;)Ljava/lang/String;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransferableContent.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransferableContent.android.kt\nandroidx/compose/foundation/content/TransferableContent_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"})
public final class i {
    @m
    @w2
    public static final h a(@l h hVar, @l Function1<? super ClipData.Item, Boolean> function1) {
        ClipData clipDataA = hVar.a().a();
        if (clipDataA.getItemCount() != 1) {
            int itemCount = clipDataA.getItemCount();
            ArrayList arrayList = null;
            for (int i10 = 0; i10 < itemCount; i10++) {
                ClipData.Item itemAt = clipDataA.getItemAt(i10);
                if (!((Boolean) function1.invoke(itemAt)).booleanValue()) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(itemAt);
                }
            }
            if (arrayList == null || arrayList.isEmpty()) {
                return null;
            }
            if (arrayList.size() != clipDataA.getItemCount()) {
                ClipDescription clipDescription = new ClipDescription(hVar.b().a());
                ClipData clipData = new ClipData(clipDescription, (ClipData.Item) CollectionsKt.G2(arrayList));
                int size = arrayList.size();
                for (int i11 = 1; i11 < size; i11++) {
                    clipData.addItem((ClipData.Item) arrayList.get(i11));
                }
                return new h(new f1(clipData), new g1(clipDescription), hVar.d(), hVar.c(), null);
            }
        } else if (((Boolean) function1.invoke(clipDataA.getItemAt(0))).booleanValue()) {
            return null;
        }
        return hVar;
    }

    @w2
    public static final boolean b(@l h hVar, @l a aVar) {
        return hVar.b().a().hasMimeType(aVar.f());
    }

    @m
    public static final String c(@l f1 f1Var) {
        int itemCount = f1Var.a().getItemCount();
        boolean z10 = false;
        for (int i10 = 0; i10 < itemCount; i10++) {
            z10 = z10 || f1Var.a().getItemAt(i10).getText() != null;
        }
        if (!z10) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        int itemCount2 = f1Var.a().getItemCount();
        boolean z11 = false;
        for (int i11 = 0; i11 < itemCount2; i11++) {
            CharSequence text = f1Var.a().getItemAt(i11).getText();
            if (text != null) {
                if (z11) {
                    sb2.append("\n");
                }
                sb2.append(text);
                z11 = true;
            }
        }
        return sb2.toString();
    }
}