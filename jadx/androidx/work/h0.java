package androidx.work;

import androidx.work.c1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: OneTimeWorkRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00062\u00020\u0001:\u0002\u0007\bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Landroidx/work/h0;", "Landroidx/work/c1;", "Landroidx/work/h0$a;", "builder", "<init>", "(Landroidx/work/h0$a;)V", "i", "a", "b", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class h0 extends c1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final b f65036i = new b();

    /* JADX INFO: compiled from: OneTimeWorkRequest.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\b¢\u0006\u0004\b\u0006\u0010\tJ\u001d\u0010\f\u001a\u00020\u00002\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u0003¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00008PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/work/h0$a;", "Landroidx/work/c1$a;", "Landroidx/work/h0;", "Ljava/lang/Class;", "Landroidx/work/c0;", "workerClass", "<init>", "(Ljava/lang/Class;)V", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;)V", "Landroidx/work/s;", "inputMerger", "D", "(Ljava/lang/Class;)Landroidx/work/h0$a;", "B", "()Landroidx/work/h0;", "C", "()Landroidx/work/h0$a;", "thisObject", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a extends c1.a<a, h0> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@qd.l Class<? extends c0> workerClass) {
            super(workerClass);
            Intrinsics.p(workerClass, "workerClass");
        }

        @Override // androidx.work.c1.a
        @qd.l
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public h0 c() {
            if (d() && h().f65626j.j()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new h0(this);
        }

        @qd.l
        public a C() {
            return this;
        }

        @qd.l
        public final a D(@qd.l Class<? extends s> inputMerger) {
            Intrinsics.p(inputMerger, "inputMerger");
            h().f65620d = inputMerger.getName();
            return this;
        }

        @Override // androidx.work.c1.a
        public c1.a g() {
            return this;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@qd.l KClass<? extends c0> workerClass) {
            super(JvmClassMappingKt.e(workerClass));
            Intrinsics.p(workerClass, "workerClass");
        }
    }

    /* JADX INFO: compiled from: OneTimeWorkRequest.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ+\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\u0014\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00040\nH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/work/h0$b;", "", "<init>", "()V", "Ljava/lang/Class;", "Landroidx/work/c0;", "workerClass", "Landroidx/work/h0;", "a", "(Ljava/lang/Class;)Landroidx/work/h0;", "", "workerClasses", "b", "(Ljava/util/List;)Ljava/util/List;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOneTimeWorkRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneTimeWorkRequest.kt\nandroidx/work/OneTimeWorkRequest$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,112:1\n1549#2:113\n1620#2,3:114\n*S KotlinDebug\n*F\n+ 1 OneTimeWorkRequest.kt\nandroidx/work/OneTimeWorkRequest$Companion\n*L\n98#1:113\n98#1:114,3\n*E\n"})
    public static final class b {
        private b() {
        }

        @JvmStatic
        @qd.l
        public final h0 a(@qd.l Class<? extends c0> workerClass) {
            Intrinsics.p(workerClass, "workerClass");
            return new a(workerClass).b();
        }

        @JvmStatic
        @qd.l
        public final List<h0> b(@qd.l List<? extends Class<? extends c0>> workerClasses) {
            Intrinsics.p(workerClasses, "workerClasses");
            List<? extends Class<? extends c0>> list = workerClasses;
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new a((Class<? extends c0>) it.next()).b());
            }
            return arrayList;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(@qd.l a builder) {
        super(builder.e(), builder.h(), builder.f());
        Intrinsics.p(builder, "builder");
    }

    @JvmStatic
    @qd.l
    public static final h0 e(@qd.l Class<? extends c0> cls) {
        return f65036i.a(cls);
    }

    @JvmStatic
    @qd.l
    public static final List<h0> f(@qd.l List<? extends Class<? extends c0>> list) {
        return f65036i.b(list);
    }
}