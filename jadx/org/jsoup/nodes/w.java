package org.jsoup.nodes;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jsoup.nodes.v;

/* JADX INFO: compiled from: NodeIterator.java */
/* JADX INFO: loaded from: classes7.dex */
public class w<T extends v> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private v f116972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private T f116973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private v f116974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private v f116975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private v f116976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class<T> f116977f;

    public w(v vVar, Class<T> cls) {
        org.jsoup.helper.k.q(vVar);
        org.jsoup.helper.k.q(cls);
        this.f116977f = cls;
        e(vVar);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private T a() {
        v vVarD0 = (T) this.f116974c;
        loop0: do {
            if (vVarD0.x() > 0) {
                vVarD0 = (T) vVarD0.w(0);
            } else if (this.f116972a.equals(vVarD0)) {
                vVarD0 = (T) null;
            } else if (vVarD0.q0() != null) {
                vVarD0 = (T) vVarD0.q0();
            } else {
                do {
                    vVarD0 = vVarD0.D0();
                    if (vVarD0 == null || this.f116972a.equals(vVarD0)) {
                        break loop0;
                    }
                } while (vVarD0.q0() == null);
                vVarD0 = (T) vVarD0.q0();
            }
            if (vVarD0 == null) {
                return null;
            }
        } while (!this.f116977f.isInstance(vVarD0));
        return (T) vVarD0;
    }

    public static w<v> b(v vVar) {
        return new w<>(vVar, v.class);
    }

    private void c() {
        if (this.f116973b != null) {
            return;
        }
        if (this.f116976e != null && !this.f116974c.h0()) {
            this.f116974c = this.f116975d;
        }
        this.f116973b = (T) a();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public T next() {
        c();
        T t10 = this.f116973b;
        if (t10 == null) {
            throw new NoSuchElementException();
        }
        this.f116975d = this.f116974c;
        this.f116974c = t10;
        this.f116976e = t10.D0();
        this.f116973b = null;
        return t10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void e(v vVar) {
        if (this.f116977f.isInstance(vVar)) {
            this.f116973b = vVar;
        }
        this.f116974c = vVar;
        this.f116975d = vVar;
        this.f116972a = vVar;
        this.f116976e = vVar.D0();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        c();
        return this.f116973b != null;
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f116974c.M0();
    }
}