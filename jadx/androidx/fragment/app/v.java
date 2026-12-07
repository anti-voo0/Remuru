package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import b2.a;

/* JADX INFO: compiled from: FragmentAnim.java */
/* JADX INFO: loaded from: classes2.dex */
class v {
    private v() {
    }

    @androidx.annotation.a
    private static int a(Fragment fragment, boolean z10, boolean z11) {
        return z11 ? z10 ? fragment.getPopEnterAnim() : fragment.getPopExitAnim() : z10 ? fragment.getEnterAnim() : fragment.getExitAnim();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0071 A[Catch: RuntimeException -> 0x0077, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0077, blocks: (B:32:0x006b, B:34:0x0071), top: B:45:0x006b }] */
    @SuppressLint({"ResourceType"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static a b(@androidx.annotation.o0 Context context, @androidx.annotation.o0 Fragment fragment, boolean z10, boolean z11) {
        Animator animatorLoadAnimator;
        int nextTransition = fragment.getNextTransition();
        int iA = a(fragment, z10, z11);
        fragment.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && viewGroup.getTag(a.c.f66094c) != null) {
            fragment.mContainer.setTag(a.c.f66094c, null);
        }
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationOnCreateAnimation = fragment.onCreateAnimation(nextTransition, z10, iA);
        if (animationOnCreateAnimation != null) {
            return new a(animationOnCreateAnimation);
        }
        Animator animatorOnCreateAnimator = fragment.onCreateAnimator(nextTransition, z10, iA);
        if (animatorOnCreateAnimator != null) {
            return new a(animatorOnCreateAnimator);
        }
        if (iA == 0 && nextTransition != 0) {
            iA = d(context, nextTransition, z10);
        }
        if (iA != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iA));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iA);
                    if (animationLoadAnimation != null) {
                        return new a(animationLoadAnimation);
                    }
                } catch (Resources.NotFoundException e10) {
                    throw e10;
                } catch (RuntimeException unused) {
                    try {
                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iA);
                        if (animatorLoadAnimator != null) {
                        }
                    } catch (RuntimeException e11) {
                        if (zEquals) {
                            throw e11;
                        }
                        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iA);
                        if (animationLoadAnimation2 != null) {
                            return new a(animationLoadAnimation2);
                        }
                    }
                }
            } else {
                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iA);
                if (animatorLoadAnimator != null) {
                    return new a(animatorLoadAnimator);
                }
            }
        }
        return null;
    }

    @androidx.annotation.a
    private static int c(@androidx.annotation.o0 Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i10});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    @androidx.annotation.a
    private static int d(@androidx.annotation.o0 Context context, int i10, boolean z10) {
        if (i10 == 4097) {
            return z10 ? a.b.f66090e : a.b.f66091f;
        }
        if (i10 == 8194) {
            return z10 ? a.b.f66086a : a.b.f66087b;
        }
        if (i10 == 8197) {
            return z10 ? c(context, R.attr.activityCloseEnterAnimation) : c(context, R.attr.activityCloseExitAnimation);
        }
        if (i10 == 4099) {
            return z10 ? a.b.f66088c : a.b.f66089d;
        }
        if (i10 != 4100) {
            return -1;
        }
        return z10 ? c(context, R.attr.activityOpenEnterAnimation) : c(context, R.attr.activityOpenExitAnimation);
    }

    /* JADX INFO: compiled from: FragmentAnim.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Animation f46395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AnimatorSet f46396b;

        a(Animation animation) {
            this.f46395a = animation;
            this.f46396b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        a(Animator animator) {
            this.f46395a = null;
            AnimatorSet animatorSet = new AnimatorSet();
            this.f46396b = animatorSet;
            animatorSet.play(animator);
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    /* JADX INFO: compiled from: FragmentAnim.java */
    static class b extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewGroup f46397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f46398b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f46399c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f46400d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f46401e;

        b(@androidx.annotation.o0 Animation animation, @androidx.annotation.o0 ViewGroup viewGroup, @androidx.annotation.o0 View view) {
            super(false);
            this.f46401e = true;
            this.f46397a = viewGroup;
            this.f46398b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j10, @androidx.annotation.o0 Transformation transformation) {
            this.f46401e = true;
            if (this.f46399c) {
                return !this.f46400d;
            }
            if (!super.getTransformation(j10, transformation)) {
                this.f46399c = true;
                androidx.core.view.g1.a(this.f46397a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f46399c || !this.f46401e) {
                this.f46397a.endViewTransition(this.f46398b);
                this.f46400d = true;
            } else {
                this.f46401e = false;
                this.f46397a.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j10, @androidx.annotation.o0 Transformation transformation, float f10) {
            this.f46401e = true;
            if (this.f46399c) {
                return !this.f46400d;
            }
            if (!super.getTransformation(j10, transformation, f10)) {
                this.f46399c = true;
                androidx.core.view.g1.a(this.f46397a, this);
            }
            return true;
        }
    }
}