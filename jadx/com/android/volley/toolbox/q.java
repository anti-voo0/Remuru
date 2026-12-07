package com.android.volley.toolbox;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import androidx.annotation.l0;
import androidx.annotation.q0;
import com.android.volley.VolleyError;
import com.android.volley.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: ImageLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.android.volley.o f72718a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f72720c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Runnable f72724g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f72719b = 100;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashMap<String, e> f72721d = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<String, e> f72722e = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Handler f72723f = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: ImageLoader.java */
    class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f72725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ImageView f72726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f72727c;

        a(int i10, ImageView imageView, int i11) {
            this.f72725a = i10;
            this.f72726b = imageView;
            this.f72727c = i11;
        }

        @Override // com.android.volley.toolbox.q.h
        public void a(g gVar, boolean z10) {
            if (gVar.d() != null) {
                this.f72726b.setImageBitmap(gVar.d());
                return;
            }
            int i10 = this.f72727c;
            if (i10 != 0) {
                this.f72726b.setImageResource(i10);
            }
        }

        @Override // com.android.volley.q.a
        public void onErrorResponse(VolleyError volleyError) {
            int i10 = this.f72725a;
            if (i10 != 0) {
                this.f72726b.setImageResource(i10);
            }
        }
    }

    /* JADX INFO: compiled from: ImageLoader.java */
    class b implements q.b<Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f72728a;

        b(String str) {
            this.f72728a = str;
        }

        @Override // com.android.volley.q.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResponse(Bitmap bitmap) {
            q.this.n(this.f72728a, bitmap);
        }
    }

    /* JADX INFO: compiled from: ImageLoader.java */
    class c implements q.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f72730a;

        c(String str) {
            this.f72730a = str;
        }

        @Override // com.android.volley.q.a
        public void onErrorResponse(VolleyError volleyError) {
            q.this.m(this.f72730a, volleyError);
        }
    }

    /* JADX INFO: compiled from: ImageLoader.java */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            for (e eVar : q.this.f72722e.values()) {
                for (g gVar : eVar.f72736d) {
                    if (gVar.f72738b != null) {
                        if (eVar.e() == null) {
                            gVar.f72737a = eVar.f72734b;
                            gVar.f72738b.a(gVar, false);
                        } else {
                            gVar.f72738b.onErrorResponse(eVar.e());
                        }
                    }
                }
            }
            q.this.f72722e.clear();
            q.this.f72724g = null;
        }
    }

    /* JADX INFO: compiled from: ImageLoader.java */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.android.volley.n<?> f72733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Bitmap f72734b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private VolleyError f72735c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<g> f72736d;

        public e(com.android.volley.n<?> nVar, g gVar) {
            ArrayList arrayList = new ArrayList();
            this.f72736d = arrayList;
            this.f72733a = nVar;
            arrayList.add(gVar);
        }

        public void d(g gVar) {
            this.f72736d.add(gVar);
        }

        public VolleyError e() {
            return this.f72735c;
        }

        public boolean f(g gVar) {
            this.f72736d.remove(gVar);
            if (this.f72736d.size() != 0) {
                return false;
            }
            this.f72733a.cancel();
            return true;
        }

        public void g(VolleyError volleyError) {
            this.f72735c = volleyError;
        }
    }

    /* JADX INFO: compiled from: ImageLoader.java */
    public interface f {
        void a(String str, Bitmap bitmap);

        @q0
        Bitmap b(String str);
    }

    /* JADX INFO: compiled from: ImageLoader.java */
    public class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Bitmap f72737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final h f72738b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f72739c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f72740d;

        public g(Bitmap bitmap, String str, String str2, h hVar) {
            this.f72737a = bitmap;
            this.f72740d = str;
            this.f72739c = str2;
            this.f72738b = hVar;
        }

        @l0
        public void c() {
            b0.a();
            if (this.f72738b == null) {
                return;
            }
            e eVar = (e) q.this.f72721d.get(this.f72739c);
            if (eVar != null) {
                if (eVar.f(this)) {
                    q.this.f72721d.remove(this.f72739c);
                    return;
                }
                return;
            }
            e eVar2 = (e) q.this.f72722e.get(this.f72739c);
            if (eVar2 != null) {
                eVar2.f(this);
                if (eVar2.f72736d.size() == 0) {
                    q.this.f72722e.remove(this.f72739c);
                }
            }
        }

        public Bitmap d() {
            return this.f72737a;
        }

        public String e() {
            return this.f72740d;
        }
    }

    /* JADX INFO: compiled from: ImageLoader.java */
    public interface h extends q.a {
        void a(g gVar, boolean z10);
    }

    public q(com.android.volley.o oVar, f fVar) {
        this.f72718a = oVar;
        this.f72720c = fVar;
    }

    private void d(String str, e eVar) {
        this.f72722e.put(str, eVar);
        if (this.f72724g == null) {
            d dVar = new d();
            this.f72724g = dVar;
            this.f72723f.postDelayed(dVar, this.f72719b);
        }
    }

    private static String h(String str, int i10, int i11, ImageView.ScaleType scaleType) {
        StringBuilder sb2 = new StringBuilder(str.length() + 12);
        sb2.append("#W");
        sb2.append(i10);
        sb2.append("#H");
        sb2.append(i11);
        sb2.append("#S");
        sb2.append(scaleType.ordinal());
        sb2.append(str);
        return sb2.toString();
    }

    public static h i(ImageView imageView, int i10, int i11) {
        return new a(i11, imageView, i10);
    }

    public g e(String str, h hVar) {
        return f(str, hVar, 0, 0);
    }

    public g f(String str, h hVar, int i10, int i11) {
        return g(str, hVar, i10, i11, ImageView.ScaleType.CENTER_INSIDE);
    }

    @l0
    public g g(String str, h hVar, int i10, int i11, ImageView.ScaleType scaleType) {
        b0.a();
        String strH = h(str, i10, i11, scaleType);
        Bitmap bitmapB = this.f72720c.b(strH);
        if (bitmapB != null) {
            g gVar = new g(bitmapB, str, null, null);
            hVar.a(gVar, true);
            return gVar;
        }
        g gVar2 = new g(null, str, strH, hVar);
        hVar.a(gVar2, true);
        e eVar = this.f72721d.get(strH);
        if (eVar == null) {
            eVar = this.f72722e.get(strH);
        }
        if (eVar != null) {
            eVar.d(gVar2);
            return gVar2;
        }
        com.android.volley.n<Bitmap> nVarL = l(str, i10, i11, scaleType, strH);
        this.f72718a.a(nVarL);
        this.f72721d.put(strH, new e(nVarL, gVar2));
        return gVar2;
    }

    public boolean j(String str, int i10, int i11) {
        return k(str, i10, i11, ImageView.ScaleType.CENTER_INSIDE);
    }

    @l0
    public boolean k(String str, int i10, int i11, ImageView.ScaleType scaleType) {
        b0.a();
        return this.f72720c.b(h(str, i10, i11, scaleType)) != null;
    }

    protected com.android.volley.n<Bitmap> l(String str, int i10, int i11, ImageView.ScaleType scaleType, String str2) {
        return new r(str, new b(str2), i10, i11, scaleType, Bitmap.Config.RGB_565, new c(str2));
    }

    protected void m(String str, VolleyError volleyError) {
        e eVarRemove = this.f72721d.remove(str);
        if (eVarRemove != null) {
            eVarRemove.g(volleyError);
            d(str, eVarRemove);
        }
    }

    protected void n(String str, Bitmap bitmap) {
        this.f72720c.a(str, bitmap);
        e eVarRemove = this.f72721d.remove(str);
        if (eVarRemove != null) {
            eVarRemove.f72734b = bitmap;
            d(str, eVarRemove);
        }
    }

    public void o(int i10) {
        this.f72719b = i10;
    }
}