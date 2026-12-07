package androidx.emoji2.viewsintegration;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.core.util.t;

/* JADX INFO: compiled from: EmojiTextViewHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f45727a;

    /* JADX INFO: compiled from: EmojiTextViewHelper.java */
    @x0(19)
    private static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextView f45728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f45729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f45730c = true;

        a(TextView textView) {
            this.f45728a = textView;
            this.f45729b = new d(textView);
        }

        @o0
        private InputFilter[] g(@o0 InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f45729b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f45729b;
            return inputFilterArr2;
        }

        private SparseArray<InputFilter> h(@o0 InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArray = new SparseArray<>(1);
            for (int i10 = 0; i10 < inputFilterArr.length; i10++) {
                InputFilter inputFilter = inputFilterArr[i10];
                if (inputFilter instanceof d) {
                    sparseArray.put(i10, inputFilter);
                }
            }
            return sparseArray;
        }

        @o0
        private InputFilter[] i(@o0 InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArrayH = h(inputFilterArr);
            if (sparseArrayH.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArrayH.size()];
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (sparseArrayH.indexOfKey(i11) < 0) {
                    inputFilterArr2[i10] = inputFilterArr[i11];
                    i10++;
                }
            }
            return inputFilterArr2;
        }

        @q0
        private TransformationMethod k(@q0 TransformationMethod transformationMethod) {
            return transformationMethod instanceof h ? ((h) transformationMethod).a() : transformationMethod;
        }

        private void l() {
            this.f45728a.setFilters(a(this.f45728a.getFilters()));
        }

        @o0
        private TransformationMethod m(@q0 TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new h(transformationMethod);
        }

        @Override // androidx.emoji2.viewsintegration.f.b
        @o0
        InputFilter[] a(@o0 InputFilter[] inputFilterArr) {
            return !this.f45730c ? i(inputFilterArr) : g(inputFilterArr);
        }

        @Override // androidx.emoji2.viewsintegration.f.b
        public boolean b() {
            return this.f45730c;
        }

        @Override // androidx.emoji2.viewsintegration.f.b
        void c(boolean z10) {
            if (z10) {
                e();
            }
        }

        @Override // androidx.emoji2.viewsintegration.f.b
        void d(boolean z10) {
            this.f45730c = z10;
            e();
            l();
        }

        @Override // androidx.emoji2.viewsintegration.f.b
        void e() {
            this.f45728a.setTransformationMethod(f(this.f45728a.getTransformationMethod()));
        }

        @Override // androidx.emoji2.viewsintegration.f.b
        @q0
        TransformationMethod f(@q0 TransformationMethod transformationMethod) {
            return this.f45730c ? m(transformationMethod) : k(transformationMethod);
        }

        @c1({c1.a.LIBRARY})
        void j(boolean z10) {
            this.f45730c = z10;
        }
    }

    /* JADX INFO: compiled from: EmojiTextViewHelper.java */
    static class b {
        b() {
        }

        @o0
        InputFilter[] a(@o0 InputFilter[] inputFilterArr) {
            return inputFilterArr;
        }

        public boolean b() {
            return false;
        }

        void c(boolean z10) {
        }

        void d(boolean z10) {
        }

        void e() {
        }

        @q0
        TransformationMethod f(@q0 TransformationMethod transformationMethod) {
            return transformationMethod;
        }
    }

    /* JADX INFO: compiled from: EmojiTextViewHelper.java */
    @x0(19)
    private static class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f45731a;

        c(TextView textView) {
            this.f45731a = new a(textView);
        }

        private boolean g() {
            return !androidx.emoji2.text.g.q();
        }

        @Override // androidx.emoji2.viewsintegration.f.b
        @o0
        InputFilter[] a(@o0 InputFilter[] inputFilterArr) {
            return g() ? inputFilterArr : this.f45731a.a(inputFilterArr);
        }

        @Override // androidx.emoji2.viewsintegration.f.b
        public boolean b() {
            return this.f45731a.b();
        }

        @Override // androidx.emoji2.viewsintegration.f.b
        void c(boolean z10) {
            if (g()) {
                return;
            }
            this.f45731a.c(z10);
        }

        @Override // androidx.emoji2.viewsintegration.f.b
        void d(boolean z10) {
            if (g()) {
                this.f45731a.j(z10);
            } else {
                this.f45731a.d(z10);
            }
        }

        @Override // androidx.emoji2.viewsintegration.f.b
        void e() {
            if (g()) {
                return;
            }
            this.f45731a.e();
        }

        @Override // androidx.emoji2.viewsintegration.f.b
        @q0
        TransformationMethod f(@q0 TransformationMethod transformationMethod) {
            return g() ? transformationMethod : this.f45731a.f(transformationMethod);
        }
    }

    public f(@o0 TextView textView) {
        this(textView, true);
    }

    @o0
    public InputFilter[] a(@o0 InputFilter[] inputFilterArr) {
        return this.f45727a.a(inputFilterArr);
    }

    public boolean b() {
        return this.f45727a.b();
    }

    public void c(boolean z10) {
        this.f45727a.c(z10);
    }

    public void d(boolean z10) {
        this.f45727a.d(z10);
    }

    public void e() {
        this.f45727a.e();
    }

    @q0
    public TransformationMethod f(@q0 TransformationMethod transformationMethod) {
        return this.f45727a.f(transformationMethod);
    }

    public f(@o0 TextView textView, boolean z10) {
        t.m(textView, "textView cannot be null");
        if (z10) {
            this.f45727a = new a(textView);
        } else {
            this.f45727a = new c(textView);
        }
    }
}