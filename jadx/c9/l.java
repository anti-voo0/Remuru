package c9;

import androidx.compose.runtime.internal.y0;
import androidx.datastore.preferences.protobuf.o1;
import androidx.lifecycle.g2;
import androidx.lifecycle.k2;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: ViewModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B0\b\u0007\u0012%\u0010\u0007\u001a!\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00040\u0005¢\u0006\u0002\b\u00060\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\n*\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\f\u0010\rR3\u0010\u0007\u001a!\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00040\u0005¢\u0006\u0002\b\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lc9/l;", "Landroidx/lifecycle/k2$c;", "", "Ljava/lang/Class;", "Landroidx/lifecycle/g2;", "Lwb/c;", "Lkotlin/jvm/JvmSuppressWildcards;", "creators", "<init>", "(Ljava/util/Map;)V", "T", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/g2;", "b", "Ljava/util/Map;", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nViewModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelFactory.kt\ncom/sand/airdroidkid/common/di/ViewModelFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,19:1\n295#2,2:20\n*S KotlinDebug\n*F\n+ 1 ViewModelFactory.kt\ncom/sand/airdroidkid/common/di/ViewModelFactory\n*L\n13#1:20,2\n*E\n"})
@wb.f
public final class l implements k2.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f68582c = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Map<Class<? extends g2>, wb.c<g2>> f68583b;

    @wb.a
    public l(@qd.l Map<Class<? extends g2>, wb.c<g2>> creators) {
        Intrinsics.p(creators, "creators");
        this.f68583b = creators;
    }

    @Override // androidx.lifecycle.k2.c
    @qd.l
    public /* bridge */ <T extends g2> T create(@qd.l Class<T> cls, @qd.l x2.a aVar) {
        return (T) super.create(cls, aVar);
    }

    @Override // androidx.lifecycle.k2.c
    @qd.l
    public /* bridge */ <T extends g2> T create(@qd.l KClass<T> kClass, @qd.l x2.a aVar) {
        return (T) super.create(kClass, aVar);
    }

    @Override // androidx.lifecycle.k2.c
    @qd.l
    public <T extends g2> T create(@qd.l Class<T> modelClass) {
        Object next;
        Intrinsics.p(modelClass, "modelClass");
        wb.c<g2> cVar = this.f68583b.get(modelClass);
        if (cVar == null) {
            Iterator<T> it = this.f68583b.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (modelClass.isAssignableFrom((Class) ((Map.Entry) next).getKey())) {
                    break;
                }
            }
            Map.Entry entry = (Map.Entry) next;
            cVar = entry != null ? (wb.c) entry.getValue() : null;
            if (cVar == null) {
                throw new IllegalArgumentException(o1.a("unknown model class ", modelClass));
            }
        }
        g2 g2Var = cVar.get();
        Intrinsics.n(g2Var, "null cannot be cast to non-null type T of com.sand.airdroidkid.common.di.ViewModelFactory.create");
        return (T) g2Var;
    }
}