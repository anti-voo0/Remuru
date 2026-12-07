package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.o0;
import androidx.core.util.s;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: DecodePath.java */
/* JADX INFO: loaded from: classes3.dex */
public class i<DataType, ResourceType, Transcode> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f75328f = "DecodePath";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<DataType> f75329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<? extends com.bumptech.glide.load.k<DataType, ResourceType>> f75330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.load.resource.transcode.e<ResourceType, Transcode> f75331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s.a<List<Throwable>> f75332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f75333e;

    /* JADX INFO: compiled from: DecodePath.java */
    interface a<ResourceType> {
        @o0
        u<ResourceType> a(@o0 u<ResourceType> uVar);
    }

    public i(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends com.bumptech.glide.load.k<DataType, ResourceType>> list, com.bumptech.glide.load.resource.transcode.e<ResourceType, Transcode> eVar, s.a<List<Throwable>> aVar) {
        this.f75329a = cls;
        this.f75330b = list;
        this.f75331c = eVar;
        this.f75332d = aVar;
        this.f75333e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    @o0
    private u<ResourceType> b(com.bumptech.glide.load.data.e<DataType> eVar, int i10, int i11, @o0 com.bumptech.glide.load.i iVar) throws GlideException {
        Object objA = this.f75332d.a();
        com.bumptech.glide.util.k.e(objA, "Argument must not be null");
        List<Throwable> list = (List) objA;
        try {
            return c(eVar, i10, i11, iVar, list);
        } finally {
            this.f75332d.b(list);
        }
    }

    @o0
    private u<ResourceType> c(com.bumptech.glide.load.data.e<DataType> eVar, int i10, int i11, @o0 com.bumptech.glide.load.i iVar, List<Throwable> list) throws GlideException {
        int size = this.f75330b.size();
        u<ResourceType> uVarB = null;
        for (int i12 = 0; i12 < size; i12++) {
            com.bumptech.glide.load.k<DataType, ResourceType> kVar = this.f75330b.get(i12);
            try {
                if (kVar.a(eVar.a(), iVar)) {
                    uVarB = kVar.b(eVar.a(), i10, i11, iVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e10) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Objects.toString(kVar);
                }
                list.add(e10);
            }
            if (uVarB != null) {
                break;
            }
        }
        if (uVarB != null) {
            return uVarB;
        }
        throw new GlideException(this.f75333e, new ArrayList(list));
    }

    public u<Transcode> a(com.bumptech.glide.load.data.e<DataType> eVar, int i10, int i11, @o0 com.bumptech.glide.load.i iVar, a<ResourceType> aVar) throws GlideException {
        return this.f75331c.a(aVar.a(b(eVar, i10, i11, iVar)), iVar);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f75329a + ", decoders=" + this.f75330b + ", transcoder=" + this.f75331c + '}';
    }
}