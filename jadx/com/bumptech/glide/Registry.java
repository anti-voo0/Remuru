package com.bumptech.glide;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.util.s;
import androidx.datastore.preferences.protobuf.o1;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.e;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.model.n;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.load.model.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class Registry {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f74651k = "Gif";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f74652l = "Bitmap";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f74653m = "BitmapDrawable";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f74654n = "legacy_prepend_all";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f74655o = "legacy_append";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f74656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.provider.a f74657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.provider.e f74658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.bumptech.glide.provider.f f74659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.bumptech.glide.load.data.f f74660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.bumptech.glide.load.resource.transcode.f f74661f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.bumptech.glide.provider.b f74662g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.provider.d f74663h = new com.bumptech.glide.provider.d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.bumptech.glide.provider.c f74664i = new com.bumptech.glide.provider.c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final s.a<List<Throwable>> f74665j;

    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(@o0 String str) {
            super(str);
        }
    }

    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(@o0 Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(@o0 Class<?> cls) {
            super(o1.a("Failed to find source encoder for data class: ", cls));
        }
    }

    public Registry() {
        s.a<List<Throwable>> aVarG = com.bumptech.glide.util.pool.a.g(20);
        this.f74665j = aVarG;
        this.f74656a = new p(aVarG);
        this.f74657b = new com.bumptech.glide.provider.a();
        this.f74658c = new com.bumptech.glide.provider.e();
        this.f74659d = new com.bumptech.glide.provider.f();
        this.f74660e = new com.bumptech.glide.load.data.f();
        this.f74661f = new com.bumptech.glide.load.resource.transcode.f();
        this.f74662g = new com.bumptech.glide.provider.b();
        z(Arrays.asList("Gif", "Bitmap", "BitmapDrawable"));
    }

    @o0
    private <Data, TResource, Transcode> List<com.bumptech.glide.load.engine.i<Data, TResource, Transcode>> f(@o0 Class<Data> cls, @o0 Class<TResource> cls2, @o0 Class<Transcode> cls3) {
        Class<Data> cls4 = cls;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) this.f74658c.d(cls4, cls2);
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            Class cls5 = (Class) arrayList2.get(i10);
            ArrayList arrayList3 = (ArrayList) this.f74661f.b(cls5, cls3);
            int size2 = arrayList3.size();
            for (int i12 = 0; i12 < size2; i12++) {
                Class cls6 = (Class) arrayList3.get(i12);
                arrayList.add(new com.bumptech.glide.load.engine.i(cls4, cls5, cls6, this.f74658c.b(cls4, cls5), this.f74661f.a(cls5, cls6), this.f74665j));
                cls4 = cls;
            }
            cls4 = cls;
            i10 = i11;
        }
        return arrayList;
    }

    @o0
    public <Data> Registry a(@o0 Class<Data> cls, @o0 com.bumptech.glide.load.d<Data> dVar) {
        this.f74657b.a(cls, dVar);
        return this;
    }

    @o0
    public <TResource> Registry b(@o0 Class<TResource> cls, @o0 com.bumptech.glide.load.l<TResource> lVar) {
        this.f74659d.a(cls, lVar);
        return this;
    }

    @o0
    public <Data, TResource> Registry c(@o0 Class<Data> cls, @o0 Class<TResource> cls2, @o0 com.bumptech.glide.load.k<Data, TResource> kVar) {
        e("legacy_append", cls, cls2, kVar);
        return this;
    }

    @o0
    public <Model, Data> Registry d(@o0 Class<Model> cls, @o0 Class<Data> cls2, @o0 o<Model, Data> oVar) {
        this.f74656a.a(cls, cls2, oVar);
        return this;
    }

    @o0
    public <Data, TResource> Registry e(@o0 String str, @o0 Class<Data> cls, @o0 Class<TResource> cls2, @o0 com.bumptech.glide.load.k<Data, TResource> kVar) {
        this.f74658c.a(str, kVar, cls, cls2);
        return this;
    }

    @o0
    public List<ImageHeaderParser> g() {
        List<ImageHeaderParser> listB = this.f74662g.b();
        if (listB.isEmpty()) {
            throw new NoImageHeaderParserException();
        }
        return listB;
    }

    @q0
    public <Data, TResource, Transcode> com.bumptech.glide.load.engine.s<Data, TResource, Transcode> h(@o0 Class<Data> cls, @o0 Class<TResource> cls2, @o0 Class<Transcode> cls3) {
        Class<Data> cls4;
        Class<TResource> cls5;
        Class<Transcode> cls6;
        com.bumptech.glide.load.engine.s<Data, TResource, Transcode> sVarA = this.f74664i.a(cls, cls2, cls3);
        com.bumptech.glide.load.engine.s<Data, TResource, Transcode> sVar = null;
        if (this.f74664i.c(sVarA)) {
            return null;
        }
        if (sVarA != null) {
            return sVarA;
        }
        List<com.bumptech.glide.load.engine.i<Data, TResource, Transcode>> listF = f(cls, cls2, cls3);
        if (((ArrayList) listF).isEmpty()) {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
        } else {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
            sVar = new com.bumptech.glide.load.engine.s<>(cls4, cls5, cls6, listF, this.f74665j);
        }
        this.f74664i.d(cls4, cls5, cls6, sVar);
        return sVar;
    }

    @o0
    public <Model> List<n<Model, ?>> i(@o0 Model model) {
        return this.f74656a.e(model);
    }

    @o0
    public <Model, TResource, Transcode> List<Class<?>> j(@o0 Class<Model> cls, @o0 Class<TResource> cls2, @o0 Class<Transcode> cls3) {
        List<Class<?>> listB = this.f74663h.b(cls, cls2, cls3);
        List<Class<?>> list = listB;
        if (listB == null) {
            ArrayList arrayList = new ArrayList();
            Iterator<Class<?>> it = this.f74656a.d(cls).iterator();
            while (it.hasNext()) {
                ArrayList arrayList2 = (ArrayList) this.f74658c.d(it.next(), cls2);
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList2.get(i10);
                    i10++;
                    Class cls4 = (Class) obj;
                    if (!((ArrayList) this.f74661f.b(cls4, cls3)).isEmpty() && !arrayList.contains(cls4)) {
                        arrayList.add(cls4);
                    }
                }
            }
            this.f74663h.c(cls, cls2, cls3, Collections.unmodifiableList(arrayList));
            list = arrayList;
        }
        return list;
    }

    @o0
    public <X> com.bumptech.glide.load.l<X> k(@o0 u<X> uVar) throws NoResultEncoderAvailableException {
        com.bumptech.glide.load.l<X> lVarB = this.f74659d.b(uVar.c());
        if (lVarB != null) {
            return lVarB;
        }
        throw new NoResultEncoderAvailableException(uVar.c());
    }

    @o0
    public <X> com.bumptech.glide.load.data.e<X> l(@o0 X x10) {
        return this.f74660e.a(x10);
    }

    @o0
    public <X> com.bumptech.glide.load.d<X> m(@o0 X x10) throws NoSourceEncoderAvailableException {
        com.bumptech.glide.load.d<X> dVarB = this.f74657b.b(x10.getClass());
        if (dVarB != null) {
            return dVarB;
        }
        throw new NoSourceEncoderAvailableException(x10.getClass());
    }

    public boolean n(@o0 u<?> uVar) {
        return this.f74659d.b(uVar.c()) != null;
    }

    @o0
    public <Data> Registry o(@o0 Class<Data> cls, @o0 com.bumptech.glide.load.d<Data> dVar) {
        this.f74657b.c(cls, dVar);
        return this;
    }

    @o0
    public <TResource> Registry p(@o0 Class<TResource> cls, @o0 com.bumptech.glide.load.l<TResource> lVar) {
        this.f74659d.c(cls, lVar);
        return this;
    }

    @o0
    public <Data, TResource> Registry q(@o0 Class<Data> cls, @o0 Class<TResource> cls2, @o0 com.bumptech.glide.load.k<Data, TResource> kVar) {
        s("legacy_prepend_all", cls, cls2, kVar);
        return this;
    }

    @o0
    public <Model, Data> Registry r(@o0 Class<Model> cls, @o0 Class<Data> cls2, @o0 o<Model, Data> oVar) {
        this.f74656a.g(cls, cls2, oVar);
        return this;
    }

    @o0
    public <Data, TResource> Registry s(@o0 String str, @o0 Class<Data> cls, @o0 Class<TResource> cls2, @o0 com.bumptech.glide.load.k<Data, TResource> kVar) {
        this.f74658c.e(str, kVar, cls, cls2);
        return this;
    }

    @o0
    public Registry t(@o0 ImageHeaderParser imageHeaderParser) {
        this.f74662g.a(imageHeaderParser);
        return this;
    }

    @o0
    public Registry u(@o0 e.a<?> aVar) {
        this.f74660e.b(aVar);
        return this;
    }

    @o0
    @Deprecated
    public <Data> Registry v(@o0 Class<Data> cls, @o0 com.bumptech.glide.load.d<Data> dVar) {
        return a(cls, dVar);
    }

    @o0
    @Deprecated
    public <TResource> Registry w(@o0 Class<TResource> cls, @o0 com.bumptech.glide.load.l<TResource> lVar) {
        return b(cls, lVar);
    }

    @o0
    public <TResource, Transcode> Registry x(@o0 Class<TResource> cls, @o0 Class<Transcode> cls2, @o0 com.bumptech.glide.load.resource.transcode.e<TResource, Transcode> eVar) {
        this.f74661f.c(cls, cls2, eVar);
        return this;
    }

    @o0
    public <Model, Data> Registry y(@o0 Class<Model> cls, @o0 Class<Data> cls2, @o0 o<? extends Model, ? extends Data> oVar) {
        this.f74656a.i(cls, cls2, oVar);
        return this;
    }

    @o0
    public final Registry z(@o0 List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        arrayList.add(0, "legacy_prepend_all");
        arrayList.add("legacy_append");
        this.f74658c.f(arrayList);
        return this;
    }

    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(@o0 Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> NoModelLoaderAvailableException(@o0 M m10, @o0 List<n<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m10);
        }

        public NoModelLoaderAvailableException(@o0 Class<?> cls, @o0 Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }
}