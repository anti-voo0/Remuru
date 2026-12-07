package org.greenrobot.eventbus;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: PendingPost.java */
/* JADX INFO: loaded from: classes7.dex */
final class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<i> f116473d = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f116474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    p f116475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    i f116476c;

    private i(Object obj, p pVar) {
        this.f116474a = obj;
        this.f116475b = pVar;
    }

    static i a(p pVar, Object obj) {
        List<i> list = f116473d;
        synchronized (list) {
            try {
                int size = list.size();
                if (size <= 0) {
                    return new i(obj, pVar);
                }
                i iVarRemove = list.remove(size - 1);
                iVarRemove.f116474a = obj;
                iVarRemove.f116475b = pVar;
                iVarRemove.f116476c = null;
                return iVarRemove;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void b(i iVar) {
        iVar.f116474a = null;
        iVar.f116475b = null;
        iVar.f116476c = null;
        List<i> list = f116473d;
        synchronized (list) {
            try {
                if (list.size() < 10000) {
                    list.add(iVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}