package androidx.compose.foundation.text.selection;

import android.content.Context;
import android.os.LocaleList;
import android.text.TextUtils;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/text/selection/o4;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/compose/foundation/text/selection/v0;", "selectedTextType", "Landroid/view/textclassifier/TextClassifier;", "a", "(Landroid/content/Context;Landroidx/compose/foundation/text/selection/v0;)Landroid/view/textclassifier/TextClassifier;", "La1/e;", "localeList", "Landroid/os/LocaleList;", "c", "(La1/e;)Landroid/os/LocaleList;", "Landroid/view/textclassifier/TextClassification;", "", "b", "(Landroid/view/textclassifier/TextClassification;)Z", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@androidx.annotation.x0(28)
@SourceDebugExtension({"SMAP\nPlatformSelectionBehaviors.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/TextClassifierHelperMethods\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,363:1\n1563#2:364\n1634#2,3:365\n37#3:368\n36#3,3:369\n*S KotlinDebug\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/TextClassifierHelperMethods\n*L\n352#1:364\n352#1:365,3\n352#1:368\n352#1:369,3\n*E\n"})
public final class o4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final o4 f15573a = new o4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f15574b = 0;

    /* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15575a;

        static {
            int[] iArr = new int[v0.values().length];
            try {
                iArr[v0.EditableText.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[v0.StaticText.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15575a = iArr;
        }
    }

    private o4() {
    }

    @qd.l
    public final TextClassifier a(@qd.l Context context, @qd.l v0 v0Var) {
        String str;
        TextClassificationManager textClassificationManager = (TextClassificationManager) context.getSystemService(TextClassificationManager.class);
        int i10 = a.f15575a[v0Var.ordinal()];
        if (i10 == 1) {
            str = "edittext";
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "textview";
        }
        n4.a();
        return textClassificationManager.createTextClassificationSession(m4.a(context.getPackageName(), str).build());
    }

    public final boolean b(@qd.l TextClassification textClassification) {
        if (textClassification.getIcon() == null && TextUtils.isEmpty(textClassification.getLabel())) {
            return false;
        }
        return (textClassification.getIntent() == null && textClassification.getOnClickListener() == null) ? false : true;
    }

    @qd.l
    public final LocaleList c(@qd.l a1.e eVar) {
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(eVar, 10));
        Iterator<E> it = eVar.iterator();
        while (it.hasNext()) {
            arrayList.add(((a1.d) it.next()).b());
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }
}