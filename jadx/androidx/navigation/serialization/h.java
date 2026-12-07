package androidx.navigation.serialization;

import android.os.Bundle;
import androidx.lifecycle.m1;
import androidx.navigation.g3;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.encoding.f;

/* JADX INFO: compiled from: RouteDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B-\b\u0016\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0005¢\u0006\u0004\b\t\u0010\nB)\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0005¢\u0006\u0004\b\t\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0010J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010#\u001a\u00028\u0000\"\u0004\b\u0000\u0010 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0000¢\u0006\u0004\b#\u0010$J#\u0010%\u001a\u00028\u0000\"\u0004\b\u0000\u0010 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0016¢\u0006\u0004\b%\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010-R \u00106\u001a\u00020/8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b0\u00101\u0012\u0004\b4\u00105\u001a\u0004\b2\u00103¨\u00067"}, d2 = {"Landroidx/navigation/serialization/h;", "Lkotlinx/serialization/encoding/a;", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "", "Landroidx/navigation/g3;", "typeMap", "<init>", "(Landroid/os/Bundle;Ljava/util/Map;)V", "Landroidx/lifecycle/m1;", "handle", "(Landroidx/lifecycle/m1;Ljava/util/Map;)V", "", "M", "()Ljava/lang/Object;", "Lkotlinx/serialization/descriptors/f;", "descriptor", "", "u", "(Lkotlinx/serialization/descriptors/f;)I", "J", "", "f", "()Ljava/lang/Void;", "", "B", "()Z", "Lkotlinx/serialization/encoding/f;", "v", "(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/f;", "T", "Lkotlinx/serialization/e;", "deserializer", "K", "(Lkotlinx/serialization/e;)Ljava/lang/Object;", "E", "Landroidx/navigation/serialization/a;", "d", "Landroidx/navigation/serialization/a;", "store", "e", "I", "elementIndex", "Ljava/lang/String;", "elementName", "Lkotlinx/serialization/modules/f;", "g", "Lkotlinx/serialization/modules/f;", "a", "()Lkotlinx/serialization/modules/f;", "L", "()V", "serializersModule", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRouteDecoder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RouteDecoder.kt\nandroidx/navigation/serialization/RouteDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,186:1\n1#2:187\n*E\n"})
public final class h extends kotlinx.serialization.encoding.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final a f59332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f59333e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private String f59334f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.modules.f f59335g;

    public h(@qd.l Bundle bundle, @qd.l Map<String, ? extends g3<?>> typeMap) {
        Intrinsics.p(bundle, "bundle");
        Intrinsics.p(typeMap, "typeMap");
        this.f59333e = -1;
        this.f59334f = "";
        this.f59335g = kotlinx.serialization.modules.k.a();
        this.f59332d = new q(bundle, typeMap);
    }

    public static /* synthetic */ void L() {
    }

    private final Object M() {
        Object objB = this.f59332d.b(this.f59334f);
        if (objB != null) {
            return objB;
        }
        throw new IllegalStateException(("Unexpected null value for non-nullable argument " + this.f59334f).toString());
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.f
    public boolean B() {
        return this.f59332d.b(this.f59334f) != null;
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.f
    public <T> T E(@qd.l kotlinx.serialization.e<? extends T> deserializer) {
        Intrinsics.p(deserializer, "deserializer");
        return (T) M();
    }

    @Override // kotlinx.serialization.encoding.a
    @qd.l
    public Object J() {
        return M();
    }

    public final <T> T K(@qd.l kotlinx.serialization.e<? extends T> deserializer) {
        Intrinsics.p(deserializer, "deserializer");
        return (T) f.a.b(this, deserializer);
    }

    @Override // kotlinx.serialization.encoding.f, kotlinx.serialization.encoding.d
    @qd.l
    public kotlinx.serialization.modules.f a() {
        return this.f59335g;
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.f
    @qd.m
    public Void f() {
        return null;
    }

    @Override // kotlinx.serialization.encoding.d
    public int u(@qd.l kotlinx.serialization.descriptors.f descriptor) {
        String strF;
        Intrinsics.p(descriptor, "descriptor");
        int i10 = this.f59333e;
        do {
            i10++;
            if (i10 >= descriptor.e()) {
                return -1;
            }
            strF = descriptor.f(i10);
        } while (!this.f59332d.a(strF));
        this.f59333e = i10;
        this.f59334f = strF;
        return i10;
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.f
    @qd.l
    public kotlinx.serialization.encoding.f v(@qd.l kotlinx.serialization.descriptors.f descriptor) {
        Intrinsics.p(descriptor, "descriptor");
        if (p.v(descriptor)) {
            this.f59334f = descriptor.f(0);
            this.f59333e = 0;
        }
        return this;
    }

    public h(@qd.l m1 handle, @qd.l Map<String, ? extends g3<?>> typeMap) {
        Intrinsics.p(handle, "handle");
        Intrinsics.p(typeMap, "typeMap");
        this.f59333e = -1;
        this.f59334f = "";
        this.f59335g = kotlinx.serialization.modules.k.a();
        this.f59332d = new r(handle, typeMap);
    }
}