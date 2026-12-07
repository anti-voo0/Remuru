package androidx.core.text;

import android.annotation.SuppressLint;
import android.text.Html;
import android.text.Spanned;
import androidx.annotation.x0;

/* JADX INFO: compiled from: HtmlCompat.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"InlinedApi"})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f43486a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f43487b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f43488c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f43489d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f43490e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f43491f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f43492g = 16;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f43493h = 32;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f43494i = 256;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f43495j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f43496k = 63;

    /* JADX INFO: compiled from: HtmlCompat.java */
    @x0(24)
    static class a {
        private a() {
        }

        static Spanned a(String str, int i10) {
            return Html.fromHtml(str, i10);
        }

        static Spanned b(String str, int i10, Html.ImageGetter imageGetter, Html.TagHandler tagHandler) {
            return Html.fromHtml(str, i10, imageGetter, tagHandler);
        }

        static String c(Spanned spanned, int i10) {
            return Html.toHtml(spanned, i10);
        }
    }

    private c() {
    }

    public static Spanned a(String str, int i10) {
        return Html.fromHtml(str, i10);
    }

    public static Spanned b(String str, int i10, Html.ImageGetter imageGetter, Html.TagHandler tagHandler) {
        return Html.fromHtml(str, i10, imageGetter, tagHandler);
    }

    public static String c(Spanned spanned, int i10) {
        return Html.toHtml(spanned, i10);
    }
}