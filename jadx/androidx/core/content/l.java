package androidx.core.content;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.x0;
import androidx.camera.camera2.internal.o3;
import androidx.core.content.l;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: IntentSanitizer.java */
/* JADX INFO: loaded from: classes2.dex */
public class l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f42701p = "IntentSanitizer";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f42702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.core.util.z<String> f42703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.core.util.z<Uri> f42704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.core.util.z<String> f42705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private androidx.core.util.z<String> f42706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private androidx.core.util.z<String> f42707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private androidx.core.util.z<ComponentName> f42708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f42709h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, androidx.core.util.z<Object>> f42710i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f42711j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private androidx.core.util.z<Uri> f42712k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private androidx.core.util.z<ClipData> f42713l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f42714m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f42715n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f42716o;

    /* JADX INFO: compiled from: IntentSanitizer.java */
    @x0(29)
    private static class b {
        private b() {
        }

        static String a(Intent intent) {
            return intent.getIdentifier();
        }

        static Intent b(Intent intent, String str) {
            return intent.setIdentifier(str);
        }
    }

    /* JADX INFO: compiled from: IntentSanitizer.java */
    @x0(31)
    private static class c {
        private c() {
        }

        static void a(int i10, ClipData.Item item, androidx.core.util.e<String> eVar) {
            if (item.getHtmlText() == null && item.getIntent() == null && item.getTextLinks() == null) {
                return;
            }
            eVar.accept("ClipData item at position " + i10 + " contains htmlText, textLinks or intent: " + item);
        }
    }

    /* JADX INFO: compiled from: IntentSanitizer.java */
    public static final class d {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final int f42717q = 2112614400;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final int f42718r = 2015363072;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f42719a;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f42726h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f42727i;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f42732n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f42733o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f42734p;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.core.util.z<String> f42720b = new s();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.core.util.z<Uri> f42721c = new t();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private androidx.core.util.z<String> f42722d = new s();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private androidx.core.util.z<String> f42723e = new s();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private androidx.core.util.z<String> f42724f = new s();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private androidx.core.util.z<ComponentName> f42725g = new u();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Map<String, androidx.core.util.z<Object>> f42728j = new HashMap();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f42729k = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private androidx.core.util.z<Uri> f42730l = new t();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private androidx.core.util.z<ClipData> f42731m = new v();

        private static /* synthetic */ boolean X(ComponentName componentName) {
            return true;
        }

        private static /* synthetic */ boolean Y(Object obj) {
            return true;
        }

        private static /* synthetic */ boolean Z(Object obj) {
            return false;
        }

        public static /* synthetic */ boolean a(ComponentName componentName) {
            return false;
        }

        private static /* synthetic */ boolean a0(String str) {
            return false;
        }

        public static /* synthetic */ boolean b(String str) {
            return false;
        }

        private static /* synthetic */ boolean b0(Uri uri) {
            return false;
        }

        private static /* synthetic */ boolean c0(String str) {
            return false;
        }

        private static /* synthetic */ boolean d0(String str) {
            return false;
        }

        public static /* synthetic */ boolean e(Class cls, androidx.core.util.z zVar, Object obj) {
            return cls.isInstance(obj) && zVar.test(cls.cast(obj));
        }

        private static /* synthetic */ boolean e0(String str) {
            return false;
        }

        public static /* synthetic */ boolean f(String str) {
            return false;
        }

        private static /* synthetic */ boolean f0(ComponentName componentName) {
            return false;
        }

        private static /* synthetic */ boolean g0(Uri uri) {
            return false;
        }

        private static /* synthetic */ boolean h0(ClipData clipData) {
            return false;
        }

        public static /* synthetic */ boolean i(Object obj) {
            return false;
        }

        public static /* synthetic */ boolean j(ComponentName componentName) {
            return true;
        }

        public static /* synthetic */ boolean k(String str) {
            return false;
        }

        public static /* synthetic */ boolean l(Uri uri) {
            return false;
        }

        public static /* synthetic */ boolean m(Uri uri) {
            return false;
        }

        public static /* synthetic */ boolean o(Object obj) {
            return true;
        }

        public static /* synthetic */ boolean p(String str) {
            return false;
        }

        public static /* synthetic */ boolean q(ClipData clipData) {
            return false;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d A(final ComponentName componentName) {
            componentName.getClass();
            B(new androidx.core.util.z() { // from class: androidx.core.content.n
                @Override // androidx.core.util.z
                public final boolean test(Object obj) {
                    return componentName.equals((ComponentName) obj);
                }
            });
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d B(androidx.core.util.z<ComponentName> zVar) {
            zVar.getClass();
            this.f42727i = true;
            this.f42725g = this.f42725g.h(zVar);
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d C(final String str) {
            str.getClass();
            B(new androidx.core.util.z() { // from class: androidx.core.content.y
                @Override // androidx.core.util.z
                public final boolean test(Object obj) {
                    return str.equals(((ComponentName) obj).getPackageName());
                }
            });
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d D(androidx.core.util.z<Uri> zVar) {
            zVar.getClass();
            this.f42721c = this.f42721c.h(zVar);
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d E(final String str) {
            str.getClass();
            D(new androidx.core.util.z() { // from class: androidx.core.content.z
                @Override // androidx.core.util.z
                public final boolean test(Object obj) {
                    return str.equals(((Uri) obj).getAuthority());
                }
            });
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d F(String str, androidx.core.util.z<Object> zVar) {
            str.getClass();
            zVar.getClass();
            androidx.core.util.z<Object> qVar = this.f42728j.get(str);
            if (qVar == null) {
                qVar = new q();
            }
            this.f42728j.put(str, qVar.h(zVar));
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d G(String str, Class<?> cls) {
            H(str, cls, new w());
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public <T> d H(String str, final Class<T> cls, final androidx.core.util.z<T> zVar) {
            str.getClass();
            cls.getClass();
            zVar.getClass();
            F(str, new androidx.core.util.z() { // from class: androidx.core.content.a0
                @Override // androidx.core.util.z
                public final boolean test(Object obj) {
                    return l.d.e(cls, zVar, obj);
                }
            });
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d I(androidx.core.util.z<Uri> zVar) {
            H("output", Uri.class, zVar);
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d J(final String str) {
            H("output", Uri.class, new androidx.core.util.z() { // from class: androidx.core.content.m
                @Override // androidx.core.util.z
                public final boolean test(Object obj) {
                    return str.equals(((Uri) obj).getAuthority());
                }
            });
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d K(androidx.core.util.z<Uri> zVar) {
            H("android.intent.extra.STREAM", Uri.class, zVar);
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d L(final String str) {
            str.getClass();
            H("android.intent.extra.STREAM", Uri.class, new androidx.core.util.z() { // from class: androidx.core.content.r
                @Override // androidx.core.util.z
                public final boolean test(Object obj) {
                    return str.equals(((Uri) obj).getAuthority());
                }
            });
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d M(int i10) {
            this.f42719a = i10 | this.f42719a;
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d N() {
            this.f42719a |= f42717q;
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d O() {
            this.f42732n = true;
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d P(androidx.core.util.z<String> zVar) {
            zVar.getClass();
            this.f42724f = this.f42724f.h(zVar);
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d Q(String str) {
            str.getClass();
            P(new x(str));
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d R() {
            this.f42719a |= f42718r;
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d S() {
            this.f42733o = true;
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d T() {
            this.f42734p = true;
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d U(androidx.core.util.z<String> zVar) {
            zVar.getClass();
            this.f42722d = this.f42722d.h(zVar);
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d V(String str) {
            str.getClass();
            U(new x(str));
            return this;
        }

        public l W() {
            boolean z10 = this.f42726h;
            if ((z10 && this.f42727i) || (!z10 && !this.f42727i)) {
                throw new SecurityException("You must call either allowAnyComponent or one or more of the allowComponent methods; but not both.");
            }
            l lVar = new l();
            lVar.f42702a = this.f42719a;
            lVar.f42703b = this.f42720b;
            lVar.f42704c = this.f42721c;
            lVar.f42705d = this.f42722d;
            lVar.f42706e = this.f42723e;
            lVar.f42707f = this.f42724f;
            lVar.f42709h = this.f42726h;
            lVar.f42708g = this.f42725g;
            lVar.f42710i = this.f42728j;
            lVar.f42711j = this.f42729k;
            lVar.f42712k = this.f42730l;
            lVar.f42713l = this.f42731m;
            lVar.f42714m = this.f42732n;
            lVar.f42715n = this.f42733o;
            lVar.f42716o = this.f42734p;
            return lVar;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d r(androidx.core.util.z<String> zVar) {
            zVar.getClass();
            this.f42720b = this.f42720b.h(zVar);
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d s(String str) {
            str.getClass();
            r(new x(str));
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d t() {
            this.f42726h = true;
            this.f42725g = new o();
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d u(androidx.core.util.z<String> zVar) {
            zVar.getClass();
            this.f42723e = this.f42723e.h(zVar);
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d v(String str) {
            str.getClass();
            u(new x(str));
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d w(androidx.core.util.z<ClipData> zVar) {
            zVar.getClass();
            this.f42731m = this.f42731m.h(zVar);
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d x() {
            this.f42729k = true;
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d y(androidx.core.util.z<Uri> zVar) {
            zVar.getClass();
            this.f42730l = this.f42730l.h(zVar);
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public d z(final String str) {
            str.getClass();
            y(new androidx.core.util.z() { // from class: androidx.core.content.p
                @Override // androidx.core.util.z
                public final boolean test(Object obj) {
                    return str.equals(((Uri) obj).getAuthority());
                }
            });
            return this;
        }
    }

    private l() {
    }

    public static /* synthetic */ void a(String str) {
        throw new SecurityException(str);
    }

    public static /* synthetic */ void b(String str) {
    }

    private static void r(int i10, ClipData.Item item, androidx.core.util.e<String> eVar) {
        if (item.getHtmlText() == null && item.getIntent() == null) {
            return;
        }
        eVar.accept("ClipData item at position " + i10 + " contains htmlText, textLinks or intent: " + item);
    }

    private static /* synthetic */ void s(String str) {
    }

    private void t(Intent intent, String str, Object obj) {
        if (obj == null) {
            intent.getExtras().putString(str, null);
            return;
        }
        if (obj instanceof Parcelable) {
            intent.putExtra(str, (Parcelable) obj);
            return;
        }
        if (obj instanceof Parcelable[]) {
            intent.putExtra(str, (Parcelable[]) obj);
        } else if (obj instanceof Serializable) {
            intent.putExtra(str, (Serializable) obj);
        } else {
            throw new IllegalArgumentException("Unsupported type " + obj.getClass());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void x(Intent intent, Intent intent2, androidx.core.util.z<ClipData> zVar, boolean z10, androidx.core.util.z<Uri> zVar2, androidx.core.util.e<String> eVar) {
        CharSequence text;
        Uri uri;
        ClipData clipData = intent.getClipData();
        if (clipData == null) {
            return;
        }
        if (zVar != null && zVar.test(clipData)) {
            intent2.setClipData(clipData);
            return;
        }
        ClipData clipData2 = null;
        for (int i10 = 0; i10 < clipData.getItemCount(); i10++) {
            ClipData.Item itemAt = clipData.getItemAt(i10);
            if (Build.VERSION.SDK_INT >= 31) {
                c.a(i10, itemAt, eVar);
            } else {
                r(i10, itemAt, eVar);
            }
            if (z10) {
                text = itemAt.getText();
            } else {
                if (itemAt.getText() != null) {
                    StringBuilder sbA = o3.a("Item text cannot contain value. Item position: ", i10, ". Text: ");
                    sbA.append((Object) itemAt.getText());
                    eVar.accept(sbA.toString());
                }
                text = null;
            }
            if (zVar2 == null) {
                if (itemAt.getUri() != null) {
                    StringBuilder sbA2 = o3.a("Item URI is not allowed. Item position: ", i10, ". URI: ");
                    sbA2.append(itemAt.getUri());
                    eVar.accept(sbA2.toString());
                }
            } else if (itemAt.getUri() == null || zVar2.test(itemAt.getUri())) {
                uri = itemAt.getUri();
                if (text == null || uri != null) {
                    if (clipData2 != null) {
                        clipData2 = new ClipData(clipData.getDescription(), new ClipData.Item(text, null, uri));
                    } else {
                        clipData2.addItem(new ClipData.Item(text, null, uri));
                    }
                }
            } else {
                StringBuilder sbA3 = o3.a("Item URI is not allowed. Item position: ", i10, ". URI: ");
                sbA3.append(itemAt.getUri());
                eVar.accept(sbA3.toString());
            }
            uri = null;
            if (text == null) {
                if (clipData2 != null) {
                }
            }
        }
        if (clipData2 != null) {
            intent2.setClipData(clipData2);
        }
    }

    public Intent u(Intent intent, androidx.core.util.e<String> eVar) {
        Intent intent2 = new Intent();
        ComponentName component = intent.getComponent();
        if ((this.f42709h && component == null) || this.f42708g.test(component)) {
            intent2.setComponent(component);
        } else {
            eVar.accept("Component is not allowed: " + component);
            intent2.setComponent(new ComponentName("android", "java.lang.Void"));
        }
        String str = intent.getPackage();
        if (str == null || this.f42707f.test(str)) {
            intent2.setPackage(str);
        } else {
            eVar.accept("Package is not allowed: ".concat(str));
        }
        int flags = this.f42702a | intent.getFlags();
        int i10 = this.f42702a;
        if (flags == i10) {
            intent2.setFlags(intent.getFlags());
        } else {
            intent2.setFlags(intent.getFlags() & i10);
            eVar.accept("The intent contains flags that are not allowed: 0x" + Integer.toHexString(intent.getFlags() & (~this.f42702a)));
        }
        String action = intent.getAction();
        if (action == null || this.f42703b.test(action)) {
            intent2.setAction(action);
        } else {
            eVar.accept("Action is not allowed: ".concat(action));
        }
        Uri data = intent.getData();
        if (data == null || this.f42704c.test(data)) {
            intent2.setData(data);
        } else {
            eVar.accept("Data is not allowed: " + data);
        }
        String type = intent.getType();
        if (type == null || this.f42705d.test(type)) {
            intent2.setDataAndType(intent2.getData(), type);
        } else {
            eVar.accept("Type is not allowed: ".concat(type));
        }
        Set<String> categories = intent.getCategories();
        if (categories != null) {
            for (String str2 : categories) {
                if (this.f42706e.test(str2)) {
                    intent2.addCategory(str2);
                } else {
                    eVar.accept("Category is not allowed: " + str2);
                }
            }
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            for (String str3 : extras.keySet()) {
                if (str3.equals("android.intent.extra.STREAM") && (this.f42702a & 1) == 0) {
                    eVar.accept("Allowing Extra Stream requires also allowing at least  FLAG_GRANT_READ_URI_PERMISSION Flag.");
                } else if (!str3.equals("output") || ((~this.f42702a) & 3) == 0) {
                    Object obj = extras.get(str3);
                    androidx.core.util.z<Object> zVar = this.f42710i.get(str3);
                    if (zVar == null || !zVar.test(obj)) {
                        eVar.accept("Extra is not allowed. Key: " + str3 + ". Value: " + obj);
                    } else {
                        t(intent2, str3, obj);
                    }
                } else {
                    eVar.accept("Allowing Extra Output requires also allowing FLAG_GRANT_READ_URI_PERMISSION and FLAG_GRANT_WRITE_URI_PERMISSION Flags.");
                }
            }
        }
        x(intent, intent2, this.f42713l, this.f42711j, this.f42712k, eVar);
        if (Build.VERSION.SDK_INT >= 29) {
            if (this.f42714m) {
                b.b(intent2, b.a(intent));
            } else if (b.a(intent) != null) {
                eVar.accept("Identifier is not allowed: " + b.a(intent));
            }
        }
        if (this.f42715n) {
            intent2.setSelector(intent.getSelector());
        } else if (intent.getSelector() != null) {
            eVar.accept("Selector is not allowed: " + intent.getSelector());
        }
        if (this.f42716o) {
            intent2.setSourceBounds(intent.getSourceBounds());
            return intent2;
        }
        if (intent.getSourceBounds() != null) {
            eVar.accept("SourceBounds is not allowed: " + intent.getSourceBounds());
        }
        return intent2;
    }

    public Intent v(Intent intent) {
        return u(intent, new k());
    }

    public Intent w(Intent intent) {
        return u(intent, new j());
    }

    l(a aVar) {
    }
}