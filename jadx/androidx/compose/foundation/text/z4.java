package androidx.compose.foundation.text;

import androidx.compose.ui.text.f;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: InlineTextContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a#\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\"\u0014\u0010\b\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007\"\u0014\u0010\n\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0007¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/text/f$b;", "", "id", "alternateText", "", "a", "(Landroidx/compose/ui/text/f$b;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "INLINE_CONTENT_TAG", "b", "REPLACEMENT_CHAR", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInlineTextContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InlineTextContent.kt\nandroidx/compose/foundation/text/InlineTextContentKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,86:1\n97#2,4:87\n*S KotlinDebug\n*F\n+ 1 InlineTextContent.kt\nandroidx/compose/foundation/text/InlineTextContentKt\n*L\n52#1:87,4\n*E\n"})
public final class z4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final String f16099a = "androidx.compose.foundation.text.inlineContent";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f16100b = "�";

    public static final void a(@qd.l f.b bVar, @qd.l String str, @qd.l String str2) {
        if (!(str2.length() > 0)) {
            androidx.compose.foundation.internal.g.g("alternateText can't be an empty string.");
        }
        bVar.x("androidx.compose.foundation.text.inlineContent", str);
        bVar.p(str2);
        bVar.t();
    }

    public static /* synthetic */ void b(f.b bVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "�";
        }
        a(bVar, str, str2);
    }
}