package com.androidquery.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Picture;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.sand.airdroidkids.ProtectedSandApp;

/* JADX INFO: compiled from: WebImage.java */
/* JADX INFO: loaded from: classes3.dex */
public class h extends WebViewClient {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f72941g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f72942h = "WebViewSettings";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f72943i = "double_tap_toast_count";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f72944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WebView f72945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f72947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f72948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f72949f;

    /* JADX INFO: compiled from: WebImage.java */
    class a implements WebView.PictureListener {
        a() {
        }

        @Override // android.webkit.WebView.PictureListener
        public void onNewPicture(WebView webView, Picture picture) {
            h.this.f72945b.setPictureListener(null);
            h.this.i();
        }
    }

    public h(WebView webView, String str, Object obj, boolean z10, boolean z11, int i10) {
        this.f72945b = webView;
        this.f72946c = str;
        this.f72944a = obj;
        this.f72947d = z10;
        this.f72948e = z11;
        this.f72949f = i10;
    }

    private void c() {
        this.f72945b.setPictureListener(new a());
        this.f72945b.loadData("<html></html>", "text/html", "utf-8");
        this.f72945b.setBackgroundColor(this.f72949f);
    }

    private static void d(WebView webView) {
        com.androidquery.util.a.C(webView.getSettings(), "setDisplayZoomControls", false, false, new Class[]{Boolean.TYPE}, Boolean.FALSE);
    }

    private void e(WebView webView) {
        if (this.f72944a != null) {
            webView.setVisibility(0);
            c.R(this.f72944a, this.f72946c, false);
        }
        webView.setWebViewClient(null);
    }

    private static void f(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("WebViewSettings", 0);
        if (sharedPreferences.getInt("double_tap_toast_count", 1) > 0) {
            sharedPreferences.edit().putInt("double_tap_toast_count", 0).commit();
        }
    }

    private static String g(Context context) {
        if (f72941g == null) {
            try {
                f72941g = new String(com.androidquery.util.a.c0(ProtectedSandApp.a(context.getClassLoader(), "com/androidquery/util/web_image.html")));
            } catch (Exception e10) {
                com.androidquery.util.a.k(e10);
            }
        }
        return f72941g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        String strReplace = g(this.f72945b.getContext()).replace("@src", this.f72946c).replace("@color", Integer.toHexString(this.f72949f));
        this.f72945b.setWebViewClient(this);
        this.f72945b.loadDataWithBaseURL(null, strReplace, "text/html", "utf-8", null);
        this.f72945b.setBackgroundColor(this.f72949f);
    }

    public void h() {
        if (this.f72946c.equals(this.f72945b.getTag(d.f72922v))) {
            return;
        }
        this.f72945b.setTag(d.f72922v, this.f72946c);
        f(this.f72945b.getContext());
        WebSettings settings = this.f72945b.getSettings();
        settings.setSupportZoom(this.f72947d);
        settings.setBuiltInZoomControls(this.f72947d);
        if (!this.f72948e) {
            d(this.f72945b);
        }
        settings.setJavaScriptEnabled(true);
        this.f72945b.setBackgroundColor(this.f72949f);
        Object obj = this.f72944a;
        if (obj != null) {
            c.R(obj, this.f72946c, true);
        }
        if (this.f72945b.getWidth() > 0) {
            i();
        } else {
            c();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        e(webView);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i10, String str, String str2) {
        e(webView);
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView webView, float f10, float f11) {
    }
}