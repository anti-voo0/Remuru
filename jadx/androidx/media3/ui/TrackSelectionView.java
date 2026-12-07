package androidx.media3.ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import androidx.media3.common.q4;
import androidx.media3.common.r4;
import androidx.media3.common.x4;
import androidx.media3.ui.TrackSelectionView;
import androidx.media3.ui.u0;
import com.google.common.collect.k6;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class TrackSelectionView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f58048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LayoutInflater f58049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CheckedTextView f58050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CheckedTextView f58051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f58052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<x4.a> f58053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map<q4, r4> f58054g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f58055h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f58056i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d1 f58057j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CheckedTextView[][] f58058k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f58059l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.q0
    private Comparator<c> f58060m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.q0
    private d f58061n;

    private class b implements View.OnClickListener {
        private b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.g(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x4.a f58063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f58064b;

        public c(x4.a aVar, int i10) {
            this.f58063a = aVar;
            this.f58064b = i10;
        }

        public androidx.media3.common.m0 a() {
            return this.f58063a.e(this.f58064b);
        }
    }

    public interface d {
        void a(boolean z10, Map<q4, r4> map);
    }

    public TrackSelectionView(Context context) {
        this(context, null);
    }

    public static Map<q4, r4> c(Map<q4, r4> map, List<x4.a> list, boolean z10) {
        HashMap map2 = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            r4 r4Var = map.get(list.get(i10).d());
            if (r4Var != null && (z10 || map2.isEmpty())) {
                map2.put(r4Var.f48582a, r4Var);
            }
        }
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(View view) {
        if (view == this.f58050c) {
            i();
        } else if (view == this.f58051d) {
            h();
        } else {
            j(view);
        }
        q();
        d dVar = this.f58061n;
        if (dVar != null) {
            dVar.a(d(), e());
        }
    }

    private void h() {
        this.f58059l = false;
        this.f58054g.clear();
    }

    private void i() {
        this.f58059l = true;
        this.f58054g.clear();
    }

    private void j(View view) {
        this.f58059l = false;
        Object tag = view.getTag();
        tag.getClass();
        c cVar = (c) tag;
        q4 q4VarD = cVar.f58063a.d();
        int i10 = cVar.f58064b;
        r4 r4Var = this.f58054g.get(q4VarD);
        if (r4Var == null) {
            if (!this.f58056i && !this.f58054g.isEmpty()) {
                this.f58054g.clear();
            }
            this.f58054g.put(q4VarD, new r4(q4VarD, k6.J(Integer.valueOf(i10))));
            return;
        }
        ArrayList arrayList = new ArrayList(r4Var.f48583b);
        boolean zIsChecked = ((CheckedTextView) view).isChecked();
        boolean zO = o(cVar.f58063a);
        boolean z10 = zO || p();
        if (zIsChecked && z10) {
            arrayList.remove(Integer.valueOf(i10));
            if (arrayList.isEmpty()) {
                this.f58054g.remove(q4VarD);
                return;
            } else {
                this.f58054g.put(q4VarD, new r4(q4VarD, arrayList));
                return;
            }
        }
        if (zIsChecked) {
            return;
        }
        if (!zO) {
            this.f58054g.put(q4VarD, new r4(q4VarD, k6.J(Integer.valueOf(i10))));
        } else {
            arrayList.add(Integer.valueOf(i10));
            this.f58054g.put(q4VarD, new r4(q4VarD, arrayList));
        }
    }

    private boolean o(x4.a aVar) {
        return this.f58055h && aVar.h();
    }

    private boolean p() {
        return this.f58056i && this.f58053f.size() > 1;
    }

    private void q() {
        this.f58050c.setChecked(this.f58059l);
        this.f58051d.setChecked(!this.f58059l && this.f58054g.isEmpty());
        for (int i10 = 0; i10 < this.f58058k.length; i10++) {
            r4 r4Var = this.f58054g.get(this.f58053f.get(i10).d());
            int i11 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.f58058k[i10];
                if (i11 < checkedTextViewArr.length) {
                    if (r4Var != null) {
                        Object tag = checkedTextViewArr[i11].getTag();
                        tag.getClass();
                        this.f58058k[i10][i11].setChecked(r4Var.f48583b.contains(Integer.valueOf(((c) tag).f58064b)));
                    } else {
                        checkedTextViewArr[i11].setChecked(false);
                    }
                    i11++;
                }
            }
        }
    }

    private void r() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        if (this.f58053f.isEmpty()) {
            this.f58050c.setEnabled(false);
            this.f58051d.setEnabled(false);
            return;
        }
        this.f58050c.setEnabled(true);
        this.f58051d.setEnabled(true);
        this.f58058k = new CheckedTextView[this.f58053f.size()][];
        boolean zP = p();
        for (int i10 = 0; i10 < this.f58053f.size(); i10++) {
            x4.a aVar = this.f58053f.get(i10);
            boolean zO = o(aVar);
            CheckedTextView[][] checkedTextViewArr = this.f58058k;
            int i11 = aVar.f49183a;
            checkedTextViewArr[i10] = new CheckedTextView[i11];
            c[] cVarArr = new c[i11];
            for (int i12 = 0; i12 < aVar.f49183a; i12++) {
                cVarArr[i12] = new c(aVar, i12);
            }
            Comparator<c> comparator = this.f58060m;
            if (comparator != null) {
                Arrays.sort(cVarArr, comparator);
            }
            for (int i13 = 0; i13 < i11; i13++) {
                if (i13 == 0) {
                    addView(this.f58049b.inflate(u0.i.f58410b, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.f58049b.inflate((zO || zP) ? R.layout.simple_list_item_multiple_choice : R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView.setBackgroundResource(this.f58048a);
                checkedTextView.setText(this.f58057j.a(cVarArr[i13].a()));
                checkedTextView.setTag(cVarArr[i13]);
                if (aVar.n(i13, false)) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setOnClickListener(this.f58052e);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.f58058k[i10][i13] = checkedTextView;
                addView(checkedTextView);
            }
        }
        q();
    }

    public boolean d() {
        return this.f58059l;
    }

    public Map<q4, r4> e() {
        return this.f58054g;
    }

    public void f(List<x4.a> list, boolean z10, Map<q4, r4> map, @androidx.annotation.q0 final Comparator<androidx.media3.common.m0> comparator, @androidx.annotation.q0 d dVar) {
        this.f58059l = z10;
        this.f58060m = comparator == null ? null : new Comparator() { // from class: androidx.media3.ui.h1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return comparator.compare(((TrackSelectionView.c) obj).a(), ((TrackSelectionView.c) obj2).a());
            }
        };
        this.f58061n = dVar;
        this.f58053f.clear();
        this.f58053f.addAll(list);
        this.f58054g.clear();
        this.f58054g.putAll(c(map, list, this.f58056i));
        r();
    }

    public void k(boolean z10) {
        if (this.f58055h != z10) {
            this.f58055h = z10;
            r();
        }
    }

    public void l(boolean z10) {
        if (this.f58056i != z10) {
            this.f58056i = z10;
            if (!z10 && this.f58054g.size() > 1) {
                Map<q4, r4> mapC = c(this.f58054g, this.f58053f, false);
                this.f58054g.clear();
                this.f58054g.putAll(mapC);
            }
            r();
        }
    }

    public void m(boolean z10) {
        this.f58050c.setVisibility(z10 ? 0 : 8);
    }

    public void n(d1 d1Var) {
        d1Var.getClass();
        this.f58057j = d1Var;
        r();
    }

    public TrackSelectionView(Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TrackSelectionView(Context context, @androidx.annotation.q0 AttributeSet attributeSet, @androidx.annotation.f int i10) {
        super(context, attributeSet, i10);
        setOrientation(1);
        setSaveFromParentEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.f58048a = resourceId;
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f58049b = layoutInflaterFrom;
        b bVar = new b();
        this.f58052e = bVar;
        this.f58057j = new h(getResources());
        this.f58053f = new ArrayList();
        this.f58054g = new HashMap();
        CheckedTextView checkedTextView = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f58050c = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(u0.k.J);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(bVar);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(layoutInflaterFrom.inflate(u0.i.f58410b, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f58051d = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(u0.k.I);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(bVar);
        addView(checkedTextView2);
    }
}