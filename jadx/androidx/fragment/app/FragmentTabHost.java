package androidx.fragment.app;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TabHost;
import android.widget.TabWidget;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<b> f46143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FrameLayout f46144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f46145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FragmentManager f46146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f46147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TabHost.OnTabChangeListener f46148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f46149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f46150h;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f46151a;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @androidx.annotation.o0
        public String toString() {
            StringBuilder sb2 = new StringBuilder("FragmentTabHost.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" curTab=");
            return android.support.v4.media.c.a(sb2, this.f46151a, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f46151a);
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.f46151a = parcel.readString();
        }
    }

    static class a implements TabHost.TabContentFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f46152a;

        public a(Context context) {
            this.f46152a = context;
        }

        @Override // android.widget.TabHost.TabContentFactory
        public View createTabContent(String str) {
            View view = new View(this.f46152a);
            view.setMinimumWidth(0);
            view.setMinimumHeight(0);
            return view;
        }
    }

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.o0
        final String f46153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.o0
        final Class<?> f46154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        final Bundle f46155c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Fragment f46156d;

        b(@androidx.annotation.o0 String str, @androidx.annotation.o0 Class<?> cls, @androidx.annotation.q0 Bundle bundle) {
            this.f46153a = str;
            this.f46154b = cls;
            this.f46155c = bundle;
        }
    }

    @Deprecated
    public FragmentTabHost(@androidx.annotation.o0 Context context) {
        super(context, null);
        this.f46143a = new ArrayList<>();
        f(context, null);
    }

    @androidx.annotation.q0
    private w0 b(@androidx.annotation.q0 String str, @androidx.annotation.q0 w0 w0Var) {
        Fragment fragment;
        b bVarE = e(str);
        if (this.f46149g != bVarE) {
            if (w0Var == null) {
                w0Var = this.f46146d.w();
            }
            b bVar = this.f46149g;
            if (bVar != null && (fragment = bVar.f46156d) != null) {
                w0Var.v(fragment);
            }
            if (bVarE != null) {
                Fragment fragment2 = bVarE.f46156d;
                if (fragment2 == null) {
                    Fragment fragmentInstantiate = this.f46146d.L0().instantiate(this.f46145c.getClassLoader(), bVarE.f46154b.getName());
                    bVarE.f46156d = fragmentInstantiate;
                    fragmentInstantiate.setArguments(bVarE.f46155c);
                    w0Var.g(this.f46147e, bVarE.f46156d, bVarE.f46153a);
                } else {
                    w0Var.p(fragment2);
                }
            }
            this.f46149g = bVarE;
        }
        return w0Var;
    }

    private void c() {
        if (this.f46144b == null) {
            FrameLayout frameLayout = (FrameLayout) findViewById(this.f46147e);
            this.f46144b = frameLayout;
            if (frameLayout != null) {
                return;
            }
            throw new IllegalStateException("No tab content FrameLayout found for id " + this.f46147e);
        }
    }

    private void d(Context context) {
        if (findViewById(R.id.tabs) == null) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
            TabWidget tabWidget = new TabWidget(context);
            tabWidget.setId(R.id.tabs);
            tabWidget.setOrientation(0);
            linearLayout.addView(tabWidget, new LinearLayout.LayoutParams(-1, -2, 0.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setId(R.id.tabcontent);
            linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(0, 0, 0.0f));
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.f46144b = frameLayout2;
            frameLayout2.setId(this.f46147e);
            linearLayout.addView(frameLayout2, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        }
    }

    @androidx.annotation.q0
    private b e(String str) {
        int size = this.f46143a.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f46143a.get(i10);
            if (bVar.f46153a.equals(str)) {
                return bVar;
            }
        }
        return null;
    }

    private void f(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.inflatedId}, 0, 0);
        this.f46147e = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        super.setOnTabChangedListener(this);
    }

    @Deprecated
    public void a(@androidx.annotation.o0 TabHost.TabSpec tabSpec, @androidx.annotation.o0 Class<?> cls, @androidx.annotation.q0 Bundle bundle) {
        tabSpec.setContent(new a(this.f46145c));
        String tag = tabSpec.getTag();
        b bVar = new b(tag, cls, bundle);
        if (this.f46150h) {
            Fragment fragmentW0 = this.f46146d.w0(tag);
            bVar.f46156d = fragmentW0;
            if (fragmentW0 != null && !fragmentW0.isDetached()) {
                w0 w0VarW = this.f46146d.w();
                w0VarW.v(bVar.f46156d);
                w0VarW.q();
            }
        }
        this.f46143a.add(bVar);
        addTab(tabSpec);
    }

    @Deprecated
    public void g(@androidx.annotation.o0 Context context, @androidx.annotation.o0 FragmentManager fragmentManager) {
        d(context);
        super.setup();
        this.f46145c = context;
        this.f46146d = fragmentManager;
        c();
    }

    @Deprecated
    public void h(@androidx.annotation.o0 Context context, @androidx.annotation.o0 FragmentManager fragmentManager, int i10) {
        d(context);
        super.setup();
        this.f46145c = context;
        this.f46146d = fragmentManager;
        this.f46147e = i10;
        c();
        this.f46144b.setId(i10);
        if (getId() == -1) {
            setId(R.id.tabhost);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        int size = this.f46143a.size();
        w0 w0VarW = null;
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f46143a.get(i10);
            Fragment fragmentW0 = this.f46146d.w0(bVar.f46153a);
            bVar.f46156d = fragmentW0;
            if (fragmentW0 != null && !fragmentW0.isDetached()) {
                if (bVar.f46153a.equals(currentTabTag)) {
                    this.f46149g = bVar;
                } else {
                    if (w0VarW == null) {
                        w0VarW = this.f46146d.w();
                    }
                    w0VarW.v(bVar.f46156d);
                }
            }
        }
        this.f46150h = true;
        w0 w0VarB = b(currentTabTag, w0VarW);
        if (w0VarB != null) {
            w0VarB.q();
            this.f46146d.r0();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f46150h = false;
    }

    @Override // android.view.View
    @Deprecated
    protected void onRestoreInstanceState(@SuppressLint({"UnknownNullness"}) Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCurrentTabByTag(savedState.f46151a);
    }

    @Override // android.view.View
    @androidx.annotation.o0
    @Deprecated
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f46151a = getCurrentTabTag();
        return savedState;
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    @Deprecated
    public void onTabChanged(@androidx.annotation.q0 String str) {
        w0 w0VarB;
        if (this.f46150h && (w0VarB = b(str, null)) != null) {
            w0VarB.q();
        }
        TabHost.OnTabChangeListener onTabChangeListener = this.f46148f;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(str);
        }
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setOnTabChangedListener(@androidx.annotation.q0 TabHost.OnTabChangeListener onTabChangeListener) {
        this.f46148f = onTabChangeListener;
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }

    @Deprecated
    public FragmentTabHost(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f46143a = new ArrayList<>();
        f(context, attributeSet);
    }
}