package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: MultiValueSet.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f2<C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<C> f4513a = new HashSet();

    public void a(@androidx.annotation.o0 List<C> list) {
        this.f4513a.addAll(list);
    }

    @androidx.annotation.o0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract f2<C> clone();

    @androidx.annotation.o0
    public List<C> c() {
        return Collections.unmodifiableList(new ArrayList(this.f4513a));
    }
}