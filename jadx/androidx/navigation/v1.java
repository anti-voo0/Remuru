package androidx.navigation;

import androidx.navigation.q1;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: NavDeepLinkDslBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@u1
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B:\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006\u0012\u001b\u0010\f\u001a\u0017\u0012\u0004\u0012\u00020\t\u0012\r\u0012\u000b\u0012\u0002\b\u00030\n¢\u0006\u0002\b\u000b0\b¢\u0006\u0004\b\u0002\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u001c\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R&\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R$\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001cR.\u0010 \u001a\u0004\u0018\u00010\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b\u0014\u0010\u001a\"\u0004\b\u001f\u0010\u001cR$\u0010\"\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a\"\u0004\b!\u0010\u001c¨\u0006#"}, d2 = {"Landroidx/navigation/v1;", "", "<init>", "()V", "", "basePath", "Lkotlin/reflect/KClass;", "route", "", "Lkotlin/reflect/KType;", "Landroidx/navigation/g3;", "Lkotlin/jvm/JvmSuppressWildcards;", "typeMap", "(Ljava/lang/String;Lkotlin/reflect/KClass;Ljava/util/Map;)V", "Landroidx/navigation/q1;", "a", "()Landroidx/navigation/q1;", "Landroidx/navigation/q1$a;", "Landroidx/navigation/q1$a;", "builder", "b", "Lkotlin/reflect/KClass;", "c", "Ljava/util/Map;", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "g", "(Ljava/lang/String;)V", "uriPattern", "p", "e", "action", "f", "mimeType", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavDeepLinkDslBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDeepLinkDslBuilder.kt\nandroidx/navigation/NavDeepLinkDslBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1#2:162\n*E\n"})
public final class v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final q1.a f59372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private KClass<?> f59373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private Map<KType, ? extends g3<?>> f59374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private String f59375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private String f59376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private String f59377f;

    public v1() {
        this.f59372a = new q1.a();
        this.f59374c = MapsKt.z();
    }

    @qd.l
    public final q1 a() {
        q1.a aVar = this.f59372a;
        String str = this.f59375d;
        if (str == null && this.f59376e == null && this.f59377f == null) {
            throw new IllegalStateException("The NavDeepLink must have an uri, action, and/or mimeType.");
        }
        if (str != null) {
            aVar.g(str);
        }
        String str2 = this.f59376e;
        if (str2 != null) {
            aVar.e(str2);
        }
        String str3 = this.f59377f;
        if (str3 != null) {
            aVar.f(str3);
        }
        return aVar.a();
    }

    @qd.m
    public final String b() {
        return this.f59376e;
    }

    @qd.m
    public final String c() {
        return this.f59377f;
    }

    @qd.m
    public final String d() {
        return this.f59375d;
    }

    public final void e(@qd.m String str) {
        if (str != null && str.length() == 0) {
            throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.");
        }
        this.f59376e = str;
    }

    public final void f(@qd.m String str) {
        this.f59377f = str;
    }

    public final void g(@qd.m String str) {
        this.f59375d = str;
    }

    public v1(@qd.l String basePath, @qd.l KClass<?> route, @qd.l Map<KType, g3<?>> typeMap) {
        Intrinsics.p(basePath, "basePath");
        Intrinsics.p(route, "route");
        Intrinsics.p(typeMap, "typeMap");
        this.f59372a = new q1.a();
        this.f59374c = MapsKt.z();
        if (basePath.length() > 0) {
            this.f59375d = androidx.navigation.serialization.p.p(kotlinx.serialization.k0.i(route), typeMap, basePath);
            this.f59373b = route;
            this.f59374c = typeMap;
            return;
        }
        throw new IllegalArgumentException("The basePath for NavDeepLink from KClass cannot be empty");
    }
}