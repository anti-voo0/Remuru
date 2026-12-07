package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.appcompat.widget.e2;
import androidx.customview.view.AbsSavedState;
import d.a;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements androidx.appcompat.view.c {

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    static final boolean f2523f3 = false;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    static final o f2526i3;
    private final Intent A2;
    final SearchAutoComplete B;
    private final CharSequence B2;
    private final View C;
    private m C2;
    private final View D;
    private l D2;
    private final View E;
    View.OnFocusChangeListener E2;
    final ImageView F;
    private n F2;
    final ImageView G;
    private View.OnClickListener G2;
    final ImageView H;
    private boolean H2;
    final ImageView I;
    private boolean I2;
    androidx.cursoradapter.widget.a J2;
    private boolean K2;
    private final View L;
    private CharSequence L2;
    private p M;
    private boolean M2;
    private boolean N2;
    private int O2;
    private boolean P2;
    private Rect Q;
    private int[] Q1;
    private CharSequence Q2;
    private CharSequence R2;
    private boolean S2;
    private int T2;
    SearchableInfo U2;
    private Bundle V2;
    private final Runnable W2;
    private Runnable X2;
    private final WeakHashMap<String, Drawable.ConstantState> Y2;
    private final View.OnClickListener Z2;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    View.OnKeyListener f2527a3;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    private final TextView.OnEditorActionListener f2528b3;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    private final AdapterView.OnItemClickListener f2529c3;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    private final AdapterView.OnItemSelectedListener f2530d3;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    private TextWatcher f2531e3;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private Rect f2532p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private int[] f2533p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private final ImageView f2534p2;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private final Drawable f2535w2;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private final int f2536x2;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private final int f2537y2;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private final Intent f2538z2;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    private static final String f2525h3 = "nm";

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    static final String f2524g3 = "SearchView";

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f2539c;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("SearchView.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" isIconified=");
            return androidx.appcompat.app.h.a(sb2, this.f2539c, "}");
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Boolean.valueOf(this.f2539c));
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2539c = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f2540e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private SearchView f2541f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f2542g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final Runnable f2543h;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.l();
            }
        }

        public SearchAutoComplete(Context context) {
            this(context, null);
        }

        private int d() {
            Configuration configuration = getResources().getConfiguration();
            int i10 = configuration.screenWidthDp;
            int i11 = configuration.screenHeightDp;
            if (i10 >= 960 && i11 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i10 < 600) {
                return (i10 < 640 || i11 < 480) ? 160 : 192;
            }
            return 192;
        }

        void b() {
            if (Build.VERSION.SDK_INT < 29) {
                SearchView.f2526i3.c(this);
                return;
            }
            k.b(this, 1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        boolean e() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f2540e <= 0 || super.enoughToFilter();
        }

        void f(boolean z10) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z10) {
                this.f2542g = false;
                removeCallbacks(this.f2543h);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f2542g = true;
                    return;
                }
                this.f2542g = false;
                removeCallbacks(this.f2543h);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        void h(SearchView searchView) {
            this.f2541f = searchView;
        }

        void l() {
            if (this.f2542g) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f2542g = false;
            }
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f2542g) {
                removeCallbacks(this.f2543h);
                post(this.f2543h);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, d(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z10, int i10, Rect rect) {
            super.onFocusChanged(z10, i10, rect);
            this.f2541f.Q0();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
            if (i10 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f2541f.clearFocus();
                        f(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i10, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z10) {
            super.onWindowFocusChanged(z10);
            if (z10 && this.f2541f.hasFocus() && getVisibility() == 0) {
                this.f2542g = true;
                if (SearchView.B0(getContext())) {
                    b();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence charSequence) {
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i10) {
            super.setThreshold(i10);
            this.f2540e = i10;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, a.b.S);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f2543h = new a();
            this.f2540e = getThreshold();
        }
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            SearchView.this.P0(charSequence);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.n1();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.cursoradapter.widget.a aVar = SearchView.this.J2;
            if (aVar instanceof p1) {
                aVar.b(null);
            }
        }
    }

    class d implements View.OnFocusChangeListener {
        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.E2;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z10);
            }
        }
    }

    class e implements View.OnLayoutChangeListener {
        e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            SearchView.this.f0();
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.F) {
                searchView.M0();
                return;
            }
            if (view == searchView.H) {
                searchView.I0();
                return;
            }
            if (view == searchView.G) {
                searchView.N0();
            } else if (view == searchView.I) {
                searchView.R0();
            } else if (view == searchView.B) {
                searchView.l0();
            }
        }
    }

    class g implements View.OnKeyListener {
        g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i10, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.U2 == null) {
                return false;
            }
            if (searchView.B.isPopupShowing() && SearchView.this.B.getListSelection() != -1) {
                return SearchView.this.O0(view, i10, keyEvent);
            }
            if (SearchView.this.B.e() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i10 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.G0(0, null, searchView2.B.getText().toString());
            return true;
        }
    }

    class h implements TextView.OnEditorActionListener {
        h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            SearchView.this.N0();
            return true;
        }
    }

    class i implements AdapterView.OnItemClickListener {
        i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.J0(i10, 0, null);
        }
    }

    class j implements AdapterView.OnItemSelectedListener {
        j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.K0(i10);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    @androidx.annotation.x0(29)
    static class k {
        private k() {
        }

        @androidx.annotation.u
        static void a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        @androidx.annotation.u
        static void b(SearchAutoComplete searchAutoComplete, int i10) {
            searchAutoComplete.setInputMethodMode(i10);
        }
    }

    public interface l {
        boolean a();
    }

    public interface m {
        boolean a(String str);

        boolean b(String str);
    }

    public interface n {
        boolean a(int i10);

        boolean b(int i10);
    }

    private static class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Method f2555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f2556b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Method f2557c;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        o() {
            this.f2555a = null;
            this.f2556b = null;
            this.f2557c = null;
            d();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                this.f2555a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                this.f2556b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f2557c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        private static void d() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        void a(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f2556b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        void b(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f2555a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        void c(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f2557c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    private static class p extends TouchDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f2558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f2559b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Rect f2560c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Rect f2561d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f2562e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f2563f;

        public p(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f2562e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f2559b = new Rect();
            this.f2561d = new Rect();
            this.f2560c = new Rect();
            a(rect, rect2);
            this.f2558a = view;
        }

        public void a(Rect rect, Rect rect2) {
            this.f2559b.set(rect);
            this.f2561d.set(rect);
            Rect rect3 = this.f2561d;
            int i10 = this.f2562e;
            rect3.inset(-i10, -i10);
            this.f2560c.set(rect2);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z10;
            boolean z11;
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z12 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z11 = this.f2563f;
                    if (z11 && !this.f2561d.contains(x10, y10)) {
                        z12 = z11;
                        z10 = false;
                    }
                } else {
                    if (action == 3) {
                        z11 = this.f2563f;
                        this.f2563f = false;
                    }
                    z10 = true;
                    z12 = false;
                }
                z12 = z11;
                z10 = true;
            } else if (this.f2559b.contains(x10, y10)) {
                this.f2563f = true;
                z10 = true;
            } else {
                z10 = true;
                z12 = false;
            }
            if (!z12) {
                return false;
            }
            if (!z10 || this.f2560c.contains(x10, y10)) {
                Rect rect = this.f2560c;
                motionEvent.setLocation(x10 - rect.left, y10 - rect.top);
            } else {
                motionEvent.setLocation(this.f2558a.getWidth() / 2, this.f2558a.getHeight() / 2);
            }
            return this.f2558a.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        f2526i3 = Build.VERSION.SDK_INT < 29 ? new o() : null;
    }

    public SearchView(@androidx.annotation.o0 Context context) {
        this(context, null);
    }

    static boolean B0(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private boolean D0() {
        return (this.K2 || this.P2) && !A0();
    }

    private void F0(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException unused) {
            intent.toString();
        }
    }

    private boolean H0(int i10, int i11, String str) {
        Cursor cursorC = this.J2.c();
        if (cursorC == null || !cursorC.moveToPosition(i10)) {
            return false;
        }
        F0(h0(cursorC, i11, str));
        return true;
    }

    private void S0() {
        post(this.W2);
    }

    private void T0(int i10) {
        Editable text = this.B.getText();
        Cursor cursorC = this.J2.c();
        if (cursorC == null) {
            return;
        }
        if (!cursorC.moveToPosition(i10)) {
            f1(text);
            return;
        }
        CharSequence charSequenceA = this.J2.a(cursorC);
        if (charSequenceA != null) {
            f1(charSequenceA);
        } else {
            f1(text);
        }
    }

    private void f1(CharSequence charSequence) {
        this.B.setText(charSequence);
        this.B.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    private Intent g0(String str, Uri uri, String str2, String str3, int i10, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.R2);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.V2;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i10 != 0) {
            intent.putExtra("action_key", i10);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.U2.getSearchActivity());
        return intent;
    }

    private Intent h0(Cursor cursor, int i10, String str) {
        String strU;
        try {
            try {
                String strU2 = p1.u(cursor, "suggest_intent_action");
                if (strU2 == null) {
                    strU2 = this.U2.getSuggestIntentAction();
                }
                if (strU2 == null) {
                    strU2 = "android.intent.action.SEARCH";
                }
                String str2 = strU2;
                String strU3 = p1.u(cursor, "suggest_intent_data");
                if (strU3 == null) {
                    strU3 = this.U2.getSuggestIntentData();
                }
                if (strU3 != null && (strU = p1.u(cursor, "suggest_intent_data_id")) != null) {
                    strU3 = strU3 + "/" + Uri.encode(strU);
                }
                return g0(str2, strU3 == null ? null : Uri.parse(strU3), p1.u(cursor, "suggest_intent_extra_data"), p1.u(cursor, "suggest_intent_query"), i10, str);
            } catch (RuntimeException unused) {
                cursor.getPosition();
                return null;
            }
        } catch (RuntimeException unused2) {
            return null;
        }
    }

    private Intent i0(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.V2;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    private Intent j0(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    private void k0() {
        this.B.dismissDropDown();
    }

    private void m0(View view, Rect rect) {
        view.getLocationInWindow(this.f2533p1);
        getLocationInWindow(this.Q1);
        int[] iArr = this.f2533p1;
        int i10 = iArr[1];
        int[] iArr2 = this.Q1;
        int i11 = i10 - iArr2[1];
        int i12 = iArr[0] - iArr2[0];
        rect.set(i12, i11, view.getWidth() + i12, view.getHeight() + i11);
    }

    private void m1() {
        boolean zIsEmpty = TextUtils.isEmpty(this.B.getText());
        this.H.setVisibility(!zIsEmpty || (this.H2 && !this.S2) ? 0 : 8);
        Drawable drawable = this.H.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    private CharSequence n0(CharSequence charSequence) {
        if (!this.H2 || this.f2535w2 == null) {
            return charSequence;
        }
        int textSize = (int) (((double) this.B.getTextSize()) * 1.25d);
        this.f2535w2.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f2535w2), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private void o1() {
        CharSequence charSequenceU0 = u0();
        SearchAutoComplete searchAutoComplete = this.B;
        if (charSequenceU0 == null) {
            charSequenceU0 = "";
        }
        searchAutoComplete.setHint(n0(charSequenceU0));
    }

    private void p1() {
        this.B.setThreshold(this.U2.getSuggestThreshold());
        this.B.setImeOptions(this.U2.getImeOptions());
        int inputType = this.U2.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.U2.getSuggestAuthority() != null) {
                inputType |= org.objectweb.asm.w.f117662f;
            }
        }
        this.B.setInputType(inputType);
        androidx.cursoradapter.widget.a aVar = this.J2;
        if (aVar != null) {
            aVar.b(null);
        }
        if (this.U2.getSuggestAuthority() != null) {
            p1 p1Var = new p1(getContext(), this, this.U2, this.Y2);
            this.J2 = p1Var;
            this.B.setAdapter(p1Var);
            ((p1) this.J2).E(this.M2 ? 2 : 1);
        }
    }

    private void q1() {
        this.E.setVisibility((D0() && (this.G.getVisibility() == 0 || this.I.getVisibility() == 0)) ? 0 : 8);
    }

    private int r0() {
        return getContext().getResources().getDimensionPixelSize(a.e.f95707c0);
    }

    private void r1(boolean z10) {
        this.G.setVisibility((this.K2 && D0() && hasFocus() && (z10 || !this.P2)) ? 0 : 8);
    }

    private int s0() {
        return getContext().getResources().getDimensionPixelSize(a.e.f95709d0);
    }

    private void s1(boolean z10) {
        this.I2 = z10;
        int i10 = 8;
        int i11 = z10 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.B.getText());
        this.F.setVisibility(i11);
        r1(!zIsEmpty);
        this.C.setVisibility(z10 ? 8 : 0);
        if (this.f2534p2.getDrawable() != null && !this.H2) {
            i10 = 0;
        }
        this.f2534p2.setVisibility(i10);
        m1();
        t1(zIsEmpty);
        q1();
    }

    private void t1(boolean z10) {
        int i10 = 8;
        if (this.P2 && !A0() && z10) {
            this.G.setVisibility(8);
            i10 = 0;
        }
        this.I.setVisibility(i10);
    }

    private boolean y0() {
        SearchableInfo searchableInfo = this.U2;
        if (searchableInfo != null && searchableInfo.getVoiceSearchEnabled()) {
            Intent intent = this.U2.getVoiceSearchLaunchWebSearch() ? this.f2538z2 : this.U2.getVoiceSearchLaunchRecognizer() ? this.A2 : null;
            if (intent != null && getContext().getPackageManager().resolveActivity(intent, 65536) != null) {
                return true;
            }
        }
        return false;
    }

    public boolean A0() {
        return this.I2;
    }

    public boolean C0() {
        return this.M2;
    }

    public boolean E0() {
        return this.K2;
    }

    void G0(int i10, String str, String str2) {
        getContext().startActivity(g0("android.intent.action.SEARCH", null, null, str2, i10, str));
    }

    void I0() {
        if (!TextUtils.isEmpty(this.B.getText())) {
            this.B.setText("");
            this.B.requestFocus();
            this.B.f(true);
        } else if (this.H2) {
            l lVar = this.D2;
            if (lVar == null || !lVar.a()) {
                clearFocus();
                s1(true);
            }
        }
    }

    boolean J0(int i10, int i11, String str) {
        n nVar = this.F2;
        if (nVar != null && nVar.b(i10)) {
            return false;
        }
        H0(i10, 0, null);
        this.B.f(false);
        k0();
        return true;
    }

    boolean K0(int i10) {
        n nVar = this.F2;
        if (nVar != null && nVar.a(i10)) {
            return false;
        }
        T0(i10);
        return true;
    }

    protected void L0(@androidx.annotation.q0 CharSequence charSequence) {
        f1(charSequence);
    }

    void M0() {
        s1(false);
        this.B.requestFocus();
        this.B.f(true);
        View.OnClickListener onClickListener = this.G2;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    void N0() {
        Editable text = this.B.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        m mVar = this.C2;
        if (mVar == null || !mVar.b(text.toString())) {
            if (this.U2 != null) {
                G0(0, null, text.toString());
            }
            this.B.f(false);
            k0();
        }
    }

    boolean O0(View view, int i10, KeyEvent keyEvent) {
        if (this.U2 != null && this.J2 != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i10 == 66 || i10 == 84 || i10 == 61) {
                return J0(this.B.getListSelection(), 0, null);
            }
            if (i10 == 21 || i10 == 22) {
                this.B.setSelection(i10 == 21 ? 0 : this.B.length());
                this.B.setListSelection(0);
                this.B.clearListSelection();
                this.B.b();
                return true;
            }
            if (i10 == 19) {
                this.B.getListSelection();
                return false;
            }
        }
        return false;
    }

    void P0(CharSequence charSequence) {
        Editable text = this.B.getText();
        this.R2 = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        r1(!zIsEmpty);
        t1(zIsEmpty);
        m1();
        q1();
        if (this.C2 != null && !TextUtils.equals(charSequence, this.Q2)) {
            this.C2.a(charSequence.toString());
        }
        this.Q2 = charSequence.toString();
    }

    void Q0() {
        s1(A0());
        S0();
        if (this.B.hasFocus()) {
            l0();
        }
    }

    void R0() {
        SearchableInfo searchableInfo = this.U2;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                getContext().startActivity(j0(this.f2538z2, searchableInfo));
            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                getContext().startActivity(i0(this.A2, searchableInfo));
            }
        } catch (ActivityNotFoundException unused) {
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void U0(Bundle bundle) {
        this.V2 = bundle;
    }

    public void V0(boolean z10) {
        if (z10) {
            I0();
        } else {
            M0();
        }
    }

    public void W0(boolean z10) {
        if (this.H2 == z10) {
            return;
        }
        this.H2 = z10;
        s1(z10);
        o1();
    }

    public void X0(int i10) {
        this.B.setImeOptions(i10);
    }

    public void Y0(int i10) {
        this.B.setInputType(i10);
    }

    public void Z0(int i10) {
        this.O2 = i10;
        requestLayout();
    }

    public void a1(l lVar) {
        this.D2 = lVar;
    }

    public void b1(View.OnFocusChangeListener onFocusChangeListener) {
        this.E2 = onFocusChangeListener;
    }

    public void c1(m mVar) {
        this.C2 = mVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.N2 = true;
        super.clearFocus();
        this.B.clearFocus();
        this.B.f(false);
        this.N2 = false;
    }

    public void d1(View.OnClickListener onClickListener) {
        this.G2 = onClickListener;
    }

    @Override // androidx.appcompat.view.c
    public void e() {
        g1("", false);
        clearFocus();
        s1(true);
        this.B.setImeOptions(this.T2);
        this.S2 = false;
    }

    public void e1(n nVar) {
        this.F2 = nVar;
    }

    void f0() {
        if (this.L.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.D.getPaddingLeft();
            Rect rect = new Rect();
            boolean zB = k2.b(this);
            int dimensionPixelSize = this.H2 ? resources.getDimensionPixelSize(a.e.Q) + resources.getDimensionPixelSize(a.e.P) : 0;
            this.B.getDropDownBackground().getPadding(rect);
            this.B.setDropDownHorizontalOffset(zB ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            this.B.setDropDownWidth((((this.L.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    @Override // androidx.appcompat.view.c
    public void g() {
        if (this.S2) {
            return;
        }
        this.S2 = true;
        int imeOptions = this.B.getImeOptions();
        this.T2 = imeOptions;
        this.B.setImeOptions(imeOptions | androidx.compose.runtime.composer.linkbuffer.f.f30044c);
        this.B.setText("");
        V0(false);
    }

    public void g1(CharSequence charSequence, boolean z10) {
        this.B.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.B;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.R2 = charSequence;
        }
        if (!z10 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        N0();
    }

    public void h1(@androidx.annotation.q0 CharSequence charSequence) {
        this.L2 = charSequence;
        o1();
    }

    public void i1(boolean z10) {
        this.M2 = z10;
        androidx.cursoradapter.widget.a aVar = this.J2;
        if (aVar instanceof p1) {
            ((p1) aVar).E(z10 ? 2 : 1);
        }
    }

    public void j1(SearchableInfo searchableInfo) {
        this.U2 = searchableInfo;
        if (searchableInfo != null) {
            p1();
            o1();
        }
        boolean zY0 = y0();
        this.P2 = zY0;
        if (zY0) {
            this.B.setPrivateImeOptions("nm");
        }
        s1(A0());
    }

    public void k1(boolean z10) {
        this.K2 = z10;
        s1(A0());
    }

    void l0() {
        if (Build.VERSION.SDK_INT >= 29) {
            k.a(this.B);
            return;
        }
        o oVar = f2526i3;
        oVar.b(this.B);
        oVar.a(this.B);
    }

    public void l1(androidx.cursoradapter.widget.a aVar) {
        this.J2 = aVar;
        this.B.setAdapter(aVar);
    }

    void n1() {
        int[] iArr = this.B.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.D.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.E.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public int o0() {
        return this.B.getImeOptions();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.W2);
        post(this.X2);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            m0(this.B, this.Q);
            Rect rect = this.f2532p0;
            Rect rect2 = this.Q;
            rect.set(rect2.left, 0, rect2.right, i13 - i11);
            p pVar = this.M;
            if (pVar != null) {
                pVar.a(this.f2532p0, this.Q);
                return;
            }
            p pVar2 = new p(this.f2532p0, this.Q, this.B);
            this.M = pVar2;
            setTouchDelegate(pVar2);
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12;
        if (A0()) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == Integer.MIN_VALUE) {
            int i13 = this.O2;
            size = i13 > 0 ? Math.min(i13, size) : Math.min(s0(), size);
        } else if (mode == 0) {
            size = this.O2;
            if (size <= 0) {
                size = s0();
            }
        } else if (mode == 1073741824 && (i12 = this.O2) > 0) {
            size = Math.min(i12, size);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(r0(), size2);
        } else if (mode2 == 0) {
            size2 = r0();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        s1(savedState.f2539c);
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f2539c = A0();
        return savedState;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        S0();
    }

    public int p0() {
        return this.B.getInputType();
    }

    public int q0() {
        return this.O2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i10, Rect rect) {
        if (this.N2 || !isFocusable()) {
            return false;
        }
        if (A0()) {
            return super.requestFocus(i10, rect);
        }
        boolean zRequestFocus = this.B.requestFocus(i10, rect);
        if (zRequestFocus) {
            s1(false);
        }
        return zRequestFocus;
    }

    public CharSequence t0() {
        return this.B.getText();
    }

    @androidx.annotation.q0
    public CharSequence u0() {
        CharSequence charSequence = this.L2;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.U2;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.B2 : getContext().getText(this.U2.getHintId());
    }

    int v0() {
        return this.f2537y2;
    }

    int w0() {
        return this.f2536x2;
    }

    public androidx.cursoradapter.widget.a x0() {
        return this.J2;
    }

    public boolean z0() {
        return this.H2;
    }

    public SearchView(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.b.N2);
    }

    public SearchView(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.Q = new Rect();
        this.f2532p0 = new Rect();
        this.f2533p1 = new int[2];
        this.Q1 = new int[2];
        this.W2 = new b();
        this.X2 = new c();
        this.Y2 = new WeakHashMap<>();
        f fVar = new f();
        this.Z2 = fVar;
        this.f2527a3 = new g();
        h hVar = new h();
        this.f2528b3 = hVar;
        i iVar = new i();
        this.f2529c3 = iVar;
        j jVar = new j();
        this.f2530d3 = jVar;
        this.f2531e3 = new a();
        w1 w1VarG = w1.G(context, attributeSet, a.m.f96118b5, i10, 0);
        androidx.core.view.y1.G1(this, context, a.m.f96118b5, attributeSet, w1VarG.B(), i10, 0);
        LayoutInflater.from(context).inflate(w1VarG.u(a.m.f96305x5, a.j.f95894z), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(a.g.f95815e0);
        this.B = searchAutoComplete;
        searchAutoComplete.h(this);
        this.C = findViewById(a.g.f95807a0);
        View viewFindViewById = findViewById(a.g.f95813d0);
        this.D = viewFindViewById;
        View viewFindViewById2 = findViewById(a.g.f95835o0);
        this.E = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(a.g.Y);
        this.F = imageView;
        ImageView imageView2 = (ImageView) findViewById(a.g.f95809b0);
        this.G = imageView2;
        ImageView imageView3 = (ImageView) findViewById(a.g.Z);
        this.H = imageView3;
        ImageView imageView4 = (ImageView) findViewById(a.g.f95817f0);
        this.I = imageView4;
        ImageView imageView5 = (ImageView) findViewById(a.g.f95811c0);
        this.f2534p2 = imageView5;
        viewFindViewById.setBackground(w1VarG.h(a.m.f96313y5));
        viewFindViewById2.setBackground(w1VarG.h(a.m.D5));
        imageView.setImageDrawable(w1VarG.h(a.m.B5));
        imageView2.setImageDrawable(w1VarG.h(a.m.f96273t5));
        imageView3.setImageDrawable(w1VarG.h(a.m.f96233o5));
        imageView4.setImageDrawable(w1VarG.h(a.m.G5));
        imageView5.setImageDrawable(w1VarG.h(a.m.B5));
        this.f2535w2 = w1VarG.h(a.m.A5);
        e2.a.a(imageView, getResources().getString(a.k.f95916v));
        this.f2536x2 = w1VarG.u(a.m.E5, a.j.f95893y);
        this.f2537y2 = w1VarG.u(a.m.f96241p5, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.f2531e3);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.f2527a3);
        searchAutoComplete.setOnFocusChangeListener(new d());
        W0(w1VarG.a(a.m.f96297w5, true));
        int iG = w1VarG.g(a.m.f96145e5, -1);
        if (iG != -1) {
            Z0(iG);
        }
        this.B2 = w1VarG.x(a.m.f96257r5);
        this.L2 = w1VarG.x(a.m.f96321z5);
        int iO = w1VarG.o(a.m.f96181i5, -1);
        if (iO != -1) {
            X0(iO);
        }
        int iO2 = w1VarG.o(a.m.f96172h5, -1);
        if (iO2 != -1) {
            Y0(iO2);
        }
        setFocusable(w1VarG.a(a.m.f96136d5, true));
        w1VarG.I();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f2538z2 = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.A2 = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.L = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new e());
        }
        s1(this.H2);
        o1();
    }
}