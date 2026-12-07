package androidx.media3.ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.media3.common.util.r1;
import androidx.media3.ui.SubtitleView;
import androidx.media3.ui.v0;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
final class WebViewSubtitleOutput extends FrameLayout implements SubtitleView.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f58065h = 1.2f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f58066i = "default_bg";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CanvasSubtitleOutput f58067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WebView f58068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<androidx.media3.common.text.a> f58069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f58070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f58071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f58072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f58073g;

    class a extends WebView {
        a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            super.onTouchEvent(motionEvent);
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            super.performClick();
            return false;
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f58075a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f58075a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58075a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f58075a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public WebViewSubtitleOutput(Context context) {
        this(context, null);
    }

    private static int b(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? 0 : -100;
        }
        return -50;
    }

    private static String c(@androidx.annotation.q0 Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i10 = b.f58075a[alignment.ordinal()];
        return i10 != 1 ? i10 != 2 ? "center" : "end" : "start";
    }

    private static String d(c cVar) {
        int i10 = cVar.f58092d;
        if (i10 == 1) {
            return String.format(Locale.US, "1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", i.b(cVar.f58093e));
        }
        if (i10 == 2) {
            return String.format(Locale.US, "0.1em 0.12em 0.15em %s", i.b(cVar.f58093e));
        }
        if (i10 == 3) {
            return String.format(Locale.US, "0.06em 0.08em 0.15em %s", i.b(cVar.f58093e));
        }
        if (i10 != 4) {
            return "unset";
        }
        return String.format(Locale.US, "-0.05em -0.05em 0.15em %s", i.b(cVar.f58093e));
    }

    private String e(int i10, float f10) {
        float f11 = b1.f(i10, f10, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return f11 == -3.4028235E38f ? "unset" : r1.V("%.2fpx", Float.valueOf(f11 / getContext().getResources().getDisplayMetrics().density));
    }

    private static String f(int i10) {
        return i10 != 1 ? i10 != 2 ? "horizontal-tb" : "vertical-lr" : "vertical-rl";
    }

    private static String h(androidx.media3.common.text.a aVar) {
        float f10 = aVar.f48713q;
        if (f10 == 0.0f) {
            return "";
        }
        int i10 = aVar.f48712p;
        return r1.V("%s(%.2fdeg)", (i10 == 2 || i10 == 1) ? "skewY" : "skewX", Float.valueOf(f10));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0208  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void i() {
        float f10;
        String str;
        int iB;
        boolean z10;
        String str2;
        int i10;
        String str3;
        Object obj;
        String str4;
        Layout.Alignment alignment;
        StringBuilder sb2 = new StringBuilder();
        String strB = i.b(this.f58070d.f58089a);
        String strE = e(this.f58072f, this.f58071e);
        float f11 = f58065h;
        Object[] objArr = {strB, strE, Float.valueOf(f58065h), d(this.f58070d)};
        Locale locale = Locale.US;
        sb2.append(String.format(locale, "<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", objArr));
        HashMap map = new HashMap();
        map.put(i.a("default_bg"), String.format(locale, "background-color:%s;", i.b(this.f58070d.f58090b)));
        int i11 = 0;
        while (i11 < this.f58069c.size()) {
            androidx.media3.common.text.a aVar = this.f58069c.get(i11);
            float f12 = aVar.f48704h;
            float f13 = f12 != -3.4028235E38f ? f12 * 100.0f : 50.0f;
            int iB2 = b(aVar.f48705i);
            float f14 = aVar.f48701e;
            float f15 = f11;
            if (f14 == -3.4028235E38f) {
                f10 = -3.4028235E38f;
                str = String.format(Locale.US, "%.2f%%", Float.valueOf((1.0f - this.f58073g) * 100.0f));
                iB = -100;
                z10 = false;
            } else if (aVar.f48702f != 1) {
                String str5 = String.format(Locale.US, "%.2f%%", Float.valueOf(f14 * 100.0f));
                iB = aVar.f48712p == 1 ? -b(aVar.f48703g) : b(aVar.f48703g);
                f10 = -3.4028235E38f;
                str2 = str5;
                z10 = false;
                float f16 = aVar.f48706j;
                String str6 = f16 == f10 ? String.format(Locale.US, "%.2f%%", Float.valueOf(f16 * 100.0f)) : "fit-content";
                String strC = c(aVar.f48698b);
                String strF = f(aVar.f48712p);
                String strE2 = e(aVar.f48710n, aVar.f48711o);
                String strB2 = i.b(!aVar.f48708l ? aVar.f48709m : this.f58070d.f58091c);
                i10 = aVar.f48712p;
                String str7 = "right";
                if (i10 != 1) {
                    if (z10) {
                    }
                    str3 = str7;
                    obj = "top";
                } else if (i10 != 2) {
                    str3 = z10 ? "bottom" : "top";
                    obj = "left";
                } else {
                    if (!z10) {
                        str7 = "left";
                    }
                    str3 = str7;
                    obj = "top";
                }
                if (i10 != 2 || i10 == 1) {
                    str4 = "height";
                    int i12 = iB;
                    iB = iB2;
                    iB2 = i12;
                } else {
                    str4 = "width";
                }
                String str8 = str4;
                v0.b bVarA = v0.a(aVar.f48697a, getContext().getResources().getDisplayMetrics().density);
                for (String str9 : map.keySet()) {
                    String str10 = (String) map.put(str9, (String) map.get(str9));
                    com.google.common.base.j0.g0(str10 == null || str10.equals(map.get(str9)));
                }
                Object[] objArr2 = {Integer.valueOf(i11), obj, Float.valueOf(f13), str3, str2, str8, str6, strC, strF, strE2, strB2, Integer.valueOf(iB2), Integer.valueOf(iB), h(aVar)};
                Locale locale2 = Locale.US;
                sb2.append(String.format(locale2, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", objArr2));
                sb2.append(String.format(locale2, "<span class='%s'>", "default_bg"));
                alignment = aVar.f48699c;
                if (alignment == null) {
                    sb2.append(String.format(locale2, "<span style='display:inline-block; text-align:%s;'>", c(alignment)));
                    sb2.append(bVarA.f58553a);
                    sb2.append("</span>");
                } else {
                    sb2.append(bVarA.f58553a);
                }
                sb2.append("</span></div>");
                i11++;
                f11 = f15;
            } else {
                f10 = -3.4028235E38f;
                if (f14 >= 0.0f) {
                    str = String.format(Locale.US, "%.2fem", Float.valueOf(f14 * f15));
                    z10 = false;
                    iB = 0;
                } else {
                    str = String.format(Locale.US, "%.2fem", Float.valueOf(((-f14) - 1.0f) * f15));
                    iB = 0;
                    z10 = true;
                }
            }
            str2 = str;
            float f162 = aVar.f48706j;
            String str62 = f162 == f10 ? String.format(Locale.US, "%.2f%%", Float.valueOf(f162 * 100.0f)) : "fit-content";
            String strC2 = c(aVar.f48698b);
            String strF2 = f(aVar.f48712p);
            String strE22 = e(aVar.f48710n, aVar.f48711o);
            String strB22 = i.b(!aVar.f48708l ? aVar.f48709m : this.f58070d.f58091c);
            i10 = aVar.f48712p;
            String str72 = "right";
            if (i10 != 1) {
            }
            if (i10 != 2) {
                str4 = "height";
                int i122 = iB;
                iB = iB2;
                iB2 = i122;
            }
            String str82 = str4;
            v0.b bVarA2 = v0.a(aVar.f48697a, getContext().getResources().getDisplayMetrics().density);
            while (r10.hasNext()) {
            }
            Object[] objArr22 = {Integer.valueOf(i11), obj, Float.valueOf(f13), str3, str2, str82, str62, strC2, strF2, strE22, strB22, Integer.valueOf(iB2), Integer.valueOf(iB), h(aVar)};
            Locale locale22 = Locale.US;
            sb2.append(String.format(locale22, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", objArr22));
            sb2.append(String.format(locale22, "<span class='%s'>", "default_bg"));
            alignment = aVar.f48699c;
            if (alignment == null) {
            }
            sb2.append("</span></div>");
            i11++;
            f11 = f15;
        }
        sb2.append("</div></body></html>");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("<html><head><style>");
        for (String str11 : map.keySet()) {
            sb3.append(str11);
            sb3.append("{");
            sb3.append((String) map.get(str11));
            sb3.append("}");
        }
        sb3.append("</style></head>");
        sb2.insert(0, (CharSequence) sb3);
        this.f58068b.loadData(Base64.encodeToString(sb2.toString().getBytes(StandardCharsets.UTF_8), 1), "text/html", "base64");
    }

    @Override // androidx.media3.ui.SubtitleView.a
    public void a(List<androidx.media3.common.text.a> list, c cVar, float f10, int i10, float f11) {
        this.f58070d = cVar;
        this.f58071e = f10;
        this.f58072f = i10;
        this.f58073g = f11;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            androidx.media3.common.text.a aVar = list.get(i11);
            if (aVar.f48700d != null) {
                arrayList.add(aVar);
            } else {
                arrayList2.add(aVar);
            }
        }
        if (!this.f58069c.isEmpty() || !arrayList2.isEmpty()) {
            this.f58069c = arrayList2;
            i();
        }
        this.f58067a.a(arrayList, cVar, f10, i10, f11);
        invalidate();
    }

    public void g() {
        this.f58068b.destroy();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (!z10 || this.f58069c.isEmpty()) {
            return;
        }
        i();
    }

    public WebViewSubtitleOutput(Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f58069c = Collections.EMPTY_LIST;
        this.f58070d = c.f58088m;
        this.f58071e = 0.0533f;
        this.f58072f = 0;
        this.f58073g = 0.08f;
        CanvasSubtitleOutput canvasSubtitleOutput = new CanvasSubtitleOutput(context, attributeSet);
        this.f58067a = canvasSubtitleOutput;
        a aVar = new a(context, attributeSet);
        this.f58068b = aVar;
        aVar.setBackgroundColor(0);
        aVar.getSettings().setAllowContentAccess(false);
        addView(canvasSubtitleOutput);
        addView(aVar);
    }
}