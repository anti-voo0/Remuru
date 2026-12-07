package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* JADX INFO: compiled from: AppCompatTextClassifierHelper.java */
/* JADX INFO: loaded from: classes.dex */
final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private TextView f2770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    private TextClassifier f2771b;

    /* JADX INFO: compiled from: AppCompatTextClassifierHelper.java */
    @androidx.annotation.x0(26)
    private static final class a {
        private a() {
        }

        @androidx.annotation.u
        @androidx.annotation.o0
        static TextClassifier a(@androidx.annotation.o0 TextView textView) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
        }
    }

    g0(@androidx.annotation.o0 TextView textView) {
        textView.getClass();
        this.f2770a = textView;
    }

    @androidx.annotation.o0
    @androidx.annotation.x0(api = 26)
    public TextClassifier a() {
        TextClassifier textClassifier = this.f2771b;
        return textClassifier == null ? a.a(this.f2770a) : textClassifier;
    }

    @androidx.annotation.x0(api = 26)
    public void b(@androidx.annotation.q0 TextClassifier textClassifier) {
        this.f2771b = textClassifier;
    }
}