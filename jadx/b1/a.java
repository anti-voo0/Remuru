package b1;

import android.os.LocaleList;
import android.text.style.LocaleSpan;
import androidx.annotation.x0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.text.platform.o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: LocaleExtensions.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lb1/a;", "", "<init>", "()V", "La1/e;", "localeList", "a", "(La1/e;)Ljava/lang/Object;", "Landroidx/compose/ui/text/platform/o;", "textPaint", "", "b", "(Landroidx/compose/ui/text/platform/o;La1/e;)V", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@x0(24)
@SourceDebugExtension({"SMAP\nLocaleExtensions.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocaleExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/LocaleListHelperMethods\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,41:1\n1563#2:42\n1634#2,3:43\n1563#2:50\n1634#2,3:51\n37#3:46\n36#3,3:47\n37#3:54\n36#3,3:55\n*S KotlinDebug\n*F\n+ 1 LocaleExtensions.android.kt\nandroidx/compose/ui/text/platform/extensions/LocaleListHelperMethods\n*L\n33#1:42\n33#1:43,3\n38#1:50\n38#1:51,3\n33#1:46\n33#1:47,3\n38#1:54\n38#1:55,3\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final a f66081a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f66082b = 0;

    private a() {
    }

    @l
    @x0(24)
    public final Object a(@l a1.e eVar) {
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(eVar, 10));
        Iterator<E> it = eVar.iterator();
        while (it.hasNext()) {
            arrayList.add(((a1.d) it.next()).b());
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }

    @x0(24)
    public final void b(@l o oVar, @l a1.e eVar) {
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(eVar, 10));
        Iterator<E> it = eVar.iterator();
        while (it.hasNext()) {
            arrayList.add(((a1.d) it.next()).b());
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        oVar.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }
}