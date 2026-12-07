package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import d.a;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: SuggestionsAdapter.java */
/* JADX INFO: loaded from: classes.dex */
class p1 extends androidx.cursoradapter.widget.c implements View.OnClickListener {
    private static final boolean C = false;
    private static final String D = "SuggestionsAdapter";
    private static final int E = 50;
    static final int F = 0;
    static final int G = 1;
    static final int H = 2;
    static final int I = -1;
    private int A;
    private int B;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final SearchView f2959o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final SearchableInfo f2960p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f2961q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final WeakHashMap<String, Drawable.ConstantState> f2962r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f2963s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f2964t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f2965u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ColorStateList f2966v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f2967w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f2968x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f2969y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f2970z;

    /* JADX INFO: compiled from: SuggestionsAdapter.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f2971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextView f2972b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ImageView f2973c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ImageView f2974d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ImageView f2975e;

        public a(View view) {
            this.f2971a = (TextView) view.findViewById(R.id.text1);
            this.f2972b = (TextView) view.findViewById(R.id.text2);
            this.f2973c = (ImageView) view.findViewById(R.id.icon1);
            this.f2974d = (ImageView) view.findViewById(R.id.icon2);
            this.f2975e = (ImageView) view.findViewById(a.g.f95856z);
        }
    }

    public p1(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.w0(), (Cursor) null, true);
        this.f2964t = false;
        this.f2965u = 1;
        this.f2967w = -1;
        this.f2968x = -1;
        this.f2969y = -1;
        this.f2970z = -1;
        this.A = -1;
        this.B = -1;
        this.f2959o = searchView;
        this.f2960p = searchableInfo;
        this.f2963s = searchView.v0();
        this.f2961q = context;
        this.f2962r = weakHashMap;
    }

    private Drawable A(Cursor cursor) {
        int i10 = this.A;
        if (i10 == -1) {
            return null;
        }
        return y(cursor.getString(i10));
    }

    private static String D(Cursor cursor, int i10) {
        if (i10 == -1) {
            return null;
        }
        try {
            return cursor.getString(i10);
        } catch (Exception unused) {
            return null;
        }
    }

    private void F(ImageView imageView, Drawable drawable, int i10) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i10);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    private void G(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    private void H(String str, Drawable drawable) {
        if (drawable != null) {
            this.f2962r.put(str, drawable.getConstantState());
        }
    }

    private void I(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    private Drawable p(String str) {
        Drawable.ConstantState constantState = this.f2962r.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    private CharSequence r(CharSequence charSequence) {
        if (this.f2966v == null) {
            TypedValue typedValue = new TypedValue();
            this.f2961q.getTheme().resolveAttribute(a.b.f95637x3, typedValue, true);
            this.f2966v = this.f2961q.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f2966v, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    private Drawable s(ComponentName componentName) {
        PackageManager packageManager = this.f2961q.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 128);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            componentName.flattenToShortString();
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.toString();
            return null;
        }
    }

    private Drawable t(ComponentName componentName) {
        String strFlattenToShortString = componentName.flattenToShortString();
        if (!this.f2962r.containsKey(strFlattenToShortString)) {
            Drawable drawableS = s(componentName);
            this.f2962r.put(strFlattenToShortString, drawableS != null ? drawableS.getConstantState() : null);
            return drawableS;
        }
        Drawable.ConstantState constantState = this.f2962r.get(strFlattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.f2961q.getResources());
    }

    public static String u(Cursor cursor, String str) {
        return D(cursor, cursor.getColumnIndex(str));
    }

    private Drawable v() {
        Drawable drawableT = t(this.f2960p.getSearchActivity());
        return drawableT != null ? drawableT : this.f2961q.getPackageManager().getDefaultActivityIcon();
    }

    private Drawable w(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return x(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream inputStreamOpenInputStream = this.f2961q.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                try {
                    return drawableCreateFromStream;
                } catch (IOException unused2) {
                    return drawableCreateFromStream;
                }
            } finally {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException unused3) {
                    uri.toString();
                }
            }
        } catch (FileNotFoundException e10) {
            Objects.toString(uri);
            e10.getMessage();
            return null;
        }
        Objects.toString(uri);
        e10.getMessage();
        return null;
    }

    private Drawable y(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int i10 = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f2961q.getPackageName() + "/" + i10;
            Drawable drawableP = p(str2);
            if (drawableP != null) {
                return drawableP;
            }
            Drawable drawable = androidx.core.content.e.getDrawable(this.f2961q, i10);
            H(str2, drawable);
            return drawable;
        } catch (Resources.NotFoundException unused) {
            return null;
        } catch (NumberFormatException unused2) {
            Drawable drawableP2 = p(str);
            if (drawableP2 != null) {
                return drawableP2;
            }
            Drawable drawableW = w(Uri.parse(str));
            H(str, drawableW);
            return drawableW;
        }
    }

    private Drawable z(Cursor cursor) {
        int i10 = this.f2970z;
        if (i10 == -1) {
            return null;
        }
        Drawable drawableY = y(cursor.getString(i10));
        return drawableY != null ? drawableY : v();
    }

    public int B() {
        return this.f2965u;
    }

    Cursor C(SearchableInfo searchableInfo, String str, int i10) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i10 > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i10));
        }
        return this.f2961q.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    public void E(int i10) {
        this.f2965u = i10;
    }

    @Override // androidx.cursoradapter.widget.a, androidx.cursoradapter.widget.b.a
    public CharSequence a(Cursor cursor) {
        String strD;
        String strD2;
        if (cursor == null) {
            return null;
        }
        String strD3 = D(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (strD3 != null) {
            return strD3;
        }
        if (this.f2960p.shouldRewriteQueryFromData() && (strD2 = D(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return strD2;
        }
        if (!this.f2960p.shouldRewriteQueryFromText() || (strD = D(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return strD;
    }

    @Override // androidx.cursoradapter.widget.a, androidx.cursoradapter.widget.b.a
    public void b(Cursor cursor) {
        if (this.f2964t) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.b(cursor);
            if (cursor != null) {
                this.f2967w = cursor.getColumnIndex("suggest_text_1");
                this.f2968x = cursor.getColumnIndex("suggest_text_2");
                this.f2969y = cursor.getColumnIndex("suggest_text_2_url");
                this.f2970z = cursor.getColumnIndex("suggest_icon_1");
                this.A = cursor.getColumnIndex("suggest_icon_2");
                this.B = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception unused) {
        }
    }

    @Override // androidx.cursoradapter.widget.a, androidx.cursoradapter.widget.b.a
    public Cursor d(CharSequence charSequence) {
        String string = charSequence == null ? "" : charSequence.toString();
        if (this.f2959o.getVisibility() == 0 && this.f2959o.getWindowVisibility() == 0) {
            try {
                Cursor cursorC = C(this.f2960p, string, 50);
                if (cursorC != null) {
                    cursorC.getCount();
                    return cursorC;
                }
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // androidx.cursoradapter.widget.a
    public void e(View view, Context context, Cursor cursor) {
        a aVar = (a) view.getTag();
        int i10 = this.B;
        int i11 = i10 != -1 ? cursor.getInt(i10) : 0;
        if (aVar.f2971a != null) {
            G(aVar.f2971a, D(cursor, this.f2967w));
        }
        if (aVar.f2972b != null) {
            String strD = D(cursor, this.f2969y);
            CharSequence charSequenceR = strD != null ? r(strD) : D(cursor, this.f2968x);
            if (TextUtils.isEmpty(charSequenceR)) {
                TextView textView = aVar.f2971a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.f2971a.setMaxLines(2);
                }
            } else {
                TextView textView2 = aVar.f2971a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    aVar.f2971a.setMaxLines(1);
                }
            }
            G(aVar.f2972b, charSequenceR);
        }
        ImageView imageView = aVar.f2973c;
        if (imageView != null) {
            F(imageView, z(cursor), 4);
        }
        ImageView imageView2 = aVar.f2974d;
        if (imageView2 != null) {
            F(imageView2, A(cursor), 8);
        }
        int i12 = this.f2965u;
        if (i12 != 2 && (i12 != 1 || (i11 & 1) == 0)) {
            aVar.f2975e.setVisibility(8);
            return;
        }
        aVar.f2975e.setVisibility(0);
        aVar.f2975e.setTag(aVar.f2971a.getText());
        aVar.f2975e.setOnClickListener(this);
    }

    @Override // androidx.cursoradapter.widget.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            View viewI = i(this.f2961q, c(), viewGroup);
            if (viewI != null) {
                ((a) viewI.getTag()).f2971a.setText(e10.toString());
            }
            return viewI;
        }
    }

    @Override // androidx.cursoradapter.widget.a, android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            View viewJ = j(this.f2961q, c(), viewGroup);
            ((a) viewJ.getTag()).f2971a.setText(e10.toString());
            return viewJ;
        }
    }

    @Override // androidx.cursoradapter.widget.a, android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // androidx.cursoradapter.widget.c, androidx.cursoradapter.widget.a
    public View j(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewJ = super.j(context, cursor, viewGroup);
        viewJ.setTag(new a(viewJ));
        ((ImageView) viewJ.findViewById(a.g.f95856z)).setImageResource(this.f2963s);
        return viewJ;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        I(c());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        I(c());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f2959o.L0((CharSequence) tag);
        }
    }

    public void q() {
        b(null);
        this.f2964t = true;
    }

    Drawable x(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException(o1.a("No authority: ", uri));
        }
        try {
            Resources resourcesForApplication = this.f2961q.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException(o1.a("No path: ", uri));
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException(o1.a("Single path segment is not a resource ID: ", uri));
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException(o1.a("More than two path segments: ", uri));
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException(o1.a("No resource found for: ", uri));
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException(o1.a("No package found for authority: ", uri));
        }
    }
}