package androidx.navigation.serialization;

import androidx.annotation.c1;
import androidx.navigation.g3;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.b0;
import kotlinx.serialization.encoding.h;

/* JADX INFO: compiled from: RouteEncoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0004\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B1\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00100\u00062\u0006\u0010\f\u001a\u00020\u0001¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0014\u001a\u00020\r\"\u0004\b\u0001\u0010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00132\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001d\u0010\u000fJ\u000f\u0010\u001e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R(\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010+\u001a\u00020'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b#\u0010*R&\u0010-\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00100,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010&R\u0016\u0010/\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010\u0011¨\u00060"}, d2 = {"Landroidx/navigation/serialization/j;", "", "T", "Lkotlinx/serialization/encoding/b;", "Lkotlinx/serialization/j;", "serializer", "", "", "Landroidx/navigation/g3;", "typeMap", "<init>", "(Lkotlinx/serialization/j;Ljava/util/Map;)V", "value", "", "J", "(Ljava/lang/Object;)V", "", "I", "(Ljava/lang/Object;)Ljava/util/Map;", "Lkotlinx/serialization/b0;", "d", "(Lkotlinx/serialization/b0;Ljava/lang/Object;)V", "Lkotlinx/serialization/descriptors/f;", "descriptor", "", "index", "", "G", "(Lkotlinx/serialization/descriptors/f;I)Z", "H", "A", "()V", "Lkotlinx/serialization/encoding/h;", "g", "(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/h;", "a", "Lkotlinx/serialization/j;", "b", "Ljava/util/Map;", "Lkotlinx/serialization/modules/f;", "c", "Lkotlinx/serialization/modules/f;", "()Lkotlinx/serialization/modules/f;", "serializersModule", "", "map", "e", "elementIndex", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j<T> extends kotlinx.serialization.encoding.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.j<T> f59336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Map<String, g3<Object>> f59337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final kotlinx.serialization.modules.f f59338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Map<String, List<String>> f59339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f59340e;

    /* JADX WARN: Multi-variable type inference failed */
    public j(@qd.l kotlinx.serialization.j<T> serializer, @qd.l Map<String, ? extends g3<Object>> typeMap) {
        Intrinsics.p(serializer, "serializer");
        Intrinsics.p(typeMap, "typeMap");
        this.f59336a = serializer;
        this.f59337b = typeMap;
        this.f59338c = kotlinx.serialization.modules.k.a();
        this.f59339d = new LinkedHashMap();
        this.f59340e = -1;
    }

    private final void J(Object obj) {
        String strF = this.f59336a.a().f(this.f59340e);
        g3<Object> g3Var = this.f59337b.get(strF);
        if (g3Var == null) {
            throw new IllegalStateException(android.support.v4.media.d.a("Cannot find NavType for argument ", strF, ". Please provide NavType through typeMap.").toString());
        }
        this.f59339d.put(strF, g3Var instanceof androidx.navigation.r ? ((androidx.navigation.r) g3Var).o(obj) : CollectionsKt.l(g3Var.l(obj)));
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.h
    public void A() {
        J(null);
    }

    @Override // kotlinx.serialization.encoding.b
    public boolean G(@qd.l kotlinx.serialization.descriptors.f descriptor, int i10) {
        Intrinsics.p(descriptor, "descriptor");
        this.f59340e = i10;
        return true;
    }

    @Override // kotlinx.serialization.encoding.b
    public void H(@qd.l Object value) {
        Intrinsics.p(value, "value");
        J(value);
    }

    @qd.l
    public final Map<String, List<String>> I(@qd.l Object value) {
        Intrinsics.p(value, "value");
        h.a.d(this, this.f59336a, value);
        return MapsKt.D0(this.f59339d);
    }

    @Override // kotlinx.serialization.encoding.h, kotlinx.serialization.encoding.e
    @qd.l
    public kotlinx.serialization.modules.f a() {
        return this.f59338c;
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.h
    public <T> void d(@qd.l b0<? super T> serializer, T t10) {
        Intrinsics.p(serializer, "serializer");
        J(t10);
    }

    @Override // kotlinx.serialization.encoding.b, kotlinx.serialization.encoding.h
    @qd.l
    public kotlinx.serialization.encoding.h g(@qd.l kotlinx.serialization.descriptors.f descriptor) {
        Intrinsics.p(descriptor, "descriptor");
        if (p.v(descriptor)) {
            this.f59340e = 0;
        }
        return this;
    }
}