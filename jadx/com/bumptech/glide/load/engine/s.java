package com.bumptech.glide.load.engine;

import androidx.annotation.o0;
import androidx.core.util.s;
import com.bumptech.glide.load.engine.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: LoadPath.java */
/* JADX INFO: loaded from: classes3.dex */
public class s<Data, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<Data> f75449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s.a<List<Throwable>> f75450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<? extends i<Data, ResourceType, Transcode>> f75451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f75452d;

    public s(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<i<Data, ResourceType, Transcode>> list, s.a<List<Throwable>> aVar) {
        this.f75449a = cls;
        this.f75450b = aVar;
        com.bumptech.glide.util.k.c(list);
        this.f75451c = list;
        this.f75452d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private u<Transcode> c(com.bumptech.glide.load.data.e<Data> eVar, @o0 com.bumptech.glide.load.i iVar, int i10, int i11, i.a<ResourceType> aVar, List<Throwable> list) throws GlideException {
        int size = this.f75451c.size();
        u<Transcode> uVarA = null;
        for (int i12 = 0; i12 < size; i12++) {
            try {
                uVarA = this.f75451c.get(i12).a(eVar, i10, i11, iVar, aVar);
            } catch (GlideException e10) {
                list.add(e10);
            }
            if (uVarA != null) {
                break;
            }
        }
        if (uVarA != null) {
            return uVarA;
        }
        throw new GlideException(this.f75452d, new ArrayList(list));
    }

    public Class<Data> a() {
        return this.f75449a;
    }

    public u<Transcode> b(com.bumptech.glide.load.data.e<Data> eVar, @o0 com.bumptech.glide.load.i iVar, int i10, int i11, i.a<ResourceType> aVar) throws GlideException {
        Object objA = this.f75450b.a();
        com.bumptech.glide.util.k.e(objA, "Argument must not be null");
        List<Throwable> list = (List) objA;
        try {
            return c(eVar, iVar, i10, i11, aVar, list);
        } finally {
            this.f75450b.b(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f75451c.toArray()) + '}';
    }
}