package androidx.core.view;

import android.content.ClipData;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Pair;
import android.view.ContentInfo;
import androidx.annotation.c1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

/* JADX INFO: compiled from: ContentInfoCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f43881b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f43882c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f43883d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f43884e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f43885f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f43886g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f43887h = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f43888a;

    /* JADX INFO: compiled from: ContentInfoCompat.java */
    @androidx.annotation.x0(31)
    private static final class a {
        private a() {
        }

        public static Pair<ContentInfo, ContentInfo> a(ContentInfo contentInfo, final Predicate<ClipData.Item> predicate) {
            ClipData clip = contentInfo.getClip();
            if (clip.getItemCount() != 1) {
                Objects.requireNonNull(predicate);
                Pair<ClipData, ClipData> pairH = e.h(clip, new androidx.core.util.z() { // from class: androidx.core.view.d
                    @Override // androidx.core.util.z
                    public final boolean test(Object obj) {
                        return predicate.test((ClipData.Item) obj);
                    }
                });
                return pairH.first == null ? Pair.create(null, contentInfo) : pairH.second == null ? Pair.create(contentInfo, null) : Pair.create(new ContentInfo.Builder(contentInfo).setClip((ClipData) pairH.first).build(), new ContentInfo.Builder(contentInfo).setClip((ClipData) pairH.second).build());
            }
            boolean zTest = predicate.test(clip.getItemAt(0));
            ContentInfo contentInfo2 = zTest ? contentInfo : null;
            if (zTest) {
                contentInfo = null;
            }
            return Pair.create(contentInfo2, contentInfo);
        }
    }

    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private interface d {
        void a(Uri uri);

        void b(ClipData clipData);

        e build();

        void c(int i10);

        void setExtras(Bundle bundle);

        void setFlags(int i10);
    }

    /* JADX INFO: compiled from: ContentInfoCompat.java */
    @androidx.annotation.x0(31)
    private static final class f implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo f43896a;

        f(ContentInfo contentInfo) {
            contentInfo.getClass();
            this.f43896a = androidx.core.view.c.a(contentInfo);
        }

        @Override // androidx.core.view.e.g
        public ContentInfo a() {
            return this.f43896a;
        }

        @Override // androidx.core.view.e.g
        public Uri b() {
            return this.f43896a.getLinkUri();
        }

        @Override // androidx.core.view.e.g
        public ClipData d() {
            return this.f43896a.getClip();
        }

        @Override // androidx.core.view.e.g
        public Bundle getExtras() {
            return this.f43896a.getExtras();
        }

        @Override // androidx.core.view.e.g
        public int getFlags() {
            return this.f43896a.getFlags();
        }

        @Override // androidx.core.view.e.g
        public int getSource() {
            return this.f43896a.getSource();
        }

        public String toString() {
            return "ContentInfoCompat{" + this.f43896a + "}";
        }
    }

    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private interface g {
        ContentInfo a();

        Uri b();

        ClipData d();

        Bundle getExtras();

        int getFlags();

        int getSource();
    }

    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private static final class h implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ClipData f43897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f43898b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f43899c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Uri f43900d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Bundle f43901e;

        h(C0370e c0370e) {
            ClipData clipData = c0370e.f43891a;
            clipData.getClass();
            this.f43897a = clipData;
            int i10 = c0370e.f43892b;
            androidx.core.util.t.g(i10, 0, 5, "source");
            this.f43898b = i10;
            int i11 = c0370e.f43893c;
            androidx.core.util.t.k(i11, 1);
            this.f43899c = i11;
            this.f43900d = c0370e.f43894d;
            this.f43901e = c0370e.f43895e;
        }

        @Override // androidx.core.view.e.g
        public ContentInfo a() {
            return null;
        }

        @Override // androidx.core.view.e.g
        public Uri b() {
            return this.f43900d;
        }

        @Override // androidx.core.view.e.g
        public ClipData d() {
            return this.f43897a;
        }

        @Override // androidx.core.view.e.g
        public Bundle getExtras() {
            return this.f43901e;
        }

        @Override // androidx.core.view.e.g
        public int getFlags() {
            return this.f43899c;
        }

        @Override // androidx.core.view.e.g
        public int getSource() {
            return this.f43898b;
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder("ContentInfoCompat{clip=");
            sb2.append(this.f43897a.getDescription());
            sb2.append(", source=");
            sb2.append(e.k(this.f43898b));
            sb2.append(", flags=");
            sb2.append(e.b(this.f43899c));
            if (this.f43900d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f43900d.toString().length() + ")";
            }
            sb2.append(str);
            return android.support.v4.media.c.a(sb2, this.f43901e != null ? ", hasExtras" : "", "}");
        }
    }

    /* JADX INFO: compiled from: ContentInfoCompat.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface i {
    }

    /* JADX INFO: compiled from: ContentInfoCompat.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface j {
    }

    e(g gVar) {
        this.f43888a = gVar;
    }

    static ClipData a(ClipDescription clipDescription, List<ClipData.Item> list) {
        ClipData clipData = new ClipData(new ClipDescription(clipDescription), list.get(0));
        for (int i10 = 1; i10 < list.size(); i10++) {
            clipData.addItem(list.get(i10));
        }
        return clipData;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    static String b(int i10) {
        return (i10 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i10);
    }

    static Pair<ClipData, ClipData> h(ClipData clipData, androidx.core.util.z<ClipData.Item> zVar) {
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        for (int i10 = 0; i10 < clipData.getItemCount(); i10++) {
            ClipData.Item itemAt = clipData.getItemAt(i10);
            if (zVar.test(itemAt)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(itemAt);
            } else {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(itemAt);
            }
        }
        return arrayList == null ? Pair.create(null, clipData) : arrayList2 == null ? Pair.create(clipData, null) : Pair.create(a(clipData.getDescription(), arrayList), a(clipData.getDescription(), arrayList2));
    }

    @androidx.annotation.x0(31)
    public static Pair<ContentInfo, ContentInfo> i(ContentInfo contentInfo, Predicate<ClipData.Item> predicate) {
        return a.a(contentInfo, predicate);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    static String k(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? String.valueOf(i10) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP";
    }

    @androidx.annotation.x0(31)
    public static e m(ContentInfo contentInfo) {
        return new e(new f(contentInfo));
    }

    public ClipData c() {
        return this.f43888a.d();
    }

    public Bundle d() {
        return this.f43888a.getExtras();
    }

    public int e() {
        return this.f43888a.getFlags();
    }

    public Uri f() {
        return this.f43888a.b();
    }

    public int g() {
        return this.f43888a.getSource();
    }

    public Pair<e, e> j(androidx.core.util.z<ClipData.Item> zVar) {
        ClipData clipDataD = this.f43888a.d();
        if (clipDataD.getItemCount() == 1) {
            boolean zTest = zVar.test(clipDataD.getItemAt(0));
            return Pair.create(zTest ? this : null, zTest ? null : this);
        }
        Pair<ClipData, ClipData> pairH = h(clipDataD, zVar);
        if (pairH.first == null) {
            return Pair.create(null, this);
        }
        if (pairH.second == null) {
            return Pair.create(this, null);
        }
        b bVar = new b(this);
        bVar.b((ClipData) pairH.first);
        e eVarA = bVar.a();
        b bVar2 = new b(this);
        bVar2.b((ClipData) pairH.second);
        return Pair.create(eVarA, bVar2.a());
    }

    @androidx.annotation.x0(31)
    public ContentInfo l() {
        ContentInfo contentInfoA = this.f43888a.a();
        Objects.requireNonNull(contentInfoA);
        return androidx.core.view.c.a(contentInfoA);
    }

    public String toString() {
        return this.f43888a.toString();
    }

    /* JADX INFO: compiled from: ContentInfoCompat.java */
    @androidx.annotation.x0(31)
    private static final class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentInfo.Builder f43890a;

        c(ClipData clipData, int i10) {
            this.f43890a = n.a(clipData, i10);
        }

        @Override // androidx.core.view.e.d
        public void a(Uri uri) {
            this.f43890a.setLinkUri(uri);
        }

        @Override // androidx.core.view.e.d
        public void b(ClipData clipData) {
            this.f43890a.setClip(clipData);
        }

        @Override // androidx.core.view.e.d
        public e build() {
            return new e(new f(this.f43890a.build()));
        }

        @Override // androidx.core.view.e.d
        public void c(int i10) {
            this.f43890a.setSource(i10);
        }

        @Override // androidx.core.view.e.d
        public void setExtras(Bundle bundle) {
            this.f43890a.setExtras(bundle);
        }

        @Override // androidx.core.view.e.d
        public void setFlags(int i10) {
            this.f43890a.setFlags(i10);
        }

        c(e eVar) {
            m.a();
            this.f43890a = l.a(eVar.l());
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ContentInfoCompat.java */
    private static final class C0370e implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ClipData f43891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f43892b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f43893c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Uri f43894d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Bundle f43895e;

        C0370e(ClipData clipData, int i10) {
            this.f43891a = clipData;
            this.f43892b = i10;
        }

        @Override // androidx.core.view.e.d
        public void a(Uri uri) {
            this.f43894d = uri;
        }

        @Override // androidx.core.view.e.d
        public void b(ClipData clipData) {
            this.f43891a = clipData;
        }

        @Override // androidx.core.view.e.d
        public e build() {
            return new e(new h(this));
        }

        @Override // androidx.core.view.e.d
        public void c(int i10) {
            this.f43892b = i10;
        }

        @Override // androidx.core.view.e.d
        public void setExtras(Bundle bundle) {
            this.f43895e = bundle;
        }

        @Override // androidx.core.view.e.d
        public void setFlags(int i10) {
            this.f43893c = i10;
        }

        C0370e(e eVar) {
            this.f43891a = eVar.c();
            this.f43892b = eVar.g();
            this.f43893c = eVar.e();
            this.f43894d = eVar.f();
            this.f43895e = eVar.d();
        }
    }

    /* JADX INFO: compiled from: ContentInfoCompat.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f43889a;

        public b(e eVar) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f43889a = new c(eVar);
            } else {
                this.f43889a = new C0370e(eVar);
            }
        }

        public e a() {
            return this.f43889a.build();
        }

        public b b(ClipData clipData) {
            this.f43889a.b(clipData);
            return this;
        }

        public b c(Bundle bundle) {
            this.f43889a.setExtras(bundle);
            return this;
        }

        public b d(int i10) {
            this.f43889a.setFlags(i10);
            return this;
        }

        public b e(Uri uri) {
            this.f43889a.a(uri);
            return this;
        }

        public b f(int i10) {
            this.f43889a.c(i10);
            return this;
        }

        public b(ClipData clipData, int i10) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.f43889a = new c(clipData, i10);
            } else {
                this.f43889a = new C0370e(clipData, i10);
            }
        }
    }
}