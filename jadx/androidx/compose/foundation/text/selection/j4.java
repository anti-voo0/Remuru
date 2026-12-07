package androidx.compose.foundation.text.selection;

import android.view.textclassifier.TextClassification;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b!\u0010\u000f¨\u0006\""}, d2 = {"Landroidx/compose/foundation/text/selection/j4;", "", "", "text", "Landroidx/compose/ui/text/t4;", "selection", "Landroid/view/textclassifier/TextClassification;", "textClassification", "<init>", "(Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassification;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()Ljava/lang/CharSequence;", "b", "()J", "c", "()Landroid/view/textclassifier/TextClassification;", "d", "(Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassification;)Landroidx/compose/foundation/text/selection/j4;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/CharSequence;", "g", "J", "f", "Landroid/view/textclassifier/TextClassification;", "h", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class j4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final CharSequence f15515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f15516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final TextClassification f15517c;

    public /* synthetic */ j4(CharSequence charSequence, long j10, TextClassification textClassification, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, j10, textClassification);
    }

    public static j4 e(j4 j4Var, CharSequence charSequence, long j10, TextClassification textClassification, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charSequence = j4Var.f15515a;
        }
        if ((i10 & 2) != 0) {
            j10 = j4Var.f15516b;
        }
        if ((i10 & 4) != 0) {
            textClassification = j4Var.f15517c;
        }
        j4Var.getClass();
        return new j4(charSequence, j10, textClassification);
    }

    @qd.l
    public final CharSequence a() {
        return this.f15515a;
    }

    public final long b() {
        return this.f15516b;
    }

    @qd.l
    public final TextClassification c() {
        return this.f15517c;
    }

    @qd.l
    public final j4 d(@qd.l CharSequence charSequence, long j10, @qd.l TextClassification textClassification) {
        return new j4(charSequence, j10, textClassification);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j4)) {
            return false;
        }
        j4 j4Var = (j4) obj;
        return Intrinsics.g(this.f15515a, j4Var.f15515a) && androidx.compose.ui.text.t4.g(this.f15516b, j4Var.f15516b) && Intrinsics.g(this.f15517c, j4Var.f15517c);
    }

    public final long f() {
        return this.f15516b;
    }

    @qd.l
    public final CharSequence g() {
        return this.f15515a;
    }

    @qd.l
    public final TextClassification h() {
        return this.f15517c;
    }

    public int hashCode() {
        return this.f15517c.hashCode() + ((androidx.compose.ui.text.t4.o(this.f15516b) + (this.f15515a.hashCode() * 31)) * 31);
    }

    @qd.l
    public String toString() {
        return "TextClassificationResult(text=" + ((Object) this.f15515a) + ", selection=" + ((Object) androidx.compose.ui.text.t4.q(this.f15516b)) + ", textClassification=" + this.f15517c + ')';
    }

    private j4(CharSequence charSequence, long j10, TextClassification textClassification) {
        this.f15515a = charSequence;
        this.f15516b = j10;
        this.f15517c = textClassification;
    }
}