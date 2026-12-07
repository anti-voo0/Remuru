package androidx.savedstate.serialization;

import android.os.Bundle;
import androidx.compose.material3.ob;
import androidx.savedstate.j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: SavedStateRegistryOwnerDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00028\u00000\u0003B=\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0018\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J&\u0010\u001a\u001a\u00028\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ.\u0010\u001d\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010\u001c\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001fR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010 R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010#R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010$R\u0016\u0010\u001c\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010%¨\u0006&"}, d2 = {"Landroidx/savedstate/serialization/q;", "", "T", "Lkotlin/properties/ReadWriteProperty;", "Landroidx/savedstate/j;", "registry", "Lkotlinx/serialization/j;", "serializer", "", "key", "Landroidx/savedstate/serialization/h;", "configuration", "Lkotlin/Function0;", "init", "<init>", "(Landroidx/savedstate/j;Lkotlinx/serialization/j;Ljava/lang/String;Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function0;)V", "e", "(Ljava/lang/String;)Ljava/lang/Object;", "", "f", "(Ljava/lang/String;)V", "thisRef", "Lkotlin/reflect/KProperty;", "property", "d", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/String;", "a", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "value", "b", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V", "Landroidx/savedstate/j;", "Lkotlinx/serialization/j;", "c", "Ljava/lang/String;", "Landroidx/savedstate/serialization/h;", "Lkotlin/jvm/functions/Function0;", "Ljava/lang/Object;", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class q<T> implements ReadWriteProperty<Object, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.savedstate.j f63112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.j<T> f63113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final String f63114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final h f63115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Function0<T> f63116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private T f63117f;

    /* JADX WARN: Multi-variable type inference failed */
    public q(@qd.l androidx.savedstate.j registry, @qd.l kotlinx.serialization.j<T> serializer, @qd.m String str, @qd.l h configuration, @qd.l Function0<? extends T> init) {
        Intrinsics.p(registry, "registry");
        Intrinsics.p(serializer, "serializer");
        Intrinsics.p(configuration, "configuration");
        Intrinsics.p(init, "init");
        this.f63112a = registry;
        this.f63113b = serializer;
        this.f63114c = str;
        this.f63115d = configuration;
        this.f63116e = init;
    }

    private final String d(Object obj, KProperty<?> kProperty) {
        String str;
        if (obj != null) {
            str = ((ClassReference) Reflection.d(obj.getClass())).l() + org.apache.commons.io.j.f116242a;
        } else {
            str = "";
        }
        StringBuilder sbA = ob.a(str);
        sbA.append(kProperty.getName());
        return sbA.toString();
    }

    private final T e(String str) {
        Bundle bundleA = this.f63112a.a(str);
        if (bundleA != null) {
            return (T) k.c(this.f63113b, bundleA, this.f63115d);
        }
        return null;
    }

    private final void f(String str) {
        this.f63112a.d(str, new j.b() { // from class: androidx.savedstate.serialization.p
            @Override // androidx.savedstate.j.b
            public final Bundle saveState() {
                return q.g(this.f63111a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle g(q qVar) {
        kotlinx.serialization.j<T> jVar = qVar.f63113b;
        T t10 = qVar.f63117f;
        if (t10 != null) {
            return n.c(jVar, t10, qVar.f63115d);
        }
        Intrinsics.S("value");
        throw null;
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    @qd.l
    public T a(@qd.m Object obj, @qd.l KProperty<?> property) {
        Intrinsics.p(property, "property");
        if (this.f63117f == null) {
            String strD = this.f63114c;
            if (strD == null) {
                strD = d(obj, property);
            }
            f(strD);
            T tE = e(strD);
            if (tE == null) {
                tE = this.f63116e.invoke();
            }
            this.f63117f = tE;
        }
        T t10 = this.f63117f;
        if (t10 != null) {
            return t10;
        }
        Intrinsics.S("value");
        throw null;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public void b(@qd.m Object obj, @qd.l KProperty<?> property, @qd.l T value) {
        Intrinsics.p(property, "property");
        Intrinsics.p(value, "value");
        if (this.f63117f == null) {
            String strD = this.f63114c;
            if (strD == null) {
                strD = d(obj, property);
            }
            f(strD);
        }
        this.f63117f = value;
    }
}