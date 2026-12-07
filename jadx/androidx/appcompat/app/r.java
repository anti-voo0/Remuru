package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.View;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.AppCompatToggleButton;
import androidx.appcompat.widget.t1;
import androidx.collection.o3;
import androidx.core.view.y1;
import d.a;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: AppCompatViewInflater.java */
/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f1791a = new Object[2];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f1789h = "AppCompatViewInflater";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?>[] f1783b = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f1784c = {R.attr.onClick};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f1785d = {R.attr.accessibilityHeading};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f1786e = {R.attr.accessibilityPaneTitle};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f1787f = {R.attr.screenReaderFocusable};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f1788g = {"android.widget.", "android.view.", "android.webkit."};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final o3<String, Constructor<? extends View>> f1790i = new o3<>();

    /* JADX INFO: compiled from: AppCompatViewInflater.java */
    private static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f1792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f1793b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Method f1794c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Context f1795d;

        public a(@o0 View view, @o0 String str) {
            this.f1792a = view;
            this.f1793b = str;
        }

        private void a(@q0 Context context) {
            String str;
            Method method;
            while (context != null) {
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.f1793b, View.class)) != null) {
                        this.f1794c = method;
                        this.f1795d = context;
                        return;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            int id2 = this.f1792a.getId();
            if (id2 == -1) {
                str = "";
            } else {
                str = " with id '" + this.f1792a.getContext().getResources().getResourceEntryName(id2) + "'";
            }
            throw new IllegalStateException("Could not find method " + this.f1793b + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.f1792a.getClass() + str);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@o0 View view) {
            if (this.f1794c == null) {
                a(this.f1792a.getContext());
            }
            try {
                this.f1794c.invoke(this.f1795d, view);
            } catch (IllegalAccessException e10) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e10);
            } catch (InvocationTargetException e11) {
                throw new IllegalStateException("Could not execute method for android:onClick", e11);
            }
        }
    }

    private void a(@o0 Context context, @o0 View view, @o0 AttributeSet attributeSet) {
        if (Build.VERSION.SDK_INT > 28) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f1785d);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            y1.J1(view, typedArrayObtainStyledAttributes.getBoolean(0, false));
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, f1786e);
        if (typedArrayObtainStyledAttributes2.hasValue(0)) {
            y1.L1(view, typedArrayObtainStyledAttributes2.getString(0));
        }
        typedArrayObtainStyledAttributes2.recycle();
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, f1787f);
        if (typedArrayObtainStyledAttributes3.hasValue(0)) {
            y1.y2(view, typedArrayObtainStyledAttributes3.getBoolean(0, false));
        }
        typedArrayObtainStyledAttributes3.recycle();
    }

    private void b(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if ((context instanceof ContextWrapper) && view.hasOnClickListeners()) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f1784c);
            String string = typedArrayObtainStyledAttributes.getString(0);
            if (string != null) {
                view.setOnClickListener(new a(view, string));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private View s(Context context, String str, String str2) throws InflateException, ClassNotFoundException {
        String str3;
        o3<String, Constructor<? extends View>> o3Var = f1790i;
        Constructor<? extends View> constructor = o3Var.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f1783b);
            o3Var.put(str, constructor);
        }
        constructor.setAccessible(true);
        return constructor.newInstance(this.f1791a);
    }

    private View t(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            Object[] objArr = this.f1791a;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return s(context, str, null);
            }
            int i10 = 0;
            while (true) {
                String[] strArr = f1788g;
                if (i10 >= strArr.length) {
                    return null;
                }
                View viewS = s(context, str, strArr[i10]);
                if (viewS != null) {
                    return viewS;
                }
                i10++;
            }
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr2 = this.f1791a;
            objArr2[0] = null;
            objArr2[1] = null;
        }
    }

    private static Context u(Context context, AttributeSet attributeSet, boolean z10, boolean z11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.m.Y6, 0, 0);
        int resourceId = z10 ? typedArrayObtainStyledAttributes.getResourceId(a.m.Z6, 0) : 0;
        if (z11 && resourceId == 0) {
            resourceId = typedArrayObtainStyledAttributes.getResourceId(a.m.f96138d7, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
        return (resourceId == 0 || ((context instanceof androidx.appcompat.view.d) && ((androidx.appcompat.view.d) context).c() == resourceId)) ? context : new androidx.appcompat.view.d(context, resourceId);
    }

    private void v(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }

    @o0
    protected AppCompatAutoCompleteTextView c(Context context, AttributeSet attributeSet) {
        return new AppCompatAutoCompleteTextView(context, attributeSet);
    }

    @o0
    protected AppCompatButton d(Context context, AttributeSet attributeSet) {
        return new AppCompatButton(context, attributeSet);
    }

    @o0
    protected AppCompatCheckBox e(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckBox(context, attributeSet);
    }

    @o0
    protected AppCompatCheckedTextView f(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckedTextView(context, attributeSet);
    }

    @o0
    protected AppCompatEditText g(Context context, AttributeSet attributeSet) {
        return new AppCompatEditText(context, attributeSet);
    }

    @o0
    protected AppCompatImageButton h(Context context, AttributeSet attributeSet) {
        return new AppCompatImageButton(context, attributeSet);
    }

    @o0
    protected AppCompatImageView i(Context context, AttributeSet attributeSet) {
        return new AppCompatImageView(context, attributeSet);
    }

    @o0
    protected AppCompatMultiAutoCompleteTextView j(Context context, AttributeSet attributeSet) {
        return new AppCompatMultiAutoCompleteTextView(context, attributeSet);
    }

    @o0
    protected AppCompatRadioButton k(Context context, AttributeSet attributeSet) {
        return new AppCompatRadioButton(context, attributeSet);
    }

    @o0
    protected AppCompatRatingBar l(Context context, AttributeSet attributeSet) {
        return new AppCompatRatingBar(context, attributeSet);
    }

    @o0
    protected AppCompatSeekBar m(Context context, AttributeSet attributeSet) {
        return new AppCompatSeekBar(context, attributeSet);
    }

    @o0
    protected AppCompatSpinner n(Context context, AttributeSet attributeSet) {
        return new AppCompatSpinner(context, attributeSet);
    }

    @o0
    protected AppCompatTextView o(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    @o0
    protected AppCompatToggleButton p(Context context, AttributeSet attributeSet) {
        return new AppCompatToggleButton(context, attributeSet);
    }

    @q0
    protected View q(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @q0
    public final View r(@q0 View view, @o0 String str, @o0 Context context, @o0 AttributeSet attributeSet, boolean z10, boolean z11, boolean z12, boolean z13) {
        View viewL;
        Context context2 = (!z10 || view == null) ? context : view.getContext();
        if (z11 || z12) {
            context2 = u(context2, attributeSet, z11, z12);
        }
        if (z13) {
            t1.b(context2);
        }
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1946472170:
                if (str.equals("RatingBar")) {
                    b10 = 0;
                }
                break;
            case -1455429095:
                if (str.equals("CheckedTextView")) {
                    b10 = 1;
                }
                break;
            case -1346021293:
                if (str.equals("MultiAutoCompleteTextView")) {
                    b10 = 2;
                }
                break;
            case -938935918:
                if (str.equals("TextView")) {
                    b10 = 3;
                }
                break;
            case -937446323:
                if (str.equals("ImageButton")) {
                    b10 = 4;
                }
                break;
            case -658531749:
                if (str.equals("SeekBar")) {
                    b10 = 5;
                }
                break;
            case -339785223:
                if (str.equals("Spinner")) {
                    b10 = 6;
                }
                break;
            case 776382189:
                if (str.equals("RadioButton")) {
                    b10 = 7;
                }
                break;
            case 799298502:
                if (str.equals("ToggleButton")) {
                    b10 = 8;
                }
                break;
            case 1125864064:
                if (str.equals("ImageView")) {
                    b10 = 9;
                }
                break;
            case 1413872058:
                if (str.equals("AutoCompleteTextView")) {
                    b10 = 10;
                }
                break;
            case 1601505219:
                if (str.equals("CheckBox")) {
                    b10 = com.google.common.base.c.f81822m;
                }
                break;
            case 1666676343:
                if (str.equals("EditText")) {
                    b10 = com.google.common.base.c.f81823n;
                }
                break;
            case 2001146706:
                if (str.equals("Button")) {
                    b10 = 13;
                }
                break;
        }
        switch (b10) {
            case 0:
                viewL = l(context2, attributeSet);
                break;
            case 1:
                viewL = f(context2, attributeSet);
                break;
            case 2:
                viewL = j(context2, attributeSet);
                break;
            case 3:
                viewL = o(context2, attributeSet);
                break;
            case 4:
                viewL = h(context2, attributeSet);
                break;
            case 5:
                viewL = m(context2, attributeSet);
                break;
            case 6:
                viewL = n(context2, attributeSet);
                break;
            case 7:
                viewL = k(context2, attributeSet);
                break;
            case 8:
                viewL = p(context2, attributeSet);
                break;
            case 9:
                viewL = i(context2, attributeSet);
                break;
            case 10:
                viewL = c(context2, attributeSet);
                break;
            case 11:
                viewL = e(context2, attributeSet);
                break;
            case 12:
                viewL = g(context2, attributeSet);
                break;
            case 13:
                viewL = d(context2, attributeSet);
                break;
            default:
                viewL = null;
                break;
        }
        if (viewL == null && context != context2) {
            viewL = t(context2, str, attributeSet);
        }
        if (viewL != null) {
            b(viewL, attributeSet);
            a(context2, viewL, attributeSet);
        }
        return viewL;
    }
}