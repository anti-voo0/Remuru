package androidx.core.app;

import android.app.Activity;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Html;
import android.text.Spanned;
import android.view.ActionProvider;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ShareActionProvider;
import androidx.annotation.g1;
import androidx.camera.camera2.internal.y4;
import java.util.ArrayList;

/* JADX INFO: compiled from: ShareCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f42290a = "androidx.core.app.EXTRA_CALLING_PACKAGE";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f42291b = "android.support.v4.app.EXTRA_CALLING_PACKAGE";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f42292c = "androidx.core.app.EXTRA_CALLING_ACTIVITY";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f42293d = "android.support.v4.app.EXTRA_CALLING_ACTIVITY";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f42294e = ".sharecompat_";

    /* JADX INFO: compiled from: ShareCompat.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f42295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Intent f42296b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CharSequence f42297c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ArrayList<String> f42298d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ArrayList<String> f42299e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ArrayList<String> f42300f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ArrayList<Uri> f42301g;

        public a(Context context) {
            Activity activity;
            context.getClass();
            this.f42295a = context;
            Intent action = new Intent().setAction("android.intent.action.SEND");
            this.f42296b = action;
            action.putExtra("androidx.core.app.EXTRA_CALLING_PACKAGE", context.getPackageName());
            action.putExtra("android.support.v4.app.EXTRA_CALLING_PACKAGE", context.getPackageName());
            action.addFlags(524288);
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                } else {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            if (activity != null) {
                ComponentName componentName = activity.getComponentName();
                this.f42296b.putExtra("androidx.core.app.EXTRA_CALLING_ACTIVITY", componentName);
                this.f42296b.putExtra("android.support.v4.app.EXTRA_CALLING_ACTIVITY", componentName);
            }
        }

        private void h(String str, ArrayList<String> arrayList) {
            String[] stringArrayExtra = this.f42296b.getStringArrayExtra(str);
            int length = stringArrayExtra != null ? stringArrayExtra.length : 0;
            String[] strArr = new String[arrayList.size() + length];
            arrayList.toArray(strArr);
            if (stringArrayExtra != null) {
                System.arraycopy(stringArrayExtra, 0, strArr, arrayList.size(), length);
            }
            this.f42296b.putExtra(str, strArr);
        }

        private void i(String str, String[] strArr) {
            Intent intentM = m();
            String[] stringArrayExtra = intentM.getStringArrayExtra(str);
            int length = stringArrayExtra != null ? stringArrayExtra.length : 0;
            String[] strArr2 = new String[strArr.length + length];
            if (stringArrayExtra != null) {
                System.arraycopy(stringArrayExtra, 0, strArr2, 0, length);
            }
            System.arraycopy(strArr, 0, strArr2, length, strArr.length);
            intentM.putExtra(str, strArr2);
        }

        @Deprecated
        public static a k(Activity activity) {
            return new a(activity);
        }

        public a a(String str) {
            if (this.f42300f == null) {
                this.f42300f = new ArrayList<>();
            }
            this.f42300f.add(str);
            return this;
        }

        public a b(String[] strArr) {
            i("android.intent.extra.BCC", strArr);
            return this;
        }

        public a c(String str) {
            if (this.f42299e == null) {
                this.f42299e = new ArrayList<>();
            }
            this.f42299e.add(str);
            return this;
        }

        public a d(String[] strArr) {
            i("android.intent.extra.CC", strArr);
            return this;
        }

        public a e(String str) {
            if (this.f42298d == null) {
                this.f42298d = new ArrayList<>();
            }
            this.f42298d.add(str);
            return this;
        }

        public a f(String[] strArr) {
            i("android.intent.extra.EMAIL", strArr);
            return this;
        }

        public a g(Uri uri) {
            if (this.f42301g == null) {
                this.f42301g = new ArrayList<>();
            }
            this.f42301g.add(uri);
            return this;
        }

        public Intent j() {
            return Intent.createChooser(m(), this.f42297c);
        }

        Context l() {
            return this.f42295a;
        }

        public Intent m() {
            ArrayList<String> arrayList = this.f42298d;
            if (arrayList != null) {
                h("android.intent.extra.EMAIL", arrayList);
                this.f42298d = null;
            }
            ArrayList<String> arrayList2 = this.f42299e;
            if (arrayList2 != null) {
                h("android.intent.extra.CC", arrayList2);
                this.f42299e = null;
            }
            ArrayList<String> arrayList3 = this.f42300f;
            if (arrayList3 != null) {
                h("android.intent.extra.BCC", arrayList3);
                this.f42300f = null;
            }
            ArrayList<Uri> arrayList4 = this.f42301g;
            if (arrayList4 == null || arrayList4.size() <= 1) {
                this.f42296b.setAction("android.intent.action.SEND");
                ArrayList<Uri> arrayList5 = this.f42301g;
                if (arrayList5 == null || arrayList5.isEmpty()) {
                    this.f42296b.removeExtra("android.intent.extra.STREAM");
                    this.f42296b.setClipData(null);
                    Intent intent = this.f42296b;
                    intent.setFlags(intent.getFlags() & (-2));
                } else {
                    this.f42296b.putExtra("android.intent.extra.STREAM", this.f42301g.get(0));
                    o0.g(this.f42296b, this.f42301g);
                }
            } else {
                this.f42296b.setAction("android.intent.action.SEND_MULTIPLE");
                this.f42296b.putParcelableArrayListExtra("android.intent.extra.STREAM", this.f42301g);
                o0.g(this.f42296b, this.f42301g);
            }
            return this.f42296b;
        }

        public a n(@g1 int i10) {
            return o(this.f42295a.getText(i10));
        }

        public a o(CharSequence charSequence) {
            this.f42297c = charSequence;
            return this;
        }

        public a p(String[] strArr) {
            this.f42296b.putExtra("android.intent.extra.BCC", strArr);
            return this;
        }

        public a q(String[] strArr) {
            this.f42296b.putExtra("android.intent.extra.CC", strArr);
            return this;
        }

        public a r(String[] strArr) {
            if (this.f42298d != null) {
                this.f42298d = null;
            }
            this.f42296b.putExtra("android.intent.extra.EMAIL", strArr);
            return this;
        }

        public a s(String str) {
            this.f42296b.putExtra("android.intent.extra.HTML_TEXT", str);
            if (!this.f42296b.hasExtra("android.intent.extra.TEXT")) {
                v(Html.fromHtml(str));
            }
            return this;
        }

        public a t(Uri uri) {
            this.f42301g = null;
            if (uri != null) {
                g(uri);
            }
            return this;
        }

        public a u(String str) {
            this.f42296b.putExtra("android.intent.extra.SUBJECT", str);
            return this;
        }

        public a v(CharSequence charSequence) {
            this.f42296b.putExtra("android.intent.extra.TEXT", charSequence);
            return this;
        }

        public a w(String str) {
            this.f42296b.setType(str);
            return this;
        }

        public void x() {
            this.f42295a.startActivity(j());
        }
    }

    private o0() {
    }

    @Deprecated
    public static void a(Menu menu, @androidx.annotation.d0 int i10, a aVar) {
        MenuItem menuItemFindItem = menu.findItem(i10);
        if (menuItemFindItem == null) {
            throw new IllegalArgumentException(y4.a("Could not find menu item with id ", i10, " in the supplied menu"));
        }
        b(menuItemFindItem, aVar);
    }

    @Deprecated
    public static void b(MenuItem menuItem, a aVar) {
        ActionProvider actionProvider = menuItem.getActionProvider();
        ShareActionProvider shareActionProvider = !(actionProvider instanceof ShareActionProvider) ? new ShareActionProvider(aVar.l()) : (ShareActionProvider) actionProvider;
        shareActionProvider.setShareHistoryFileName(".sharecompat_".concat(aVar.l().getClass().getName()));
        shareActionProvider.setShareIntent(aVar.m());
        menuItem.setActionProvider(shareActionProvider);
    }

    public static ComponentName c(Activity activity) {
        Intent intent = activity.getIntent();
        ComponentName callingActivity = activity.getCallingActivity();
        return callingActivity == null ? d(intent) : callingActivity;
    }

    static ComponentName d(Intent intent) {
        ComponentName componentName = (ComponentName) intent.getParcelableExtra("androidx.core.app.EXTRA_CALLING_ACTIVITY");
        return componentName == null ? (ComponentName) intent.getParcelableExtra("android.support.v4.app.EXTRA_CALLING_ACTIVITY") : componentName;
    }

    public static String e(Activity activity) {
        Intent intent = activity.getIntent();
        String callingPackage = activity.getCallingPackage();
        return (callingPackage != null || intent == null) ? callingPackage : f(intent);
    }

    static String f(Intent intent) {
        String stringExtra = intent.getStringExtra("androidx.core.app.EXTRA_CALLING_PACKAGE");
        return stringExtra == null ? intent.getStringExtra("android.support.v4.app.EXTRA_CALLING_PACKAGE") : stringExtra;
    }

    static void g(Intent intent, ArrayList<Uri> arrayList) {
        ClipData clipData = new ClipData(null, new String[]{intent.getType()}, new ClipData.Item(intent.getCharSequenceExtra("android.intent.extra.TEXT"), intent.getStringExtra("android.intent.extra.HTML_TEXT"), null, arrayList.get(0)));
        int size = arrayList.size();
        for (int i10 = 1; i10 < size; i10++) {
            clipData.addItem(new ClipData.Item(arrayList.get(i10)));
        }
        intent.setClipData(clipData);
        intent.addFlags(1);
    }

    /* JADX INFO: compiled from: ShareCompat.java */
    public static class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f42302f = "IntentReader";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f42303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Intent f42304b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f42305c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ComponentName f42306d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ArrayList<Uri> f42307e;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public b(Activity activity) {
            this(activity, activity.getIntent());
            activity.getClass();
        }

        @Deprecated
        public static b a(Activity activity) {
            return new b(activity);
        }

        public ComponentName b() {
            return this.f42306d;
        }

        public Drawable c() {
            if (this.f42306d == null) {
                return null;
            }
            try {
                return this.f42303a.getPackageManager().getActivityIcon(this.f42306d);
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        public Drawable d() {
            if (this.f42305c == null) {
                return null;
            }
            try {
                return this.f42303a.getPackageManager().getApplicationIcon(this.f42305c);
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        public CharSequence e() {
            if (this.f42305c == null) {
                return null;
            }
            PackageManager packageManager = this.f42303a.getPackageManager();
            try {
                return packageManager.getApplicationLabel(packageManager.getApplicationInfo(this.f42305c, 0));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        public String f() {
            return this.f42305c;
        }

        public String[] g() {
            return this.f42304b.getStringArrayExtra("android.intent.extra.BCC");
        }

        public String[] h() {
            return this.f42304b.getStringArrayExtra("android.intent.extra.CC");
        }

        public String[] i() {
            return this.f42304b.getStringArrayExtra("android.intent.extra.EMAIL");
        }

        public String j() {
            String stringExtra = this.f42304b.getStringExtra("android.intent.extra.HTML_TEXT");
            if (stringExtra != null) {
                return stringExtra;
            }
            CharSequence charSequenceO = o();
            return charSequenceO instanceof Spanned ? Html.toHtml((Spanned) charSequenceO) : charSequenceO != null ? Html.escapeHtml(charSequenceO) : stringExtra;
        }

        public Uri k() {
            return (Uri) this.f42304b.getParcelableExtra("android.intent.extra.STREAM");
        }

        public Uri l(int i10) {
            if (this.f42307e == null && q()) {
                this.f42307e = this.f42304b.getParcelableArrayListExtra("android.intent.extra.STREAM");
            }
            ArrayList<Uri> arrayList = this.f42307e;
            if (arrayList != null) {
                return arrayList.get(i10);
            }
            if (i10 == 0) {
                return (Uri) this.f42304b.getParcelableExtra("android.intent.extra.STREAM");
            }
            throw new IndexOutOfBoundsException("Stream items available: " + m() + " index requested: " + i10);
        }

        public int m() {
            if (this.f42307e == null && q()) {
                this.f42307e = this.f42304b.getParcelableArrayListExtra("android.intent.extra.STREAM");
            }
            ArrayList<Uri> arrayList = this.f42307e;
            return arrayList != null ? arrayList.size() : this.f42304b.hasExtra("android.intent.extra.STREAM") ? 1 : 0;
        }

        public String n() {
            return this.f42304b.getStringExtra("android.intent.extra.SUBJECT");
        }

        public CharSequence o() {
            return this.f42304b.getCharSequenceExtra("android.intent.extra.TEXT");
        }

        public String p() {
            return this.f42304b.getType();
        }

        public boolean q() {
            return "android.intent.action.SEND_MULTIPLE".equals(this.f42304b.getAction());
        }

        public boolean r() {
            String action = this.f42304b.getAction();
            return "android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action);
        }

        public boolean s() {
            return "android.intent.action.SEND".equals(this.f42304b.getAction());
        }

        public b(Context context, Intent intent) {
            context.getClass();
            this.f42303a = context;
            intent.getClass();
            this.f42304b = intent;
            this.f42305c = o0.f(intent);
            this.f42306d = o0.d(intent);
        }
    }
}