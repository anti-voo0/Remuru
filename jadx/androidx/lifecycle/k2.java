package androidx.lifecycle;

import android.app.Application;
import androidx.annotation.c1;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import x2.a;

/* JADX INFO: compiled from: ViewModelProvider.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0016\u0018\u0000 \"2\u00020\u0001:\u0005\u0018\u001c\u001e \"B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0004\u0010\u000fB\u0019\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\u0010J(\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\u0012*\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0087\u0002¢\u0006\u0004\b\u0015\u0010\u0016J(\u0010\u0018\u001a\u00028\u0000\"\b\b\u0000\u0010\u0012*\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J0\u0010\u001c\u001a\u00028\u0000\"\b\b\u0000\u0010\u0012*\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0087\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ0\u0010\u001e\u001a\u00028\u0000\"\b\b\u0000\u0010\u0012*\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Landroidx/lifecycle/k2;", "", "Lx2/j;", "impl", "<init>", "(Lx2/j;)V", "Landroidx/lifecycle/n2;", "store", "Landroidx/lifecycle/k2$c;", "factory", "Lx2/a;", "defaultCreationExtras", "(Landroidx/lifecycle/n2;Landroidx/lifecycle/k2$c;Lx2/a;)V", "Landroidx/lifecycle/o2;", "owner", "(Landroidx/lifecycle/o2;)V", "(Landroidx/lifecycle/o2;Landroidx/lifecycle/k2$c;)V", "Landroidx/lifecycle/g2;", "T", "Lkotlin/reflect/KClass;", "modelClass", "f", "(Lkotlin/reflect/KClass;)Landroidx/lifecycle/g2;", "Ljava/lang/Class;", "c", "(Ljava/lang/Class;)Landroidx/lifecycle/g2;", "", "key", "e", "(Ljava/lang/String;Lkotlin/reflect/KClass;)Landroidx/lifecycle/g2;", "d", "(Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/g2;", "a", "Lx2/j;", "b", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewModelProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelProvider.android.kt\nandroidx/lifecycle/ViewModelProvider\n+ 2 CreationExtras.kt\nandroidx/lifecycle/viewmodel/CreationExtras$Companion\n*L\n1#1,356:1\n68#2:357\n*S KotlinDebug\n*F\n+ 1 ViewModelProvider.android.kt\nandroidx/lifecycle/ViewModelProvider\n*L\n353#1:357\n*E\n"})
public class k2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final b f46849b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final a.c<String> f46850c = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final x2.j f46851a;

    /* JADX INFO: compiled from: ViewModelProvider.android.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/lifecycle/k2$b;", "", "<init>", "()V", "Landroidx/lifecycle/o2;", "owner", "Landroidx/lifecycle/k2$c;", "factory", "Lx2/a;", "extras", "Landroidx/lifecycle/k2;", "b", "(Landroidx/lifecycle/o2;Landroidx/lifecycle/k2$c;Lx2/a;)Landroidx/lifecycle/k2;", "Landroidx/lifecycle/n2;", "store", "a", "(Landroidx/lifecycle/n2;Landroidx/lifecycle/k2$c;Lx2/a;)Landroidx/lifecycle/k2;", "Lx2/a$c;", "", "VIEW_MODEL_KEY", "Lx2/a$c;", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public static /* synthetic */ k2 c(b bVar, n2 n2Var, c cVar, x2.a aVar, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                cVar = y2.d.f119811b;
            }
            if ((i10 & 4) != 0) {
                aVar = a.b.f119643c;
            }
            return bVar.a(n2Var, cVar, aVar);
        }

        public static /* synthetic */ k2 d(b bVar, o2 o2Var, c cVar, x2.a aVar, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                cVar = y2.j.f119817a.e(o2Var);
            }
            if ((i10 & 4) != 0) {
                aVar = y2.j.f119817a.d(o2Var);
            }
            return bVar.b(o2Var, cVar, aVar);
        }

        @JvmStatic
        @qd.l
        public final k2 a(@qd.l n2 store, @qd.l c factory, @qd.l x2.a extras) {
            Intrinsics.p(store, "store");
            Intrinsics.p(factory, "factory");
            Intrinsics.p(extras, "extras");
            return new k2(store, factory, extras);
        }

        @JvmStatic
        @qd.l
        public final k2 b(@qd.l o2 owner, @qd.l c factory, @qd.l x2.a extras) {
            Intrinsics.p(owner, "owner");
            Intrinsics.p(factory, "factory");
            Intrinsics.p(extras, "extras");
            return new k2(owner.getViewModelStore(), factory, extras);
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: ViewModelProvider.android.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \r2\u00020\u0001:\u0001\rJ'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0006\u0010\nJ/\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0006\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Landroidx/lifecycle/k2$c;", "", "Landroidx/lifecycle/g2;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/g2;", "Lx2/a;", "extras", "(Ljava/lang/Class;Lx2/a;)Landroidx/lifecycle/g2;", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;Lx2/a;)Landroidx/lifecycle/g2;", "a", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final a f46856a = a.f46857a;

        /* JADX INFO: compiled from: ViewModelProvider.android.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\b\u001a\u00020\u00072\u001a\u0010\u0006\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004\"\u0006\u0012\u0002\b\u00030\u0005H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/lifecycle/k2$c$a;", "", "<init>", "()V", "", "Lx2/i;", "initializers", "Landroidx/lifecycle/k2$c;", "a", "([Lx2/i;)Landroidx/lifecycle/k2$c;", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ a f46857a = new a();

            private a() {
            }

            @JvmStatic
            @qd.l
            public final c a(@qd.l x2.i<?>... initializers) {
                Intrinsics.p(initializers, "initializers");
                return y2.j.f119817a.b((x2.i[]) Arrays.copyOf(initializers, initializers.length));
            }
        }

        @JvmStatic
        @qd.l
        static c a(@qd.l x2.i<?>... iVarArr) {
            return f46856a.a(iVarArr);
        }

        @qd.l
        default <T extends g2> T create(@qd.l Class<T> modelClass) {
            Intrinsics.p(modelClass, "modelClass");
            y2.j.f119817a.g();
            throw null;
        }

        @qd.l
        default <T extends g2> T create(@qd.l Class<T> modelClass, @qd.l x2.a extras) {
            Intrinsics.p(modelClass, "modelClass");
            Intrinsics.p(extras, "extras");
            return (T) create(modelClass);
        }

        @qd.l
        default <T extends g2> T create(@qd.l KClass<T> modelClass, @qd.l x2.a extras) {
            Intrinsics.p(modelClass, "modelClass");
            Intrinsics.p(extras, "extras");
            return (T) create(JvmClassMappingKt.e(modelClass), extras);
        }
    }

    /* JADX INFO: compiled from: ViewModelProvider.android.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ/\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\b\u0010\fJ/\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\b\u0010\u000e¨\u0006\u0011"}, d2 = {"Landroidx/lifecycle/k2$d;", "Landroidx/lifecycle/k2$c;", "<init>", "()V", "Landroidx/lifecycle/g2;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/g2;", "Lx2/a;", "extras", "(Ljava/lang/Class;Lx2/a;)Landroidx/lifecycle/g2;", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;Lx2/a;)Landroidx/lifecycle/g2;", "b", "a", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class d implements c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private static d f46859c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final a f46858b = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final a.c<String> f46860d = k2.f46850c;

        /* JADX INFO: compiled from: ViewModelProvider.android.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/lifecycle/k2$d$a;", "", "<init>", "()V", "Landroidx/lifecycle/k2$d;", "a", "()Landroidx/lifecycle/k2$d;", "b", "instance", "_instance", "Landroidx/lifecycle/k2$d;", "Lx2/a$c;", "", "VIEW_MODEL_KEY", "Lx2/a$c;", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            @JvmStatic
            public static /* synthetic */ void b() {
            }

            @qd.l
            @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
            public final d a() {
                if (d.f46859c == null) {
                    d.f46859c = new d();
                }
                d dVar = d.f46859c;
                Intrinsics.m(dVar);
                return dVar;
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        @qd.l
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public static final d d() {
            return f46858b.a();
        }

        @Override // androidx.lifecycle.k2.c
        @qd.l
        public <T extends g2> T create(@qd.l Class<T> modelClass) {
            Intrinsics.p(modelClass, "modelClass");
            return (T) y2.e.f119812a.a(modelClass);
        }

        @Override // androidx.lifecycle.k2.c
        @qd.l
        public <T extends g2> T create(@qd.l Class<T> modelClass, @qd.l x2.a extras) {
            Intrinsics.p(modelClass, "modelClass");
            Intrinsics.p(extras, "extras");
            return (T) create(modelClass);
        }

        @Override // androidx.lifecycle.k2.c
        @qd.l
        public <T extends g2> T create(@qd.l KClass<T> modelClass, @qd.l x2.a extras) {
            Intrinsics.p(modelClass, "modelClass");
            Intrinsics.p(extras, "extras");
            return (T) create(JvmClassMappingKt.e(modelClass), extras);
        }
    }

    /* JADX INFO: compiled from: ViewModelProvider.android.kt */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/lifecycle/k2$e;", "", "<init>", "()V", "Landroidx/lifecycle/g2;", "viewModel", "", "b", "(Landroidx/lifecycle/g2;)V", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class e {
        public void b(@qd.l g2 viewModel) {
            Intrinsics.p(viewModel, "viewModel");
        }
    }

    /* JADX INFO: compiled from: CreationExtras.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002¸\u0006\u0000"}, d2 = {"x2/a$a$a", "Lx2/a$c;", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class f implements a.c<String> {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public k2(@qd.l n2 store, @qd.l c factory) {
        this(store, factory, null, 4, null);
        Intrinsics.p(store, "store");
        Intrinsics.p(factory, "factory");
    }

    @JvmStatic
    @qd.l
    public static final k2 a(@qd.l n2 n2Var, @qd.l c cVar, @qd.l x2.a aVar) {
        return f46849b.a(n2Var, cVar, aVar);
    }

    @JvmStatic
    @qd.l
    public static final k2 b(@qd.l o2 o2Var, @qd.l c cVar, @qd.l x2.a aVar) {
        return f46849b.b(o2Var, cVar, aVar);
    }

    @qd.l
    public <T extends g2> T c(@qd.l Class<T> modelClass) {
        Intrinsics.p(modelClass, "modelClass");
        return (T) f(Reflection.d(modelClass));
    }

    @qd.l
    public <T extends g2> T d(@qd.l String key, @qd.l Class<T> modelClass) {
        Intrinsics.p(key, "key");
        Intrinsics.p(modelClass, "modelClass");
        return (T) this.f46851a.d(Reflection.d(modelClass), key);
    }

    @qd.l
    @androidx.annotation.l0
    public final <T extends g2> T e(@qd.l String key, @qd.l KClass<T> modelClass) {
        Intrinsics.p(key, "key");
        Intrinsics.p(modelClass, "modelClass");
        return (T) this.f46851a.d(modelClass, key);
    }

    @qd.l
    @androidx.annotation.l0
    public final <T extends g2> T f(@qd.l KClass<T> modelClass) {
        Intrinsics.p(modelClass, "modelClass");
        return (T) x2.j.e(this.f46851a, modelClass, null, 2, null);
    }

    /* JADX INFO: compiled from: ViewModelProvider.android.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u001b\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\tJ/\u0010\u000f\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0013\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0013\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0015R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Landroidx/lifecycle/k2$a;", "Landroidx/lifecycle/k2$d;", "Landroid/app/Application;", "application", "", "unused", "<init>", "(Landroid/app/Application;I)V", "()V", "(Landroid/app/Application;)V", "Landroidx/lifecycle/g2;", "T", "Ljava/lang/Class;", "modelClass", "app", "g", "(Ljava/lang/Class;Landroid/app/Application;)Landroidx/lifecycle/g2;", "Lx2/a;", "extras", "create", "(Ljava/lang/Class;Lx2/a;)Landroidx/lifecycle/g2;", "(Ljava/lang/Class;)Landroidx/lifecycle/g2;", "e", "Landroid/app/Application;", "f", "a", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelProvider.android.kt\nandroidx/lifecycle/ViewModelProvider$AndroidViewModelFactory\n+ 2 CreationExtras.kt\nandroidx/lifecycle/viewmodel/CreationExtras$Companion\n*L\n1#1,356:1\n68#2:357\n*S KotlinDebug\n*F\n+ 1 ViewModelProvider.android.kt\nandroidx/lifecycle/ViewModelProvider$AndroidViewModelFactory\n*L\n332#1:357\n*E\n"})
    public static class a extends d {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.m
        private static a f46853g;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.m
        private final Application f46855e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        public static final C0414a f46852f = new C0414a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final a.c<Application> f46854h = new b();

        /* JADX INFO: renamed from: androidx.lifecycle.k2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ViewModelProvider.android.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/lifecycle/k2$a$a;", "", "<init>", "()V", "Landroid/app/Application;", "application", "Landroidx/lifecycle/k2$a;", "a", "(Landroid/app/Application;)Landroidx/lifecycle/k2$a;", "_instance", "Landroidx/lifecycle/k2$a;", "Lx2/a$c;", "APPLICATION_KEY", "Lx2/a$c;", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0414a {
            private C0414a() {
            }

            @JvmStatic
            @qd.l
            public final a a(@qd.l Application application) {
                Intrinsics.p(application, "application");
                if (a.f46853g == null) {
                    a.f46853g = new a(application);
                }
                a aVar = a.f46853g;
                Intrinsics.m(aVar);
                return aVar;
            }

            public C0414a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        /* JADX INFO: compiled from: CreationExtras.kt */
        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002¸\u0006\u0000"}, d2 = {"x2/a$a$a", "Lx2/a$c;", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class b implements a.c<Application> {
        }

        private a(Application application, int i10) {
            this.f46855e = application;
        }

        private final <T extends g2> T g(Class<T> cls, Application application) {
            if (!androidx.lifecycle.b.class.isAssignableFrom(cls)) {
                return (T) super.create(cls);
            }
            try {
                T tNewInstance = cls.getConstructor(Application.class).newInstance(application);
                Intrinsics.m(tNewInstance);
                return tNewInstance;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(androidx.datastore.preferences.protobuf.o1.a("Cannot create an instance of ", cls), e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException(androidx.datastore.preferences.protobuf.o1.a("Cannot create an instance of ", cls), e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException(androidx.datastore.preferences.protobuf.o1.a("Cannot create an instance of ", cls), e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException(androidx.datastore.preferences.protobuf.o1.a("Cannot create an instance of ", cls), e13);
            }
        }

        @JvmStatic
        @qd.l
        public static final a h(@qd.l Application application) {
            return f46852f.a(application);
        }

        @Override // androidx.lifecycle.k2.d, androidx.lifecycle.k2.c
        @qd.l
        public <T extends g2> T create(@qd.l Class<T> modelClass, @qd.l x2.a extras) {
            Intrinsics.p(modelClass, "modelClass");
            Intrinsics.p(extras, "extras");
            if (this.f46855e != null) {
                return (T) create(modelClass);
            }
            Application application = (Application) extras.a(f46854h);
            if (application != null) {
                return (T) g(modelClass, application);
            }
            if (androidx.lifecycle.b.class.isAssignableFrom(modelClass)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return (T) super.create(modelClass);
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(@qd.l Application application) {
            this(application, 0);
            Intrinsics.p(application, "application");
        }

        @Override // androidx.lifecycle.k2.d, androidx.lifecycle.k2.c
        @qd.l
        public <T extends g2> T create(@qd.l Class<T> modelClass) {
            Intrinsics.p(modelClass, "modelClass");
            Application application = this.f46855e;
            if (application != null) {
                return (T) g(modelClass, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }
    }

    private k2(x2.j jVar) {
        this.f46851a = jVar;
    }

    public /* synthetic */ k2(n2 n2Var, c cVar, x2.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(n2Var, cVar, (i10 & 4) != 0 ? a.b.f119643c : aVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public k2(@qd.l n2 store, @qd.l c factory, @qd.l x2.a defaultCreationExtras) {
        this(new x2.j(store, factory, defaultCreationExtras));
        Intrinsics.p(store, "store");
        Intrinsics.p(factory, "factory");
        Intrinsics.p(defaultCreationExtras, "defaultCreationExtras");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k2(@qd.l o2 owner) {
        Intrinsics.p(owner, "owner");
        n2 viewModelStore = owner.getViewModelStore();
        y2.j jVar = y2.j.f119817a;
        this(viewModelStore, jVar.e(owner), jVar.d(owner));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k2(@qd.l o2 owner, @qd.l c factory) {
        this(owner.getViewModelStore(), factory, y2.j.f119817a.d(owner));
        Intrinsics.p(owner, "owner");
        Intrinsics.p(factory, "factory");
    }
}