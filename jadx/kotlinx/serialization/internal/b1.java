package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: Caching.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0015R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lkotlinx/serialization/internal/b1;", "Lkotlin/reflect/KType;", "origin", "<init>", "(Lkotlin/reflect/KType;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Lkotlin/reflect/KType;", "", "", "getAnnotations", "()Ljava/util/List;", "annotations", "Lkotlin/reflect/KTypeProjection;", "e", "arguments", "Lkotlin/reflect/KClassifier;", "G", "()Lkotlin/reflect/KClassifier;", "classifier", "B", "()Z", "isMarkedNullable", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class b1 implements KType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final KType f110929a;

    public b1(@qd.l KType origin) {
        Intrinsics.p(origin, "origin");
        this.f110929a = origin;
    }

    @Override // kotlin.reflect.KType
    public boolean B() {
        return this.f110929a.B();
    }

    @Override // kotlin.reflect.KType
    @qd.m
    public KClassifier G() {
        return this.f110929a.G();
    }

    @Override // kotlin.reflect.KType
    @qd.l
    public List<KTypeProjection> e() {
        return this.f110929a.e();
    }

    public boolean equals(@qd.m Object obj) {
        if (obj == null) {
            return false;
        }
        KType kType = this.f110929a;
        b1 b1Var = obj instanceof b1 ? (b1) obj : null;
        if (!Intrinsics.g(kType, b1Var != null ? b1Var.f110929a : null)) {
            return false;
        }
        KClassifier kClassifierG = this.f110929a.G();
        if (kClassifierG instanceof KClass) {
            KType kType2 = obj instanceof KType ? (KType) obj : null;
            KClassifier kClassifierG2 = kType2 != null ? kType2.G() : null;
            if (kClassifierG2 != null && (kClassifierG2 instanceof KClass)) {
                return JvmClassMappingKt.e((KClass) kClassifierG).equals(JvmClassMappingKt.e((KClass) kClassifierG2));
            }
        }
        return false;
    }

    @Override // kotlin.reflect.KAnnotatedElement
    @qd.l
    public List<Annotation> getAnnotations() {
        return this.f110929a.getAnnotations();
    }

    public int hashCode() {
        return this.f110929a.hashCode();
    }

    @qd.l
    public String toString() {
        return "KTypeWrapper: " + this.f110929a;
    }
}