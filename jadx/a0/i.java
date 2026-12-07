package a0;

import android.view.textclassifier.TextClassification;
import androidx.collection.j0;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import qd.l;

/* JADX INFO: compiled from: TextContextMenuData.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"La0/i;", "La0/b;", "", "key", "Landroid/view/textclassifier/TextClassification;", "textClassification", "", "index", "<init>", "(Ljava/lang/Object;Landroid/view/textclassifier/TextClassification;I)V", "", "toString", "()Ljava/lang/String;", "c", "Landroid/view/textclassifier/TextClassification;", "()Landroid/view/textclassifier/TextClassification;", "d", "I", "b", "()I", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class i extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f28e = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final TextClassification f29c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f30d;

    public i(@l Object obj, @l TextClassification textClassification, int i10) {
        super(obj);
        this.f29c = textClassification;
        this.f30d = i10;
    }

    public final int b() {
        return this.f30d;
    }

    @l
    public final TextClassification c() {
        return this.f29c;
    }

    @l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("TextContextMenuRemoteActionItem(key=");
        sb2.append(a());
        sb2.append(", textClassification=");
        sb2.append(this.f29c);
        sb2.append(", index=");
        return j0.a(sb2, this.f30d, ')');
    }
}