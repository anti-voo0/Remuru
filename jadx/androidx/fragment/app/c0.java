package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import b2.a;

/* JADX INFO: compiled from: FragmentLayoutInflaterFactory.java */
/* JADX INFO: loaded from: classes2.dex */
class c0 implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f46170b = "FragmentManager";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final FragmentManager f46171a;

    /* JADX INFO: compiled from: FragmentLayoutInflaterFactory.java */
    class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s0 f46172a;

        a(s0 s0Var) {
            this.f46172a = s0Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment fragmentK = this.f46172a.k();
            this.f46172a.m();
            i1.f46288g.a((ViewGroup) fragmentK.mView.getParent(), c0.this.f46171a).q();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    c0(FragmentManager fragmentManager) {
        this.f46171a = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory
    @androidx.annotation.q0
    public View onCreateView(@androidx.annotation.o0 String str, @androidx.annotation.o0 Context context, @androidx.annotation.o0 AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    @androidx.annotation.q0
    public View onCreateView(@androidx.annotation.q0 View view, @androidx.annotation.o0 String str, @androidx.annotation.o0 Context context, @androidx.annotation.o0 AttributeSet attributeSet) {
        s0 s0VarG;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f46171a);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.d.f66095a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(a.d.f66096b);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(a.d.f66097c, -1);
            String string = typedArrayObtainStyledAttributes.getString(a.d.f66098d);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null && y.isFragmentClass(context.getClassLoader(), attributeValue)) {
                int id2 = view != null ? view.getId() : 0;
                if (id2 == -1 && resourceId == -1 && string == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                Fragment fragmentV0 = resourceId != -1 ? this.f46171a.v0(resourceId) : null;
                if (fragmentV0 == null && string != null) {
                    fragmentV0 = this.f46171a.w0(string);
                }
                if (fragmentV0 == null && id2 != -1) {
                    fragmentV0 = this.f46171a.v0(id2);
                }
                if (fragmentV0 == null) {
                    fragmentV0 = this.f46171a.L0().instantiate(context.getClassLoader(), attributeValue);
                    fragmentV0.mFromLayout = true;
                    fragmentV0.mFragmentId = resourceId != 0 ? resourceId : id2;
                    fragmentV0.mContainerId = id2;
                    fragmentV0.mTag = string;
                    fragmentV0.mInLayout = true;
                    FragmentManager fragmentManager = this.f46171a;
                    fragmentV0.mFragmentManager = fragmentManager;
                    fragmentV0.mHost = fragmentManager.O0();
                    fragmentV0.onInflate(this.f46171a.O0().f(), attributeSet, fragmentV0.mSavedFragmentState);
                    s0VarG = this.f46171a.p(fragmentV0);
                    if (FragmentManager.b1(2)) {
                        fragmentV0.toString();
                        Integer.toHexString(resourceId);
                    }
                } else {
                    if (fragmentV0.mInLayout) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + attributeValue);
                    }
                    fragmentV0.mInLayout = true;
                    FragmentManager fragmentManager2 = this.f46171a;
                    fragmentV0.mFragmentManager = fragmentManager2;
                    fragmentV0.mHost = fragmentManager2.O0();
                    fragmentV0.onInflate(this.f46171a.O0().f(), attributeSet, fragmentV0.mSavedFragmentState);
                    s0VarG = this.f46171a.G(fragmentV0);
                    if (FragmentManager.b1(2)) {
                        fragmentV0.toString();
                        Integer.toHexString(resourceId);
                    }
                }
                ViewGroup viewGroup = (ViewGroup) view;
                c2.c.j(fragmentV0, viewGroup);
                fragmentV0.mContainer = viewGroup;
                s0VarG.m();
                s0VarG.j();
                View view2 = fragmentV0.mView;
                if (view2 == null) {
                    throw new IllegalStateException(android.support.v4.media.d.a("Fragment ", attributeValue, " did not create a view."));
                }
                if (resourceId != 0) {
                    view2.setId(resourceId);
                }
                if (fragmentV0.mView.getTag() == null) {
                    fragmentV0.mView.setTag(string);
                }
                fragmentV0.mView.addOnAttachStateChangeListener(new a(s0VarG));
                return fragmentV0.mView;
            }
        }
        return null;
    }
}