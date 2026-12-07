package androidx.lifecycle.serialization;

import android.os.Bundle;
import androidx.compose.material3.ob;
import androidx.lifecycle.m1;
import androidx.savedstate.j;
import androidx.savedstate.serialization.h;
import androidx.savedstate.serialization.k;
import androidx.savedstate.serialization.n;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlinx.serialization.j;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SavedStateHandleDelegate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00028\u00000\u0003B=\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0018\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J&\u0010\u001a\u001a\u00028\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ.\u0010\u001d\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010\u001c\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001fR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010 R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010#R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010$R\u0016\u0010\u001c\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010%¨\u0006&"}, d2 = {"Landroidx/lifecycle/serialization/b;", "", "T", "Lkotlin/properties/ReadWriteProperty;", "Landroidx/lifecycle/m1;", "savedStateHandle", "Lkotlinx/serialization/j;", "serializer", "", "key", "Landroidx/savedstate/serialization/h;", "configuration", "Lkotlin/Function0;", "init", "<init>", "(Landroidx/lifecycle/m1;Lkotlinx/serialization/j;Ljava/lang/String;Landroidx/savedstate/serialization/h;Lkotlin/jvm/functions/Function0;)V", "e", "(Ljava/lang/String;)Ljava/lang/Object;", "", "f", "(Ljava/lang/String;)V", "thisRef", "Lkotlin/reflect/KProperty;", "property", "d", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/String;", "a", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "value", "b", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V", "Landroidx/lifecycle/m1;", "Lkotlinx/serialization/j;", "c", "Ljava/lang/String;", "Landroidx/savedstate/serialization/h;", "Lkotlin/jvm/functions/Function0;", "Ljava/lang/Object;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class b<T> implements ReadWriteProperty<Object, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final m1 f46924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final j<T> f46925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private final String f46926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final h f46927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final Function0<T> f46928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private T f46929f;

    /* JADX WARN: Multi-variable type inference failed */
    public b(@l m1 savedStateHandle, @l j<T> serializer, @m String str, @l h configuration, @l Function0<? extends T> init) {
        Intrinsics.p(savedStateHandle, "savedStateHandle");
        Intrinsics.p(serializer, "serializer");
        Intrinsics.p(configuration, "configuration");
        Intrinsics.p(init, "init");
        this.f46924a = savedStateHandle;
        this.f46925b = serializer;
        this.f46926c = str;
        this.f46927d = configuration;
        this.f46928e = init;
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
        Bundle bundle = (Bundle) this.f46924a.e(str);
        if (bundle != null) {
            return (T) k.c(this.f46925b, bundle, this.f46927d);
        }
        return null;
    }

    private final void f(String str) {
        this.f46924a.o(str, new j.b() { // from class: androidx.lifecycle.serialization.a
            @Override // androidx.savedstate.j.b
            public final Bundle saveState() {
                return b.g(this.f46923a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle g(b bVar) {
        kotlinx.serialization.j<T> jVar = bVar.f46925b;
        T t10 = bVar.f46929f;
        if (t10 != null) {
            return n.c(jVar, t10, bVar.f46927d);
        }
        Intrinsics.S("value");
        throw null;
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    @l
    public T a(@m Object obj, @l KProperty<?> property) {
        Intrinsics.p(property, "property");
        if (this.f46929f == null) {
            String strD = this.f46926c;
            if (strD == null) {
                strD = d(obj, property);
            }
            f(strD);
            T tE = e(strD);
            if (tE == null) {
                tE = this.f46928e.invoke();
            }
            this.f46929f = tE;
        }
        T t10 = this.f46929f;
        if (t10 != null) {
            return t10;
        }
        Intrinsics.S("value");
        throw null;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public void b(@m Object obj, @l KProperty<?> property, @l T value) {
        Intrinsics.p(property, "property");
        Intrinsics.p(value, "value");
        if (this.f46929f == null) {
            String strD = this.f46926c;
            if (strD == null) {
                strD = d(obj, property);
            }
            f(strD);
        }
        this.f46929f = value;
    }
}