package androidx.emoji2.viewsintegration;

import android.os.Handler;
import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.emoji2.text.g;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: EmojiInputFilter.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY})
@x0(19)
final class d implements InputFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f45721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g.AbstractC0397g f45722b;

    /* JADX INFO: compiled from: EmojiInputFilter.java */
    @c1({c1.a.LIBRARY})
    @x0(19)
    static class a extends g.AbstractC0397g implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Reference<TextView> f45723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Reference<d> f45724b;

        a(TextView textView, d dVar) {
            this.f45723a = new WeakReference(textView);
            this.f45724b = new WeakReference(dVar);
        }

        private boolean c(@q0 TextView textView, @q0 InputFilter inputFilter) {
            InputFilter[] filters;
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return false;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.emoji2.text.g.AbstractC0397g
        public void b() {
            Handler handler;
            TextView textView = this.f45723a.get();
            if (textView == null || (handler = textView.getHandler()) == null) {
                return;
            }
            handler.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            CharSequence text;
            CharSequence charSequenceX;
            TextView textView = this.f45723a.get();
            if (c(textView, this.f45724b.get()) && textView.isAttachedToWindow() && text != (charSequenceX = androidx.emoji2.text.g.c().x((text = textView.getText())))) {
                int selectionStart = Selection.getSelectionStart(charSequenceX);
                int selectionEnd = Selection.getSelectionEnd(charSequenceX);
                textView.setText(charSequenceX);
                if (charSequenceX instanceof Spannable) {
                    d.b((Spannable) charSequenceX, selectionStart, selectionEnd);
                }
            }
        }
    }

    d(@o0 TextView textView) {
        this.f45721a = textView;
    }

    static void b(Spannable spannable, int i10, int i11) {
        if (i10 >= 0 && i11 >= 0) {
            Selection.setSelection(spannable, i10, i11);
        } else if (i10 >= 0) {
            Selection.setSelection(spannable, i10);
        } else if (i11 >= 0) {
            Selection.setSelection(spannable, i11);
        }
    }

    @c1({c1.a.LIBRARY})
    g.AbstractC0397g a() {
        if (this.f45722b == null) {
            this.f45722b = new a(this.f45721a, this);
        }
        return this.f45722b;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        if (this.f45721a.isInEditMode()) {
            return charSequence;
        }
        int i14 = androidx.emoji2.text.g.c().i();
        if (i14 != 0) {
            if (i14 == 1) {
                if ((i13 == 0 && i12 == 0 && spanned.length() == 0 && charSequence == this.f45721a.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i10 != 0 || i11 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i10, i11);
                }
                return androidx.emoji2.text.g.c().y(charSequence, 0, charSequence.length());
            }
            if (i14 != 3) {
                return charSequence;
            }
        }
        androidx.emoji2.text.g.c().B(a());
        return charSequence;
    }
}