package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.compose.material3.ob;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: SizeConfigStrategy.java */
/* JADX INFO: loaded from: classes3.dex */
@x0(19)
public class o implements l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f75153d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Bitmap.Config[] f75154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Bitmap.Config[] f75155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Bitmap.Config[] f75156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Bitmap.Config[] f75157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Bitmap.Config[] f75158i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f75159a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h<b, Bitmap> f75160b = new h<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f75161c = new HashMap();

    /* JADX INFO: compiled from: SizeConfigStrategy.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f75162a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f75162a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f75162a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f75162a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f75162a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: SizeConfigStrategy.java */
    @m1
    static class c extends d<b> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b a() {
            return new b(this);
        }

        public b e(int i10, Bitmap.Config config) {
            b bVar = (b) b();
            bVar.b(i10, config);
            return bVar;
        }
    }

    static {
        Bitmap.Config[] configArr = (Bitmap.Config[]) Arrays.copyOf(new Bitmap.Config[]{Bitmap.Config.ARGB_8888, null}, 3);
        configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        f75154e = configArr;
        f75155f = configArr;
        f75156g = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f75157h = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f75158i = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    private void d(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> navigableMapJ = j(bitmap.getConfig());
        Integer num2 = navigableMapJ.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapJ.remove(num);
                return;
            } else {
                navigableMapJ.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + c(bitmap) + ", this: " + this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private b g(int i10, Bitmap.Config config) {
        b bVarE = this.f75159a.e(i10, config);
        Bitmap.Config[] configArrI = i(config);
        int length = configArrI.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                break;
            }
            Bitmap.Config config2 = configArrI[i11];
            Integer numCeilingKey = j(config2).ceilingKey(Integer.valueOf(i10));
            if (numCeilingKey == null || numCeilingKey.intValue() > i10 * 8) {
                i11++;
            } else if (numCeilingKey.intValue() != i10 || (config2 != null ? !config2.equals(config) : config != null)) {
                this.f75159a.c(bVarE);
                return this.f75159a.e(numCeilingKey.intValue(), config2);
            }
        }
    }

    static String h(int i10, Bitmap.Config config) {
        return "[" + i10 + "](" + config + ")";
    }

    private static Bitmap.Config[] i(Bitmap.Config config) {
        if (Bitmap.Config.RGBA_F16.equals(config)) {
            return f75155f;
        }
        int i10 = a.f75162a[config.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? new Bitmap.Config[]{config} : f75158i : f75157h : f75156g : f75154e;
    }

    private NavigableMap<Integer, Integer> j(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f75161c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f75161c.put(config, treeMap);
        return treeMap;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.l
    public String a(int i10, int i11, Bitmap.Config config) {
        return h(com.bumptech.glide.util.m.g(i10, i11, config), config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.l
    public int b(Bitmap bitmap) {
        return com.bumptech.glide.util.m.h(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.l
    public String c(Bitmap bitmap) {
        return h(com.bumptech.glide.util.m.h(bitmap), bitmap.getConfig());
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.l
    public void e(Bitmap bitmap) {
        b bVarE = this.f75159a.e(com.bumptech.glide.util.m.h(bitmap), bitmap.getConfig());
        this.f75160b.d(bVarE, bitmap);
        NavigableMap<Integer, Integer> navigableMapJ = j(bitmap.getConfig());
        Integer num = navigableMapJ.get(Integer.valueOf(bVarE.f75164b));
        navigableMapJ.put(Integer.valueOf(bVarE.f75164b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.l
    @q0
    public Bitmap f(int i10, int i11, Bitmap.Config config) {
        b bVarG = g(com.bumptech.glide.util.m.g(i10, i11, config), config);
        Bitmap bitmap = (Bitmap) this.f75160b.a(bVarG);
        if (bitmap != null) {
            d(Integer.valueOf(bVarG.f75164b), bitmap);
            bitmap.reconfigure(i10, i11, config);
        }
        return bitmap;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.l
    @q0
    public Bitmap removeLast() {
        Bitmap bitmap = (Bitmap) this.f75160b.f();
        if (bitmap != null) {
            d(Integer.valueOf(com.bumptech.glide.util.m.h(bitmap)), bitmap);
        }
        return bitmap;
    }

    public String toString() {
        StringBuilder sbA = ob.a("SizeConfigStrategy{groupedMap=");
        sbA.append(this.f75160b);
        sbA.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f75161c.entrySet()) {
            sbA.append(entry.getKey());
            sbA.append('[');
            sbA.append(entry.getValue());
            sbA.append("], ");
        }
        if (!this.f75161c.isEmpty()) {
            sbA.replace(sbA.length() - 2, sbA.length(), "");
        }
        sbA.append(")}");
        return sbA.toString();
    }

    /* JADX INFO: compiled from: SizeConfigStrategy.java */
    @m1
    static final class b implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f75163a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f75164b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap.Config f75165c;

        public b(c cVar) {
            this.f75163a = cVar;
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.m
        public void a() {
            this.f75163a.c(this);
        }

        public void b(int i10, Bitmap.Config config) {
            this.f75164b = i10;
            this.f75165c = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f75164b == bVar.f75164b && com.bumptech.glide.util.m.d(this.f75165c, bVar.f75165c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i10 = this.f75164b * 31;
            Bitmap.Config config = this.f75165c;
            return i10 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return o.h(this.f75164b, this.f75165c);
        }

        @m1
        b(c cVar, int i10, Bitmap.Config config) {
            this(cVar);
            this.f75164b = i10;
            this.f75165c = config;
        }
    }
}