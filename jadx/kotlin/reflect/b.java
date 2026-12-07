package kotlin.reflect;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: TypesJVM.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u0013R\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lkotlin/reflect/b;", "Ljava/lang/reflect/ParameterizedType;", "Lkotlin/reflect/c;", "Ljava/lang/Class;", "rawType", "Ljava/lang/reflect/Type;", "ownerType", "", "typeArguments", "<init>", "(Ljava/lang/Class;Ljava/lang/reflect/Type;Ljava/util/List;)V", "getRawType", "()Ljava/lang/reflect/Type;", "getOwnerType", "", "getActualTypeArguments", "()[Ljava/lang/reflect/Type;", "", "getTypeName", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "a", "Ljava/lang/Class;", "b", "Ljava/lang/reflect/Type;", "c", "[Ljava/lang/reflect/Type;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@ExperimentalStdlibApi
@SourceDebugExtension({"SMAP\nTypesJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/ParameterizedTypeImpl\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,230:1\n37#2,2:231\n*S KotlinDebug\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/ParameterizedTypeImpl\n*L\n190#1:231,2\n*E\n"})
final class b implements ParameterizedType, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Class<?> f108496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private final Type f108497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final Type[] f108498c;

    /* JADX INFO: compiled from: TypesJVM.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Type, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f108499a = new a();

        a() {
            super(1, TypesJVMKt.class, "typeToString", "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final String invoke(Type p02) {
            Intrinsics.p(p02, "p0");
            return TypesJVMKt.b(p02);
        }
    }

    public b(@l Class<?> rawType, @m Type type, @l List<? extends Type> typeArguments) {
        Intrinsics.p(rawType, "rawType");
        Intrinsics.p(typeArguments, "typeArguments");
        this.f108496a = rawType;
        this.f108497b = type;
        this.f108498c = (Type[]) typeArguments.toArray(new Type[0]);
    }

    public boolean equals(@m Object obj) {
        if (!(obj instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType = (ParameterizedType) obj;
        return Intrinsics.g(this.f108496a, parameterizedType.getRawType()) && Intrinsics.g(this.f108497b, parameterizedType.getOwnerType()) && Arrays.equals(this.f108498c, parameterizedType.getActualTypeArguments());
    }

    @Override // java.lang.reflect.ParameterizedType
    @l
    public Type[] getActualTypeArguments() {
        return this.f108498c;
    }

    @Override // java.lang.reflect.ParameterizedType
    @m
    public Type getOwnerType() {
        return this.f108497b;
    }

    @Override // java.lang.reflect.ParameterizedType
    @l
    public Type getRawType() {
        return this.f108496a;
    }

    @Override // java.lang.reflect.Type, kotlin.reflect.c
    @l
    public String getTypeName() {
        StringBuilder sb2 = new StringBuilder();
        Type type = this.f108497b;
        if (type != null) {
            sb2.append(TypesJVMKt.b(type));
            sb2.append("$");
            sb2.append(this.f108496a.getSimpleName());
        } else {
            sb2.append(TypesJVMKt.b(this.f108496a));
        }
        Type[] typeArr = this.f108498c;
        if (!(typeArr.length == 0)) {
            ArraysKt.lh(typeArr, sb2, null, "<", ">", 0, null, a.f108499a, 50, null);
        }
        return sb2.toString();
    }

    public int hashCode() {
        int iHashCode = this.f108496a.hashCode();
        Type type = this.f108497b;
        return (iHashCode ^ (type != null ? type.hashCode() : 0)) ^ Arrays.hashCode(this.f108498c);
    }

    @l
    public String toString() {
        return getTypeName();
    }
}