package com.androidquery;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.Gallery;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import com.androidquery.b;
import com.androidquery.callback.e;
import com.androidquery.callback.f;
import com.androidquery.util.c;
import com.androidquery.util.d;
import com.androidquery.util.h;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.lang.reflect.Constructor;
import java.nio.channels.FileChannel;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: AbstractAQuery.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b<T extends b<T>> implements d {
    private static final Class<?>[] Y = {View.class};
    private static Class<?>[] Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static Class<?>[] f72765a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final Class<?>[] f72766b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static Class<?>[] f72767c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final Class<?>[] f72768d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static Class<?>[] f72769e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static WeakHashMap<Dialog, Void> f72770f0;
    private View O;
    private Activity P;
    private Context Q;
    protected View R;
    protected Object S;
    protected com.androidquery.auth.a T;
    private f U;
    private Integer V;
    private HttpHost W;
    private Constructor<T> X;

    static {
        Class cls = Long.TYPE;
        Class cls2 = Integer.TYPE;
        Z = new Class[]{AdapterView.class, View.class, cls2, cls};
        f72765a0 = new Class[]{AbsListView.class, cls2};
        f72766b0 = new Class[]{CharSequence.class, cls2, cls2, cls2};
        f72767c0 = new Class[]{cls2, cls2};
        f72768d0 = new Class[]{cls2};
        f72769e0 = new Class[]{cls2, Paint.class};
        f72770f0 = new WeakHashMap<>();
    }

    public b(Activity activity) {
        this.P = activity;
    }

    private View J(int i10) {
        View view = this.O;
        if (view != null) {
            return view.findViewById(i10);
        }
        Activity activity = this.P;
        if (activity != null) {
            return activity.findViewById(i10);
        }
        return null;
    }

    private View K(String str) {
        View childAt;
        View view = this.O;
        if (view != null) {
            return view.findViewWithTag(str);
        }
        Activity activity = this.P;
        if (activity == null || (childAt = ((ViewGroup) activity.findViewById(R.id.content)).getChildAt(0)) == null) {
            return null;
        }
        return childAt.findViewWithTag(str);
    }

    private View L(int... iArr) {
        View viewJ = J(iArr[0]);
        for (int i10 = 1; i10 < iArr.length && viewJ != null; i10++) {
            viewJ = viewJ.findViewById(iArr[i10]);
        }
        return viewJ;
    }

    private Constructor<T> S() {
        if (this.X == null) {
            try {
                this.X = (Constructor<T>) getClass().getConstructor(View.class);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return this.X;
    }

    private T o1() {
        return this;
    }

    private c r1() {
        AbsListView absListView = (AbsListView) this.R;
        c cVar = (c) absListView.getTag(d.f72923w);
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        absListView.setOnScrollListener(cVar2);
        absListView.setTag(d.f72923w, cVar2);
        com.androidquery.util.a.i("set scroll listenr");
        return cVar2;
    }

    private void z1(boolean z10, int i10, boolean z11) {
        View view = this.R;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Context contextT = T();
            if (i10 > 0 && z11) {
                i10 = com.androidquery.util.a.n(contextT, i10);
            }
            if (z10) {
                layoutParams.width = i10;
            } else {
                layoutParams.height = i10;
            }
            this.R.setLayoutParams(layoutParams);
        }
    }

    public <K> T A(String str, Class<K> cls, Object obj, String str2) {
        com.androidquery.callback.b<K> bVar = new com.androidquery.callback.b<>();
        bVar.f1(obj, str2);
        return (T) z(str, cls, bVar);
    }

    public T A0(File file, int i10) {
        return (T) B0(file, true, i10, null);
    }

    public <K> T A1(com.androidquery.callback.b<K> bVar) {
        c(bVar);
        bVar.j();
        return this;
    }

    public T B() {
        Iterator<Dialog> it = f72770f0.keySet().iterator();
        while (it.hasNext()) {
            try {
                it.next().dismiss();
            } catch (Exception unused) {
            }
            it.remove();
        }
        return this;
    }

    public T B0(File file, boolean z10, int i10, com.androidquery.callback.d dVar) {
        if (dVar == null) {
            dVar = new com.androidquery.callback.d();
        }
        com.androidquery.callback.d dVar2 = dVar;
        dVar2.A1(file);
        return (T) K0(file != null ? file.getAbsolutePath() : null, z10, true, i10, 0, dVar2);
    }

    public T B1(int i10, Object obj) {
        View view = this.R;
        if (view != null) {
            view.setTag(i10, obj);
        }
        return this;
    }

    public T C(Dialog dialog) {
        if (dialog != null) {
            try {
                f72770f0.remove(dialog);
                dialog.dismiss();
            } catch (Exception unused) {
            }
        }
        return this;
    }

    public T C0(String str) {
        return (T) G0(str, true, true, 0, 0);
    }

    public T C1(Object obj) {
        View view = this.R;
        if (view != null) {
            view.setTag(obj);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T D(String str, File file, com.androidquery.callback.b<File> bVar) {
        ((com.androidquery.callback.b) bVar.d1(str)).b1(File.class).W0(file);
        return (T) c(bVar);
    }

    public T D0(String str, e eVar) {
        return (T) E0(str, eVar, null);
    }

    public T D1(int i10) {
        View view = this.R;
        if (view instanceof TextView) {
            ((TextView) view).setText(i10);
        }
        return this;
    }

    public T E(String str, File file, Object obj, String str2) {
        com.androidquery.callback.b<File> bVar = new com.androidquery.callback.b<>();
        bVar.f1(obj, str2);
        return (T) D(str, file, bVar);
    }

    protected T E0(String str, e eVar, String str2) {
        if (this.R instanceof ImageView) {
            com.androidquery.callback.d.n1(this.P, T(), (ImageView) this.R, str, this.S, this.T, eVar, this.W, str2);
            l1();
        }
        return this;
    }

    public T E1(int i10, Object... objArr) {
        Context contextT = T();
        if (contextT != null) {
            G1(contextT.getString(i10, objArr));
        }
        return this;
    }

    public T F(boolean z10) {
        View view = this.R;
        if (view != null) {
            view.setEnabled(z10);
        }
        return this;
    }

    public T F0(String str, boolean z10, boolean z11) {
        return (T) G0(str, z10, z11, 0, 0);
    }

    public T F1(Spanned spanned) {
        View view = this.R;
        if (view instanceof TextView) {
            ((TextView) view).setText(spanned);
        }
        return this;
    }

    public T G(int i10, boolean z10) {
        View view = this.R;
        if (view instanceof ExpandableListView) {
            ExpandableListView expandableListView = (ExpandableListView) view;
            if (z10) {
                expandableListView.expandGroup(i10);
                return this;
            }
            expandableListView.collapseGroup(i10);
        }
        return this;
    }

    public T G0(String str, boolean z10, boolean z11, int i10, int i11) {
        return (T) H0(str, z10, z11, i10, i11, null, 0);
    }

    public T G1(CharSequence charSequence) {
        View view = this.R;
        if (view instanceof TextView) {
            ((TextView) view).setText(charSequence);
        }
        return this;
    }

    public T H(boolean z10) {
        ExpandableListView expandableListView;
        ExpandableListAdapter expandableListAdapter;
        View view = this.R;
        if ((view instanceof ExpandableListView) && (expandableListAdapter = (expandableListView = (ExpandableListView) view).getExpandableListAdapter()) != null) {
            int groupCount = expandableListAdapter.getGroupCount();
            for (int i10 = 0; i10 < groupCount; i10++) {
                if (z10) {
                    expandableListView.expandGroup(i10);
                } else {
                    expandableListView.collapseGroup(i10);
                }
            }
        }
        return this;
    }

    public T H0(String str, boolean z10, boolean z11, int i10, int i11, Bitmap bitmap, int i12) {
        return (T) I0(str, z10, z11, i10, i11, bitmap, i12, 0.0f);
    }

    public T H1(CharSequence charSequence, boolean z10) {
        return (z10 && (charSequence == null || charSequence.length() == 0)) ? (T) n0() : (T) G1(charSequence);
    }

    public T I(int i10) {
        return (T) x(J(i10));
    }

    public T I0(String str, boolean z10, boolean z11, int i10, int i11, Bitmap bitmap, int i12, float f10) {
        return (T) J0(str, z10, z11, i10, i11, bitmap, i12, f10, 0, null);
    }

    public T I1(Object obj, String str) {
        View view = this.R;
        if (view instanceof TextView) {
            c cVar = new c();
            cVar.g(obj, str, true, f72766b0);
            ((TextView) view).addTextChangedListener(cVar);
        }
        return this;
    }

    protected T J0(String str, boolean z10, boolean z11, int i10, int i11, Bitmap bitmap, int i12, float f10, int i13, String str2) {
        if (this.R instanceof ImageView) {
            com.androidquery.callback.d.o1(this.P, T(), (ImageView) this.R, str, z10, z11, i10, i11, bitmap, i12, f10, Float.MAX_VALUE, this.S, this.T, this.V.intValue(), i13, this.W, str2);
            l1();
        }
        return this;
    }

    public T J1(int i10) {
        View view = this.R;
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(i10);
        }
        return this;
    }

    public T K0(String str, boolean z10, boolean z11, int i10, int i11, com.androidquery.callback.d dVar) {
        dVar.m2(i10).z1(i11).d1(str).q0(z10).D(z11);
        return (T) z0(dVar);
    }

    public T K1(float f10) {
        View view = this.R;
        if (view instanceof TextView) {
            ((TextView) view).setTextSize(f10);
        }
        return this;
    }

    public View L0(View view, int i10, ViewGroup viewGroup) {
        Integer num;
        if (view != null && (num = (Integer) view.getTag(d.f72924x)) != null && num.intValue() == i10) {
            return view;
        }
        Activity activity = this.P;
        View viewInflate = (activity != null ? activity.getLayoutInflater() : (LayoutInflater) T().getSystemService("layout_inflater")).inflate(i10, viewGroup, false);
        viewInflate.setTag(d.f72924x, Integer.valueOf(i10));
        return viewInflate;
    }

    public T L1(f fVar) {
        this.U = fVar;
        return this;
    }

    public Button M() {
        return (Button) this.R;
    }

    public T M0(String str) {
        File fileN = N(str);
        if (fileN != null) {
            fileN.delete();
        }
        return this;
    }

    public T M1(boolean z10) {
        View view = this.R;
        if (view != null) {
            com.androidquery.util.a.d0(view, z10);
        }
        return this;
    }

    public File N(String str) {
        File fileU = com.androidquery.util.a.u(com.androidquery.util.a.q(T(), 1), str);
        return fileU == null ? com.androidquery.util.a.u(com.androidquery.util.a.q(T(), 0), str) : fileU;
    }

    public T N0() {
        return (T) O1(4);
    }

    public T N1(Typeface typeface) {
        View view = this.R;
        if (view instanceof TextView) {
            ((TextView) view).setTypeface(typeface);
        }
        return this;
    }

    public Bitmap O(int i10) {
        return com.androidquery.callback.d.I1(T(), i10);
    }

    protected <K> T O0(com.androidquery.callback.a<?, K> aVar) {
        com.androidquery.auth.a aVar2 = this.T;
        if (aVar2 != null) {
            aVar.h(aVar2);
        }
        Object obj = this.S;
        if (obj != null) {
            aVar.H0(obj);
        }
        f fVar = this.U;
        if (fVar != null) {
            aVar.a1(fVar);
        }
        Integer num = this.V;
        if (num != null) {
            aVar.E0(num.intValue());
        }
        HttpHost httpHost = this.W;
        if (httpHost != null) {
            aVar.I0(httpHost.getHostName(), this.W.getPort());
        }
        Activity activity = this.P;
        if (activity != null) {
            aVar.e(activity);
        } else {
            aVar.f(T());
        }
        l1();
        return this;
    }

    public T O1(int i10) {
        View view = this.R;
        if (view != null && view.getVisibility() != i10) {
            this.R.setVisibility(i10);
        }
        return this;
    }

    public Bitmap P(String str) {
        return Q(str, 0);
    }

    public Object P0(String str, Class<?>[] clsArr, Object... objArr) {
        Object obj = this.R;
        if (obj == null) {
            obj = this.P;
        }
        return com.androidquery.util.a.C(obj, str, false, false, clsArr, objArr);
    }

    public T P1() {
        return (T) O1(0);
    }

    public Bitmap Q(String str, int i10) {
        File fileN;
        Bitmap bitmapJ1 = com.androidquery.callback.d.J1(str, i10);
        return (bitmapJ1 != null || (fileN = N(str)) == null) ? bitmapJ1 : com.androidquery.callback.d.L1(fileN.getAbsolutePath(), null, i10, true, 0, false);
    }

    public boolean Q0() {
        View view = this.R;
        if (view instanceof CompoundButton) {
            return ((CompoundButton) view).isChecked();
        }
        return false;
    }

    public T Q1(String str) {
        return (T) R1(str, true, false, -16777216);
    }

    public CheckBox R() {
        return (CheckBox) this.R;
    }

    public boolean R0() {
        return this.R != null;
    }

    public T R1(String str, boolean z10, boolean z11, int i10) {
        if (this.R instanceof WebView) {
            p1(1, null);
            new h((WebView) this.R, str, this.S, z10, z11, i10).h();
            this.S = null;
        }
        return this;
    }

    public T S0(AdapterView.OnItemClickListener onItemClickListener) {
        View view = this.R;
        if (view instanceof AdapterView) {
            ((AdapterView) view).setOnItemClickListener(onItemClickListener);
        }
        return this;
    }

    public T S1(int i10) {
        z1(true, i10, true);
        return this;
    }

    public Context T() {
        Activity activity = this.P;
        if (activity != null) {
            return activity;
        }
        View view = this.O;
        return view != null ? view.getContext() : this.Q;
    }

    public T T0(Object obj, String str) {
        c cVar = new c();
        cVar.g(obj, str, true, Z);
        return (T) S0(cVar);
    }

    public T T1(int i10, boolean z10) {
        z1(true, i10, z10);
        return this;
    }

    public EditText U() {
        return (EditText) this.R;
    }

    public T U0(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        View view = this.R;
        if (view instanceof AdapterView) {
            ((AdapterView) view).setOnItemSelectedListener(onItemSelectedListener);
        }
        return this;
    }

    public Editable V() {
        View view = this.R;
        if (view instanceof EditText) {
            return ((EditText) view).getEditableText();
        }
        return null;
    }

    public T V0(Object obj, String str) {
        c cVar = new c();
        cVar.g(obj, str, true, Z);
        return (T) U0(cVar);
    }

    public ExpandableListView W() {
        return (ExpandableListView) this.R;
    }

    public T W0() {
        View view = this.R;
        if (view != null) {
            view.performLongClick();
        }
        return this;
    }

    public Gallery X() {
        return (Gallery) this.R;
    }

    public T X0(View.OnLongClickListener onLongClickListener) {
        View view = this.R;
        if (view != null) {
            view.setOnLongClickListener(onLongClickListener);
        }
        return this;
    }

    public GridView Y() {
        return (GridView) this.R;
    }

    public T Y0(Object obj, String str) {
        c cVar = new c();
        cVar.g(obj, str, true, Y);
        return (T) X0(cVar);
    }

    public ImageView Z() {
        return (ImageView) this.R;
    }

    public File Z0(String str, String str2) {
        Exception exc;
        File fileA;
        File file = null;
        try {
            File fileN = N(str);
            if (fileN == null || (fileA = com.androidquery.util.a.A()) == null) {
                return null;
            }
            File file2 = new File(fileA, str2);
            try {
                file2.createNewFile();
                FileInputStream fileInputStream = new FileInputStream(fileN);
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                FileChannel channel = fileInputStream.getChannel();
                FileChannel channel2 = fileOutputStream.getChannel();
                try {
                    channel.transferTo(0L, channel.size(), channel2);
                    return file2;
                } finally {
                    com.androidquery.util.a.f(fileInputStream);
                    com.androidquery.util.a.f(fileOutputStream);
                    com.androidquery.util.a.f(channel);
                    com.androidquery.util.a.f(channel2);
                }
            } catch (Exception e10) {
                exc = e10;
                file = file2;
            }
        } catch (Exception e11) {
            exc = e11;
        }
        com.androidquery.util.a.k(exc);
        return file;
    }

    public T a(Adapter adapter) {
        View view = this.R;
        if (view instanceof AdapterView) {
            ((AdapterView) view).setAdapter(adapter);
        }
        return this;
    }

    public ListView a0() {
        return (ListView) this.R;
    }

    public T a1(float f10, float f11, float f12, float f13) {
        View view = this.R;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                Context contextT = T();
                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(com.androidquery.util.a.n(contextT, f10), com.androidquery.util.a.n(contextT, f11), com.androidquery.util.a.n(contextT, f12), com.androidquery.util.a.n(contextT, f13));
                this.R.setLayoutParams(layoutParams);
            }
        }
        return this;
    }

    public T b(ExpandableListAdapter expandableListAdapter) {
        View view = this.R;
        if (view instanceof ExpandableListView) {
            ((ExpandableListView) view).setAdapter(expandableListAdapter);
        }
        return this;
    }

    public ProgressBar b0() {
        return (ProgressBar) this.R;
    }

    public T b1(int i10, int i11) {
        Activity activity = this.P;
        if (activity != null) {
            com.androidquery.util.a.C(activity, "overridePendingTransition", false, false, f72767c0, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        return this;
    }

    public <K> T c(com.androidquery.callback.b<K> bVar) {
        return (T) O0(bVar);
    }

    public RatingBar c0() {
        return (RatingBar) this.R;
    }

    public T c1(int i10) {
        View view = this.R;
        while (view != null) {
            if (view.getId() == i10) {
                break;
            }
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        view = null;
        return (T) x(view);
    }

    public <K> T d(String str, Class<K> cls, long j10, com.androidquery.callback.b<K> bVar) {
        bVar.b1(cls).d1(str).D(true).z(j10);
        return (T) c(bVar);
    }

    public SeekBar d0() {
        return (SeekBar) this.R;
    }

    public T d1(int i10) {
        this.V = Integer.valueOf(i10);
        return this;
    }

    public <K> T e(String str, Class<K> cls, long j10, Object obj, String str2) {
        com.androidquery.callback.b<K> bVar = new com.androidquery.callback.b<>();
        bVar.b1(cls);
        bVar.f1(obj, str2);
        bVar.D(true);
        bVar.z(j10);
        return (T) f(str, cls, bVar);
    }

    public Object e0() {
        View view = this.R;
        if (view instanceof AdapterView) {
            return ((AdapterView) view).getSelectedItem();
        }
        return null;
    }

    public T e1(int i10) {
        this.S = J(i10);
        return this;
    }

    public <K> T f(String str, Class<K> cls, com.androidquery.callback.b<K> bVar) {
        bVar.b1(cls).d1(str);
        return (T) c(bVar);
    }

    public int f0() {
        View view = this.R;
        if (view instanceof AdapterView) {
            return ((AdapterView) view).getSelectedItemPosition();
        }
        return -1;
    }

    public T f1(Dialog dialog) {
        this.S = dialog;
        return this;
    }

    public <K> T g(String str, Class<K> cls, Object obj, String str2) {
        com.androidquery.callback.b<K> bVar = new com.androidquery.callback.b<>();
        bVar.b1(cls);
        bVar.f1(obj, str2);
        return (T) f(str, cls, bVar);
    }

    public Spinner g0() {
        return (Spinner) this.R;
    }

    public T g1(Object obj) {
        this.S = obj;
        return this;
    }

    public <K> T h(String str, Map<String, ?> map, Class<K> cls, com.androidquery.callback.b<K> bVar) {
        bVar.b1(cls).d1(str).B0(map);
        return (T) c(bVar);
    }

    public Object h0() {
        View view = this.R;
        if (view != null) {
            return view.getTag();
        }
        return null;
    }

    public T h1(String str, int i10) {
        this.W = new HttpHost(str, i10);
        return this;
    }

    public <K> T i(String str, Map<String, ?> map, Class<K> cls, Object obj, String str2) {
        com.androidquery.callback.b<K> bVar = new com.androidquery.callback.b<>();
        bVar.b1(cls);
        bVar.f1(obj, str2);
        return (T) h(str, map, cls, bVar);
    }

    public Object i0(int i10) {
        View view = this.R;
        if (view != null) {
            return view.getTag(i10);
        }
        return null;
    }

    public <K> T i1(String str, String str2, HttpEntity httpEntity, Class<K> cls, com.androidquery.callback.b<K> bVar) {
        bVar.d1(str).b1(cls).u0(3).e0("Content-Type", str2).A0("%entity", httpEntity);
        return (T) c(bVar);
    }

    public T j() {
        com.androidquery.callback.a.n();
        return this;
    }

    public CharSequence j0() {
        View view = this.R;
        if (view instanceof TextView) {
            return ((TextView) view).getText();
        }
        return null;
    }

    public T j1(float f10) {
        View view = this.R;
        if (view instanceof RatingBar) {
            ((RatingBar) view).setRating(f10);
        }
        return this;
    }

    public T k(int i10) {
        return (T) l(i10, null);
    }

    public TextView k0() {
        return (TextView) this.R;
    }

    public T k1(View view) {
        this.O = view;
        this.R = view;
        l1();
        this.Q = null;
        return this;
    }

    public T l(int i10, Animation.AnimationListener animationListener) {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(T(), i10);
        animationLoadAnimation.setAnimationListener(animationListener);
        return (T) m(animationLoadAnimation);
    }

    public View l0() {
        return this.R;
    }

    protected void l1() {
        this.T = null;
        this.S = null;
        this.U = null;
        this.V = 0;
        this.W = null;
    }

    public T m(Animation animation) {
        View view = this.R;
        if (view != null && animation != null) {
            view.startAnimation(animation);
        }
        return this;
    }

    public WebView m0() {
        return (WebView) this.R;
    }

    public T m1(AbsListView.OnScrollListener onScrollListener) {
        if (this.R instanceof AbsListView) {
            r1().h(onScrollListener);
        }
        return this;
    }

    public T n(com.androidquery.auth.a aVar) {
        this.T = aVar;
        return this;
    }

    public T n0() {
        return (T) O1(8);
    }

    public T n1(Object obj, String str) {
        if (this.R instanceof AbsListView) {
            r1().g(obj, str, true, f72765a0);
        }
        return this;
    }

    public T o(int i10) {
        View view = this.R;
        if (view != null) {
            if (i10 != 0) {
                view.setBackgroundResource(i10);
                return this;
            }
            view.setBackgroundDrawable(null);
        }
        return this;
    }

    public T o0() {
        Activity activity = this.P;
        if (activity != null) {
            activity.getWindow().setFlags(16777216, 16777216);
        }
        return this;
    }

    public T p(int i10) {
        View view = this.R;
        if (view != null) {
            view.setBackgroundColor(i10);
        }
        return this;
    }

    public T p0(int i10) {
        z1(false, i10, true);
        return this;
    }

    public T p1(int i10, Paint paint) {
        View view = this.R;
        if (view != null) {
            com.androidquery.util.a.C(view, "setLayerType", false, false, f72769e0, Integer.valueOf(i10), paint);
        }
        return this;
    }

    public T q(String str, long j10) {
        return (T) e(str, byte[].class, j10, null, null);
    }

    public T q0(int i10, boolean z10) {
        z1(false, i10, z10);
        return this;
    }

    public T q1(int i10) {
        View view = this.R;
        if (view instanceof AbsListView) {
            com.androidquery.util.a.C(view, "setOverScrollMode", false, false, f72768d0, Integer.valueOf(i10));
        }
        return this;
    }

    public T r(boolean z10) {
        View view = this.R;
        if (view instanceof CompoundButton) {
            ((CompoundButton) view).setChecked(z10);
        }
        return this;
    }

    public T r0(int i10) {
        return (T) s0(J(i10));
    }

    public T s() {
        View view = this.R;
        if (view != null) {
            if (view instanceof ImageView) {
                ImageView imageView = (ImageView) view;
                imageView.setImageBitmap(null);
                imageView.setTag(d.f72922v, null);
                return this;
            }
            if (view instanceof WebView) {
                WebView webView = (WebView) view;
                webView.stopLoading();
                webView.clearView();
                webView.setTag(d.f72922v, null);
                return this;
            }
            if (view instanceof TextView) {
                ((TextView) view).setText("");
            }
        }
        return this;
    }

    public T s0(View view) {
        this.R = view;
        l1();
        return this;
    }

    public T s1(int i10) {
        View view = this.R;
        if (view instanceof AdapterView) {
            ((AdapterView) view).setSelection(i10);
        }
        return this;
    }

    public T t() {
        View view = this.R;
        if (view != null) {
            view.performClick();
        }
        return this;
    }

    public T t0(String str) {
        return (T) s0(K(str));
    }

    public boolean t1(int i10, int i11, boolean z10, View view, ViewGroup viewGroup, String str) {
        return c.D(i10, i11, view, viewGroup, str);
    }

    public T u(boolean z10) {
        View view = this.R;
        if (view != null) {
            view.setClickable(z10);
        }
        return this;
    }

    public T u0(int... iArr) {
        return (T) s0(L(iArr));
    }

    public boolean u1(int i10, View view, ViewGroup viewGroup, String str) {
        if (viewGroup instanceof ExpandableListView) {
            throw new IllegalArgumentException("Please use the other shouldDelay methods for expandable list.");
        }
        return c.L(i10, view, viewGroup, str);
    }

    public T v(View.OnClickListener onClickListener) {
        View view = this.R;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
        return this;
    }

    public T v0(int i10) {
        View view = this.R;
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            imageView.setTag(d.f72922v, null);
            if (i10 == 0) {
                imageView.setImageBitmap(null);
                return this;
            }
            imageView.setImageResource(i10);
        }
        return this;
    }

    public boolean v1(int i10, boolean z10, View view, ViewGroup viewGroup, String str) {
        return c.D(i10, -1, view, viewGroup, str);
    }

    public T w(Object obj, String str) {
        c cVar = new c();
        cVar.g(obj, str, true, Y);
        return (T) v(cVar);
    }

    public T w0(Bitmap bitmap) {
        View view = this.R;
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            imageView.setTag(d.f72922v, null);
            imageView.setImageBitmap(bitmap);
        }
        return this;
    }

    @Deprecated
    public boolean w1(View view, ViewGroup viewGroup, String str, float f10) {
        return c.L(-1, view, viewGroup, str);
    }

    protected T x(View view) {
        Exception e10;
        T tNewInstance;
        try {
            tNewInstance = S().newInstance(view);
        } catch (Exception e11) {
            e10 = e11;
            tNewInstance = null;
        }
        try {
            tNewInstance.P = this.P;
            return tNewInstance;
        } catch (Exception e12) {
            e10 = e12;
            e10.printStackTrace();
            return tNewInstance;
        }
    }

    public T x0(Bitmap bitmap, float f10) {
        com.androidquery.callback.d dVar = new com.androidquery.callback.d();
        dVar.Y1(f10);
        dVar.p1(bitmap);
        return (T) z0(dVar);
    }

    @Deprecated
    public boolean x1(View view, ViewGroup viewGroup, String str, float f10, boolean z10) {
        return c.L(-1, view, viewGroup, str);
    }

    public T y() {
        View view = this.R;
        if (view instanceof AdapterView) {
            Adapter adapter = ((AdapterView) view).getAdapter();
            if (adapter instanceof BaseAdapter) {
                ((BaseAdapter) adapter).notifyDataSetChanged();
            }
        }
        return this;
    }

    public T y0(Drawable drawable) {
        View view = this.R;
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            imageView.setTag(d.f72922v, null);
            imageView.setImageDrawable(drawable);
        }
        return this;
    }

    public T y1(Dialog dialog) {
        if (dialog != null) {
            try {
                dialog.show();
                f72770f0.put(dialog, null);
            } catch (Exception unused) {
            }
        }
        return this;
    }

    public <K> T z(String str, Class<K> cls, com.androidquery.callback.b<K> bVar) {
        bVar.d1(str).b1(cls).u0(2);
        return (T) c(bVar);
    }

    public T z0(com.androidquery.callback.d dVar) {
        View view = this.R;
        if (view instanceof ImageView) {
            dVar.P1((ImageView) view);
            O0(dVar);
        }
        return this;
    }

    public b(View view) {
        this.O = view;
        this.R = view;
    }

    public b(Activity activity, View view) {
        this.O = view;
        this.R = view;
        this.P = activity;
    }

    public b(Context context) {
        this.Q = context;
    }
}