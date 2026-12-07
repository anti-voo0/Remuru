package androidx.core.app;

import android.app.RemoteInput;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.c1;
import androidx.annotation.x0;
import androidx.camera.camera2.internal.q2;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: RemoteInput.java */
/* JADX INFO: loaded from: classes2.dex */
public final class m0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f42262h = "android.remoteinput.results";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f42263i = "android.remoteinput.resultsData";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f42264j = "android.remoteinput.dataTypeResultsData";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f42265k = "android.remoteinput.resultsSource";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f42266l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f42267m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f42268n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f42269o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f42270p = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f42272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharSequence[] f42273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f42274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f42275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bundle f42276f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set<String> f42277g;

    /* JADX INFO: compiled from: RemoteInput.java */
    @x0(20)
    static class a {
        private a() {
        }

        static void a(Object obj, Intent intent, Bundle bundle) {
            RemoteInput.addResultsToIntent((RemoteInput[]) obj, intent, bundle);
        }

        public static RemoteInput b(m0 m0Var) {
            RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(m0Var.o()).setLabel(m0Var.n()).setChoices(m0Var.h()).setAllowFreeFormInput(m0Var.f()).addExtras(m0Var.m());
            Set<String> setG = m0Var.g();
            if (setG != null) {
                Iterator<String> it = setG.iterator();
                while (it.hasNext()) {
                    builderAddExtras.setAllowDataType(it.next(), true);
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                d.b(builderAddExtras, m0Var.k());
            }
            return builderAddExtras.build();
        }

        static m0 c(Object obj) {
            RemoteInput remoteInput = (RemoteInput) obj;
            e eVar = new e(remoteInput.getResultKey());
            eVar.h(remoteInput.getLabel());
            eVar.f(remoteInput.getChoices());
            eVar.e(remoteInput.getAllowFreeFormInput());
            eVar.a(remoteInput.getExtras());
            Set<String> allowedDataTypes = remoteInput.getAllowedDataTypes();
            if (allowedDataTypes != null) {
                Iterator<String> it = allowedDataTypes.iterator();
                while (it.hasNext()) {
                    eVar.d(it.next(), true);
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                eVar.g(d.a(remoteInput));
            }
            return eVar.b();
        }

        static Bundle d(Intent intent) {
            return RemoteInput.getResultsFromIntent(intent);
        }
    }

    /* JADX INFO: compiled from: RemoteInput.java */
    @x0(26)
    static class b {
        private b() {
        }

        static void a(m0 m0Var, Intent intent, Map<String, Uri> map) {
            RemoteInput.addDataResultToIntent(a.b(m0Var), intent, map);
        }

        static Set<String> b(Object obj) {
            return ((RemoteInput) obj).getAllowedDataTypes();
        }

        static Map<String, Uri> c(Intent intent, String str) {
            return RemoteInput.getDataResultsFromIntent(intent, str);
        }

        static RemoteInput.Builder d(RemoteInput.Builder builder, String str, boolean z10) {
            return builder.setAllowDataType(str, z10);
        }
    }

    /* JADX INFO: compiled from: RemoteInput.java */
    @x0(28)
    static class c {
        private c() {
        }

        static int a(Intent intent) {
            return RemoteInput.getResultsSource(intent);
        }

        static void b(Intent intent, int i10) {
            RemoteInput.setResultsSource(intent, i10);
        }
    }

    /* JADX INFO: compiled from: RemoteInput.java */
    @x0(29)
    static class d {
        private d() {
        }

        static int a(Object obj) {
            return ((RemoteInput) obj).getEditChoicesBeforeSending();
        }

        static RemoteInput.Builder b(RemoteInput.Builder builder, int i10) {
            return builder.setEditChoicesBeforeSending(i10);
        }
    }

    /* JADX INFO: compiled from: RemoteInput.java */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f42278a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f42281d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CharSequence[] f42282e;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<String> f42279b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Bundle f42280c = new Bundle();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f42283f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f42284g = 0;

        public e(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Result key can't be null");
            }
            this.f42278a = str;
        }

        public e a(Bundle bundle) {
            if (bundle != null) {
                this.f42280c.putAll(bundle);
            }
            return this;
        }

        public m0 b() {
            return new m0(this.f42278a, this.f42281d, this.f42282e, this.f42283f, this.f42284g, this.f42280c, this.f42279b);
        }

        public Bundle c() {
            return this.f42280c;
        }

        public e d(String str, boolean z10) {
            if (z10) {
                this.f42279b.add(str);
                return this;
            }
            this.f42279b.remove(str);
            return this;
        }

        public e e(boolean z10) {
            this.f42283f = z10;
            return this;
        }

        public e f(CharSequence[] charSequenceArr) {
            this.f42282e = charSequenceArr;
            return this;
        }

        public e g(int i10) {
            this.f42284g = i10;
            return this;
        }

        public e h(CharSequence charSequence) {
            this.f42281d = charSequence;
            return this;
        }
    }

    /* JADX INFO: compiled from: RemoteInput.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface f {
    }

    /* JADX INFO: compiled from: RemoteInput.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface g {
    }

    m0(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z10, int i10, Bundle bundle, Set<String> set) {
        this.f42271a = str;
        this.f42272b = charSequence;
        this.f42273c = charSequenceArr;
        this.f42274d = z10;
        this.f42275e = i10;
        this.f42276f = bundle;
        this.f42277g = set;
        if (i10 == 2 && !z10) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }

    public static void a(m0 m0Var, Intent intent, Map<String, Uri> map) {
        b.a(m0Var, intent, map);
    }

    public static void b(m0[] m0VarArr, Intent intent, Bundle bundle) {
        RemoteInput.addResultsToIntent(d(m0VarArr), intent, bundle);
    }

    @x0(20)
    static RemoteInput c(m0 m0Var) {
        return a.b(m0Var);
    }

    @x0(20)
    static RemoteInput[] d(m0[] m0VarArr) {
        if (m0VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[m0VarArr.length];
        for (int i10 = 0; i10 < m0VarArr.length; i10++) {
            remoteInputArr[i10] = a.b(m0VarArr[i10]);
        }
        return remoteInputArr;
    }

    @x0(20)
    static m0 e(RemoteInput remoteInput) {
        return a.c(remoteInput);
    }

    private static Intent i(Intent intent) {
        ClipData clipData = intent.getClipData();
        if (clipData == null) {
            return null;
        }
        ClipDescription description = clipData.getDescription();
        if (description.hasMimeType("text/vnd.android.intent") && description.getLabel().toString().contentEquals("android.remoteinput.results")) {
            return clipData.getItemAt(0).getIntent();
        }
        return null;
    }

    public static Map<String, Uri> j(Intent intent, String str) {
        return RemoteInput.getDataResultsFromIntent(intent, str);
    }

    private static String l(String str) {
        return q2.a("android.remoteinput.dataTypeResultsData", str);
    }

    public static Bundle p(Intent intent) {
        return RemoteInput.getResultsFromIntent(intent);
    }

    public static int q(Intent intent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return c.a(intent);
        }
        Intent intentI = i(intent);
        if (intentI == null) {
            return 0;
        }
        return intentI.getExtras().getInt("android.remoteinput.resultsSource", 0);
    }

    public static void s(Intent intent, int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            c.b(intent, i10);
            return;
        }
        Intent intentI = i(intent);
        if (intentI == null) {
            intentI = new Intent();
        }
        intentI.putExtra("android.remoteinput.resultsSource", i10);
        intent.setClipData(ClipData.newIntent("android.remoteinput.results", intentI));
    }

    public boolean f() {
        return this.f42274d;
    }

    public Set<String> g() {
        return this.f42277g;
    }

    public CharSequence[] h() {
        return this.f42273c;
    }

    public int k() {
        return this.f42275e;
    }

    public Bundle m() {
        return this.f42276f;
    }

    public CharSequence n() {
        return this.f42272b;
    }

    public String o() {
        return this.f42271a;
    }

    public boolean r() {
        Set<String> set;
        if (this.f42274d) {
            return false;
        }
        CharSequence[] charSequenceArr = this.f42273c;
        return ((charSequenceArr != null && charSequenceArr.length != 0) || (set = this.f42277g) == null || set.isEmpty()) ? false : true;
    }
}