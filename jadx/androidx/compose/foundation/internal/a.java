package androidx.compose.foundation.internal;

import android.content.ClipData;
import android.content.ClipDescription;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.platform.f1;
import androidx.compose.ui.platform.h1;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import qd.m;

/* JADX INFO: compiled from: ClipboardUtils.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/internal/a;", "", "<init>", "()V", "Landroidx/compose/ui/platform/f1;", "clipEntry", "", "d", "(Landroidx/compose/ui/platform/f1;)Ljava/lang/String;", "Landroidx/compose/ui/text/f;", "c", "(Landroidx/compose/ui/platform/f1;)Landroidx/compose/ui/text/f;", "annotatedString", "e", "(Landroidx/compose/ui/text/f;)Landroidx/compose/ui/platform/f1;", "", "a", "(Landroidx/compose/ui/platform/f1;)Z", "Landroidx/compose/ui/platform/h1;", "clipboard", "b", "(Landroidx/compose/ui/platform/h1;)Z", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f9623a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f9624b = 0;

    private a() {
    }

    @JvmStatic
    public static final boolean a(@m f1 f1Var) {
        if (f1Var == null) {
            return false;
        }
        return f1Var.a().getDescription().hasMimeType("text/*");
    }

    @JvmStatic
    public static final boolean b(@qd.l h1 h1Var) {
        ClipDescription primaryClipDescription = h1Var.a().getPrimaryClipDescription();
        return primaryClipDescription != null && primaryClipDescription.hasMimeType("text/*");
    }

    @JvmStatic
    @m
    public static final androidx.compose.ui.text.f c(@qd.l f1 f1Var) {
        CharSequence text;
        ClipData.Item itemAt = f1Var.a().getItemAt(0);
        if (itemAt == null || (text = itemAt.getText()) == null) {
            return null;
        }
        return b.a(text);
    }

    @JvmStatic
    @m
    public static final String d(@qd.l f1 f1Var) {
        CharSequence text;
        ClipData.Item itemAt = f1Var.a().getItemAt(0);
        if (itemAt == null || (text = itemAt.getText()) == null) {
            return null;
        }
        return text.toString();
    }

    @JvmStatic
    @m
    public static final f1 e(@m androidx.compose.ui.text.f fVar) {
        if (fVar == null) {
            return null;
        }
        return new f1(ClipData.newPlainText("plain text", b.b(fVar)));
    }
}