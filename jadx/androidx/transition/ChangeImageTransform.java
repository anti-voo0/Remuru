package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.transition.Transition;
import androidx.transition.f0;
import androidx.transition.p;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ChangeImageTransform extends Transition {
    private static final String G2 = "android:changeImageTransform:bounds";
    private static final String F2 = "android:changeImageTransform:matrix";
    private static final String[] H2 = {"android:changeImageTransform:matrix", "android:changeImageTransform:bounds"};
    private static final TypeEvaluator<Matrix> I2 = new a();
    private static final Property<ImageView, Matrix> J2 = new b(Matrix.class, "animatedTransform");

    class a implements TypeEvaluator<Matrix> {
        a() {
        }

        public Matrix a(float f10, Matrix matrix, Matrix matrix2) {
            return null;
        }

        @Override // android.animation.TypeEvaluator
        public /* bridge */ /* synthetic */ Matrix evaluate(float f10, Matrix matrix, Matrix matrix2) {
            return null;
        }
    }

    class b extends Property<ImageView, Matrix> {
        b(Class cls, String str) {
            super(cls, str);
        }

        public Matrix a(ImageView imageView) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(ImageView imageView, Matrix matrix) {
            k.a(imageView, matrix);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ Matrix get(ImageView imageView) {
            return null;
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f63435a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            f63435a = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_XY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63435a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static class d extends AnimatorListenerAdapter implements Transition.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImageView f63436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Matrix f63437b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Matrix f63438c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f63439d = true;

        d(ImageView imageView, Matrix matrix, Matrix matrix2) {
            this.f63436a = imageView;
            this.f63437b = matrix;
            this.f63438c = matrix2;
        }

        private void a() {
            Matrix matrix = (Matrix) this.f63436a.getTag(p.a.f63662h);
            if (matrix != null) {
                k.a(this.f63436a, matrix);
                this.f63436a.setTag(p.a.f63662h, null);
            }
        }

        private void c(Matrix matrix) {
            this.f63436a.setTag(p.a.f63662h, matrix);
            k.a(this.f63436a, this.f63438c);
        }

        @Override // androidx.transition.Transition.j
        public void b(Transition transition) {
            a();
        }

        @Override // androidx.transition.Transition.j
        public void k(Transition transition) {
        }

        @Override // androidx.transition.Transition.j
        public void l(Transition transition) {
            if (this.f63439d) {
                c(this.f63437b);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            this.f63439d = z10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            c((Matrix) ((ObjectAnimator) animator).getAnimatedValue());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            a();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z10) {
            this.f63439d = false;
        }

        @Override // androidx.transition.Transition.j
        public void p(Transition transition) {
        }

        @Override // androidx.transition.Transition.j
        public void r(Transition transition) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f63439d = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f63439d = false;
        }
    }

    public ChangeImageTransform() {
    }

    private void O0(g0 g0Var, boolean z10) {
        View view = g0Var.f63595b;
        if ((view instanceof ImageView) && view.getVisibility() == 0) {
            ImageView imageView = (ImageView) view;
            if (imageView.getDrawable() == null) {
                return;
            }
            Map<String, Object> map = g0Var.f63594a;
            map.put("android:changeImageTransform:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            Matrix matrixQ0 = z10 ? (Matrix) imageView.getTag(p.a.f63662h) : null;
            if (matrixQ0 == null) {
                matrixQ0 = Q0(imageView);
            }
            map.put("android:changeImageTransform:matrix", matrixQ0);
        }
    }

    private static Matrix P0(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        float width = imageView.getWidth();
        float f10 = intrinsicWidth;
        int intrinsicHeight = drawable.getIntrinsicHeight();
        float height = imageView.getHeight();
        float f11 = intrinsicHeight;
        float fMax = Math.max(width / f10, height / f11);
        int iRound = Math.round((width - (f10 * fMax)) / 2.0f);
        int iRound2 = Math.round((height - (f11 * fMax)) / 2.0f);
        Matrix matrix = new Matrix();
        matrix.postScale(fMax, fMax);
        matrix.postTranslate(iRound, iRound2);
        return matrix;
    }

    private static Matrix Q0(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            return new Matrix(imageView.getImageMatrix());
        }
        int i10 = c.f63435a[imageView.getScaleType().ordinal()];
        return i10 != 1 ? i10 != 2 ? new Matrix(imageView.getImageMatrix()) : P0(imageView) : T0(imageView);
    }

    private ObjectAnimator R0(ImageView imageView, Matrix matrix, Matrix matrix2) {
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) J2, (TypeEvaluator) new f0.b(), (Object[]) new Matrix[]{matrix, matrix2});
    }

    private ObjectAnimator S0(ImageView imageView) {
        Property<ImageView, Matrix> property = J2;
        TypeEvaluator<Matrix> typeEvaluator = I2;
        Matrix matrix = l.f63636a;
        return ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) property, (TypeEvaluator) typeEvaluator, (Object[]) new Matrix[]{matrix, matrix});
    }

    private static Matrix T0(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        Matrix matrix = new Matrix();
        matrix.postScale(imageView.getWidth() / drawable.getIntrinsicWidth(), imageView.getHeight() / drawable.getIntrinsicHeight());
        return matrix;
    }

    @Override // androidx.transition.Transition
    public String[] b0() {
        return H2;
    }

    @Override // androidx.transition.Transition
    public boolean e0() {
        return true;
    }

    @Override // androidx.transition.Transition
    public void l(g0 g0Var) {
        O0(g0Var, false);
    }

    @Override // androidx.transition.Transition
    public void o(g0 g0Var) {
        O0(g0Var, true);
    }

    @Override // androidx.transition.Transition
    public Animator s(ViewGroup viewGroup, g0 g0Var, g0 g0Var2) {
        if (g0Var == null || g0Var2 == null) {
            return null;
        }
        Rect rect = (Rect) g0Var.f63594a.get("android:changeImageTransform:bounds");
        Rect rect2 = (Rect) g0Var2.f63594a.get("android:changeImageTransform:bounds");
        if (rect == null || rect2 == null) {
            return null;
        }
        Matrix matrix = (Matrix) g0Var.f63594a.get("android:changeImageTransform:matrix");
        Matrix matrix2 = (Matrix) g0Var2.f63594a.get("android:changeImageTransform:matrix");
        boolean z10 = (matrix == null && matrix2 == null) || (matrix != null && matrix.equals(matrix2));
        if (rect.equals(rect2) && z10) {
            return null;
        }
        ImageView imageView = (ImageView) g0Var2.f63595b;
        Drawable drawable = imageView.getDrawable();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return S0(imageView);
        }
        if (matrix == null) {
            matrix = l.f63636a;
        }
        if (matrix2 == null) {
            matrix2 = l.f63636a;
        }
        J2.set(imageView, matrix);
        ObjectAnimator objectAnimatorR0 = R0(imageView, matrix, matrix2);
        d dVar = new d(imageView, matrix, matrix2);
        objectAnimatorR0.addListener(dVar);
        objectAnimatorR0.addPauseListener(dVar);
        c(dVar);
        return objectAnimatorR0;
    }

    public ChangeImageTransform(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}