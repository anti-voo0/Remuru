package b9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.ToggleButton;
import com.sand.airdroidkid.common.f;

/* JADX INFO: compiled from: UploadLogToJiraActivityBinding.java */
/* JADX INFO: loaded from: classes6.dex */
public final class t0 implements a4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final RelativeLayout f66535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public final Button f66536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public final Button f66537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public final Button f66538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    public final EditText f66539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    public final EditText f66540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.o0
    public final ScrollView f66541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.o0
    public final z f66542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.o0
    public final LinearLayout f66543i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.o0
    public final LinearLayout f66544j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.o0
    public final LinearLayout f66545k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.o0
    public final LinearLayout f66546l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.o0
    public final ListView f66547m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.o0
    public final RelativeLayout f66548n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.annotation.o0
    public final ToggleButton f66549o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66550p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66551q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66552r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66553s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66554t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66555u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66556v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66557w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66558x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66559y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @androidx.annotation.o0
    public final TextView f66560z;

    private t0(@androidx.annotation.o0 RelativeLayout rootView, @androidx.annotation.o0 Button btChangeDate, @androidx.annotation.o0 Button btChangeTime, @androidx.annotation.o0 Button btUploadLog, @androidx.annotation.o0 EditText etJIRANumber, @androidx.annotation.o0 EditText etJIRAProduct, @androidx.annotation.o0 ScrollView home, @androidx.annotation.o0 z include, @androidx.annotation.o0 LinearLayout llAddAFile, @androidx.annotation.o0 LinearLayout llJIRAInfo, @androidx.annotation.o0 LinearLayout llJiraV2, @androidx.annotation.o0 LinearLayout llLogInfo, @androidx.annotation.o0 ListView lvFileList, @androidx.annotation.o0 RelativeLayout rlRoot, @androidx.annotation.o0 ToggleButton tbJiraV2, @androidx.annotation.o0 TextView tvAddAFile, @androidx.annotation.o0 TextView tvDate, @androidx.annotation.o0 TextView tvDateTimeInfor, @androidx.annotation.o0 TextView tvJIRAInfo, @androidx.annotation.o0 TextView tvJIRAInfoHyphen, @androidx.annotation.o0 TextView tvJiraV2, @androidx.annotation.o0 TextView tvLogFileName, @androidx.annotation.o0 TextView tvLogFileNameTitle, @androidx.annotation.o0 TextView tvLogStatus, @androidx.annotation.o0 TextView tvTime, @androidx.annotation.o0 TextView tvUploadLogStatus) {
        this.f66535a = rootView;
        this.f66536b = btChangeDate;
        this.f66537c = btChangeTime;
        this.f66538d = btUploadLog;
        this.f66539e = etJIRANumber;
        this.f66540f = etJIRAProduct;
        this.f66541g = home;
        this.f66542h = include;
        this.f66543i = llAddAFile;
        this.f66544j = llJIRAInfo;
        this.f66545k = llJiraV2;
        this.f66546l = llLogInfo;
        this.f66547m = lvFileList;
        this.f66548n = rlRoot;
        this.f66549o = tbJiraV2;
        this.f66550p = tvAddAFile;
        this.f66551q = tvDate;
        this.f66552r = tvDateTimeInfor;
        this.f66553s = tvJIRAInfo;
        this.f66554t = tvJIRAInfoHyphen;
        this.f66555u = tvJiraV2;
        this.f66556v = tvLogFileName;
        this.f66557w = tvLogFileNameTitle;
        this.f66558x = tvLogStatus;
        this.f66559y = tvTime;
        this.f66560z = tvUploadLogStatus;
    }

    @androidx.annotation.o0
    public static t0 a(@androidx.annotation.o0 View rootView) {
        View viewA;
        int i10 = f.j.g2;
        Button button = (Button) a4.c.a(rootView, i10);
        if (button != null) {
            i10 = f.j.h2;
            Button button2 = (Button) a4.c.a(rootView, i10);
            if (button2 != null) {
                i10 = f.j.w2;
                Button button3 = (Button) a4.c.a(rootView, i10);
                if (button3 != null) {
                    i10 = f.j.h5;
                    EditText editText = (EditText) a4.c.a(rootView, i10);
                    if (editText != null) {
                        i10 = f.j.i5;
                        EditText editText2 = (EditText) a4.c.a(rootView, i10);
                        if (editText2 != null) {
                            i10 = f.j.v7;
                            ScrollView scrollView = (ScrollView) a4.c.a(rootView, i10);
                            if (scrollView != null && (viewA = a4.c.a(rootView, (i10 = f.j.O7))) != null) {
                                z zVarA = z.a(viewA);
                                i10 = f.j.P8;
                                LinearLayout linearLayout = (LinearLayout) a4.c.a(rootView, i10);
                                if (linearLayout != null) {
                                    i10 = f.j.T8;
                                    LinearLayout linearLayout2 = (LinearLayout) a4.c.a(rootView, i10);
                                    if (linearLayout2 != null) {
                                        i10 = f.j.U8;
                                        LinearLayout linearLayout3 = (LinearLayout) a4.c.a(rootView, i10);
                                        if (linearLayout3 != null) {
                                            i10 = f.j.V8;
                                            LinearLayout linearLayout4 = (LinearLayout) a4.c.a(rootView, i10);
                                            if (linearLayout4 != null) {
                                                i10 = f.j.d9;
                                                ListView listView = (ListView) a4.c.a(rootView, i10);
                                                if (listView != null) {
                                                    RelativeLayout relativeLayout = (RelativeLayout) rootView;
                                                    i10 = f.j.Qg;
                                                    ToggleButton toggleButton = (ToggleButton) a4.c.a(rootView, i10);
                                                    if (toggleButton != null) {
                                                        i10 = f.j.Qh;
                                                        TextView textView = (TextView) a4.c.a(rootView, i10);
                                                        if (textView != null) {
                                                            i10 = f.j.Xh;
                                                            TextView textView2 = (TextView) a4.c.a(rootView, i10);
                                                            if (textView2 != null) {
                                                                i10 = f.j.Yh;
                                                                TextView textView3 = (TextView) a4.c.a(rootView, i10);
                                                                if (textView3 != null) {
                                                                    i10 = f.j.mi;
                                                                    TextView textView4 = (TextView) a4.c.a(rootView, i10);
                                                                    if (textView4 != null) {
                                                                        i10 = f.j.ni;
                                                                        TextView textView5 = (TextView) a4.c.a(rootView, i10);
                                                                        if (textView5 != null) {
                                                                            i10 = f.j.oi;
                                                                            TextView textView6 = (TextView) a4.c.a(rootView, i10);
                                                                            if (textView6 != null) {
                                                                                i10 = f.j.qi;
                                                                                TextView textView7 = (TextView) a4.c.a(rootView, i10);
                                                                                if (textView7 != null) {
                                                                                    i10 = f.j.ri;
                                                                                    TextView textView8 = (TextView) a4.c.a(rootView, i10);
                                                                                    if (textView8 != null) {
                                                                                        i10 = f.j.si;
                                                                                        TextView textView9 = (TextView) a4.c.a(rootView, i10);
                                                                                        if (textView9 != null) {
                                                                                            i10 = f.j.Ci;
                                                                                            TextView textView10 = (TextView) a4.c.a(rootView, i10);
                                                                                            if (textView10 != null) {
                                                                                                i10 = f.j.Gi;
                                                                                                TextView textView11 = (TextView) a4.c.a(rootView, i10);
                                                                                                if (textView11 != null) {
                                                                                                    return new t0(relativeLayout, button, button2, button3, editText, editText2, scrollView, zVarA, linearLayout, linearLayout2, linearLayout3, linearLayout4, listView, relativeLayout, toggleButton, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i10)));
    }

    @androidx.annotation.o0
    public static t0 c(@androidx.annotation.o0 LayoutInflater inflater) {
        return d(inflater, null, false);
    }

    @androidx.annotation.o0
    public static t0 d(@androidx.annotation.o0 LayoutInflater inflater, @androidx.annotation.q0 ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(f.m.w3, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return a(viewInflate);
    }

    @androidx.annotation.o0
    public RelativeLayout b() {
        return this.f66535a;
    }

    @Override // a4.b
    @androidx.annotation.o0
    public View getRoot() {
        return this.f66535a;
    }
}