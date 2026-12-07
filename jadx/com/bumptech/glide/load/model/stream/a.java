package com.bumptech.glide.load.model.stream;

import android.text.TextUtils;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.bumptech.glide.load.model.m;
import com.bumptech.glide.load.model.n;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: BaseGlideUrlLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<Model> implements n<Model, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n<com.bumptech.glide.load.model.g, InputStream> f75591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private final m<Model, com.bumptech.glide.load.model.g> f75592b;

    protected a(n<com.bumptech.glide.load.model.g, InputStream> nVar) {
        this(nVar, null);
    }

    private static List<com.bumptech.glide.load.f> c(Collection<String> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(new com.bumptech.glide.load.model.g(it.next()));
        }
        return arrayList;
    }

    @Override // com.bumptech.glide.load.model.n
    @q0
    public n.a<InputStream> a(@o0 Model model, int i10, int i11, @o0 com.bumptech.glide.load.i iVar) {
        m<Model, com.bumptech.glide.load.model.g> mVar = this.f75592b;
        com.bumptech.glide.load.model.g gVar = mVar != null ? (com.bumptech.glide.load.model.g) mVar.b(model, i10, i11) : null;
        if (gVar == null) {
            String strF = f(model, i10, i11, iVar);
            if (TextUtils.isEmpty(strF)) {
                return null;
            }
            com.bumptech.glide.load.model.g gVar2 = new com.bumptech.glide.load.model.g(strF, e(model, i10, i11, iVar));
            m<Model, com.bumptech.glide.load.model.g> mVar2 = this.f75592b;
            if (mVar2 != null) {
                mVar2.c(model, i10, i11, gVar2);
            }
            gVar = gVar2;
        }
        d(model, i10, i11, iVar);
        List list = Collections.EMPTY_LIST;
        n.a<InputStream> aVarA = this.f75591a.a(gVar, i10, i11, iVar);
        return (aVarA == null || list.isEmpty()) ? aVarA : new n.a<>(aVarA.f75559a, c(list), aVarA.f75561c);
    }

    protected List<String> d(Model model, int i10, int i11, com.bumptech.glide.load.i iVar) {
        return Collections.EMPTY_LIST;
    }

    @q0
    protected com.bumptech.glide.load.model.h e(Model model, int i10, int i11, com.bumptech.glide.load.i iVar) {
        return com.bumptech.glide.load.model.h.f75537b;
    }

    protected abstract String f(Model model, int i10, int i11, com.bumptech.glide.load.i iVar);

    protected a(n<com.bumptech.glide.load.model.g, InputStream> nVar, @q0 m<Model, com.bumptech.glide.load.model.g> mVar) {
        this.f75591a = nVar;
        this.f75592b = mVar;
    }
}